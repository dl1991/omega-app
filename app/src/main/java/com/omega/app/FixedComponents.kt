package com.omega.app

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 固定资产（只写一次，全页共用）：
 * 包子形象 / 底部五页 / 头顶毛玻璃 / 商业级卡片 / 页头 Hero / 统计卡。
 * 设计稿质感：包子 3D 大图、浅蓝奶油渐变光晕、大圆角软阴影、
 * 高密度卡片、精致彩色图标徽章。子页只填内容，不再各画一套。
 */
object FixedAssets {
    val Cream = Color(0xFFF7F3EC)
    val CreamDeep = Color(0xFFEDE6DA)
    val Sky = Color(0xFFF1ECE3)
    val SkyDeep = Color(0xFFE7E0D4)
    val CardRadius = 18.dp
    val HeroBrush = Brush.linearGradient(
        listOf(Color(0xFFF1ECE3), Color(0xFFF7F3EC), Color(0xFFF7F3EC))
    )
    val PrimaryBrush = Brush.horizontalGradient(listOf(Color(0xFF1A1714), Color(0xFF1A1714)))
    val FrostBrush = Brush.linearGradient(
        listOf(Color(0xF7FFFFFF), Color(0xF2FFFFFF), Color(0xF2FAF8F4))
    )
    /** 彩色图标徽章渐变：蓝 / 绿 / 橙 / 紫 / 粉。 */
    val BadgeBrushes = listOf(
        Brush.linearGradient(listOf(Color(0xFFF1ECE3), Color(0xFFF1ECE3))),
        Brush.linearGradient(listOf(Color(0xFFF1ECE3), Color(0xFFF1ECE3))),
        Brush.linearGradient(listOf(Color(0xFFF1ECE3), Color(0xFFF1ECE3))),
        Brush.linearGradient(listOf(Color(0xFFF1ECE3), Color(0xFFF1ECE3))),
        Brush.linearGradient(listOf(Color(0xFFF1ECE3), Color(0xFFF1ECE3)))
    )
}

/** 按标题选包子 3D 资产：邮箱 / 插件 / 定时提醒各一张，其余挥手包子。 */
fun bunAssetFor(title: String): Int = when {
    title.contains("邮箱") || title.contains("邮件") || title.contains("接码") -> R.drawable.bun_mail
    title.contains("插件") -> R.drawable.bun_plugin
    title.contains("定时") || title.contains("提醒") || title.contains("闹钟") ||
        title.contains("日程") -> R.drawable.bun_clock
    else -> R.drawable.bun_wave
}

/** 固定包子形象：bun_wave 3D 图圆形裁切，全页同一资产，永不变样。 */
@Composable
fun BunAvatar(sizeDp: Int = 40, radiusDp: Int = 14) {
    // radiusDp 保留兼容旧调用；形象统一圆形裁切
    Image(
        painter = painterResource(R.drawable.bun_wave),
        contentDescription = "Omega 包子",
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(sizeDp.dp).clip(CircleShape).border(1.dp, Color(0xFFE7E0D4), CircleShape)
            .semantics { contentDescription = "Omega 包子头像" }
    )
}

/** 包子 3D 大图：按标题选资产，圆角融合（图片自带浅蓝渐变底）。 */
@Composable
fun BunHero(title: String, sizeDp: Int = 104) {
    Image(
        painter = painterResource(bunAssetFor(title)),
        contentDescription = "Omega 包子",
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(sizeDp.dp).clip(RoundedCornerShape(18.dp)).border(1.dp, Color(0xFFE7E0D4), RoundedCornerShape(18.dp))
            .semantics { contentDescription = "Omega 包子大图" }
    )
}

/** 商业级白卡：96% 白、大圆角、软阴影、细描边。 */
fun Modifier.commercialCard(radius: Int = 18): Modifier = this
    .shadow(1.dp, RoundedCornerShape(radius.dp), ambientColor = Color(0xFF1A1714).copy(alpha = 0.05f), spotColor = Color(0xFF1A1714).copy(alpha = 0.04f))
    .clip(RoundedCornerShape(radius.dp))
    .background(Color.White)
    .border(1.dp, Color(0xFFE9E2D6), RoundedCornerShape(radius.dp))
    .background(Color.White.copy(alpha = 0.96f))
    .border(1.dp, Color(0xFFE9E2D6), RoundedCornerShape(radius.dp))

/** 页头（B极简）：小包子 + 大标题 + 副题，白底留白，无渐变大卡。 */
@Composable
fun PageHero(title: String, sub: String, badge: String = "") {
    Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically) {
        BunAvatar(44)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(title, color = OmegaTokens.Ink, fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold, lineHeight = 28.sp, maxLines = 1)
                if (badge.isNotEmpty()) {
                    Spacer(Modifier.width(8.dp))
                    Box(Modifier.clip(RoundedCornerShape(50)).background(Color(0xFFF1ECE3))
                        .padding(horizontal = 8.dp, vertical = 2.dp)) {
                        Text(badge, color = OmegaTokens.Muted, fontSize = 10.sp, lineHeight = 14.sp)
                    }
                }
            }
            if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted, fontSize = 12.sp,
                lineHeight = 17.sp, maxLines = 1)
        }
    }
}

