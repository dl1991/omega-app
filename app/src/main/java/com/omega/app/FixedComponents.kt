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
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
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
    val Cream = DT.Card
    val CreamDeep = DT.Fill
    val Sky = DT.Fill
    val SkyDeep = Color(0xFFEAE2D4)
    val CardRadius = 18.dp
    val HeroBrush = Brush.linearGradient(
        listOf(DT.Card, DT.Card, DT.Card)
    )
    val PrimaryBrush = Brush.horizontalGradient(listOf(Color(0xFF111111), Color(0xFF111111)))
    val FrostBrush = Brush.linearGradient(
        listOf(Color(0xF7FFFFFF), Color(0xF2FFFFFF), Color(0xF2FAF8F4))
    )
    /** 彩色图标徽章渐变：蓝 / 绿 / 橙 / 紫 / 粉。 */
    val BadgeBrushes = listOf(
        Brush.linearGradient(listOf(DT.Fill, DT.Fill)),
        Brush.linearGradient(listOf(DT.Fill, DT.Fill)),
        Brush.linearGradient(listOf(DT.Fill, DT.Fill)),
        Brush.linearGradient(listOf(DT.Fill, DT.Fill)),
        Brush.linearGradient(listOf(DT.Fill, DT.Fill))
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

/** 页内包子形象：奶油色柔和 3D 团子（设计稿调调），带柔光圈；应用图标仍黑底白团子不换。 */
@Composable
fun BunAvatar(sizeDp: Int = 40, radiusDp: Int = 14) {
    Box(
        Modifier.size(sizeDp.dp).clip(CircleShape)
            .background(Brush.radialGradient(listOf(Color(0xFF3A3358), Color(0xFF232033))))
            .border(1.dp, Color(0xFF8B7CF6), CircleShape)
            .semantics { contentDescription = "Omega 包子头像" },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painterResource(R.drawable.bun_cream), contentDescription = null,
            modifier = Modifier.fillMaxSize().clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    }
}

/** 包子大图同奶油资产，柔光底圆角。 */
@Composable
fun BunHero(title: String, sizeDp: Int = 72) {
    Box(Modifier.size(sizeDp.dp).clip(CircleShape)
        .background(Brush.radialGradient(listOf(Color(0xFF3A3358), Color(0xFF232033))))
        .semantics { contentDescription = "Omega 包子大图" }, contentAlignment = Alignment.Center) {
        BunAvatar(sizeDp)
    }
}

/** 商业级白卡：96% 白、大圆角、软阴影、细描边。 */
fun Modifier.commercialCard(radius: Int = DT.CardRadius): Modifier = this
    .shadow(DT.CardShadow, RoundedCornerShape(radius.dp), ambientColor = Color(0xFFB08A4F).copy(alpha = 0.10f), spotColor = Color(0xFFB08A4F).copy(alpha = 0.10f))
    .clip(RoundedCornerShape(radius.dp))
    .background(DT.Card)
    .border(1.dp, DT.Stroke, RoundedCornerShape(radius.dp))

/** 页头（B极简令牌版）：大标题 28 粗 + 副题，每页自有，不再全局小顶栏。 */
@Composable
fun PageHero(title: String, sub: String, badge: String = "") {
    Column(Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 2.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(title, color = DT.Ink, fontSize = DT.PageTitle, fontFamily = DT.Serif,
                fontWeight = FontWeight.Medium, lineHeight = DT.PageTitleLine, maxLines = 1)
            if (badge.isNotEmpty()) {
                Spacer(Modifier.width(8.dp))
                Box(Modifier.clip(RoundedCornerShape(50)).background(DT.Fill)
                    .padding(horizontal = 8.dp, vertical = 2.dp)) {
                    Text(badge, color = DT.Secondary, fontSize = DT.Caption, lineHeight = DT.CaptionLine)
                }
            }
        }
        if (sub.isNotEmpty()) Text(sub, color = DT.Secondary, fontSize = 13.sp,
            lineHeight = 18.sp, maxLines = 1)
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
                    .padding(horizontal = 11.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(28.dp).clip(RoundedCornerShape(9.dp)).background(DT.Fill),
                        contentAlignment = Alignment.Center
                    ) { OmegaIcon(kinds[i % 3], OmegaTokens.Ink, 15) }
                    Spacer(Modifier.width(6.dp))
                    Text(label, color = OmegaTokens.Muted, fontSize = 11.sp,
                        lineHeight = 14.sp, maxLines = 1)
                }
                Text(value, color = OmegaTokens.Ink, fontSize = 16.sp,
                    fontWeight = FontWeight.Bold, lineHeight = 20.sp, maxLines = 1)
                Text(sub, color = tints[i % 3], fontSize = 11.sp,
                    fontWeight = FontWeight.Medium, lineHeight = 14.sp, maxLines = 1)
            }
        }
    }
}

