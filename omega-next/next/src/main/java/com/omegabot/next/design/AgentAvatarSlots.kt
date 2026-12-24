package com.omegabot.next.design

// 【新增】头像落位组件（各页统一用这几个，保证“同一智能体同一形象”）：
//  AgentMessageHeader  对话页智能体消息头：24dp 头像 + “Omega” + 时间/状态（思考中时头像转 THINKING）
//  AgentTopBadge       对话页顶部胶囊左侧：20dp 头像（跟随语音/任务状态），点按进语音
//  ProcessCardHeader   过程卡头：22dp 头像 WORKING + 任务名 + 真计时
//  AgentProfileHeader  我的页头部：64dp 头像 + “Omega” + 当前模型/状态一行
// 尺寸只用 16 / 18 / 20 / 22 / 24 / 28 / 64 / 96 八档，挂点见 hooks H-UI-4。

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
fun AgentMessageHeader(state: AvatarState, meta: String, modifier: Modifier = Modifier) {
    val p = LocalOmegaPalette.current
    Row(modifier.padding(start = OmegaSpace.m, top = OmegaSpace.xs), verticalAlignment = Alignment.CenterVertically) {
        OmegaAvatar(24.dp, state)
        Spacer(Modifier.width(2.dp))
        Text("Omega", color = p.ink, fontSize = OmegaType.rowSub, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.width(6.dp))
        Text(meta, color = p.ink2, fontSize = OmegaType.caption, maxLines = 1)
    }
}

@Composable
fun AgentTopBadge(state: AvatarState) = OmegaAvatar(20.dp, state)

@Composable
fun ProcessCardHeader(task: String, elapsed: String, done: Boolean, modifier: Modifier = Modifier) {
    val p = LocalOmegaPalette.current
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        OmegaAvatar(22.dp, if (done) AvatarState.IDLE else AvatarState.WORKING)
        Spacer(Modifier.width(4.dp))
        Text(task, color = p.ink3, fontSize = OmegaType.rowSub, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
        Text(elapsed, color = p.ink2, fontSize = OmegaType.caption)
    }
}

@Composable
fun AgentProfileHeader(state: AvatarState, line: String, modifier: Modifier = Modifier) {
    val p = LocalOmegaPalette.current
    Row(modifier.padding(horizontal = OmegaSpace.m, vertical = OmegaSpace.s), verticalAlignment = Alignment.CenterVertically) {
        OmegaAvatar(64.dp, state)
        Spacer(Modifier.width(OmegaSpace.xs))
        Column {
            Text("Omega", color = p.ink, fontSize = OmegaType.agentName, fontWeight = FontWeight.SemiBold)
            Text(line, color = p.ink2, fontSize = OmegaType.rowSub, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}
