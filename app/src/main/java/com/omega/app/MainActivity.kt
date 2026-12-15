package com.omega.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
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
                colorScheme = darkColorScheme(
                    primary = Color(0xFF7FB4FF),
                    background = Color(0xFF0B0D10),
                    surface = Color(0xFF171B20),
                    onBackground = Color(0xFFE8ECF1),
                    onSurface = Color(0xFFE8ECF1),
                )
            ) { OmegaApp() }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OmegaApp(vm: MainViewModel = viewModel()) {
    var tab by remember { mutableIntStateOf(0) }
    val tabs = listOf("对话", "动态", "子智能体", "记忆", "设置")
    Scaffold(
        topBar = { TopAppBar(title = { Text("Omega 私人管家") }) },
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { i, label ->
                    NavigationBarItem(
                        selected = tab == i,
                        onClick = { tab = i },
                        icon = { Text(label.take(1)) },
                        label = { Text(label) },
                        modifier = Modifier.semantics { contentDescription = label + "页签" }
                    )
                }
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            when (tab) {
                0 -> ChatScreen(vm)
                1 -> ListScreen("动态（事件流）", vm.events().ifEmpty { listOf("暂无事件") })
                2 -> ListScreen(
                    "子智能体全景",
                    OmegaCore.agents.map {
                        "${it.role}｜${if (it.resident) "常驻" else "临时"}｜自治${it.autonomy}级｜工具：${it.tools}"
                    }
                )
                3 -> MemoryScreen(vm)
                else -> SettingsScreen(vm)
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
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (mine) Color(0xFF1F4E79) else Color(0xFF1C2128)
                        ),
                        modifier = Modifier.fillMaxWidth(0.88f)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(m.who, style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFF9FB6CC))
                            Text(m.text, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
            if (busy) item { Text("思考中…", Modifier.padding(12.dp)) }
        }
        Row(Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("对核心说话") },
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
    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            items(lines) { line ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Text(line, Modifier.padding(12.dp))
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