/** 三统计卡行：彩色图标徽章 + 大数字，高密度（插件/邮箱/定时设计稿同款）。 */
@Composable
fun StatRow(stats: List<Triple<String, String, String>>) {
    val kinds = listOf(OmegaIconKind.Check, OmegaIconKind.Clock, OmegaIconKind.Skill)
    val tints = listOf(OmegaTokens.Accent, OmegaTokens.Mint, Color(0xFFA87A3F))
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        stats.take(3).forEachIndexed { i, (label, value, sub) ->
            Column(
                Modifier.weight(1f).commercialCard(18)
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(28.dp).clip(RoundedCornerShape(9.dp)).background(Color(0xFFF1ECE3)),
                        contentAlignment = Alignment.Center
                    ) { OmegaIcon(kinds[i % 3], OmegaTokens.Ink, 15) }
                    Spacer(Modifier.width(6.dp))
                    Text(label, color = OmegaTokens.Muted, fontSize = 11.sp,
                        lineHeight = 14.sp, maxLines = 1)
                }
                Text(value, color = OmegaTokens.Ink, fontSize = 17.sp,
                    fontWeight = FontWeight.Bold, lineHeight = 20.sp, maxLines = 1)
                Text(sub, color = tints[i % 3], fontSize = 11.sp,
                    fontWeight = FontWeight.Medium, lineHeight = 14.sp, maxLines = 1)
            }
        }
    }
}

/** 头顶透明毛玻璃模型块：对话页固定件，带上下文/状态小标签。 */
@Composable
fun FrostedModelBlock(provider: String, model: String, status: String, ok: Boolean?, onAction: (() -> Unit)? = null, actionLabel: String = "") {
    val stateColor = when (ok) {
        true -> OmegaTokens.Mint; false -> Color(0xFFB03A2E); else -> Color(0xFFA87A3F)
    }
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(FixedAssets.FrostBrush)
            .border(1.dp, Color(0xFFE7E0D4), RoundedCornerShape(18.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BunAvatar(38)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("当前模型", color = OmegaTokens.Muted, fontSize = 10.sp, lineHeight = 13.sp)
                Spacer(Modifier.width(6.dp))
                Row(
                    Modifier.clip(RoundedCornerShape(50))
                        .background(stateColor.copy(alpha = 0.12f))
                        .padding(horizontal = 7.dp, vertical = 1.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(5.dp).clip(CircleShape).background(stateColor))
                    Spacer(Modifier.width(4.dp))
                    Text(status, color = stateColor, fontSize = 10.sp,
                        fontWeight = FontWeight.Bold, lineHeight = 13.sp, maxLines = 1)
                }
            }
            Text(model, color = OmegaTokens.Ink, fontSize = 14.sp,
                fontWeight = FontWeight.Bold, lineHeight = 19.sp, maxLines = 1)
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                listOf(provider, "上下文自动").forEach { tag ->
                    if (tag.isNotBlank()) {
                        Box(
                            Modifier.clip(RoundedCornerShape(50))
                                .background(Color.White.copy(alpha = 0.75f))
                                .border(1.dp, Color(0xFFE7E0D4), RoundedCornerShape(50))
                                .padding(horizontal = 7.dp, vertical = 1.dp)
                        ) {
                            Text(tag, color = OmegaTokens.Muted, fontSize = 10.sp,
                                lineHeight = 13.sp, maxLines = 1)
                        }
                    }
                }
            }
        }
        if (onAction != null && actionLabel.isNotEmpty()) {
            Spacer(Modifier.width(8.dp))
            Box(Modifier.clip(RoundedCornerShape(50)).background(OmegaTokens.Ink)
                    .clickable { onAction() }.padding(horizontal = 11.dp, vertical = 6.dp)
                    .semantics { contentDescription = actionLabel }
            ) {
                Text(actionLabel, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** 固定底部五页（B极简）：白底发丝线，细线图标，选中米灰胶囊+黑点。 */
@Composable
fun FixedBottomNav(tab: Int, onTab: (Int) -> Unit) {
    val tabs = listOf(
        Triple("对话", OmegaIconKind.Chat, 0), Triple("事项", OmegaIconKind.Tasks, 1),
        Triple("文件", OmegaIconKind.Files, 2), Triple("信息茧房", OmegaIconKind.Cocoon, 3),
        Triple("我的", OmegaIconKind.Mine, 4))
    Column(Modifier.fillMaxWidth().background(Color.White).navigationBarsPadding()) {
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFE7E0D4)))
        Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly) {
            tabs.forEach { (label, kind, idx) ->
                val on = tab == idx
                Column(
                    Modifier.weight(1f).clip(RoundedCornerShape(16.dp))
                        .background(if (on) Color(0xFFF1ECE3) else Color.Transparent)
                        .clickable { onTab(idx) }.padding(vertical = 5.dp)
                        .semantics { contentDescription = label + "页" },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    OmegaIcon(kind, if (on) OmegaTokens.Ink else OmegaTokens.Muted, 21)
                    Text(label, color = if (on) OmegaTokens.Ink else OmegaTokens.Muted,
                        fontSize = 11.sp, lineHeight = 15.sp,
                        fontWeight = if (on) FontWeight.SemiBold else FontWeight.Normal, maxLines = 1)
                    Box(Modifier.size(4.dp).clip(CircleShape)
                        .background(if (on) OmegaTokens.Ink else Color.Transparent))
                }
            }
        }
    }
}
