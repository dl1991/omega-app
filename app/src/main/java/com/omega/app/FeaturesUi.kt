package com.omega.app

import android.Manifest
import android.app.AlarmManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.speech.RecognizerIntent
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.omega.app.features.*
import com.omega.app.ui.MainViewModel
import java.text.SimpleDateFormat
import java.util.*

/** 2.3.0 功能页：统一走 UiKit 规范（FeaturePage 页头、分组卡、列表行、空状态、主次按钮）。 */

private fun noteIsError(note: String): Boolean =
    listOf("失败", "拒绝", "打不开", "没找到", "没回复成", "先填", "不能为空", "未开启").any { note.contains(it) }

@Composable
private fun ToolButton(label: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    Box(
        modifier.heightIn(min = 38.dp).clip(RoundedCornerShape(12.dp))
            .background(if (enabled) Color.White else OmegaTokens.Stroke.copy(alpha = 0.45f))
            .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(12.dp))
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 8.dp, vertical = 9.dp)
            .semantics { contentDescription = label },
        contentAlignment = Alignment.Center
    ) {
        Text(
            label,
            color = if (enabled) OmegaTokens.Ink else OmegaTokens.Muted,
            fontSize = 13.sp, fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun BrowserScreen(vm: MainViewModel) {
    var url by remember { mutableStateOf(vm.pendingBrowserUrl.ifBlank { "https://www.baidu.com" }.also { vm.pendingBrowserUrl = "" }) }
    var refresh by remember { mutableIntStateOf(0) }
    var web: WebView? by remember { mutableStateOf(null) }
    var loading by remember { mutableStateOf(true) }
    var progress by remember { mutableIntStateOf(0) }
    var pageTitle by remember { mutableStateOf("") }
    var canBack by remember { mutableStateOf(false) }
    var canForward by remember { mutableStateOf(false) }
    var note by remember { mutableStateOf("") }
    val fav = remember(refresh, url) { vm.browserStore.isBookmarked(web?.url ?: url) }

    FeaturePage("内置浏览器", "登录网页自动取码：登录后点自动抓码，验证码和 Key 自动保存") {
        SectionCard("地址", if (pageTitle.isNotBlank()) "当前页：$pageTitle" else "输入网址或搜索词，点打开", OmegaIconKind.Web) {
            Row(verticalAlignment = Alignment.Bottom) {
                OmegaTextField(url, { url = it }, "网址或搜索词", Modifier.weight(1f))
                Spacer(Modifier.width(8.dp))
                PrimaryButton("打开", Modifier.width(84.dp)) { web?.loadUrl(BrowserStore.normalizeUrl(url)) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToolButton("后退", Modifier.weight(1f), canBack) { web?.goBack() }
                ToolButton("前进", Modifier.weight(1f), canForward) { web?.goForward() }
                ToolButton("刷新", Modifier.weight(1f)) { web?.reload() }
                ToolButton(if (fav) "取消收藏" else "收藏", Modifier.weight(1f)) {
                    val cur = web?.url ?: url
                    note = if (fav) {
                        vm.browserStore.removeBookmark(cur); "已取消收藏：${web?.title ?: cur}"
                    } else {
                        vm.browserStore.addBookmark(web?.title ?: url, cur); "已收藏：${web?.title ?: cur}"
                    }
                    refresh++
                }
            }
            if (loading) {
                LoadingRow("正在加载… $progress%")
                ProgressBar((progress / 100f).coerceIn(0.02f, 1f), color = OmegaTokens.Accent)
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StatusPill("已加载", true)
                    if (fav) {
                        Spacer(Modifier.width(8.dp))
                        StatusPill("已收藏", true)
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToolButton("自动抓码", Modifier.weight(1f)) {
                    web?.evaluateJavascript("(function(){return document.body?document.body.innerText:''})()") { raw ->
                        val text = raw?.trim('"')?.replace("\\n", "\n")?.replace("\\u003C", "<") ?: ""
                        val code = CodeExtract.extractVerificationCode(text)
                        val key = CodeExtract.extractApiKey(text)
                        note = when {
                            key != null -> { vm.connectionStore.set("webkey", "已抓到 Key", key); "已抓到 Key 并脱敏保存：" + key.take(3) + "…" + key.takeLast(3) }
                            code != null -> "抓到验证码：$code（点填码填回页面）"
                            else -> "页面没抓到验证码或 Key，登录后再点，或用邮箱取码。"
                        }
                        if (code != null) {
                            web?.evaluateJavascript("(function(c){var i=document.querySelector('input[name*=code i],input[placeholder*=验证码],input[type=tel],input[type=number]');if(i){i.focus();i.value=c;i.dispatchEvent(new Event('input',{bubbles:true}));return 'filled'}return 'noinput'})('$code')", null)
                        }
                    }
                }
                ToolButton("邮箱取码填回", Modifier.weight(1f)) {
                    vm.fetchMailCode(); note = "正在邮箱取码，取到后在邮箱页看，再点自动抓码填回。"
                }
            }
            NoteBar(note, noteIsError(note))
        }

        AndroidView(factory = { ctx ->
            WebView(ctx).apply {
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                CookieManager.getInstance().setAcceptCookie(true)
                CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
                webViewClient = object : WebViewClient() {
                    override fun onPageStarted(view: WebView, u: String, favicon: Bitmap?) {
                        loading = true; progress = 0
                    }

                    override fun onPageFinished(view: WebView, u: String) {
                        loading = false; progress = 100
                        url = BrowserStore.cleanDisplayUrl(u)
                        pageTitle = view.title ?: ""
                        canBack = view.canGoBack(); canForward = view.canGoForward()
                        vm.browserStore.addHistory(view.title ?: u, u)
                        CookieManager.getInstance().flush()
                        refresh++
                    }
                }
                webChromeClient = object : WebChromeClient() {
                    override fun onProgressChanged(view: WebView, newProgress: Int) {
                        progress = newProgress
                        loading = newProgress < 100
                    }
                }
                loadUrl(BrowserStore.normalizeUrl(url))
                web = this
            }
        }, modifier = Modifier.fillMaxWidth().height(440.dp)
            .clip(RoundedCornerShape(18.dp))
            .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(18.dp)))

        val marks = remember(refresh) { vm.browserStore.listBookmarks() }
        GroupTitle("收藏（${marks.size}）")
        if (marks.isEmpty()) {
            EmptyState(OmegaIconKind.Web, "还没有收藏", "打开一个网页后点上面「收藏」，就会出现在这里，点一条直接打开。")
        } else {
            GroupCard {
                marks.forEachIndexed { i, e ->
                    if (i > 0) DividerLine()
                    ListRow(OmegaIconKind.Web, e.title, e.url, status = "打开") {
                        url = e.url; web?.loadUrl(e.url)
                    }
                }
            }
        }

        val history = remember(refresh) { vm.browserStore.listHistory(10) }
        GroupTitle("最近历史")
        if (history.isEmpty()) {
            EmptyState(OmegaIconKind.Clock, "暂无历史", "浏览过的网页会按时间记在这里，点一条重新打开。")
        } else {
            GroupCard {
                history.forEachIndexed { i, e ->
                    if (i > 0) DividerLine()
                    ListRow(
                        OmegaIconKind.Clock, e.title,
                        e.url + " · " + SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(Date(e.atMillis)),
                        status = "打开"
                    ) { url = e.url; web?.loadUrl(e.url) }
                }
            }
            SecondaryButton("清空历史", Modifier.fillMaxWidth()) {
                vm.browserStore.clearHistory(); note = "历史已清空。"; refresh++
            }
        }
    }
}

@Composable
fun ScheduleScreen(vm: MainViewModel) {
    var title by remember { mutableStateOf("") }
    var mins by remember { mutableStateOf("10") }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    val ctx = LocalContext.current
    val perm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}
    val tasks = remember(refresh) { vm.scheduleStore.list() }

    FeaturePage("定时任务", "闹钟通知到点提醒，开机自动恢复") {
        StatRow(listOf(
            Triple("待提醒", "${tasks.count { it.atMillis > System.currentTimeMillis() }} 个", "包子已就位"),
            Triple("全部定时", "${tasks.size} 个", "开机自启恢复"),
            Triple("下个提醒", tasks.filter { it.atMillis > System.currentTimeMillis() }.minByOrNull { it.atMillis }?.let { SimpleDateFormat("HH:mm", Locale.CHINA).format(Date(it.atMillis)) } ?: "—", "准时叫你")))
        val nextTask = tasks.filter { it.atMillis > System.currentTimeMillis() }
            .minByOrNull { it.atMillis }
        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(Color(0xFFF7F3EC), Color(0xFFF1ECE3), Color(0xFFF1ECE3))))
            .border(1.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("下个闹钟", color = OmegaTokens.Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text(nextTask?.let { SimpleDateFormat("HH:mm", Locale.CHINA).format(Date(it.atMillis)) } ?: "—",
                    color = OmegaTokens.Ink, fontSize = 42.sp, fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace)
                Text(nextTask?.let { it.title + " · " +
                    SimpleDateFormat("MM-dd", Locale.CHINA).format(Date(it.atMillis)) +
                    " · 还有约 " + ((it.atMillis - System.currentTimeMillis()) / 60_000) + " 分钟" }
                    ?: "还没有待提醒的闹钟，在下面新建一个",
                    color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
            }
            Image(painterResource(R.drawable.bun_clock), contentDescription = "包子闹钟",
                contentScale = ContentScale.Fit, modifier = Modifier.size(84.dp))
            if (nextTask != null) {
                Spacer(Modifier.width(8.dp))
                OmegaSwitch(true, onCheckedChange = { on ->
                    if (!on) { vm.removeSchedule(nextTask.id)
                        note = "已取消定时：${nextTask.title}"; refresh++ }
                })
            }
        }
        SectionCard("新建定时", "填提醒内容和分钟数，点设定时", OmegaIconKind.Reminder) {
            OmegaTextField(title, { title = it }, "提醒什么")
            OmegaTextField(mins, { mins = it }, "多少分钟后（可写 30、1小时、半小时）")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("5", "10", "30", "60").forEach { m ->
                    ToolButton("$m 分钟", Modifier.weight(1f)) { mins = m }
                }
            }
            ButtonRow("设定时", "精确闹钟设置",
                onPrimary = {
                    if (Build.VERSION.SDK_INT >= 33) perm.launch(Manifest.permission.POST_NOTIFICATIONS)
                    val m = mins.toLongOrNull() ?: ScheduleStore.parseDelayMinutes(mins) ?: 10
                    note = vm.addSchedule(title.ifBlank { "提醒" }, m); refresh++
                },
                onSecondary = {
                    try {
                        ctx.startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:" + ctx.packageName)))
                    } catch (e: Exception) { note = "打不开设置：${e.message}" }
                }
            )
            NoteBar(note, noteIsError(note))
        }

        GroupTitle("已设定时（${tasks.size}）")
        if (tasks.isEmpty()) {
            EmptyState(OmegaIconKind.Reminder, "还没有定时", "在上面填一句提醒和分钟数，点「设定时」，到点会发通知叫你。")
        } else {
            GroupCard {
                tasks.forEachIndexed { i, t ->
                    if (i > 0) DividerLine()
                    val remainMin = (t.atMillis - System.currentTimeMillis()) / 60_000
                    Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 11.dp)
                        .semantics { contentDescription = t.title },
                        verticalAlignment = Alignment.CenterVertically) {
                        IconBadge(OmegaIconKind.Reminder, OmegaTokens.Pink)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(SimpleDateFormat("HH:mm", Locale.CHINA).format(Date(t.atMillis)),
                                color = OmegaTokens.Ink, fontSize = 24.sp, fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace)
                            Text(t.title + " · " +
                                SimpleDateFormat("MM-dd", Locale.CHINA).format(Date(t.atMillis)) +
                                if (remainMin > 0) " · 还有约 $remainMin 分钟" else " · 已到点",
                                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                        }
                        StatusPill(if (remainMin > 0) "待触发" else "已到点", remainMin > 0)
                        Spacer(Modifier.width(10.dp))
                        OmegaSwitch(remainMin > 0, onCheckedChange = { on ->
                            if (!on) { vm.removeSchedule(t.id)
                                note = "已取消定时：${t.title}"; refresh++ }
                        })
                    }
                }
            }
            Text("关掉开关取消该定时。", color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp))
        }
    }
}

