package com.omegabot.next.mcp

// 【新增】Chrome DevTools MCP 远程插件（连皖皖云电脑上的 chrome-devtools-mcp 1.17.0）。
//
// 为什么不直接复用宿主 com.mibot.core.cap.mcp.HttpMcpEndpoint：它已实现 Streamable HTTP（可复用其握手思路），
// 但 McpResult 只有 (text, isError, costUnits) —— 图片内容在解析时被丢掉，take_screenshot 回不来。
// 这里用 ~200 行独立客户端保留 image 内容；若皖皖改宿主 McpResult 加 images 字段，可删本文件改用宿主端点（H-MCP-3）。
//
// 硬约束：
//  • 地址、令牌都不写死：主人在“插件 › 云浏览器”页自填，令牌用 AccountKeyVault 按“mcp.cloud-chrome”加密存本机。
//  • 只接受 https://（拒绝 http 与裸 IP+非 443 的明文），不做免鉴权直连。
//  • 不依赖 Cloudflare Quick Tunnel（已 530）；任何 HTTPS 反代都行，地址可随时改。
//  • 云浏览器是空档案：不假设有登录态；需要登录的站点由 agent 在云端走登录流程或交给主人。
//  • 令牌不进日志、不进聊天、不进崩溃报告（ACRA 过滤 Authorization 头）。
// 协议：MCP Streamable HTTP（2025-06-18；服务器回 2025-03-26 也兼容），JSON-RPC 2.0。

import com.omegabot.next.connect.AccountKeyVault
import com.omegabot.next.connect.SecretKind
import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicLong

// ---------------- 配置（本机加密） ----------------
class RemoteMcpConfigStore(context: Context, pluginId: String = "cloud-chrome") {
    // 每个远程 MCP 插件一份独立配置 + 独立加密密钥（云浏览器 / Simular box / 其他）
    private val prefs = context.getSharedPreferences("omega_remote_mcp_$pluginId", Context.MODE_PRIVATE)
    private val id = "mcp.$pluginId"

    var url: String?
        get() = prefs.getString("url", null)
        set(v) { prefs.edit().putString("url", v).apply() }

    fun saveToken(token: String) = prefs.edit().putString("tok", AccountKeyVault.seal(id, SecretKind.API_KEY, token)).apply()
    fun token(): String? = prefs.getString("tok", null)?.let { AccountKeyVault.reveal(id, SecretKind.API_KEY, it) }
    fun hasToken() = prefs.contains("tok")
    fun clear() { prefs.edit().clear().apply(); AccountKeyVault.destroy(id) }

    companion object {
        /** 返回 null = 合法；否则返回人话错误。 */
        fun validateUrl(u: String): String? {
            val x = u.trim()
            if (!x.startsWith("https://")) return "只支持 https:// 地址"
            if (x.contains("@")) return "地址里不能带账号密码"
            if (x.contains("trycloudflare.com")) return "Quick Tunnel 已不可用（530），请换固定 HTTPS 地址"
            return null
        }
    }
}

// ---------------- 结果模型（保留图片） ----------------
sealed interface McpContent {
    data class Text(val text: String) : McpContent
    data class Image(val base64: String, val mime: String) : McpContent   // image/png | image/jpeg | image/webp
    data class ImageFile(val path: String) : McpContent                   // DSH 插件回传的本地图片文件
    data class Other(val type: String, val raw: String) : McpContent
}

data class McpCallResult(val content: List<McpContent>, val isError: Boolean, val tookMs: Long)

enum class McpErrorCode(val zh: String) {
    CONFIG_MISSING("未配置地址或令牌"),
    UNAUTHORIZED("令牌无效或已过期（401/403）"),
    UNREACHABLE("连不上云电脑（DNS/网络/证书）"),
    TIMEOUT("云端响应超时"),
    SESSION_EXPIRED("会话已失效，已自动重连"),
    TOOL_ERROR("工具执行报错"),
    PROTOCOL("协议不匹配"),
    RATE_LIMITED("云端限流（429）"),
    SERVER("云端服务错误（5xx）"),
}

class McpException(val code: McpErrorCode, detail: String? = null) : IOException(code.zh + (detail?.let { "：$it" } ?: ""))

data class McpToolInfo(
    val name: String, val description: String, val inputSchema: JSONObject,
    val readOnlyHint: Boolean?, val destructiveHint: Boolean?,
)

