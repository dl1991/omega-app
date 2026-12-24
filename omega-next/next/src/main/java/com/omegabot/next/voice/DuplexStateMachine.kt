package com.omegabot.next.voice

// 【新增】双工语音状态机（纯 Kotlin，无 Android 依赖，JVM 单测覆盖：test/DuplexStateMachineTest.kt）。
//
//  STANDBY ──唤醒词──▶ LISTENING ──端点──▶ THINKING ──首句合成完──▶ SPEAKING ──播完──▶ LISTENING(续聊窗口)
//     ▲                    │ 8s 无声                │ LLM 失败                 │ 打断确认(750ms)
//     │                    ▼                        ▼                          ▼
//     └──────────────── STANDBY ◀──── 续聊窗口 8s 无声 ◀──────────────── LISTENING
//  任意态 ──小布占麦──▶ YIELDED ──解除──▶ STANDBY（不自动续接对话，避免抢话）
//  任意态 ──用户关闭/模型缺失──▶ OFF
//
// 代次号 generation：每次进入新一轮 THINKING/SPEAKING +1；TTS/LLM 回调带旧代次的一律丢弃（防重入串音）。

enum class MicMode { STANDBY, CONVERSATION }   // VOICE_RECOGNITION / VOICE_COMMUNICATION（MicArbiter 使用）

enum class DuplexPhase { OFF, STANDBY, LISTENING, THINKING, SPEAKING, YIELDED }

sealed interface DuplexEvent {
    data object Enable : DuplexEvent
    data object Disable : DuplexEvent
    data class Wake(val keyword: String) : DuplexEvent
    data object ManualTalk : DuplexEvent                 // 点麦克风按钮
    data class Final(val text: String) : DuplexEvent     // ASR 端点出结果
    data object NoSpeechTimeout : DuplexEvent
    data class ReplyStarted(val generation: Int) : DuplexEvent
    data class ReplyFinished(val generation: Int) : DuplexEvent
    data class ReplyFailed(val generation: Int, val reason: String) : DuplexEvent
    data object BargeInConfirmed : DuplexEvent
    data object MicTakenByOther : DuplexEvent
    data object MicReleasedByOther : DuplexEvent
    data object AudioFocusLost : DuplexEvent             // 小布/来电要播报
}

data class DuplexState(
    val phase: DuplexPhase = DuplexPhase.OFF,
    val generation: Int = 0,
    val lastText: String = "",
    val error: String? = null,
)

/** 副作用指令，由 DuplexVoiceController 执行。 */
sealed interface DuplexEffect {
    data class Mic(val mode: MicMode?) : DuplexEffect      // null = 关麦
    data object StartAsr : DuplexEffect
    data object StopAsr : DuplexEffect
    data class AskLlm(val text: String, val generation: Int) : DuplexEffect
    data object StopTts : DuplexEffect
    data object PlayEarcon : DuplexEffect                  // 唤醒提示音（短，40ms 淡入）
    data class ArmBargeIn(val on: Boolean) : DuplexEffect
}

object DuplexReducer {
    fun reduce(s: DuplexState, e: DuplexEvent): Pair<DuplexState, List<DuplexEffect>> = when (e) {
        DuplexEvent.Enable -> if (s.phase == DuplexPhase.OFF)
            s.copy(phase = DuplexPhase.STANDBY, error = null) to listOf(DuplexEffect.Mic(MicMode.STANDBY)) else s to emptyList()

        DuplexEvent.Disable -> DuplexState(DuplexPhase.OFF, s.generation + 1) to
            listOf(DuplexEffect.StopTts, DuplexEffect.StopAsr, DuplexEffect.ArmBargeIn(false), DuplexEffect.Mic(null))

        is DuplexEvent.Wake, DuplexEvent.ManualTalk -> when (s.phase) {
            DuplexPhase.STANDBY -> s.copy(phase = DuplexPhase.LISTENING) to
                listOf(DuplexEffect.Mic(MicMode.CONVERSATION), DuplexEffect.PlayEarcon, DuplexEffect.StartAsr)
            DuplexPhase.SPEAKING -> bargeIn(s)                // 播报中再喊唤醒词 = 强制打断
            else -> s to emptyList()
        }

        is DuplexEvent.Final -> if (s.phase == DuplexPhase.LISTENING && e.text.isNotBlank()) {
            val g = s.generation + 1
            s.copy(phase = DuplexPhase.THINKING, generation = g, lastText = e.text) to
                listOf(DuplexEffect.StopAsr, DuplexEffect.AskLlm(e.text, g))
        } else s to emptyList()

        DuplexEvent.NoSpeechTimeout -> if (s.phase == DuplexPhase.LISTENING)
            s.copy(phase = DuplexPhase.STANDBY) to listOf(DuplexEffect.StopAsr, DuplexEffect.Mic(MicMode.STANDBY))
        else s to emptyList()

        is DuplexEvent.ReplyStarted -> if (e.generation == s.generation && s.phase == DuplexPhase.THINKING)
            s.copy(phase = DuplexPhase.SPEAKING) to listOf(DuplexEffect.ArmBargeIn(true)) else s to emptyList()

        is DuplexEvent.ReplyFinished -> if (e.generation == s.generation && s.phase == DuplexPhase.SPEAKING)
            s.copy(phase = DuplexPhase.LISTENING) to listOf(DuplexEffect.ArmBargeIn(false), DuplexEffect.StartAsr)
        else s to emptyList()

        is DuplexEvent.ReplyFailed -> if (e.generation == s.generation)
            s.copy(phase = DuplexPhase.LISTENING, error = e.reason) to listOf(DuplexEffect.ArmBargeIn(false), DuplexEffect.StartAsr)
        else s to emptyList()

        DuplexEvent.BargeInConfirmed -> if (s.phase == DuplexPhase.SPEAKING) bargeIn(s) else s to emptyList()

        DuplexEvent.MicTakenByOther -> if (s.phase != DuplexPhase.OFF)
            s.copy(phase = DuplexPhase.YIELDED, generation = s.generation + 1) to
                listOf(DuplexEffect.StopTts, DuplexEffect.StopAsr, DuplexEffect.ArmBargeIn(false))
        else s to emptyList()

        DuplexEvent.MicReleasedByOther -> if (s.phase == DuplexPhase.YIELDED)
            s.copy(phase = DuplexPhase.STANDBY) to listOf(DuplexEffect.Mic(MicMode.STANDBY)) else s to emptyList()

        DuplexEvent.AudioFocusLost -> if (s.phase == DuplexPhase.SPEAKING)
            s.copy(phase = DuplexPhase.STANDBY, generation = s.generation + 1) to
                listOf(DuplexEffect.StopTts, DuplexEffect.ArmBargeIn(false), DuplexEffect.Mic(MicMode.STANDBY))
        else s to emptyList()
    }

    private fun bargeIn(s: DuplexState) = s.copy(phase = DuplexPhase.LISTENING, generation = s.generation + 1) to
        listOf(DuplexEffect.StopTts, DuplexEffect.ArmBargeIn(false), DuplexEffect.StartAsr)
}
