package com.omegabot.next.voice.models

// 【新增】模型下载 / 断点续传 / 校验 / 解包 / 版本切换。
//  • 断点续传：.part 文件 + HTTP Range: bytes=<已下载>-；服务器回 206 续写，回 200 则从头写。
//    GitHub Release 会 302 到 objects.githubusercontent.com，OkHttp 默认跟随重定向，Range 头会带过去。
//  • 校验：下载完整后全文件 SHA256 对比 ModelSpec.sha256，不符删 .part 重下（最多 2 次）。
//  • 解包：commons-compress 流式解 tar.bz2 到 <ver>.tmp/，跳过 excludeEntries；防目录穿越（../）。
//  • 原子切换：tmp → <ver>/ rename，写 current 指针，再删旧版本。中途被杀不会留下半个模型。
//  • 存储空间：开始前检查 usableSpace ≥ 压缩包×3。

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream
import java.io.BufferedInputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.RandomAccessFile
import java.security.MessageDigest
import java.util.concurrent.TimeUnit
import kotlin.coroutines.coroutineContext

sealed interface ModelProgress {
    data class Downloading(val done: Long, val total: Long) : ModelProgress { val pct get() = if (total > 0) (done * 100 / total).toInt() else 0 }
    data object Verifying : ModelProgress
    data object Extracting : ModelProgress
    data object Ready : ModelProgress
    data class Failed(val reason: String) : ModelProgress
}

class ModelStore(private val context: Context, private val http: OkHttpClient = defaultClient) {
    private val root = File(context.filesDir, "voice-models")
    private val partialDir = File(root, ".partial")

    fun installedDir(spec: ModelSpec): File? {
        val cur = File(root, "${spec.id}/current").takeIf { it.exists() }?.readText()?.trim() ?: return null
        val dir = File(root, "${spec.id}/$cur")
        return dir.takeIf { d -> spec.requiredFiles.all { File(d, it).isFile } }
    }

    fun isReady(spec: ModelSpec) = installedDir(spec)?.let { File(root, "${spec.id}/current").readText().trim() == spec.version } == true

    suspend fun ensure(spec: ModelSpec, onProgress: (ModelProgress) -> Unit) = withContext(Dispatchers.IO) {
        if (isReady(spec)) { onProgress(ModelProgress.Ready); return@withContext }
        if (root.apply { mkdirs() }.usableSpace < spec.sizeBytes * 3) {
            onProgress(ModelProgress.Failed("存储空间不足，需约 ${spec.sizeBytes * 3 / 1_048_576}MB")); return@withContext
        }
        partialDir.mkdirs()
        val part = File(partialDir, "${spec.id}-${spec.version}.part")
        var attempt = 0
        while (true) {
            try {
                download(spec, part, onProgress)
                onProgress(ModelProgress.Verifying)
                val got = sha256(part)
                if (!got.equals(spec.sha256, ignoreCase = true)) {
                    part.delete()
                    if (++attempt >= 2) { onProgress(ModelProgress.Failed("校验失败（文件可能被篡改或网络劫持）")); return@withContext }
                    continue
                }
                onProgress(ModelProgress.Extracting)
                install(spec, part)
                part.delete()
                onProgress(ModelProgress.Ready)
                return@withContext
            } catch (e: IOException) {
                // 保留 .part，下次进入从断点续
                onProgress(ModelProgress.Failed("下载中断：${e.message ?: "网络错误"}（已保存进度，可继续）"))
                return@withContext
            }
        }
    }

    private suspend fun download(spec: ModelSpec, part: File, onProgress: (ModelProgress) -> Unit) {
        var have = if (part.exists()) part.length() else 0L
        if (have >= spec.sizeBytes) return
        val req = Request.Builder().url(spec.url).apply { if (have > 0) header("Range", "bytes=$have-") }.build()
        http.newCall(req).execute().use { resp ->
            if (!resp.isSuccessful) throw IOException("HTTP ${resp.code}")
            val append = resp.code == 206
            if (!append) have = 0L
            val body = resp.body ?: throw IOException("空响应")
            RandomAccessFile(part, "rw").use { raf ->
                if (!append) raf.setLength(0)
                raf.seek(have)
                body.byteStream().use { input ->
                    val buf = ByteArray(64 * 1024)
                    var lastReport = 0L
                    while (true) {
                        coroutineContext.ensureActive()        // 取消 = 暂停，进度保留
                        val n = input.read(buf); if (n < 0) break
                        raf.write(buf, 0, n); have += n
                        if (have - lastReport > 512 * 1024) { lastReport = have; onProgress(ModelProgress.Downloading(have, spec.sizeBytes)) }
                    }
                }
            }
        }
        onProgress(ModelProgress.Downloading(have, spec.sizeBytes))
        if (have != spec.sizeBytes) throw IOException("大小不符 $have/${spec.sizeBytes}")
    }

    private fun install(spec: ModelSpec, archive: File) {
        val base = File(root, spec.id).apply { mkdirs() }
        val tmp = File(base, "${spec.version}.tmp").apply { deleteRecursively(); mkdirs() }
        val canonicalTmp = tmp.canonicalPath + File.separator
        TarArchiveInputStream(BZip2CompressorInputStream(BufferedInputStream(archive.inputStream(), 1 shl 16))).use { tar ->
            while (true) {
                val e = tar.nextEntry ?: break
                if (e.isDirectory) continue
                // 去掉顶层目录名（sherpa 包都套一层同名目录）
                val rel = e.name.substringAfter('/', e.name)
                if (spec.excludeEntries.any { rel.contains(it) }) continue   // 子串匹配
                val out = File(tmp, rel)
                if (!out.canonicalPath.startsWith(canonicalTmp)) throw IOException("非法路径 ${e.name}")
                out.parentFile?.mkdirs()
                FileOutputStream(out).use { tar.copyTo(it) }
            }
        }
        if (!spec.requiredFiles.all { File(tmp, it).isFile }) { tmp.deleteRecursively(); throw IOException("模型包缺文件") }
        val dest = File(base, spec.version)
        dest.deleteRecursively()
        if (!tmp.renameTo(dest)) throw IOException("安装失败（重命名）")
        val ptr = File(base, "current.tmp"); ptr.writeText(spec.version); ptr.renameTo(File(base, "current"))
        base.listFiles()?.filter { it.isDirectory && it.name != spec.version }?.forEach { it.deleteRecursively() }
    }

    private fun sha256(f: File): String {
        val md = MessageDigest.getInstance("SHA-256")
        f.inputStream().use { val b = ByteArray(1 shl 16); while (true) { val n = it.read(b); if (n < 0) break; md.update(b, 0, n) } }
        return md.digest().joinToString("") { "%02x".format(it) }
    }

    companion object {
        val defaultClient: OkHttpClient = OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS).readTimeout(60, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true).followRedirects(true).build()
    }
}