// ---------------- 客户端 ----------------
class RemoteMcpClient(
    private val cfg: RemoteMcpConfigStore,
    private val http: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS).readTimeout(90, TimeUnit.SECONDS)   // 性能 trace 类工具可能 60s+
        .callTimeout(120, TimeUnit.SECONDS).build(),
) {
    private val ids = AtomicLong(1)
    @Volatile private var sessionId: String? = null
    @Volatile private var protocol = "2025-06-18"

    private fun endpoint(): Pair<String, String> {
        val u = cfg.url ?: throw McpException(McpErrorCode.CONFIG_MISSING)
        val t = cfg.token() ?: throw McpException(McpErrorCode.CONFIG_MISSING)
        return u to t
    }

    suspend fun connect(): JSONObject = withContext(Dispatchers.IO) {
        sessionId = null
        val r = rpcRaw("initialize", JSONObject()
            .put("protocolVersion", protocol)
            .put("capabilities", JSONObject())
            .put("clientInfo", JSONObject().put("name", "omega-android").put("version", "next-53")))
        r.optString("protocolVersion").takeIf { it.isNotEmpty() }?.let { protocol = it }
        notify("notifications/initialized")
        r
    }

    suspend fun listTools(): List<McpToolInfo> = withContext(Dispatchers.IO) {
        ensure()
        val out = mutableListOf<McpToolInfo>(); var cursor: String? = null
        do {
            val res = rpc("tools/list", JSONObject().apply { cursor?.let { put("cursor", it) } })
            val arr = res.optJSONArray("tools") ?: JSONArray()
            for (i in 0 until arr.length()) {
                val t = arr.getJSONObject(i); val ann = t.optJSONObject("annotations")
                out += McpToolInfo(t.getString("name"), t.optString("description"), t.optJSONObject("inputSchema") ?: JSONObject(),
                    ann?.takeIf { it.has("readOnlyHint") }?.getBoolean("readOnlyHint"),
                    ann?.takeIf { it.has("destructiveHint") }?.getBoolean("destructiveHint"))
            }
            cursor = res.optString("nextCursor").takeIf { it.isNotEmpty() }
        } while (cursor != null)
        out
    }

    suspend fun call(name: String, args: JSONObject): McpCallResult = withContext(Dispatchers.IO) {
        ensure()
        val t0 = System.currentTimeMillis()
        val res = rpc("tools/call", JSONObject().put("name", name).put("arguments", args))
        val arr = res.optJSONArray("content") ?: JSONArray()
        val content = (0 until arr.length()).map { i ->
            val c = arr.getJSONObject(i)
            when (c.optString("type")) {
                "text" -> McpContent.Text(c.optString("text"))
                "image" -> McpContent.Image(c.optString("data"), c.optString("mimeType", "image/png"))
                else -> McpContent.Other(c.optString("type"), c.toString().take(2000))
            }
        }
        McpCallResult(content, res.optBoolean("isError", false), System.currentTimeMillis() - t0)
    }

    private suspend fun ensure() { if (sessionId == null) connect() }

    /** 会话 404 → 自动重握手重试一次（服务端重启/会话过期）。 */
    private suspend fun rpc(method: String, params: JSONObject): JSONObject = try { rpcRaw(method, params) }
        catch (e: McpException) { if (e.code == McpErrorCode.SESSION_EXPIRED) { sessionId = null; connect(); rpcRaw(method, params) } else throw e }

    private fun rpcRaw(method: String, params: JSONObject): JSONObject {
        val (url, token) = endpoint()
        val id = ids.getAndIncrement()
        val body = JSONObject().put("jsonrpc", "2.0").put("id", id).put("method", method).put("params", params).toString()
        val req = Request.Builder().url(url)
            .header("Authorization", "Bearer $token")
            .header("Accept", "application/json, text/event-stream")
            .header("MCP-Protocol-Version", protocol)
            .apply { sessionId?.let { header("Mcp-Session-Id", it) } }
            .post(body.toRequestBody("application/json".toMediaType())).build()
        val resp = try { http.newCall(req).execute() } catch (e: java.net.SocketTimeoutException) { throw McpException(McpErrorCode.TIMEOUT) }
            catch (e: IOException) { throw McpException(McpErrorCode.UNREACHABLE, e.javaClass.simpleName) }
        resp.use { r ->
            when (r.code) {
                401, 403 -> throw McpException(McpErrorCode.UNAUTHORIZED)
                404 -> if (sessionId != null) throw McpException(McpErrorCode.SESSION_EXPIRED) else throw McpException(McpErrorCode.PROTOCOL, "404 路径不对？")
                429 -> throw McpException(McpErrorCode.RATE_LIMITED)
                in 500..599 -> throw McpException(McpErrorCode.SERVER, "HTTP ${r.code}")
            }
            if (!r.isSuccessful) throw McpException(McpErrorCode.PROTOCOL, "HTTP ${r.code}")
            r.header("Mcp-Session-Id")?.let { sessionId = it }
            val text = r.body?.string().orEmpty()
            val json = if (r.header("Content-Type").orEmpty().startsWith("text/event-stream")) pickSse(text, id) else JSONObject(text)
            json.optJSONObject("error")?.let { throw McpException(McpErrorCode.TOOL_ERROR, it.optString("message")) }
            return json.optJSONObject("result") ?: JSONObject()
        }
    }

    private fun notify(method: String) {
        val (url, token) = endpoint()
        val body = JSONObject().put("jsonrpc", "2.0").put("method", method).toString()
        runCatching {
            http.newCall(Request.Builder().url(url).header("Authorization", "Bearer $token")
                .header("Accept", "application/json, text/event-stream").header("MCP-Protocol-Version", protocol)
                .apply { sessionId?.let { header("Mcp-Session-Id", it) } }
                .post(body.toRequestBody("application/json".toMediaType())).build()).execute().close()
        }
    }

    /** SSE 响应里找 id 匹配的那条 JSON-RPC 回复。 */
    private fun pickSse(text: String, id: Long): JSONObject {
        var last: JSONObject? = null
        text.split("\n\n").forEach { evt ->
            val data = evt.lines().filter { it.startsWith("data:") }.joinToString("\n") { it.removePrefix("data:").trim() }
            if (data.isNotEmpty()) runCatching { JSONObject(data) }.getOrNull()?.let { if (it.optLong("id", -1) == id) last = it }
        }
        return last ?: throw McpException(McpErrorCode.PROTOCOL, "SSE 无匹配回复")
    }

    fun close() {
        val sid = sessionId ?: return
        runCatching { val (url, token) = endpoint()
            http.newCall(Request.Builder().url(url).delete().header("Authorization", "Bearer $token").header("Mcp-Session-Id", sid).build()).execute().close() }
        sessionId = null
    }
}
