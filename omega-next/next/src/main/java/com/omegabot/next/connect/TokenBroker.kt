package com.omegabot.next.connect

// 【新增】token 刷新 + 并发控制 + 失效重登编排。
//  • 每个账号一把 Mutex：100 个并发请求同时遇到过期，只有第一个去刷新，其余等它结果（single-flight）。
//  • 刷新提前 2min；调用返回 401 → 强制刷新一次重试；仍 401 → EXPIRED → 触发自动重登。
//  • 账号之间完全并行，互不阻塞；永远按 accountId 取凭据，杜绝串号。

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.concurrent.ConcurrentHashMap

/** 每个服务一个实现（宿主 connect 层已有的 OAuth/刷新/探活调用，适配进来）。 */
interface ServiceAuthDriver {
    val serviceId: String
    /** 用 refresh token 换新 access token；返回 (token, expiresAtMs)，null = 刷新失败。 */
    suspend fun refresh(account: ServiceAccount, refreshToken: String): Pair<String, Long>?
    /** 真调用一次轻量接口（如 /me、收件箱计数）。 */
    suspend fun probe(account: ServiceAccount, accessToken: String): ProbeResult
    /** 自动重登（OAuth 静默续期 / 表单自动填）。needsHuman=true 表示卡在验证码/二次确认。 */
    suspend fun relogin(account: ServiceAccount, ledger: AccountLedger): ReloginResult
}

sealed interface ProbeResult {
    data object Ok : ProbeResult
    data object Unauthorized : ProbeResult
    data class Transient(val reason: String) : ProbeResult
}

sealed interface ReloginResult {
    data object Ok : ReloginResult
    data class Fail(val reason: String, val needsHuman: Boolean) : ReloginResult
}

class UnauthorizedException : Exception("401")

class TokenBroker(
    private val ledger: AccountLedger,
    private val drivers: Map<String, ServiceAuthDriver>,
    private val clock: () -> Long = System::currentTimeMillis,
) {
    private val locks = ConcurrentHashMap<String, Mutex>()
    private fun lock(id: String) = locks.getOrPut(id) { Mutex() }

    /** 用该号的有效 token 执行 block；block 抛 UnauthorizedException 时自动刷新重试一次。 */
    suspend fun <T> withToken(account: ServiceAccount, block: suspend (String) -> T): T {
        val t1 = validToken(account, force = false) ?: throw UnauthorizedException()
        return try { block(t1) } catch (e: UnauthorizedException) {
            val t2 = validToken(account, force = true) ?: run { markExpiredAndRelogin(account); throw e }
            block(t2)
        }
    }

    private suspend fun validToken(a: ServiceAccount, force: Boolean): String? = lock(a.id).withLock {
        val s = ledger.session(a.id)
        val tok = ledger.reveal(a.id, SecretKind.ACCESS_TOKEN)
        val fresh = tok != null && (s.expiresAt == 0L || s.expiresAt - clock() > ConnPolicy.REFRESH_SKEW_MS)
        if (fresh && !force) return@withLock tok
        val rt = ledger.reveal(a.id, SecretKind.REFRESH_TOKEN) ?: return@withLock if (force) null else tok
        val d = drivers[a.serviceId] ?: return@withLock null
        val (newTok, exp) = d.refresh(a, rt) ?: return@withLock null
        ledger.seal(a.id, SecretKind.ACCESS_TOKEN, newTok)
        ledger.saveSession(s.copy(expiresAt = exp))
        newTok
    }

    /** 探活一次（ProbeWorker / 回前台补验调用）。 */
    suspend fun probe(a: ServiceAccount): SessionInfo {
        val d = drivers[a.serviceId] ?: return ledger.session(a.id)
        val now = clock()
        val ev = try {
            when (val r = withToken(a) { d.probe(a, it).also { res -> if (res is ProbeResult.Unauthorized) throw UnauthorizedException() } }) {
                ProbeResult.Ok -> ConnEvent.ProbeOk(now)
                is ProbeResult.Transient -> ConnEvent.ProbeTransient(now, r.reason)
                ProbeResult.Unauthorized -> ConnEvent.ProbeUnauthorized(now)
            }
        } catch (_: UnauthorizedException) { ConnEvent.ProbeUnauthorized(now) }
          catch (t: Throwable) { ConnEvent.ProbeTransient(now, t.message ?: "网络异常") }
        val next = ConnReducer.reduce(ledger.session(a.id), ev)
        ledger.saveSession(next)
        if (ConnReducer.shouldAutoRelogin(next)) return relogin(a)
        return next
    }

    private suspend fun markExpiredAndRelogin(a: ServiceAccount) {
        ledger.saveSession(ConnReducer.reduce(ledger.session(a.id), ConnEvent.ProbeUnauthorized(clock())))
        relogin(a)
    }

    /** 失效自动重登（同号串行，防止两个探活同时触发两次登录）。 */
    suspend fun relogin(a: ServiceAccount): SessionInfo = lock("relogin:" + a.id).withLock {
        val cur = ledger.session(a.id)
        if (!ConnReducer.shouldAutoRelogin(cur)) return@withLock cur
        ledger.saveSession(ConnReducer.reduce(cur, ConnEvent.ReloginStarted))
        val d = drivers[a.serviceId] ?: return@withLock cur
        val after = when (val r = d.relogin(a, ledger)) {
            ReloginResult.Ok -> ConnReducer.reduce(ledger.session(a.id), ConnEvent.CredentialObtained)
            is ReloginResult.Fail -> ConnReducer.reduce(ledger.session(a.id), ConnEvent.ReloginFailed(r.reason, r.needsHuman))
        }
        ledger.saveSession(after)
        if (after.state == ConnState.VERIFYING) probeNoRelogin(a) else after
    }

    private suspend fun probeNoRelogin(a: ServiceAccount): SessionInfo {
        val d = drivers[a.serviceId] ?: return ledger.session(a.id)
        val tok = ledger.reveal(a.id, SecretKind.ACCESS_TOKEN) ?: return ledger.session(a.id)
        val now = clock()
        val ev = when (val r = runCatching { d.probe(a, tok) }.getOrElse { ProbeResult.Transient(it.message ?: "网络异常") }) {
            ProbeResult.Ok -> ConnEvent.ProbeOk(now)
            ProbeResult.Unauthorized -> ConnEvent.ProbeUnauthorized(now)
            is ProbeResult.Transient -> ConnEvent.ProbeTransient(now, r.reason)
        }
        return ConnReducer.reduce(ledger.session(a.id), ev).also(ledger::saveSession)
    }
}
