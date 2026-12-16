package com.omega.app.features

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedInputStream
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.OutputStream
import java.net.InetSocketAddress
import java.nio.charset.Charset
import java.util.Base64
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory

/**
 * 邮箱取验证码：手写最小 IMAP over SSL 客户端（默认 993），不引入邮件库。
 *
 * 流程：连接握手（校验证书主机名）→ LOGIN →（尽力发 ID，163 等邮箱
 * 不发 ID 会报 Unsafe Login）→ SELECT INBOX → SEARCH UNSEEN/ALL →
 * 对最近几封 FETCH BODY.PEEK[] 前 64KB（不标已读）→ 解 MIME
 * （base64 / quoted-printable / RFC2047 主题 / HTML 去标签）→ 正则提取验证码。
 *
 * 凭证只出现在 LOGIN 命令里，不写日志、不落盘、不进返回字符串；
 * 失败也返回一句人话说明，不抛异常（协程取消除外）。
 * 密码请用邮箱的授权码/应用专用密码，不是登录密码。
 */
object MailCode {

    private const val CONNECT_TIMEOUT_MS = 15_000
    private const val READ_TIMEOUT_MS = 20_000
    private const val FETCH_BYTES = 65_536
    private val LATIN1: Charset = Charsets.ISO_8859_1

    /**
     * 取最近邮件里的验证码。
     *
     * @param host IMAP 服务器，如 imap.163.com / imap.qq.com / imap.gmail.com
     * @param unseenOnly true 只查未读；false 查全部最近邮件（默认，
     *                   验证码邮件可能已被手机端读过）
     * @param maxMessages 最多往回查几封（1..20）
     * @return 成功如「验证码：123456\n主题：…\n发件人：…」，
     *         没找到/失败返回说明字符串。
     */
    suspend fun fetchLatestCode(
        host: String,
        user: String,
        password: String,
        port: Int = 993,
        unseenOnly: Boolean = false,
        maxMessages: Int = 5
    ): String = withContext(Dispatchers.IO) {
        try {
            fetchBlocking(host.trim(), user.trim(), password, port, unseenOnly, maxMessages)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val detail = (e.message ?: e.javaClass.simpleName)
                .replace(password, "***").replace(user, "***").take(160)
            "邮箱取码失败：$detail。检查服务器地址、网络、授权码和 IMAP 开关。"
        }
    }

