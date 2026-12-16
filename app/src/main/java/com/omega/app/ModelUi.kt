package com.omega.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.omega.app.data.ModelCatalog
import com.omega.app.data.Provider
import com.omega.app.ui.MainViewModel

/** 2.4.0 模型页商业级重排：顶部当前卡、供应商分组卡片、Key 状态、模型搜索分组、模型组映射。 */

@Composable
private fun ProviderAvatar(name: String, active: Boolean) {
    Box(Modifier.size(44.dp).clip(RoundedCornerShape(14.dp))
        .background(if (active) OmegaTokens.Accent else OmegaTokens.Accent.copy(alpha = 0.10f)),
        contentAlignment = Alignment.Center) {
        Text(name.take(1).uppercase(), color = if (active) Color.White else OmegaTokens.Accent,
            fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ModelScreen(vm: MainViewModel) {
    var refresh by remember { mutableIntStateOf(0) }
    var keyInput by remember { mutableStateOf("") }
    var manualModel by remember { mutableStateOf("") }
    var modelQuery by remember { mutableStateOf("") }
    var editId by remember { mutableStateOf<String?>(null) }
    var note by remember { mutableStateOf("") }
    val modelIds by vm.modelIds.collectAsState()
    val modelNote by vm.modelNote.collectAsState()
    val ctx = LocalContext.current
    val current = remember(refresh) { vm.currentProvider() }
    val hasKey = remember(refresh) { vm.hasKey(vm.providerName) }
    val loading = modelNote.contains("正在") || modelNote.contains("拉取中")

    FeaturePage("模型与供应商", "当前供应商、Key、模型列表和模型组都在这一页") {
        // 顶部突出卡：当前供应商 + 当前模型
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp))
            .background(Brush.linearGradient(listOf(OmegaTokens.Accent, OmegaTokens.Pink)))
            .padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BlobAvatar(44)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("当前供应商", color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
                    Text(vm.providerName, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                }
                Box(Modifier.clip(RoundedCornerShape(50)).background(Color.White.copy(alpha = 0.22f))
                    .padding(horizontal = 10.dp, vertical = 5.dp)) {
                    Text(if (hasKey) "Key 已填 " + vm.maskedKey() else "Key 未填",
                        color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
            }
            Column {
                Text("当前模型", color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
                Text(vm.model, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(vm.gateway, color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                HeroButton(if (loading) "拉取中…" else "拉取模型", Modifier.weight(1f)) { vm.fetchModels() }
                HeroButton("测试连接", Modifier.weight(1f)) { vm.testModel(); note = "正在测试连接，结果在对话页。" }
                HeroButton("查用量", Modifier.weight(1f)) { vm.usageInfo() }
            }
        }
        if (loading) LoadingRow(modelNote)
        else if (modelNote.isNotBlank()) NoteBar(modelNote, modelNote.contains("失败") || modelNote.contains("连不上"))
        NoteBar(note)

        SectionCard("API Key", if (hasKey) "已填：" + vm.maskedKey() + "，只存本机脱敏显示" else "未填，Magpie 本机网关可不填，其他供应商需要 Key",
            OmegaIconKind.Approval) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                StatusPill(if (hasKey) "Key 已填" else "Key 未填", hasKey)
                Spacer(Modifier.width(8.dp))
                Text(vm.providerName, color = OmegaTokens.Muted, fontSize = 13.sp)
            }
            OmegaTextField(keyInput, { keyInput = it }, "填 Key（保存后清空输入框）")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PrimaryButton("保存 Key", Modifier.weight(1f)) {
                    if (keyInput.isBlank()) note = "先填 Key，再保存。"
                    else { vm.setApiKey(keyInput); keyInput = ""; note = "Key 已保存到本机。"; refresh++ } }
                if (!current?.keyUrl.isNullOrBlank()) {
                    SecondaryButton("去拿 Key", Modifier.weight(1f)) {
                        try { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(current!!.keyUrl))) }
                        catch (e: Exception) { note = "打不开：${e.message}" } }
                }
            }
        }

        // 模型列表：搜索 + 家族分组
        GroupTitle("模型列表（${modelIds.size}）")
        if (modelIds.isEmpty()) {
            EmptyState(OmegaIconKind.Model, "还没拉到模型",
                "点顶部「拉取模型」从当前供应商接口拉列表，或在下面手动填模型名。", "拉取模型") { vm.fetchModels() }
        } else {
            OmegaTextField(modelQuery, { modelQuery = it }, "搜索模型")
            val shown = modelIds.filter { modelQuery.isBlank() || it.contains(modelQuery, true) }
            if (shown.isEmpty()) EmptyState(OmegaIconKind.FindMemory, "没搜到这个模型", "换个关键词，或清空搜索看全部。", "清空搜索") { modelQuery = "" }
            else {
                val grouped = shown.groupBy { it.substringBefore('-').substringBefore('/').ifBlank { "其他" } }
                grouped.entries.sortedBy { it.key }.forEach { (family, ids) ->
                    GroupTitle("$family · ${ids.size} 个")
                    GroupCard {
                        ids.take(40).forEachIndexed { i, id ->
                            if (i > 0) DividerLine()
                            ListRow(OmegaIconKind.Model, id, if (id == vm.model) "正在使用" else "点选切换到这个模型",
                                status = if (id == vm.model) "使用中" else "", statusOk = id == vm.model) {
                                vm.pickModel(id); refresh++ }
                        }
                    }
                }
            }
        }
        SectionCard("手动填模型", "拉不到列表时直接填模型名", OmegaIconKind.Input) {
            OmegaTextField(manualModel, { manualModel = it }, "模型名")
            SecondaryButton("设为当前模型", Modifier.fillMaxWidth()) {
                if (manualModel.isNotBlank()) { vm.pickModel(manualModel.trim()); refresh++; note = "已切换模型：${manualModel.trim()}" }
                else note = "先填模型名。" }
        }

        // 供应商分组卡片
        key(refresh) {
            val providers = vm.providerList()
            val sections = listOf(
                "已连接" to providers.filter { it.name == vm.providerName },
                "预置供应商" to providers.filter { it.name != vm.providerName && it.group != "custom" },
                "自定义供应商" to providers.filter { it.name != vm.providerName && it.group == "custom" },
            )
            sections.forEach { (title, list) ->
                if (list.isNotEmpty()) {
                    GroupTitle("$title（${list.size}）")
                    list.forEach { p ->
                        ProviderCard(vm, p, ctx,
                            expanded = editId == p.id,
                            onToggleEdit = { editId = if (editId == p.id) null else p.id },
                            onDone = { editId = null; refresh++ },
                            onUse = { vm.useProvider(p); note = "已切换供应商：${p.name}"; refresh++ })
                    }
                }
            }
        }

        SectionCard("添加供应商", "OpenAI 兼容接口，字段照旧版", OmegaIconKind.SaveSkill) {
            var newName by remember { mutableStateOf("") }
            var newUrl by remember { mutableStateOf("") }
            var newModel by remember { mutableStateOf("") }
            OmegaTextField(newName, { newName = it }, "名字")
            OmegaTextField(newUrl, { newUrl = it }, "地址，如 https://api.example.com/v1")
            OmegaTextField(newModel, { newModel = it }, "默认模型（可空，拉取后选）")
            PrimaryButton("添加供应商", Modifier.fillMaxWidth()) {
                if (newName.isNotBlank() && newUrl.isNotBlank()) {
                    vm.upsertProvider(Provider(id = "custom-" + System.currentTimeMillis(),
                        name = newName.trim(), group = "custom",
                        baseUrl = newUrl.trim(), defaultModel = newModel.trim()))
                    newName = ""; newUrl = ""; newModel = ""; refresh++; note = "供应商已添加。"
                } else note = "名字和地址都要填。"
            }
        }

        // 模型组映射
        GroupTitle("模型组映射")
        SectionCard("", "按用途映射到模型名，改完保存，点使用立即切换当前模型", OmegaIconKind.Group) {
            ModelCatalog.groupSeeds.forEachIndexed { idx, (g, _) ->
                if (idx > 0) DividerLine()
                var text by remember(refresh, g) { mutableStateOf(vm.groupModel(g)) }
                Column(verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(vertical = 6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconBadge(OmegaIconKind.Group)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(g + " · " + (ModelCatalog.groupLabels[g] ?: ""),
                                color = OmegaTokens.Ink, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                            Text(groupUse(g), color = OmegaTokens.Muted, fontSize = 12.sp)
                        }
                        StatusPill(vm.groupModel(g), vm.model == vm.groupModel(g))
                    }
                    OmegaTextField(text, { text = it }, "映射模型")
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecondaryButton("保存映射", Modifier.weight(1f)) {
                            vm.setGroupModel(g, text); note = "$g 已映射到 $text。"; refresh++ }
                        PrimaryButton("使用该组", Modifier.weight(1f)) {
                            vm.setGroupModel(g, text); vm.applyGroup(g); note = "当前模型已切到 $g 组：$text。"; refresh++ }
                    }
                }
            }
        }
        SectionCard("用量", "本地记账，token 为估算", OmegaIconKind.Ledger) {
            vm.usageStore.summary().forEach {
                Text(it, color = OmegaTokens.Ink, fontSize = 13.sp, lineHeight = 19.sp) }
        }
    }
}

