package com.omegabot.next.connect

// 【新增】验证码按号对号（纯 Kotlin，单测 test/OtpMatcherTest.kt）。
// 来源只限主人自己已连接的邮箱（宿主 mibot/mail 读信），规则：
//   收件邮箱 == 该号登录邮箱  AND  发件域名 ∈ 该服务官方发信域  AND  收信时间 ∈ [发起登录-30s, 发起登录+10min]
//   三条全中才取码；多封命中取最新一封；任何一条不中 → 不取，绝不跨号。
// 图片/滑块验证码不在这里处理：交给主人手动（沿用 1.0.8 既有规则）。

data class MailMsg(val to: String, val from: String, val subject: String, val body: String, val receivedAt: Long)

data class OtpRequest(
    val accountEmail: String,
    val senderDomains: Set<String>,     // 例：setOf("github.com", "noreply.github.com")
    val requestedAt: Long,
)

object OtpMatcher {
    private const val BEFORE_MS = 30_000L
    private const val AFTER_MS = 10 * 60_000L
    // 4~8 位数字，或 6 位字母数字混合；优先“验证码/code/码”附近的
    private val NEAR = Regex("(?:验证码|校验码|动态码|code|Code|CODE|码)[^0-9A-Za-z]{0,12}([0-9]{4,8}|[A-Z0-9]{6})")
    private val BARE = Regex("(?<![0-9])([0-9]{6})(?![0-9])")

    fun match(req: OtpRequest, inbox: List<MailMsg>): String? {
        val want = req.accountEmail.trim().lowercase()
        return inbox.asSequence()
            .filter { addr(it.to) == want }
            .filter { m -> val d = domain(m.from); req.senderDomains.any { d == it || d.endsWith(".$it") } }
            .filter { it.receivedAt in (req.requestedAt - BEFORE_MS)..(req.requestedAt + AFTER_MS) }
            .sortedByDescending { it.receivedAt }
            .mapNotNull { extract(it.subject + "\n" + it.body) }
            .firstOrNull()
    }

    fun extract(text: String): String? =
        NEAR.find(text)?.groupValues?.get(1) ?: BARE.find(text)?.groupValues?.get(1)

    private fun addr(s: String) = (Regex("<([^>]+)>").find(s)?.groupValues?.get(1) ?: s).trim().lowercase()
    private fun domain(from: String) = addr(from).substringAfter('@')
}
