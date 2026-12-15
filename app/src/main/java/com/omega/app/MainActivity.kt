package com.omega.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.key
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.setValue
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.omega.app.core.OmegaCore
import com.omega.app.ui.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF2E7CF6),
                    secondary = Color(0xFFFF8FAB),
                    tertiary = Color(0xFFFFC24B),
                    background = Color(0xFFF4F8FC),
                    surface = Color(0xFFFFFFFF),
                    surfaceVariant = Color(0xFFFFE8D6),
                    onBackground = Color(0xFF2B211C),
                    onSurface = Color(0xFF2B211C),
                )
            ) { OmegaApp() }
        }
    }
}


// Omega 设计系统（学 Astryx：令牌统一，人和 agent 同一套）
object OmegaTokens {
    val Bg = Color(0xFFF2F6FB)
    val Card = Color.White
    val Ink = Color(0xFF17202A)
    val Muted = Color(0xFF7A8794)
    val Accent = Color(0xFF2E7CF6)
    val AccentSoft = Color(0xFFDCEBFF)
    val Pink = Color(0xFFFF8FAB)
    val Radius = 28.dp
}

@Composable
fun OmegaCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Card(
        modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(OmegaTokens.Radius),
        colors = CardDefaults.cardColors(containerColor = OmegaTokens.Card),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) { Column(Modifier.padding(18.dp)) { content() } }
}

@Composable
fun PageTitle(title: String, sub: String = "") {
    Column(Modifier.padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 8.dp)) {
        Text(title, style = MaterialTheme.typography.headlineMedium, color = OmegaTokens.Ink)
        if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted)
    }
}

@Composable
fun PillNav(tabs: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(OmegaTokens.Bg).padding(12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        tabs.forEachIndexed { i, label ->
            val on = i == selected
            Box(
                Modifier.background(
                    if (on) OmegaTokens.AccentSoft else Color.Transparent,
                    RoundedCornerShape(50)
                ).clickable { onSelect(i) }
                    .padding(horizontal = 14.dp, vertical = 9.dp)
                    .semantics { contentDescription = label + "页签" }
            ) {
                Text(label, color = if (on) OmegaTokens.Accent else OmegaTokens.Muted)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OmegaApp(vm: MainViewModel = viewModel()) {
    var tab by remember { mutableIntStateOf(0) }
    val tabs = listOf("对话", "事项", "文件", "发现", "我的")
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Row {
                    Card(shape = RoundedCornerShape(50), colors = CardDefaults.cardColors(containerColor = Color(0xFFDCEBFF))) {
                        Text("  分身  ", Modifier.padding(8.dp), color = Color(0xFF2E7CF6))
                    }
                    Card(shape = RoundedCornerShape(50), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Text("  克隆  ", Modifier.padding(8.dp), color = Color.Gray)
                    }
                }
            })
        },
        bottomBar = { PillNav(tabs, tab) { tab = it } }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            when (tab) {
                0 -> ChatScreen(vm)
                1 -> ListScreen("事项", vm.events().ifEmpty { listOf("暂无事项") })
                2 -> SandboxScreen(vm)
                3 -> DiscoverScreen(vm)
                else -> MineScreen(vm)
            }
        }
    }
    val pending by vm.pendingApproval.collectAsState()
    if (pending != null) {
        AlertDialog(
            onDismissRequest = { vm.approve(false) },
            title = { Text("需要你批准") },
            text = { Text("高风险任务：$pending") },
            confirmButton = { TextButton(onClick = { vm.approve(true) }) { Text("批准执行") } },
            dismissButton = { TextButton(onClick = { vm.approve(false) }) { Text("拒绝") } }
        )
    }
}

