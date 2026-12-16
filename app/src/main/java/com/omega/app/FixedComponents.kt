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
    val Cream = Color(0xFFFFF3DF)
    val CreamDeep = Color(0xFFFFE3B8)
    val Sky = Color(0xFFDCEBFF)
    val SkyDeep = Color(0xFFB9D6FF)
    val CardRadius = 22.dp
    val HeroBrush = Brush.linearGradient(
        listOf(Color(0xFFCFE4FF), Color(0xFFEFF5FF), Color(0xFFFFF1DA))
    )
    val PrimaryBrush = Brush.horizontalGradient(listOf(Color(0xFF2E7CF6), Color(0xFF5AA2FF)))
    val FrostBrush = Brush.linearGradient(
        listOf(Color(0xF7FFFFFF), Color(0xEAF2F8FF), Color(0xEAFFF3DF))
    )
    /** 彩色图标徽章渐变：蓝 / 绿 / 橙 / 紫 / 粉。 */
    val BadgeBrushes = listOf(
        Brush.linearGradient(listOf(Color(0xFF2E7CF6), Color(0xFF63A8FF))),
        Brush.linearGradient(listOf(Color(0xFF0E9F7A), Color(0xFF35C79B))),
        Brush.linearGradient(listOf(Color(0xFFF08A24), Color(0xFFFFB25E))),
        Brush.linearGradient(listOf(Color(0xFF7C5CFC), Color(0xFFA58BFF))),
        Brush.linearGradient(listOf(Color(0xFFE85D8A), Color(0xFFFF8FB3)))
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
        modifier = Modifier.size(sizeDp.dp)
            .shadow(4.dp, CircleShape, ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.18f),
                spotColor = Color(0xFF2E7CF6).copy(alpha = 0.14f))
            .clip(CircleShape)
            .border(1.5.dp, Color.White.copy(alpha = 0.9f), CircleShape)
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
        modifier = Modifier.size(sizeDp.dp)
            .shadow(6.dp, RoundedCornerShape(24.dp),
                ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.16f),
                spotColor = Color(0xFF2E7CF6).copy(alpha = 0.12f))
            .clip(RoundedCornerShape(24.dp))
            .border(1.dp, Color.White.copy(alpha = 0.75f), RoundedCornerShape(24.dp))
            .semantics { contentDescription = "Omega 包子大图" }
    )
}

/** 商业级白卡：96% 白、大圆角、软阴影、细描边。 */
fun Modifier.commercialCard(radius: Int = 22): Modifier = this
    .shadow(9.dp, RoundedCornerShape(radius.dp),
        ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.08f),
        spotColor = Color(0xFF2E7CF6).copy(alpha = 0.10f))
    .clip(RoundedCornerShape(radius.dp))
    .background(Color.White.copy(alpha = 0.96f))
    .border(1.dp, Color(0xFFE8EEF7), RoundedCornerShape(radius.dp))

/** 页头 Hero（设计稿式）：渐变 + 光晕圆，左大标题/副题/badge，右包子 3D 大图。 */
@Composable
fun PageHero(title: String, sub: String, badge: String = "") {
    Box(
        Modifier.fillMaxWidth().height(118.dp)
            .shadow(10.dp, RoundedCornerShape(26.dp),
                ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.12f),
                spotColor = Color(0xFF2E7CF6).copy(alpha = 0.10f))
            .clip(RoundedCornerShape(26.dp)).background(FixedAssets.HeroBrush)
            .border(1.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(26.dp))
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawCircle(Color.White.copy(alpha = 0.45f), size.width * 0.20f,
                Offset(size.width * 0.86f, -size.height * 0.25f))
            drawCircle(Color(0xFFB9D6FF).copy(alpha = 0.40f), size.width * 0.16f,
                Offset(size.width * 0.55f, size.height * 1.05f))
            drawCircle(Color(0xFFFFE3B8).copy(alpha = 0.45f), size.width * 0.13f,
                Offset(size.width * 0.08f, -size.height * 0.30f))
            drawCircle(Color.White.copy(alpha = 0.55f), 5f,
                Offset(size.width * 0.62f, size.height * 0.28f))
            drawCircle(Color.White.copy(alpha = 0.45f), 4f,
                Offset(size.width * 0.40f, size.height * 0.72f))
        }
        Row(
            Modifier.fillMaxSize().padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                if (badge.isNotEmpty()) {
                    Row(
                        Modifier.clip(RoundedCornerShape(50))
                            .background(Color.White.copy(alpha = 0.82f))
                            .border(1.dp, Color.White.copy(alpha = 0.9f), RoundedCornerShape(50))
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(5.dp).clip(CircleShape).background(OmegaTokens.Accent))
                        Spacer(Modifier.width(5.dp))
                        Text(badge, color = OmegaTokens.Accent, fontSize = 10.sp,
                            fontWeight = FontWeight.Bold, lineHeight = 13.sp)
                    }
                    Spacer(Modifier.height(5.dp))
                }
                Text(title, color = OmegaTokens.Ink, fontSize = 23.sp,
                    fontWeight = FontWeight.Bold, lineHeight = 28.sp, maxLines = 1)
                if (sub.isNotEmpty()) {
                    Spacer(Modifier.height(2.dp))
                    Text(sub, color = OmegaTokens.Muted, fontSize = 12.sp,
                        lineHeight = 16.sp, maxLines = 2)
                }
            }
            Spacer(Modifier.width(6.dp))
            BunHero(title, 102)
        }
    }
}

