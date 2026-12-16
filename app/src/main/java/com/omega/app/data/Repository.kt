package com.omega.app.data

import android.content.Context
import com.omega.app.core.OmegaCore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** 数据只有一个家：filesDir/omega-home。设置走 SharedPreferences。 */
class Repository(context: Context) {
    private val prefs = context.getSharedPreferences("omega", Context.MODE_PRIVATE)
    private val home = File(context.filesDir, "omega-home").apply { mkdirs() }
    private val memoryFile = File(home, "memory.txt")
    private val eventsFile = File(home, "events.txt")
    val sandboxDir: File = File(home, "sandbox").apply { mkdirs() }
    val sessions = SessionStore(File(home, "sessions"))
    var currentSessionId: String
        get() = prefs.getString("session", "") ?: ""
        set(v) = prefs.edit().putString("session", v).apply()
    var providerName: String
        get() = prefs.getString("provider", "Magpie 本机网关") ?: "Magpie 本机网关"
        set(v) = prefs.edit().putString("provider", v).apply()
    // Key 只存本机 SharedPreferences（应用私有），不进日志/仓库，界面脱敏
    fun apiKey(provider: String = providerName): String = prefs.getString("key_$provider", "") ?: ""
    fun setApiKey(provider: String, key: String) = prefs.edit().putString("key_$provider", key.trim()).apply()
    fun homeDir(): File = home

    // 模型供应商：providers.json 照旧包字段存数据家，预置只是种子，全部可增删改
    private val providersFile get() = File(home, "providers.json")
    fun providerList(): List<Provider> {
        val f = providersFile
        if (!f.exists() || f.readText().isBlank()) {
            // 迁移旧 providers.txt（名字|地址|模型）为自定义供应商
            val legacy = File(home, "providers.txt")
            val migrated = if (legacy.exists()) legacy.readLines().filter { it.isNotBlank() }.mapNotNull { line ->
                val parts = line.split("|")
                if (parts.size >= 2 && ModelCatalog.presets.none { it.name == parts[0] })
                    Provider(parts[0], parts[0], "custom", baseUrl = parts[1],
                        defaultModel = parts.getOrElse(2) { "" })
                else null
            } else emptyList()
            saveProviders(ModelCatalog.presets + migrated)
        }
        return try {
            val arr = JSONArray(f.readText())
            (0 until arr.length()).map { Provider.fromJson(arr.getJSONObject(it)) }
        } catch (e: Exception) { ModelCatalog.presets }
    }
    fun saveProviders(list: List<Provider>) {
        providersFile.writeText(JSONArray(list.map { it.toJson() }).toString())
    }
    /** 增或改：同 id 覆盖。改的是当前供应商时同步网关和默认模型。 */
    fun upsertProvider(p: Provider) {
        val list = providerList().toMutableList()
        val idx = list.indexOfFirst { it.id == p.id }
        if (idx >= 0) list[idx] = p else list.add(p)
        saveProviders(list)
        if (p.name == providerName) { gateway = p.effectiveBaseUrl(); if (p.defaultModel.isNotBlank()) model = p.defaultModel }
    }
    fun deleteProvider(id: String) = saveProviders(providerList().filter { it.id != id })
    fun useProvider(p: Provider) {
        providerName = p.name
        gateway = p.effectiveBaseUrl()
        if (p.defaultModel.isNotBlank()) model = p.defaultModel
    }
    fun currentProvider(): Provider? = providerList().firstOrNull { it.name == providerName }
    // 模型组按用途映射，可改：group_auto 等存 prefs
    fun groupModel(group: String): String =
        prefs.getString("group_$group", ModelCatalog.groupSeeds.firstOrNull { it.first == group }?.second ?: "auto") ?: "auto"
    fun setGroupModel(group: String, modelName: String) =
        prefs.edit().putString("group_$group", modelName.trim()).apply()
    fun applyGroup(group: String) { model = groupModel(group) }
    private fun authHeaders(conn: HttpURLConnection) {
        val k = apiKey()
        if (k.isNotBlank()) conn.setRequestProperty("Authorization", "Bearer $k")
    }
    /** 网关健康检查：真请求 /models，短超时。返回 (通否, 说明)。 */
    suspend fun gatewayHealth(): Pair<Boolean, String> = withContext(Dispatchers.IO) {
        var conn: HttpURLConnection? = null
        try {
            conn = (URL("$gateway/models").openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"; connectTimeout = 4_000; readTimeout = 6_000
            }
            authHeaders(conn)
            val code = conn.responseCode
            when {
                code in 200..299 -> true to "网关已连通"
                code == 401 || code == 403 -> false to "网关通了但 Key 不对（$code），填 Key 或换供应商"
                else -> false to "网关返回 $code，检查地址和 Key"
            }
        } catch (e: Exception) {
            false to "未连通：$providerName（$gateway）${e.message ?: ""}。点去模型页换供应商或填 Key。"
        } finally { conn?.disconnect() }
    }
    /** 真请求 /models 拉模型列表；失败返回错误说明。 */
    suspend fun fetchModels(): Pair<List<String>, String> = withContext(Dispatchers.IO) {
        var conn: HttpURLConnection? = null
        try {
            conn = (URL("$gateway/models").openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"; connectTimeout = 15_000; readTimeout = 30_000
            }
            authHeaders(conn)
            val code = conn.responseCode
            val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
                ?.bufferedReader(Charsets.UTF_8)?.readText() ?: ""
            if (code !in 200..299) emptyList<String>() to "拉取失败，状态码 $code：${text.take(200)}。检查地址和 Key。"
            else {
                val ids = ModelCatalog.parseModelIds(text)
                ids to if (ids.isEmpty()) "连通了，但没解析到模型，手动填模型名。" else "拉到 ${ids.size} 个模型，点一个选用。"
            }
        } catch (e: Exception) {
            emptyList<String>() to "连不上 $gateway：${e.message}。Magpie 先确认网关运行中，其他供应商检查网络和 Key。"
        } finally { conn?.disconnect() }
    }
    /** 用量：OpenRouter 有 /auth/key，其余 OpenAI 兼容接口无统一额度接口，如实标。 */
    suspend fun usageInfo(): String = withContext(Dispatchers.IO) {
        if (!gateway.contains("openrouter.ai")) return@withContext "该供应商无统一用量接口，额度去其控制台看；这里只验连通和模型数。"
        var conn: HttpURLConnection? = null
        try {
            conn = (URL("$gateway/auth/key").openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000; readTimeout = 30_000
            }
            authHeaders(conn)
            val code = conn.responseCode
            val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
                ?.bufferedReader(Charsets.UTF_8)?.readText() ?: ""
            if (code in 200..299) "用量接口返回：${text.take(300)}" else "用量查询失败，状态码 $code。"
        } catch (e: Exception) { "用量查询失败：${e.message}" } finally { conn?.disconnect() }
    }
    var voiceOn: Boolean
        get() = prefs.getBoolean("voice", false)
        set(v) = prefs.edit().putBoolean("voice", v).apply()

