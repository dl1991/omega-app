package com.omegabot.next.voice

// 【新增】双工语音编排：状态机 + 副作用执行。由 OmegaVoiceService 持有（进程内单例）。
// 宿主只需实现 VoiceBrain（把文本送进现有 ChatViewModel/AgentLoop，拿回回复文本），见 hooks H-VOICE-2。

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.util.Log
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** 宿主提供：把一句话交给 omega 现有对话链路，返回要播报的回复（可流式拼接后一次给）。 */
fun interface VoiceBrain { suspend fun reply(userText: String): String }

data class VoiceUi(
    val phase: DuplexPhase = DuplexPhase.OFF,
    val partial: String = "",
    val wakeWord: String? = null,
    val note: String? = null,        // “小布正在使用麦克风”“模型未下载”等
)

class DuplexVoiceController(
    private val context: Context,
    private val engines: SherpaEngines,
    private val brain: VoiceBrain,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val mic = MicArbiter(context)
    private var state = DuplexState()
    private val _ui = MutableStateFlow(VoiceUi())
    val ui: StateFlow<VoiceUi> = _ui.asStateFlow()

    private var vad: VadGate? = null
    private var wake: WakeWordEngine? = null
    private var asr: AsrSession? = null
    private var tts: TtsPlayer? = null
    private var barge: BargeInDetector? = null
    private var lastSpoken = ""
    private val earcon by lazy { ToneGenerator(AudioManager.STREAM_MUSIC, 35) }   // 唤醒提示音，进程内复用一个
    private val focus = AudioFocusPolicy(context) { dispatch(DuplexEvent.AudioFocusLost) }

    /** 返回 null 表示可用；否则返回缺什么（模型/so），UI 明说，不再静默回落系统识别。 */
    fun prepare(): String? {
        if (!engines.nativeOk()) return "离线语音引擎未打包（缺 libsherpa-onnx-jni.so），请更新安装包"
        val v = VadGate(engines.buildVad()); vad = v
        val k = engines.buildKws() ?: return "唤醒模型未下载（约 31MB）"
        val r = engines.buildAsr() ?: return "识别模型未下载（约 71MB）"
        val t = engines.buildTts() ?: return "播报模型未下载（约 30MB）"
        wake = WakeWordEngine(k.first, k.second, v) { kw -> _ui.value = _ui.value.copy(wakeWord = kw); dispatch(DuplexEvent.Wake(kw)) }
        asr = AsrSession(r, v,
            onPartial = { _ui.value = _ui.value.copy(partial = it) },
            onFinal = { text -> if (!isEcho(text)) dispatch(DuplexEvent.Final(text)) else asr?.start() },
            onNoSpeech = { dispatch(DuplexEvent.NoSpeechTimeout) })
        tts = TtsPlayer(t, focus)
        barge = BargeInDetector(v, { tts?.outputLevelDb ?: -120f }, { tts?.duck(it) }, { dispatch(DuplexEvent.BargeInConfirmed) })
        // 扇出顺序：VAD 先算概率，其余读它
        mic.addSink(v); mic.addSink(wake!!); mic.addSink(asr!!); mic.addSink(barge!!)
        scope.launch {
            mic.status.collect { st ->
                when (st) {
                    MicStatus.SilencedByOther -> { _ui.value = _ui.value.copy(note = "其他应用（如小布）正在使用麦克风，omega 已让出"); dispatch(DuplexEvent.MicTakenByOther) }
                    is MicStatus.Running -> { if (state.phase == DuplexPhase.YIELDED) { _ui.value = _ui.value.copy(note = null); dispatch(DuplexEvent.MicReleasedByOther) } }
                    is MicStatus.Failed -> _ui.value = _ui.value.copy(note = st.reason)
                    MicStatus.Off -> Unit
                }
            }
        }
        return null
    }

    fun enable() = dispatch(DuplexEvent.Enable)
    fun disable() = dispatch(DuplexEvent.Disable)
    fun talkNow() = dispatch(DuplexEvent.ManualTalk)

    @Synchronized
    fun dispatch(e: DuplexEvent) {
        val (next, effects) = DuplexReducer.reduce(state, e)
        if (next.phase != state.phase) Log.i(TAG, "${state.phase} -> ${next.phase} on ${e::class.simpleName}")
        state = next
        _ui.value = _ui.value.copy(phase = next.phase, partial = if (next.phase == DuplexPhase.LISTENING) _ui.value.partial else "")
        effects.forEach(::run)
    }

    private fun run(fx: DuplexEffect) {
        when (fx) {
            is DuplexEffect.Mic -> if (fx.mode == null) mic.stop() else mic.start(fx.mode)
            DuplexEffect.StartAsr -> { wake?.arm(false); _ui.value = _ui.value.copy(partial = ""); asr?.start() }
            DuplexEffect.StopAsr -> { asr?.stop(); wake?.arm(state.phase == DuplexPhase.STANDBY || state.phase == DuplexPhase.SPEAKING) }
            is DuplexEffect.AskLlm -> scope.launch {
                val g = fx.generation
                val reply = runCatching { brain.reply(fx.text) }.getOrElse { dispatch(DuplexEvent.ReplyFailed(g, it.message ?: "回复失败")); return@launch }
                lastSpoken = reply
                tts?.speak(reply,
                    onStart = { dispatch(DuplexEvent.ReplyStarted(g)) },
                    onDone = { dispatch(DuplexEvent.ReplyFinished(g)) },
                    onError = { dispatch(DuplexEvent.ReplyFailed(g, it)) })
            }
            DuplexEffect.StopTts -> tts?.stop()
            DuplexEffect.PlayEarcon -> runCatching { earcon.startTone(ToneGenerator.TONE_PROP_BEEP, 60) }
            is DuplexEffect.ArmBargeIn -> { barge?.arm(fx.on); wake?.arm(fx.on) }   // 播报时唤醒词也可强制打断
        }
    }

    /** 回声转写丢弃：识别结果与刚播报内容高度重合 → 是扬声器回声，不当用户输入。 */
    private fun isEcho(text: String): Boolean {
        if (lastSpoken.isEmpty() || text.length < 3) return false
        val t = text.filterNot { it.isWhitespace() || it in "，。,.!?！？" }
        val hits = t.windowed(2, 1).count { lastSpoken.contains(it) }
        return t.length >= 3 && hits.toFloat() / (t.length - 1).coerceAtLeast(1) > 0.7f
    }

    fun release() {
        disable(); scope.cancel()
        tts?.release(); asr?.release(); wake?.release(); vad?.release()
        runCatching { earcon.release() }
    }

    companion object { private const val TAG = "OmegaDuplex" }
}
