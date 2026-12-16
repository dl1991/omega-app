package com.omega.app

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 2.3.0 功能页统一规范：页头、分组卡、列表行、空状态、主次按钮、状态标签。 */

@Composable
fun FeaturePage(title: String, sub: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column {
            Text(title, color = OmegaTokens.Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            if (sub.isNotEmpty()) {
                Spacer(Modifier.height(3.dp))
                Text(sub, color = OmegaTokens.Muted, fontSize = 13.sp, lineHeight = 18.sp)
            }
        }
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
        Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(20.dp)).clip(RoundedCornerShape(20.dp)).background(OmegaTokens.Glass)
            .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(20.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (title.isNotEmpty()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) {
                    IconBadge(icon)
                    Spacer(Modifier.width(10.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text(title, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                }
            }
        }
        content()
    }
}

@Composable
fun IconBadge(kind: OmegaIconKind, tint: Color = OmegaTokens.Accent, sizeDp: Int = 38) {
    Box(
        Modifier.size(sizeDp.dp).clip(RoundedCornerShape(12.dp))
            .background(tint.copy(alpha = 0.10f)),
        contentAlignment = Alignment.Center
    ) { OmegaIcon(kind, tint, (sizeDp * 0.58f).toInt()) }
}

@Composable
fun StatusPill(text: String, ok: Boolean = true) {
    val c = if (ok) OmegaTokens.Mint else OmegaTokens.Muted
    Row(
        Modifier.clip(RoundedCornerShape(50)).background(c.copy(alpha = 0.10f))
            .padding(horizontal = 9.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(6.dp).clip(CircleShape).background(c))
        Spacer(Modifier.width(5.dp))
        Text(text, color = c, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    }
}

/** 分组列表卡：行与行之间细分隔线，整组一个圆角白卡。 */
@Composable
fun GroupCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(20.dp)).clip(RoundedCornerShape(20.dp)).background(OmegaTokens.Glass)
            .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(20.dp))
    ) { content() }
}

@Composable
fun DividerLine() {
    Box(Modifier.fillMaxWidth().padding(start = 64.dp).height(1.dp).background(OmegaTokens.Stroke.copy(alpha = 0.7f)))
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
        m.padding(horizontal = 14.dp, vertical = 12.dp)
            .semantics { contentDescription = title },
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(kind, tint)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = OmegaTokens.Ink, fontSize = 15.sp, fontWeight = FontWeight.Medium, lineHeight = 20.sp)
            if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }
        if (status.isNotEmpty()) {
            Spacer(Modifier.width(8.dp))
            StatusPill(status, statusOk)
        }
        if (showChevron && onClick != null) {
            Spacer(Modifier.width(6.dp))
            Text("›", color = OmegaTokens.Muted, fontSize = 20.sp)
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
        Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(20.dp)).clip(RoundedCornerShape(20.dp)).background(OmegaTokens.Glass)
            .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(20.dp))
            .padding(horizontal = 20.dp, vertical = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        IconBadge(kind, OmegaTokens.Muted, 52)
        Text(title, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Text(sub, color = OmegaTokens.Muted, fontSize = 13.sp, lineHeight = 19.sp)
        if (actionLabel.isNotEmpty() && onAction != null) {
            Spacer(Modifier.height(4.dp))
            PrimaryButton(actionLabel, Modifier.fillMaxWidth(0.7f)) { onAction() }
        }
    }
}

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 46.dp).clip(RoundedCornerShape(14.dp))
            .background(if (enabled) OmegaTokens.Accent else OmegaTokens.Muted.copy(alpha = 0.5f))
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 18.dp, vertical = 12.dp)
            .semantics { contentDescription = text },
        contentAlignment = Alignment.Center
    ) { Text(text, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold) }
}

@Composable
fun SecondaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 46.dp).clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFEEF2F8))
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 12.dp)
            .semantics { contentDescription = text },
        contentAlignment = Alignment.Center
    ) { Text(text, color = OmegaTokens.Ink, fontSize = 15.sp, fontWeight = FontWeight.Medium) }
}

@Composable
fun DangerButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 46.dp).clip(RoundedCornerShape(14.dp))
            .background(OmegaTokens.Pink.copy(alpha = 0.10f))
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 12.dp)
            .semantics { contentDescription = text },
        contentAlignment = Alignment.Center
    ) { Text(text, color = OmegaTokens.Pink, fontSize = 15.sp, fontWeight = FontWeight.Medium) }
}

@Composable
fun ButtonRow(primary: String, secondary: String, onPrimary: () -> Unit, onSecondary: () -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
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
            .padding(horizontal = 14.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OmegaIcon(if (isError) OmegaIconKind.Reminder else OmegaIconKind.Check, c, 20)
        Spacer(Modifier.width(9.dp))
        Text(text, color = OmegaTokens.Ink, fontSize = 13.sp, lineHeight = 19.sp, modifier = Modifier.weight(1f))
    }
}

@Composable
fun LoadingRow(text: String) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(OmegaTokens.Glass)
            .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CircularProgressIndicator(Modifier.size(20.dp), color = OmegaTokens.Accent, strokeWidth = 2.5.dp)
        Spacer(Modifier.width(10.dp))
        Text(text, color = OmegaTokens.Muted, fontSize = 14.sp)
    }
}

@Composable
fun GroupTitle(text: String) {
    Text(
        text, color = OmegaTokens.Muted, fontSize = 13.sp, fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(start = 4.dp, top = 2.dp)
    )
}