@Composable
fun MailScreen(vm: MainViewModel) {
    var host by remember { mutableStateOf(vm.mailHost) }
    var user by remember { mutableStateOf(vm.mailUser) }
    var pass by remember { mutableStateOf("") }
    val note by vm.mailNote.collectAsState()
    val configured = vm.mailUser.isNotBlank()
    val clipboard = LocalClipboardManager.current
    var fillNote by remember { mutableStateOf("") }
    val mailCode = note.lineSequence().firstOrNull()
        ?.takeIf { it.startsWith("验证码：") }?.removePrefix("验证码：")?.trim()
        ?.takeIf { it.isNotBlank() }

    FeaturePage("邮箱接码", "验证码交给我，自动填回；授权码只存本机") {
        StatRow(listOf(
            Triple("我的邮箱", if (configured) "1 个" else "0 个", if (configured) "已连接" else "待配置"),
            Triple("取码方式", "IMAP", "实时同步"),
            Triple("自动填回", "开启", "登录网页取码")))
        SectionCard("邮箱配置", "授权码不是登录密码，在邮箱设置里开通 IMAP 后生成", OmegaIconKind.Connector) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconBadge(OmegaIconKind.Connector)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        if (configured) vm.maskedMail() else "尚未配置邮箱",
                        color = OmegaTokens.Ink, fontSize = 15.sp, fontWeight = FontWeight.Medium
                    )
                    Text("当前接码邮箱（已脱敏显示）", color = OmegaTokens.Muted, fontSize = 12.sp)
                }
                StatusPill(if (configured) "已配置" else "未配置", configured)
            }
            OmegaTextField(host, { host = it }, "IMAP 服务器，如 imap.163.com")
            OmegaTextField(user, { user = it }, "邮箱")
            OmegaTextField(pass, { pass = it }, "授权码（保存后清空输入框）")
            ButtonRow("保存并取码", "只取码",
                onPrimary = {
                    vm.mailHost = host.trim(); vm.mailUser = user.trim()
                    if (pass.isNotBlank()) vm.setMailPass(pass)
                    pass = ""; vm.fetchMailCode()
                },
                onSecondary = { vm.fetchMailCode() }
            )
        }

        GroupTitle("取码结果")
        // 验证码大字等宽卡（设计稿）：只显示真取到的码，没取到显示 —
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(Color(0xFFF1ECE3), Color(0xFFF7F3EC), Color(0xFFF7F3EC))))
            .border(1.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(24.dp))
            .padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("最新验证码", color = OmegaTokens.Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(mailCode ?: "—", color = OmegaTokens.Ink, fontSize = 44.sp,
                        fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace,
                        letterSpacing = 6.sp)
                    Text(if (mailCode != null) "取自最新邮件，主题与发件人在下面"
                        else "还没取到码，配好邮箱后点「保存并取码」",
                        color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                }
                Image(painterResource(R.drawable.bun_mail), contentDescription = "包子邮箱",
                    contentScale = ContentScale.Fit, modifier = Modifier.size(84.dp))
            }
            PrimaryButton("自动填回", Modifier.fillMaxWidth()) {
                if (mailCode != null) {
                    clipboard.setText(AnnotatedString(mailCode))
                    fillNote = "验证码已复制。去内置浏览器登录页粘贴，或点「自动抓码」填回页面。"
                } else fillNote = "先取到验证码，再自动填回。"
            }
            NoteBar(fillNote, mailCode == null && fillNote.isNotBlank())
        }
        when {
            note.startsWith("正在取码") -> LoadingRow(note)
            note.isNotBlank() -> NoteBar(note, noteIsError(note))
            else -> EmptyState(OmegaIconKind.Connector, "还没取过码", "配好邮箱后点「保存并取码」，最新验证码会显示在这里。")
        }
    }
}