    var gateway: String
        get() = prefs.getString("gateway", "http://127.0.0.1:3425/v1") ?: "http://127.0.0.1:3425/v1"
        set(v) = prefs.edit().putString("gateway", v).apply()

    var model: String
        get() = prefs.getString("model", "auto") ?: "auto"
        set(v) = prefs.edit().putString("model", v).apply()

    private fun now() = SimpleDateFormat("HH:mm:ss", Locale.CHINA).format(Date())

    fun remember(text: String) = memoryFile.appendText("${now()} $text\n")
    fun lessons(): List<String> {
        val f = File(home, "lessons.txt")
        return if (f.exists()) f.readLines().filter { it.isNotBlank() }.takeLast(20) else emptyList()
    }

    fun memory(): List<String> =
        if (memoryFile.exists()) memoryFile.readLines().filter { it.isNotBlank() } else emptyList()
    fun clearMemory() { if (memoryFile.exists()) memoryFile.delete() }

    fun event(kind: String, text: String) =
        eventsFile.appendText("${now()} $kind ${OmegaCore.scrub(text)}\n")
    fun events(): List<String> =
        if (eventsFile.exists()) eventsFile.readLines().filter { it.isNotBlank() }.reversed()
        else emptyList()

    suspend fun chat(question: String, history: List<Pair<String, String>> = emptyList(), extraSystem: String = ""): String = withContext(Dispatchers.IO) {
        var conn: HttpURLConnection? = null
        try {
            conn = (URL("$gateway/chat/completions").openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"; connectTimeout = 15_000; readTimeout = 120_000
                doOutput = true; setRequestProperty("Content-Type", "application/json")
            }
            authHeaders(conn)
            val body = JSONObject().apply {
                put("model", model)
                put("messages", JSONArray().apply {
                    put(JSONObject().apply {
                        put("role", "system")
                        put("content", OmegaCore.SYSTEM_PROMPT + " 记忆：" + memory().joinToString("；") +
                            " 教训：" + lessons().joinToString("；") + " " + extraSystem)
                    })
                    history.takeLast(20).forEach { (who, txt) ->
                        put(JSONObject().apply {
                            put("role", if (who == "主人") "user" else "assistant"); put("content", txt)
                        })
                    }
                    put(JSONObject().apply { put("role", "user"); put("content", question) })
                })
            }
            conn.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val text = stream.bufferedReader(Charsets.UTF_8).readText()
            try { com.omega.app.features.UsageStore(home).record(providerName, model, question.length, text.length) } catch (e: Exception) {}
            if (code !in 200..299) {
                "模型调用失败（$providerName / $model），状态码 $code：${text.take(300)}。检查 Key、模型名，或换供应商。"
            } else {
                JSONObject(text).getJSONArray("choices").getJSONObject(0)
                    .getJSONObject("message").getString("content")
            }
        } catch (e: Exception) {
            "连不上 $providerName（$gateway）：${e.message}。Magpie 先确认网关运行中，其他供应商检查网络。"
        } finally {
            conn?.disconnect()
        }
    }
}
