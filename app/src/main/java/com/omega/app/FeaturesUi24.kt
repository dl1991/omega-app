package com.omega.app

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions
import com.omega.app.features.*
import com.omega.app.hands.OmegaAccessibilityService
import com.omega.app.ui.MainViewModel
import kotlinx.coroutines.launch
import java.io.File

/** 2.4.0 新功能页一：插件宿主、技能生态、连接目录、主动引擎、虚拟屏悬浮、OCR。统一 UiKit。 */

private fun errNote(note: String): Boolean =
    listOf("失败", "拒绝", "打不开", "没找到", "先填", "不能为空", "未开启", "未装").any { note.contains(it) }

@Composable
fun ChipFlow(labels: List<String>, selected: String, onPick: (String) -> Unit) {
    @OptIn(ExperimentalLayoutApi::class)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        labels.forEach { Chip(it, it == selected) { onPick(it) } }
    }
}

@Composable
fun PluginHostScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var manifest by remember { mutableStateOf("{\"name\":\"示例天气\",\"desc\":\"HTTP 工具演示\",\"permissions\":[\"network\"],\"approval\":\"always\",\"tools\":[{\"name\":\"查天气\",\"kind\":\"http\",\"method\":\"GET\",\"url\":\"https://wttr.in/{args}?format=3\",\"approval\":\"always\"}]}") }
    var args by remember { mutableStateOf("北京") }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    var skillName by remember { mutableStateOf("") }
    var skillText by remember { mutableStateOf("") }
    var skillUrl by remember { mutableStateOf("") }
    var openSkill by remember { mutableStateOf<String?>(null) }
    val pluginFile = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) scope.launch {
            val text = runCatching { ctx.contentResolver.openInputStream(uri)?.bufferedReader()?.readText() ?: "" }.getOrDefault("")
            if (text.isNotBlank()) { manifest = text; note = vm.importPlugin(text); refresh++ } else note = "文件读不到内容。"
        }
    }
    val skillFile = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) scope.launch {
            val text = runCatching { ctx.contentResolver.openInputStream(uri)?.bufferedReader()?.readText() ?: "" }.getOrDefault("")
            if (text.isNotBlank()) {
                val sk = vm.skillStore.import(text, skillName); note = "技能已导入：${sk.name}"; refresh++
            } else note = "文件读不到内容。"
        }
    }
    val plugins = remember(refresh) { vm.pluginStore.list() }
    val skills = remember(refresh) { vm.skillStore.list() }
    val localPkgs = remember(refresh) {
        File(vm.sandboxDir(), "plugins").listFiles()?.filter { it.isFile }?.map { it.name } ?: emptyList()
    }

    FeaturePage("插件中心", "统一管理 · 安全运行，装备包预检装载、工具真运行") {
        StatRow(listOf(
            Triple("已安装", "${plugins.size} 个", "含装备包"),
            Triple("运行中", "${plugins.count { it.enabled }} 个", "启停正常"),
            Triple("已熔断", "${plugins.count { !it.enabled && it.failures > 0 }} 个", "风险已隔离")))
        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(DT.Fill, DT.Card, DT.Card)))
            .border(1.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(Modifier.clip(RoundedCornerShape(50)).background(DT.Card.copy(alpha = 0.75f))
                    .padding(horizontal = 9.dp, vertical = 3.dp)) {
                    Text("热门装备包", color = OmegaTokens.Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Text("示例天气装备包", color = OmegaTokens.Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("HTTP 工具演示 · 已装 ${plugins.size} 个 · 运行中 ${plugins.count { it.enabled }} 个 · 熔断 ${plugins.count { !it.enabled && it.failures > 0 }} 个",
                    color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PrimaryButton("预检并装载", Modifier.weight(1f)) {
                        note = vm.importPlugin(manifest); refresh++ }
                    SecondaryButton("选清单文件", Modifier.weight(1f)) { pluginFile.launch("*/*") }
                }
            }
            BunAvatar(64)
        }
        SectionCard("装载插件（装备包）", "JSON 清单或 key=value；工具 kind=http 真请求、script 沙箱真跑、echo 回显", OmegaIconKind.Plugin) {
            OmegaTextField(manifest, { manifest = it }, "插件清单 JSON", minLines = 4)
            ButtonRow("预检并装载", "选清单文件",
                onPrimary = { note = vm.importPlugin(manifest); refresh++ },
                onSecondary = { pluginFile.launch("*/*") })
            Text("本地目录：把清单放进数据家 sandbox/plugins/，下面点装载。含发送/删除/花钱/改权限须带审批标记，否则预检拒绝。",
                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
            if (localPkgs.isNotEmpty()) {
                GroupCard {
                    localPkgs.forEachIndexed { i, name ->
                        if (i > 0) DividerLine()
                        ListRow(OmegaIconKind.Files, name, "本地装备包文件", status = "装载") {
                            val text = File(File(vm.sandboxDir(), "plugins"), name).readText()
                            note = vm.importPlugin(text); refresh++
                        }
                    }
                }
            }
        }
        NoteBar(note, errNote(note))
        val watchdog by vm.watchdog.collectAsState()
        var globalText by remember { mutableStateOf(vm.globalRules.load()) }
        SectionCard("Magpie 看门狗", "探 127.0.0.1:3425 端口，挂了二次确认后拉起重启，间隔随机 47~83 秒防误杀", OmegaIconKind.Agent) {
            Text(watchdog, color = OmegaTokens.Ink, fontSize = 14.sp, lineHeight = 20.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToolChip("启动看门狗", Modifier.weight(1f)) { vm.startWatchdog() }
                ToolChip("立即探活", Modifier.weight(1f)) { vm.probeWatchdogNow() }
                ToolChip("停止", Modifier.weight(1f)) { vm.stopWatchdog() }
            }
            PrimaryButton("插件逐个开启并验证", Modifier.fillMaxWidth()) {
                note = vm.verifyPlugins(); refresh++ }
            Text("缺宿主服务的 dsh-free-search 跳过并明说，不冒充验证通过。",
                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }
        SectionCard("GLOBAL.md 全局规则", "固化规则，任务前自动加载进提示词", OmegaIconKind.Lesson) {
            OmegaTextField(globalText, { globalText = it }, "GLOBAL.md 内容", minLines = 4)
            PrimaryButton("保存全局规则", Modifier.fillMaxWidth()) {
                vm.globalRules.save(globalText); note = "GLOBAL.md 已保存，下个任务前自动加载。" }
        }

        GroupTitle("已装插件（${plugins.size}）· 工具注册表")
        if (plugins.isEmpty()) {
            EmptyState(OmegaIconKind.Plugin, "还没有插件", "装载上面的示例清单，就能在对话里说「插件 示例天气 查天气 北京」真调用。")
        } else {
            OmegaTextField(args, { args = it }, "工具调用参数（{args} 会替换进去）")
            plugins.forEach { pl ->
                val fused = !pl.enabled && pl.failures > 0
                val plTint = listOf(OmegaTokens.Accent, OmegaTokens.Mint, Color(0xFFA87A3F),
                    Color(0xFF6B6257), OmegaTokens.Pink)[pl.name.hashCode().mod(5)]
                SectionCard("", "", null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconBadge(OmegaIconKind.Plugin, if (fused) OmegaTokens.Pink else plTint, 44)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(pl.name, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text((pl.desc.ifBlank { "无说明" }) +
                                " · 权限：" + pl.permissions.joinToString("、").ifBlank { "无" },
                                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                        }
                        StatusPill(when { fused -> "已熔断"; pl.enabled -> "运行中"; else -> "已停用" },
                            pl.enabled)
                        Spacer(Modifier.width(10.dp))
                        OmegaSwitch(pl.enabled, onCheckedChange = { vm.pluginStore.toggle(pl.name); refresh++ })
                    }
                    if (pl.failures > 0) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("连续失败 ${pl.failures} 次" + if (fused) " · 已熔断隔离，打开开关复位" else "",
                                color = OmegaTokens.Pink, fontSize = 11.sp, modifier = Modifier.weight(1f))
                            Text("${pl.failures} / 3", color = OmegaTokens.Muted, fontSize = 11.sp)
                        }
                        ProgressBar((pl.failures / 3f).coerceIn(0f, 1f), color = OmegaTokens.Pink)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ToolChip("审批：" + pl.approval.label, Modifier.weight(1f)) {
                            val next = when (pl.approval) {
                                ApprovalTier.ASK -> ApprovalTier.ALWAYS
                                ApprovalTier.ALWAYS -> ApprovalTier.DENY
                                ApprovalTier.DENY -> ApprovalTier.ASK }
                            vm.pluginStore.setApproval(pl.name, next); note = "审批档已改：${next.label}（点按轮换）"; refresh++ }
                        ToolChip("卸载", Modifier.weight(1f)) {
                            vm.pluginStore.remove(pl.name); note = "已卸载插件：${pl.name}"; refresh++ }
                    }
                    if (pl.tools.isEmpty()) Text("未声明工具：清单加 tools 后重新装载。",
                        color = OmegaTokens.Muted, fontSize = 13.sp)
                    pl.tools.forEach { tool ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(tool.name + "（${tool.kind}）", color = OmegaTokens.Ink,
                                    fontSize = 14.sp, fontWeight = FontWeight.Medium)
                                Text((tool.url.ifBlank { tool.script }).take(90) + " · 工具档 " + tool.approval.label,
                                    color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 16.sp)
                            }
                            StatusPill(if (pl.enabled) "可调用" else "已停用", pl.enabled)
                        }
                        PrimaryButton("调用「${tool.name}」", Modifier.fillMaxWidth()) {
                            vm.callPluginTool(pl.name, tool.name, args); onGoChat() }
                    }
                }
            }
            val logs = remember(refresh) { vm.pluginLog.lines(limit = 20) }
            GroupTitle("插件日志")
            if (logs.isEmpty()) EmptyState(OmegaIconKind.Lesson, "暂无日志", "调用一次工具，这里就有成功失败记录。")
            else GroupCard {
                logs.forEachIndexed { i, l ->
                    if (i > 0) DividerLine()
                    ListRow(OmegaIconKind.Lesson, l.substringAfter('|'), "", showChevron = false)
                }
            }
        }

        SectionCard("导入技能 SKILL.md", "粘贴、选文件、填网址三种；启用后自动注入对话提示词", OmegaIconKind.Skill) {
            OmegaTextField(skillName, { skillName = it }, "技能名字（可空，从 SKILL.md 标题取）")
            OmegaTextField(skillText, { skillText = it }, "粘贴 SKILL.md 内容", minLines = 4)
            ButtonRow("导入技能", "选文件",
                onPrimary = {
                    if (skillText.isBlank()) note = "先填技能内容，再导入。"
                    else { val sk = vm.skillStore.import(skillText, skillName)
                        note = "技能已导入：${sk.name}"; skillText = ""; refresh++ } },
                onSecondary = { skillFile.launch("*/*") })
            OmegaTextField(skillUrl, { skillUrl = it }, "技能网址（https://…/SKILL.md）")
            SecondaryButton("从网址导入", Modifier.fillMaxWidth()) {
                if (skillUrl.isBlank()) note = "先填技能网址。"
                else scope.launch {
                    note = "正在抓取技能…"
                    val text = NetTools.fetchText(skillUrl.trim())
                    note = if (text.isBlank()) "网址抓取失败，检查链接。"
                    else { val sk = vm.skillStore.import(text, skillName); refresh++; "技能已导入：${sk.name}" }
                }
            }
        }
        GroupTitle("技能列表（${skills.size}）")
        if (skills.isEmpty()) EmptyState(OmegaIconKind.Skill, "还没有技能", "导入一个 SKILL.md，启用后对话自动带上。")
        else skills.forEach { sk ->
            SectionCard("", "", null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconBadge(OmegaIconKind.Skill,
                        if (sk.enabled) OmegaTokens.Mint else OmegaTokens.Muted, 44)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(sk.name, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text(sk.desc.ifBlank { "无描述" }, color = OmegaTokens.Muted,
                            fontSize = 12.sp, lineHeight = 17.sp)
                    }
                    StatusPill(if (sk.enabled) "已启用" else "已停用", sk.enabled)
                    Spacer(Modifier.width(10.dp))
                    OmegaSwitch(sk.enabled, onCheckedChange = {
                        vm.skillStore.setEnabled(sk.fileName, it); refresh++ })
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ToolChip(if (openSkill == sk.fileName) "收起详情" else "看详情", Modifier.weight(1f)) {
                        openSkill = if (openSkill == sk.fileName) null else sk.fileName }
                    ToolChip("删除", Modifier.weight(1f)) { vm.skillStore.remove(sk.fileName); refresh++ }
                }
                if (openSkill == sk.fileName)
                    Text(sk.content.take(3000), color = OmegaTokens.Ink, fontSize = 13.sp,
                        fontFamily = FontFamily.Monospace, lineHeight = 18.sp)
                PrimaryButton("在对话调用这个技能", Modifier.fillMaxWidth()) {
                    vm.send("技能 ${sk.name}"); onGoChat() }
            }
        }
    }
}

