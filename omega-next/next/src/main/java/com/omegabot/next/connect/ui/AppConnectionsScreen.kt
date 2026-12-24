package com.omegabot.next.connect.ui

// 【新增】应用连接简单列表（原生 Compose，贴 omega 近黑风格；patched52 视觉规矩全部保留）：
//  页眉：圆形返回钮 + 大标题“应用连接”（仿“我的”页）
//  搜索：首页式胶囊
//  分组：“已连接”在上、“未连接”在下，各一个 #1B1B1C 大圆角容器，行间发丝线
//  每行：暗图标砖（品牌色只作字色）+ 服务名（完整不截断，最多两行）+ 状态行（点+人话原因+来源号）+ 一个按钮
//    按钮：未连 → 白底黑字“连接”（点了直达授权）；已连 → 深灰描边“管理”；失效 → “重新登录”
//  同服务多号：每号独立一行，默认号带“默认”小标；显示名脱敏（a***@163.com）
//  管理：底部小弹窗（深灰大圆角），信息小卡 + 分组行 chevron：设为默认 / 立即验证 / 重新登录 / 断开
//  入口：功能页 + 我的页各一个入口行（不做全局浮窗）

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.omegabot.next.connect.*
import com.omegabot.next.design.*

data class ConnRowUi(
    val account: ServiceAccount?,       // null = 该服务尚无账号
    val serviceId: String,
    val serviceName: String,
    val brandColor: Color?,
    val session: SessionInfo?,
)

sealed interface ConnAction {
    data class Connect(val serviceId: String) : ConnAction
    data class Relogin(val account: ServiceAccount) : ConnAction
    data class ProbeNow(val account: ServiceAccount) : ConnAction
    data class SetDefault(val account: ServiceAccount) : ConnAction
    data class Disconnect(val account: ServiceAccount) : ConnAction
    data class AddAnother(val serviceId: String) : ConnAction
}

fun maskLabel(label: String): String {
    val at = label.indexOf('@')
    return if (at > 1) label.first() + "***" + label.substring(at) else if (label.length > 4) label.take(2) + "***" else label
}

fun statusLine(s: SessionInfo?): Pair<Dot, String> = when (s?.state) {
    null, ConnState.LEDGER_ONLY -> Dot.Idle to "未连接"
    ConnState.CONNECTING -> Dot.Busy to "授权中…"
    ConnState.VERIFYING -> Dot.Busy to "验证中…"
    ConnState.CONNECTED -> Dot.Ok to "已连接 · ${ago(s.lastOkAt)}验证"
    ConnState.STALE -> Dot.Warn to "待复验 · 上次 ${ago(s.lastOkAt)}"
    ConnState.EXPIRED -> Dot.Warn to (s.failReason ?: "登录已失效")
    ConnState.RELOGGING -> Dot.Busy to "自动重登中…（第 ${s.reloginAttempts} 次）"
    ConnState.FAILED -> Dot.Bad to (s.failReason ?: "需要你处理")
}

private fun ago(t: Long): String {
    if (t == 0L) return ""
    val m = (System.currentTimeMillis() - t) / 60_000
    return when { m < 1 -> "刚刚"; m < 60 -> "${m} 分钟前"; m < 1440 -> "${m / 60} 小时前"; else -> "${m / 1440} 天前" }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppConnectionsScreen(rows: UiLoad<List<ConnRowUi>>, onAction: (ConnAction) -> Unit, onBack: () -> Unit) {
    val p = LocalOmegaPalette.current
    var q by remember { mutableStateOf("") }
    var manage by remember { mutableStateOf<ConnRowUi?>(null) }

    Column(Modifier.fillMaxSize().omegaPageBackground()) {
        OmegaPageHeader("应用连接", onBack)
        Spacer(Modifier.height(OmegaSpace.s))
        OmegaSearchCapsule(q, { q = it }, "搜索服务或账号")
        OmegaLoadable(rows) { all ->
            val filtered = all.filter { q.isBlank() || it.serviceName.contains(q, true) || (it.account?.label?.contains(q, true) == true) }
            val (on, off) = filtered.partition { it.session?.state?.let(ConnReducer::isConnectedGroup) == true }
            LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = OmegaSpace.xl)) {
                if (on.isNotEmpty()) {
                    item { OmegaSectionTitle("已连接 · ${on.size}") }
                    item { OmegaGroup(Modifier.animateContentSize(omegaEnterSpring())) { on.forEachIndexed { i, r -> ConnRow(r, i != on.lastIndex, onAction) { manage = r } } } }
                }
                if (off.isNotEmpty()) {
                    item { OmegaSectionTitle("未连接") }
                    item { OmegaGroup { off.forEachIndexed { i, r -> ConnRow(r, i != off.lastIndex, onAction) { manage = r } } } }
                }
                if (filtered.isEmpty()) item { OmegaEmpty("没有匹配的服务", "换个关键词试试") }
            }
        }
    }

    manage?.let { r ->
        ModalBottomSheet(onDismissRequest = { manage = null }, containerColor = p.surface,
            shape = androidx.compose.foundation.shape.RoundedCornerShape(topStart = OmegaCorner.sheet, topEnd = OmegaCorner.sheet)) {
            ManageSheet(r) { onAction(it); manage = null }
        }
    }
}

