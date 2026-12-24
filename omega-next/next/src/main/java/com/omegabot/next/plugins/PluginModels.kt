package com.omegabot.next.plugins

// 【新增】插件体系：清单 / 状态机 / 权限 / 兼容性 / 失败隔离（纯 Kotlin，单测 test/PluginTests.kt）。
//
// 借鉴 Simular box 插件路子（simular-ai/box-plugin，Hermes「Agent Plugins v1」格式）：
//   插件 = 声明式清单（plugin.json）+ 连接描述（mcp.json：远程 MCP 地址 + Bearer 头）+ 技能说明（SKILL.md），
//   “插件本身不写代码、不存凭据”，凭据在宿主设置页按 config_schema 的 secret 字段填，宿主注入请求头。
//   omega 照这个形状收：PluginManifest 就是 plugin.json 的超集；远程 MCP 插件零代码、只填地址+令牌即可用。
// 与 1.0.8 现有 DSH 宿主并存：kind=DSH 的插件走 Node(Cordis) 宿主进程，kind=REMOTE_MCP 走 Kotlin 直连。
//
// 状态机：
//  NOT_INSTALLED ─install(校验清单+兼容)─► INSTALLED ─enable(授权)─► ENABLED ─start─► STARTING ─ready─► RUNNING
//  RUNNING ─crash─► CRASHED ─(自动重启，60s 内 ≤3 次)─► STARTING；超次数 ─► QUARANTINED（熔断，需手动恢复）
//  任意 ─disable─► DISABLED（停进程/断会话，保留配置）；─uninstall─► NOT_INSTALLED（删文件+删密钥，先问）

enum class PluginKind { DSH, REMOTE_MCP }

enum class PluginPermission(val zh: String, val sensitive: Boolean) {
    NETWORK("联网", false),
    FILES_SANDBOX("沙箱文件读写", false),
    SCREEN_READ("读取屏幕（截图/控件树）", true),
    PHONE_CONTROL("操控手机", true),
    NOTIFICATIONS("读取通知", true),
    ACCOUNTS("使用已连接账号", true),
    UPLOAD_LOCAL_FILES("把手机文件传到插件", true),
}

data class PluginManifest(
    val id: String,                     // 小写字母数字与 - ，全局唯一
    val name: String,
    val version: String,                // semver
    val kind: PluginKind,
    val minHostKit: Int,                // DSH：对应 host package.json mibotKit；REMOTE_MCP：omega-next 插件协议版本
    val permissions: Set<PluginPermission>,
    val entry: String,                  // DSH：包内入口（index.js）；REMOTE_MCP：默认地址占位（主人可改）
    val secretFields: List<String> = emptyList(),   // 需要主人填的保密字段名（如 "token"），值存 AccountKeyVault
    val description: String = "",
)

enum class PluginState { NOT_INSTALLED, INSTALLED, ENABLED, STARTING, RUNNING, CRASHED, QUARANTINED, DISABLED }

data class PluginRuntime(
    val manifest: PluginManifest,
    val state: PluginState,
    val granted: Set<PluginPermission> = emptySet(),
    val crashTimes: List<Long> = emptyList(),
    val lastError: String? = null,
    val toolCount: Int = 0,
    val lastCallOkAt: Long = 0,
)

sealed interface PluginEvent {
    data class Installed(val m: PluginManifest) : PluginEvent
    data class Enable(val grant: Set<PluginPermission>) : PluginEvent
    data object Start : PluginEvent
    data class Ready(val tools: Int) : PluginEvent
    data class Crashed(val at: Long, val error: String) : PluginEvent
    data object Disable : PluginEvent
    data object Restore : PluginEvent          // 熔断后手动恢复
    data class CallOk(val at: Long) : PluginEvent
    data object Uninstall : PluginEvent
}

object PluginPolicy {
    const val HOST_KIT = 3                     // = assets/mibot/dsh-host/package.json mibotKit
    const val REMOTE_PROTOCOL = 1
    const val CRASH_WINDOW_MS = 60_000L
    const val MAX_CRASHES = 3
    private val ID = Regex("^[a-z0-9][a-z0-9-]{1,40}$")
    private val SEMVER = Regex("^\\d+\\.\\d+\\.\\d+([-+][0-9A-Za-z.-]+)?$")