    private fun fetchBlocking(
        host: String,
        user: String,
        password: String,
        port: Int,
        unseenOnly: Boolean,
        maxMessages: Int
    ): String {
        if (host.isEmpty() || user.isEmpty() || password.isEmpty()) {
            return "邮箱取码失败：服务器、账号、授权码不能为空。"
        }
        val socket = (SSLSocketFactory.getDefault().createSocket() as SSLSocket).apply {
            soTimeout = READ_TIMEOUT_MS
            // 开主机名校验，否则任何有效证书都能冒充邮箱服务器。
            sslParameters = sslParameters.apply {
                endpointIdentificationAlgorithm = "HTTPS"
            }
            connect(InetSocketAddress(host, port), CONNECT_TIMEOUT_MS)
            startHandshake()
        }
        var loggedIn = false
        val conn = ImapConnection(socket)
        try {
            conn.readGreeting()
            val login = conn.command("LOGIN ${quote(user)} ${quote(password)}")
            if (login.status != "OK") {
                return "邮箱登录失败：检查账号、授权码（不是登录密码）和 IMAP 开关。" +
                    "服务器回应：${serverReason(login, user, password)}"
            }
            loggedIn = true
            // 163 等邮箱要求客户端先自报家门，否则 SELECT 报 Unsafe Login；
            // 不支持 ID 的服务器回 BAD，忽略即可。
            try {
                conn.command("ID (\"name\" \"Omega\" \"version\" \"1.0\")")
            } catch (_: Exception) {
                // 尽力而为。
            }
            val select = conn.command("SELECT INBOX")
            if (select.status != "OK") {
                return "打开收件箱失败。服务器回应：${serverReason(select, user, password)}"
            }
            val search = conn.command(if (unseenOnly) "SEARCH UNSEEN" else "SEARCH ALL")
            if (search.status != "OK") {
                return "搜索邮件失败。服务器回应：${serverReason(search, user, password)}"
            }
            val ids = search.text.lineSequence()
                .filter { it.startsWith("* SEARCH") }
                .flatMap { it.removePrefix("* SEARCH").trim().split(Regex("\\s+")) }
                .mapNotNull { it.toLongOrNull() }
                .toList()
            if (ids.isEmpty()) {
                return if (unseenOnly) "收件箱没有未读邮件，没找到验证码。"
                else "收件箱是空的，没找到验证码。"
            }
            val recentIds = ids.takeLast(maxMessages.coerceIn(1, 20)).reversed()
            var latestSubject: String? = null
            for (id in recentIds) {
                val fetched = conn.command("FETCH $id (BODY.PEEK[]<0.$FETCH_BYTES>)")
                if (fetched.status != "OK") continue
                val rawBytes = fetched.literals.maxByOrNull { it.size } ?: continue
                // 用 Latin-1 把字节 1:1 映射成字符，MIME 解码时再还原字节。
                val raw = String(rawBytes, LATIN1)
                val headers = headerBlock(raw)
                val subject = decodeHeader(headerValue(headers, "Subject").orEmpty())
                val from = decodeHeader(headerValue(headers, "From").orEmpty())
                val date = headerValue(headers, "Date").orEmpty()
                if (latestSubject == null && subject.isNotBlank()) latestSubject = subject
                val code = extractCode(subject) ?: extractCode(readableText(raw, 0))
                if (code != null) {
                    return buildString {
                        append("验证码：").append(code)
                        if (subject.isNotBlank()) append("\n主题：").append(subject.take(120))
                        if (from.isNotBlank()) append("\n发件人：").append(from.take(120))
                        if (date.isNotBlank()) append("\n日期：").append(date.take(60))
                    }
                }
            }
            return "最近 ${recentIds.size} 封邮件里没找到验证码" +
                (latestSubject?.let { "（最新主题：${it.take(80)}）" } ?: "") +
                "。等邮件到齐再试，或加大查找封数。"
        } finally {
            if (loggedIn) {
                try {
                    socket.soTimeout = 3_000
                    conn.command("LOGOUT")
                } catch (_: Exception) {
                    // 直接关连接即可。
                }
            }
            try {
                socket.close()
            } catch (_: Exception) {
                // 已关。
            }
        }
    }

    // ---------- 验证码提取 ----------