@Composable
fun ToolChip(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(modifier.heightIn(min = 40.dp).clip(RoundedCornerShape(12.dp))
        .background(OmegaTokens.Glass).border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(12.dp))
        .clickable { onClick() }.padding(horizontal = 8.dp, vertical = 9.dp)
        .semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
        Text(label, color = OmegaTokens.Ink, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun ConnectDirectoryScreen(vm: MainViewModel, onGoSection: (String) -> Unit = {}) {
    var note by remember { mutableStateOf("") }
    var keyInput by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    val states = remember(refresh) { vm.connectionStore.all() }
    fun webLogin(name: String, url: String) {
        vm.pendingBrowserUrl = url; vm.pendingBrowserName = name
        vm.connectionStore.set(name, "网页登录中")
        note = "打开内置浏览器登录 $name，登录后点自动抓码。"
        onGoSection("浏览器")
    }
    FeaturePage("连接", "真连接只有四种：网页登录自动取码、邮箱接码、API Key、手脚操控") {
        StatRow(listOf(
            Triple("已登记连接", "${states.size} 个", "真连接才算"),
            Triple("邮箱接码", if (vm.mailUser.isNotBlank()) "已配置" else "未配置", "IMAP 取码"),
            Triple("网页登录", "5 个", "自动抓码")))
        NoteBar(note, errNote(note))
        GroupTitle("网页登录自动取码")
        GroupCard {
            listOf(
                Triple("GitHub", "登录后自动抓令牌", "https://github.com/login"),
                Triple("飞书", "网页登录保存登录态", "https://www.feishu.cn"),
                Triple("钉钉", "网页登录保存登录态", "https://www.dingtalk.com"),
                Triple("Notion", "网页登录保存登录态", "https://www.notion.so"),
                Triple("Cloudflare", "登录后抓 API 令牌", "https://dash.cloudflare.com/login"),
            ).forEachIndexed { i, (name, sub, url) ->
                if (i > 0) DividerLine()
                ListRow(OmegaIconKind.Web, name, sub, status = states[name]?.status ?: "去登录",
                    statusOk = states[name] != null) { webLogin(name, url) }
            }
        }
        GroupTitle("邮箱接码")
        GroupCard {
            ListRow(OmegaIconKind.Connector, "邮箱 IMAP 取码", "163 / QQ / Gmail 授权码取验证码",
                status = if (vm.mailUser.isNotBlank()) "已配置" else "去配置",
                statusOk = vm.mailUser.isNotBlank()) { onGoSection("邮箱接码") }
        }
        GroupTitle("API Key")
        SectionCard("填 Key 真保存", "模型供应商 Key 在模型页填，这里登记其他服务 Key 脱敏保存", OmegaIconKind.Model) {
            OmegaTextField(keyInput, { keyInput = it }, "粘贴 API Key")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToolChip("保存 Key", Modifier.weight(1f)) {
                    if (keyInput.isBlank()) note = "先填 Key。"
                    else { vm.connectionStore.set("apikey", "已保存 Key", keyInput); keyInput = ""; note = "Key 已脱敏保存。"; refresh++ }
                }
                ToolChip("去模型页填", Modifier.weight(1f)) { onGoSection("模型与供应商") }
            }
        }
        GroupTitle("手脚操控（无官方接口，明说）")
        GroupCard {
            listOf("微信", "QQ", "支付宝", "淘宝", "京东").forEachIndexed { i, name ->
                if (i > 0) DividerLine()
                ListRow(OmegaIconKind.ReadScreen, name, "无个人官方接口，打开应用加手脚操控",
                    status = "打开应用") {
                    val item = ServiceCatalog.items.firstOrNull { it.name == name }
                    note = if (item != null) vm.openService(item) else "未找到 $name"
                    refresh++
                }
            }
        }
        Text("假探针已删。没有真连接流程的服务不在这里充数。",
            color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp))
    }
}

