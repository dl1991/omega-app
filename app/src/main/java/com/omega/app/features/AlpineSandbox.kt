package com.omega.app.features

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.BufferedInputStream
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.util.zip.GZIPInputStream

/**
 * 真沙箱引擎：Alpine Linux（proot）+ 系统终端。
 * proot 二进制随 APK 打包在 jniLibs（libproot.so 等，nativeLibraryDir 执行）；
 * Alpine minirootfs 首次使用时从官方源下载到数据家，校验 SHA256 后解压。
 * 沙箱目录挂载到 Alpine 的 /workspace，apk add / python3 / node 可装可跑。
 */
class TerminalEngine(
    private val context: Context,
    private val homeDir: File,
    private val sandboxDir: File
) {
    private val scope = CoroutineScope(Dispatchers.IO)
    private val rootfs = File(homeDir, "alpine-rootfs")
    private val historyFile = File(homeDir, "terminal-history.txt")
    private val nativeDir: String get() = context.applicationInfo.nativeLibraryDir

    private val _output = MutableStateFlow("$ 终端就绪。选 Alpine 或系统，输入命令运行。\n")
    val output: StateFlow<String> = _output
    private val _running = MutableStateFlow(false)
    val running: StateFlow<Boolean> = _running
    private val _installing = MutableStateFlow(false)
    val installing: StateFlow<Boolean> = _installing
    private val _installNote = MutableStateFlow("")
    val installNote: StateFlow<String> = _installNote
    private val _alpineReady = MutableStateFlow(isAlpineReady())
    val alpineReady: StateFlow<Boolean> = _alpineReady
    private val _history = MutableStateFlow(loadHistory())
    val history: StateFlow<List<String>> = _history
    private val _jobs = MutableStateFlow<List<String>>(emptyList())
    val jobs: StateFlow<List<String>> = _jobs

    @Volatile private var process: Process? = null
    @Volatile private var stoppedByUser = false
    private var runJob: Job? = null

    fun isAlpineReady(): Boolean = lexists(File(rootfs, "bin/sh")) && lexists(File(rootfs, "sbin/apk")) && File(rootfs, "bin/busybox").exists()
    private fun lexists(f: File): Boolean = try { android.system.Os.lstat(f.absolutePath); true } catch (e: Exception) { f.exists() }
    fun rootfsSizeMb(): Long =
        if (!rootfs.exists()) 0 else rootfs.walkTopDown().filter { it.isFile }.sumOf { it.length() } / 1024 / 1024
    fun prootAvailable(): Boolean = listOf("libproot.so","libproot-loader.so","libtalloc.so","libandroid-shmem.so").all { File(nativeDir, it).exists() }
    fun abi(): String = android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: ""

    private fun loadHistory(): List<String> =
        if (historyFile.exists()) historyFile.readLines().filter { it.isNotBlank() }.takeLast(100) else emptyList()

    private fun pushHistory(cmd: String) {
        val list = (_history.value + cmd).takeLast(100)
        _history.value = list
        try { historyFile.writeText(list.joinToString("\n")) } catch (e: Exception) {}
    }

    fun clearOutput() { _output.value = "" }
    fun clearHistory() { _history.value = emptyList(); try { historyFile.delete() } catch (e: Exception) {} }

    private fun append(text: String) {
        var cur = _output.value + text
        if (cur.length > 80_000) cur = cur.takeLast(60_000)
        _output.value = cur
    }

    fun stop() {
        stoppedByUser = true
        try { process?.destroyForcibly() } catch (e: Exception) {}
        append("\n[已停止]\n")
    }

    /** 首次下载 Alpine rootfs（官方源，约 3.9MB）并解压到数据家。 */
    fun installAlpine() {
        if (_installing.value) return
        _installing.value = true
        scope.launch {
            try {
                if (!prootAvailable()) {
                    _installNote.value = "proot 二进制缺失（nativeLibraryDir 无 libproot.so），Alpine 无法启动。"
                    return@launch
                }
                val arch = android.os.Build.SUPPORTED_ABIS.firstOrNull() ?: ""
                val (rootfsUrl, rootfsSha) = when {
                    arch.contains("arm64") -> ROOTFS_URL_ARM64 to ROOTFS_SHA256_ARM64
                    arch.contains("x86_64") -> ROOTFS_URL_X86_64 to ROOTFS_SHA256_X86_64
                    else -> {
                        _installNote.value = "本机架构 $arch 暂不支持 Alpine（支持 arm64 / x86_64），系统终端可用。"
                        return@launch
                    }
                }
                val tarFile = File(homeDir, "alpine-minirootfs.tar.gz")
                _installNote.value = "正在从 Alpine 官方源下载 rootfs（$arch）…"
                download(rootfsUrl, tarFile) { pct -> _installNote.value = "下载 Alpine rootfs：$pct%" }
                _installNote.value = "校验 SHA256…"
                val sha = sha256(tarFile)
                if (sha != rootfsSha) {
                    _installNote.value = "SHA256 校验失败，已中止。期望 $rootfsSha 实际 $sha"
                    tarFile.delete()
                    return@launch
                }
                _installNote.value = "解压 rootfs 到数据家…"
                val tmp = File(homeDir, "alpine-rootfs.tmp")
                tmp.deleteRecursively(); tmp.mkdirs()
                extractTarGz(tarFile, tmp)
                rootfs.deleteRecursively()
                if (!tmp.renameTo(rootfs)) { tmp.copyRecursively(rootfs, overwrite = true); tmp.deleteRecursively() }
                // DNS 与 apk 源，挂载点
                File(rootfs, "etc/resolv.conf").writeText("nameserver 1.1.1.1\nnameserver 8.8.8.8\n")
                File(rootfs, "workspace").mkdirs()
                File(rootfs, "root").mkdirs()
                File(rootfs, ".omega-arch").writeText(arch)
                tarFile.delete()
                _alpineReady.value = isAlpineReady()
                _installNote.value = if (_alpineReady.value)
                    "Alpine 已就绪（rootfs 约 ${rootfsSizeMb()}MB）。试试：apk add python3"
                else "解压完成但 bin/sh 或 apk 缺失，rootfs 不完整。"
                append("[Alpine] ${_installNote.value}\n")
            } catch (e: Exception) {
                _installNote.value = "Alpine 安装失败：${e.message}"
                append("[Alpine] 安装失败：${e.message}\n")
            } finally {
                _installing.value = false
            }
        }
    }

    fun removeAlpine() {
        scope.launch {
            rootfs.deleteRecursively()
            _alpineReady.value = false
            _installNote.value = "Alpine rootfs 已删除，沙箱文件保留。"
        }
    }

    /**
     * 运行命令：alpine=true 走 proot 进入 Alpine，false 走系统 sh。
     * background=true 后台运行写日志文件；timeoutSec 超时熔断；stop() 可随时停止。
     */
    fun run(cmd: String, alpine: Boolean, timeoutSec: Long = 120, background: Boolean = false) {
        val c = cmd.trim()
        if (c.isBlank() || _running.value) return
        pushHistory(c)
        if (alpine && !isAlpineReady()) {
            append("$ $c\n[Alpine 未安装] 先点「安装 Alpine」下载 rootfs。\n")
            return
        }
        stoppedByUser = false
        _running.value = true
        runJob = scope.launch {
            try {
                val logName = "bg-${System.currentTimeMillis()}.log"
                val logPath = if (alpine) "/workspace/$logName" else File(sandboxDir, logName).absolutePath
                val effective = if (background) "nohup sh -c ${shellQuote(c)} > $logPath 2>&1 & echo 后台进程已启动，日志 $logPath" else c
                val command = if (alpine) prootCommand(effective) else listOf("sh", "-c", effective)
                append((if (alpine) "[alpine] $ " else "$ ") + c + "\n")
                val pb = ProcessBuilder(command)
                    .directory(sandboxDir)
                    .redirectErrorStream(true)
                if (alpine) {
                    val tmp = File(homeDir, "proot-tmp").apply { mkdirs() }
                    pb.environment()["LD_LIBRARY_PATH"] = prepareNativeLibs()
                    pb.environment()["PROOT_LOADER"] = File(nativeDir, "libproot-loader.so").absolutePath
                    pb.environment()["PROOT_TMP_DIR"] = tmp.absolutePath
                    pb.environment()["TMPDIR"] = tmp.absolutePath
                }
                val proc = pb.start()
                process = proc
                if (background) _jobs.value = _jobs.value + "$c → $logName"
                val reader = Thread {
                    try {
                        proc.inputStream.bufferedReader().forEachLine { append(it + "\n") }
                    } catch (e: Exception) {}
                }
                reader.start()
                val finished = proc.waitFor(timeoutSec, java.util.concurrent.TimeUnit.SECONDS)
                if (!finished) {
                    proc.destroyForcibly()
                    append("\n[超时 ${timeoutSec} 秒，已熔断]\n")
                } else if (!stoppedByUser) {
                    append("[退出码 ${proc.exitValue()}]\n")
                }
                reader.join(1500)
            } catch (e: Exception) {
                append("[执行失败] ${e.message}\n")
            } finally {
                process = null
                _running.value = false
            }
        }
    }

    /** x86_64 proot 需要 libtalloc.so.2，APK 只打包 .so，运行时复制一份改名。 */
    private fun prepareNativeLibs(): String {
        val dir = File(homeDir, "native-lib").apply { mkdirs() }
        listOf("libtalloc.so", "libandroid-shmem.so").forEach { name ->
            val src = File(nativeDir, name)
            if (src.exists()) {
                src.copyTo(File(dir, name), overwrite = true)
                if (name == "libtalloc.so") src.copyTo(File(dir, "libtalloc.so.2"), overwrite = true)
            }
        }
        return dir.absolutePath + ":" + nativeDir
    }
    private fun prootCommand(cmd: String): List<String> {
        val proot = File(nativeDir, "libproot.so").absolutePath
        return listOf(
            proot, "--kill-on-exit", "--link2symlink", "-0",
            "-r", rootfs.absolutePath,
            "-b", "/dev", "-b", "/proc", "-b", "/sys",
            "-b", sandboxDir.absolutePath + ":/workspace",
            "-w", "/root",
            "/usr/bin/env",
            "-u", "LD_LIBRARY_PATH", "-u", "PROOT_LOADER", "-u", "PROOT_TMP_DIR", "-u", "TMPDIR",
            "HOME=/root",
            "PATH=/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin",
            "TERM=xterm-256color",
            "/bin/sh", "-lc", cmd
        )
    }

    private fun shellQuote(s: String): String = "'" + s.replace("'", "'\\''") + "'"

    private fun download(url: String, dest: File, onProgress: (Int) -> Unit) {
        val conn = URL(url).openConnection() as HttpURLConnection
        conn.connectTimeout = 20_000; conn.readTimeout = 60_000
        conn.setRequestProperty("User-Agent", "Omega/2.3.0")
        val total = conn.contentLengthLong
        BufferedInputStream(conn.inputStream).use { input ->
            dest.outputStream().use { out ->
                val buf = ByteArray(64 * 1024)
                var done = 0L
                while (true) {
                    val n = input.read(buf)
                    if (n < 0) break
                    out.write(buf, 0, n); done += n
                    if (total > 0) onProgress((done * 100 / total).toInt())
                }
            }
        }
    }

    private fun sha256(f: File): String {
        val md = MessageDigest.getInstance("SHA-256")
        f.inputStream().use { input ->
            val buf = ByteArray(64 * 1024)
            while (true) { val n = input.read(buf); if (n < 0) break; md.update(buf, 0, n) }
        }
        return md.digest().joinToString("") { "%02x".format(it) }
    }

    /** 最小 tar.gz 解压器：普通文件/目录/符号链接/硬链接，pax 与 GNU 长名。 */
    private fun extractTarGz(tarGz: File, dest: File) {
        GZIPInputStream(BufferedInputStream(tarGz.inputStream())).use { gz ->
            val header = ByteArray(512)
            var longName: String? = null
            var paxPath: String? = null
            while (true) {
                if (!readFully(gz, header)) break
                if (header.all { it == 0.toByte() }) break
                fun str(off: Int, len: Int) =
                    String(header, off, len, Charsets.UTF_8).trim('\u0000', ' ')
                val name = paxPath ?: longName ?: run {
                    val prefix = str(345, 155)
                    if (prefix.isNotEmpty()) prefix + "/" + str(0, 100) else str(0, 100)
                }
                longName = null; paxPath = null
                val size = str(124, 12).toLongOrNull(8) ?: 0L
                val type = header[156].toInt().toChar()
                val linkName = str(157, 100)
                val data = ByteArray(size.toInt())
                if (size > 0) readFully(gz, data)
                val pad = ((512 - size % 512) % 512).toInt()
                if (pad > 0) gz.skip(pad.toLong())
                when (type) {
                    'L' -> longName = String(data, Charsets.UTF_8).trim('\u0000')
                    'x' -> {
                        val text = String(data, Charsets.UTF_8)
                        Regex("path=([^\n]+)").find(text)?.let { paxPath = it.groupValues[1] }
                    }
                    'g' -> {}
                    '5' -> File(dest, name).mkdirs()
                    '2' -> {
                        val f = File(dest, name)
                        f.parentFile?.mkdirs()
                        try {
                            if (f.exists() || isSymlink(f)) f.delete()
                            android.system.Os.symlink(linkName, f.absolutePath)
                        } catch (e: Exception) {}
                    }
                    '1' -> {
                        val f = File(dest, name)
                        f.parentFile?.mkdirs()
                        try {
                            if (f.exists()) f.delete()
                            android.system.Os.link(File(dest, linkName).absolutePath, f.absolutePath)
                        } catch (e: Exception) {
                            try { File(dest, linkName).copyTo(f, overwrite = true) } catch (e2: Exception) {}
                        }
                    }
                    else -> {
                        if (name.isBlank()) continue
                        val f = File(dest, name)
                        f.parentFile?.mkdirs()
                        f.writeBytes(data)
                        val mode = str(100, 8).toIntOrNull(8) ?: 0
                        if (mode and 0b001001001 != 0) f.setExecutable(true, false)
                    }
                }
            }
        }
    }

    private fun isSymlink(f: File): Boolean =
        try { f.canonicalFile != f.absoluteFile } catch (e: Exception) { false }

    private fun readFully(input: java.io.InputStream, buf: ByteArray): Boolean {
        var off = 0
        while (off < buf.size) {
            val n = input.read(buf, off, buf.size - off)
            if (n < 0) return off > 0
            off += n
        }
        return true
    }

    companion object {
        const val ROOTFS_URL_ARM64 =
            "https://dl-cdn.alpinelinux.org/alpine/v3.21/releases/aarch64/alpine-minirootfs-3.21.3-aarch64.tar.gz"
        const val ROOTFS_SHA256_ARM64 = "ead8a4b37867bd19e7417dd078748e2312c0aea364403d96758d63ea8ff261ea"
        const val ROOTFS_URL_X86_64 =
            "https://dl-cdn.alpinelinux.org/alpine/v3.21/releases/x86_64/alpine-minirootfs-3.21.3-x86_64.tar.gz"
        const val ROOTFS_SHA256_X86_64 = "1a694899e406ce55d32334c47ac0b2efb6c06d7e878102d1840892ad44cd5239"
    }
}