/** 三统计卡行：彩色图标徽章 + 大数字，高密度（插件/邮箱/定时设计稿同款）。 */
@Composable
fun StatRow(stats: List<Triple<String, String, String>>) {
    val kinds = listOf(OmegaIconKind.Check, OmegaIconKind.Clock, OmegaIconKind.Skill)
    val tints = listOf(OmegaTokens.Accent, OmegaTokens.Mint, Color(0xFFD98A1F))
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        stats.take(3).forEachIndexed { i, (label, value, sub) ->
            Column(
                Modifier.weight(1f).commercialCard(18)
                    .padding(horizontal = 11.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(26.dp)
                            .shadow(4.dp, RoundedCornerShape(9.dp),
                                ambientColor = tints[i % 3].copy(alpha = 0.35f))
                            .clip(RoundedCornerShape(9.dp))
                            .background(FixedAssets.BadgeBrushes[i % 3]),
                        contentAlignment = Alignment.Center
                    ) { OmegaIcon(kinds[i % 3], Color.White, 15) }
                    Spacer(Modifier.width(6.dp))
                    Text(label, color = OmegaTokens.Muted, fontSize = 11.sp,
                        lineHeight = 14.sp, maxLines = 1)
                }
                Text(value, color = OmegaTokens.Ink, fontSize = 21.sp,
                    fontWeight = FontWeight.Bold, lineHeight = 25.sp, maxLines = 1)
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
        true -> OmegaTokens.Mint; false -> Color(0xFFD64545); else -> Color(0xFFD98A1F)
    }
    Row(
        Modifier.fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(22.dp),
                ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.10f),
                spotColor = Color(0xFF2E7CF6).copy(alpha = 0.08f))
            .clip(RoundedCornerShape(22.dp)).background(FixedAssets.FrostBrush)
            .border(1.dp, Color.White.copy(alpha = 0.9f), RoundedCornerShape(22.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BunAvatar(44)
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
            Text(model, color = OmegaTokens.Ink, fontSize = 15.sp,
                fontWeight = FontWeight.Bold, lineHeight = 19.sp, maxLines = 1)
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                listOf(provider, "上下文自动").forEach { tag ->
                    if (tag.isNotBlank()) {
                        Box(
                            Modifier.clip(RoundedCornerShape(50))
                                .background(Color.White.copy(alpha = 0.75f))
                                .border(1.dp, Color(0xFFE3EAF5), RoundedCornerShape(50))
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
            Box(
                Modifier.shadow(5.dp, RoundedCornerShape(50),
                        ambientColor = OmegaTokens.Accent.copy(alpha = 0.35f))
                    .clip(RoundedCornerShape(50)).background(FixedAssets.PrimaryBrush)
                    .clickable { onAction() }.padding(horizontal = 13.dp, vertical = 7.dp)
                    .semantics { contentDescription = actionLabel }
            ) {
                Text(actionLabel, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** 固定底部五页：对话/事项/文件/信息茧房/我的，紧凑精致，选中渐变胶囊。 */
@Composable
fun FixedBottomNav(tab: Int, onTab: (Int) -> Unit) {
    val tabs = listOf(
        Triple("对话", OmegaIconKind.Chat, 0), Triple("事项", OmegaIconKind.Tasks, 1),
        Triple("文件", OmegaIconKind.Files, 2), Triple("信息茧房", OmegaIconKind.Cocoon, 3),
        Triple("我的", OmegaIconKind.Mine, 4))
    Row(
        Modifier.fillMaxWidth().navigationBarsPadding()
            .shadow(12.dp, RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp),
                ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.10f))
            .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
            .background(Color.White.copy(alpha = 0.97f))
            .border(1.dp, Color(0xFFE8EEF7), RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
            .padding(horizontal = 8.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        tabs.forEach { (label, kind, idx) ->
            val on = tab == idx
            Column(
                Modifier.weight(1f)
                    .then(
                        if (on) Modifier.shadow(5.dp, RoundedCornerShape(15.dp),
                            ambientColor = OmegaTokens.Accent.copy(alpha = 0.35f))
                        else Modifier
                    )
                    .clip(RoundedCornerShape(15.dp))
                    .background(if (on) FixedAssets.PrimaryBrush
                        else androidx.compose.ui.graphics.SolidColor(Color.Transparent))
                    .clickable { onTab(idx) }.padding(vertical = 4.dp)
                    .semantics { contentDescription = label + "页" },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OmegaIcon(kind, if (on) Color.White else OmegaTokens.Muted, 21)
                Text(label, color = if (on) Color.White else OmegaTokens.Muted,
                    fontSize = 10.sp, lineHeight = 13.sp,
                    fontWeight = if (on) FontWeight.Bold else FontWeight.Medium, maxLines = 1)
            }
        }
    }
}