    /** 返回 null = 可安装；否则返回人话原因（装不上就不让装，杜绝“装完点不开”）。 */
    fun checkInstallable(m: PluginManifest): String? = when {
        !ID.matches(m.id) -> "插件 id 不合法"
        !SEMVER.matches(m.version) -> "版本号不合法（需 x.y.z）"
        m.kind == PluginKind.DSH && m.minHostKit > HOST_KIT -> "需要更新 omega 插件宿主（插件要求 kit ${m.minHostKit}，当前 $HOST_KIT）"
        m.kind == PluginKind.REMOTE_MCP && m.minHostKit > REMOTE_PROTOCOL -> "插件协议版本过新"
        m.kind == PluginKind.REMOTE_MCP && !m.entry.startsWith("https://") && m.entry.isNotEmpty() -> "远程插件地址必须是 https://"
        m.entry.isBlank() && m.kind == PluginKind.DSH -> "缺少入口文件"
        else -> null
    }

    /** 敏感权限未授权时的降级：插件照样能启用，只是对应工具不注册（不是整个插件不能用）。 */
    fun deniedTools(declared: Set<PluginPermission>, granted: Set<PluginPermission>) = declared - granted
}

object PluginReducer {
    fun reduce(r: PluginRuntime, e: PluginEvent): PluginRuntime = when (e) {
        is PluginEvent.Installed -> PluginRuntime(e.m, PluginState.INSTALLED)
        is PluginEvent.Enable -> if (r.state in setOf(PluginState.INSTALLED, PluginState.DISABLED))
            r.copy(state = PluginState.ENABLED, granted = e.grant.intersect(r.manifest.permissions), lastError = null) else r
        PluginEvent.Start -> if (r.state in setOf(PluginState.ENABLED, PluginState.CRASHED)) r.copy(state = PluginState.STARTING) else r
        is PluginEvent.Ready -> if (r.state == PluginState.STARTING) r.copy(state = PluginState.RUNNING, toolCount = e.tools, lastError = null) else r
        is PluginEvent.Crashed -> {
            val recent = (r.crashTimes + e.at).filter { e.at - it <= PluginPolicy.CRASH_WINDOW_MS }
            r.copy(state = if (recent.size >= PluginPolicy.MAX_CRASHES) PluginState.QUARANTINED else PluginState.CRASHED,
                crashTimes = recent, lastError = e.error)
        }
        PluginEvent.Disable -> if (r.state == PluginState.NOT_INSTALLED) r else r.copy(state = PluginState.DISABLED)
        PluginEvent.Restore -> if (r.state == PluginState.QUARANTINED) r.copy(state = PluginState.ENABLED, crashTimes = emptyList()) else r
        is PluginEvent.CallOk -> r.copy(lastCallOkAt = e.at)
        PluginEvent.Uninstall -> r.copy(state = PluginState.NOT_INSTALLED, granted = emptySet(), toolCount = 0)
    }

    fun shouldAutoRestart(r: PluginRuntime) = r.state == PluginState.CRASHED
}

/** 内置插件目录（插件市场首屏）。REMOTE_MCP 插件地址留空/占位，由主人自填。 */
object BuiltinCatalog {
    val CLOUD_CHROME = PluginManifest("cloud-chrome", "云浏览器（Chrome DevTools）", "1.0.0", PluginKind.REMOTE_MCP,
        1, setOf(PluginPermission.NETWORK, PluginPermission.UPLOAD_LOCAL_FILES), "", listOf("token"),
        "连接皖皖云电脑上的 chrome-devtools-mcp，云端浏览器导航/点击/截图/性能分析")
    val SIMULAR_BOX = PluginManifest("simular-box", "box by Simular（可选）", "1.0.0", PluginKind.REMOTE_MCP,
        1, setOf(PluginPermission.NETWORK, PluginPermission.UPLOAD_LOCAL_FILES), "https://mcp.box.simular.ai/mcp", listOf("token"),
        "第三方云 Linux 桌面（Chrome + shell），按其文档用个人密钥接入；是否付费以其官网为准，默认不启用")
    val ALL = listOf(CLOUD_CHROME, SIMULAR_BOX)
}
