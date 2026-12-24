package com.omegabot.next.connect

// 【新增】应用连接数据模型 + 状态机（纯 Kotlin，JVM 单测：test/ConnectionStateMachineTest.kt）。
//
// 规矩（交Hark详细需求 二）：
//  • “台账有号 ≠ 连通”：只有真登录 + 真调用（探活）通过才 CONNECTED。
//  • 同服务多号独立行、独立 cookie 分区、独立密钥（每号一把 Keystore key）、默认号、结果标注来源号。
//  • 复用旧台账：账号与密文仍存在宿主 mikova/accounts/AccountStore（+ patched 线 connect 14 文件），
//    这里只通过 AccountLedger 接口读写，不另起一套存储（宿主适配见 hooks H-CONN-1）。

enum class AuthRoute {
    OAUTH_SYSTEM_BROWSER,   // 官方授权优先（Google 等拒绝内置 WebView → 系统浏览器/Custom Tabs + PKCE 回跳）
    WEB_LOGIN_AUTOFILL,     // 其次：分区 WebView 打开官方登录页，自动填该号凭据，验证码按号接码
    TOKEN_PASTE,            // 备选：手动粘贴 Token/Key
}

enum class ConnState {
    LEDGER_ONLY,     // 台账有号，从没真登录过（灰点“未验证”）
    CONNECTING,      // 授权/登录进行中
    VERIFYING,       // 已拿到凭据，正在真调用验证
    CONNECTED,       // 探活通过
    STALE,           // 超过探活周期没验证（灰黄点，仍可用，后台在补验）
    EXPIRED,         // 探活 401/403 或 token 过期且刷新失败
    RELOGGING,       // 自动重登中
    FAILED,          // 重登失败，需要人（验证码/二次确认/密码变更）
}

data class ServiceAccount(
    val id: String,                 // 台账 id（宿主 ConnectedAccount.id）
    val serviceId: String,          // services.json 里的服务 id
    val label: String,              // 显示名（邮箱/昵称，UI 只显示脱敏后的）
    val route: AuthRoute,
    val isDefault: Boolean,
    val partition: String = "acct-$id",   // WebView profile 名 = cookie/缓存/存储分区
)

data class SessionInfo(
    val accountId: String,
    val state: ConnState,
    val expiresAt: Long = 0L,       // access token 过期时间（ms），0 = 未知/不过期
    val lastProbeAt: Long = 0L,
    val lastOkAt: Long = 0L,
    val failReason: String? = null, // 人话原因：“密码已变更”“需要短信验证”“服务器 503”
    val reloginAttempts: Int = 0,
)

sealed interface ConnEvent {
    data object StartConnect : ConnEvent
    data object CredentialObtained : ConnEvent
    data class ProbeOk(val at: Long) : ConnEvent
    data class ProbeUnauthorized(val at: Long) : ConnEvent              // 401/403/会话失效
    data class ProbeTransient(val at: Long, val reason: String) : ConnEvent  // 网络/5xx：不算失效
    data class Tick(val now: Long) : ConnEvent
    data object ReloginStarted : ConnEvent
    data class ReloginFailed(val reason: String, val needsHuman: Boolean) : ConnEvent
    data object UserRemoved : ConnEvent
}

object ConnPolicy {
    const val PROBE_INTERVAL_MS = 30 * 60_000L        // 后台探活 30min（WorkManager 下限 15min）
    const val FOREGROUND_STALE_MS = 10 * 60_000L      // 回前台：超过 10min 没验证的号立即补验
    const val MAX_AUTO_RELOGIN = 3                     // 连续自动重登 3 次失败 → FAILED 等人
    const val REFRESH_SKEW_MS = 2 * 60_000L            // 提前 2min 刷新 token
}

object ConnReducer {
    fun reduce(s: SessionInfo, e: ConnEvent): SessionInfo = when (e) {
        ConnEvent.StartConnect -> s.copy(state = ConnState.CONNECTING, failReason = null)
        ConnEvent.CredentialObtained -> s.copy(state = ConnState.VERIFYING)
        is ConnEvent.ProbeOk -> s.copy(state = ConnState.CONNECTED, lastProbeAt = e.at, lastOkAt = e.at, failReason = null, reloginAttempts = 0)
        is ConnEvent.ProbeUnauthorized -> s.copy(state = ConnState.EXPIRED, lastProbeAt = e.at, failReason = "登录已失效")
        is ConnEvent.ProbeTransient -> s.copy(
            // 网络问题不降级成失效；只记原因，保留原状态（CONNECTED → STALE 由 Tick 负责）
            lastProbeAt = e.at, failReason = e.reason,
            state = if (s.state == ConnState.VERIFYING) ConnState.STALE else s.state)
        is ConnEvent.Tick -> if (s.state == ConnState.CONNECTED && e.now - s.lastOkAt > ConnPolicy.PROBE_INTERVAL_MS * 2)
            s.copy(state = ConnState.STALE) else s
        ConnEvent.ReloginStarted -> s.copy(state = ConnState.RELOGGING, reloginAttempts = s.reloginAttempts + 1)
        is ConnEvent.ReloginFailed -> s.copy(
            state = if (e.needsHuman || s.reloginAttempts >= ConnPolicy.MAX_AUTO_RELOGIN) ConnState.FAILED else ConnState.EXPIRED,
            failReason = e.reason)
        ConnEvent.UserRemoved -> s.copy(state = ConnState.LEDGER_ONLY, failReason = null)
    }

    /** 需要自动重登吗？（EXPIRED 且没超次数） */
    fun shouldAutoRelogin(s: SessionInfo) = s.state == ConnState.EXPIRED && s.reloginAttempts < ConnPolicy.MAX_AUTO_RELOGIN

    /** 列表排序：已连通在上，未连在下；同服务默认号在前。 */
    fun isConnectedGroup(st: ConnState) = st == ConnState.CONNECTED || st == ConnState.STALE || st == ConnState.RELOGGING || st == ConnState.VERIFYING
}

/** 宿主旧台账适配接口（H-CONN-1：用 AccountStore + VaultCrypto 实现）。 */
interface AccountLedger {
    fun accounts(): List<ServiceAccount>
    fun session(accountId: String): SessionInfo
    fun saveSession(info: SessionInfo)
    /** 按号取出凭据明文，仅在内存短暂持有；实现方负责解密。 */
    fun reveal(accountId: String, kind: SecretKind): String?
    fun seal(accountId: String, kind: SecretKind, value: String)
    fun setDefault(accountId: String)
}

enum class SecretKind { ACCESS_TOKEN, REFRESH_TOKEN, LOGIN_PASSWORD, API_KEY, COOKIE_JAR }
