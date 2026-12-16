package com.omega.app

import android.Manifest
import android.content.Intent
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.omega.app.features.*
import com.omega.app.ui.MainViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun BrowserScreen(vm: MainViewModel) {
    var url by remember { mutableStateOf("https://www.baidu.com") }
    var refresh by remember { mutableIntStateOf(0) }
    var web: WebView? by remember { mutableStateOf(null) }
    Column(Modifier.fillMaxSize()) {
        PageTitle("内置浏览器", "登录态保存在本机 Cookie 里")
        Row(Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Chip("后退", false) { web?.goBack() }
            Chip("前进", false) { web?.goForward() }
            Chip("刷新", false) { web?.reload() }
            Chip("收藏", false) { vm.browserStore.addBookmark(web?.title ?: url, web?.url ?: url); refresh++ }
        }
        Row(Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f)) { OmegaTextField(url, { url = it }, "网址或搜索词") }
            Spacer(Modifier.width(8.dp))
            OmegaButton("打开") { web?.loadUrl(BrowserStore.normalizeUrl(url)) }
        }
        AndroidView(factory = { ctx ->
            WebView(ctx).apply {
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                CookieManager.getInstance().setAcceptCookie(true)
                CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
                webViewClient = object : WebViewClient() {
                    override fun onPageFinished(view: WebView, u: String) {
                        url = u
                        vm.browserStore.addHistory(view.title ?: u, u)
                        CookieManager.getInstance().flush()
                    }
                }
                webChromeClient = WebChromeClient()
                loadUrl(BrowserStore.normalizeUrl(url))
                web = this
            }
        }, modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 12.dp).clip(RoundedCornerShape(12.dp)))
        key(refresh) {
            val marks = vm.browserStore.listBookmarks().take(5)
            if (marks.isNotEmpty()) Text("收藏：" + marks.joinToString("、") { it.title }, color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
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
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("定时任务", "闹钟通知，开机自动恢复")
        Box(Modifier.padding(horizontal = 16.dp)) {
            GlassCard {
                OmegaTextField(title, { title = it }, "提醒什么")
                OmegaTextField(mins, { mins = it }, "多少分钟后")
                OmegaButton("设定时") {
                    if (Build.VERSION.SDK_INT >= 33) perm.launch(Manifest.permission.POST_NOTIFICATIONS)
                    val m = mins.toLongOrNull() ?: ScheduleStore.parseDelayMinutes(mins) ?: 10
                    note = vm.addSchedule(title.ifBlank { "提醒" }, m); refresh++
                }
                OmegaButton("精确闹钟设置") {
                    try { ctx.startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:" + ctx.packageName))) } catch (e: Exception) { note = "打不开设置：${e.message}" }
                }
                if (note.isNotEmpty()) Text(note, color = OmegaTokens.Mint, fontSize = 13.sp)
            }
        }
        key(refresh) {
            vm.scheduleStore.list().forEach { t ->
                EntryRow(OmegaIconKind.Reminder, t.title, SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(Date(t.atMillis))) {
                    vm.removeSchedule(t.id); refresh++
                }
            }
        }
        Text("点一条取消该定时。", color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.padding(16.dp))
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
        note = "已选文件，内容请粘贴到下面导入（真机文件读取走分享接收亦可）"
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("插件与技能导入", "清单预检、启用停用、三次熔断")
        Box(Modifier.padding(horizontal = 16.dp)) {
            GlassCard {
                OmegaTextField(manifest, { manifest = it }, "插件清单 name=/desc=")
                OmegaButton("装载插件") { note = vm.importPlugin(manifest); refresh++ }
                OmegaTextField(skillName, { skillName = it }, "技能名字")
                OmegaTextField(skillText, { skillText = it }, "技能内容（粘贴导入）")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OmegaButton("导入技能") { if (skillName.isNotBlank()) { note = vm.importSkill(skillName, skillText); refresh++ } }
                    OmegaButton("选文件") { picker.launch("text/*") }
                }
                if (note.isNotEmpty()) Text(note, color = OmegaTokens.Mint, fontSize = 13.sp)
            }
        }
        key(refresh) {
            vm.pluginStore.list().forEach { pl ->
                EntryRow(OmegaIconKind.Plugin, pl.name, pl.desc + " · " + if (pl.enabled) "启用中" else "已停用/熔断") {
                    vm.pluginStore.toggle(pl.name); refresh++
                }
            }
            Text("已导入技能：" + vm.skills().joinToString("、").ifBlank { "暂无" }, color = OmegaTokens.Muted, modifier = Modifier.padding(16.dp))
        }
    }
}

