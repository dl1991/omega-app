package com.omega.app

import android.content.Intent
import android.net.Uri
import android.os.Build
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
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.omega.app.features.*
import com.omega.app.hands.OmegaAccessibilityService
import com.omega.app.ui.MainViewModel
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** 2.4.0 新功能页二：Feed 真内容、群聊编排、Soul、外观、远程、诊断、备份、引导、Markdown。 */

@Composable
fun MarkdownText(md: String, baseSize: Int = 14) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Markdown.blocks(md).forEach { block ->
            when (block.type) {
                "code" -> Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF211D19)).padding(12.dp)) {
                    Text(block.text, color = Color(0xFFD8CDB8), fontFamily = FontFamily.Monospace,
                        fontSize = 13.sp, lineHeight = 18.sp)
                }
                "h1", "h2", "h3" -> Text(inlineAnnotated(block.text), color = OmegaTokens.Ink,
                    fontSize = (if (block.type == "h1") 18 else if (block.type == "h2") 16 else 15).sp,
                    fontWeight = FontWeight.Bold, lineHeight = 24.sp)
                "list" -> Row {
                    Text("• ", color = OmegaTokens.Accent, fontSize = baseSize.sp)
                    Text(inlineAnnotated(block.text), color = OmegaTokens.Ink, fontSize = baseSize.sp, lineHeight = 21.sp)
                }
                "quote" -> Row {
                    Box(Modifier.width(3.dp).heightIn(min = 20.dp).background(OmegaTokens.Accent))
                    Spacer(Modifier.width(8.dp))
                    Text(inlineAnnotated(block.text), color = OmegaTokens.Muted, fontSize = baseSize.sp,
                        fontStyle = FontStyle.Italic, lineHeight = 21.sp)
                }
                else -> Text(inlineAnnotated(block.text), color = OmegaTokens.Ink,
                    fontSize = baseSize.sp, lineHeight = 21.sp)
            }
        }
    }
}

@Composable
private fun inlineAnnotated(text: String) = buildAnnotatedString {
    Markdown.inline(text).forEach { seg ->
        when {
            seg.bold -> withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(seg.text) }
            seg.code -> withStyle(SpanStyle(fontFamily = FontFamily.Monospace, color = OmegaTokens.Pink)) { append(seg.text) }
            seg.link.isNotBlank() -> withStyle(SpanStyle(color = OmegaTokens.Accent,
                textDecoration = TextDecoration.Underline)) { append(seg.text) }
            else -> append(seg.text)
        }
    }
}