@Composable
fun NotifyScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val recent by OmegaNotificationListener.recent.collectAsState()
    var reply by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    val listening = remember(refresh) { OmegaNotificationListener.instance != null }

    FeaturePage("通知监听", "新通知脱敏显示在这里，可直接回复最近一条") {
        StatRow(listOf(
            Triple("监听", if (listening) "已开启" else "未开启", "通知使用权"),
            Triple("最近通知", "${recent.size} 条", "已脱敏"),
            Triple("直接回复", "最近一条", "可回复才行")))
        SectionCard("监听状态", "需要系统「通知使用权」里打开 Omega", OmegaIconKind.Connector) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconBadge(OmegaIconKind.Connector, if (listening) OmegaTokens.Mint else OmegaTokens.Muted)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        if (listening) "通知监听已开启" else "通知监听未开启",
                        color = OmegaTokens.Ink, fontSize = 15.sp, fontWeight = FontWeight.Medium
                    )
                    Text(
                        if (listening) "新通知会出现在下面列表" else "去设置打开后回来点刷新状态",
                        color = OmegaTokens.Muted, fontSize = 12.sp
                    )
                }
                StatusPill(if (listening) "已开启" else "未开启", listening)
            }
            if (listening) {
                SecondaryButton("刷新状态", Modifier.fillMaxWidth()) { refresh++ }
            } else {
                ButtonRow("打开通知使用权设置", "刷新状态",
                    onPrimary = { ctx.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) },
                    onSecondary = { refresh++ }
                )
            }
        }

        SectionCard("回复通知", "回复最近一条可回复的通知", OmegaIconKind.Send) {
            OmegaTextField(reply, { reply = it }, "回复内容")
            PrimaryButton("发送回复", Modifier.fillMaxWidth()) {
                note = when {
                    reply.isBlank() -> "先填回复内容，再发送。"
                    OmegaNotificationListener.replyLatest(reply) -> { reply = ""; "已回复。" }
                    else -> "没回复成：通知未开或该通知不可回复。"
                }
            }
            NoteBar(note, noteIsError(note))
        }

        GroupTitle("最近通知（${recent.size}）")
        if (recent.isEmpty()) {
            EmptyState(
                OmegaIconKind.Connector, "暂无通知",
                "开启通知使用权后，新通知会出现在这里（已脱敏）。",
                actionLabel = "去开启"
            ) { ctx.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
        } else {
            GroupCard {
                recent.forEachIndexed { i, line ->
                    if (i > 0) DividerLine()
                    ListRow(OmegaIconKind.Connector, line, "已脱敏", showChevron = false)
                }
            }
        }
    }
}