@Composable
fun ProactiveScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    var cfg by remember { mutableStateOf(vm.proactiveStore.config()) }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    fun save(c: ProactiveConfig) { cfg = c; vm.proactiveStore.save(c) }
    val batteryOk = remember(refresh) {
        val pm = ctx.getSystemService(PowerManager::class.java)
        pm?.isIgnoringBatteryOptimizations(ctx.packageName) == true
    }
    FeaturePage("主动引擎与保活", "定时、通知、目标、晨间小报信号；免打扰时段不打扰；前台服务保活") {
        StatRow(listOf(
            Triple("主动引擎", if (cfg.enabled) "已开启" else "已关闭", "每 10 分钟查信号"),
            Triple("免打扰", "${cfg.dndStart}–${cfg.dndEnd} 点", "时段内不打扰"),
            Triple("电池优化", if (batteryOk) "已忽略" else "未忽略", "保活更稳")))
        SectionCard("主动引擎", "开关开着，前台服务每 10 分钟查一次信号", OmegaIconKind.Briefing) {
            GroupCard {
                ListRow(OmegaIconKind.Briefing, "主动引擎", "晨间小报、目标、定时临近主动通知",
                    status = if (cfg.enabled) "已开启" else "已关闭", statusOk = cfg.enabled) {
                    val c = cfg.copy(enabled = !cfg.enabled); save(c)
                    if (c.enabled) { OmegaForegroundService.start(ctx); note = "主动引擎已开，保活服务启动。" }
                    else { OmegaForegroundService.stop(ctx); note = "主动引擎已关，保活服务停止。" }
                    refresh++ }
                DividerLine()
                ListRow(OmegaIconKind.Clock, "免打扰时段", "${cfg.dndStart} 点到 ${cfg.dndEnd} 点不发主动通知",
                    status = "点按调开始", showChevron = false) {
                    save(cfg.copy(dndStart = (cfg.dndStart + 1) % 24)); refresh++ }
                DividerLine()
                ListRow(OmegaIconKind.Clock, "免打扰结束", "${cfg.dndEnd} 点恢复",
                    status = "点按调结束", showChevron = false) {
                    save(cfg.copy(dndEnd = (cfg.dndEnd + 1) % 24)); refresh++ }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("主动引擎开关", color = OmegaTokens.Ink, fontSize = 14.sp,
                    fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                OmegaSwitch(cfg.enabled, onCheckedChange = { on ->
                    val c = cfg.copy(enabled = on); save(c)
                    if (on) { OmegaForegroundService.start(ctx); note = "主动引擎已开，保活服务启动。" }
                    else { OmegaForegroundService.stop(ctx); note = "主动引擎已关，保活服务停止。" }
                    refresh++ })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToolChip("晨间小报 " + if (cfg.morningBrief) "开" else "关", Modifier.weight(1f)) {
                    save(cfg.copy(morningBrief = !cfg.morningBrief)) }
                ToolChip("目标信号 " + if (cfg.onGoal) "开" else "关", Modifier.weight(1f)) {
                    save(cfg.copy(onGoal = !cfg.onGoal)) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToolChip("定时信号 " + if (cfg.onSchedule) "开" else "关", Modifier.weight(1f)) {
                    save(cfg.copy(onSchedule = !cfg.onSchedule)) }
                ToolChip("通知信号 " + if (cfg.onNotify) "开" else "关", Modifier.weight(1f)) {
                    save(cfg.copy(onNotify = !cfg.onNotify)) }
            }
            ButtonRow("立即测试通知", "刷新状态",
                onPrimary = { OmegaNotify.notify(ctx, "Omega 主动测试", "主动引擎通道通了。")
                    vm.proactiveStore.log("手动测试通知"); note = "测试通知已发，看通知栏。"; refresh++ },
                onSecondary = { refresh++ })
            NoteBar(note)
        }
        SectionCard("保活与自启", "开机自动恢复定时与主动引擎（开关开着时）", OmegaIconKind.Approval) {
            GroupCard {
                ListRow(OmegaIconKind.Approval, "忽略电池优化", "不被系统杀后台，保活更稳",
                    status = if (batteryOk) "已忽略" else "去设置", statusOk = batteryOk) {
                    try { ctx.startActivity(Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                        Uri.parse("package:" + ctx.packageName))) }
                    catch (e: Exception) { note = "打不开设置：${e.message}" } }
                DividerLine()
                ListRow(OmegaIconKind.Reminder, "开机恢复", "定时闹钟加主动引擎，开机广播自动恢复",
                    status = "已接入", showChevron = false)
            }
            Text("国产系统还可能要在系统设置里给 Omega 开自启动和后台运行，应用内改不了那一层。",
                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }
        val logs = remember(refresh) { vm.proactiveStore.logs() }
        GroupTitle("主动行为记录（${logs.size}）")
        if (logs.isEmpty()) EmptyState(OmegaIconKind.Briefing, "暂无记录", "主动通知发过后，这里留痕。")
        else GroupCard {
            logs.forEachIndexed { i, l ->
                if (i > 0) DividerLine()
                ListRow(OmegaIconKind.Briefing, l.substringAfter('|'), "", showChevron = false)
            }
        }
    }
}

@Composable
fun VirtualFloatScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    val ctx = LocalContext.current
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    val overlayOk = remember(refresh) { Settings.canDrawOverlays(ctx) }
    val accessOk = remember(refresh) { OmegaAccessibilityService.instance != null }
    val shizukuInstalled = remember(refresh) {
        runCatching { ctx.packageManager.getPackageInfo("moe.shizuku.privileged.api", 0); true }.getOrDefault(false) }
    val displays = remember(refresh) {
        runCatching { ctx.getSystemService(android.hardware.display.DisplayManager::class.java)
            ?.displays?.size ?: 1 }.getOrDefault(1) }
    val prefs = remember { ctx.getSharedPreferences("omega", Context.MODE_PRIVATE) }
    var autoShrink by remember { mutableStateOf(prefs.getBoolean("auto_shrink", false)) }
    FeaturePage("虚拟屏与悬浮窗", "三态已落地：过程卡、展开画面、顶部胶囊；真虚拟屏未接通，硬门槛明说") {
        StatRow(listOf(
            Triple("无障碍", if (accessOk) "已开启" else "未开启", "操控主路径"),
            Triple("悬浮窗", if (overlayOk) "已开启" else "未开启", "顶部胶囊"),
            Triple("显示器", "$displays 个", "系统实查")))
        SectionCard("能力自检", "实查状态，改完回来刷新", OmegaIconKind.Device) {
            GroupCard {
                ListRow(OmegaIconKind.ReadScreen, "无障碍手脚", "读屏、点击、输入、截图的主路径",
                    status = if (accessOk) "已开启" else "去开启", statusOk = accessOk) {
                    ctx.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
                DividerLine()
                ListRow(OmegaIconKind.Device, "悬浮窗权限", "顶部流云体胶囊（悬浮模拟）需要",
                    status = if (overlayOk) "已开启" else "去开启", statusOk = overlayOk) {
                    try { ctx.startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + ctx.packageName))) }
                    catch (e: Exception) { note = "打不开设置：${e.message}" } }
                DividerLine()
                ListRow(OmegaIconKind.Approval, "Shizuku", if (shizukuInstalled)
                    "已装，去 Shizuku 里启动并授权；本版只检测引导，未接其 API 操控" else "未装，装后可走提权路线",
                    status = if (shizukuInstalled) "已装" else "未装", statusOk = shizukuInstalled) {
                    note = vm.openService(ServiceCatalog.items.first { it.id == "shizuku" }) }
                DividerLine()
                ListRow(OmegaIconKind.Device, "当前显示器", "系统报告 $displays 个显示器",
                    status = "$displays 个", showChevron = false)
            }
            SecondaryButton("刷新自检", Modifier.fillMaxWidth()) { refresh++ }
            NoteBar(note, errNote(note))
        }
        SectionCard("流云体胶囊（悬浮模拟）",
            "顶部胶囊显示当前 App 和步数，点按回过程卡，长按暂停、展开、停止、回对话；可拖动，位置会记住",
            OmegaIconKind.Agent) {
            ButtonRow("开启悬浮胶囊", "关闭悬浮胶囊",
                onPrimary = {
                    if (!overlayOk) note = "悬浮窗权限未开启，先点上面去开启。"
                    else { FloatingBallService.start(ctx); note = "悬浮胶囊已开，退到桌面能看到顶部胶囊。"; refresh++ } },
                onSecondary = { FloatingBallService.stop(ctx); note = "悬浮胶囊已关。"; refresh++ })
            Text("这是悬浮窗在顶部模拟灵动岛和流云体的形态，不是真流体云：真流体云要 OPPO 白名单和推送服务，普通应用拿不到入口，胶囊不进系统流体云队列。真机上和系统胶囊共存效果未验，重叠时把胶囊拖开，位置会记住。",
                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }
        SectionCard("虚拟屏三态", "过程卡、展开、胶囊看的是同一份状态", OmegaIconKind.Device) {
            Text("手机操控任务一开始，对话里出现过程卡，卡里有预览帧和纯文字三件：当前 App、当前步、验证结果。点预览或展开画面进大画面，观看中点画面任意处接管，交还后 Omega 先确认页面再继续。点收缩到胶囊，卡收成顶部胶囊，任务继续跑，点胶囊回过程卡看最新帧。敏感页面（付款、密码、验证码）自动遮黑画面并暂停，等你点确认继续。",
                color = OmegaTokens.Muted, fontSize = 13.sp, lineHeight = 19.sp)
            Text("阶段一画面来源明说：真虚拟屏还没接通（Shizuku 只检测未接 API），现在预览帧是无障碍截的主屏画面，卡上标主屏预览，不冒充虚拟屏。Shizuku 接通后换虚拟屏帧流，三态不变。",
                color = OmegaTokens.Muted, fontSize = 13.sp, lineHeight = 19.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("30 秒无操作自动收缩到胶囊", color = OmegaTokens.Ink, fontSize = 14.sp,
                    fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                OmegaSwitch(autoShrink, onCheckedChange = { on ->
                    autoShrink = on
                    prefs.edit().putBoolean("auto_shrink", on).apply()
                    note = if (on) "自动收缩已开：过程卡 30 秒无操作收成胶囊。"
                        else "自动收缩已关：不点收缩，过程卡一直留着。"
                })
            }
            Text("默认关：靠读屏时卡被自动收走等于状态被藏起来，你不开就不自动收。",
                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }
        SectionCard("操控路径", "", OmegaIconKind.ReadScreen) {
            GroupCard {
                ListRow(OmegaIconKind.ReadScreen, "读屏", "读当前屏幕文字") { vm.send("读屏"); onGoChat() }
                DividerLine()
                ListRow(OmegaIconKind.Device, "截图存沙箱", "无障碍截图，存数据家 sandbox") {
                    note = if (OmegaAccessibilityService.instance?.screenshotToSandbox() == true)
                        "截图已存数据家 sandbox，文件页能看到。" else "截图失败：手脚未开启或系统不支持。" }
            }
        }
        SectionCard("硬门槛明说", "", OmegaIconKind.Approval) {
            Text("真虚拟屏（把别的 App 放进后台虚拟屏运行）普通应用做不到：安卓只给系统签名应用和已授权的伴侣角色。Shizuku 能补一部分提权操控，但要装 Shizuku 并配对授权，本版只做检测与引导，未接 Shizuku API，所以真虚拟屏未接通、不宣称已实现。已落地的是三态壳：过程卡嵌预览可点展开、收缩到顶部胶囊（悬浮模拟，非真流云体），阶段一预览是主屏截图帧并如实标注。当前操控主路径是无障碍，这条是真的。",
                color = OmegaTokens.Muted, fontSize = 13.sp, lineHeight = 20.sp)
        }
    }
}

@Composable
fun OcrScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    val ctx = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var result by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    fun recognize(bitmap: Bitmap?) {
        if (bitmap == null) { note = "没拿到图片。"; return }
        busy = true; note = "正在离线识别（ML Kit 中文）…"
        val recognizer = TextRecognition.getClient(ChineseTextRecognizerOptions.Builder().build())
        recognizer.process(InputImage.fromBitmap(bitmap, 0))
            .addOnSuccessListener { text ->
                busy = false; result = text.text
                note = if (result.isBlank()) "没识别出文字，换一张清晰的图。" else "识别完成，共 ${result.length} 字。"
            }
            .addOnFailureListener { e -> busy = false; note = "识别失败：${e.message}" }
    }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            val bmp = runCatching {
                ctx.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it) } }.getOrNull()
            recognize(bmp)
        }
    }
    val camera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bmp -> recognize(bmp) }
    FeaturePage("OCR 文字识别", "选图或拍照，ML Kit 离线中文识别，不联网") {
        StatRow(listOf(
            Triple("识别方式", "离线", "ML Kit 中文"),
            Triple("结果", if (result.isBlank()) "—" else "${result.length} 字", "可复制整理"),
            Triple("联网", "不需要", "本机识别")))
        SectionCard("选图片", "截图、照片、文件里的字都能认", OmegaIconKind.ReadScreen) {
            ButtonRow("从相册选图", "拍照识别",
                onPrimary = { pick.launch("image/*") },
                onSecondary = { camera.launch(null) })
            if (busy) LoadingRow(note) else NoteBar(note, errNote(note))
        }
        if (result.isNotBlank()) {
            SectionCard("识别结果", "", OmegaIconKind.Lesson) {
                Text(result, color = OmegaTokens.Ink, fontSize = 15.sp, lineHeight = 22.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ToolChip("复制结果", Modifier.weight(1f)) {
                        clipboard.setText(AnnotatedString(result)); note = "已复制。" }
                    ToolChip("发进对话", Modifier.weight(1f)) {
                        vm.injectChat("OCR 结果：\n$result"); onGoChat() }
                }
                PrimaryButton("让模型整理这段文字", Modifier.fillMaxWidth()) {
                    vm.send("整理这段 OCR 文字，纠错并分段：\n$result"); onGoChat() }
            }
        } else {
            EmptyState(OmegaIconKind.ReadScreen, "还没有识别结果", "选一张带字的图，识别结果出现在这里，可复制或发进对话。")
        }
    }
}
