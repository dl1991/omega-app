package com.omegabot.next.design

// 【新增】毛玻璃 + 发丝线 + 分组卡底座。
// 用法（宿主 OmegaShell 根布局挂一次 source，顶栏/底栏/弹窗/胶囊挂 effect）：
//   val haze = rememberHazeState()
//   Box(Modifier.hazeSource(haze)) { 页面内容 }
//   TopBar(Modifier.omegaGlass(haze, RoundedCornerShape(OmegaCorner.bar)))
// API 31 以下 / 省电模式 / 低端机：Haze 自动走 fallbackTint（半透 surface），不会黑块。

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect

@Composable
@ReadOnlyComposable
fun omegaGlassStyle(p: OmegaPalette = LocalOmegaPalette.current): HazeStyle = HazeStyle(
    backgroundColor = p.bg,
    tint = HazeTint(p.surface.copy(alpha = 0.55f)),
    blurRadius = OmegaGlass.blurRadius,
    noiseFactor = OmegaGlass.NOISE_ALPHA,
)

/** 毛玻璃：背景模糊 + 半透填充 + 1px 上亮下暗内描边。 */
fun Modifier.omegaGlass(state: HazeState?, shape: Shape): Modifier = composed {
    val p = LocalOmegaPalette.current
    val style = omegaGlassStyle(p)
    this
        .clip(shape)
        .then(if (state != null) Modifier.hazeEffect(state, style) else Modifier.background(p.glassFill, shape))
        .border(
            OmegaStroke.glassEdge,
            Brush.verticalGradient(listOf(p.glassEdgeTop, p.glassEdgeBottom)),
            shape,
        )
}

/** 分组卡：#1B1B1C 实底 + 0.5dp 描边（不模糊 —— 列表滚动区开模糊太耗电）。 */
fun Modifier.omegaGroupCard(corner: Dp = OmegaCorner.large): Modifier = composed {
    val p = LocalOmegaPalette.current
    val shape = RoundedCornerShape(corner)
    this.clip(shape).background(p.surface, shape).border(OmegaStroke.hairline, p.edge.copy(alpha = 0.5f), shape)
}

/** 行底部发丝线，左缩进对齐文字（跳过图标砖）。 */
fun Modifier.omegaHairlineBottom(startInset: Dp): Modifier = composed {
    val c = LocalOmegaPalette.current.hairline
    this.drawBehind {
        val y = size.height - OmegaStroke.hairline.toPx() / 2
        drawLine(c, Offset(startInset.toPx(), y), Offset(size.width, y), OmegaStroke.hairline.toPx())
    }
}

/** 深邃背景：近黑 + 极淡的顶部 accent 雾 —— 代替被否掉的“纯黑/廉价渐变/深紫蓝星空”。 */
fun Modifier.omegaPageBackground(): Modifier = composed {
    val p = LocalOmegaPalette.current
    this.background(p.bg).drawBehind {
        drawRect(
            Brush.radialGradient(
                listOf(p.accent2.copy(alpha = 0.06f), p.bg.copy(alpha = 0f)),
                center = Offset(size.width * 0.5f, -size.height * 0.05f),
                radius = size.width * 0.9f,
            )
        )
    }
}