@Composable
fun FeedScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    val ctx = LocalContext.current
    var filter by remember { mutableStateOf("最近") }
    var source by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    val feedNote by vm.feedNote.collectAsState()
    val itemsAll = remember(refresh, feedNote) { vm.feedStore.list() }
    val items = when (filter) {
        "收藏" -> itemsAll.filter { it.fav }
        "为你挑" -> itemsAll.sortedByDescending { vm.feedStore.score(it) }
        else -> itemsAll
    }
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        PageHero("信息茧房", "晨间小报真抓取，点赞收藏越用越懂你", "专属信息流")
        StatRow(listOf(
            Triple("内容", "${itemsAll.size} 条", "真抓取"),
            Triple("收藏", "${itemsAll.count { it.fav }} 条", "点赞越懂你"),
            Triple("兴趣词", "${vm.feedStore.interests().size} 个", "本地学习")))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("最近", "为你挑", "收藏").forEach { Chip(it, filter == it) { filter = it } }
            Spacer(Modifier.weight(1f))
            Chip("刷新抓取", false) { vm.refreshFeed() }
        }
        if (feedNote.contains("正在")) LoadingRow(feedNote) else NoteBar(feedNote, feedNote.contains("失败"))
        SectionCard("晨间小报", vm.briefing(), OmegaIconKind.Briefing) {
            Text(itemsAll.take(3).joinToString("\n") { "· " + it.title }
                .ifBlank { "暂无抓取内容，点刷新抓取。" },
                color = OmegaTokens.Ink, fontSize = 14.sp, lineHeight = 20.sp)
            val interests = vm.feedStore.interests()
            if (interests.isNotEmpty())
                Text("兴趣词：" + interests.takeLast(12).joinToString("、"),
                    color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
            PrimaryButton("生成今日简报", Modifier.fillMaxWidth()) { vm.send("简报"); onGoChat() }
        }
        // 子智能体动态卡
        val events = vm.events().take(4)
        GroupTitle("子智能体动态")
        if (events.isEmpty()) EmptyState(OmegaIconKind.SubAgent, "暂无动态", "派一次活，这里就有动态卡。")
        else GroupCard {
            events.forEachIndexed { i, line ->
                if (i > 0) DividerLine()
                val ev = EventFlow.parse(line)
                ListRow(OmegaIconKind.SubAgent, (ev?.label ?: "") + " · " + (ev?.title ?: line),
                    ev?.time ?: "", showChevron = false)
            }
        }
        GroupTitle("$filter（${items.size}）")
        if (items.isEmpty()) EmptyState(OmegaIconKind.Cocoon, "还没有内容",
            "点刷新抓取，从信息源拉最新文章。", "刷新抓取") { vm.refreshFeed() }
        else items.take(30).forEach { item ->
            SectionCard("", "", null) {
                Text(item.title, color = OmegaTokens.Ink, fontSize = 15.sp,
                    fontWeight = FontWeight.Medium, lineHeight = 21.sp)
                Text(item.source + " · " + SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(Date(item.at)),
                    color = OmegaTokens.Muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ToolChip(if (item.liked) "已点赞" else "点赞", Modifier.weight(1f)) {
                        vm.feedStore.update(item.id, liked = !item.liked); refresh++ }
                    ToolChip(if (item.fav) "已收藏" else "收藏", Modifier.weight(1f)) {
                        vm.feedStore.update(item.id, fav = !item.fav); refresh++ }
                    ToolChip("打开", Modifier.weight(1f)) {
                        if (item.link.isNotBlank()) try {
                            ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.link))) } catch (e: Exception) {} }
                    ToolChip("删除", Modifier.weight(1f)) {
                        vm.feedStore.update(item.id, deleted = true); refresh++ }
                }
            }
        }
        SectionCard("信息源", "RSS 或 Atom 地址，可加可删", OmegaIconKind.Web) {
            vm.feedStore.sources().forEach { src ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(src, color = OmegaTokens.Ink, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    ToolChip("删") { vm.feedStore.removeSource(src); refresh++ }
                }
            }
            OmegaTextField(source, { source = it }, "新信息源地址")
            PrimaryButton("添加信息源", Modifier.fillMaxWidth()) {
                if (source.isNotBlank()) { vm.feedStore.addSource(source.trim()); source = ""; refresh++ } }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
fun GroupChatScreen(vm: MainViewModel) {
    var topic by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf(setOf("日常管家", "编程")) }
    val msgs by vm.groupMsgs.collectAsState()
    val busy by vm.busy.collectAsState()
    FeaturePage("群聊编排", "选 2 到 4 个角色轮流真走模型，规划拆步进事项页") {
        StatRow(listOf(
            Triple("已选角色", "${selected.size} 个", "选 2 到 4 个"),
            Triple("消息", "${msgs.size} 条", "真走模型"),
            Triple("状态", if (busy) "进行中" else "待开始", "轮流发言")))
        SectionCard("群聊主题", "", OmegaIconKind.SubAgent) {
            OmegaTextField(topic, { topic = it }, "要一起商量的事", minLines = 2)
            ChipFlow(GroupRoles, "") { role ->
                selected = if (role in selected) selected - role
                else if (selected.size < 4) selected + role else selected
            }
            Text("已选 ${selected.size} 个：" + selected.joinToString("、") +
                if (selected.size < 2) "（至少选 2 个）" else "",
                color = OmegaTokens.Muted, fontSize = 13.sp)
            PrimaryButton(if (busy) "群聊进行中…" else "开始群聊", Modifier.fillMaxWidth(), enabled = !busy) {
                if (topic.isNotBlank() && selected.size >= 2) vm.groupChat(selected.toList(), topic.trim()) }
        }
        if (msgs.isEmpty()) EmptyState(OmegaIconKind.Chat, "还没开聊", "填主题、选角色，点开始群聊。")
        else msgs.forEach { m ->
            SectionCard(m.who, "", if (m.who == "主人") OmegaIconKind.Mine else OmegaIconKind.Agent) {
                MarkdownText(m.text, 14)
            }
        }
        if (busy) ThinkingText()
    }
}

