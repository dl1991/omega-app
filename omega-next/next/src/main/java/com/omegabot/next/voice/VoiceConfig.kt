package com.omegabot.next.voice

// 【新增】双工语音全部参数集中在这里（硬约束：全 App 内自带，不碰系统语音入口）。
//
// 根因（对照 1.0.8 源码查实）：
//  1) 实包 lib/arm64-v8a 没有 libsherpa-onnx-jni.so、dex 里没有 com.k2fsa.sherpa.onnx.* →
//     mikova/voice/SherpaJni.load() 必失败 → VoiceEngineFactory.build() 回落 PlatformVoiceEngine
//     （android.speech.SpeechRecognizer + TextToSpeech）→ OPPO 上这两个入口被“小布”占着，所以“系统语音用不了”。
//  2) com.omegabot.ui.OmegaVoice.start() 聊天麦克风先走 Engine.SYSTEM（SpeechRecognizer），也撞小布。
//  3) VoiceModelManager.CATALOG 的 TTS 地址 tts-models/vits-zh-aishell3-icefall.tar.bz2 实测 404；
//     ASR 标“约50MB”，实际 bilingual-zh-en-2023-02-20 包 511MB。
//  4) Manifest 没有 FOREGROUND_SERVICE_MICROPHONE，AgentForegroundService 只声明 mediaPlayback →
//     Android 14+ 息屏/后台麦克风被系统静音，唤醒必断。
// omega-next 全部绕开以上四点：自带 sherpa AAR、不调用任何 android.speech.*、模型地址全部实测 200 + SHA256、
// 新 OmegaVoiceService 声明 microphone|mediaPlayback 前台服务。

object VoiceConfig {
    // ---------- 采集 ----------
    const val SAMPLE_RATE = 16_000                 // sherpa KWS/ASR/Silero 都吃 16k
    const val FRAME_MS = 32                        // 512 样本 = Silero windowSize
    const val FRAME_SAMPLES = SAMPLE_RATE * FRAME_MS / 1000   // 512
    const val RECORD_BUFFER_FRAMES = 8             // AudioRecord 缓冲 = 8 帧 ≈ 256ms，防 GC 抖动丢帧
    // 待机唤醒用 VOICE_RECOGNITION（无 AGC/AEC，省电）；进入对话后切 VOICE_COMMUNICATION（平台 AEC+NS）。
    // 切源会重建 AudioRecord，约 80~150ms 空窗，发生在“唤醒确认音”播放期间，用户无感。

    // ---------- 唤醒词 ----------
    // 模型 sherpa-onnx-kws-zipformer-wenetspeech-3.3M-2024-01-01（Apache-2.0），建模单元拼音声母+韵母。
    // 下行 token 已对照该模型 tokens.txt 逐个核验存在（x / iǎo / ōu / w / ǎn）。
    // 格式：空格分隔 token，:boost 提升检出，#threshold 单词阈值，@ 后是显示名。
    // “皖皖”只有两个音节，误报风险明显高于四音节 → 阈值更高 + 二次确认（见 WakeWordEngine）。
    // 刻意不写“小布小布/小爱同学”等别家唤醒词：omega 不响应、不抢小布。
    val KEYWORDS: List<String> = listOf(
        "x iǎo ōu x iǎo ōu :2.0 #0.20 @小欧小欧",
        "w ǎn w ǎn :1.5 #0.35 @皖皖",
    )
    const val KWS_THREADS = 1
    const val KWS_TRAILING_BLANKS = 1
    const val WAKE_COOLDOWN_MS = 1_500L            // 触发后冷却，防同一句话连触发
    const val SHORT_WORD_CONFIRM_MS = 600L          // 两音节词：触发后 600ms 内 Silero 平均语音概率需 < 0.6（说完了停顿），否则视为句中误触

    // ---------- VAD（Silero，随包 assets/voice/vad/silero_vad.onnx，643,854 字节，与 patched52 同一文件）----------
    // SHA256 9e2449e1087496d8d4caba907f23e0bd3f78d91fa552479bb9c23ac09cbb1fd6
    const val VAD_THRESHOLD = 0.5f
    const val VAD_MIN_SILENCE_S = 0.5f             // 句尾 0.5s 静音才断句（旧 0.25 会截尾字）
    const val VAD_MIN_SPEECH_S = 0.20f
    const val VAD_MAX_SPEECH_S = 20f
    const val ENERGY_GATE_DBFS = -50f              // 能量门 AND Silero 双门（patched52 设计保留）

    // ---------- ASR ----------
    const val ASR_THREADS = 2
    const val ASR_NO_SPEECH_TIMEOUT_MS = 8_000L     // 唤醒后 8s 没开口 → 回待机
    const val ASR_MAX_UTTERANCE_MS = 60_000L        // 单句上限 60s
    const val ASR_TAIL_PAD_MS = 300L                // 端点后再喂 300ms 静音，修“尾字截断”
    // sherpa 端点规则：rule2 = 说过话后 1.0s 静音断句（默认 1.4 太拖）
    const val EP_RULE1_SILENCE = 2.4f
    const val EP_RULE2_SILENCE = 1.0f
    const val EP_RULE3_MAX_LEN = 20f

    // ---------- TTS ----------
    const val TTS_THREADS = 2
    const val TTS_SPEED = 1.05f
    const val TTS_FIRST_CHUNK_MAX_CHARS = 14        // 首句短切：先合成 ≤14 字，首包延迟压到 ~300ms
    const val TTS_SENTENCE_GAP_MS = 120             // 句间停顿（旧版两句之间空 600ms+ 的问题）
    const val TTS_PREFETCH = 2                      // 预合成流水线深度

    // ---------- 打断（barge-in，参数借 CasperVoice MIT 思路自实现）----------
    const val BARGE_DUCK_AFTER_MS = 240L            // 连续语音 240ms → 先压低 TTS 音量（duck 到 25%）
    const val BARGE_STOP_AFTER_MS = 750L            // 连续语音 750ms → 确认打断，停播，转入聆听
    const val BARGE_DUCK_VOLUME = 0.25f
    const val BARGE_RECOVER_MS = 400L               // duck 后 400ms 内语音消失 → 视为咳嗽/杂音，恢复音量
    const val BARGE_MIN_PROB = 0.7f                 // 打断要求 Silero 概率更高（防 TTS 回声自触发）
    const val BARGE_ECHO_MARGIN_DB = 6f             // 麦克风能量需高于“预测回声能量”6dB

    // ---------- 保活 / 功耗 ----------
    const val STANDBY_WAKELOCK_TAG = "omega:voice-standby"
    const val SILENT_DECODE_EVERY_N = 4             // 连续静音时 KWS 每 4 帧解码一次（省 ~60% CPU）
}