@Composable
fun ChatScreen(vm: MainViewModel) {
    val messages by vm.messages.collectAsState()
    val busy by vm.busy.collectAsState()
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.size - 1)
    }
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        LazyColumn(state = listState, modifier = Modifier.weight(1f)) {
            items(messages) { m ->
                val mine = m.who == "主人"
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start
                ) {
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (mine) Color(0xFFDCEBFF) else Color(0xFFFFFFFF)
                        ),
                        modifier = Modifier.fillMaxWidth(0.88f)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(m.text, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
            if (busy) item { ThinkingText() }
        }
        Row(Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                placeholder = { Text("发消息或按住说话…") },
                modifier = Modifier.weight(1f).semantics { contentDescription = "输入框" }
            )
            Button(
                onClick = { vm.send(input); input = "" },
                enabled = !busy,
                modifier = Modifier.padding(start = 8.dp).semantics { contentDescription = "发送按钮" }
            ) { Text("发送") }
        }
    }
}

@Composable
fun ListScreen(title: String, lines: List<String>) {
    Column(Modifier.fillMaxSize().background(OmegaTokens.Bg)) {
        PageTitle(title, "全部 · 进行中 · 已完成 · 待回复")
        LazyColumn {
            items(lines) { line ->
                OmegaCard {
                    Row {
                        Text("✓  ", color = Color(0xFF2FBF71))
                        Text(line, color = OmegaTokens.Ink)
                    }
                }
            }
        }
    }
}

@Composable
fun MemoryScreen(vm: MainViewModel) {
    var refresh by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("记忆（可看可删）", style = MaterialTheme.typography.titleLarge)
        Button(onClick = { vm.clearMemory(); refresh++ }) { Text("清空记忆") }
        LazyColumn {
            items(vm.memory().ifEmpty { listOf("暂无记忆。对话里说「记住…」即可添加。") }) { line ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Text(line, Modifier.padding(12.dp))
                }
            }
        }
        Text("刷新标记 $refresh", color = MaterialTheme.colorScheme.surface)
    }
}

@Composable
fun SettingsScreen(vm: MainViewModel) {
    var gateway by remember { mutableStateOf(vm.gateway) }
    var model by remember { mutableStateOf(vm.model) }
    var saved by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text("设置", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = gateway, onValueChange = { gateway = it },
            label = { Text("模型网关地址") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )
        OutlinedTextField(
            value = model, onValueChange = { model = it },
            label = { Text("模型名（auto 自动选）") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )
        Button(onClick = {
            vm.gateway = gateway.trim(); vm.model = model.trim(); saved = "已保存。"
        }) { Text("保存设置") }
        if (saved.isNotEmpty()) Text(saved, Modifier.padding(top = 8.dp))
        Button(onClick = { vm.testModel() }, Modifier.padding(top = 12.dp)) { Text("测试模型连接") }
        Button(onClick = { saved = vm.toggleVoice() }, Modifier.padding(top = 8.dp)) { Text("开关语音播报") }
        Text(
            "默认接 Magpie 本机网关 http://127.0.0.1:3425/v1。唯一底线：账号密码隐私不外露。",
            Modifier.padding(top = 16.dp)
        )
    }
}


@Composable
fun ModelScreen(vm: MainViewModel) {
    var name by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("auto") }
    var refresh by remember { mutableIntStateOf(0) }
    Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("模型供应商", style = MaterialTheme.typography.titleLarge)
        Text("当前网关和模型组在设置页，点供应商切换。密钥不落盘。")
        key(refresh) {
            vm.providers().forEach { line ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(line.replace("|", " · "))
                        Row {
                            Button(onClick = { vm.useProvider(line) }) { Text("使用") }
                            Button(onClick = {
                                vm.removeProvider(line.substringBefore("|")); refresh++
                            }) { Text("删除") }
                        }
                    }
                }
            }
        }
        Text("模型组", style = MaterialTheme.typography.titleMedium)
        vm.modelGroups().forEach { g ->
            Button(onClick = { group = g.substringBefore(" ") }) { Text(g) }
        }
        OutlinedTextField(name, { name = it }, label = { Text("供应商名字") })
        OutlinedTextField(url, { url = it }, label = { Text("地址，如 http://127.0.0.1:3425/v1") })
        OutlinedTextField(group, { group = it }, label = { Text("模型组") })
        Button(onClick = {
            if (name.isNotBlank() && url.isNotBlank()) {
                vm.addProvider(name, url, group); name = ""; url = ""; refresh++
            }
        }) { Text("添加供应商") }
    }
}

