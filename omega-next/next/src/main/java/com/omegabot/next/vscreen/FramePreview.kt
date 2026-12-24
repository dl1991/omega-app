package com.omegabot.next.vscreen

// 【新增】真帧预览（不是静态占位图）。
// 帧来源：宿主 MikovaDisplayManager 已为每块虚拟屏建 ImageReader(720×1280, RGBA_8888, maxImages=2)
//   → VdScreen.frames: StateFlow<Bitmap>（1.0.8 源码 tryLocalDisplay 里 acquireLatestImage 后发布）。
//   Shizuku 后端没有 frames 时，退到 VdScreen.png()（shell screencap）低频轮询。
// 帧率/缩放（功耗控制）：
//   胶囊缩略图：1 fps，缩到 1/8（90×160）
//   展开预览：  12 fps，缩到 1/2（360×640，= MikovaDisplayManager.PREVIEW_SHORT）
//   隐藏/息屏/其他 App 前台：0 fps（停止收集，ImageReader 照常被宿主消费，不额外耗电）
// 黑屏判定：连续 6 帧平均亮度 < 3 → 显示“画面未输出”并触发一次 png() 兜底，不把黑帧当成功。

import android.graphics.Bitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*

enum class PreviewTier(val fps: Int, val scaleDiv: Int) { OFF(0, 1), THUMB(1, 8), LIVE(12, 2) }

sealed interface PreviewFrame {
    data class Image(val bmp: Bitmap, val at: Long) : PreviewFrame
    data class Black(val since: Long) : PreviewFrame
    data object None : PreviewFrame
}

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class FramePreview(
    private val frames: StateFlow<Bitmap?>?,          // VdScreen.frames（可能为 null：Shizuku 后端）
    private val pngFallback: (() -> ByteArray?)?,     // VdScreen.png
) {
    fun stream(tier: StateFlow<PreviewTier>): Flow<PreviewFrame> = tier.flatMapLatest { t ->
        if (t == PreviewTier.OFF) flowOf(PreviewFrame.None)
        else if (frames != null) frames.filterNotNull().sample(1000L / t.fps).let { src -> blackAware(src, t) }
        else pollPng(t)
    }.flowOn(Dispatchers.Default)

    private fun blackAware(src: Flow<Bitmap>, t: PreviewTier): Flow<PreviewFrame> = flow {
        var dark = 0; var darkSince = 0L
        src.collect { full ->
            if (full.isRecycled) return@collect
            val small = Bitmap.createScaledBitmap(full, full.width / t.scaleDiv, full.height / t.scaleDiv, true)
            val now = System.currentTimeMillis()
            if (meanLuma(small) < 3f) {
                if (dark++ == 0) darkSince = now
                if (dark >= 6) {
                    emit(PreviewFrame.Black(darkSince))
                    pngFallback?.invoke()?.let { bytes ->
                        android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.let { emit(PreviewFrame.Image(it, now)) }
                    }
                    return@collect
                }
            } else dark = 0
            emit(PreviewFrame.Image(small, now))
        }
    }

    private fun pollPng(t: PreviewTier): Flow<PreviewFrame> = flow {
        val period = maxOf(1000L / t.fps, 500L)   // screencap 很贵，最快 2fps
        while (true) {
            val b = pngFallback?.invoke()?.let { android.graphics.BitmapFactory.decodeByteArray(it, 0, it.size) }
            emit(if (b != null) PreviewFrame.Image(Bitmap.createScaledBitmap(b, b.width / t.scaleDiv, b.height / t.scaleDiv, true), System.currentTimeMillis()) else PreviewFrame.None)
            delay(period)
        }
    }

    private fun meanLuma(b: Bitmap): Float {
        // 抽 64 个点估亮度，开销可忽略
        var sum = 0f; var n = 0
        val sx = maxOf(1, b.width / 8); val sy = maxOf(1, b.height / 8)
        var y = sy / 2
        while (y < b.height) { var x = sx / 2; while (x < b.width) {
            val c = b.getPixel(x, y); sum += 0.299f * (c shr 16 and 0xFF) + 0.587f * (c shr 8 and 0xFF) + 0.114f * (c and 0xFF); n++; x += sx }; y += sy }
        return if (n == 0) 0f else sum / n
    }
}
