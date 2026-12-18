package com.omega.app

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 功能页统一规范（设计稿质感）：页头 Hero、分组卡、彩色图标徽章、
 * 紧凑列表行、包子空状态、渐变按钮、进度条、开关。
 */

@Composable
fun FeaturePage(title: String, sub: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = DT.PagePad, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        PageHero(title, sub)
        content()
        Spacer(Modifier.height(32.dp))
    }
}

@Composable
fun SectionCard(
    title: String = "",
    sub: String = "",
    icon: OmegaIconKind? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        Modifier.fillMaxWidth().commercialCard().padding(DT.CardPad),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (title.isNotEmpty()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) {
                    IconBadge(icon, sizeDp = 36)
                    Spacer(Modifier.width(9.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text(title, color = DT.Ink, fontSize = DT.CardTitle,
                        fontWeight = FontWeight.Bold, lineHeight = DT.CardTitleLine)
                    if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted,
                        fontSize = 11.sp, lineHeight = 15.sp)
                }
            }
        }
        content()
    }
}

/**
 * 彩色渐变图标徽章：默认按 kind 哈希在蓝/绿/橙/紫/粉里选，白图标；
 * 调用方显式传 tint（状态色）时用该色渐变。
 */
@Composable
fun IconBadge(kind: OmegaIconKind, tint: Color = OmegaTokens.Accent, sizeDp: Int = DT.BadgeSize) {
    val radius = DT.BadgeRadius
    Box(
        Modifier.size(sizeDp.dp).clip(RoundedCornerShape(radius.dp)).background(DT.FillSoft).border(1.dp, DT.Stroke, RoundedCornerShape(radius.dp)),
        contentAlignment = Alignment.Center
    ) { OmegaIcon(kind, DT.Ink, if (sizeDp >= DT.BadgeSize) DT.BadgeIcon else (sizeDp * 0.56f).toInt()) }
}

@Composable
fun StatusPill(text: String, ok: Boolean = true) {
    val c = if (ok) OmegaTokens.Mint else OmegaTokens.Muted
    Row(
        Modifier.clip(RoundedCornerShape(50)).background(c.copy(alpha = 0.10f))
            .padding(horizontal = 8.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(5.dp).clip(CircleShape).background(c))
        Spacer(Modifier.width(4.dp))
        Text(text, color = c, fontSize = 10.sp, fontWeight = FontWeight.Medium,
            lineHeight = 13.sp, maxLines = 1)
    }
}

/** 分组列表卡：行与行之间细分隔线，整组一个圆角白卡。 */
@Composable
fun GroupCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxWidth().commercialCard()
    ) { content() }
}

@Composable
fun DividerLine() {
    Box(Modifier.fillMaxWidth().padding(start = DT.DividerInset).height(1.dp)
        .background(DT.Divider.copy(alpha = 0.55f)))
}

@Composable
fun ListRow(
    kind: OmegaIconKind,
    title: String,
    sub: String = "",
    status: String = "",
    statusOk: Boolean = true,
    showChevron: Boolean = true,
    tint: Color = OmegaTokens.Accent,
    onClick: (() -> Unit)? = null
) {
    var m = Modifier.fillMaxWidth()
    if (onClick != null) m = m.pressScale { onClick() }
    Row(
        m.padding(horizontal = DT.RowPadH, vertical = DT.RowPadV)
            .semantics { contentDescription = title },
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(kind, tint, DT.BadgeSize)
        Spacer(Modifier.width(DT.IconGap))
        Column(Modifier.weight(1f)) {
            Text(title, color = DT.Ink, fontSize = DT.RowTitle,
                fontWeight = FontWeight.Medium, lineHeight = DT.RowTitleLine)
            if (sub.isNotEmpty()) Text(sub, color = DT.Secondary,
                fontSize = DT.RowSub, lineHeight = DT.RowSubLine)
        }
        if (status.isNotEmpty()) {
            Spacer(Modifier.width(8.dp))
            StatusPill(status, statusOk)
        }
        if (showChevron && onClick != null) {
            Spacer(Modifier.width(5.dp))
            Text("›", color = DT.Tertiary, fontSize = 20.sp)
        }
    }
}

