package com.omegabot.next.voice.models

// 【新增】语音模型目录（三件下载合计 132MB，解包后约 66MB；excludeEntries 已对真包逐文件模拟验证）：地址 2026-12-24 全部实测 HTTP 200，SHA256 为实际下载后计算值。
// 替换 1.0.8 VoiceModelManager.CATALOG（其 TTS 地址 404、ASR 大小标错 50MB/实际 511MB）。
// 存储位置：filesDir/voice-models/<id>/<version>/（App 私有，卸载即删，不需存储权限）；
// 下载中：filesDir/voice-models/.partial/<id>-<version>.part（断点续传）。
// 版本管理：同 id 新 version 装好并校验通过后，原子切换 current 指针文件，再删旧版本目录。

data class ModelSpec(
    val id: String,
    val version: String,
    val title: String,
    val url: String,
    val sizeBytes: Long,
    val sha256: String,
    val license: String,
    val requiredFiles: List<String>,          // 解包后必须存在，否则视为损坏
    val excludeEntries: List<String> = emptyList(),
)

object ModelCatalog {
    private const val BASE = "https://github.com/k2-fsa/sherpa-onnx/releases/download"

    val KWS = ModelSpec(
        id = "kws-zh", version = "wenetspeech-3.3M-2024-01-01",
        title = "唤醒词（小欧小欧 / 皖皖）",
        url = "$BASE/kws-models/sherpa-onnx-kws-zipformer-wenetspeech-3.3M-2024-01-01.tar.bz2",
        sizeBytes = 32_654_866,
        sha256 = "b2f7c89690dc8ce4c6ed6afeab7cd800c36ad1421fb6b6302b4a4b194cf7f35f",
        license = "Apache-2.0",
        requiredFiles = listOf("encoder-epoch-12-avg-2-chunk-16-left-64.int8.onnx",
            "decoder-epoch-12-avg-2-chunk-16-left-64.onnx", "joiner-epoch-12-avg-2-chunk-16-left-64.int8.onnx", "tokens.txt"),
        excludeEntries = listOf("test_wavs/", "epoch-99", "encoder-epoch-12-avg-2-chunk-16-left-64.onnx",
            "joiner-epoch-12-avg-2-chunk-16-left-64.onnx", "decoder-epoch-12-avg-2-chunk-16-left-64.int8.onnx"),  // 只留 epoch-12 int8 套，解包后约 5MB
    )

    val ASR = ModelSpec(
        id = "asr-zh", version = "streaming-zipformer-zh-14M-2023-02-23",
        title = "流式中文识别（14M）",
        url = "$BASE/asr-models/sherpa-onnx-streaming-zipformer-zh-14M-2023-02-23.tar.bz2",
        sizeBytes = 74_004_050,
        sha256 = "2cbd71b640d9c37d3784f29367333a4577b0398b62e9deeed418170b081cba8b",
        license = "Apache-2.0",
        requiredFiles = listOf("encoder-epoch-99-avg-1.int8.onnx", "decoder-epoch-99-avg-1.onnx",
            "joiner-epoch-99-avg-1.int8.onnx", "tokens.txt"),
        excludeEntries = listOf("test_wavs/", "encoder-epoch-99-avg-1.onnx", "joiner-epoch-99-avg-1.onnx",
            "decoder-epoch-99-avg-1.int8.onnx"),                // 解包后 29.5MB（实算）
    )

    val TTS = ModelSpec(
        id = "tts-zh", version = "vits-icefall-zh-aishell3",
        title = "中文播报（VITS aishell3 多音色）",
        url = "$BASE/tts-models/vits-icefall-zh-aishell3.tar.bz2",
        sizeBytes = 31_559_701,
        sha256 = "ab468db3a3308cdd861495e0db2f25d79418a0c00639f74944c7cdf5dd8c6ec1",
        license = "Apache-2.0（icefall 训练，aishell3 数据集 Apache-2.0）",
        requiredFiles = listOf("model.onnx", "lexicon.txt", "tokens.txt"),
        excludeEntries = listOf("rule.far"),                    // rule.far 解包 172MB，排除后 31.2MB（实算）
    )

    val ALL = listOf(KWS, ASR, TTS)
    // Silero VAD 不在此表：随包 assets/voice/vad/silero_vad.onnx（MIT，643,854 字节，
    // SHA256 9e2449e1087496d8d4caba907f23e0bd3f78d91fa552479bb9c23ac09cbb1fd6）
}
