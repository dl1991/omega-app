package com.omegabot.next.design

// 【新增】Omega 智能体头像「流光核」—— 全 App 唯一智能体形象（同一形象，按状态变化）。
//
// 形象：一颗圆润 glossy 的光核球体。底色是丁香紫→紫罗兰→深夜紫的偏心径向渐变，球内一条缓慢流动的
// 冷光带（青蓝 + 粉紫，屏幕混合），左上角柔和高光，边缘 1px 冷暖渐变高光描边。
// 刻意不做：脸、眼睛、机器人部件、包子/团子的褶皱与平底、卡通表情。
//
// 实现：100% Compose Canvas 矢量绘制（不是位图）。任意尺寸都锐利；无资源文件、无解码开销；
// 随皮肤取色（accent/accent2 来自 OmegaPalette，换“曜石金”等皮肤时核心色跟着变）。
// 尺寸分级（保证小尺寸清晰）：
//   ≤20dp  Micro：只画底色渐变 + 描边（胶囊/列表/状态行），不画光带和高光，避免糊成一团
//   ≤40dp  Small：+ 高光（消息头像、过程卡、我的页列表）
//   >40dp  Full ：+ 流动光带 + 状态波纹（语音页、我的页头部）
// 状态动效（rememberInfiniteTransition，系统“移除动画”开启时全部静止）：
//   IDLE      呼吸：外光晕 alpha 0.18↔0.34，周期 2.4s（与 OmegaMotion.breath 同节奏）
//   LISTENING 聆听波纹：3 圈同心环从 1.0r 扩到 1.7r、alpha 0.45→0，错相 1/3，周期 1.8s
//   THINKING  思考：内部光带旋转 1 圈/2.4s，光晕稳定中亮
//   SPEAKING  播报：光晕亮度/尺度跟随真实播报电平（TtsPlayer.outputLevelDb，-50..-10dB 映射 0..1，120ms 平滑）
//   WORKING   操控中（过程卡/胶囊）：光带慢速旋转 1 圈/6s + 呼吸
//   YIELDED   让出（小布占麦）：降饱和 80%，无动画
//   OFFLINE   离线/出错：降饱和 + 透明度 0.6

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.max

/** 成员色相：只换光核主色，造型/高光/光带/描边/动效完全一致 → “一家人”。 */
data class AvatarHue(val light: Color, val deep: Color) {
    companion object {
        val Lilac = AvatarHue(Color(0xFFC9A8F5), Color(0xFF9B7BEF))   // 协调者（= 品牌）
        val Aqua = AvatarHue(Color(0xFF9EE6F2), Color(0xFF4FA8C9))    // 调研/发现
        val Amber = AvatarHue(Color(0xFFF6D39A), Color(0xFFD08A4A))   // 执行/操控
        val Mint = AvatarHue(Color(0xFFA8EBC6), Color(0xFF4DAE84))    // 核验/台账
    }
}

enum class AvatarState { IDLE, LISTENING, THINKING, SPEAKING, WORKING, YIELDED, OFFLINE }

private object AvatarColors {
    val Core = Color(0xFFF3E9FF)      // 高光核心
    val Deep = Color(0xFF241A45)      // 球体暗部
    val Night = Color(0xFF15112A)
    val Cyan = Color(0xFF7FD8FF)      // 光带冷色
    val Rose = Color(0xFFFFA8DA)      // 光带暖色
}

/**
 * @param level 播报电平 0..1（SPEAKING 时传，其余忽略）。可直接用 [ttsLevelToUnit] 转换 TtsPlayer.outputLevelDb。
 */
@Composable
fun OmegaAvatar(
    size: Dp,
    state: AvatarState = AvatarState.IDLE,
    level: Float = 0f,
    modifier: Modifier = Modifier,
    hue: AvatarHue? = null,          // 群聊成员：同一流光核造型，只换核心色相（协调者用品牌丁香紫 = null）
) {
    val pal = LocalOmegaPalette.current
    val p = if (hue == null) pal else pal.copy(accent = hue.light, accent2 = hue.deep)
    val reduce = rememberReduceMotion() || OmegaMotion.reduceMotion
    val tier = when { size <= 20.dp -> 0; size <= 40.dp -> 1; else -> 2 }
    val anim = !reduce && state != AvatarState.YIELDED && state != AvatarState.OFFLINE

    val t = rememberInfiniteTransition(label = "avatar")
    val breath by t.animateFloat(0f, 1f, infiniteRepeatable(tween(1200, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "b")
    val spinMs = when (state) { AvatarState.THINKING -> 2400; AvatarState.WORKING -> 6000; else -> 14000 }
    val spin by t.animateFloat(0f, 360f, infiniteRepeatable(tween(spinMs, easing = LinearEasing)), label = "s")
    val ripple by t.animateFloat(0f, 1f, infiniteRepeatable(tween(1800, easing = LinearEasing)), label = "r")
    val smoothLevel by animateFloatAsState(level.coerceIn(0f, 1f), tween(120), label = "lv")

    val sat = when (state) { AvatarState.YIELDED, AvatarState.OFFLINE -> 0.2f; else -> 1f }
    val alpha = if (state == AvatarState.OFFLINE) 0.6f else 1f
    val glow = when {
        !anim -> 0.12f
        state == AvatarState.SPEAKING -> 0.22f + 0.38f * smoothLevel
        state == AvatarState.THINKING -> 0.32f
        else -> 0.18f + 0.16f * breath
    }
    // 光晕/波纹需要外扩空间：画布 = 头像尺寸 ×（Full 1.8 / 其他 1.3）
    val pad = if (tier == 2) 1.8f else 1.3f

    Box(modifier.size(size * pad), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(size * pad)) {
            val r = this.size.minDimension / 2f / pad
            val c = center
            val filter = if (sat < 1f) ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(sat) }) else null

            // 1) 外光晕
            drawCircle(Brush.radialGradient(listOf(p.accent.copy(alpha = glow), Color.Transparent), c, r * (if (tier == 2) 1.75f else 1.28f)),
                radius = r * (if (tier == 2) 1.75f else 1.28f), center = c, alpha = alpha * sat.coerceAtLeast(0.4f))

            // 2) 聆听波纹（仅 Full）
            if (tier == 2 && anim && state == AvatarState.LISTENING) {
                for (i in 0 until 3) {
                    val ph = (ripple + i / 3f) % 1f
                    drawCircle(p.accent.copy(alpha = 0.45f * (1f - ph)), radius = r * (1f + 0.7f * ph), center = c, style = Stroke(width = 1.2.dp.toPx()))
                }
            }

            val scale = if (state == AvatarState.SPEAKING && anim) 1f + 0.04f * smoothLevel else if (anim) 1f + 0.015f * breath else 1f
            val rr = r * scale
            drawCore(c, rr, p.accent, p.accent2, tier, if (anim) spin else 35f, filter, alpha)
        }
    }
}

