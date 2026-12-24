package com.omegabot.next.voice

// 【新增】sherpa-onnx 四件套构建（直接调官方 Kotlin API，不再反射 —— 1.0.8 SherpaJni 的反射
// 方式字段名随版本漂移就静默失败，这是“离线引擎不可用,已用系统识别兜底”常年出现的另一个原因）。
// API 对照 sherpa-onnx v1.13.8 kotlin-api：KeywordSpotter / Vad / OnlineRecognizer / OfflineTts。

import android.content.Context
import com.k2fsa.sherpa.onnx.*
import com.omegabot.next.voice.models.ModelCatalog
import com.omegabot.next.voice.models.ModelStore
import java.io.File

class SherpaEngines(private val context: Context, private val store: ModelStore) {

    fun nativeOk(): Boolean = runCatching { System.loadLibrary("sherpa-onnx-jni"); true }.getOrDefault(false)

    /** 唤醒词：关键词写进 App 私有目录的 keywords.txt，再 createStream(keywords) 双保险。 */
    fun buildKws(): Pair<KeywordSpotter, OnlineStream>? {
        val dir = store.installedDir(ModelCatalog.KWS) ?: return null
        val kwFile = File(dir, "omega_keywords.txt").apply { writeText(VoiceConfig.KEYWORDS.joinToString("\n") + "\n") }
        val cfg = KeywordSpotterConfig(
            featConfig = FeatureConfig(sampleRate = VoiceConfig.SAMPLE_RATE, featureDim = 80),
            modelConfig = OnlineModelConfig(
                transducer = OnlineTransducerModelConfig(
                    encoder = File(dir, "encoder-epoch-12-avg-2-chunk-16-left-64.int8.onnx").path,
                    decoder = File(dir, "decoder-epoch-12-avg-2-chunk-16-left-64.onnx").path,
                    joiner = File(dir, "joiner-epoch-12-avg-2-chunk-16-left-64.int8.onnx").path,
                ),
                tokens = File(dir, "tokens.txt").path,
                numThreads = VoiceConfig.KWS_THREADS,
                modelType = "zipformer2",
                provider = "cpu",
            ),
            maxActivePaths = 4,
            keywordsFile = kwFile.path,
            keywordsScore = 1.5f,
            keywordsThreshold = 0.25f,
            numTrailingBlanks = VoiceConfig.KWS_TRAILING_BLANKS,
        )
        val kws = KeywordSpotter(assetManager = null, config = cfg)
        return kws to kws.createStream()
    }

    /** Silero VAD：随包 asset（离线首装也能用，不等下载）。 */
    fun buildVad(): Vad = Vad(
        assetManager = context.assets,
        config = VadModelConfig(
            sileroVadModelConfig = SileroVadModelConfig(
                model = "voice/vad/silero_vad.onnx",
                threshold = VoiceConfig.VAD_THRESHOLD,
                minSilenceDuration = VoiceConfig.VAD_MIN_SILENCE_S,
                minSpeechDuration = VoiceConfig.VAD_MIN_SPEECH_S,
                windowSize = VoiceConfig.FRAME_SAMPLES,
                maxSpeechDuration = VoiceConfig.VAD_MAX_SPEECH_S,
            ),
            sampleRate = VoiceConfig.SAMPLE_RATE,
            numThreads = 1,
            provider = "cpu",
        ),
    )

    fun buildAsr(): OnlineRecognizer? {
        val dir = store.installedDir(ModelCatalog.ASR) ?: return null
        val cfg = OnlineRecognizerConfig(
            featConfig = FeatureConfig(sampleRate = VoiceConfig.SAMPLE_RATE, featureDim = 80),
            modelConfig = OnlineModelConfig(
                transducer = OnlineTransducerModelConfig(
                    encoder = File(dir, "encoder-epoch-99-avg-1.int8.onnx").path,
                    decoder = File(dir, "decoder-epoch-99-avg-1.onnx").path,
                    joiner = File(dir, "joiner-epoch-99-avg-1.int8.onnx").path,
                ),
                tokens = File(dir, "tokens.txt").path,
                numThreads = VoiceConfig.ASR_THREADS,
                provider = "cpu",
            ),
            endpointConfig = EndpointConfig(
                rule1 = EndpointRule(false, VoiceConfig.EP_RULE1_SILENCE, 0f),
                rule2 = EndpointRule(true, VoiceConfig.EP_RULE2_SILENCE, 0f),
                rule3 = EndpointRule(false, 0f, VoiceConfig.EP_RULE3_MAX_LEN),
            ),
            enableEndpoint = true,
            decodingMethod = "greedy_search",   // modified_beam_search 准一点但 CPU ×2，息屏不划算
        )
        return OnlineRecognizer(assetManager = null, config = cfg)
    }

    fun buildTts(): OfflineTts? {
        val dir = store.installedDir(ModelCatalog.TTS) ?: return null
        // rule.far 解包后 180MB（压缩包才 31MB），安装时已排除（ModelCatalog.TTS.excludeEntries）；
        // 数字/日期/电话/多音字靠 4 个 fst 覆盖（未真机听感验证，验收清单 V-TTS-3），省 180MB。
        val fsts = listOf("phone.fst", "date.fst", "number.fst", "new_heteronym.fst")
            .map { File(dir, it) }.filter { it.exists() }.joinToString(",") { it.path }
        val cfg = OfflineTtsConfig(
            model = OfflineTtsModelConfig(
                vits = OfflineTtsVitsModelConfig(
                    model = File(dir, "model.onnx").path,
                    lexicon = File(dir, "lexicon.txt").path,
                    tokens = File(dir, "tokens.txt").path,
                ),
                numThreads = VoiceConfig.TTS_THREADS,
                provider = "cpu",
            ),
            ruleFsts = fsts,
            maxNumSentences = 1,
            silenceScale = 0.2f,
        )
        return OfflineTts(assetManager = null, config = cfg)
    }
}
