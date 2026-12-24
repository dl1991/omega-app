package com.omegabot.next.voice

// 【新增】挂在 MicArbiter 扇出上的四个监听器：唤醒 / VAD / 流式 ASR / 打断检测。
// 线程模型：全部在 "omega-mic" 线程同步执行（每帧 32ms 预算：KWS≈3ms、Silero≈1ms、ASR≈6~10ms，
// 骁龙 7 系实测量级来自 sherpa 官方 RTF，需真机复核）。ASR 解码若超预算，由 AsrSession 内部
// 单线程 executor 异步 decode，采集线程只 acceptWaveform，绝不阻塞读麦。

import com.k2fsa.sherpa.onnx.KeywordSpotter
import com.k2fsa.sherpa.onnx.OnlineRecognizer
import com.k2fsa.sherpa.onnx.OnlineStream
import com.k2fsa.sherpa.onnx.Vad
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean

/** Silero 概率 + 能量双门。每帧更新，供唤醒二次确认与打断检测读。 */
class VadGate(private val vad: Vad) : FrameSink {
    @Volatile var prob = 0f; private set
    @Volatile var db = -120f; private set
    val isSpeech: Boolean get() = prob >= VoiceConfig.VAD_THRESHOLD && db >= VoiceConfig.ENERGY_GATE_DBFS
    override fun onFrame(samples: FloatArray, dbfs: Float) {
        db = dbfs
        prob = if (dbfs < VoiceConfig.ENERGY_GATE_DBFS - 10) 0f else vad.compute(samples)   // 很静时不跑模型，省电
    }
    fun release() = vad.release()
}

class WakeWordEngine(
    private val kws: KeywordSpotter,
    private val stream: OnlineStream,
    private val vad: VadGate,
    private val onWake: (String) -> Unit,
) : FrameSink {
    private val armed = AtomicBoolean(true)
    private var lastWakeAt = 0L
    private var silentFrames = 0
    private var pending: Pair<String, Long>? = null   // 两音节词待确认
    private var confirmProbSum = 0f; private var confirmN = 0

    fun arm(on: Boolean) { armed.set(on); if (on) kws.reset(stream) }

    override fun onFrame(samples: FloatArray, dbfs: Float) {
        if (!armed.get()) return
        stream.acceptWaveform(samples, VoiceConfig.SAMPLE_RATE)
        silentFrames = if (dbfs < VoiceConfig.ENERGY_GATE_DBFS) silentFrames + 1 else 0
        // 省电：长静音时每 N 帧才解码一次（数据已入流，不丢）
        if (silentFrames > 30 && silentFrames % VoiceConfig.SILENT_DECODE_EVERY_N != 0) return
        while (kws.isReady(stream)) {
            kws.decode(stream)
            val kw = kws.getResult(stream).keyword
            if (kw.isNotEmpty()) { kws.reset(stream); candidate(kw) }
        }
        pending?.let { (kw, t0) ->
            confirmProbSum += vad.prob; confirmN++
            if (System.currentTimeMillis() - t0 >= VoiceConfig.SHORT_WORD_CONFIRM_MS) {
                // 两音节“皖皖”：说完要有停顿；若 600ms 内一直在说话，多半是句子里碰巧出现 → 丢弃
                if (confirmProbSum / confirmN < 0.6f) fire(kw)
                pending = null
            }
        }
    }

    private fun candidate(kw: String) {
        val now = System.currentTimeMillis()
        if (now - lastWakeAt < VoiceConfig.WAKE_COOLDOWN_MS) return
        if (kw == "皖皖") { pending = kw to now; confirmProbSum = 0f; confirmN = 0 } else fire(kw)
    }

    private fun fire(kw: String) { lastWakeAt = System.currentTimeMillis(); onWake(kw) }
    fun release() { stream.release(); kws.release() }
}