@Composable
fun EmptyState(
    kind: OmegaIconKind,
    title: String,
    sub: String,
    actionLabel: String = "",
    onAction: (() -> Unit)? = null
) {
    Column(
        Modifier.fillMaxWidth().commercialCard().background(DT.Card)
            .padding(horizontal = 20.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        BunAvatar(36)
        Text(title, color = DT.Ink, fontSize = DT.CardTitle, fontWeight = FontWeight.Bold, lineHeight = DT.CardTitleLine)
        Text(sub, color = DT.Secondary, fontSize = 13.sp, lineHeight = 18.sp)
        if (actionLabel.isNotEmpty() && onAction != null) {
            Spacer(Modifier.height(4.dp))
            PrimaryButton(actionLabel, Modifier.fillMaxWidth(0.7f)) { onAction() }
        }
    }
}

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 42.dp).clip(RoundedCornerShape(50))
            .background(if (enabled) Color(0xFF8B7CF6) else OmegaTokens.Muted.copy(alpha = 0.5f))
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 18.dp, vertical = 10.dp)
            .semantics { contentDescription = text },
        contentAlignment = Alignment.Center
    ) { Text(text, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SecondaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 42.dp).clip(RoundedCornerShape(50)).background(DT.Card)
            .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(50))
            .clickable { onClick() }.padding(horizontal = 18.dp, vertical = 10.dp)
            .semantics { contentDescription = text },
        contentAlignment = Alignment.Center
    ) { Text(text, color = OmegaTokens.Ink, fontSize = 14.sp, fontWeight = FontWeight.Medium) }
}

@Composable
fun DangerButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 42.dp).clip(RoundedCornerShape(50))
            .background(OmegaTokens.Pink.copy(alpha = 0.10f))
            .border(1.dp, OmegaTokens.Pink.copy(alpha = 0.25f), RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp)
            .semantics { contentDescription = text },
        contentAlignment = Alignment.Center
    ) { Text(text, color = OmegaTokens.Pink, fontSize = 14.sp, fontWeight = FontWeight.Medium) }
}

@Composable
fun ButtonRow(primary: String, secondary: String, onPrimary: () -> Unit, onSecondary: () -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
        SecondaryButton(secondary, Modifier.weight(1f)) { onSecondary() }
        PrimaryButton(primary, Modifier.weight(1f)) { onPrimary() }
    }
}

/** 结果/错误提示条：成功绿、失败粉，带图标。 */
@Composable
fun NoteBar(text: String, isError: Boolean = false) {
    if (text.isBlank()) return
    val c = if (isError) OmegaTokens.Pink else OmegaTokens.Mint
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(c.copy(alpha = 0.09f))
            .border(1.dp, c.copy(alpha = 0.14f), RoundedCornerShape(14.dp))
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OmegaIcon(if (isError) OmegaIconKind.Reminder else OmegaIconKind.Check, c, 18)
        Spacer(Modifier.width(8.dp))
        Text(text, color = OmegaTokens.Ink, fontSize = 12.sp, lineHeight = 17.sp,
            modifier = Modifier.weight(1f))
    }
}

@Composable
fun LoadingRow(text: String) {
    Row(
        Modifier.fillMaxWidth().commercialCard(14)
            .padding(horizontal = 12.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CircularProgressIndicator(Modifier.size(18.dp), color = OmegaTokens.Accent, strokeWidth = 2.5.dp)
        Spacer(Modifier.width(9.dp))
        Text(text, color = OmegaTokens.Muted, fontSize = 13.sp)
    }
}

@Composable
fun GroupTitle(text: String) {
    Text(
        text, color = DT.Secondary, fontSize = DT.SectionLabel, lineHeight = DT.SectionLabelLine,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(start = 4.dp, top = 8.dp)
    )
}

/** 设计稿进度条：浅轨 + 渐变填充。progress 0f..1f。 */
@Composable
fun ProgressBar(progress: Float, modifier: Modifier = Modifier, color: Color = OmegaTokens.Accent) {
    val frac = progress.coerceIn(0f, 1f)
    Box(
        modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(50))
            .background(Color(0xFFEFE9DC))
            .semantics { contentDescription = "进度 ${(frac * 100).toInt()}%" }
    ) {
        if (frac > 0f) {
            Box(
                Modifier.fillMaxWidth(frac).height(6.dp).clip(RoundedCornerShape(50))
                    .background(
                        if (color == OmegaTokens.Accent) Brush.horizontalGradient(listOf(OmegaTokens.Ink, OmegaTokens.Ink))
                        else Brush.horizontalGradient(listOf(color, color.copy(alpha = 0.65f)))
                    )
            )
        }
    }
}

/** 设计稿开关：开=蓝渐变胶囊白钮，关=浅灰胶囊。 */
@Composable
fun OmegaSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val knobX by animateDpAsState(
        if (checked) 19.dp else 0.dp,
        spring(dampingRatio = 0.75f, stiffness = 500f), label = "switchKnob"
    )
    Box(
        modifier.size(width = 46.dp, height = 27.dp)
            .clip(RoundedCornerShape(50)).background(when { !enabled -> Color(0xFFEFE9DC); checked -> OmegaTokens.Ink; else -> Color(0xFFE7DFCF) })
            .clickable(enabled = enabled) { onCheckedChange(!checked) }
            .padding(2.5.dp)
            .semantics { contentDescription = if (checked) "开关，已开启" else "开关，已关闭" }
    ) {
        Box(
            Modifier.offset(x = knobX).size(22.dp)
                .shadow(3.dp, CircleShape, ambientColor = Color.Black.copy(alpha = 0.18f))
                .clip(CircleShape).background(DT.Card)
        )
    }
}
