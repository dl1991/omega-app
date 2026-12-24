package com.omegabot.next.plugins.ui

// 【新增】插件页：列表（已启用在上）/ 详情（权限授权、启停、工具数、最近调用、日志、卸载）。
// 每行：图标砖 + 名字 + 版本/类型 + 状态（运行中·N 个工具 / 已停用 / 崩溃重启中 / 已隔离）+ 一个按钮。
// 卸载为不可逆操作：先弹确认。

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.omegabot.next.design.*
import com.omegabot.next.plugins.*

fun stateLine(r: PluginRuntime): Pair<Dot, String> = when (r.state) {
    PluginState.NOT_INSTALLED -> Dot.Idle to "未安装"
    PluginState.INSTALLED -> Dot.Idle to "已安装 · 未启用"
    PluginState.ENABLED, PluginState.STARTING -> Dot.Busy to "启动中…"
    PluginState.RUNNING -> Dot.Ok to "运行中 · ${r.toolCount} 个工具"
    PluginState.CRASHED -> Dot.Warn to "崩溃，自动重启中（${r.lastError?.take(30) ?: ""}）"
    PluginState.QUARANTINED -> Dot.Bad to "已隔离：1 分钟内崩溃 3 次"
    PluginState.DISABLED -> Dot.Idle to "已停用"
}

@Composable
fun PluginListScreen(states: Map<String, PluginRuntime>, onOpen: (String) -> Unit, onPrimary: (PluginRuntime) -> Unit, onBack: () -> Unit) {
    val (on, off) = states.values.partition { it.state in setOf(PluginState.RUNNING, PluginState.STARTING, PluginState.ENABLED, PluginState.CRASHED) }
    Column(Modifier.fillMaxSize().omegaPageBackground()) {
        OmegaPageHeader("插件", onBack)
        LazyColumn {
            if (on.isNotEmpty()) { item { OmegaSectionTitle("已启用 · ${on.size}") }; item { Group(on, onOpen, onPrimary) } }
            item { OmegaSectionTitle("可用") }; item { Group(off, onOpen, onPrimary) }
        }
    }
}

@Composable
private fun Group(rows: List<PluginRuntime>, onOpen: (String) -> Unit, onPrimary: (PluginRuntime) -> Unit) = OmegaGroup {
    rows.forEachIndexed { i, r ->
        val (dot, line) = stateLine(r)
        OmegaRow(r.manifest.name, "${r.manifest.version} · ${if (r.manifest.kind == PluginKind.DSH) "DSH" else "远程 MCP"} · $line",
            leading = { OmegaStatusDot(dot) },
            trailing = { OmegaPill(when (r.state) {
                PluginState.NOT_INSTALLED -> "安装"; PluginState.INSTALLED, PluginState.DISABLED -> "启用"
                PluginState.QUARANTINED -> "恢复"; else -> "管理" }, if (r.state == PluginState.NOT_INSTALLED) PillKind.Primary else PillKind.Secondary) { onPrimary(r) } },
            onClick = { onOpen(r.manifest.id) }, showDivider = i != rows.lastIndex)
    }
}

@Composable
fun PermissionGrantSheet(m: PluginManifest, onGrant: (Set<PluginPermission>) -> Unit) {
    val p = LocalOmegaPalette.current
    var chosen by remember { mutableStateOf(m.permissions.filterNot { it.sensitive }.toSet()) }
    Column(Modifier.padding(bottom = OmegaSpace.l)) {
        OmegaSectionTitle("「${m.name}」需要这些权限")
        OmegaGroup {
            m.permissions.forEachIndexed { i, perm ->
                val on = perm in chosen
                OmegaRow(perm.zh, if (perm.sensitive) "敏感 · 不授权则相关工具不可用，其余照常" else null,
                    trailing = { OmegaPill(if (on) "已允许" else "允许", if (on) PillKind.Primary else PillKind.Secondary) {
                        chosen = if (on) chosen - perm else chosen + perm } },
                    showDivider = i != m.permissions.size - 1)
            }
        }
        Row(Modifier.padding(OmegaSpace.m)) { OmegaPill("启用", PillKind.Primary) { onGrant(chosen) } }
        Text("插件在独立进程/会话里运行，崩溃不会影响 Omega。", color = p.ink2, fontSize = OmegaType.caption, modifier = Modifier.padding(horizontal = OmegaSpace.m))
    }
}