@Composable
private fun ConnRow(r: ConnRowUi, divider: Boolean, onAction: (ConnAction) -> Unit, onManage: () -> Unit) {
    val p = LocalOmegaPalette.current
    val (dot, line) = statusLine(r.session)
    val who = r.account?.let { " · " + maskLabel(it.label) + if (it.isDefault) " · 默认" else "" } ?: ""
    OmegaRow(
        title = r.serviceName,
        subtitle = null,
        leading = { OmegaIconTile(letter = r.serviceName, tint = r.brandColor) },
        trailing = {
            when (r.session?.state) {
                ConnState.CONNECTED, ConnState.STALE, ConnState.VERIFYING, ConnState.RELOGGING -> OmegaPill("管理", onClick = onManage)
                ConnState.EXPIRED, ConnState.FAILED -> OmegaPill("重新登录", PillKind.Primary) { r.account?.let { onAction(ConnAction.Relogin(it)) } }
                else -> OmegaPill("连接", PillKind.Primary) { onAction(ConnAction.Connect(r.serviceId)) }
            }
        },
        showDivider = divider,
    )
    Row(Modifier.padding(start = OmegaSpace.m + 36.dp + OmegaSpace.s, bottom = 8.dp).offset(y = (-8).dp)) {
        OmegaStatusDot(dot); Spacer(Modifier.width(4.dp))
        Text(line + who, color = p.ink2, fontSize = OmegaType.caption, maxLines = 1)
    }
}

@Composable
private fun ManageSheet(r: ConnRowUi, onAction: (ConnAction) -> Unit) {
    val p = LocalOmegaPalette.current
    val a = r.account ?: return
    Column(Modifier.padding(bottom = OmegaSpace.l)) {
        Column(Modifier.padding(horizontal = OmegaSpace.m).fillMaxWidth().omegaGroupCard(OmegaCorner.card).padding(OmegaSpace.m)) {
            Text(r.serviceName, color = p.ink, fontSize = OmegaType.rowTitle, fontWeight = FontWeight.SemiBold)
            Text(maskLabel(a.label) + " · " + when (a.route) {
                AuthRoute.OAUTH_SYSTEM_BROWSER -> "官方授权"; AuthRoute.WEB_LOGIN_AUTOFILL -> "网页登录"; AuthRoute.TOKEN_PASTE -> "令牌"
            }, color = p.ink2, fontSize = OmegaType.rowSub)
            Text(statusLine(r.session).second, color = p.ink3, fontSize = OmegaType.caption)
        }
        Spacer(Modifier.height(OmegaSpace.s))
        OmegaGroup {
            if (!a.isDefault) OmegaRow("设为默认账号", onClick = { onAction(ConnAction.SetDefault(a)) })
            OmegaRow("立即验证", onClick = { onAction(ConnAction.ProbeNow(a)) })
            OmegaRow("重新登录", onClick = { onAction(ConnAction.Relogin(a)) })
            OmegaRow("再添加一个账号", onClick = { onAction(ConnAction.AddAnother(r.serviceId)) })
            OmegaRow("断开并清除该号数据", onClick = { onAction(ConnAction.Disconnect(a)) }, showDivider = false)
        }
    }
}
