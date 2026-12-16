package com.omega.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.omega.app.data.ModelCatalog
import com.omega.app.data.Provider
import com.omega.app.ui.MainViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 2.4.1 模型页照主人确认设计图三屏写：
 * 01 选择模型（当前卡/供应商卡/添加虚线卡/本月用量）
 * 02 模型列表（搜索/筛选 chips/按供应商分组展开收起/选中勾收藏星）
 * 03 模型组映射（智能路由奶油卡/映射规则/添加虚线/保存蓝按钮）
 * 底部导航仍是对话/事项/文件/信息茧房/我的五页，模型与 Key 只在本页内分段与卡片。
 * 数据真接现有供应商/模型/Key 脱敏/拉取列表/映射保存/本地记账；
 * 接口不返回上下文与价格，显示「—」不编造；调用次数用本地记账。
 */

private val Cream = Color(0xFFFFF1DC)
private val CreamStroke = Color(0xFFF3D9AE)
private val Amber = Color(0xFFD98A1F)
private val Navy = Color(0xFF1B2A4A)

private fun groupLabel(g: String) = when (g) {
    "local" -> "本机"; "free" -> "免费"; "official" -> "官方"; else -> "自定义"
}

@Composable
private fun TagPill(text: String, fg: Color, bg: Color) {
    Row(Modifier.clip(RoundedCornerShape(50)).background(bg)
        .padding(horizontal = 9.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(6.dp).clip(CircleShape).background(fg))
        Spacer(Modifier.width(5.dp))
        Text(text, color = fg, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun MetaTag(text: String) {
    Box(Modifier.clip(RoundedCornerShape(8.dp)).background(OmegaTokens.Glass.copy(alpha = 0.75f))
        .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(8.dp))
        .padding(horizontal = 8.dp, vertical = 3.dp)) {
        Text(text, color = OmegaTokens.Muted, fontSize = 11.sp)
    }
}

@Composable
private fun ProviderAvatar(name: String, active: Boolean = false, sizeDp: Int = 46) {
    val tints = listOf(
        Color(0xFFE8F1FF) to Color(0xFF2E7CF6), Color(0xFFFFEFE3) to Color(0xFFD98A1F),
        Color(0xFFE6F6F0) to Color(0xFF0E9F7A), Color(0xFFF3E9FF) to Color(0xFF7C5CFC),
        Color(0xFFFFEAF1) to Color(0xFFE85D8A), Color(0xFFFFF6EA) to Color(0xFFB07A2A))
    val (bg, fg) = tints[(name.hashCode().mod(tints.size))]
    Box(Modifier.size(sizeDp.dp).clip(RoundedCornerShape((sizeDp * 0.32f).dp))
        .background(if (active) Brush.linearGradient(listOf(Navy, OmegaTokens.Accent))
            else Brush.linearGradient(listOf(bg, Color.White)))
        .border(1.dp, Color.White.copy(alpha = 0.85f), RoundedCornerShape((sizeDp * 0.32f).dp)),
        contentAlignment = Alignment.Center) {
        Text(ModelCatalog.initials(name), color = if (active) Color.White else fg,
            fontSize = (sizeDp * 0.36f).sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun CheckCircle() {
    Box(Modifier.size(26.dp).clip(CircleShape).background(OmegaTokens.Accent)
        .semantics { contentDescription = "已选中" }, contentAlignment = Alignment.Center) {
        OmegaIcon(OmegaIconKind.Check, Color.White, 16)
    }
}

@Composable
private fun StarToggle(fav: Boolean, onClick: () -> Unit) {
    Canvas(Modifier.size(28.dp).clickable { onClick() }
        .semantics { contentDescription = if (fav) "取消收藏" else "收藏模型" }) {
        val w = size.width; val h = size.height
        val p = Path()
        for (i in 0 until 10) {
            val r = if (i % 2 == 0) w * 0.42f else w * 0.18f
            val a = Math.toRadians(-90.0 + i * 36.0)
            val x = w / 2 + (r * kotlin.math.cos(a)).toFloat()
            val y = h / 2 + (r * kotlin.math.sin(a)).toFloat()
            if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
        }
        p.close()
        if (fav) drawPath(p, Amber) else drawPath(p, OmegaTokens.Muted, style = Stroke(w * 0.07f))
    }
}

@Composable
private fun SmallBtn(label: String, primary: Boolean = false, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(modifier.heightIn(min = 40.dp).clip(RoundedCornerShape(12.dp))
        .background(if (primary) FixedAssets.PrimaryBrush else androidx.compose.ui.graphics.SolidColor(OmegaTokens.Glass.copy(alpha = 0.85f)))
        .border(1.dp, if (primary) OmegaTokens.Accent else OmegaTokens.Stroke, RoundedCornerShape(12.dp))
        .clickable { onClick() }.padding(horizontal = 10.dp, vertical = 9.dp)
        .semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
        Text(label, color = if (primary) Color.White else OmegaTokens.Ink,
            fontSize = 13.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun DashedCard(title: String, sub: String, expanded: Boolean, onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit = {}) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp))
        .background(OmegaTokens.Glass.copy(alpha = 0.55f))
        .drawBehind {
            drawRoundRect(OmegaTokens.Accent.copy(alpha = 0.45f),
                cornerRadius = CornerRadius(18.dp.toPx(), 18.dp.toPx()),
                style = Stroke(1.4.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f))))
        }
        .clickable { if (!expanded) onToggle() }
        .padding(horizontal = 16.dp, vertical = 14.dp)
        .semantics { contentDescription = title },
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(30.dp).clip(CircleShape).background(OmegaTokens.Accent.copy(alpha = 0.10f)),
                contentAlignment = Alignment.Center) {
                Text("+", color = OmegaTokens.Accent, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = OmegaTokens.Ink, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Text(sub, color = OmegaTokens.Muted, fontSize = 12.sp)
            }
            Text(if (expanded) "收起 ⌄" else "›", color = OmegaTokens.Muted, fontSize = 16.sp,
                modifier = Modifier.clickable { onToggle() }.padding(6.dp))
        }
        if (expanded) content()
    }
}

@Composable
fun ModelScreen(vm: MainViewModel) {
    var tab by remember { mutableIntStateOf(0) }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    var keyInput by remember { mutableStateOf("") }
    var showKey by remember { mutableStateOf(false) }
    var manage by remember { mutableStateOf(false) }
    var editId by remember { mutableStateOf<String?>(null) }
    var showAdd by remember { mutableStateOf(false) }
    var showUsageDetail by remember { mutableStateOf(false) }
    var modelQuery by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("全部") }
    var providerFilter by remember { mutableStateOf("全部") }
    var manualModel by remember { mutableStateOf("") }
    val modelIds by vm.modelIds.collectAsState()
    val modelNote by vm.modelNote.collectAsState()
    val gatewayOk by vm.gatewayOk.collectAsState()
    LaunchedEffect(Unit) { vm.checkGateway() }
    val ctx = LocalContext.current
    val prefs = remember { ctx.getSharedPreferences("omega_model_ui", Context.MODE_PRIVATE) }
    var favorites by remember { mutableStateOf(prefs.getStringSet("favorites", emptySet()) ?: emptySet()) }
    var smartRouting by remember { mutableStateOf(prefs.getBoolean("smart_routing", true)) }
    var lastSaved by remember { mutableStateOf(prefs.getLong("mapping_saved_at", 0L)) }
    val collapsed = remember { mutableStateMapOf<String, Boolean>() }
    val showOld = remember { mutableStateMapOf<String, Boolean>() }
    val ruleEnabled = remember { mutableStateMapOf<String, Boolean>() }
    val mainTexts = remember { mutableStateMapOf<String, String>() }
    val p1Texts = remember { mutableStateMapOf<String, String>() }
    val p2Texts = remember { mutableStateMapOf<String, String>() }
    var customScenes by remember {
        mutableStateOf((prefs.getString("custom_scenes", "") ?: "")
            .split("\n").filter { it.isNotBlank() })
    }
    var showAddScene by remember { mutableStateOf(false) }
    var newSceneName by remember { mutableStateOf("") }
    var newSceneModel by remember { mutableStateOf("") }

    val current = remember(refresh) { vm.currentProvider() }
    val providers = remember(refresh) { vm.providerList() }
    val hasKey = remember(refresh) { vm.hasKey(vm.providerName) }
    val counts = remember(refresh, modelNote) { vm.usageStore.providerCounts() }
    val modelUse = remember(refresh, modelNote) { vm.usageStore.modelCounts() }
    val monthCalls = remember(refresh, modelNote) { vm.usageStore.monthCount() }
    val totalCalls = counts.values.sum()
    val connected = providers.count { vm.hasKey(it.name) || it.auth == "none" }
    val loading = modelNote.contains("正在") || modelNote.contains("拉取中")

    fun saveMapping() {
        ModelCatalog.groupSeeds.forEach { (g, _) ->
            mainTexts[g]?.takeIf { it.isNotBlank() }?.let { vm.setGroupModel(g, it.trim()) }
            prefs.edit()
                .putBoolean("rule_on_$g", ruleEnabled[g] ?: true)
                .putString("rule_p1_$g", p1Texts[g] ?: "")
                .putString("rule_p2_$g", p2Texts[g] ?: "")
                .apply()
        }
        prefs.edit().putBoolean("smart_routing", smartRouting)
            .putLong("mapping_saved_at", System.currentTimeMillis()).apply()
        lastSaved = System.currentTimeMillis()
        note = "映射已保存。智能路由" + if (smartRouting) "开启" else "关闭" + "，点「使用该组」立即切换当前模型。"
        refresh++
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        // 页内分段：模型/Key 只在这里，不进底部导航
        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(OmegaTokens.GlassStrong)
            .padding(4.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            listOf("选择模型", "模型列表", "模型组映射").forEachIndexed { i, label ->
                Box(Modifier.weight(1f).clip(RoundedCornerShape(11.dp))
                    .background(if (tab == i) OmegaTokens.Glass else Color.Transparent)
                    .border(1.dp, if (tab == i) OmegaTokens.Stroke else Color.Transparent, RoundedCornerShape(11.dp))
                    .clickable { tab = i }.padding(vertical = 9.dp)
                    .semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
                    Text(label, color = if (tab == i) OmegaTokens.Accent else OmegaTokens.Muted,
                        fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        if (loading) LoadingRow(modelNote)
        else if (modelNote.isNotBlank()) NoteBar(modelNote, modelNote.contains("失败") || modelNote.contains("连不上"))
        NoteBar(note)

        when (tab) {
            0 -> {
                PageHero("选择模型", "为每次调用，选择最合适的 AI 能力", "模型与供应商")
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(Modifier.weight(1f)) {
                        OmegaTextField(modelQuery, { modelQuery = it }, "搜索模型名称 / ID")
                    }
                    Box(Modifier.size(48.dp).clip(RoundedCornerShape(14.dp))
                        .background(FixedAssets.PrimaryBrush)
                        .clickable { tab = 1 }
                        .semantics { contentDescription = "搜索模型" }, contentAlignment = Alignment.Center) {
                        OmegaIcon(OmegaIconKind.FindMemory, Color.White, 22)
                    }
                }
                Row(Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("全部", "推荐", "已接入", "免费", "官方", "自定义").forEach { f ->
                        val on = providerFilter == f
                        Box(Modifier.clip(RoundedCornerShape(50))
                            .background(if (on) FixedAssets.PrimaryBrush
                                else androidx.compose.ui.graphics.SolidColor(OmegaTokens.Glass))
                            .border(1.dp, if (on) OmegaTokens.Accent else OmegaTokens.Stroke, RoundedCornerShape(50))
                            .clickable { providerFilter = f }.padding(horizontal = 15.dp, vertical = 7.dp)
                            .semantics { contentDescription = "筛选供应商 " + f }) {
                            Text(f, color = if (on) Color.White else OmegaTokens.Muted,
                                fontSize = 13.sp, fontWeight = if (on) FontWeight.Bold else FontWeight.Medium)
                        }
                    }
                }
                // 当前使用浅蓝渐变大卡
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp))
                    .background(Brush.linearGradient(listOf(
                        OmegaTokens.Accent.copy(alpha = 0.10f), OmegaTokens.Accent.copy(alpha = 0.24f))))
                    .border(1.dp, OmegaTokens.Accent.copy(alpha = 0.35f), RoundedCornerShape(22.dp))
                    .padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TagPill("当前使用", OmegaTokens.Accent, OmegaTokens.Glass.copy(alpha = 0.8f))
                        Spacer(Modifier.weight(1f))
                        TagPill(when (gatewayOk) { true -> "已连通"; false -> "未连通"; else -> "检查中" }, if (gatewayOk == true) OmegaTokens.Mint else Color(0xFFD64545), OmegaTokens.Glass.copy(alpha = 0.8f))
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        ProviderAvatar(vm.providerName, active = true, sizeDp = 50)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(vm.model, color = OmegaTokens.Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(vm.providerName + " · " + groupLabel(current?.group ?: "custom") +
                                " · " + (current?.protocol ?: "openai"),
                                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                            Text(vm.gateway, color = OmegaTokens.Muted, fontSize = 11.sp, maxLines = 1)
                        }
                        Image(painterResource(R.drawable.bun_wave), contentDescription = "包子",
                            contentScale = ContentScale.Fit, modifier = Modifier.size(78.dp))
                        CheckCircle()
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("本月调用 $monthCalls 次", color = OmegaTokens.Muted, fontSize = 12.sp)
                        Spacer(Modifier.weight(1f))
                        Text("额度 —", color = OmegaTokens.Muted, fontSize = 12.sp)
                    }
                    ProgressBar(if (totalCalls > 0) monthCalls.toFloat() / totalCalls else 0f,
                        color = OmegaTokens.Accent)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        MetaTag("上下文 —")
                        MetaTag("价格 —")
                        MetaTag(when (current?.group) { "local" -> "本机网关"; "free" -> "免费层"; "official" -> "官方接口"; else -> "自定义接口" })
                        MetaTag(if (hasKey) vm.maskedKey() else if (current?.auth == "none") "免 Key" else "Key 未填")
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SmallBtn(if (loading) "拉取中…" else "拉取模型", primary = true, modifier = Modifier.weight(1f)) { vm.fetchModels() }
                        SmallBtn("测试连接", modifier = Modifier.weight(1f)) { vm.testModel(); note = "正在测试连接，结果在对话页。" }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SmallBtn("查用量", modifier = Modifier.weight(1f)) { vm.usageInfo() }
                        SmallBtn("Key 管理", modifier = Modifier.weight(1f)) { showKey = !showKey }
                    }
                    if (showKey || (!hasKey && current?.auth != "none")) {
                        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                            Text(if (hasKey) "Key 已填：" + vm.maskedKey() + "，只存本机脱敏显示"
                                else "还没填 Key。Magpie 本机网关可不填，其他供应商需要 Key。",
                                color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 17.sp)
                            OmegaTextField(keyInput, { keyInput = it }, "填 Key（保存后清空输入框）")
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                SmallBtn("保存 Key", primary = true, modifier = Modifier.weight(1f)) {
                                    if (keyInput.isBlank()) note = "先填 Key，再保存。"
                                    else { vm.setApiKey(keyInput); keyInput = ""; note = "Key 已保存到本机。"; refresh++ }
                                }
                                if (!current?.keyUrl.isNullOrBlank()) {
                                    SmallBtn("去拿 Key", modifier = Modifier.weight(1f)) {
                                        try { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(current!!.keyUrl))) }
                                        catch (e: Exception) { note = "打不开：${e.message}" }
                                    }
                                }
                            }
                        }
                    }
                }
                // 供应商
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("供应商", color = OmegaTokens.Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(8.dp))
                    Text("$connected 个已接入 · 共 ${providers.size} 个", color = OmegaTokens.Muted, fontSize = 12.sp)
                    Spacer(Modifier.weight(1f))
                    Text(if (manage) "完成" else "管理 ›", color = OmegaTokens.Accent, fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.clickable { manage = !manage }.padding(6.dp)
                            .semantics { contentDescription = "管理供应商" })
                }
                // 供应商管理分组不乱：正在使用 / 已接入 / 免费 / 官方 / 自定义，组内已填 Key 在前
                val rest = providers.filter { it.name != vm.providerName }
                val sections = listOf(
                    "正在使用" to providers.filter { it.name == vm.providerName },
                    "已接入" to rest.filter { vm.hasKey(it.name) || it.auth == "none" },
                    "免费供应商" to rest.filter { !vm.hasKey(it.name) && it.auth != "none" && it.group == "free" },
                    "官方供应商" to rest.filter { !vm.hasKey(it.name) && it.auth != "none" && it.group == "official" },
                    "自定义供应商" to rest.filter { !vm.hasKey(it.name) && it.auth != "none" && it.group != "free" && it.group != "official" },
                )
                val shownSections = when (providerFilter) {
                    "推荐" -> listOf("推荐" to providers.filter { it.id == "magpie" })
                    "已接入" -> sections.filter { it.first == "正在使用" || it.first == "已接入" }
                    "免费" -> sections.filter { it.first == "免费供应商" }
                    "官方" -> sections.filter { it.first == "官方供应商" }
                    "自定义" -> sections.filter { it.first == "自定义供应商" }
                    else -> sections
                }
                if (shownSections.all { it.second.isEmpty() })
                    EmptyState(OmegaIconKind.Model, "这个分类还没有供应商",
                        "换个筛选，或在下面添加供应商。", "看全部") { providerFilter = "全部" }
                shownSections.forEach { (secTitle, secList) ->
                  if (secList.isNotEmpty()) {
                    Row(verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(start = 4.dp, top = 4.dp)) {
                        Text(secTitle, color = OmegaTokens.Muted, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(6.dp))
                        Box(Modifier.clip(RoundedCornerShape(50)).background(OmegaTokens.GlassStrong)
                            .padding(horizontal = 7.dp, vertical = 1.dp)) {
                            Text(secList.size.toString(), color = OmegaTokens.Muted, fontSize = 11.sp)
                        }
                    }
                    secList.sortedWith(compareByDescending<Provider> { vm.hasKey(it.name) }.thenBy { it.name }).forEach { p ->
                    val active = p.name == vm.providerName
                    val pHasKey = vm.hasKey(p.name)
                    val modelCount = if (active && modelIds.isNotEmpty()) modelIds.size else p.models.size
                    Column(Modifier.fillMaxWidth().commercialCard(20)
                        .border(1.dp, if (active) OmegaTokens.Accent.copy(alpha = 0.55f) else OmegaTokens.Stroke,
                            RoundedCornerShape(20.dp))
                        .clickable {
                            if (!active) { vm.useProvider(p); note = "已切换供应商：${p.name}"; refresh++ }
                        }
                        .padding(14.dp)
                        .semantics { contentDescription = p.name + if (active) "，正在使用" else "，点选切换" },
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            ProviderAvatar(p.name, active = active)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(p.name, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                Text((if (modelCount > 0) "$modelCount 个模型" else "模型待拉取") + " · " +
                                    if (p.id == "magpie") "推荐" else groupLabel(p.group),
                                    color = OmegaTokens.Muted, fontSize = 12.sp)
                                Text("Key " + vm.maskedKeyFor(p.name).removePrefix("已填 Key ").removePrefix("已填 Key"),
                                    color = OmegaTokens.Muted, fontSize = 12.sp)
                            }
                            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                when {
                                    pHasKey -> TagPill("Key 正常", OmegaTokens.Mint, OmegaTokens.Mint.copy(alpha = 0.10f))
                                    p.auth == "none" -> TagPill("免 Key", OmegaTokens.Mint, OmegaTokens.Mint.copy(alpha = 0.10f))
                                    else -> TagPill("Key 未填", Amber, Amber.copy(alpha = 0.12f))
                                }
                                Text(ModelCatalog.formatCount(counts[p.name] ?: 0) + " 次调用",
                                    color = OmegaTokens.Muted, fontSize = 12.sp)
                                if (active) Box(Modifier.clip(RoundedCornerShape(50))
                                    .border(1.dp, OmegaTokens.Accent.copy(alpha = 0.5f), RoundedCornerShape(50))
                                    .padding(horizontal = 9.dp, vertical = 3.dp)) {
                                    Text("正在使用", color = OmegaTokens.Accent, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                                }
                            }
                            Text("›", color = OmegaTokens.Muted, fontSize = 20.sp,
                                modifier = Modifier.clickable { editId = if (editId == p.id) null else p.id }
                                    .padding(horizontal = 6.dp, vertical = 10.dp)
                                    .semantics { contentDescription = "编辑 " + p.name })
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("用量 " + if (totalCalls > 0)
                                ModelCatalog.formatCount(counts[p.name] ?: 0) + " 次 · 占 " +
                                    ((counts[p.name] ?: 0) * 100 / totalCalls) + "%" else "—",
                                color = OmegaTokens.Muted, fontSize = 11.sp)
                            Spacer(Modifier.weight(1f))
                            Text("额度 —", color = OmegaTokens.Muted, fontSize = 11.sp)
                        }
                        ProgressBar(if (totalCalls > 0)
                            (counts[p.name] ?: 0).toFloat() / totalCalls else 0f,
                            color = if (active) OmegaTokens.Accent else OmegaTokens.Mint)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            SmallBtn(if (active) "正在使用" else "切换", primary = !active, modifier = Modifier.weight(1f)) {
                                if (!active) { vm.useProvider(p); note = "已切换供应商：${p.name}"; refresh++ }
                            }
                            SmallBtn(if (loading && active) "拉取中…" else "拉取模型", modifier = Modifier.weight(1f)) {
                                if (!active) { vm.useProvider(p); refresh++ }
                                vm.fetchModels()
                            }
                            if (manage) SmallBtn(if (editId == p.id) "收起编辑" else "编辑", modifier = Modifier.weight(1f)) {
                                editId = if (editId == p.id) null else p.id
                            }
                        }
                        if (editId == p.id) ProviderEditForm(vm, p, ctx,
                            onDone = { editId = null; refresh++ },
                            onUse = { vm.useProvider(p); note = "已切换供应商：${p.name}"; refresh++ })
                    }
                }
                  }
                }
                DashedCard("添加供应商", "支持 OpenAI 兼容接口", showAdd, { showAdd = !showAdd }) {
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
                            newName = ""; newUrl = ""; newModel = ""; showAdd = false
                            refresh++; note = "供应商已添加。"
                        } else note = "名字和地址都要填。"
                    }
                }
                // 本月用量
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(OmegaTokens.Glass)
                    .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(18.dp)).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(40.dp).clip(RoundedCornerShape(13.dp)).background(Cream),
                            contentAlignment = Alignment.Center) {
                            OmegaIcon(OmegaIconKind.Ledger, Amber, 22)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("本月用量", color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text("共 $monthCalls 次调用（本地记账）", color = OmegaTokens.Muted, fontSize = 12.sp)
                        }
                        Text(if (showUsageDetail) "收起" else "查看详情 ›", color = OmegaTokens.Accent,
                            fontSize = 13.sp, modifier = Modifier.clickable { showUsageDetail = !showUsageDetail }
                                .padding(6.dp).semantics { contentDescription = "用量详情" })
                    }
                    val frac = if (totalCalls > 0) monthCalls.toFloat() / totalCalls else 0f
                    ProgressBar(frac, color = OmegaTokens.Pink)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("额度 — · 本月占全部 " + (frac * 100).toInt() + "%",
                            color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.weight(1f))
                        Box(Modifier.clip(RoundedCornerShape(8.dp)).background(Cream)
                            .padding(horizontal = 8.dp, vertical = 3.dp)) {
                            Text("金额 —", color = Amber, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                    if (showUsageDetail) vm.usageStore.summary().forEach {
                        Text(it, color = OmegaTokens.Ink, fontSize = 13.sp, lineHeight = 19.sp)
                    }
                }
            }
            1 -> {
                PageHero("模型列表", "搜索、筛选并快速切换模型", "分组推荐")
                StatRow(listOf(
                    Triple("供应商", "${providers.size} 个", "$connected 个已接入"),
                    Triple("当前已拉取", if (modelIds.isEmpty()) "—" else "${modelIds.size} 个", vm.providerName),
                    Triple("收藏", "${favorites.size} 个", "收藏在前")))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(Modifier.weight(1f)) {
                        OmegaTextField(modelQuery, { modelQuery = it }, "搜索模型名称 / ID")
                    }
                    Box(Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(FixedAssets.PrimaryBrush)
                        .clickable { vm.fetchModels() }
                        .semantics { contentDescription = "拉取模型列表" }, contentAlignment = Alignment.Center) {
                        OmegaIcon(OmegaIconKind.FindMemory, Color.White, 22)
                    }
                }
                Row(Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("全部", "推荐", "最新", "多模态", "推理", "代码", "低价").forEach { f ->
                        val on = filter == f
                        Box(Modifier.clip(RoundedCornerShape(50))
                            .background(if (on) FixedAssets.PrimaryBrush
                                else androidx.compose.ui.graphics.SolidColor(OmegaTokens.Glass))
                            .border(1.dp, if (on) OmegaTokens.Accent else OmegaTokens.Stroke, RoundedCornerShape(50))
                            .clickable { filter = f }.padding(horizontal = 16.dp, vertical = 8.dp)
                            .semantics { contentDescription = "筛选 " + f }) {
                            Text(f, color = if (on) Color.White else OmegaTokens.Muted,
                                fontSize = 13.sp, fontWeight = if (on) FontWeight.Bold else FontWeight.Medium)
                        }
                    }
                }
                Text("收藏/常用/新版在前，旧模型默认折叠；聚合供应商按来源分子组。分类按模型名识别，上下文与价格接口不返回，显示 —。",
                    color = OmegaTokens.Muted, fontSize = 11.sp)
                // 按供应商分组：当前供应商用拉取列表，其余用预置参考
                data class Group(val p: Provider, val models: List<String>, val source: String)
                val groups = providers.sortedByDescending { it.name == vm.providerName }.map { p ->
                    if (p.name == vm.providerName && modelIds.isNotEmpty())
                        Group(p, modelIds, "接口拉取")
                    else Group(p, p.models, "预置参考")
                }
                var shownTotal = 0
                var anyShown = false
                groups.forEach { g ->
                    val shown = g.models.filter { id ->
                        (modelQuery.isBlank() || id.contains(modelQuery, true)) &&
                            ModelCatalog.matchesFilter(id, filter,
                                id == g.p.defaultModel || id == vm.model || favorites.contains(g.p.name + "|" + id))
                    }
                    if (shown.isEmpty() && (modelQuery.isNotBlank() || filter != "全部")) return@forEach
                    anyShown = true
                    shownTotal += shown.size
                    val isCollapsed = collapsed[g.p.id] ?: false
                    Row(verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { collapsed[g.p.id] = !isCollapsed }
                            .padding(vertical = 2.dp)
                            .semantics { contentDescription = g.p.name + "分组" }) {
                        ProviderAvatar(g.p.name, sizeDp = 34)
                        Spacer(Modifier.width(10.dp))
                        Text(g.p.name, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(8.dp))
                        Box(Modifier.clip(RoundedCornerShape(50)).background(OmegaTokens.GlassStrong)
                            .padding(horizontal = 8.dp, vertical = 2.dp)) {
                            Text(shown.size.toString(), color = OmegaTokens.Muted, fontSize = 11.sp)
                        }
                        Spacer(Modifier.weight(1f))
                        Text(if (isCollapsed) "展开 ›" else "收起 ⌄", color = OmegaTokens.Accent, fontSize = 13.sp)
                    }
                    if (!isCollapsed) {
                        if (shown.isEmpty()) {
                            EmptyState(OmegaIconKind.Model, "这个供应商还没拉到模型",
                                "切到它再拉取，或手动填模型名。", "切换并拉取") {
                                vm.useProvider(g.p); refresh++; vm.fetchModels()
                            }
                        } else {
                            val searching = modelQuery.isNotBlank() || filter != "全部"
                            val sortedShown = shown.sortedWith(
                                compareByDescending<String> { id ->
                                    ModelCatalog.modelRank(id,
                                        favorites.contains(g.p.name + "|" + id),
                                        g.p.name == vm.providerName && id == vm.model,
                                        id == g.p.defaultModel, modelUse[id] ?: 0)
                                }.thenBy { it.lowercase() })
                            val pick: (String) -> Unit = { id ->
                                if (g.p.name != vm.providerName) vm.useProvider(g.p)
                                vm.pickModel(id); refresh++
                                note = "已切换到 ${g.p.name} / $id"
                            }
                            val fav: (String) -> Unit = { id ->
                                val k = g.p.name + "|" + id
                                favorites = if (favorites.contains(k)) favorites - k else favorites + k
                                prefs.edit().putStringSet("favorites", favorites).apply()
                            }
                            if (ModelCatalog.isAggregator(g.p)) {
                                // 聚合供应商（Magpie 等）按模型名前缀/来源分子供应商分组
                                val subs = sortedShown.groupBy { ModelCatalog.sourceOf(it) }
                                    .entries.sortedWith(compareBy<Map.Entry<String, List<String>>> {
                                        it.key == "其他来源"
                                    }.thenByDescending { it.value.size }.thenBy { it.key })
                                subs.forEach { (src, models) ->
                                    Row(verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(start = 14.dp, top = 2.dp)) {
                                        Text(src, color = OmegaTokens.Ink, fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold)
                                        Spacer(Modifier.width(6.dp))
                                        Box(Modifier.clip(RoundedCornerShape(50))
                                            .background(Cream).padding(horizontal = 7.dp, vertical = 1.dp)) {
                                            Text(models.size.toString() + " 个", color = Amber, fontSize = 11.sp)
                                        }
                                        Spacer(Modifier.width(6.dp))
                                        Text("聚合来源", color = OmegaTokens.Muted, fontSize = 11.sp)
                                    }
                                    val fresh = if (searching) models else models.filter { !ModelCatalog.isOldModel(it) }
                                    val oldModels = if (searching) emptyList() else models.filter { ModelCatalog.isOldModel(it) }
                                    if (fresh.isNotEmpty()) ModelListCard(g.p, fresh, vm.providerName, vm.model,
                                        favorites, g.source, pick, fav)
                                    if (oldModels.isNotEmpty()) {
                                        val k = g.p.id + "|" + src
                                        OldFoldRow(oldModels.size, showOld[k] ?: false) { showOld[k] = !(showOld[k] ?: false) }
                                        if (showOld[k] == true) ModelListCard(g.p, oldModels, vm.providerName,
                                            vm.model, favorites, g.source, pick, fav)
                                    }
                                }
                            } else {
                                val fresh = if (searching) sortedShown
                                    else sortedShown.filter { !ModelCatalog.isOldModel(it) }
                                val oldModels = if (searching) emptyList()
                                    else sortedShown.filter { ModelCatalog.isOldModel(it) }
                                if (fresh.isNotEmpty()) ModelListCard(g.p, fresh, vm.providerName, vm.model,
                                    favorites, g.source, pick, fav)
                                if (oldModels.isNotEmpty()) {
                                    OldFoldRow(oldModels.size, showOld[g.p.id] ?: false) {
                                        showOld[g.p.id] = !(showOld[g.p.id] ?: false)
                                    }
                                    if (showOld[g.p.id] == true) ModelListCard(g.p, oldModels, vm.providerName,
                                        vm.model, favorites, g.source, pick, fav)
                                }
                            }
                        }
                    }
                }
                if (!anyShown) EmptyState(OmegaIconKind.FindMemory, "没搜到这个模型",
                    "换个关键词，或清空搜索与筛选看全部。", "清空搜索筛选") {
                    modelQuery = ""; filter = "全部"
                }
                Text("已加载全部 $shownTotal 个模型", color = OmegaTokens.Muted, fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally))
                SectionCard("手动填模型", "拉不到列表时直接填模型名", OmegaIconKind.Input) {
                    OmegaTextField(manualModel, { manualModel = it }, "模型名")
                    SecondaryButton("设为当前模型", Modifier.fillMaxWidth()) {
                        if (manualModel.isNotBlank()) {
                            vm.pickModel(manualModel.trim()); refresh++
                            note = "已切换模型：${manualModel.trim()}"
                        } else note = "先填模型名。"
                    }
                }
            }
            else -> {
                PageHero("模型组映射", "将模型组绑定到不同场景，自动路由", "智能路由")
                // 智能路由奶油暖色卡
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
                    .background(Brush.linearGradient(listOf(Cream, Color(0xFFFFE7C7))))
                    .border(1.dp, CreamStroke, RoundedCornerShape(20.dp)).padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (smartRouting) "智能路由已开启" else "智能路由已关闭",
                            color = Color(0xFF4A3421), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(if (smartRouting) "按场景自动选择最优模型，节省成本与等待时间"
                            else "关闭后按当前模型调用，映射规则保留不删",
                            color = Color(0xFF8A6A45), fontSize = 12.sp, lineHeight = 17.sp)
                    }
                    Image(painterResource(R.drawable.bun_wave), contentDescription = "包子",
                        contentScale = ContentScale.Fit, modifier = Modifier.size(64.dp))
                    Spacer(Modifier.width(8.dp))
                    OmegaSwitch(smartRouting, onCheckedChange = {
                        smartRouting = it
                        prefs.edit().putBoolean("smart_routing", it).apply()
                    })
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("映射规则", color = OmegaTokens.Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(8.dp))
                    Text("${ModelCatalog.groupSeeds.size + customScenes.size} 条规则",
                        color = OmegaTokens.Muted, fontSize = 12.sp)
                    Spacer(Modifier.weight(1f))
                    Box(Modifier.clip(RoundedCornerShape(50)).background(OmegaTokens.Accent.copy(alpha = 0.10f))
                        .clickable { showAddScene = true }.padding(horizontal = 13.dp, vertical = 7.dp)
                        .semantics { contentDescription = "新增映射" }) {
                        Text("+ 新增", color = OmegaTokens.Accent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
                val scenes = listOf(
                    Triple("auto", "通用对话", "日常问答 · 写作 · 总结"),
                    Triple("smart", "高级推理", "数学 · 分析 · 复杂决策"),
                    Triple("code", "代码开发", "生成 · 补全 · 审查"),
                    Triple("fast", "快速问答", "快问快答 · 低等待"),
                    Triple("vision", "看图识别", "图片理解 · OCR 整理"),
                    Triple("cheap", "省钱跑量", "批量任务 · 低成本优先"))
                val sceneIcons = mapOf("auto" to OmegaIconKind.Chat, "smart" to OmegaIconKind.Skill,
                    "code" to OmegaIconKind.Terminal, "fast" to OmegaIconKind.Clock,
                    "vision" to OmegaIconKind.ReadScreen, "cheap" to OmegaIconKind.Ledger)
                scenes.forEach { (g, scene, desc) ->
                    if (mainTexts[g] == null) {
                        mainTexts[g] = vm.groupModel(g)
                        p1Texts[g] = prefs.getString("rule_p1_$g", "") ?: ""
                        p2Texts[g] = prefs.getString("rule_p2_$g", "") ?: ""
                        ruleEnabled[g] = prefs.getBoolean("rule_on_$g", true)
                    }
                    val on = ruleEnabled[g] ?: true
                    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(OmegaTokens.Glass)
                        .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(18.dp)).padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconBadge(sceneIcons[g] ?: OmegaIconKind.Group,
                                when (g) { "smart" -> Amber; "code" -> Color(0xFF7C5CFC)
                                    "fast" -> OmegaTokens.Mint; "vision" -> OmegaTokens.Pink
                                    "cheap" -> Color(0xFF0E9F7A); else -> OmegaTokens.Accent })
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(scene + " · " + g, color = OmegaTokens.Ink, fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold)
                                Text(desc, color = OmegaTokens.Muted, fontSize = 12.sp)
                            }
                            OmegaSwitch(on, onCheckedChange = { ruleEnabled[g] = it })
                        }
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Column(Modifier.weight(1.1f)) {
                                OmegaTextField(mainTexts[g] ?: "", { mainTexts[g] = it }, "主模型")
                            }
                            Text("→", color = OmegaTokens.Muted, fontSize = 18.sp,
                                modifier = Modifier.padding(top = 18.dp))
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Box(Modifier.weight(1f)) {
                                        OmegaTextField(p1Texts[g] ?: "", { p1Texts[g] = it }, "备用")
                                    }
                                    TagPill("P1", OmegaTokens.Accent, OmegaTokens.Accent.copy(alpha = 0.10f))
                                }
                                Row(verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Box(Modifier.weight(1f)) {
                                        OmegaTextField(p2Texts[g] ?: "", { p2Texts[g] = it }, "备用二")
                                    }
                                    TagPill("P2", OmegaTokens.Muted, OmegaTokens.GlassStrong)
                                }
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(if (on) "失败自动切换 · 超时 10s" else "未启用映射",
                                color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.weight(1f))
                            SmallBtn("使用该组", primary = vm.model == (mainTexts[g] ?: "")) {
                                vm.setGroupModel(g, (mainTexts[g] ?: "").trim())
                                vm.applyGroup(g); saveMapping()
                                note = "当前模型已切到 $scene：${mainTexts[g]}。"
                            }
                        }
                    }
                }
                customScenes.forEach { line ->
                    val parts = line.split("|")
                    val scene = parts.getOrElse(0) { line }
                    val model = parts.getOrElse(1) { "" }
                    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(OmegaTokens.Glass)
                        .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(18.dp)).padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        IconBadge(OmegaIconKind.Group, Amber)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(scene, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text("自定义场景 · 主模型 $model", color = OmegaTokens.Muted, fontSize = 12.sp)
                        }
                        SmallBtn("使用") { vm.pickModel(model); refresh++; note = "已切换到 $scene：$model" }
                        Spacer(Modifier.width(8.dp))
                        SmallBtn("删除") {
                            customScenes = customScenes - line
                            prefs.edit().putString("custom_scenes", customScenes.joinToString("\n")).apply()
                        }
                    }
                }
                DashedCard("添加新映射", "创建场景与模型组合", showAddScene, { showAddScene = !showAddScene }) {
                    OmegaTextField(newSceneName, { newSceneName = it }, "场景名，如 翻译")
                    OmegaTextField(newSceneModel, { newSceneModel = it }, "主模型名")
                    PrimaryButton("添加映射", Modifier.fillMaxWidth()) {
                        if (newSceneName.isNotBlank() && newSceneModel.isNotBlank()) {
                            customScenes = customScenes + (newSceneName.trim() + "|" + newSceneModel.trim())
                            prefs.edit().putString("custom_scenes", customScenes.joinToString("\n")).apply()
                            newSceneName = ""; newSceneModel = ""; showAddScene = false
                            note = "新映射已添加，点使用立即切换。"
                        } else note = "场景名和主模型都要填。"
                    }
                }
                PrimaryButton("✓ 保存映射", Modifier.fillMaxWidth()) { saveMapping() }
                if (lastSaved > 0) Text("最后更新 " +
                    SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(Date(lastSaved)),
                    color = OmegaTokens.Muted, fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun OldFoldRow(count: Int, expanded: Boolean, onToggle: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
        .background(OmegaTokens.GlassStrong.copy(alpha = 0.6f))
        .clickable { onToggle() }.padding(horizontal = 14.dp, vertical = 11.dp)
        .semantics { contentDescription = "更多旧模型 " + count + " 个" },
        verticalAlignment = Alignment.CenterVertically) {
        Text("更多旧模型（$count）", color = OmegaTokens.Muted, fontSize = 13.sp,
            fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Text(if (expanded) "收起 ⌄" else "展开 ›", color = OmegaTokens.Accent, fontSize = 13.sp)
    }
}

@Composable
private fun ModelListCard(p: Provider, models: List<String>, currentProvider: String,
    currentModel: String, favorites: Set<String>, source: String,
    onPick: (String) -> Unit, onFav: (String) -> Unit) {
    Column(Modifier.fillMaxWidth().commercialCard(20)) {
        models.take(60).forEachIndexed { i, id ->
            if (i > 0) DividerLine()
            val selected = p.name == currentProvider && id == currentModel
            val favKey = p.name + "|" + id
            Row(Modifier.fillMaxWidth()
                .background(if (selected) OmegaTokens.Accent.copy(alpha = 0.07f) else Color.Transparent)
                .clickable { onPick(id) }
                .padding(horizontal = 14.dp, vertical = 12.dp)
                .semantics { contentDescription = id + if (selected) "，当前模型" else "，点选切换" },
                verticalAlignment = Alignment.CenterVertically) {
                ProviderAvatar(p.name, active = selected, sizeDp = 42)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(id, color = OmegaTokens.Ink, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                        if (selected) TagPill("当前", OmegaTokens.Accent, OmegaTokens.Accent.copy(alpha = 0.10f))
                        else if (id == p.defaultModel) TagPill("推荐", OmegaTokens.Accent,
                            OmegaTokens.Accent.copy(alpha = 0.10f))
                        if (ModelCatalog.isOldModel(id)) TagPill("旧模型", OmegaTokens.Muted, OmegaTokens.GlassStrong)
                        else ModelCatalog.modelTags(id).firstOrNull()?.let { TagPill(it, Amber, Cream) }
                    }
                    Text(p.name + " · " + ModelCatalog.sourceOf(id) + " · " + source,
                        color = OmegaTokens.Muted, fontSize = 12.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        MetaTag("上下文 —"); MetaTag("价格 —")
                    }
                }
                if (selected) CheckCircle()
                else StarToggle(favorites.contains(favKey)) { onFav(id) }
            }
        }
        if (models.size > 60) Text("只显示前 60 个，用搜索缩小范围。",
            color = OmegaTokens.Muted, fontSize = 12.sp, modifier = Modifier.padding(14.dp))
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
