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
            .padding(horizontal = 14.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp)
    ) {
        PageHero(title, sub)
        content()
        Spacer(Modifier.height(10.dp))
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
        Modifier.fillMaxWidth().commercialCard(22).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        if (title.isNotEmpty()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) {
                    IconBadge(icon, sizeDp = 34)
                    Spacer(Modifier.width(9.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text(title, color = OmegaTokens.Ink, fontSize = 15.sp,
                        fontWeight = FontWeight.Bold, lineHeight = 19.sp)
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
fun IconBadge(kind: OmegaIconKind, tint: Color = OmegaTokens.Accent, sizeDp: Int = 38) {
    val brush = if (tint != OmegaTokens.Accent) {
        Brush.linearGradient(listOf(tint, tint.copy(alpha = 0.72f)))
    } else {
        val idx = (kind.name.hashCode() and Int.MAX_VALUE) % FixedAssets.BadgeBrushes.size
        FixedAssets.BadgeBrushes[idx]
    }
    val radius = (sizeDp * 0.34f).toInt().coerceAtLeast(8)
    Box(
        Modifier.size(sizeDp.dp)
            .shadow(4.dp, RoundedCornerShape(radius.dp),
                ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.22f))
            .clip(RoundedCornerShape(radius.dp)).background(brush),
        contentAlignment = Alignment.Center
    ) { OmegaIcon(kind, Color.White, (sizeDp * 0.56f).toInt()) }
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
        Modifier.fillMaxWidth().commercialCard(22)
    ) { content() }
}

@Composable
fun DividerLine() {
    Box(Modifier.fillMaxWidth().padding(start = 58.dp).height(1.dp)
        .background(OmegaTokens.Stroke.copy(alpha = 0.7f)))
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
    if (onClick != null) m = m.clickable { onClick() }
    Row(
        m.padding(horizontal = 12.dp, vertical = 9.dp)
            .semantics { contentDescription = title },
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(kind, tint, 36)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = OmegaTokens.Ink, fontSize = 14.sp,
                fontWeight = FontWeight.Medium, lineHeight = 18.sp)
            if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted,
                fontSize = 11.sp, lineHeight = 15.sp)
        }
        if (status.isNotEmpty()) {
            Spacer(Modifier.width(8.dp))
            StatusPill(status, statusOk)
        }
        if (showChevron && onClick != null) {
            Spacer(Modifier.width(5.dp))
            Text("›", color = OmegaTokens.Muted.copy(alpha = 0.7f), fontSize = 18.sp)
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
        Modifier.fillMaxWidth().commercialCard(22)
            .padding(horizontal = 18.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        BunAvatar(64)
        Text(title, color = OmegaTokens.Ink, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Text(sub, color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        if (actionLabel.isNotEmpty() && onAction != null) {
            Spacer(Modifier.height(3.dp))
            PrimaryButton(actionLabel, Modifier.fillMaxWidth(0.7f)) { onAction() }
        }
    }
}

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 44.dp)
            .shadow(if (enabled) 6.dp else 0.dp, RoundedCornerShape(16.dp),
                ambientColor = OmegaTokens.Accent.copy(alpha = 0.35f))
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (enabled) FixedAssets.PrimaryBrush
                else androidx.compose.ui.graphics.SolidColor(OmegaTokens.Muted.copy(alpha = 0.5f))
            )
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 16.dp, vertical = 11.dp)
            .semantics { contentDescription = text },
        contentAlignment = Alignment.Center
    ) { Text(text, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold) }
}

@Composable
fun SecondaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 44.dp)
            .shadow(3.dp, RoundedCornerShape(16.dp),
                ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.08f))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.96f))
            .border(1.dp, Color(0xFFDCE6F2), RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 11.dp)
            .semantics { contentDescription = text },
        contentAlignment = Alignment.Center
    ) { Text(text, color = OmegaTokens.Ink, fontSize = 14.sp, fontWeight = FontWeight.Medium) }
}

@Composable
fun DangerButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 44.dp).clip(RoundedCornerShape(16.dp))
            .background(OmegaTokens.Pink.copy(alpha = 0.10f))
            .border(1.dp, OmegaTokens.Pink.copy(alpha = 0.18f), RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 11.dp)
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
            .padding(horizontal = 12.dp, vertical = 10.dp),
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
        text, color = OmegaTokens.Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(start = 4.dp, top = 2.dp)
    )
}

/** 设计稿进度条：浅轨 + 渐变填充。progress 0f..1f。 */
@Composable
fun ProgressBar(progress: Float, modifier: Modifier = Modifier, color: Color = OmegaTokens.Accent) {
    val frac = progress.coerceIn(0f, 1f)
    Box(
        modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50))
            .background(Color(0xFFE6EDF7))
            .semantics { contentDescription = "进度 ${(frac * 100).toInt()}%" }
    ) {
        if (frac > 0f) {
            Box(
                Modifier.fillMaxWidth(frac).height(8.dp).clip(RoundedCornerShape(50))
                    .background(
                        if (color == OmegaTokens.Accent) FixedAssets.PrimaryBrush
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
            .shadow(if (checked && enabled) 4.dp else 0.dp, RoundedCornerShape(50),
                ambientColor = OmegaTokens.Accent.copy(alpha = 0.35f))
            .clip(RoundedCornerShape(50))
            .background(
                when {
                    !enabled -> androidx.compose.ui.graphics.SolidColor(Color(0xFFE1E7F0))
                    checked -> FixedAssets.PrimaryBrush
                    else -> androidx.compose.ui.graphics.SolidColor(Color(0xFFD8E1EE))
                }
            )
            .clickable(enabled = enabled) { onCheckedChange(!checked) }
            .padding(2.5.dp)
            .semantics { contentDescription = if (checked) "开关，已开启" else "开关，已关闭" }
    ) {
        Box(
            Modifier.offset(x = knobX).size(22.dp)
                .shadow(3.dp, CircleShape, ambientColor = Color.Black.copy(alpha = 0.18f))
                .clip(CircleShape).background(Color.White)
        )
    }
}
