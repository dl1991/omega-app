package com.omega.app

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
 * 包子形象 / 底部五页 / 头顶毛玻璃 / 商业级卡片 / 页头 Hero / 统计卡 / 搜索条。
 * 设计图只作质感模板；成品靠这里锁死，子页只填内容，不再各画一套。
 */
object FixedAssets {
    val Cream = Color(0xFFFFF3DF)
    val CreamDeep = Color(0xFFFFE3B8)
    val Sky = Color(0xFFDCEBFF)
    val SkyDeep = Color(0xFFB9D6FF)
    val CardRadius = 22.dp
    val HeroBrush = Brush.linearGradient(listOf(Color(0xFFDCEBFF), Color(0xFFEFF5FF), Color(0xFFFFF3DF)))
    val PrimaryBrush = Brush.horizontalGradient(listOf(Color(0xFF2E7CF6), Color(0xFF5AA2FF)))
    val FrostBrush = Brush.linearGradient(listOf(Color.White.copy(alpha = 0.72f), Color(0xFFEFF5FF).copy(alpha = 0.55f), Color(0xFFFFF3DF).copy(alpha = 0.55f)))
}

/** 固定包子形象：应用图标同一资产，永不变样。 */
@Composable
fun BunAvatar(sizeDp: Int = 40, radiusDp: Int = 14) {
    Image(
        painter = painterResource(R.mipmap.ic_launcher),
        contentDescription = "Omega 包子",
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(sizeDp.dp).clip(RoundedCornerShape(radiusDp.dp))
            .border(1.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(radiusDp.dp))
            .semantics { contentDescription = "Omega 包子头像" }
    )
}

/** 商业级白卡：大圆角、软阴影、细描边。 */
fun Modifier.commercialCard(radius: Int = 22): Modifier = this
    .shadow(10.dp, RoundedCornerShape(radius.dp), ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.10f), spotColor = Color(0xFF2E7CF6).copy(alpha = 0.12f))
    .clip(RoundedCornerShape(radius.dp))
    .background(Color.White.copy(alpha = 0.94f))
    .border(1.dp, Color(0xFFE6EDF7), RoundedCornerShape(radius.dp))

/** 页头 Hero：渐变底 + 包子 + 大标题 + 副题，子页统一。 */
@Composable
fun PageHero(title: String, sub: String, badge: String = "") {
    Row(
        Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(24.dp), ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.10f))
            .clip(RoundedCornerShape(24.dp)).background(FixedAssets.HeroBrush)
            .border(1.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            if (badge.isNotEmpty()) {
                Box(Modifier.clip(RoundedCornerShape(50)).background(Color.White.copy(alpha = 0.75f))
                    .padding(horizontal = 9.dp, vertical = 3.dp)) {
                    Text(badge, color = OmegaTokens.Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(6.dp))
            }
            Text(title, color = OmegaTokens.Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }
        BunAvatar(58, 20)
    }
}

/** 三统计卡行（插件/邮箱/定时设计图同款）。 */
@Composable
fun StatRow(stats: List<Triple<String, String, String>>) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        stats.take(3).forEachIndexed { i, (label, value, sub) ->
            val tint = listOf(OmegaTokens.Accent, OmegaTokens.Mint, Color(0xFFD98A1F))[i % 3]
            Column(
                Modifier.weight(1f).commercialCard(18).padding(horizontal = 12.dp, vertical = 11.dp)
            ) {
                Text(label, color = OmegaTokens.Muted, fontSize = 11.sp)
                Text(value, color = OmegaTokens.Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text(sub, color = tint, fontSize = 11.sp)
            }
        }
    }
}

/** 头顶透明毛玻璃模型块：对话页固定件。 */
@Composable
fun FrostedModelBlock(provider: String, model: String, status: String, ok: Boolean?, onAction: (() -> Unit)? = null, actionLabel: String = "") {
    Row(
        Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(22.dp), ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.10f))
            .clip(RoundedCornerShape(22.dp)).background(FixedAssets.FrostBrush)
            .border(1.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(22.dp))
            .padding(horizontal = 14.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BunAvatar(42, 15)
        Spacer(Modifier.width(11.dp))
        Column(Modifier.weight(1f)) {
            Text("当前模型", color = OmegaTokens.Muted, fontSize = 11.sp)
            Text(model, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(7.dp).clip(CircleShape)
                    .background(when (ok) { true -> OmegaTokens.Mint; false -> Color(0xFFD64545); else -> Color(0xFFD98A1F) }))
                Spacer(Modifier.width(5.dp))
                Text("$provider · $status", color = if (ok == false) Color(0xFFD64545) else OmegaTokens.Muted,
                    fontSize = 11.sp, maxLines = 1)
            }
        }
        if (onAction != null && actionLabel.isNotEmpty()) {
            Box(Modifier.clip(RoundedCornerShape(50)).background(FixedAssets.PrimaryBrush)
                .clickable { onAction() }.padding(horizontal = 14.dp, vertical = 8.dp)
                .semantics { contentDescription = actionLabel }) {
                Text(actionLabel, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** 固定底部五页：对话/事项/文件/信息茧房/我的，选中浅蓝胶囊+蓝点。 */
@Composable
fun FixedBottomNav(tab: Int, onTab: (Int) -> Unit) {
    val tabs = listOf(
        Triple("对话", OmegaIconKind.Chat, 0), Triple("事项", OmegaIconKind.Tasks, 1),
        Triple("文件", OmegaIconKind.Files, 2), Triple("信息茧房", OmegaIconKind.Cocoon, 3),
        Triple("我的", OmegaIconKind.Mine, 4))
    Row(
        Modifier.fillMaxWidth().navigationBarsPadding()
            .shadow(12.dp, RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp), ambientColor = Color(0xFF2E7CF6).copy(alpha = 0.10f))
            .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
            .background(Color.White.copy(alpha = 0.96f))
            .border(1.dp, Color(0xFFE6EDF7), RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
            .padding(horizontal = 10.dp, vertical = 7.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        tabs.forEach { (label, kind, idx) ->
            val on = tab == idx
            Column(
                Modifier.weight(1f).clip(RoundedCornerShape(16.dp))
                    .background(if (on) FixedAssets.Sky else Color.Transparent)
                    .clickable { onTab(idx) }.padding(vertical = 5.dp)
                    .semantics { contentDescription = label + "页" },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OmegaIcon(kind, if (on) OmegaTokens.Accent else OmegaTokens.Muted, 22)
                Text(label, color = if (on) OmegaTokens.Accent else OmegaTokens.Muted,
                    fontSize = 11.sp, fontWeight = if (on) FontWeight.Bold else FontWeight.Medium)
                Box(Modifier.size(5.dp).clip(CircleShape)
                    .background(if (on) OmegaTokens.Accent else Color.Transparent))
            }
        }
    }
}
