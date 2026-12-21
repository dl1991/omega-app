package com.omega.app.features

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.IBinder
import android.provider.Settings
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.omega.app.MainActivity
import com.omega.app.core.DisplayEvent
import com.omega.app.core.DisplayRunState
import com.omega.app.core.DisplaySessionState
import com.omega.app.core.DisplaySessionStore
import com.omega.app.hands.OmegaAccessibilityService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.net.HttpURLConnection
import java.net.Inet4Address
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.net.URL
import java.net.URLEncoder
import java.util.Calendar
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread

/** 2.4.0 服务层：前台保活+主动引擎、悬浮包子球、局域网状态服务、插件真执行、探针。 */

object OmegaNotify {
    fun ensure(ctx: Context) {
        val m = ctx.getSystemService(NotificationManager::class.java)
        if (m.getNotificationChannel("omega") == null)
            m.createNotificationChannel(NotificationChannel("omega", "Omega 提醒", NotificationManager.IMPORTANCE_HIGH))
        if (m.getNotificationChannel("omega_fg") == null)
            m.createNotificationChannel(NotificationChannel("omega_fg", "Omega 保活", NotificationManager.IMPORTANCE_LOW))
    }
    fun notify(ctx: Context, title: String, text: String, id: Int = (System.currentTimeMillis() % 100000).toInt()) {
        try {
            ensure(ctx)
            val pi = PendingIntent.getActivity(ctx, id,
                Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            val n = Notification.Builder(ctx, "omega").setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(title).setContentText(text)
                .setStyle(Notification.BigTextStyle().bigText(text))
                .setContentIntent(pi).setAutoCancel(true).build()
            ctx.getSystemService(NotificationManager::class.java).notify(id, n)
        } catch (e: Exception) {}
    }
}

/** 前台保活 + 主动引擎：每 10 分钟查信号（晨间小报/目标/定时临近），免打扰时段不发，行为落日志。 */
class OmegaForegroundService : Service() {
    @Volatile private var running = false
    override fun onBind(intent: Intent?): IBinder? = null
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        OmegaNotify.ensure(this)
        val pi = PendingIntent.getActivity(this, 7, Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val n = Notification.Builder(this, "omega_fg").setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Omega 保活中").setContentText("主动引擎与定时守护运行中，点开回 Omega")
            .setContentIntent(pi).setOngoing(true).build()
        try {
            if (Build.VERSION.SDK_INT >= 34) startForeground(7001, n,
                android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
            else startForeground(7001, n)
        } catch (e: Exception) { try { startForeground(7001, n) } catch (e2: Exception) {} }
        if (!running) {
            running = true
            thread(name = "omega-proactive") {
                while (running) {
                    try { proactiveTick() } catch (e: Exception) {}
                    try { Thread.sleep(10 * 60 * 1000L) } catch (e: InterruptedException) { break }
                }
            }
        }
        return START_STICKY
    }
    private fun proactiveTick() {
        val home = File(filesDir, "omega-home"); val store = ProactiveStore(home); val cfg = store.config()
        if (!cfg.enabled) return
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        if (ProactiveStore.isDnd(hour, cfg.dndStart, cfg.dndEnd)) return
        val today = Calendar.getInstance().get(Calendar.DAY_OF_YEAR).toString()
        val stampFile = File(home, "proactive-stamp.txt")
        val stamps = if (stampFile.exists()) stampFile.readLines().toSet() else emptySet()
        fun once(key: String, title: String, text: String) {
            if (key in stamps) return
            OmegaNotify.notify(this, title, text); store.log("$title：$text")
            stampFile.appendText(key + "\n")
        }
        if (cfg.morningBrief && hour in 7..10) {
            val feed = FeedStore(home).list().take(3).joinToString("；") { it.title }
            val goals = GoalStore(home).list().count { !it.done }
            once("morning-$today", "Omega 晨间小报",
                (if (feed.isBlank()) "信息茧房暂无新内容，去刷新抓取。" else feed) + " 进行中目标 $goals 个。")
        }
        if (cfg.onGoal) {
            val doing = GoalStore(home).list().filter { !it.done }
            if (doing.isNotEmpty() && hour == 20)
                once("goal-$today", "Omega 目标提醒", "还有 ${doing.size} 个目标进行中：${doing.first().title}")
        }
        if (cfg.onSchedule) {
            val soon = ScheduleStore(home).list().filter { it.atMillis in System.currentTimeMillis()..System.currentTimeMillis() + 15 * 60_000 }
            soon.forEach { once("sched-${it.id}", "Omega 定时临近", it.title) }
        }
        if (cfg.onNotify) {
            val recent = OmegaNotificationListener.recent.value
            if (recent.isNotEmpty() && hour == 21)
                once("notify-$today", "Omega 通知汇总", "最近通知 ${recent.size} 条，最新：${recent.first().take(80)}")
        }
    }
    override fun onDestroy() { running = false; super.onDestroy() }
    companion object {
        fun start(ctx: Context) {
            try {
                val i = Intent(ctx, OmegaForegroundService::class.java)
                if (Build.VERSION.SDK_INT >= 26) ctx.startForegroundService(i) else ctx.startService(i)
            } catch (e: Exception) {}
        }
        fun stop(ctx: Context) { try { ctx.stopService(Intent(ctx, OmegaForegroundService::class.java)) } catch (e: Exception) {} }
    }
}

/**
 * 顶部流云体胶囊（悬浮模拟，非真流体云）：虚拟屏三态的收缩态。
 * 订阅 DisplaySessionStore 单一状态源更新文字；点胶囊回过程卡（dispatch
 * CAPSULE_TAP 并打开 MainActivity），长按菜单：暂停/继续、展开画面、停止、
 * 回对话，旧包子球的读屏/截图保留为菜单子集。可拖动，松手近顶部吸附顶部行，
 * 位置用 SharedPreferences 记住。需 SYSTEM_ALERT_WINDOW。
 * 窗口参数不用 FLAG_NOT_FOCUSABLE（旧球读屏焦点进不去），改
 * FLAG_NOT_TOUCH_MODAL 让读屏能聚焦胶囊；是否抢输入法焦点真机未验，
 * 若真机抢焦点，退回通知栏常驻通知兜底。
 */
class FloatingBallService : Service() {
    private var wm: WindowManager? = null
    private var root: View? = null
    private val job = Job()
    private val scope = CoroutineScope(Dispatchers.Main + job)
    @Volatile private var latest: DisplaySessionState? = null
    override fun onBind(intent: Intent?): IBinder? = null
    override fun onCreate() {
        super.onCreate()
        if (!Settings.canDrawOverlays(this)) { stopSelf(); return }
        wm = getSystemService(WindowManager::class.java)
        val density = resources.displayMetrics.density
        fun dp(v: Int) = (v * density).toInt()
        val prefs = getSharedPreferences("omega_capsule", Context.MODE_PRIVATE)
        fun openApp() {
            startActivity(Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)) }
        val menu = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; visibility = View.GONE
            setPadding(dp(6), dp(6), dp(6), dp(6))
            background = GradientDrawable().apply { setColor(Color.WHITE); cornerRadius = dp(16).toFloat() }
        }
        fun menuBtn(label: String, action: () -> Unit) = TextView(this).apply {
            text = label; textSize = 15f; setTextColor(Color.rgb(23, 32, 42))
            setPadding(dp(16), dp(10), dp(16), dp(10)); contentDescription = label
            isFocusable = true
            setOnClickListener { menu.visibility = View.GONE; action() }
        }
        val pauseBtn = menuBtn("暂停") {
            when (latest?.runState) {
                DisplayRunState.PAUSED -> DisplaySessionStore.dispatch(DisplayEvent.RESUME)
                DisplayRunState.SENSITIVE_PAUSED -> DisplaySessionStore.dispatch(DisplayEvent.CONFIRM_SENSITIVE)
                else -> DisplaySessionStore.dispatch(DisplayEvent.PAUSE)
            } }
        menu.addView(pauseBtn)
        menu.addView(menuBtn("展开画面") {
            DisplaySessionStore.dispatch(DisplayEvent.EXPAND); openApp() })
        menu.addView(menuBtn("停止任务") { DisplaySessionStore.dispatch(DisplayEvent.STOP) })
        menu.addView(menuBtn("回对话") { openApp() })
        menu.addView(menuBtn("读屏") {
            val s = OmegaAccessibilityService.instance?.readScreen()
            Toast.makeText(this, s?.take(300) ?: "手脚未开：去无障碍打开 Omega 手脚", Toast.LENGTH_LONG).show() })
        menu.addView(menuBtn("截图存沙箱") {
            val ok = OmegaAccessibilityService.instance?.screenshotToSandbox() ?: false
            Toast.makeText(this, if (ok) "截图已存数据家 sandbox" else "截图失败：手脚未开或系统不支持", Toast.LENGTH_LONG).show() })
        menu.addView(menuBtn("关闭胶囊") { stopSelf() })
        val statusText = TextView(this).apply {
            text = "Omega"; textSize = 14f; setTextColor(Color.WHITE)
            maxLines = 1; ellipsize = android.text.TextUtils.TruncateAt.END
            maxWidth = dp(250)
        }
        val capsule = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(14), dp(9), dp(16), dp(9))
            isFocusable = true
            contentDescription = "Omega 虚拟屏胶囊，点按展开过程卡，长按更多操作"
            background = GradientDrawable().apply {
                setColor(Color.rgb(29, 27, 38)); cornerRadius = dp(50).toFloat()
                setStroke(dp(1), Color.rgb(52, 48, 74)) }
            addView(TextView(this@FloatingBallService).apply {
                text = "Ω"; textSize = 16f; setTextColor(Color.rgb(185, 174, 255))
                setPadding(0, 0, dp(8), 0) })
            addView(statusText)
        }
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL
            addView(capsule); addView(menu)
        }
        // 不用 FLAG_NOT_FOCUSABLE：胶囊要能被读屏聚焦；FLAG_NOT_TOUCH_MODAL
        // 让胶囊外触摸落到下层应用。真机是否抢输入法焦点未验，见类注释。
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= 26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE,
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL, PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
            x = prefs.getInt("capsule_x", 0); y = prefs.getInt("capsule_y", dp(48))
        }
        var downX = 0f; var downY = 0f; var startX = 0; var startY = 0
        var moved = false; var longPressed = false
        val longPress = Runnable {
            longPressed = true
            menu.visibility = if (menu.visibility == View.VISIBLE) View.GONE else View.VISIBLE }
        capsule.setOnTouchListener { _, ev ->
            when (ev.action) {
                MotionEvent.ACTION_DOWN -> {
                    downX = ev.rawX; downY = ev.rawY; startX = params.x; startY = params.y
                    moved = false; longPressed = false
                    capsule.postDelayed(longPress, 500); true }
                MotionEvent.ACTION_MOVE -> {
                    val dx = (ev.rawX - downX).toInt(); val dy = (ev.rawY - downY).toInt()
                    if (kotlin.math.abs(dx) + kotlin.math.abs(dy) > dp(8)) {
                        moved = true; capsule.removeCallbacks(longPress) }
                    params.x = startX + dx; params.y = (startY + dy).coerceAtLeast(0)
                    try { wm?.updateViewLayout(container, params) } catch (e: Exception) {}
                    true }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    capsule.removeCallbacks(longPress)
                    if (moved) {
                        // 近顶部松手吸附顶部行；拖远了就停在主人放的位置，避系统胶囊
                        if (params.y < dp(110)) params.y = dp(48)
                        try { wm?.updateViewLayout(container, params) } catch (e: Exception) {}
                        prefs.edit().putInt("capsule_x", params.x)
                            .putInt("capsule_y", params.y).apply()
                    } else if (!longPressed && ev.action == MotionEvent.ACTION_UP) {
                        DisplaySessionStore.dispatch(DisplayEvent.CAPSULE_TAP); openApp() }
                    true }
                else -> false
            }
        }
        root = container
        try { wm?.addView(container, params) } catch (e: Exception) { stopSelf(); return }
        // 单一状态源：胶囊文字随 DisplaySession 更新，敏感时只报已暂停
        scope.launch {
            DisplaySessionStore.state.collect { st ->
                latest = st
                val progress = if (st.progressTotal > 0)
                    "第 ${st.progressDone}/${st.progressTotal} 步" else "第 ${st.progressDone} 步"
                val runText = when (st.runState) {
                    DisplayRunState.IDLE -> "待命"; DisplayRunState.RUNNING -> "运行中"
                    DisplayRunState.PAUSED -> "已暂停"; DisplayRunState.TAKEOVER -> "接管中"
                    DisplayRunState.SENSITIVE_PAUSED -> "敏感页面已暂停"
                    DisplayRunState.DONE -> "已完成"; DisplayRunState.FAILED -> "已失败" }
                val label = when {
                    st.sensitive || st.runState == DisplayRunState.SENSITIVE_PAUSED -> "敏感页面已暂停"
                    st.appName.isBlank() && st.stepText.isBlank() -> "Omega · 点按回对话"
                    else -> st.appName.ifBlank { "Omega" } + " · " + progress +
                        if (st.stepText.isNotBlank()) " " + st.stepText else "" }
                statusText.text = label
                capsule.contentDescription =
                    "Omega 虚拟屏胶囊，" + label + "，" + runText + "。点按展开过程卡，长按更多操作"
                pauseBtn.text = when (st.runState) {
                    DisplayRunState.SENSITIVE_PAUSED -> "确认继续"
                    DisplayRunState.PAUSED -> "继续"
                    else -> "暂停" }
                pauseBtn.contentDescription = pauseBtn.text
            }
        }
    }
    override fun onDestroy() {
        job.cancel()
        try { root?.let { wm?.removeView(it) } } catch (e: Exception) {}
        running = false
        super.onDestroy()
    }
    companion object {
        @Volatile var running = false
        fun start(ctx: Context) { try { ctx.startService(Intent(ctx, FloatingBallService::class.java)); running = true } catch (e: Exception) {} }
        fun stop(ctx: Context) { try { ctx.stopService(Intent(ctx, FloatingBallService::class.java)) } catch (e: Exception) {}; running = false }
    }
}

