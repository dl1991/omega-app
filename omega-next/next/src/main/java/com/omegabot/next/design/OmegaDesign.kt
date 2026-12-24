package com.omegabot.next.design

// 【新增】omega-next/next/src/main/java/com/omegabot/next/design/OmegaDesign.kt
// 全 App 设计令牌集中定义（颜色/间距/圆角/描边/层级/动效参数）。
//
// 取色来源：1.0.8 实包 com.omegabot.ui.OmegaSkins.OpenBot（"OpenBot 夜 · 柔黑 · 灰卡片 · 丁香紫"），
// 反编译值逐个换算：bg #121212、surface #1B1B1C、surface2 #242426、edge #303033、
// ink #F5F5F6、ink2 #9D9DA3、ink3 #D2D2D6、accent #C9A8F5、accent2 #9B7BEF、onAccent #1A1024。
// 与 patched52 截图取色（#121212 / #1B1B1C / #242426）一致 —— 只精致化，不换设计语言。
//
// 宿主皮肤会切换（Mono/ObsidianGold/Jade…），所以颜色不写死：OmegaThemeBridge 把宿主
// OmegaTokens.current 的 13 个色值灌进来；没灌时回落到 OpenBot 夜。

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Immutable
data class OmegaPalette(
    val bg: Color = Color(0xFF121212),
    val surface: Color = Color(0xFF1B1B1C),
    val surface2: Color = Color(0xFF242426),
    val edge: Color = Color(0xFF303033),
    val ink: Color = Color(0xFFF5F5F6),
    val ink2: Color = Color(0xFF9D9DA3),
    val ink3: Color = Color(0xFFD2D2D6),
    val accent: Color = Color(0xFFC9A8F5),
    val accent2: Color = Color(0xFF9B7BEF),
    val onAccent: Color = Color(0xFF1A1024),
    val ok: Color = Color(0xFF7FD69A),
    val warn: Color = Color(0xFFF2C26B),
    val bad: Color = Color(0xFFF08A8A),
) {
    /** 发丝线：edge 再压 40%，用在分组内行间隔（patched52 "发丝线"）。 */
    val hairline: Color get() = edge.copy(alpha = 0.6f)
    /** 毛玻璃底：surface 半透（真模糊在 Glass.kt；API<31 只用这层半透 + 噪点）。 */
    val glassFill: Color get() = surface.copy(alpha = 0.72f)
    /** 毛玻璃 1px 内描边：上亮下暗，模拟玻璃边缘受光。 */
    val glassEdgeTop: Color get() = Color.White.copy(alpha = 0.10f)
    val glassEdgeBottom: Color get() = Color.White.copy(alpha = 0.03f)
    /** 选中发光：accent 低透明外晕。 */
    val glow: Color get() = accent.copy(alpha = 0.28f)
}

/** 间距 4pt 栅格。旧页面混用 10/12/14/18 → 统一收口到下面六档。 */
object OmegaSpace {
    val xxs: Dp = 4.dp
    val xs: Dp = 8.dp
    val s: Dp = 12.dp
    val m: Dp = 16.dp      // 页面左右内边距（旧页面 14~20 不一，统一 16）
    val l: Dp = 24.dp      // 分组间距
    val xl: Dp = 32.dp     // 页眉与首个分组
    val rowMinHeight: Dp = 56.dp
    val touchMin: Dp = 48.dp
}

/** 圆角：沿用 1.0.8 OmegaRadius（Chip10/Small14/Card20/Large24/Sheet28/Bar30），不新增档。 */
object OmegaCorner {
    val chip: Dp = 10.dp
    val small: Dp = 14.dp
    val card: Dp = 20.dp
    val large: Dp = 24.dp      // 分组卡（patched52 "约24dp大圆角"）
    val sheet: Dp = 28.dp
    val bar: Dp = 30.dp        // 搜索胶囊 / 底栏
    val capsule: Dp = 999.dp
}

object OmegaStroke {
    val hairline: Dp = 0.5.dp
    val glassEdge: Dp = 1.dp
    val focus: Dp = 1.5.dp
}

/** 层级：只用“亮度台阶 + 描边”，不用 Material 阴影（近黑底上阴影看不见还脏）。 */
object OmegaElevation {
    const val PAGE = 0      // bg
    const val GROUP = 1     // surface
    const val RAISED = 2    // surface2：按钮、胶囊、弹窗内卡
    const val FLOAT = 3     // 毛玻璃：顶栏、底栏、弹窗、虚拟窗胶囊
}

object OmegaType {
    val pageTitle = 28.sp   // 大标题（我的页同款）
    val sectionTitle = 13.sp  // 灰分组小标题
    val rowTitle = 16.sp
    val rowSub = 13.sp
    val caption = 12.sp
    val agentName = 20.sp   // 我的页头部智能体名
    val mono = 12.sp        // 终端小窗 JetBrains Mono（包内已有两支）
}

/** 动效参数：只借主人点名的五种 —— 呼吸光晕、弹簧转场、点按缩放、顶部滑入、选中发光。 */
object OmegaMotion {
    // 点按缩放（弹簧）
    const val PRESS_SCALE = 0.96f
    const val PRESS_DAMPING = Spring.DampingRatioMediumBouncy   // 0.5
    const val PRESS_STIFFNESS = Spring.StiffnessMediumLow       // 400
    // 弹簧转场（页面/弹窗/胶囊展开）
    const val ENTER_DAMPING = 0.82f
    const val ENTER_STIFFNESS = 380f
    // 呼吸光晕（思考中、语音聆听中、虚拟窗运行中）
    const val BREATH_PERIOD_MS = 2400
    const val BREATH_MIN_ALPHA = 0.18f
    const val BREATH_MAX_ALPHA = 0.55f
    // 顶部滑入（Toast/状态横幅）
    const val SLIDE_IN_MS = 260
    const val SLIDE_OUT_MS = 180
    // 选中发光
    const val GLOW_MS = 220
    val glowRadius: Dp = 14.dp
    // 列表交错入场
    const val STAGGER_MS = 28
    val EaseOutQuint = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)
    // 减少动效（系统“移除动画”开启时全部改 0）
    var reduceMotion: Boolean = false
}

/** 毛玻璃参数。 */
object OmegaGlass {
    val blurRadius: Dp = 24.dp      // API31+ RenderEffect
    const val FILL_ALPHA = 0.72f
    const val NOISE_ALPHA = 0.035f  // 细腻颗粒，避免“廉价渐变”
}

val LocalOmegaPalette = compositionLocalOf { OmegaPalette() }
