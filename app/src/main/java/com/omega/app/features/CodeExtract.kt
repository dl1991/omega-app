package com.omega.app.features

/**
 * 验证码提取与邮箱打码：纯 Kotlin，无依赖。
 *
 * 提取策略（按优先级）：
 * 1. 关键词（验证码/校验码/动态码/一次性密码/OTP/code…）附近 24 字内的 4-8 位数字，
 *    关键词在前（「验证码是 123456」）或在后（「123456 是您的验证码」）都认，
 *    也认分组写法「123 456」「123-456」（返回时去掉分隔符）；
 * 2. 方括号包住的数字（【123456】）；
 * 3. 全文独立的数字串，优先 6 位，其次 4/5/7/8 位；
 *    这一档会排除年份（1900-2099 的 4 位数）和日期片段，避免把日期当验证码。
 * 数字串必须是独立的：更长数字串（如手机号、订单号）里的一段不会被截出来。
 * 只提取纯数字验证码；找不到返回 null。
 */
object CodeExtract {

    private val KEYWORDS = listOf(
        "验证码", "校验码", "动态码", "一次性密码", "一次性口令", "确认码",
        "verification code", "verify code", "passcode", "otp", "code", "pin",
    )

    // 独立的 4-8 位数字，或 3+3 / 4+4 分组写法
    private const val CODE = """(?:\d{3,4}[\s-]\d{3,4}|\d{4,8})"""
    private val CODE_RE = Regex("""(?<!\d)($CODE)(?!\d)""")
    // 用 alternation 而不是字符类写方括号，避免 Java 正则把字符类里的 [ 当嵌套类吞掉捕获组
    private val BRACKET_RE = Regex("""(?:【|\[|\(|（)\s*($CODE)\s*(?:】|\]|\)|）)""")

    fun extractVerificationCode(text: String): String? {
        if (text.isBlank()) return null

        // 1) 关键词附近：取离关键词最近的候选
        keywordCandidate(text)?.let { return it }

        // 2) 方括号包住的
        BRACKET_RE.find(text)?.let { m ->
            normalize(m.groupValues[1])?.let { return it }
        }

        // 3) 全文兜底：优先 6 位，其次 4/5/7/8 位；排除年份与日期片段
        val candidates = CODE_RE.findAll(text)
            .mapNotNull { m -> normalize(m.groupValues[1])?.let { it to m.range } }
            .filterNot { (code, range) -> isYearLike(code) || isDateFragment(text, range) }
            .map { it.first }
            .toList()
        for (len in listOf(6, 4, 5, 7, 8)) {
            candidates.firstOrNull { it.length == len }?.let { return it }
        }
        return null
    }

    /**
     * 邮箱打码：保留本地部分前两位（本地部分只有 1-2 位时保留 1 位），其余用 *** 代替，
     * 域名原样保留。如 deningyang740@gmail.com -> de***@gmail.com。
     * 不是邮箱格式时：保留首字符 + ***；空串返回空串。
     */
    fun extractApiKey(text: String): String? {
        val patterns = listOf(
            Regex("sk-[A-Za-z0-9_\\-]{20,}"),
            Regex("ghp_[A-Za-z0-9]{30,}"),
            Regex("github_pat_[A-Za-z0-9_]{20,}"),
            Regex("AIza[A-Za-z0-9_\\-]{30,}"),
        )
        for (re in patterns) re.find(text)?.let { return it.value }
        return null
    }
    fun maskEmail(email: String): String {
        val s = email.trim()
        if (s.isEmpty()) return ""
        val at = s.lastIndexOf('@')
        if (at <= 0 || at == s.length - 1) return s.first() + "***"
        val local = s.substring(0, at)
        val domain = s.substring(at + 1)
        val keep = if (local.length <= 2) 1 else 2
        return local.take(keep) + "***@" + domain
    }

    // ---- 内部 ----

    /** 在每个关键词前后各 24 字窗口里找候选，返回离关键词最近的一个。 */
    private fun keywordCandidate(text: String): String? {
        val lower = text.lowercase()
        var best: Pair<Int, String>? = null // 距离 to 验证码
        for (kw in KEYWORDS) {
            var from = 0
            while (true) {
                val idx = lower.indexOf(kw, from)
                if (idx < 0) break
                from = idx + kw.length
                // 英文关键词要求词边界，避免 "decode" 里的 code 误触发
                if (kw.all { it.isLetter() || it == ' ' }) {
                    val before = lower.getOrNull(idx - 1)
                    val after = lower.getOrNull(idx + kw.length)
                    if (before?.isLetter() == true || after?.isLetter() == true) continue
                }
                val winStart = maxOf(0, idx - 24)
                val winEnd = minOf(text.length, idx + kw.length + 24)
                for (m in CODE_RE.findAll(text.substring(winStart, winEnd))) {
                    val code = normalize(m.groupValues[1]) ?: continue
                    val codeStart = winStart + m.range.first
                    val codeEnd = winStart + m.range.last + 1
                    val distance = when {
                        codeEnd <= idx -> idx - codeEnd
                        codeStart >= idx + kw.length -> codeStart - (idx + kw.length)
                        else -> 0
                    }
                    if (best == null || distance < best.first) best = distance to code
                }
            }
        }
        return best?.second
    }

    /** 去掉分组分隔符后校验位数 4-8。 */
    private fun normalize(raw: String): String? {
        val digits = raw.filter { it.isDigit() }
        return digits.takeIf { it.length in 4..8 }
    }

    private fun isYearLike(code: String): Boolean =
        code.length == 4 && (code.toIntOrNull() ?: 0) in 1900..2099

    /** 紧贴 - / . 年月日 等日期分隔符的数字段（如 2026-12-16 里的 12、16 本就不足 4 位；
     *  这里主要防 20261216 这类 8 位日期和 12月16日 旁边的数字）。 */
    private fun isDateFragment(text: String, range: IntRange): Boolean {
        val before = text.getOrNull(range.first - 1)
        val after = text.getOrNull(range.last + 1)
        if (before in listOf('-', '/', '.') || after in listOf('-', '/', '.')) return true
        if (after in listOf('年', '月', '日', '号')) return true
        // 8 位且像 YYYYMMDD
        val digits = text.substring(range).filter { it.isDigit() }
        if (digits.length == 8) {
            val year = digits.substring(0, 4).toIntOrNull() ?: 0
            val month = digits.substring(4, 6).toIntOrNull() ?: 0
            val day = digits.substring(6, 8).toIntOrNull() ?: 0
            if (year in 1900..2099 && month in 1..12 && day in 1..31) return true
        }
        return false
    }
}