/** 局域网状态服务：电脑浏览器带配对码访问，看状态页（只读，不暴露密钥）。 */
class LanStatusServer(private val home: File, val code: String, val port: Int = 8765) {
    @Volatile private var server: ServerSocket? = null
    val running get() = server != null && !server!!.isClosed
    fun addresses(): List<String> = try {
        NetworkInterface.getNetworkInterfaces().toList().flatMap { ni ->
            ni.inetAddresses.toList().filter { it is Inet4Address && !it.isLoopbackAddress }
                .map { "http://${it.hostAddress}:$port/?code=$code" }
        }
    } catch (e: Exception) { emptyList() }
    fun start(): String {
        if (running) return "已在运行"
        return try {
            val ss = ServerSocket(port); server = ss
            thread(name = "omega-lan") {
                while (!ss.isClosed) {
                    try {
                        val s = ss.accept()
                        thread { handle(s) }
                    } catch (e: Exception) { break }
                }
            }
            "局域网服务已启动，电脑浏览器打开下面地址（带配对码）"
        } catch (e: Exception) { "启动失败：${e.message}" }
    }
    fun stop() { try { server?.close() } catch (e: Exception) {}; server = null }
    private fun handle(s: Socket) {
        try {
            s.soTimeout = 5000
            val req = s.getInputStream().bufferedReader().readLine() ?: ""
            val ok = req.contains("code=$code")
            val body = if (!ok) "<h1>Omega</h1><p>配对码不对，在手机 Omega 远程页看正确地址。</p>"
            else {
                val goals = GoalStore(home).list(); val feed = FeedStore(home).list().take(5)
                val mem = File(home, "memory.txt").let { if (it.exists()) it.readLines().size else 0 }
                "<h1>Omega 状态</h1><p>版本 2.4.0，一个核心其他转换。</p>" +
                "<p>记忆 $mem 条，目标进行中 ${goals.count { !it.done }} 个，信息茧房 ${FeedStore(home).list().size} 条。</p>" +
                "<h2>目标</h2><ul>" + goals.joinToString("") { "<li>${esc(it.title)}${if (it.done) "（完成）" else ""}</li>" } + "</ul>" +
                "<h2>信息茧房</h2><ul>" + feed.joinToString("") { "<li>${esc(it.title)}</li>" } + "</ul>" +
                "<p>只读状态页，不显示密钥。</p>"
            }
            val bytes = ("<!doctype html><html><head><meta charset=utf-8><title>Omega</title></head><body>$body</body></html>")
                .toByteArray(Charsets.UTF_8)
            val head = "HTTP/1.1 ${if (ok) 200 else 403} OK\r\nContent-Type: text/html; charset=utf-8\r\nContent-Length: ${bytes.size}\r\nConnection: close\r\n\r\n"
            s.getOutputStream().apply { write(head.toByteArray()); write(bytes); flush() }
        } catch (e: Exception) {} finally { try { s.close() } catch (e: Exception) {} }
    }
    private fun esc(s: String) = s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
}