@Composable
fun GoalScreen(vm: MainViewModel) {
    var title by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    val goals = remember(refresh) { vm.goalStore.list() }
    val doing = goals.count { !it.done }
    val done = goals.count { it.done }

    FeaturePage("目标", "长期目标记在这里，完成就勾掉") {
        StatRow(listOf(
            Triple("进行中", "$doing 个", "继续推进"),
            Triple("已完成", "$done 个", "勾掉的"),
            Triple("完成率", if (goals.isEmpty()) "—" else "${done * 100 / goals.size}%", "共 ${goals.size} 个")))
        if (goals.isNotEmpty()) ProgressBar(done.toFloat() / goals.size, color = OmegaTokens.Mint)
        SectionCard("添加目标", "一句话写清要做成的事", OmegaIconKind.Tasks) {
            OmegaTextField(title, { title = it }, "新目标")
            PrimaryButton("添加目标", Modifier.fillMaxWidth()) {
                if (title.isBlank()) note = "先填目标内容，再添加。"
                else { vm.addGoal(title); note = "已添加目标：${title.trim()}"; title = ""; refresh++ }
            }
            NoteBar(note, noteIsError(note))
        }

        GroupTitle("我的目标 · 进行中 $doing · 已完成 $done")
        if (goals.isEmpty()) {
            EmptyState(OmegaIconKind.Tasks, "还没有目标", "在上面写下第一个长期目标，点「添加目标」记下来。")
        } else {
            GroupCard {
                goals.forEachIndexed { i, g ->
                    if (i > 0) DividerLine()
                    ListRow(
                        if (g.done) OmegaIconKind.Check else OmegaIconKind.Tasks,
                        g.title,
                        if (g.done) "已完成，点一下恢复进行中" else "进行中，点一下标记完成",
                        status = if (g.done) "已完成" else "进行中",
                        statusOk = g.done,
                        tint = if (g.done) OmegaTokens.Mint else OmegaTokens.Accent
                    ) { vm.goalStore.toggle(g.id); refresh++ }
                }
            }
            if (done > 0) {
                DangerButton("清除已完成（$done）", Modifier.fillMaxWidth()) {
                    val n = vm.goalStore.clearDone(); note = "已清除 $n 个已完成目标。"; refresh++
                }
            }
        }
    }
}

