package com.omegabot.next.plugins

// 【新增】插件驱动：真启动 / 真初始化 / 真调用 / 真返回 / 真停止。
//
// DSH：复用 1.0.8 已有宿主 assets/mibot/dsh-host（Cordis + NDJSON JSON-RPC over stdio，方法：
//      ping / status / tools.list / tools.execute / commands.list / commands.run / config.get / shutdown）。
//      node 由宿主 DshHostManager 在 proot Alpine 3.21 里 `apk add nodejs` 装（实测 v3.21 main 源为 nodejs 22.23.5，
//      满足 host engines >=22.12）。本驱动只负责：拿到宿主给的启动命令 → 起进程 → 握手 → 调用 → 关停，
//      全部在独立进程里跑，插件崩 = 子进程退出，主 App 不受影响（失败隔离的根本）。
// REMOTE_MCP：复用 mcp.RemoteMcpClient（Streamable HTTP + Bearer）。

import com.omegabot.next.mcp.McpCallResult
import com.omegabot.next.mcp.McpContent
import com.omegabot.next.mcp.RemoteMcpClient
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

data class PluginTool(val name: String, val description: String, val schema: JSONObject, val risk: String = "auto")

interface PluginDriver {
    suspend fun start(): List<PluginTool>                 // 起进程/握手 + 列工具；失败抛异常 → Crashed
    suspend fun call(tool: String, args: JSONObject): McpCallResult
    suspend fun stop()
    val alive: Boolean
}

/** 宿主提供：在沙箱里启动 DSH host 的完整命令（proot + node --import bootstrap.mjs host.mjs <plugin dir>）。 */
fun interface DshLaunchSpec { fun command(pluginDir: String): List<String> }

class DshPluginDriver(
    private val pluginDir: String,
    private val launch: DshLaunchSpec,
    private val sandboxToReal: (String) -> String,     // /root/... → <filesDir>/alpine-rootfs/root/...
    private val timeoutMs: Long = 30_000,
) : PluginDriver {
    private var proc: Process? = null
    private var writer: OutputStreamWriter? = null
    private val pending = ConcurrentHashMap<Long, CompletableDeferred<JSONObject>>()
    private val ids = AtomicLong(1)
    private var reader: Job? = null
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    val logs = Channel<String>(capacity = 200, onBufferOverflow = kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST)

    override val alive: Boolean get() = proc?.isAlive == true

    override suspend fun start(): List<PluginTool> = withContext(Dispatchers.IO) {
        val p = ProcessBuilder(launch.command(pluginDir)).redirectErrorStream(false).start()
        proc = p; writer = OutputStreamWriter(p.outputStream, Charsets.UTF_8)
        reader = scope.launch {
            BufferedReader(InputStreamReader(p.inputStream, Charsets.UTF_8)).useLines { lines ->
                for (line in lines) {
                    val msg = runCatching { JSONObject(line) }.getOrNull() ?: continue
                    if (msg.has("id")) pending.remove(msg.getLong("id"))?.complete(msg)
                    else if (msg.optString("method") == "log") logs.trySend(msg.optJSONObject("params")?.toString() ?: "")
                }
            }
            // 进程输出流关闭 = 插件进程退出：所有等待中的调用立即失败，不挂死主 App
            pending.values.forEach { it.completeExceptionally(IllegalStateException("插件进程已退出（code ${runCatching { p.exitValue() }.getOrNull()}）")) }
            pending.clear()
        }
        scope.launch { BufferedReader(InputStreamReader(p.errorStream)).useLines { it.forEach { l -> logs.trySend("stderr: $l") } } }
        rpc("ping", JSONObject())                       // 真握手：拿到 {pong:true, node:"22.x"}
        // 等 host ready（插件 apply 完成）。host.mjs status: phase starting|loaded|failed，rows[].error，missing[]
        val st = rpc("status", JSONObject())
        if (st.optString("phase") == "failed") throw IllegalStateException("插件初始化失败：" + st.optJSONArray("rows").toString().take(300))
        st.optJSONArray("missing")?.takeIf { it.length() > 0 }?.let { throw IllegalStateException("宿主缺少插件需要的服务：$it") }
        // tools.list 返回数组：[{name, description, parameters, risk, timeoutMs?}]
        val arr = rpc("tools.list", JSONObject()).optJSONArray("value") ?: JSONArray()
        (0 until arr.length()).map { i -> arr.getJSONObject(i).let {
            PluginTool(it.getString("name"), it.optString("description"), it.optJSONObject("parameters") ?: JSONObject(), it.optString("risk", "auto")) } }
    }

    override suspend fun call(tool: String, args: JSONObject): McpCallResult {
        val t0 = System.currentTimeMillis()
        // host.mjs tools.execute → {ok, output, images?: [{data, mimeType}], timeout?, denied?, truncated?}
        val r = rpc("tools.execute", JSONObject().put("name", tool).put("args", args))
        val content = mutableListOf<McpContent>(McpContent.Text(r.optString("output")))
        // host.mjs renderToolResult 的 images 是沙箱内文件路径字符串 → 由宿主映射到 rootfs 实际路径后显示
        r.optJSONArray("images")?.let { im -> for (i in 0 until im.length()) content += McpContent.ImageFile(sandboxToReal(im.getString(i))) }
        return McpCallResult(content, !r.optBoolean("ok", false), System.currentTimeMillis() - t0)
    }

    private suspend fun rpc(method: String, params: JSONObject): JSONObject {
        val w = writer ?: throw IllegalStateException("插件未启动")
        val id = ids.getAndIncrement()
        val d = CompletableDeferred<JSONObject>(); pending[id] = d
        withContext(Dispatchers.IO) {
            synchronized(w) { w.write(JSONObject().put("jsonrpc", "2.0").put("id", id).put("method", method).put("params", params).toString()); w.write("\n"); w.flush() }
        }
        val msg = withTimeoutOrNull(timeoutMs) { d.await() } ?: run { pending.remove(id); throw IllegalStateException("插件响应超时（$method）") }
        msg.optJSONObject("error")?.let { throw IllegalStateException(it.optString("message")) }
        return msg.opt("result").let { it as? JSONObject ?: JSONObject().put("value", it) }
    }

    override suspend fun stop() {
        runCatching { withTimeoutOrNull(3_000) { rpc("shutdown", JSONObject()) } }
        proc?.let { if (it.isAlive) it.destroy(); if (!it.waitFor(2, java.util.concurrent.TimeUnit.SECONDS)) it.destroyForcibly() }
        reader?.cancel(); proc = null; writer = null
    }
}

class RemoteMcpPluginDriver(private val client: RemoteMcpClient) : PluginDriver {
    @Volatile private var up = false
    override val alive get() = up
    override suspend fun start(): List<PluginTool> {
        client.connect(); up = true
        return client.listTools().map { PluginTool(it.name, it.description, it.inputSchema, if (it.destructiveHint == true || it.name == "upload_file") "confirm" else "auto") }
    }
    override suspend fun call(tool: String, args: JSONObject) = client.call(tool, args)
    override suspend fun stop() { client.close(); up = false }
}
