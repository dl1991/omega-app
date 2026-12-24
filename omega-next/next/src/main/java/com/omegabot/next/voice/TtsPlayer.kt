package com.omegabot.next.voice

// 【新增】Sherpa 离线 TTS + AudioTrack 流式播放 + 预合成流水线。不使用 android.speech.tts.TextToSpeech。
//  • 句子切分：首句 ≤14 字短切（首包快），其余按 。！？；\n 切。
//  • 流水线：合成线程(omega-tts-gen) 预合成最多 2 句 → 播放线程(omega-tts-play) 写 AudioTrack。
//  • 代次号：stop() 使 generation+1，旧代次的合成结果/回调全部丢弃；合成回调返回 0 让 sherpa 立即中止。
//  • 句间停顿统一 120ms 静音（旧版句间 600ms+ 是因为每句重建 AudioTrack）。
//  • AudioTrack 只建一次，MODE_STREAM，USAGE_ASSISTANT + CONTENT_TYPE_SPEECH。

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.k2fsa.sherpa.onnx.OfflineTts
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import kotlin.math.log10
import kotlin.math.sqrt

class TtsPlayer(
    private val tts: OfflineTts,
    private val focus: AudioFocusPolicy,
    private val speakerId: Int = 0,
) {
    private val gen = AtomicInteger(0)
    private val sampleRate = tts.sampleRate()
    private val queue = LinkedBlockingQueue<Chunk>(VoiceConfig.TTS_PREFETCH + 1)
    @Volatile var outputLevelDb = -120f; private set
    @Volatile private var volume = 1f

    private class Chunk(val gen: Int, val pcm: FloatArray?, val last: Boolean, val onDone: (() -> Unit)?)

    private val track: AudioTrack = AudioTrack.Builder()
        .setAudioAttributes(AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ASSISTANT)
            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build())
        .setAudioFormat(AudioFormat.Builder().setEncoding(AudioFormat.ENCODING_PCM_FLOAT)
            .setSampleRate(sampleRate).setChannelMask(AudioFormat.CHANNEL_OUT_MONO).build())
        .setBufferSizeInBytes(maxOf(AudioTrack.getMinBufferSize(sampleRate, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_FLOAT), sampleRate / 5 * 4))
        .setTransferMode(AudioTrack.MODE_STREAM)
        .build()

    private val player = Thread({ playLoop() }, "omega-tts-play").apply { isDaemon = true; start() }

    /** 说一段话；返回本次代次号。onStart 在首块开始播放时回调，onDone 在最后一块播完回调。 */
    fun speak(text: String, onStart: () -> Unit, onDone: () -> Unit, onError: (String) -> Unit): Int {
        val g = gen.incrementAndGet()
        val sentences = split(text)
        if (sentences.isEmpty()) { onDone(); return g }
        if (!focus.requestForSpeech()) { onError("音频焦点被占用（小布或通话正在播报）"); return g }
        Thread({
            var started = false
            sentences.forEachIndexed { i, s ->
                if (gen.get() != g) return@Thread
                val audio = runCatching {
                    tts.generateWithCallback(s, speakerId, VoiceConfig.TTS_SPEED) { if (gen.get() == g) 1 else 0 }
                }.getOrElse { onError("合成失败：${it.message}"); return@Thread }
                if (gen.get() != g) return@Thread
                if (!started) { started = true; onStart() }
                val withGap = audio.samples + FloatArray(sampleRate * VoiceConfig.TTS_SENTENCE_GAP_MS / 1000)
                val last = i == sentences.lastIndex
                while (gen.get() == g && !queue.offer(Chunk(g, withGap, last, if (last) onDone else null), 50, TimeUnit.MILLISECONDS)) Unit
            }
        }, "omega-tts-gen").start()
        return g
    }

    fun duck(on: Boolean) { volume = if (on) VoiceConfig.BARGE_DUCK_VOLUME else 1f; track.setVolume(volume) }

    fun stop() {
        gen.incrementAndGet()
        queue.clear()
        runCatching { track.pause(); track.flush() }
        outputLevelDb = -120f
        duck(false)
        focus.abandon()
    }

    private fun playLoop() {
        while (true) {
            val c = queue.take()
            if (c.gen != gen.get() || c.pcm == null) continue
            if (track.playState != AudioTrack.PLAYSTATE_PLAYING) track.play()
            var off = 0
            val step = sampleRate / 50   // 20ms 一写，便于及时打断与电平估计
            while (off < c.pcm.size && c.gen == gen.get()) {
                val n = minOf(step, c.pcm.size - off)
                var sum = 0.0; for (k in off until off + n) sum += c.pcm[k] * c.pcm[k]
                val rms = sqrt(sum / n).toFloat() * volume
                outputLevelDb = if (rms <= 1e-7f) -120f else 20f * log10(rms)
                track.write(c.pcm, off, n, AudioTrack.WRITE_BLOCKING)
                off += n
            }
            if (c.last && c.gen == gen.get()) { outputLevelDb = -120f; focus.abandon(); c.onDone?.invoke() }
        }
    }

    fun release() { stop(); player.interrupt(); track.release() }

    companion object {
        private val ENDERS = Regex("(?<=[。！？!?；;\\n])")
        fun split(text: String): List<String> {
            val clean = text.replace(Regex("[*#`>_~]"), " ").trim()   // 去 markdown 符号，免得念出来
            if (clean.isEmpty()) return emptyList()
            val parts = clean.split(ENDERS).map { it.trim() }.filter { it.isNotEmpty() }.toMutableList()
            val first = parts.firstOrNull() ?: return emptyList()
            if (first.length > VoiceConfig.TTS_FIRST_CHUNK_MAX_CHARS) {
                // 首句短切：优先在 4~13 字之间的逗号处切，否则硬切 14 字
                val comma = first.indexOfAny(charArrayOf('，', ',', '、'), 4)
                val cut = if (comma in 4 until VoiceConfig.TTS_FIRST_CHUNK_MAX_CHARS) comma + 1 else VoiceConfig.TTS_FIRST_CHUNK_MAX_CHARS
                parts[0] = first.substring(cut).trim()
                parts.add(0, first.substring(0, cut))
                if (parts[1].isEmpty()) parts.removeAt(1)
            }
            return parts
        }
    }
}