object NetTools {
    suspend fun probe(url: String, key: String = ""): String = withContext(Dispatchers.IO) {
        if (url.isBlank()) return@withContext "无探针地址（该服务只能打开应用）"
        var conn: HttpURLConnection? = null
        try {
            conn = (URL(url).openConnection() as HttpURLConnection).apply {
                connectTimeout = 8000; readTimeout = 8000; requestMethod = "GET"
                setRequestProperty("User-Agent", "Omega/2.4.0")
                if (key.isNotBlank()) setRequestProperty("Authorization", "Bearer $key")
            }
            val code = conn.responseCode
            "探针 $url 返回 $code" + if (code in 200..399) "，连通" else if (code == 401 || code == 403) "，服务在但需登录/Key" else ""
        } catch (e: Exception) { "探针失败：${e.message}" } finally { conn?.disconnect() }
    }
    suspend fun fetchText(url: String, limit: Int = 200_000): String = withContext(Dispatchers.IO) {
        var conn: HttpURLConnection? = null
        try {
            conn = (URL(url).openConnection() as HttpURLConnection).apply {
                connectTimeout = 10000; readTimeout = 15000
                setRequestProperty("User-Agent", "Omega/2.4.0")
            }
            if (conn.responseCode !in 200..299) "" else
                conn.inputStream.bufferedReader(Charsets.UTF_8).readText().take(limit)
        } catch (e: Exception) { "" } finally { conn?.disconnect() }
    }
    suspend fun tcpBanner(host: String, port: Int): String = withContext(Dispatchers.IO) {
        try {
            Socket().use { s ->
                s.connect(java.net.InetSocketAddress(host, port), 6000); s.soTimeout = 4000
                val banner = runCatching { s.getInputStream().bufferedReader().readLine() ?: "" }.getOrDefault("")
                "连通 $host:$port" + if (banner.isNotBlank()) "，对方标识：${banner.take(80)}" else "（无标识行）"
            }
        } catch (e: Exception) { "连不上 $host:$port：${e.message}" }
    }
    /** 插件工具真执行：http 真请求 / script 沙箱 sh 真跑 / echo。返回结果文本，失败抛异常供熔断计数。 */
    suspend fun executePluginTool(tool: PluginTool, args: String, sandboxDir: File, env: Map<String, String>): String =
        withContext(Dispatchers.IO) {
            when (tool.kind) {
                "http" -> {
                    val url = tool.url.replace("{args}", URLEncoder.encode(args, "UTF-8"))
                    var conn: HttpURLConnection? = null
                    try {
                        conn = (URL(url).openConnection() as HttpURLConnection).apply {
                            connectTimeout = 10000; readTimeout = 20000; requestMethod = tool.method
                            setRequestProperty("User-Agent", "Omega-Plugin/2.4.0")
                            if (tool.method == "POST") { doOutput = true
                                setRequestProperty("Content-Type", "application/json") }
                        }
                        if (tool.method == "POST") conn.outputStream.use {
                            it.write(("{\"args\":\"" + args.replace("\"", "\\\"") + "\"}").toByteArray(Charsets.UTF_8)) }
                        val code = conn.responseCode
                        val text = (if (code in 200..299) conn.inputStream else conn.errorStream)
                            ?.bufferedReader(Charsets.UTF_8)?.readText()?.take(3000) ?: ""
                        if (code !in 200..299) throw RuntimeException("HTTP $code：${text.take(300)}")
                        "插件工具「${tool.name}」HTTP $code：\n$text"
                    } finally { conn?.disconnect() }
                }
                "script", "shell" -> {
                    val cmd = tool.script.replace("{args}", args)
                    val pb = ProcessBuilder(listOf("sh", "-c", cmd)).directory(sandboxDir).redirectErrorStream(true)
                    pb.environment().putAll(env); pb.environment()["OMEGA_ARGS"] = args
                    val p = pb.start(); val buf = StringBuilder()
                    val reader = thread { p.inputStream.bufferedReader().forEachLine { buf.appendLine(it) } }
                    if (!p.waitFor(20, TimeUnit.SECONDS)) { p.destroyForcibly(); throw RuntimeException("脚本超时20秒已熔断") }
                    reader.join(2000)
                    if (p.exitValue() != 0) throw RuntimeException("脚本退出码 ${p.exitValue()}：${buf.toString().take(500)}")
                    "插件工具「${tool.name}」脚本结果：\n${buf.toString().take(3000)}"
                }
                else -> "插件工具「${tool.name}」收到：$args（echo 工具，未声明 http/script 执行路径）"
            }
        }
}

object CrashLog {
    fun install(home: File) {
        val prev = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { t, e ->
            try {
                home.mkdirs()
                File(home, "crash-log.txt").appendText(
                    "${System.currentTimeMillis()} ${t.name} ${e.javaClass.name}: ${e.message}\n" +
                    e.stackTrace.take(12).joinToString("\n") { "  at $it" } + "\n---\n")
            } catch (ex: Exception) {}
            prev?.uncaughtException(t, e)
        }
    }
    fun read(home: File): String {
        val f = File(home, "crash-log.txt")
        return if (f.exists()) f.readText().takeLast(4000) else "暂无崩溃记录。"
    }
}