private fun DrawScope.drawCore(c: Offset, r: Float, accent: Color, accent2: Color, tier: Int, spin: Float, filter: ColorFilter?, alpha: Float) {
    // 3) 球体底色：偏心径向（光源左上）
    drawCircle(
        Brush.radialGradient(
            0f to AvatarColors.Core, 0.22f to accent, 0.52f to accent2, 0.82f to AvatarColors.Deep, 1f to AvatarColors.Night,
            center = Offset(c.x - r * 0.32f, c.y - r * 0.38f), radius = r * 1.55f),
        radius = r, center = c, colorFilter = filter, alpha = alpha)

    if (tier >= 2) {
        // 4) 流动光带：球内旋转的扫描渐变，屏幕混合，仅在球内
        val clip = Path().apply { addOval(androidx.compose.ui.geometry.Rect(c, r)) }
        clipPath(clip) {
            rotate(spin, c) {
                drawCircle(
                    Brush.sweepGradient(
                        0f to Color.Transparent, 0.18f to AvatarColors.Cyan.copy(alpha = 0.55f), 0.34f to Color.Transparent,
                        0.62f to AvatarColors.Rose.copy(alpha = 0.40f), 0.78f to Color.Transparent, 1f to Color.Transparent, center = c),
                    radius = r * 0.92f, center = Offset(c.x + r * 0.12f, c.y + r * 0.10f), blendMode = BlendMode.Screen, colorFilter = filter, alpha = alpha)
            }
            // 底部反光（玻璃球的次级反射），让球“立”起来而不是平底
            drawOval(Brush.radialGradient(listOf(accent.copy(alpha = 0.35f), Color.Transparent), Offset(c.x, c.y + r * 0.78f), r * 0.6f),
                topLeft = Offset(c.x - r * 0.6f, c.y + r * 0.45f), size = Size(r * 1.2f, r * 0.55f), blendMode = BlendMode.Screen, colorFilter = filter, alpha = alpha)
        }
    }

    if (tier >= 1) {
        // 5) 左上高光（glossy）
        drawOval(Brush.radialGradient(listOf(Color.White.copy(alpha = 0.85f), Color.White.copy(alpha = 0f)),
            Offset(c.x - r * 0.36f, c.y - r * 0.46f), r * 0.42f),
            topLeft = Offset(c.x - r * 0.72f, c.y - r * 0.78f), size = Size(r * 0.72f, r * 0.5f), alpha = alpha)
    }

    // 6) 边缘高光描边：上冷下暖，1px（小尺寸 0.75px）
    drawCircle(
        Brush.linearGradient(listOf(Color.White.copy(alpha = 0.55f), accent.copy(alpha = 0.15f), AvatarColors.Rose.copy(alpha = 0.35f)),
            start = Offset(c.x, c.y - r), end = Offset(c.x, c.y + r)),
        radius = r - 0.5f, center = c, style = Stroke(width = max(0.75f, r / 24f)), alpha = alpha)
}

/** TtsPlayer.outputLevelDb（-120..0）→ 0..1，-50dB 以下视为静音。 */
fun ttsLevelToUnit(db: Float): Float = ((db + 50f) / 40f).coerceIn(0f, 1f)

/** 读系统“移除动画”（ANIMATOR_DURATION_SCALE == 0）。 */
@Composable
fun rememberReduceMotion(): Boolean {
    val ctx = LocalContext.current
    return remember {
        android.provider.Settings.Global.getFloat(ctx.contentResolver, android.provider.Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f
    }
}

/** 双工状态 → 头像状态（语音页、聊天顶栏用）。 */
fun avatarStateOf(phase: com.omegabot.next.voice.DuplexPhase): AvatarState = when (phase) {
    com.omegabot.next.voice.DuplexPhase.OFF, com.omegabot.next.voice.DuplexPhase.STANDBY -> AvatarState.IDLE
    com.omegabot.next.voice.DuplexPhase.LISTENING -> AvatarState.LISTENING
    com.omegabot.next.voice.DuplexPhase.THINKING -> AvatarState.THINKING
    com.omegabot.next.voice.DuplexPhase.SPEAKING -> AvatarState.SPEAKING
    com.omegabot.next.voice.DuplexPhase.YIELDED -> AvatarState.YIELDED
}