@Composable
fun SandboxScreen(vm: MainViewModel) {
    var cmd by remember { mutableStateOf("ls -la") }
    Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("沙箱", style = MaterialTheme.typography.titleLarge)
        Text("数据家沙箱目录，命令超时熔断，输出回对话页。")
        for (f in vm.sandboxFiles()) Text(f)
        OutlinedTextField(cmd, { cmd = it }, label = { Text("命令") })
        Button(onClick = { vm.runSandbox(cmd) }) { Text("运行") }
    }
}

@Composable
fun PluginScreen(vm: MainViewModel) {
    Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("插件装备包", style = MaterialTheme.typography.titleLarge)
        Text("清单声明加装前预检，失败三次熔断。对外发送、删除、花钱永不自治。")
        listOf(
            "手脚装备：读屏、点击、输入、返回、桌面",
            "沙箱装备：文件、命令、算式",
            "账号装备：台账、接码待接",
            "模型装备：Magpie 一个入口自动选模",
            "进化装备：教训、技能、回滚"
        ).forEach {
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Text(it, Modifier.padding(12.dp))
            }
        }
    }
}

@Composable
fun SkillScreen(vm: MainViewModel) {
    var name by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("技能与教训", style = MaterialTheme.typography.titleLarge)
        key(refresh) {
            Text("已沉淀技能：" + vm.skills().joinToString("、").ifBlank { "暂无" })
            Text("教训（自动生效，能回滚）：")
            for (l in vm.lessons()) Text(l)
        }
        OutlinedTextField(name, { name = it }, label = { Text("技能名字") })
        OutlinedTextField(content, { content = it }, label = { Text("技能内容") })
        Button(onClick = {
            if (name.isNotBlank() && content.isNotBlank()) {
                vm.saveSkill(name, content); name = ""; content = ""; refresh++
            }
        }) { Text("沉淀技能") }
    }
}


@Composable
fun ThinkingText() {
    var dots by remember { mutableIntStateOf(0) }
    var alpha by remember { mutableStateOf(0.35f) }
    LaunchedEffect(Unit) {
        while (true) {
            dots = (dots + 1) % 4
            alpha = if (alpha < 0.6f) 1f else 0.35f
            kotlinx.coroutines.delay(420)
        }
    }
    Text(
        "思考中" + ".".repeat(dots),
        Modifier.padding(12.dp),
        color = Color(0xFFFF8FAB).copy(alpha = alpha),
        style = MaterialTheme.typography.titleMedium
    )
}


@Composable
fun DiscoverScreen(vm: MainViewModel) {
    Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("发现", style = MaterialTheme.typography.titleLarge)
        Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(28.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("晨间小报", style = MaterialTheme.typography.titleMedium)
                Text(vm.briefing())
            }
        }
        Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), shape = RoundedCornerShape(28.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("子智能体", style = MaterialTheme.typography.titleMedium)
                for (a in OmegaCore.agents) Text(a.role + " · " + if (a.resident) "常驻" else "临时")
            }
        }
    }
}

@Composable
fun MineScreen(vm: MainViewModel) {
    var section by remember { mutableStateOf("菜单") }
    Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("我的", style = MaterialTheme.typography.titleLarge)
        for (s in listOf("连接应用", "模型供应商", "沙箱", "插件", "技能", "记忆", "个人设置")) {
            Button(onClick = { section = s }, Modifier.fillMaxWidth().padding(vertical = 3.dp)) { Text(s) }
        }
        when (section) {
            "连接应用" -> Column {
                Text("连接器", style = MaterialTheme.typography.titleMedium)
                for (c in listOf("微信", "QQ", "飞书", "QQ邮箱", "网易邮箱", "Gmail", "Magpie 网关")) {
                    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(24.dp)) {
                        Row(Modifier.padding(14.dp)) { Text(c); Text("  连接") }
                    }
                }
            }
            "模型供应商" -> ModelScreen(vm)
            "沙箱" -> SandboxScreen(vm)
            "插件" -> PluginScreen(vm)
            "技能" -> SkillScreen(vm)
            "记忆" -> MemoryScreen(vm)
            "个人设置" -> SettingsScreen(vm)
        }
    }
}
