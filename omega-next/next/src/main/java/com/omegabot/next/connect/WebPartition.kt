package com.omegabot.next.connect

// 【新增】每号独立 WebView 分区（cookie / localStorage / IndexedDB / 缓存 / Service Worker 全隔离）。
// 用 androidx.webkit 1.12.1 正式 API（实包已带 webkit 1.12.1，不用反射）：
//   ProfileStore.getInstance().getOrCreateProfile(name) + WebViewCompat.setProfile(webView, name)
// 要求系统 WebView ≥ 123（WebViewFeature.MULTI_PROFILE）。不支持时：
//   兜底 = 登录前清空默认 CookieManager → 登录 → 导出该号 cookie 加密存 COOKIE_JAR → 用完清空；
//   并在 UI 明说“本机 WebView 版本过低，多号需串行使用”（不假装隔离）。
// 网络身份：每个分区独立 cookie + 独立 UA 后缀（不伪造设备指纹）；同服务两号同时调用走各自 token，不共享连接池 cookie。

import android.webkit.CookieManager
import android.webkit.WebView
import androidx.webkit.ProfileStore
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewFeature

object WebPartition {
    val supported: Boolean get() = WebViewFeature.isFeatureSupported(WebViewFeature.MULTI_PROFILE)

    /** 必须在 webView.loadUrl 之前调用。返回 false = 走兜底串行模式。 */
    fun bind(webView: WebView, account: ServiceAccount): Boolean {
        if (!supported) return false
        ProfileStore.getInstance().getOrCreateProfile(account.partition)
        WebViewCompat.setProfile(webView, account.partition)
        return true
    }

    fun cookieManager(account: ServiceAccount): CookieManager =
        if (supported) ProfileStore.getInstance().getOrCreateProfile(account.partition).cookieManager
        else CookieManager.getInstance()

    /** 删号时清分区（cookie、存储全清），配合 AccountKeyVault.destroy 彻底不留痕。 */
    fun wipe(account: ServiceAccount) {
        if (supported) runCatching { ProfileStore.getInstance().deleteProfile(account.partition) }
        else CookieManager.getInstance().removeAllCookies(null)
    }
}
