package com.omegabot.next.design

// 【新增】统一组件：页眉（圆形返回钮+大标题，仿“我的”页）、分组标题、分组容器、
// 列表行（暗图标砖+名+副+尾部）、药丸按钮（白底黑字=主操作；深灰描边=次操作）、
// 状态点、首页式搜索胶囊。所有新页面只用这些；旧页面逐步替换（见 docs 页面清单）。
// 不画任何“团子/包子”形象；图标只用细线 Material Symbols Rounded（宿主已带 icons-extended）。

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
fun OmegaPageHeader(title: String, onBack: (() -> Unit)?, trailing: @Composable RowScope.() -> Unit = {}) {
    val p = LocalOmegaPalette.current
    Column(Modifier.fillMaxWidth().padding(horizontal = OmegaSpace.m).padding(top = OmegaSpace.s)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (onBack != null) {
                val src = remember { MutableInteractionSource() }
                Box(
                    Modifier.size(40.dp).omegaPressScale(src).clip(CircleShape).background(p.surface2)
                        .clickable(src, null, onClick = onBack),
                    contentAlignment = Alignment.Center,
                ) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "返回", tint = p.ink, modifier = Modifier.size(20.dp)) }
            }
            Spacer(Modifier.weight(1f))
            trailing()
        }
        Spacer(Modifier.height(OmegaSpace.s))
        Text(title, color = p.ink, fontSize = OmegaType.pageTitle, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun OmegaSectionTitle(text: String, modifier: Modifier = Modifier) {
    val p = LocalOmegaPalette.current
    Text(text, color = p.ink2, fontSize = OmegaType.sectionTitle,
        modifier = modifier.padding(start = OmegaSpace.m + OmegaSpace.xxs, top = OmegaSpace.l, bottom = OmegaSpace.xs))
}

@Composable
fun OmegaGroup(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier.padding(horizontal = OmegaSpace.m).fillMaxWidth().omegaGroupCard(), content = content)
}

/** 暗图标砖：#242426 底，品牌色只作字/线色（patched52 定的规矩）。 */
@Composable
fun OmegaIconTile(icon: ImageVector? = null, letter: String? = null, tint: Color? = null) {
    val p = LocalOmegaPalette.current
    Box(Modifier.size(36.dp).clip(RoundedCornerShape(OmegaCorner.chip)).background(p.surface2),
        contentAlignment = Alignment.Center) {
        if (icon != null) Icon(icon, null, tint = tint ?: p.ink3, modifier = Modifier.size(20.dp))
        else if (letter != null) Text(letter.take(1), color = tint ?: p.ink3, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun OmegaRow(
    title: String,
    subtitle: String? = null,
    leading: @Composable () -> Unit = {},
    trailing: @Composable RowScope.() -> Unit = {},
    showDivider: Boolean = true,
    onClick: (() -> Unit)? = null,
) {
    val p = LocalOmegaPalette.current
    val src = remember { MutableInteractionSource() }
    Row(
        Modifier.fillMaxWidth().heightIn(min = OmegaSpace.rowMinHeight)
            .then(if (onClick != null) Modifier.clickable(src, null, onClick = onClick) else Modifier)
            .then(if (showDivider) Modifier.omegaHairlineBottom(OmegaSpace.m + 36.dp + OmegaSpace.s) else Modifier)
            .padding(horizontal = OmegaSpace.m, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        leading()
        Spacer(Modifier.width(OmegaSpace.s))
        Column(Modifier.weight(1f)) {
            // 标题完整不截断（163邮箱/UNED教育邮箱）：最多两行再省略
            Text(title, color = p.ink, fontSize = OmegaType.rowTitle, maxLines = 2, overflow = TextOverflow.Ellipsis)
            if (subtitle != null) Text(subtitle, color = p.ink2, fontSize = OmegaType.rowSub,
                maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Spacer(Modifier.width(OmegaSpace.xs))
        trailing()
    }
}

enum class PillKind { Primary, Secondary, Danger }

@Composable
fun OmegaPill(text: String, kind: PillKind = PillKind.Secondary, enabled: Boolean = true, onClick: () -> Unit) {
    val p = LocalOmegaPalette.current
    val src = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(OmegaCorner.capsule)
    val (bg, fg, stroke) = when (kind) {
        PillKind.Primary -> Triple(p.ink, p.bg, Color.Transparent)          // 白底黑字小药丸
        PillKind.Secondary -> Triple(p.surface2, p.ink, p.edge)             // 深灰描边
        PillKind.Danger -> Triple(p.surface2, p.bad, p.bad.copy(alpha = 0.4f))
    }
    Box(
        Modifier.omegaPressScale(src).clip(shape).background(if (enabled) bg else bg.copy(alpha = 0.4f))
            .border(OmegaStroke.hairline, stroke, shape)
            .clickable(src, null, enabled = enabled, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, color = fg, fontSize = OmegaType.rowSub, fontWeight = FontWeight.Medium, maxLines = 1) }
}

enum class Dot { Ok, Warn, Bad, Busy, Idle }

@Composable
fun OmegaStatusDot(dot: Dot) {
    val p = LocalOmegaPalette.current
    val c = when (dot) { Dot.Ok -> p.ok; Dot.Warn -> p.warn; Dot.Bad -> p.bad; Dot.Busy -> p.accent; Dot.Idle -> p.ink2 }
    Box(Modifier.size(14.dp).omegaBreathHalo(dot == Dot.Busy, c), contentAlignment = Alignment.Center) {
        Box(Modifier.size(7.dp).clip(CircleShape).background(c))
    }
}

/** 首页式搜索胶囊。 */
@Composable
fun OmegaSearchCapsule(value: String, onChange: (String) -> Unit, hint: String) {
    val p = LocalOmegaPalette.current
    val shape = RoundedCornerShape(OmegaCorner.bar)
    Row(
        Modifier.padding(horizontal = OmegaSpace.m).fillMaxWidth().height(44.dp).clip(shape)
            .background(p.surface2).border(OmegaStroke.hairline, p.edge.copy(alpha = 0.6f), shape)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Rounded.Search, null, tint = p.ink2, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(OmegaSpace.xs))
        Box(Modifier.weight(1f)) {
            if (value.isEmpty()) Text(hint, color = p.ink2, fontSize = OmegaType.rowSub)
            BasicTextField(value, onChange, singleLine = true, cursorBrush = SolidColor(p.accent),
                textStyle = TextStyle(color = p.ink, fontSize = OmegaType.rowTitle))
        }
    }
}