@Composable
fun DispatchScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var task by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    val roles = listOf(
        Triple("日常管家", "提醒、简报、日常事务", OmegaIconKind.Agent),
        Triple("编程", "写代码、查问题、改程序", OmegaIconKind.Terminal),
        Triple("手机操控", "读屏、点击、输入", OmegaIconKind.ReadScreen),
        Triple("挖洞", "安全测试思路与复现", OmegaIconKind.FindMemory),
        Triple("陪聊", "闲聊陪伴", OmegaIconKind.Chat)
    )

    FeaturePage("子智能体派活", "写清要派的活，选角色真派活，结果回对话") {
        StatRow(listOf(
            Triple("角色", "${roles.size} 个", "核心统一登记"),
            Triple("派活", "真派", "结果回对话"),
            Triple("记忆", "分区", "最小权限")))
        SectionCard("要派的活", "写得越具体，子智能体干得越准", OmegaIconKind.SubAgent) {
            OmegaTextField(task, { task = it }, "任务内容", minLines = 3)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToolButton("晨间简报", Modifier.weight(1f)) { task = "给我一份晨间简报：记忆、事件、技能和今天要紧的事" }
                ToolButton("整理记忆", Modifier.weight(1f)) { task = "整理一下记忆，列出最近记住的要点" }
                ToolButton("查设备状态", Modifier.weight(1f)) { task = "报一下这台设备的状态" }
            }
            NoteBar(note, noteIsError(note))
        }

        GroupTitle("选角色派活")
        GroupCard {
            roles.forEachIndexed { i, (role, desc, icon) ->
                if (i > 0) DividerLine()
                ListRow(icon, role, desc, status = "派给它") {
                    if (task.isBlank()) note = "先填要派的活，再选角色。"
                    else { vm.dispatch(role, task); onGoChat() }
                }
            }
        }
        Text("派活后自动跳回对话，结果在对话里看。", color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp))
    }
}