    /**
     * 从一段文字里提取验证码：先认「验证码：123456」这类带上下文的，
     * 再认独立的 6 位数字，最后才认 4~8 位数字（排除年份）。
     * 找不到返回 null。
     */
    fun extractCode(text: String): String? {
        if (text.isBlank()) return null
        // 「1 2 3 4 5 6」这种空格分隔的先拼起来。
        val normalized = text.replace(Regex("\\b(?:\\d[ ]){3,7}\\d\\b")) {
            it.value.replace(" ", "")
        }
        val keyword =
            "(?:验证码|校验码|确认码|动态码|安全码|一次性密码|" +
                "verification\\s*code|security\\s*code|one[- ]?time\\s*(?:code|password)|" +
                "passcode|otp)"
        val contextual = listOf(
            Regex("$keyword[^0-9。；;]{0,24}([0-9]{4,8})", RegexOption.IGNORE_CASE),
            Regex("\\bcode\\b[^0-9。；;]{0,16}([0-9]{4,8})", RegexOption.IGNORE_CASE),
            Regex("([0-9]{4,8})[^0-9\\n]{0,16}$keyword", RegexOption.IGNORE_CASE)
        )
        for (pattern in contextual) {
            pattern.find(normalized)?.groupValues?.getOrNull(1)?.let { return it }
        }
        // 字母+数字混合码（如 A3F9K2）：必须含数字，避免把英文词当码。
        val mixed = Regex(
            "$keyword[^A-Za-z0-9]{0,16}([A-Za-z0-9]{4,8})\\b", RegexOption.IGNORE_CASE
        )
        for (match in mixed.findAll(normalized)) {
            val candidate = match.groupValues[1]
            if (candidate.any { it.isDigit() } && candidate.any { it.isLetter() }) {
                return candidate.uppercase()
            }
        }
        // 兜底：去掉链接/邮箱/日期/时间后再找独立数字串。
        val cleaned = normalized
            .replace(Regex("https?://\\S+"), " ")
            .replace(Regex("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+"), " ")
            .replace(Regex("\\b\\d{4}[-/]\\d{1,2}[-/]\\d{1,2}\\b"), " ")
            .replace(Regex("\\b\\d{1,2}:\\d{2}(:\\d{2})?\\b"), " ")
        Regex("\\b\\d{6}\\b").find(cleaned)?.let { return it.value }
        for (match in Regex("\\b\\d{4,8}\\b").findAll(cleaned)) {
            val v = match.value
            if (v.length == 4 && v.toInt() in 1900..2099) continue // 年份不算
            return v
        }
        return null
    }

    // ---------- IMAP 协议层 ----------

    private data class ImapResponse(
        val status: String,
        val text: String,
        val literals: List<ByteArray>
    )

    private class ImapConnection(socket: SSLSocket) {
        private val input = BufferedInputStream(socket.inputStream)
        private val output: OutputStream = socket.outputStream
        private var tagSeq = 0

        /** 读服务器问候，直到 * OK / * PREAUTH。 */
        fun readGreeting() {
            repeat(20) {
                val line = readLine() ?: throw IOException("服务器直接断开了连接")
                when {
                    line.startsWith("* OK") || line.startsWith("* PREAUTH") -> return
                    line.startsWith("* BYE") ->
                        throw IOException("服务器拒绝连接：${line.take(120)}")
                }
            }
            throw IOException("服务器问候异常，不是 IMAP 服务？")
        }

        /** 发一条命令，读到带 tag 的完成行；字面量（literal）单独收集。 */
        fun command(text: String): ImapResponse {
            val tag = "a%03d".format(++tagSeq)
            output.write("$tag $text\r\n".toByteArray(Charsets.UTF_8))
            output.flush()
            val sb = StringBuilder()
            val literals = mutableListOf<ByteArray>()
            while (true) {
                val line = readLine()
                    ?: throw IOException("连接中断，服务器没回完")
                val literalSize = LITERAL_AT_END.find(line)?.groupValues?.get(1)?.toIntOrNull()
                if (literalSize != null) {
                    literals += readExactly(literalSize)
                    sb.append(line).append('\n')
                    continue
                }
                sb.append(line).append('\n')
                if (line.startsWith("$tag ")) {
                    val status = line.removePrefix("$tag ")
                        .substringBefore(' ').uppercase()
                    return ImapResponse(status, sb.toString(), literals)
                }
            }
        }

        /** 读一行（去掉 CRLF），按 Latin-1 解码保字节；EOF 返回 null。 */
        private fun readLine(): String? {
            val buf = ByteArrayOutputStream()
            while (true) {
                val b = input.read()
                if (b == -1) {
                    return if (buf.size() == 0) null
                    else String(buf.toByteArray(), LATIN1).trimEnd('\r')
                }
                if (b == '\n'.code) {
                    return String(buf.toByteArray(), LATIN1).trimEnd('\r')
                }
                buf.write(b)
            }
        }

