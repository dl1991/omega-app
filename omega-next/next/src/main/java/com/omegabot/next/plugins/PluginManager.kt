package com.omegabot.next.plugins

// 【新增】插件管理器：安装 / 启用(授权) / 启动 / 调用 / 停用 / 卸载 / 崩溃自动重启 / 熔断隔离。
// 失败隔离三层：① DSH 插件在独立子进程（proot+node），崩了只是子进程退出；② 每次调用带超时，
// 超时不挂主线程；③ 60s 内崩 3 次 → QUARANTINED 熔断，不再自动拉起，UI 显示“已隔离，可手动恢复”。
// 权限：敏感权限未授权 → 对应工具不注册给 agent（降级），插件其余工具照常可用。

import android.content.Context
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONObject

/** 工具 → 所需权限（未声明的工具视为只需 NETWORK/FILES_SANDBOX）。 */
private val TOOL_PERMS = mapOf(
    "upload_file" to PluginPermission.UPLOAD_LOCAL_FILES,
)

class PluginManager(
    private val context: Context,
    private val driverFactory: (PluginManifest) -> PluginDriver,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val drivers = mutableMapOf<String, PluginDriver>()
    private val tools = mutableMapOf<String, List<PluginTool>>()
    private val _state = MutableStateFlow<Map<String, PluginRuntime>>(BuiltinCatalog.ALL.associate { it.id to PluginRuntime(it, PluginState.NOT_INSTALLED) })
    val state: StateFlow<Map<String, PluginRuntime>> = _state.asStateFlow()

    private fun update(id: String, e: PluginEvent) {
        _state.value = _state.value.toMutableMap().also { m -> m[id]?.let { m[id] = PluginReducer.reduce(it, e) } ?: run {
            if (e is PluginEvent.Installed) m[id] = PluginReducer.reduce(PluginRuntime(e.m, PluginState.NOT_INSTALLED), e) } }
    }

    fun install(m: PluginManifest): String? {
        PluginPolicy.checkInstallable(m)?.let { return it }
        update(m.id, PluginEvent.Installed(m)); return null
    }

    fun enable(id: String, grant: Set<PluginPermission>) { update(id, PluginEvent.Enable(grant)); start(id) }

    fun start(id: String) = scope.launch {
        val rt = _state.value[id] ?: return@launch
        update(id, PluginEvent.Start)
        val d = drivers.getOrPut(id) { driverFactory(rt.manifest) }
        try {
            val all = withTimeout(45_000) { d.start() }
            val denied = PluginPolicy.deniedTools(rt.manifest.permissions, _state.value[id]!!.granted)
            val usable = all.filter { t -> TOOL_PERMS[t.name]?.let { it !in denied } ?: true }
            tools[id] = usable
            update(id, PluginEvent.Ready(usable.size))
        } catch (t: Throwable) { onCrash(id, t) }
    }

    private fun onCrash(id: String, t: Throwable) {
        update(id, PluginEvent.Crashed(System.currentTimeMillis(), t.message ?: t.javaClass.simpleName))
        scope.launch { runCatching { drivers[id]?.stop() } }
        if (PluginReducer.shouldAutoRestart(_state.value[id]!!)) scope.launch { delay(2_000); start(id) }
    }

    /** 给 agent 调用；插件抛错/超时只影响这一次调用，并记一次崩溃（进程已死时）。 */
    suspend fun call(id: String, tool: String, args: JSONObject) = runCatching {
        val d = drivers[id] ?: error("插件未启动")
        val r = withTimeout(120_000) { d.call(tool, args) }
        update(id, PluginEvent.CallOk(System.currentTimeMillis())); r
    }.onFailure { if (drivers[id]?.alive == false) onCrash(id, it) }

    fun toolsOf(id: String): List<PluginTool> = tools[id].orEmpty()

    fun disable(id: String) = scope.launch { runCatching { drivers.remove(id)?.stop() }; tools.remove(id); update(id, PluginEvent.Disable) }

    fun restore(id: String) { update(id, PluginEvent.Restore); start(id) }

    /** 卸载（不可逆，UI 先确认）：停进程、删插件目录、删该插件的密钥与配置。 */
    fun uninstall(id: String, wipe: () -> Unit) = scope.launch {
        runCatching { drivers.remove(id)?.stop() }; tools.remove(id); wipe(); update(id, PluginEvent.Uninstall)
    }
}