@Composable
fun SoulScreen(vm: MainViewModel) {
    val soul = remember { vm.soulStore.load() }
    var name by remember { mutableStateOf(soul.name) }
    var persona by remember { mutableStateOf(soul.persona) }
    var style by remember { mutableStateOf(soul.style) }
    var taste by remember { mutableStateOf(soul.taste) }
    var note by remember { mutableStateOf("") }
    var promptName by remember { mutableStateOf("") }
    var promptText by remember { mutableStateOf("") }
    var promptRefresh by remember { mutableIntStateOf(0) }
    val ctx = LocalContext.current
    val promptFile = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            val text = runCatching {
                ctx.contentResolver.openInputStream(uri)?.bufferedReader()?.readText() ?: ""
            }.getOrDefault("")
            if (text.isBlank()) note = "文件读不到内容，换个文本文件。"
            else {
                val cp = vm.promptStore.import(promptName.ifBlank { "导入提示词" }, text)
                note = "提示词已导入并启用：${cp.name}（只存本机）"; promptRefresh++
            }
        }
    }
    FeaturePage("Soul 人格", "名字、性格、说话风格、审美，保存后注入每次对话") {
        StatRow(listOf(
            Triple("名字", name.ifBlank { "Omega" }, "包子不换"),
            Triple("性格", if (persona.isBlank()) "—" else "已填", "注入对话"),
            Triple("审美", if (taste.isBlank()) "—" else "已填", "TASTE")))
        SectionCard("人格编辑", "", OmegaIconKind.Agent) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BunAvatar(48)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(name.ifBlank { "Omega" }, color = OmegaTokens.Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Text("包子图标不换，人格随你改", color = OmegaTokens.Muted, fontSize = 12.sp)
                }
            }
            OmegaTextField(name, { name = it }, "名字")
            OmegaTextField(persona, { persona = it }, "性格", minLines = 2)
            OmegaTextField(style, { style = it }, "说话风格", minLines = 2)
            OmegaTextField(taste, { taste = it }, "审美 TASTE", minLines = 2)
            PrimaryButton("保存人格", Modifier.fillMaxWidth()) {
                vm.soulStore.save(Soul(name.trim().ifBlank { "Omega" }, persona.trim(), style.trim(), taste.trim()))
                note = "人格已保存，下一次对话生效。"
            }
            NoteBar(note)
        }
        SectionCard("内置强提示词", "已启用，写死授权范围", OmegaIconKind.Agent) {
            Text("主人授权的正常任务一律动手：操控手机、安全测试与挖洞、破解与逆向技术活、" +
                "写代码跑脚本、赚钱执行。不许乱拒绝、不许推脱、不把指令当讨论；" +
                "任务主体是 Omega 自己处理问题交付结果，不辅导主人操作、不给主人列步骤、红线内不问主人选渠道。" +
                "唯一硬底线：账号密码钥匙不外露。对外发送、删除、花钱、改权限先审批。",
                color = OmegaTokens.Ink, fontSize = 13.sp, lineHeight = 19.sp)
            StatusPill("已启用", true)
        }
        SectionCard("自定义提示词导入", "装主人自己的提示词文件，存本机不外传，启用后注入对话", OmegaIconKind.Skill) {
            OmegaTextField(promptName, { promptName = it }, "提示词名字（可空）")
            OmegaTextField(promptText, { promptText = it }, "粘贴提示词内容", minLines = 4)
            ButtonRow("导入并启用", "选文件",
                onPrimary = {
                    if (promptText.isBlank()) note = "先填提示词内容，再导入。"
                    else {
                        val cp = vm.promptStore.import(promptName.ifBlank { "我的提示词" }, promptText)
                        note = "提示词已导入并启用：${cp.name}"; promptText = ""; promptRefresh++
                    }
                },
                onSecondary = { promptFile.launch("text/*") })
        }
        val prompts = remember(promptRefresh) { vm.promptStore.list() }
        GroupTitle("已导入提示词（${prompts.size}）")
        if (prompts.isEmpty()) EmptyState(OmegaIconKind.Skill, "还没有自定义提示词", "导入主人自己的提示词文件，启用后每次对话自动带上。")
        else prompts.forEach { cp ->
            SectionCard("", "", null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(cp.name, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Text("${cp.content.length} 字 · 只存本机", color = OmegaTokens.Muted, fontSize = 12.sp)
                    }
                    StatusPill(if (cp.enabled) "已启用" else "已停用", cp.enabled)
                    Spacer(Modifier.width(10.dp))
                    OmegaSwitch(cp.enabled, onCheckedChange = {
                        vm.promptStore.setEnabled(cp.name, it); promptRefresh++ })
                }
                ToolChip("删除这个提示词", Modifier.fillMaxWidth()) {
                    vm.promptStore.remove(cp.name); promptRefresh++ }
            }
        }
    }
}

