package com.omegabot.next.connect

// 【新增】官方 OAuth 走系统浏览器（Custom Tabs）+ PKCE，回跳 App —— 解决“Google 内置浏览器被拒”
// （Google 对嵌入式 WebView 返回 403 disallowed_useragent，这是政策，WebView 里怎么改 UA 都不该绕）。
// 依赖 openid/AppAuth-Android 0.11.1（Apache-2.0）。
//
// ⚠ 1.0.8 源码 AntigravityOAuthManager / GeminiOAuthManager 硬编码了 Google client secret（仓库已脱敏为
//   REDACTED-...）。原 secret 视为已泄露，需主人在 Google Cloud Console 轮换；新代码一律“公开客户端 + PKCE”，
//   不放任何 secret。client_id 由主人在“应用连接 › 管理 › 高级”里自填，存本机加密（见 OAuthClientConfig）。
//
// Manifest：AppAuth 的 RedirectUriReceiverActivity 需要 manifestPlaceholders["appAuthRedirectScheme"] = "com.omegabot.app"
// 回跳地址：com.omegabot.app:/oauth2redirect

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import net.openid.appauth.*
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

data class OAuthClientConfig(
    val authEndpoint: String,       // 例：https://accounts.google.com/o/oauth2/v2/auth
    val tokenEndpoint: String,      // 例：https://oauth2.googleapis.com/token
    val clientId: String,           // 占位：<YOUR_CLIENT_ID>，主人自填，不进代码
    val scopes: List<String>,
    val redirect: String = "com.omegabot.app:/oauth2redirect",
)

class OAuthHandoff(private val context: Context) {
    private val service by lazy { AuthorizationService(context) }

    /** 第一步：拼授权请求，loginHint 填该号邮箱，确保回来的是这个号而不是浏览器里默认登录的号。 */
    fun buildIntent(cfg: OAuthClientConfig, loginHint: String?): Intent {
        val sc = AuthorizationServiceConfiguration(Uri.parse(cfg.authEndpoint), Uri.parse(cfg.tokenEndpoint))
        val req = AuthorizationRequest.Builder(sc, cfg.clientId, ResponseTypeValues.CODE, Uri.parse(cfg.redirect))
            .setScopes(cfg.scopes)
            .setLoginHint(loginHint)
            .setPrompt("select_account")   // 多号场景强制选号，防“串号”
            .build()                       // AppAuth 默认生成 PKCE code_verifier/challenge(S256)
        return service.getAuthorizationRequestIntent(req)
    }

    /** 第二步：Activity onActivityResult / ActivityResult 回调里交换 token。 */
    suspend fun exchange(data: Intent): Result<TokenResponse> = suspendCoroutine { cont ->
        val resp = AuthorizationResponse.fromIntent(data)
        val ex = AuthorizationException.fromIntent(data)
        if (resp == null) { cont.resume(Result.failure(ex ?: IllegalStateException("授权被取消"))); return@suspendCoroutine }
        service.performTokenRequest(resp.createTokenExchangeRequest()) { tr, e ->
            cont.resume(if (tr != null) Result.success(tr) else Result.failure(e ?: IllegalStateException("换取令牌失败")))
        }
    }

    /** 拿到 token 后按号加密入台账：A 号的 token 只会写进 A 号行。 */
    fun persist(ledger: AccountLedger, account: ServiceAccount, tr: TokenResponse) {
        tr.accessToken?.let { ledger.seal(account.id, SecretKind.ACCESS_TOKEN, it) }
        tr.refreshToken?.let { ledger.seal(account.id, SecretKind.REFRESH_TOKEN, it) }
        val s = ledger.session(account.id)
        ledger.saveSession(ConnReducer.reduce(s, ConnEvent.CredentialObtained).copy(expiresAt = tr.accessTokenExpirationTime ?: 0L))
    }

    fun dispose() = service.dispose()
}
