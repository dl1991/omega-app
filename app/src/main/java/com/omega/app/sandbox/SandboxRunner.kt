package com.omega.app.sandbox

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * 沙箱重整为数据家的一部分：文件只有一个家，沙箱真能写。
 * 编程子智能体在此写文件、跑命令，超时熔断，输出回核心验证。
 */
class SandboxRunner(private val sandboxDir: File) {

    init { sandboxDir.mkdirs() }

    fun writeFile(name: String, content: String): File {
        val f = File(sandboxDir, name)
        f.parentFile?.mkdirs()
        f.writeText(content)
        return f
    }

    fun readFile(name: String): String {
        val f = File(sandboxDir, name)
        return if (f.exists()) f.readText() else "（文件不存在：$name）"
    }

    fun listFiles(): List<String> =
        sandboxDir.walkTopDown().filter { it.isFile }
            .map { it.relativeTo(sandboxDir).path }.toList()

    /** 在沙箱目录跑命令，默认 30 秒超时。 */
    suspend fun run(command: List<String>, timeoutSec: Long = 30): String =
        withContext(Dispatchers.IO) {
            try {
                val process = ProcessBuilder(command)
                    .directory(sandboxDir)
                    .redirectErrorStream(true)
                    .start()
                val buf = StringBuilder()
                val reader = Thread {
                    process.inputStream.bufferedReader().forEachLine { buf.appendLine(it) }
                }
                reader.start()
                val finished = process.waitFor(timeoutSec, TimeUnit.SECONDS)
                if (!finished) {
                    process.destroyForcibly()
                    reader.join(1000)
                    return@withContext "命令超时（${timeoutSec}秒），已熔断。\n$buf"
                }
                reader.join(2000)
                val output = buf.toString()
                "退出码 ${process.exitValue()}\n$output"
            } catch (e: Exception) {
                "命令执行失败：${e.message}"
            }
        }
}
