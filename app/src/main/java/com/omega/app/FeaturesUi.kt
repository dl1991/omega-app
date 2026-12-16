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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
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
    var url by remember { mutableStateOf("https://www.baidu.com") }
    var refresh by remember { mutableIntStateOf(0) }
    var web: WebView? by remember { mutableStateOf(null) }
    var loading by remember { mutableStateOf(true) }
    var progress by remember { mutableIntStateOf(0) }
    var pageTitle by remember { mutableStateOf("") }
    var canBack by remember { mutableStateOf(false) }
    var canForward by remember { mutableStateOf(false) }
    var note by remember { mutableStateOf("") }
    val fav = remember(refresh, url) { vm.browserStore.isBookmarked(web?.url ?: url) }

    FeaturePage("内置浏览器", "登录态保存在本机 Cookie 里，收藏与历史都在本机") {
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
                Box(Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(50)).background(OmegaTokens.Stroke)) {
                    Box(
                        Modifier.fillMaxWidth((progress / 100f).coerceIn(0.02f, 1f)).height(4.dp)
                            .clip(RoundedCornerShape(50)).background(OmegaTokens.Accent)
                    )
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StatusPill("已加载", true)
                    if (fav) {
                        Spacer(Modifier.width(8.dp))
                        StatusPill("已收藏", true)
                    }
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
                        url = u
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
                    ListRow(
                        OmegaIconKind.Reminder, t.title,
                        SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(Date(t.atMillis)) +
                            if (remainMin > 0) " · 还有约 $remainMin 分钟" else " · 已到点",
                        status = if (remainMin > 0) "待触发" else "已到点",
                        statusOk = remainMin > 0,
                        tint = OmegaTokens.Pink
                    ) {
                        vm.removeSchedule(t.id); note = "已取消定时：${t.title}"; refresh++
                    }
                }
            }
            Text("点一条取消该定时。", color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp))
        }
    }
}

@Composable
fun PluginSkillScreen(vm: MainViewModel) {
    var manifest by remember { mutableStateOf("name=示例插件\ndesc=演示装载\ntools=读屏") }
    var skillName by remember { mutableStateOf("") }
    var skillText by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        note = if (uri != null) "已选文件，内容请粘贴到下面导入（真机文件读取走分享接收亦可）" else "没有选文件。"
    }
    val plugins = remember(refresh) { vm.pluginStore.list() }
    val skills = remember(refresh) { vm.skills() }

    FeaturePage("插件与技能", "插件清单预检、启用停用、三次失败熔断；技能粘贴即可导入") {
        SectionCard("装载插件", "清单一行一项：name=名字、desc=说明、tools=工具", OmegaIconKind.Plugin) {
            OmegaTextField(manifest, { manifest = it }, "插件清单", minLines = 3)
            PrimaryButton("装载插件", Modifier.fillMaxWidth()) { note = vm.importPlugin(manifest); refresh++ }
            Text("含发送、删除、花钱、改权限等高风险词的清单会被预检拒绝。", color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }

        SectionCard("导入技能", "导入后在对话里按名字就能调用", OmegaIconKind.Skill) {
            OmegaTextField(skillName, { skillName = it }, "技能名字")
            OmegaTextField(skillText, { skillText = it }, "技能内容（粘贴导入）", minLines = 4)
            ButtonRow("导入技能", "选文件",
                onPrimary = {
                    if (skillName.isBlank()) note = "先填技能名字，再导入。"
                    else { note = vm.importSkill(skillName, skillText); refresh++ }
                },
                onSecondary = { picker.launch("text/*") }
            )
        }
        NoteBar(note, noteIsError(note))

        GroupTitle("已装插件（${plugins.size}）")
        if (plugins.isEmpty()) {
            EmptyState(OmegaIconKind.Plugin, "还没有插件", "把插件清单粘贴到上面点「装载插件」，通过预检后会出现在这里。")
        } else {
            GroupCard {
                plugins.forEachIndexed { i, pl ->
                    if (i > 0) DividerLine()
                    ListRow(
                        OmegaIconKind.Plugin, pl.name,
                        pl.desc.ifBlank { "无说明" } +
                            if (pl.failures > 0) " · 已失败 ${pl.failures} 次，满 3 次熔断" else " · 点一下切换启用状态",
                        status = if (pl.enabled) "启用中" else "已停用",
                        statusOk = pl.enabled
                    ) {
                        vm.pluginStore.toggle(pl.name)
                        note = if (pl.enabled) "已停用插件：${pl.name}" else "已启用插件：${pl.name}"
                        refresh++
                    }
                }
            }
        }

        GroupTitle("已导入技能（${skills.size}）")
        if (skills.isEmpty()) {
            EmptyState(OmegaIconKind.Skill, "还没有技能", "在上面填名字和内容点「导入技能」，之后在对话里按名字调用。")
        } else {
            GroupCard {
                skills.forEachIndexed { i, s ->
                    if (i > 0) DividerLine()
                    ListRow(OmegaIconKind.Skill, s, "对话里按名字调用", status = "已导入", showChevron = false)
                }
            }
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

    FeaturePage("邮箱接码", "IMAP 取最新验证码，授权码只存本机") {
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

        SectionCard("硬门槛明说", "下面这些本版还没做，不假装能用", OmegaIconKind.Approval) {
            listOf(
                "后台虚拟屏" to "普通应用把别的 App 放进自建虚拟屏有安卓硬门槛",
                "Shizuku" to "未接入，需要另行配对授权",
                "连接电脑远程" to "未做，电脑端操控走别的通道"
            ).forEach { (name, desc) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(name, color = OmegaTokens.Ink, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Text(desc, color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                    }
                    Spacer(Modifier.width(8.dp))
                    StatusPill("未做", false)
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