private fun hasPerm(ctx: Context, perm: String): Boolean =
    ctx.checkSelfPermission(perm) == PackageManager.PERMISSION_GRANTED

private fun accessibilityOn(ctx: Context): Boolean =
    Settings.Secure.getString(ctx.contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES)
        ?.contains(ctx.packageName) == true

private fun listenerOn(ctx: Context): Boolean =
    Settings.Secure.getString(ctx.contentResolver, "enabled_notification_listeners")
        ?.contains(ctx.packageName) == true

private fun exactAlarmOn(ctx: Context): Boolean =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
        ctx.getSystemService(AlarmManager::class.java)?.canScheduleExactAlarms() == true
    else true

@Composable
fun PermissionGuideScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    val perm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { refresh++ }
    val (notifyOk, accessOk, listenerOk, alarmOk, micOk) = remember(refresh) {
        listOf(
            Build.VERSION.SDK_INT < 33 || hasPerm(ctx, Manifest.permission.POST_NOTIFICATIONS),
            accessibilityOn(ctx), listenerOn(ctx), exactAlarmOn(ctx),
            hasPerm(ctx, Manifest.permission.RECORD_AUDIO)
        )
    }

    FeaturePage("权限中心", "按需开启，不乱要；状态是实查的，改完回来点刷新") {
        val permOk = listOf(notifyOk, accessOk, listenerOk, alarmOk, micOk).count { it }
        StatRow(listOf(
            Triple("已开启", "$permOk / 5", "实查状态"),
            Triple("无障碍", if (accessOk) "已开启" else "未开启", "手脚主路径"),
            Triple("精确闹钟", if (alarmOk) "已开启" else "未开启", "定时准点")))
        ProgressBar(permOk / 5f, color = OmegaTokens.Accent)
        GroupTitle("功能权限")
        GroupCard {
            ListRow(
                OmegaIconKind.Reminder, "通知权限", "定时提醒到点发通知用",
                status = if (notifyOk) "已开启" else "去开启", statusOk = notifyOk
            ) { if (Build.VERSION.SDK_INT >= 33) perm.launch(Manifest.permission.POST_NOTIFICATIONS) }
            DividerLine()
            ListRow(
                OmegaIconKind.ReadScreen, "无障碍手脚", "读屏、点击、输入用，去系统无障碍设置打开 Omega",
                status = if (accessOk) "已开启" else "去开启", statusOk = accessOk
            ) { ctx.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
            DividerLine()
            ListRow(
                OmegaIconKind.Connector, "通知使用权", "通知监听与回复用，去系统设置打开 Omega",
                status = if (listenerOk) "已开启" else "去开启", statusOk = listenerOk
            ) { ctx.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
            DividerLine()
            ListRow(
                OmegaIconKind.Clock, "精确闹钟", "定时准点触发用",
                status = if (alarmOk) "已开启" else "去开启", statusOk = alarmOk
            ) {
                try {
                    ctx.startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:" + ctx.packageName)))
                } catch (e: Exception) { note = "打不开设置：${e.message}" }
            }
            DividerLine()
            ListRow(
                OmegaIconKind.Voice, "麦克风", "语音输入用",
                status = if (micOk) "已开启" else "去开启", statusOk = micOk
            ) { perm.launch(Manifest.permission.RECORD_AUDIO) }
        }
        SecondaryButton("刷新状态", Modifier.fillMaxWidth()) { refresh++ }
        NoteBar(note, noteIsError(note))

        SectionCard("硬门槛明说", "安卓硬门槛与替代路径，明说不假装", OmegaIconKind.Approval) {
            listOf(
                "后台虚拟屏" to "普通应用把别的 App 放进自建虚拟屏有安卓硬门槛，虚拟屏页有自检与悬浮球替代路径",
                "Shizuku" to "只检测引导，未接其 API，需要另行配对授权",
                "悬浮窗" to "在虚拟屏与悬浮窗页开启，包子球真跑"
            ).forEach { (name, desc) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(name, color = OmegaTokens.Ink, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Text(desc, color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                    }
                    Spacer(Modifier.width(8.dp))
                    StatusPill("明说", false)
                }
            }
        }
    }
}

fun voiceIntent(): Intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-CN")
    putExtra(RecognizerIntent.EXTRA_PROMPT, "说话")
}
