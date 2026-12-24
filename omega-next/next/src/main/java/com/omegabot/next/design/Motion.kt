package com.omegabot.next.design

// 【新增】五种动效：呼吸光晕 / 弹簧转场 / 点按缩放 / 顶部滑入 / 选中发光。参数全在 OmegaMotion。

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer

/** 点按缩放（弹簧）。interactionSource 与 clickable 共用。 */
fun Modifier.omegaPressScale(source: MutableInteractionSource): Modifier = composed {
    val pressed by source.collectIsPressedAsState()
    val target = if (pressed && !OmegaMotion.reduceMotion) OmegaMotion.PRESS_SCALE else 1f
    val s by animateFloatAsState(
        target, spring(OmegaMotion.PRESS_DAMPING, OmegaMotion.PRESS_STIFFNESS), label = "press"
    )
    this.graphicsLayer { scaleX = s; scaleY = s }
}

/** 呼吸光晕：思考中 / 聆听中 / 虚拟窗运行中。active=false 时静止不耗帧。 */
@Composable
fun rememberBreath(active: Boolean): State<Float> {
    if (!active || OmegaMotion.reduceMotion) return remember { mutableFloatStateOf(OmegaMotion.BREATH_MIN_ALPHA) }
    val t = rememberInfiniteTransition(label = "breath")
    return t.animateFloat(
        OmegaMotion.BREATH_MIN_ALPHA, OmegaMotion.BREATH_MAX_ALPHA,
        infiniteRepeatable(tween(OmegaMotion.BREATH_PERIOD_MS / 2, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "breathAlpha",
    )
}

fun Modifier.omegaBreathHalo(active: Boolean, color: Color? = null): Modifier = composed {
    val p = LocalOmegaPalette.current
    val a by rememberBreath(active)
    val c = color ?: p.accent
    if (!active) this else this.drawBehind {
        drawCircle(
            Brush.radialGradient(listOf(c.copy(alpha = a), Color.Transparent)),
            radius = size.minDimension * 0.9f,
        )
    }
}

/** 选中发光：选中项背后一圈 accent 柔光（底栏图标、分段控件、虚拟窗当前窗）。 */
fun Modifier.omegaSelectedGlow(selected: Boolean): Modifier = composed {
    val p = LocalOmegaPalette.current
    val a by animateFloatAsState(if (selected) 1f else 0f, tween(OmegaMotion.GLOW_MS), label = "glow")
    this.drawBehind {
        if (a > 0f) {
            val r = OmegaMotion.glowRadius.toPx()
            drawRoundRect(
                Brush.radialGradient(listOf(p.glow.copy(alpha = p.glow.alpha * a), Color.Transparent),
                    radius = size.maxDimension / 2 + r),
                cornerRadius = CornerRadius(r, r),
            )
        }
    }
}

/** 顶部滑入：状态横幅（语音状态、重登中、保活提示）。 */
@Composable
fun OmegaTopSlide(visible: Boolean, content: @Composable () -> Unit) {
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(tween(OmegaMotion.SLIDE_IN_MS, easing = OmegaMotion.EaseOutQuint)) { -it } + fadeIn(),
        exit = slideOutVertically(tween(OmegaMotion.SLIDE_OUT_MS)) { -it } + fadeOut(),
    ) { content() }
}

/** 弹簧转场规格：弹窗/胶囊展开/页面推入统一用这一条。 */
fun <T> omegaEnterSpring(): SpringSpec<T> = spring(OmegaMotion.ENTER_DAMPING, OmegaMotion.ENTER_STIFFNESS)