private fun groupUse(g: String): String = when (g) {
    "auto" -> "日常对话自动选"; "fast" -> "快问快答"; "smart" -> "复杂推理"
    "code" -> "写代码改程序"; "vision" -> "看图识别"; "cheap" -> "省钱跑量"; else -> ""
}

@Composable
private fun HeroButton(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(modifier.heightIn(min = 42.dp).clip(RoundedCornerShape(14.dp))
        .background(Color.White.copy(alpha = 0.22f))
        .clickable { onClick() }.padding(horizontal = 8.dp, vertical = 10.dp)
        .semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
        Text(label, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ProviderCard(vm: MainViewModel, p: Provider, ctx: Context, expanded: Boolean,
    onToggleEdit: () -> Unit, onDone: () -> Unit, onUse: () -> Unit) {
    val active = p.name == vm.providerName
    val hasKey = vm.hasKey(p.name)
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(OmegaTokens.Glass)
        .border(1.dp, if (active) OmegaTokens.Accent.copy(alpha = 0.55f) else OmegaTokens.Stroke,
            RoundedCornerShape(18.dp)).padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ProviderAvatar(p.name, active)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(p.name, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(p.effectiveBaseUrl().ifBlank { "地址未填，点编辑补" },
                    color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 16.sp)
            }
            if (active) StatusPill("使用中", true)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            StatusPill(p.protocol, false)
            StatusPill(when (p.group) { "local" -> "本机"; "free" -> "免费"; "official" -> "官方"; else -> "自定义" }, false)
            StatusPill(if (hasKey) "Key 已填" else "Key 未填", hasKey)
            if (p.defaultModel.isNotBlank()) StatusPill(p.defaultModel.take(18), false)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (active) SecondaryButton("当前供应商", Modifier.weight(1f)) { onToggleEdit() }
            else PrimaryButton("使用这个", Modifier.weight(1f)) { onUse() }
            SecondaryButton(if (expanded) "收起编辑" else "编辑", Modifier.weight(1f)) { onToggleEdit() }
        }
        if (expanded) ProviderEditForm(vm, p, ctx, onDone = onDone, onUse = onUse)
    }
}

@Composable
fun ProviderEditForm(vm: MainViewModel, p: Provider, ctx: Context, onDone: () -> Unit, onUse: () -> Unit) {
    var name by remember(p.id) { mutableStateOf(p.name) }
    var url by remember(p.id) { mutableStateOf(p.baseUrl) }
    var defModel by remember(p.id) { mutableStateOf(p.defaultModel) }
    var group by remember(p.id) { mutableStateOf(p.group) }
    var protocol by remember(p.id) { mutableStateOf(p.protocol) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (p.note.isNotEmpty()) Text(p.note, color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 18.sp)
        if (p.models.isNotEmpty()) Text("预置模型参考：" + p.models.joinToString("、"),
            color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
        OmegaTextField(name, { name = it }, "名字")
        OmegaTextField(url, { url = it }, "地址 baseUrl" + if (p.needsAccountId) "（替换 {ACCOUNT_ID}）" else "")
        OmegaTextField(defModel, { defModel = it }, "默认模型")
        Text("分组", color = OmegaTokens.Muted, fontSize = 12.sp)
        ChipFlow(listOf("free", "official", "custom", "local"), group) { group = it }
        Text("协议", color = OmegaTokens.Muted, fontSize = 12.sp)
        ChipFlow(listOf("openai", "gemini", "openrouter", "custom"), protocol) { protocol = it }
        ButtonRow("保存修改", "使用这个",
            onPrimary = {
                vm.upsertProvider(p.copy(name = name.trim(), baseUrl = url.trim(),
                    defaultModel = defModel.trim(), group = group, protocol = protocol))
                onDone() },
            onSecondary = { onUse() })
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (p.keyUrl.isNotEmpty()) {
                SecondaryButton("去拿 Key", Modifier.weight(1f)) {
                    try { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(p.keyUrl))) } catch (e: Exception) {} }
            }
            DangerButton("删除供应商", Modifier.weight(1f)) { vm.deleteProvider(p.id); onDone() }
        }
    }
}
