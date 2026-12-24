package com.omegabot.next.voice

// 【新增】麦克风统一仲裁：整个 App 只有这一个 AudioRecord 实例（patched52 的 MicArbiter 思路，
// 这里给出可编译实现）。唤醒、VAD、ASR、打断监听全部从同一路 PCM 扇出，杜绝“麦克风争抢”。
//
// 与 OPPO 小布共存（硬约束）：
//  • 不申请 ROLE_ASSISTANT，不实现 VoiceInteractionService，不用 SpeechRecognizer → 不抢默认助手角色。
//  • 采集不需要也不请求音频焦点。
//  • Android 10+ 并发采集规则：当小布（特权/前台助手）正在录音时，系统会把我们“静音”（读到全 0），
//    而不是报错。这里用 AudioRecordingCallback.isClientSilenced（API29+）+ 全零帧检测（API26-28）
//    感知“被小布占麦”，暂停唤醒/识别、UI 显示“小布正在使用麦克风”，等解除后自动恢复 —— 不抢、不重开。

import android.annotation.SuppressLint
import android.content.Context
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioRecord
import android.media.AudioRecordingConfiguration
import android.media.MediaRecorder
import android.media.audiofx.AcousticEchoCanceler
import android.media.audiofx.AutomaticGainControl
import android.media.audiofx.NoiseSuppressor
import android.os.Build
import android.os.Process
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.math.log10
import kotlin.math.sqrt

sealed interface MicStatus {
    data object Off : MicStatus
    data class Running(val mode: MicMode) : MicStatus
    data object SilencedByOther : MicStatus           // 小布等正在占用
    data class Failed(val reason: String) : MicStatus
}

fun interface FrameSink { fun onFrame(samples: FloatArray, dbfs: Float) }

class MicArbiter(private val context: Context) {
    private val am = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private val sinks = CopyOnWriteArrayList<FrameSink>()
    private val _status = MutableStateFlow<MicStatus>(MicStatus.Off)
    val status: StateFlow<MicStatus> = _status

    @Volatile private var record: AudioRecord? = null
    @Volatile private var thread: Thread? = null
    @Volatile private var running = false
    @Volatile private var mode = MicMode.STANDBY
    private var effects = mutableListOf<android.media.audiofx.AudioEffect>()
    private var zeroFrames = 0

    val sessionId: Int get() = record?.audioSessionId ?: AudioManager.AUDIO_SESSION_ID_GENERATE

    fun addSink(s: FrameSink) = sinks.add(s)
    fun removeSink(s: FrameSink) = sinks.remove(s)

    private val recCallback = if (Build.VERSION.SDK_INT >= 29) object : AudioManager.AudioRecordingCallback() {
        override fun onRecordingConfigChanged(configs: MutableList<AudioRecordingConfiguration>) {
            val mine = record?.audioSessionId ?: return
            val me = configs.firstOrNull { it.clientAudioSessionId == mine } ?: return
            val silenced = me.isClientSilenced
            if (silenced && _status.value !is MicStatus.SilencedByOther) _status.value = MicStatus.SilencedByOther
            if (!silenced && _status.value is MicStatus.SilencedByOther) _status.value = MicStatus.Running(mode)
        }
    } else null

    @SuppressLint("MissingPermission")   // RECORD_AUDIO 由 OmegaVoiceService 启动前校验
    @Synchronized
    fun start(newMode: MicMode) {
        if (running && newMode == mode) return
        stopInternal()
        mode = newMode
        val src = if (newMode == MicMode.CONVERSATION) MediaRecorder.AudioSource.VOICE_COMMUNICATION
                  else MediaRecorder.AudioSource.VOICE_RECOGNITION
        val minBuf = AudioRecord.getMinBufferSize(VoiceConfig.SAMPLE_RATE, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT)
        val bufBytes = maxOf(minBuf, VoiceConfig.FRAME_SAMPLES * 2 * VoiceConfig.RECORD_BUFFER_FRAMES)
        val r = try {
            AudioRecord(src, VoiceConfig.SAMPLE_RATE, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT, bufBytes)
        } catch (t: Throwable) { _status.value = MicStatus.Failed("麦克风初始化失败：${t.message}"); return }
        if (r.state != AudioRecord.STATE_INITIALIZED) {
            r.release(); _status.value = MicStatus.Failed("麦克风不可用（可能被通话或录音占用）"); return
        }
        if (newMode == MicMode.CONVERSATION) attachEffects(r.audioSessionId)
        record = r
        if (Build.VERSION.SDK_INT >= 29) am.registerAudioRecordingCallback(recCallback!!, null)
        r.startRecording()
        running = true
        _status.value = MicStatus.Running(newMode)
        thread = Thread({ loop(r) }, "omega-mic").apply { start() }
    }

    private fun attachEffects(session: Int) {
        // 平台 AEC/NS：有就开，没有就靠 BargeIn 的软件回声门兜底；AGC 关掉（会把 TTS 回声放大）
        if (AcousticEchoCanceler.isAvailable()) AcousticEchoCanceler.create(session)?.let { it.enabled = true; effects += it }
        if (NoiseSuppressor.isAvailable()) NoiseSuppressor.create(session)?.let { it.enabled = true; effects += it }
        if (AutomaticGainControl.isAvailable()) AutomaticGainControl.create(session)?.let { it.enabled = false; effects += it }
    }

    private fun loop(r: AudioRecord) {
        Process.setThreadPriority(Process.THREAD_PRIORITY_URGENT_AUDIO)
        val pcm = ShortArray(VoiceConfig.FRAME_SAMPLES)
        while (running) {
            var off = 0
            while (off < pcm.size && running) {
                val n = r.read(pcm, off, pcm.size - off)
                if (n < 0) { Log.w(TAG, "read err $n"); _status.value = MicStatus.Failed("读取麦克风失败($n)"); running = false; return }
                off += n
            }
            val f = FloatArray(pcm.size)
            var sum = 0.0; var allZero = true
            for (i in pcm.indices) { val v = pcm[i] / 32768f; f[i] = v; sum += v * v; if (pcm[i].toInt() != 0) allZero = false }
            val rms = sqrt(sum / pcm.size).toFloat()
            val db = if (rms <= 1e-7f) -120f else 20f * log10(rms)
            // API<29：连续 1s 全零 ≈ 被其他 App 静音
            if (Build.VERSION.SDK_INT < 29) {
                zeroFrames = if (allZero) zeroFrames + 1 else 0
                if (zeroFrames == 31) _status.value = MicStatus.SilencedByOther
                if (zeroFrames == 0 && _status.value is MicStatus.SilencedByOther) _status.value = MicStatus.Running(mode)
            }
            if (_status.value is MicStatus.SilencedByOther) continue   // 被占用期间不喂下游，避免误唤醒/空识别
            for (s in sinks) runCatching { s.onFrame(f, db) }.onFailure { Log.w(TAG, "sink", it) }
        }
    }

    @Synchronized fun stop() { stopInternal(); _status.value = MicStatus.Off }

    private fun stopInternal() {
        running = false
        thread?.let { if (it !== Thread.currentThread()) it.join(300) }
        thread = null
        record?.let { runCatching { it.stop() }; it.release() }
        record = null
        effects.forEach { runCatching { it.release() } }; effects.clear()
        if (Build.VERSION.SDK_INT >= 29) runCatching { am.unregisterAudioRecordingCallback(recCallback!!) }
        zeroFrames = 0
    }

    companion object { private const val TAG = "OmegaMic" }
}