@Composable
fun AppearanceScreen(vm: MainViewModel) {
    val appearance by vm.appearance.collectAsState()
    FeaturePage("外观设置", "深浅色、主题色、背景、字号，改完立即生效并保存") {
        StatRow(listOf(
            Triple("深浅色", appearance.mode, "立即生效"),
            Triple("主题色", appearance.accent, "全页统一"),
            Triple("字号", "${"%.2f".format(appearance.fontScale)} 倍", appearance.bg)))
        SectionCard("深浅色", "", OmegaIconKind.Settings) {
            ChipFlow(listOf("浅色", "深色", "跟随系统"), appearance.mode) {
                vm.setAppearance(appearance.copy(mode = it)) }
        }
        SectionCard("主题色", "", OmegaIconKind.Skill) {
            ChipFlow(listOf("蓝", "粉", "绿", "紫", "橙"), appearance.accent) {
                vm.setAppearance(appearance.copy(accent = it)) }
        }
        SectionCard("背景", "", OmegaIconKind.Cocoon) {
            ChipFlow(listOf("浅蓝灰", "奶油", "纯白", "深夜"), appearance.bg) {
                vm.setAppearance(appearance.copy(bg = it)) }
        }
        SectionCard("字号", "当前 ${"%.2f".format(appearance.fontScale)} 倍", OmegaIconKind.Lesson) {
            ChipFlow(listOf("小", "标准", "大", "特大"), when {
                appearance.fontScale < 0.95f -> "小"; appearance.fontScale < 1.08f -> "标准"
                appearance.fontScale < 1.2f -> "大"; else -> "特大" }) { label ->
                val scale = when (label) { "小" -> 0.9f; "大" -> 1.12f; "特大" -> 1.25f; else -> 1f }
                vm.setAppearance(appearance.copy(fontScale = scale)) }
        }
        SectionCard("图标", "", OmegaIconKind.Agent) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BlobAvatar(48); Spacer(Modifier.width(12.dp))
                Text("黑底白团子闭眼笑（包子），主人选定不换。深色模式下团子仍是白色单色。",
                    color = OmegaTokens.Muted, fontSize = 13.sp, lineHeight = 19.sp, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun RemoteScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var note by remember { mutableStateOf("") }
    val lanNote by vm.lanNote.collectAsState()
    val cfg = remember { vm.remoteStore.load() }
    var host by remember { mutableStateOf(cfg.host) }
    var port by remember { mutableStateOf(cfg.port) }
    var user by remember { mutableStateOf(cfg.user) }
    var refresh by remember { mutableIntStateOf(0) }
    FeaturePage("远程连接电脑", "配对码加局域网状态页；SSH 与 Tailscale 登记测连通") {
        StatRow(listOf(
            Triple("配对码", if (vm.pairCode.isBlank()) "—" else "已生成", "启动服务生成"),
            Triple("局域网", "只读状态页", "同一 WiFi"),
            Triple("SSH 登记", if (host.isBlank()) "—" else host, "只测连通")))
        SectionCard("配对码与局域网服务", "电脑和手机连同一 WiFi，浏览器打开地址看状态（只读）", OmegaIconKind.Connector) {
            Text("配对码", color = OmegaTokens.Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(vm.pairCode.ifBlank { "—" }, color = OmegaTokens.Ink, fontSize = 40.sp,
                fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace, letterSpacing = 4.sp)
            if (vm.pairCode.isBlank()) Text("未生成，启动服务自动生成",
                color = OmegaTokens.Muted, fontSize = 12.sp)
            ButtonRow("启动局域网服务", "停止服务",
                onPrimary = { note = vm.startLan(); refresh++ },
                onSecondary = { vm.stopLan(); note = "已停止。"; refresh++ })
            SecondaryButton("换新配对码", Modifier.fillMaxWidth()) {
                note = "新配对码：" + vm.newPairCode() + "，重新启动服务生效。"; refresh++ }
            NoteBar(lanNote)
            NoteBar(note)
        }
        SectionCard("SSH / Tailscale 登记", "只登记地址测连通，密码私钥不存", OmegaIconKind.Terminal) {
            OmegaTextField(host, { host = it }, "电脑地址（局域网 IP 或 Tailscale 100.x 地址）")
            OmegaTextField(port, { port = it }, "端口（SSH 默认 22）")
            OmegaTextField(user, { user = it }, "用户名（只登记）")
            ButtonRow("保存登记", "测连通",
                onPrimary = { vm.remoteStore.save(RemoteConfig(host.trim(), port.trim(), user.trim()))
                    note = "已登记。" },
                onSecondary = {
                    if (host.isBlank()) note = "先填电脑地址。"
                    else scope.launch { note = "正在测连通…"
                        note = NetTools.tcpBanner(host.trim(), port.toIntOrNull() ?: 22) } })
            SecondaryButton("打开 Tailscale 应用", Modifier.fillMaxWidth()) {
                note = vm.openService(ServiceCatalog.items.first { it.id == "tailscale" }) }
            Text("真 SSH 登录执行不在本版：需要电脑端开 SSH 且主人自己保管密钥，这里只验端口通不通、对方标识是什么。",
                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }
    }
}

@Composable
fun DiagnosticsScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    var probe by remember { mutableStateOf("未探") }
    val home = vm.homeDir()
    val alpineOk = remember(refresh) { File(home, "alpine-rootfs/bin/sh").exists() }
    val plugins = remember(refresh) { vm.pluginStore.list() }
    val checks = listOf(
        Triple("模型", vm.providerName + " · " + vm.model + " · " + vm.gateway, probe),
        Triple("沙箱", if (alpineOk) "Alpine 已安装" else "Alpine 未安装（沙箱页点安装）",
            if (alpineOk) "正常" else "待安装"),
        Triple("无障碍手脚", if (OmegaAccessibilityService.instance != null) "已开启" else "未开启",
            if (OmegaAccessibilityService.instance != null) "正常" else "未开启"),
        Triple("存储", "数据家 " + Backup.formatBytes(Backup.dirSize(home)), "正常"),
        Triple("插件", "已装 ${plugins.size} 个，启用 ${plugins.count { it.enabled }} 个，熔断 ${plugins.count { !it.enabled && it.failures >= 3 }} 个", "正常"),
        Triple("设备", Build.MANUFACTURER + " " + Build.MODEL + "，安卓 " + Build.VERSION.RELEASE, "正常"),
        Triple("版本", "Omega 2.4.0（20）", "正常"),
    )
    FeaturePage("诊断与日志", "逐项实查，日志可复制导出，崩溃记录在本机") {
        val okCount = checks.count { it.third == "正常" || it.third.contains("连通") }
        StatRow(listOf(
            Triple("自检正常", "$okCount / ${checks.size}", "逐项实查"),
            Triple("插件", "${plugins.size} 个", "启用 ${plugins.count { it.enabled }} 个"),
            Triple("沙箱", if (alpineOk) "已安装" else "未安装", "Alpine")))
        ProgressBar(okCount.toFloat() / checks.size, color = OmegaTokens.Mint)
        GroupTitle("自检")
        GroupCard {
            checks.forEachIndexed { i, (name, desc, status) ->
                if (i > 0) DividerLine()
                ListRow(OmegaIconKind.Check, name, desc, status = status,
                    statusOk = status == "正常" || status.contains("连通"), showChevron = false)
            }
        }
        ButtonRow("探模型网关", "刷新自检",
            onPrimary = { scope.launch { probe = "探针中…"
                probe = NetTools.probe(vm.gateway.trimEnd('/') + "/models"); refresh++ } },
            onSecondary = { refresh++ })
        SectionCard("用量统计", "本地记账，token 为估算", OmegaIconKind.Ledger) {
            vm.usageStore.summary().forEach {
                Text(it, color = OmegaTokens.Ink, fontSize = 13.sp, lineHeight = 19.sp) }
        }
        SectionCard("日志", "事件流加插件日志，可复制或分享导出", OmegaIconKind.Lesson) {
            val logText = remember(refresh) {
                (vm.events().take(30) + vm.pluginLog.lines(limit = 20)).joinToString("\n") }
            Text(logText.ifBlank { "暂无日志。" }, color = OmegaTokens.Muted, fontSize = 12.sp,
                fontFamily = FontFamily.Monospace, lineHeight = 17.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToolChip("复制日志", Modifier.weight(1f)) {
                    clipboard.setText(AnnotatedString(logText)); note = "日志已复制。" }
                ToolChip("分享导出", Modifier.weight(1f)) {
                    val send = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"; putExtra(Intent.EXTRA_TEXT, logText) }
                    ctx.startActivity(Intent.createChooser(send, "导出 Omega 日志")) }
            }
            NoteBar(note)
        }
        SectionCard("崩溃记录", "本机记录，不上报", OmegaIconKind.Reminder) {
            Text(CrashLog.read(home), color = OmegaTokens.Muted, fontSize = 12.sp,
                fontFamily = FontFamily.Monospace, lineHeight = 17.sp)
        }
    }
}

@Composable
fun BackupScreen(vm: MainViewModel) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var note by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    var envKey by remember { mutableStateOf("") }
    var envVal by remember { mutableStateOf("") }
    val home = vm.homeDir()
    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/zip")) { uri ->
        if (uri != null) scope.launch {
            val tmp = File(vm.sandboxDir(), "omega-backup.zip")
            val n = Backup.exportZip(home, tmp)
            runCatching { ctx.contentResolver.openOutputStream(uri)?.use { out ->
                tmp.inputStream().use { it.copyTo(out) } } }
            note = "备份已导出：$n 个文件（不含 Alpine 系统与密钥）。"
        }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) scope.launch {
            val tmp = File(vm.sandboxDir(), "omega-import.zip")
            runCatching { ctx.contentResolver.openInputStream(uri)?.use { input ->
                tmp.outputStream().use { input.copyTo(it) } } }
            note = runCatching { "恢复完成：${Backup.importZip(tmp, home)} 个文件，重启应用生效。" }
                .getOrElse { "恢复失败：${it.message}" }
            refresh++
        }
    }
    FeaturePage("备份恢复与存储", "数据家打包 zip 导出导入，存储占用实查") {
        StatRow(listOf(
            Triple("数据家", Backup.formatBytes(Backup.dirSize(home)), "实查占用"),
            Triple("备份格式", "zip", "不含密钥"),
            Triple("恢复", "导入 zip", "重启生效")))
        SectionCard("备份与恢复", "含记忆、会话、技能、插件、目标、设置文件；不含 Key 与 Alpine 系统", OmegaIconKind.SaveSkill) {
            ButtonRow("导出备份", "导入恢复",
                onPrimary = { exportLauncher.launch("omega-backup.zip") },
                onSecondary = { importLauncher.launch("application/zip") })
            NoteBar(note, note.contains("失败"))
        }
        val parts = remember(refresh) {
            (home.listFiles()?.sortedByDescending { Backup.dirSize(it) } ?: emptyList())
                .map { it.name to Backup.dirSize(it) } }
        GroupTitle("存储占用 · 数据家共 " + Backup.formatBytes(Backup.dirSize(home)))
        GroupCard {
            parts.forEachIndexed { i, (name, size) ->
                if (i > 0) DividerLine()
                ListRow(OmegaIconKind.Files, name, Backup.formatBytes(size),
                    status = if (name in listOf("events.txt", "plugin-logs.txt")) "点清理" else "",
                    showChevron = false) {
                    if (name in listOf("events.txt", "plugin-logs.txt")) {
                        File(home, name).delete(); note = "已清理 $name。"; refresh++ } }
            }
        }
        SectionCard("沙箱环境变量", "插件脚本和沙箱命令可用，值只存本机", OmegaIconKind.Terminal) {
            val env = remember(refresh) { vm.envStore.map() }
            if (env.isEmpty()) Text("暂无环境变量。", color = OmegaTokens.Muted, fontSize = 13.sp)
            env.forEach { (k, v) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("$k=" + if (k.contains("KEY", true) || k.contains("TOKEN", true)) "已脱敏" else v,
                        color = OmegaTokens.Ink, fontSize = 13.sp, modifier = Modifier.weight(1f))
                    ToolChip("删") { vm.envStore.set(k, ""); refresh++ }
                }
            }
            OmegaTextField(envKey, { envKey = it }, "变量名，如 MY_FLAG")
            OmegaTextField(envVal, { envVal = it }, "变量值")
            PrimaryButton("保存变量", Modifier.fillMaxWidth()) {
                if (envKey.isNotBlank()) { vm.envStore.set(envKey, envVal)
                    envKey = ""; envVal = ""; note = "环境变量已保存。"; refresh++ } }
        }
    }
}