        private fun readExactly(n: Int): ByteArray {
            val bytes = ByteArray(n)
            var offset = 0
            while (offset < n) {
                val read = input.read(bytes, offset, n - offset)
                if (read == -1) throw IOException("连接中断，邮件内容没读完")
                offset += read
            }
            return bytes
        }

        companion object {
            private val LITERAL_AT_END = Regex("\\{(\\d+)\\+?\\}\\s*$")
        }
    }

    /** IMAP quoted-string 转义。 */
    private fun quote(s: String): String =
        "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"")
            .replace("\r", "").replace("\n", "") + "\""

    /** 服务器回应里摘一句给人看，凭证打码截断。 */
    private fun serverReason(resp: ImapResponse, user: String, password: String): String =
        resp.text.lineSequence()
            .lastOrNull { it.isNotBlank() }
            .orEmpty()
            .replace(password, "***").replace(user, "***")
            .take(160)

    // ---------- MIME 解码 ----------

    private fun headerBlock(raw: String): String {
        val idx = listOf(raw.indexOf("\r\n\r\n"), raw.indexOf("\n\n"))
            .filter { it >= 0 }.minOrNull()
        return if (idx == null) raw else raw.substring(0, idx)
    }

    private fun bodyBlock(raw: String): String {
        val crlf = raw.indexOf("\r\n\r\n")
        if (crlf >= 0) return raw.substring(crlf + 4)
        val lf = raw.indexOf("\n\n")
        return if (lf >= 0) raw.substring(lf + 2) else ""
    }

    private fun headerValue(headers: String, name: String): String? {
        val unfolded = headers.replace(Regex("\r?\n[ \t]+"), " ")
        return unfolded.lineSequence()
            .firstOrNull { it.startsWith("$name:", ignoreCase = true) }
            ?.substringAfter(':')?.trim()
    }

    /** RFC2047 encoded-word 解码（主题/发件人里的 =?utf-8?B?…?=）。 */
    private fun decodeHeader(value: String): String {
        if (!value.contains("=?")) return value.trim()
        return ENCODED_WORD.replace(value) { match ->
            val (charset, encoding, payload) = match.destructured
            try {
                val bytes = if (encoding.equals("B", ignoreCase = true)) {
                    decodeBase64(payload)
                } else {
                    decodeQuotedPrintable(payload.replace('_', ' ').toByteArray(LATIN1))
                }
                decodeBytes(bytes, charset)
            } catch (_: Exception) {
                match.value
            }
        }.trim()
    }

    /** 把原始邮件（Latin-1 映射的字节串）解成可读正文。 */
    private fun readableText(raw: String, depth: Int): String {
        if (depth > 3) return ""
        val headers = headerBlock(raw)
        val contentType = headerValue(headers, "Content-Type").orEmpty()
        val boundary = Regex("boundary=\"?([^\";]+)\"?", RegexOption.IGNORE_CASE)
            .find(contentType)?.groupValues?.get(1)?.trim()
        if (boundary != null && contentType.contains("multipart", ignoreCase = true)) {
            val plain = StringBuilder()
            val html = StringBuilder()
            for (part in bodyBlock(raw).split("--$boundary")) {
                val trimmed = part.trim('\r', '\n', '-')
                if (trimmed.isBlank()) continue
                val partType = headerValue(headerBlock(trimmed), "Content-Type").orEmpty()
                when {
                    partType.contains("multipart", ignoreCase = true) ->
                        plain.append(readableText(trimmed, depth + 1)).append('\n')
                    partType.contains("text/html", ignoreCase = true) ->
                        html.append(readableText(trimmed, depth + 1)).append('\n')
                    partType.isBlank() || partType.contains("text/plain", ignoreCase = true) ->
                        plain.append(readableText(trimmed, depth + 1)).append('\n')
                }
            }
            return if (plain.isNotBlank()) plain.toString() else html.toString()
        }
        val encoding = headerValue(headers, "Content-Transfer-Encoding")
            .orEmpty().lowercase()
        val charset = Regex("charset=\"?([^\";]+)\"?", RegexOption.IGNORE_CASE)
            .find(contentType)?.groupValues?.get(1)?.trim()
        val bodyBytes = bodyBlock(raw).toByteArray(LATIN1)
        val decoded = when {
            encoding.contains("base64") -> try {
                decodeBase64(String(bodyBytes, LATIN1))
            } catch (_: Exception) {
                bodyBytes
            }
            encoding.contains("quoted-printable") -> decodeQuotedPrintable(bodyBytes)
            else -> bodyBytes
        }
        val text = decodeBytes(decoded, charset)
        return if (contentType.contains("text/html", ignoreCase = true)) stripHtml(text)
        else text
    }