/** 流式 ASR 一次会话：8s 未开口超时、60s 上限、端点后补 300ms 静音防截尾字。 */
class AsrSession(
    private val rec: OnlineRecognizer,
    private val vad: VadGate,
    private val onPartial: (String) -> Unit,
    private val onFinal: (String) -> Unit,
    private val onNoSpeech: () -> Unit,
) : FrameSink {
    private val exec = Executors.newSingleThreadExecutor { Thread(it, "omega-asr") }
    @Volatile private var stream: OnlineStream? = null
    @Volatile private var active = false
    private var startedAt = 0L; private var heardSpeech = false; private var lastText = ""

    fun start() {
        exec.execute {
            stream?.release(); stream = rec.createStream()
            startedAt = System.currentTimeMillis(); heardSpeech = false; lastText = ""; active = true
        }
    }

    fun stop() { active = false; exec.execute { stream?.release(); stream = null } }

    override fun onFrame(samples: FloatArray, dbfs: Float) {
        if (!active) return
        val copy = samples.copyOf()
        val speaking = vad.isSpeech
        exec.execute {
            val s = stream ?: return@execute
            if (!active) return@execute
            if (speaking) heardSpeech = true
            s.acceptWaveform(copy, VoiceConfig.SAMPLE_RATE)
            while (rec.isReady(s)) rec.decode(s)
            val text = rec.getResult(s).text.trim()
            if (text.isNotEmpty() && text != lastText) { lastText = text; onPartial(text) }
            val elapsed = System.currentTimeMillis() - startedAt
            when {
                !heardSpeech && elapsed > VoiceConfig.ASR_NO_SPEECH_TIMEOUT_MS -> { active = false; onNoSpeech() }
                rec.isEndpoint(s) && text.isNotEmpty() || elapsed > VoiceConfig.ASR_MAX_UTTERANCE_MS -> {
                    // 补 300ms 静音再 flush，修尾字截断
                    s.acceptWaveform(FloatArray((VoiceConfig.SAMPLE_RATE * VoiceConfig.ASR_TAIL_PAD_MS / 1000).toInt()), VoiceConfig.SAMPLE_RATE)
                    s.inputFinished(); while (rec.isReady(s)) rec.decode(s)
                    val fin = rec.getResult(s).text.trim()
                    active = false
                    if (fin.isNotEmpty()) onFinal(fin) else onNoSpeech()
                }
                rec.isEndpoint(s) -> rec.reset(s)   // 端点但空文本：清掉继续听
            }
        }
    }

    fun release() { stop(); exec.shutdown() }
}

/**
 * 打断检测（只在 SPEAKING 时 armed）。规则：
 *  语音持续 240ms → duck；持续 750ms → 确认打断；duck 后 400ms 内消失 → 恢复（咳嗽/杂音）。
 *  回声门：麦克风能量必须比“当前 TTS 输出电平映射的预测回声”高 6dB，且 Silero ≥0.7。
 */
class BargeInDetector(
    private val vad: VadGate,
    private val ttsLevelDb: () -> Float,
    private val onDuck: (Boolean) -> Unit,
    private val onConfirm: () -> Unit,
) : FrameSink {
    @Volatile var armed = false
    private var speechMs = 0L; private var quietMs = 0L; private var ducked = false

    fun arm(on: Boolean) { armed = on; speechMs = 0; quietMs = 0; if (!on && ducked) { ducked = false; onDuck(false) } }

    override fun onFrame(samples: FloatArray, dbfs: Float) {
        if (!armed) return
        val predictedEcho = ttsLevelDb() - 20f   // 扬声器→麦克风经验衰减 ~20dB，真机标定（验收 V-DUP-4）
        val voiced = vad.prob >= VoiceConfig.BARGE_MIN_PROB && dbfs > predictedEcho + VoiceConfig.BARGE_ECHO_MARGIN_DB
        if (voiced) { speechMs += VoiceConfig.FRAME_MS; quietMs = 0 } else { quietMs += VoiceConfig.FRAME_MS; if (quietMs > 96) speechMs = 0 }
        if (!ducked && speechMs >= VoiceConfig.BARGE_DUCK_AFTER_MS) { ducked = true; onDuck(true) }
        if (ducked && speechMs >= VoiceConfig.BARGE_STOP_AFTER_MS) { armed = false; ducked = false; onConfirm() }
        if (ducked && quietMs >= VoiceConfig.BARGE_RECOVER_MS) { ducked = false; onDuck(false) }
    }
}
