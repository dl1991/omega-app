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
    fun homeDir(): File = home

    // 模型供应商：名字|地址|模型组，密钥不落盘
    fun providers(): List<String> {
        val f = File(home, "providers.txt")
        if (!f.exists()) {
            f.writeText("Magpie|http://127.0.0.1:3425/v1|auto\n")
        }
        return f.readLines().filter { it.isNotBlank() }
    }
    fun addProvider(name: String, url: String, group: String) {
        File(home, "providers.txt").appendText("$name|$url|$group\n")
    }
    fun removeProvider(name: String) {
        val f = File(home, "providers.txt")
        f.writeText(providers().filter { !it.startsWith("$name|") }.joinToString("\n") + "\n")
    }
    fun useProvider(line: String) {
        val parts = line.split("|")
        if (parts.size >= 3) { gateway = parts[1]; model = parts[2] }
    }
    fun modelGroups(): List<String> =
        listOf("auto 自动选", "fast 快速", "smart 聪明", "code 编程", "vision 看图", "cheap 省钱")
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

    suspend fun chat(question: String): String = withContext(Dispatchers.IO) {
        var conn: HttpURLConnection? = null
        try {
            conn = (URL("$gateway/chat/completions").openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"; connectTimeout = 15_000; readTimeout = 120_000
                doOutput = true; setRequestProperty("Content-Type", "application/json")
            }
            val body = JSONObject().apply {
                put("model", model)
                put("messages", JSONArray().apply {
                    put(JSONObject().apply {
                        put("role", "system")
                        put("content", OmegaCore.SYSTEM_PROMPT + " 记忆：" + memory().joinToString("；") +
                            " 教训：" + lessons().joinToString("；"))
                    })
                    put(JSONObject().apply { put("role", "user"); put("content", question) })
                })
            }
            conn.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val text = stream.bufferedReader(Charsets.UTF_8).readText()
            if (code !in 200..299) {
                "模型调用失败，状态码 $code：$text。检查 Magpie 网关，或在设置里换模型。"
            } else {
                JSONObject(text).getJSONArray("choices").getJSONObject(0)
                    .getJSONObject("message").getString("content")
            }
        } catch (e: Exception) {
            "连不上 Magpie 网关（$gateway）：${e.message}。先打开 Magpie 确认网关运行中，再重试。"
        } finally {
            conn?.disconnect()
        }
    }
}