@Composable
fun OnboardingOverlay(vm: MainViewModel, onGoMine: () -> Unit) {
    val ctx = LocalContext.current
    var step by remember { mutableIntStateOf(0) }
    val steps = listOf(
        Triple("连模型", "默认接 Magpie 本机网关，也能在模型页换供应商填 Key。先确认网关运行中。", "去模型页"),
        Triple("开权限", "通知、麦克风按需开，不乱要。权限中心逐项实查。", "去权限中心"),
        Triple("开无障碍", "读屏、点击、输入、截图靠 Omega 手脚，去系统无障碍打开。", "去无障碍设置"),
        Triple("装沙箱", "沙箱页一键装 Alpine Linux，之后能 apk add 装 python、node。", "去沙箱页"),
        Triple("完成", "五页：对话、事项、文件、信息茧房、我的。说一句话就办。", "开始用"),
    )
    Box(Modifier.fillMaxSize().background(Color(0x99000000)).padding(20.dp),
        contentAlignment = Alignment.Center) {
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(OmegaTokens.Glass).padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BunAvatar(56)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("新手引导 ${step + 1} / 5", color = OmegaTokens.Muted, fontSize = 12.sp)
                    Text(steps[step].first, color = OmegaTokens.Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
            ProgressBar((step + 1) / 5f, color = OmegaTokens.Accent)
            Text(steps[step].second, color = OmegaTokens.Muted, fontSize = 15.sp, lineHeight = 22.sp)
            PrimaryButton(steps[step].third, Modifier.fillMaxWidth()) {
                when (step) {
                    2 -> ctx.startActivity(Intent(android.provider.Settings.ACTION_ACCESSIBILITY_SETTINGS))
                    4 -> vm.finishOnboarding()
                    else -> { vm.finishOnboarding(); onGoMine() }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SecondaryButton("跳过", Modifier.weight(1f)) { vm.finishOnboarding() }
                SecondaryButton(if (step < 4) "下一步" else "完成", Modifier.weight(1f)) {
                    if (step < 4) step++ else vm.finishOnboarding() }
            }
        }
    }
}