@Composable
fun MailScreen(vm: MainViewModel) {
    var host by remember { mutableStateOf(vm.mailHost) }
    var user by remember { mutableStateOf(vm.mailUser) }
    var pass by remember { mutableStateOf("") }
    val note by vm.mailNote.collectAsState()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("邮箱接码", "IMAP 取验证码，授权码只存本机")
        Box(Modifier.padding(horizontal = 16.dp)) {
            GlassCard {
                Text("当前：" + vm.maskedMail(), color = OmegaTokens.Muted, fontSize = 13.sp)
                OmegaTextField(host, { host = it }, "IMAP 服务器，如 imap.163.com")
                OmegaTextField(user, { user = it }, "邮箱")
                OmegaTextField(pass, { pass = it }, "授权码（保存后清空）")
                OmegaButton("保存并取码") { vm.mailHost = host.trim(); vm.mailUser = user.trim(); if (pass.isNotBlank()) vm.setMailPass(pass); pass = ""; vm.fetchMailCode() }
                if (note.isNotEmpty()) Text(note, color = OmegaTokens.Ink, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun NotifyScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val recent by OmegaNotificationListener.recent.collectAsState()
    var reply by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("通知监听", if (OmegaNotificationListener.instance != null) "已开启" else "未开启，去设置打开 Omega 通知")
        Box(Modifier.padding(horizontal = 16.dp)) {
            GlassCard {
                OmegaButton("打开通知使用权设置") { ctx.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
                OmegaTextField(reply, { reply = it }, "回复最近一条可回复通知")
                OmegaButton("发送回复") { note = if (OmegaNotificationListener.replyLatest(reply)) "已回复。" else "没回复成：通知未开或该通知不可回复。" }
                if (note.isNotEmpty()) Text(note, color = OmegaTokens.Mint, fontSize = 13.sp)
            }
        }
        recent.forEach { line ->
            GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) { Text(line, color = OmegaTokens.Ink, fontSize = 13.sp) }
        }
        if (recent.isEmpty()) Text("暂无通知。开启后新通知会出现在这里（脱敏）。", color = OmegaTokens.Muted, modifier = Modifier.padding(16.dp))
    }
}

@Composable
fun GoalScreen(vm: MainViewModel) {
    var title by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("目标", "长期目标，可勾完成")
        Box(Modifier.padding(horizontal = 16.dp)) {
            GlassCard {
                OmegaTextField(title, { title = it }, "新目标")
                OmegaButton("添加目标") { vm.addGoal(title); title = ""; refresh++ }
            }
        }
        key(refresh) {
            vm.goalStore.list().forEach { g ->
                EntryRow(if (g.done) OmegaIconKind.Check else OmegaIconKind.Tasks, g.title, if (g.done) "已完成，点取消" else "进行中，点完成") {
                    vm.goalStore.toggle(g.id); refresh++
                }
            }
        }
    }
}

@Composable
fun DispatchScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var task by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("子智能体派活", "选角色真派活，结果回对话")
        Box(Modifier.padding(horizontal = 16.dp)) { OmegaTextField(task, { task = it }, "要派的活") }
        listOf("日常管家", "编程", "手机操控", "挖洞", "陪聊").forEach { role ->
            EntryRow(OmegaIconKind.SubAgent, role, "派给它") {
                if (task.isNotBlank()) { vm.dispatch(role, task); onGoChat() }
            }
        }
    }
}

@Composable
fun PermissionGuideScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val perm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("权限中心", "按需开启，不乱要")
        EntryRow(OmegaIconKind.Reminder, "通知权限", "定时提醒用") {
            if (Build.VERSION.SDK_INT >= 33) perm.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        EntryRow(OmegaIconKind.ReadScreen, "无障碍手脚", "读屏点击输入用") {
            ctx.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
        EntryRow(OmegaIconKind.Connector, "通知使用权", "通知监听回复用") {
            ctx.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
        }
        EntryRow(OmegaIconKind.Clock, "精确闹钟", "定时准点用") {
            try { ctx.startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:" + ctx.packageName))) } catch (e: Exception) {}
        }
        EntryRow(OmegaIconKind.Voice, "麦克风", "语音输入用") { perm.launch(Manifest.permission.RECORD_AUDIO) }
        GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Text("硬门槛明说：虚拟屏、Alpine 沙箱移植、Shizuku、连接电脑远程，本版未做，不假装。", color = OmegaTokens.Muted, fontSize = 13.sp)
        }
    }
}

fun voiceIntent(): Intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "zh-CN")
    putExtra(RecognizerIntent.EXTRA_PROMPT, "说话")
}