/** 模型一行胶囊（对话页固定件）：状态点 + 模型 + 供应商，右侧动作。 */
@Composable
fun FrostedModelBlock(provider: String, model: String, status: String, ok: Boolean?, onAction: (() -> Unit)? = null, actionLabel: String = "") {
    val stateColor = when (ok) {
        true -> DT.Success; false -> DT.Danger; else -> Color(0xFFA87A3F)
    }
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(50)).background(DT.Card.copy(alpha = 0.72f)).border(1.dp, DT.Stroke, RoundedCornerShape(50))
            .padding(start = 14.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(7.dp).clip(CircleShape).background(stateColor))
        Spacer(Modifier.width(8.dp))
        Text(model, color = DT.Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
            lineHeight = 18.sp, maxLines = 1, modifier = Modifier.weight(1f, fill = false))
        Spacer(Modifier.width(8.dp))
        Text("$provider · $status", color = DT.Secondary, fontSize = DT.Caption,
            lineHeight = DT.CaptionLine, maxLines = 1, modifier = Modifier.weight(1f))
        if (onAction != null && actionLabel.isNotEmpty()) {
            Box(Modifier.clip(RoundedCornerShape(50)).background(DT.Ink)
                    .clickable { onAction() }.padding(horizontal = 12.dp, vertical = 6.dp)
                    .semantics { contentDescription = actionLabel }
            ) {
                Text(actionLabel, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

/** 固定底部四页（旧 omega 照旧）：深色胶囊底栏，对话/任务/设备/我的，选中紫胶囊发光。 */
@Composable
fun FixedBottomNav(tab: Int, onTab: (Int) -> Unit) {
    val tabs = listOf(
        Triple("对话", OmegaIconKind.Chat, 0), Triple("任务", OmegaIconKind.Tasks, 1),
        Triple("设备", OmegaIconKind.Device, 2), Triple("我的", OmegaIconKind.Mine, 3))
    Column(Modifier.fillMaxWidth().background(DT.Bg).navigationBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp)
            .shadow(12.dp, RoundedCornerShape(50), ambientColor = Color(0xFF8B7CF6).copy(alpha = 0.35f),
                spotColor = Color(0xFF8B7CF6).copy(alpha = 0.35f))
            .clip(RoundedCornerShape(50)).background(Color(0xFF171526))
            .border(1.dp, DT.Stroke, RoundedCornerShape(50))
            .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly) {
            tabs.forEach { (label, kind, idx) ->
                val on = tab == idx
                // Hermes 选中发光：紫胶囊渐变 + 图标弹簧轻弹 + 外发光
                val pill by animateColorAsState(if (on) Color(0xFF3A3358) else Color.Transparent,
                    FusionMotion.springSpec(), label = "navPill")
                val iconScale by animateFloatAsState(if (on) 1.14f else 1f,
                    FusionMotion.PressSpring, label = "navIcon")
                Column(
                    Modifier.weight(1f)
                        .shadow(if (on) 10.dp else 0.dp, RoundedCornerShape(50),
                            ambientColor = Color(0xFF8B7CF6).copy(alpha = 0.55f),
                            spotColor = Color(0xFF8B7CF6).copy(alpha = 0.55f))
                        .clip(RoundedCornerShape(50)).background(pill)
                        .border(1.dp, if (on) Color(0xFF8B7CF6).copy(alpha = 0.6f) else Color.Transparent, RoundedCornerShape(50))
                        .pressScale { onTab(idx) }.padding(vertical = 6.dp)
                        .semantics { contentDescription = label + "页" },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(Modifier.scale(iconScale)) {
                        OmegaIcon(kind, if (on) Color.White else DT.Secondary, DT.NavIcon)
                    }
                    Text(label, color = if (on) Color.White else DT.Secondary,
                        fontSize = DT.NavLabel, lineHeight = DT.NavLabelLine,
                        fontWeight = if (on) FontWeight.SemiBold else FontWeight.Normal, maxLines = 1)
                }
            }
        }
    }
}