    private fun decodeBase64(text: String): ByteArray {
        val clean = text.filter { it.isLetterOrDigit() || it == '+' || it == '/' || it == '=' }
        val padded = clean + "=".repeat((4 - clean.length % 4) % 4)
        return Base64.getMimeDecoder().decode(padded)
    }

    private fun decodeQuotedPrintable(bytes: ByteArray): ByteArray {
        val out = ByteArrayOutputStream(bytes.size)
        var i = 0
        while (i < bytes.size) {
            val b = bytes[i].toInt() and 0xFF
            if (b == '='.code && i + 2 < bytes.size) {
                val hi = Character.digit(bytes[i + 1].toInt().toChar(), 16)
                val lo = Character.digit(bytes[i + 2].toInt().toChar(), 16)
                if (hi >= 0 && lo >= 0) {
                    out.write(hi * 16 + lo)
                    i += 3
                    continue
                }
            }
            if (b == '='.code) {
                // 软换行 =\r\n 或 =\n，跳过。
                var j = i + 1
                if (j < bytes.size && bytes[j] == '\r'.code.toByte()) j++
                if (j < bytes.size && bytes[j] == '\n'.code.toByte()) {
                    i = j + 1
                    continue
                }
            }
            out.write(b)
            i++
        }
        return out.toByteArray()
    }

    /** 按提示字符集解码；无提示时 UTF-8 与 GB18030 哪个乱码少用哪个。 */
    private fun decodeBytes(bytes: ByteArray, charsetHint: String?): String {
        if (charsetHint != null) {
            val normalized = when (charsetHint.lowercase()) {
                "gb2312", "gbk", "x-gbk" -> "GB18030"
                else -> charsetHint
            }
            try {
                return String(bytes, Charset.forName(normalized))
            } catch (_: Exception) {
                // 字符集不认识就走自动判断。
            }
        }
        val utf8 = String(bytes, Charsets.UTF_8)
        if (!utf8.contains('\uFFFD')) return utf8
        return try {
            val gb = String(bytes, Charset.forName("GB18030"))
            if (gb.count { it == '\uFFFD' } < utf8.count { it == '\uFFFD' }) gb else utf8
        } catch (_: Exception) {
            utf8
        }
    }

    private fun stripHtml(html: String): String {
        var s = html.replace(
            Regex("(?is)<(script|style)[^>]*>.*?</\\1>"), " "
        )
        s = s.replace(Regex("(?i)<br\\s*/?>"), "\n")
        s = s.replace(Regex("(?i)</(p|div|tr|li)>"), "\n")
        s = s.replace(Regex("<[^>]+>"), " ")
        s = s.replace("&nbsp;", " ").replace("&amp;", "&")
            .replace("&lt;", "<").replace("&gt;", ">")
            .replace("&quot;", "\"").replace("&#39;", "'").replace("&apos;", "'")
        s = Regex("&#(\\d+);").replace(s) { match ->
            match.groupValues[1].toIntOrNull()?.toChar()?.toString() ?: match.value
        }
        return s
    }

    private val ENCODED_WORD =
        Regex("=\\?([^?]+)\\?([bBqQ])\\?([^?]*)\\?=")
}
