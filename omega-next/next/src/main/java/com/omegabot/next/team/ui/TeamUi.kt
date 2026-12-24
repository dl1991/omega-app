package com.omegabot.next.team.ui

// 【新增】群聊页 / 团队过程卡 / 协调者汇总卡。头像统一“流光核”，成员只换色相；状态驱动头像动效：
//  工作中=WORKING 慢旋，等待=YIELDED 静止降饱和+琥珀点，完成=IDLE，失败=OFFLINE。

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.omegabot.next.design.*
import com.omegabot.next.team.*

fun hueOf(m: Member) = when (m.hue) { "Aqua" -> AvatarHue.Aqua; "Amber" -> AvatarHue.Amber; "Mint" -> AvatarHue.Mint; else -> null }
fun avatarOf(s: MemberStatus) = when (s) {
    MemberStatus.WORKING -> AvatarState.WORKING; MemberStatus.WAITING -> AvatarState.YIELDED
    MemberStatus.FAILED -> AvatarState.OFFLINE; else -> AvatarState.IDLE
}
private fun dotOf(s: MemberStatus) = when (s) {
    MemberStatus.WORKING -> Dot.Busy; MemberStatus.WAITING -> Dot.Warn; MemberStatus.DONE -> Dot.Ok
    MemberStatus.FAILED -> Dot.Bad; MemberStatus.IDLE -> Dot.Idle
}

@Composable
fun TeamChatScreen(o: Orchestrator, onBack: () -> Unit, onAnswer: (String) -> Unit) {
    val p = LocalOmegaPalette.current
    val room by o.room.collectAsState(); val msgs by o.messages.collectAsState()
    Column(Modifier.fillMaxSize().omegaPageBackground()) {
        OmegaPageHeader("小队", onBack)
        // 成员条：头像 + 名字 + 状态点
        LazyRow(Modifier.padding(vertical = OmegaSpace.s), contentPadding = PaddingValues(horizontal = OmegaSpace.m), horizontalArrangement = Arrangement.spacedBy(OmegaSpace.s)) {
            items(room.members, key = { it.id }) { m ->
                val st = TeamLogic.memberStatus(room, m)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    OmegaAvatar(40.dp, avatarOf(st), hue = hueOf(m))
                    Text(m.name, color = p.ink, fontSize = OmegaType.caption)
                    Row(verticalAlignment = Alignment.CenterVertically) { OmegaStatusDot(dotOf(st)); Spacer(Modifier.width(3.dp)); Text(st.zh, color = p.ink2, fontSize = OmegaType.caption) }
                }
            }
        }
        LazyColumn(Modifier.weight(1f)) {
            if (room.orders.isNotEmpty()) item { TeamBoard(room) }
            items(msgs) { m -> when (m) {
                is RoomMessage.FromUser -> Text(m.text, color = p.ink, fontSize = OmegaType.rowTitle,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = OmegaSpace.m, vertical = 6.dp).wrapContentWidth(Alignment.End)
                        .clip(RoundedCornerShape(OmegaCorner.card)).background(p.surface2).padding(horizontal = 14.dp, vertical = 10.dp))
                is RoomMessage.FromMember -> { val mem = room.members.firstOrNull { it.id == m.memberId }
                    Row(Modifier.padding(horizontal = OmegaSpace.m, vertical = 6.dp)) {
                        OmegaAvatar(24.dp, AvatarState.IDLE, hue = mem?.let(::hueOf))
                        Spacer(Modifier.width(4.dp))
                        Column { Text(mem?.name ?: "", color = p.ink2, fontSize = OmegaType.caption); Text(m.text, color = p.ink3, fontSize = OmegaType.rowSub) }
                    } }
            } }
            room.summary?.let { s -> item { SummaryCard(room, s) } }
        }
    }
}

/** 团队过程卡：每人一行 —— 头像 · 名字/角色 · 正在做的单与步骤 · 进度条 · 卡点。 */
@Composable
fun TeamBoard(room: Room) {
    val p = LocalOmegaPalette.current
    val done = room.orders.count { it.status == OrderStatus.DONE }
    Column(Modifier.padding(horizontal = OmegaSpace.m, vertical = 6.dp).fillMaxWidth().omegaGroupCard(OmegaCorner.card).padding(OmegaSpace.s)) {
        ProcessCardHeader("小队进行中 · ${done}/${room.orders.size} 单完成", "", TeamLogic.finished(room))
        room.members.forEach { m ->
            val mine = room.orders.lastOrNull { it.assignee == m.id && it.status != OrderStatus.CANCELLED } ?: return@forEach
            val st = TeamLogic.memberStatus(room, m)
            Row(Modifier.padding(top = OmegaSpace.xs), verticalAlignment = Alignment.Top) {
                OmegaAvatar(22.dp, avatarOf(st), hue = hueOf(m))
                Spacer(Modifier.width(4.dp))
                Column(Modifier.weight(1f)) {
                    Text("${m.name} · ${mine.title}", color = p.ink, fontSize = OmegaType.rowSub, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(mine.blocker?.let { "卡在：$it" } ?: mine.step, color = if (mine.blocker != null) p.warn else p.ink2, fontSize = OmegaType.caption, maxLines = 1)
                    Box(Modifier.padding(top = 4.dp).fillMaxWidth().height(3.dp).clip(RoundedCornerShape(2.dp)).background(p.surface2)) {
                        Box(Modifier.fillMaxWidth(mine.progress.coerceIn(0f, 1f)).fillMaxHeight().background(p.accent))
                    }
                }
            }
        }
    }
}

@Composable
fun SummaryCard(room: Room, summary: String) {
    val p = LocalOmegaPalette.current
    Column(Modifier.padding(OmegaSpace.m).fillMaxWidth().omegaGroupCard(OmegaCorner.card).padding(OmegaSpace.m)) {
        AgentMessageHeader(AvatarState.IDLE, "协调者汇总")
        Spacer(Modifier.height(6.dp))
        Text(summary, color = p.ink, fontSize = OmegaType.rowSub)
        room.orders.forEach { o -> Text("· ${o.title} — ${when (o.status) { OrderStatus.DONE -> "完成"; OrderStatus.FAILED -> "失败"; OrderStatus.CANCELLED -> "取消"; else -> "进行中" }}" +
            (o.artifacts.takeIf { it.isNotEmpty() }?.let { "（${it.size} 个文件）" } ?: ""), color = p.ink2, fontSize = OmegaType.caption) }
    }
}
