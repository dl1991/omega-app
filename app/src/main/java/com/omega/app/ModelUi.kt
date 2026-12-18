package com.omega.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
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
 * 2.15.0 模型供应商样板页（主人确认只读借 stringers 设计/动效规则翻译，不装不运行其代码）：
 * 密度层级留白照真实 App：第一屏只做当前供应商与模型、是否连通、拉取/测试；
 * 供应商按本机/免费/官方/自定义分组，正在使用置顶，一行说清名称/分组/Key 状态/默认模型/调用次数，
 * 点开才进详情改地址/Key/协议；Magpie 只当聚合入口，模型按子供应商（来源前缀）分子组，
 * 收藏/当前/常用/新版在前，旧模型默认折叠；模型组映射单独一页。
 * 底部导航不放模型/Key。旧 UI 四页、包子、过程卡不动。动效用现有弹簧（pressScale/springSpec）。
 * 未连通如实红字，不用绿点误导；接口不返回上下文与价格，不编造。
 */

private val Amber = Color(0xFFD9A45B)
private val DangerRed = Color(0xFFFF6B5E)

private fun groupLabel(g: String) = when (g) {
    "local" -> "本机"; "free" -> "免费"; "official" -> "官方"; else -> "自定义"
}

@Composable
private fun TagPill(text: String, fg: Color, bg: Color) {
    Row(Modifier.clip(RoundedCornerShape(50)).background(bg)
        .padding(horizontal = 8.dp, vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(5.dp).clip(CircleShape).background(fg))
        Spacer(Modifier.width(5.dp))
        Text(text, color = fg, fontSize = 11.sp, lineHeight = 14.sp, fontWeight = FontWeight.Medium, maxLines = 1)
    }
}

@Composable
private fun ProviderAvatar(name: String, active: Boolean = false, sizeDp: Int = 38) {
    Box(Modifier.size(sizeDp.dp).clip(RoundedCornerShape((sizeDp * 0.32f).dp))
        .background(if (active) OmegaTokens.Accent else DT.Fill)
        .border(1.dp, if (active) OmegaTokens.Accent else DT.Stroke, RoundedCornerShape((sizeDp * 0.32f).dp)),
        contentAlignment = Alignment.Center) {
        Text(ModelCatalog.initials(name), color = if (active) Color.White else DT.Secondary,
            fontSize = (sizeDp * 0.34f).sp, fontWeight = FontWeight.Bold, maxLines = 1)
    }
}

@Composable
private fun CheckCircle() {
    Box(Modifier.size(24.dp).clip(CircleShape).background(OmegaTokens.Accent)
        .semantics { contentDescription = "已选中" }, contentAlignment = Alignment.Center) {
        OmegaIcon(OmegaIconKind.Check, Color.White, 15)
    }
}

@Composable
private fun StarToggle(fav: Boolean, onClick: () -> Unit) {
    Canvas(Modifier.size(30.dp).pressScale { onClick() }
        .semantics { contentDescription = if (fav) "取消收藏" else "收藏模型" }) {
        val w = size.width; val h = size.height
        val p = Path()
        for (i in 0 until 10) {
            val r = if (i % 2 == 0) w * 0.40f else w * 0.17f
            val a = Math.toRadians(-90.0 + i * 36.0)
            val x = w / 2 + (r * kotlin.math.cos(a)).toFloat()
            val y = h / 2 + (r * kotlin.math.sin(a)).toFloat()
            if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
        }
        p.close()
        if (fav) drawPath(p, Amber) else drawPath(p, DT.Tertiary, style = Stroke(w * 0.06f))
    }
}

@Composable
private fun SmallBtn(label: String, primary: Boolean = false, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(modifier.heightIn(min = 38.dp).clip(RoundedCornerShape(12.dp))
        .background(if (primary) OmegaTokens.Accent else DT.FillSoft)
        .border(1.dp, if (primary) OmegaTokens.Accent else DT.Stroke, RoundedCornerShape(12.dp))
        .pressScale { onClick() }.padding(horizontal = 10.dp, vertical = 8.dp)
        .semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
        Text(label, color = if (primary) Color.White else DT.Ink,
            fontSize = 13.sp, lineHeight = 16.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}

@Composable
private fun SectionLabel(text: String, count: Int? = null) {
    Row(verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(start = 4.dp, top = 10.dp, bottom = 2.dp)) {
        Text(text, color = DT.Secondary, fontSize = 13.sp, lineHeight = 17.sp, fontWeight = FontWeight.SemiBold)
        if (count != null) {
            Spacer(Modifier.width(6.dp))
            Text(count.toString(), color = DT.Tertiary, fontSize = 12.sp, lineHeight = 16.sp)
        }
    }
}

@Composable
private fun DashedCard(title: String, sub: String, expanded: Boolean, onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit = {}) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp))
        .background(DT.Card.copy(alpha = 0.45f))
        .drawBehind {
            drawRoundRect(OmegaTokens.Accent.copy(alpha = 0.40f),
                cornerRadius = CornerRadius(18.dp.toPx(), 18.dp.toPx()),
                style = Stroke(1.2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f))))
        }
        .padding(horizontal = 14.dp, vertical = 12.dp)
        .semantics { contentDescription = title },
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().pressScale { onToggle() }) {
            Box(Modifier.size(28.dp).clip(CircleShape).background(OmegaTokens.Accent.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center) {
                Text("+", color = OmegaTokens.Accent, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(11.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = DT.Ink, fontSize = 15.sp, lineHeight = 19.sp, fontWeight = FontWeight.SemiBold)
                Text(sub, color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp)
            }
            Text(if (expanded) "收起" else "展开", color = DT.Tertiary, fontSize = 12.sp)
        }
        AnimatedVisibility(expanded,
            enter = expandVertically(FusionMotion.springSpec()) + fadeIn(tween(200)),
            exit = shrinkVertically(FusionMotion.springSpec()) + fadeOut(tween(150))) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { content() }
        }
    }
}

@Composable
fun ModelScreen(vm: MainViewModel) {
    var tab by remember { mutableIntStateOf(0) }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    var editId by remember { mutableStateOf<String?>(null) }
    var showAdd by remember { mutableStateOf(false) }
    var showUsageDetail by remember { mutableStateOf(false) }
    var modelQuery by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("全部") }
    var manualModel by remember { mutableStateOf("") }
    val modelIds by vm.modelIds.collectAsState()
    val modelNote by vm.modelNote.collectAsState()
    val gatewayOk by vm.gatewayOk.collectAsState()
    val gatewayNote by vm.gatewayNote.collectAsState()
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
    val counts = remember(refresh, modelNote) { vm.usageStore.providerCounts() }
    val modelUse = remember(refresh, modelNote) { vm.usageStore.modelCounts() }
    val monthCalls = remember(refresh, modelNote) { vm.usageStore.monthCount() }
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
        .padding(horizontal = DT.PagePad, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Column(Modifier.padding(top = 6.dp)) {
            Text(listOf("模型与供应商", "模型列表", "模型组映射")[tab], color = DT.Ink,
                fontSize = DT.PageTitle, lineHeight = DT.PageTitleLine, fontWeight = FontWeight.Bold)
            Text(listOf("当前用谁、通不通，一眼看清", "收藏、当前、常用、新版在前，旧模型折叠",
                "自动、快速、聪明、编程、看图、省钱，主备顺序清楚")[tab],
                color = DT.Secondary, fontSize = 13.sp, lineHeight = 18.sp)
        }
        // 页内分段：模型/Key 只在这里，不进底部导航（底部仍是对话/事项/文件/信息茧房/我的）
        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(DT.FillSoft)
            .border(1.dp, DT.Stroke, RoundedCornerShape(14.dp)).padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            listOf("供应商", "模型列表", "模型组").forEachIndexed { i, label ->
                val on = tab == i
                Box(Modifier.weight(1f).clip(RoundedCornerShape(11.dp))
                    .background(if (on) DT.Selected else Color.Transparent)
                    .border(1.dp, if (on) OmegaTokens.Accent.copy(alpha = 0.55f) else Color.Transparent,
                        RoundedCornerShape(11.dp))
                    .pressScale { tab = i }.padding(vertical = 8.dp)
                    .semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
                    Text(label, color = if (on) DT.Ink else DT.Secondary,
                        fontSize = 14.sp, lineHeight = 18.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        if (loading) LoadingRow(modelNote)
        else if (modelNote.isNotBlank()) NoteBar(modelNote,
            listOf("失败", "连不上", "未连通").any { modelNote.contains(it) })
        NoteBar(note)

        when (tab) {
            0 -> {
                // 第一屏：只做当前供应商与模型、是否连通、拉取/测试
                Column(Modifier.fillMaxWidth().commercialCard(20)
                    .border(1.dp, DT.Stroke, RoundedCornerShape(20.dp))
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("当前供应商", color = DT.Tertiary, fontSize = 12.sp, lineHeight = 16.sp,
                            fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                        when (gatewayOk) {
                            true -> TagPill("已连通", OmegaTokens.Mint, OmegaTokens.Mint.copy(alpha = 0.12f))
                            false -> TagPill("未连通", DangerRed, DangerRed.copy(alpha = 0.14f))
                            else -> TagPill("检查中", DT.Secondary, DT.Fill)
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        ProviderAvatar(vm.providerName, active = true, sizeDp = 42)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(vm.model.ifBlank { "还没选模型" }, color = DT.Ink, fontSize = 20.sp,
                                lineHeight = 25.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                            Text(vm.providerName + " · " + groupLabel(current?.group ?: "custom") +
                                " · " + (current?.protocol ?: "openai"),
                                color = DT.Secondary, fontSize = 12.sp, lineHeight = 17.sp, maxLines = 1)
                        }
                        BunAvatar(40)
                    }
                    // 连通状态如实说：未连通红字，不用绿点误导
                    when (gatewayOk) {
                        true -> Text("已连通" + if (modelIds.isNotEmpty()) "，已拉到 ${modelIds.size} 个模型。" else "。",
                            color = OmegaTokens.Mint, fontSize = 13.sp, lineHeight = 18.sp,
                            fontWeight = FontWeight.SemiBold)
                        false -> Text("未连通：" + gatewayNote.removePrefix("未连通：") +
                            " 点拉取重试，或点开下面供应商改地址和 Key。",
                            color = DangerRed, fontSize = 13.sp, lineHeight = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.semantics { contentDescription = "未连通" })
                        else -> Text("正在检查连通…", color = DT.Secondary, fontSize = 13.sp, lineHeight = 18.sp)
                    }
                    Spacer(Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SmallBtn(if (loading) "拉取中…" else "拉取模型", primary = true,
                            modifier = Modifier.weight(1f)) { vm.fetchModels() }
                        SmallBtn("测试连接", modifier = Modifier.weight(1f)) {
                            vm.checkGateway(); vm.testModel()
                            note = "正在测试连接，连通状态看上方，回复在对话页。"
                        }
                    }
                }

                // 供应商：正在使用置顶，其余按本机/免费/官方/自定义分组
                val rest = providers.filter { it.name != vm.providerName }
                val sections = listOf(
                    "正在使用" to providers.filter { it.name == vm.providerName },
                    "本机" to rest.filter { it.group == "local" },
                    "免费" to rest.filter { it.group == "free" },
                    "官方" to rest.filter { it.group == "official" },
                    "自定义" to rest.filter { it.group != "local" && it.group != "free" && it.group != "official" },
                )
                sections.forEach { (secTitle, secList) ->
                    if (secList.isNotEmpty()) {
                        SectionLabel(secTitle, secList.size)
                        Column(Modifier.fillMaxWidth().commercialCard(18)
                            .border(1.dp, DT.Stroke, RoundedCornerShape(18.dp))) {
                            secList.sortedWith(
                                compareByDescending<Provider> { vm.hasKey(it.name) }.thenBy { it.name }
                            ).forEachIndexed { idx, p ->
                                if (idx > 0) DividerLine()
                                val active = p.name == vm.providerName
                                val expanded = editId == p.id
                                Column {
                                    Row(Modifier.fillMaxWidth()
                                        .background(if (active) OmegaTokens.Accent.copy(alpha = 0.07f)
                                            else Color.Transparent)
                                        .pressScale { editId = if (expanded) null else p.id }
                                        .padding(horizontal = 14.dp, vertical = 11.dp)
                                        .semantics { contentDescription = p.name + "详情" +
                                            if (active) "，正在使用" else "" },
                                        verticalAlignment = Alignment.CenterVertically) {
                                        ProviderAvatar(p.name, active = active, sizeDp = 38)
                                        Spacer(Modifier.width(11.dp))
                                        Column(Modifier.weight(1f),
                                            verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Row(verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                                                Text(p.name, color = DT.Ink, fontSize = 15.sp,
                                                    lineHeight = 19.sp, fontWeight = FontWeight.SemiBold,
                                                    maxLines = 1, modifier = Modifier.weight(1f, fill = false))
                                                Text(groupLabel(p.group), color = DT.Tertiary,
                                                    fontSize = 11.sp, lineHeight = 14.sp)
                                                if (p.id == "magpie") Text("聚合入口", color = Amber,
                                                    fontSize = 11.sp, lineHeight = 14.sp)
                                            }
                                            Text("默认 " + p.defaultModel.ifBlank { "待拉取后选" } +
                                                " · 调用 " + ModelCatalog.formatCount(counts[p.name] ?: 0) + " 次",
                                                color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp,
                                                maxLines = 1)
                                        }
                                        Spacer(Modifier.width(8.dp))
                                        when {
                                            p.auth == "none" -> TagPill("免 Key", OmegaTokens.Mint,
                                                OmegaTokens.Mint.copy(alpha = 0.10f))
                                            vm.hasKey(p.name) -> TagPill("Key 已填", OmegaTokens.Mint,
                                                OmegaTokens.Mint.copy(alpha = 0.10f))
                                            else -> TagPill("Key 未填", Amber, Amber.copy(alpha = 0.12f))
                                        }
                                        Spacer(Modifier.width(4.dp))
                                        Text(if (expanded) "⌄" else "›", color = DT.Tertiary, fontSize = 18.sp)
                                    }
                                    AnimatedVisibility(expanded,
                                        enter = expandVertically(FusionMotion.springSpec()) + fadeIn(tween(200)),
                                        exit = shrinkVertically(FusionMotion.springSpec()) + fadeOut(tween(150))) {
                                        Column(Modifier.padding(horizontal = 14.dp)
                                            .padding(bottom = 14.dp),
                                            verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                                if (!active) SmallBtn("切换使用", primary = true,
                                                    modifier = Modifier.weight(1f)) {
                                                    vm.useProvider(p); note = "已切换供应商：${p.name}"
                                                    refresh++; vm.checkGateway()
                                                }
                                                SmallBtn(if (loading && active) "拉取中…" else "拉取模型",
                                                    modifier = Modifier.weight(1f)) {
                                                    if (!active) { vm.useProvider(p); refresh++ }
                                                    vm.fetchModels()
                                                }
                                            }
                                            ProviderEditForm(vm, p, ctx,
                                                onDone = { editId = null; refresh++ },
                                                onNote = { note = it; refresh++ })
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                DashedCard("添加供应商", "支持 OpenAI 兼容接口，归到自定义分组", showAdd, { showAdd = !showAdd }) {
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
                            refresh++; note = "供应商已添加，在自定义分组里。"
                        } else note = "名字和地址都要填。"
                    }
                }
                // 用量只留一行，不占第一屏
                Column(Modifier.fillMaxWidth().padding(horizontal = 4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth().pressScale { showUsageDetail = !showUsageDetail }
                            .padding(vertical = 6.dp)
                            .semantics { contentDescription = "用量详情" }) {
                        Text("本月调用 $monthCalls 次（本地记账）· 额度接口不返回，显示 —",
                            color = DT.Secondary, fontSize = 12.sp, lineHeight = 17.sp,
                            modifier = Modifier.weight(1f))
                        Text(if (showUsageDetail) "收起" else "详情 ›", color = DT.Tertiary, fontSize = 12.sp)
                    }
                    if (showUsageDetail) vm.usageStore.summary().forEach {
                        Text(it, color = DT.Secondary, fontSize = 12.sp, lineHeight = 18.sp)
                    }
                }
            }
            1 -> {
                Text("当前 " + vm.providerName + " · " +
                    if (modelIds.isEmpty()) "还没拉到模型，点右边拉取；拉不到就看预置参考或手动填。"
                    else "已拉取 ${modelIds.size} 个 · 收藏 ${favorites.size} 个",
                    color = DT.Secondary, fontSize = 12.sp, lineHeight = 17.sp)
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(Modifier.weight(1f)) {
                        OmegaTextField(modelQuery, { modelQuery = it }, "搜索模型名称 / ID")
                    }
                    Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(OmegaTokens.Accent)
                        .pressScale { vm.fetchModels() }
                        .semantics { contentDescription = "拉取模型列表" }, contentAlignment = Alignment.Center) {
                        OmegaIcon(OmegaIconKind.FindMemory, Color.White, 21)
                    }
                }
                Row(Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("全部", "推荐", "最新", "多模态", "推理", "代码", "低价").forEach { f ->
                        val on = filter == f
                        Box(Modifier.clip(RoundedCornerShape(50))
                            .background(if (on) OmegaTokens.Accent else DT.FillSoft)
                            .border(1.dp, if (on) OmegaTokens.Accent else DT.Stroke, RoundedCornerShape(50))
                            .pressScale { filter = f }.padding(horizontal = 15.dp, vertical = 7.dp)
                            .semantics { contentDescription = "筛选 " + f }) {
                            Text(f, color = if (on) Color.White else DT.Secondary,
                                fontSize = 13.sp, lineHeight = 17.sp,
                                fontWeight = if (on) FontWeight.SemiBold else FontWeight.Medium)
                        }
                    }
                }
                // 按供应商分组：当前供应商用拉取列表，其余用预置参考；非当前默认收起降密度
                data class Group(val p: Provider, val models: List<String>, val source: String)
                val groups = providers.sortedByDescending { it.name == vm.providerName }.map { p ->
                    if (p.name == vm.providerName && modelIds.isNotEmpty())
                        Group(p, modelIds, "接口拉取")
                    else Group(p, p.models, "预置参考")
                }
                val searching = modelQuery.isNotBlank() || filter != "全部"
                var shownTotal = 0
                var anyShown = false
                groups.forEach { g ->
                    val shown = g.models.filter { id ->
                        (modelQuery.isBlank() || id.contains(modelQuery, true)) &&
                            ModelCatalog.matchesFilter(id, filter,
                                id == g.p.defaultModel || id == vm.model ||
                                    favorites.contains(g.p.name + "|" + id))
                    }
                    if (shown.isEmpty() && searching) return@forEach
                    anyShown = true
                    shownTotal += shown.size
                    val isCollapsed = collapsed[g.p.id]
                        ?: (g.p.name != vm.providerName && !searching)
                    Row(verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                            .pressScale { collapsed[g.p.id] = !isCollapsed }
                            .padding(top = 8.dp, bottom = 2.dp)
                            .semantics { contentDescription = g.p.name + "分组" }) {
                        ProviderAvatar(g.p.name, active = g.p.name == vm.providerName, sizeDp = 32)
                        Spacer(Modifier.width(10.dp))
                        Text(g.p.name, color = DT.Ink, fontSize = 15.sp, lineHeight = 19.sp,
                            fontWeight = FontWeight.SemiBold, maxLines = 1,
                            modifier = Modifier.weight(1f, fill = false))
                        Spacer(Modifier.width(7.dp))
                        Text(shown.size.toString() + " 个 · " + g.source +
                            if (ModelCatalog.isAggregator(g.p)) " · 聚合入口" else "",
                            color = DT.Tertiary, fontSize = 11.sp, lineHeight = 14.sp)
                        Spacer(Modifier.weight(1f))
                        Text(if (isCollapsed) "展开 ›" else "收起 ⌄",
                            color = OmegaTokens.Accent, fontSize = 12.sp)
                    }
                    if (!isCollapsed) {
                        if (shown.isEmpty()) {
                            EmptyState(OmegaIconKind.Model, "这个供应商还没拉到模型",
                                "切到它再拉取，或在下面手动填模型名。", "切换并拉取") {
                                vm.useProvider(g.p); refresh++; vm.fetchModels()
                            }
                        } else {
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
                                // 聚合供应商（Magpie 等）只当入口，模型按来源前缀分子供应商
                                val subs = sortedShown.groupBy { ModelCatalog.sourceOf(it) }
                                    .entries.sortedWith(compareBy<Map.Entry<String, List<String>>> {
                                        it.key == "其他来源"
                                    }.thenByDescending { it.value.size }.thenBy { it.key })
                                subs.forEach { (src, models) ->
                                    Row(verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(start = 6.dp, top = 6.dp, bottom = 2.dp)) {
                                        Text(src, color = DT.Ink, fontSize = 13.sp, lineHeight = 17.sp,
                                            fontWeight = FontWeight.SemiBold)
                                        Spacer(Modifier.width(6.dp))
                                        Text(models.size.toString() + " 个", color = DT.Tertiary,
                                            fontSize = 11.sp, lineHeight = 14.sp)
                                    }
                                    val fresh = if (searching) models
                                        else models.filter { !ModelCatalog.isOldModel(it) }
                                    val oldModels = if (searching) emptyList()
                                        else models.filter { ModelCatalog.isOldModel(it) }
                                    if (fresh.isNotEmpty()) ModelListCard(g.p, fresh, vm.providerName,
                                        vm.model, favorites, g.source, pick, fav)
                                    if (oldModels.isNotEmpty()) {
                                        val k = g.p.id + "|" + src
                                        OldFoldRow(oldModels.size, showOld[k] ?: false) {
                                            showOld[k] = !(showOld[k] ?: false)
                                        }
                                        if (showOld[k] == true) ModelListCard(g.p, oldModels,
                                            vm.providerName, vm.model, favorites, g.source, pick, fav)
                                    }
                                }
                            } else {
                                val fresh = if (searching) sortedShown
                                    else sortedShown.filter { !ModelCatalog.isOldModel(it) }
                                val oldModels = if (searching) emptyList()
                                    else sortedShown.filter { ModelCatalog.isOldModel(it) }
                                if (fresh.isNotEmpty()) ModelListCard(g.p, fresh, vm.providerName,
                                    vm.model, favorites, g.source, pick, fav)
                                if (oldModels.isNotEmpty()) {
                                    OldFoldRow(oldModels.size, showOld[g.p.id] ?: false) {
                                        showOld[g.p.id] = !(showOld[g.p.id] ?: false)
                                    }
                                    if (showOld[g.p.id] == true) ModelListCard(g.p, oldModels,
                                        vm.providerName, vm.model, favorites, g.source, pick, fav)
                                }
                            }
                        }
                    }
                }
                if (!anyShown) EmptyState(OmegaIconKind.FindMemory, "没搜到这个模型",
                    "换个关键词，或清空搜索与筛选看全部。", "清空搜索筛选") {
                    modelQuery = ""; filter = "全部"
                }
                Text("已加载 $shownTotal 个模型", color = DT.Tertiary, fontSize = 12.sp,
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
                // 模型组映射单独一页：自动/快速/聪明/编程/看图/省钱，主备顺序清楚
                Row(Modifier.fillMaxWidth().commercialCard(18)
                    .border(1.dp, DT.Stroke, RoundedCornerShape(18.dp))
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (smartRouting) "智能路由已开启" else "智能路由已关闭",
                            color = DT.Ink, fontSize = 16.sp, lineHeight = 20.sp,
                            fontWeight = FontWeight.SemiBold)
                        Text(if (smartRouting) "按场景用下面的主模型，失败切备用"
                            else "关闭后按当前模型调用，映射保留不删",
                            color = DT.Secondary, fontSize = 12.sp, lineHeight = 17.sp)
                    }
                    BunAvatar(42)
                    Spacer(Modifier.width(10.dp))
                    OmegaSwitch(smartRouting, onCheckedChange = {
                        smartRouting = it
                        prefs.edit().putBoolean("smart_routing", it).apply()
                    })
                }
                Row(verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 6.dp)) {
                    Text("映射规则", color = DT.Ink, fontSize = 16.sp, lineHeight = 20.sp,
                        fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.width(8.dp))
                    Text("${ModelCatalog.groupSeeds.size + customScenes.size} 条",
                        color = DT.Tertiary, fontSize = 12.sp)
                    Spacer(Modifier.weight(1f))
                    Box(Modifier.clip(RoundedCornerShape(50))
                        .background(OmegaTokens.Accent.copy(alpha = 0.12f))
                        .pressScale { showAddScene = true }
                        .padding(horizontal = 13.dp, vertical = 7.dp)
                        .semantics { contentDescription = "新增映射" }) {
                        Text("+ 新增", color = OmegaTokens.Accent, fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold)
                    }
                }
                val scenes = listOf(
                    Triple("auto", "自动", "日常问答 · 写作 · 总结"),
                    Triple("fast", "快速", "快问快答 · 低等待"),
                    Triple("smart", "聪明", "数学 · 分析 · 复杂决策"),
                    Triple("code", "编程", "生成 · 补全 · 审查"),
                    Triple("vision", "看图", "图片理解 · OCR 整理"),
                    Triple("cheap", "省钱", "批量任务 · 低成本优先"))
                val sceneIcons = mapOf("auto" to OmegaIconKind.Chat, "fast" to OmegaIconKind.Clock,
                    "smart" to OmegaIconKind.Skill, "code" to OmegaIconKind.Terminal,
                    "vision" to OmegaIconKind.ReadScreen, "cheap" to OmegaIconKind.Ledger)
                scenes.forEach { (g, scene, desc) ->
                    if (mainTexts[g] == null) {
                        mainTexts[g] = vm.groupModel(g)
                        p1Texts[g] = prefs.getString("rule_p1_$g", "") ?: ""
                        p2Texts[g] = prefs.getString("rule_p2_$g", "") ?: ""
                        ruleEnabled[g] = prefs.getBoolean("rule_on_$g", true)
                    }
                    val on = ruleEnabled[g] ?: true
                    Column(Modifier.fillMaxWidth().commercialCard(18)
                        .border(1.dp, DT.Stroke, RoundedCornerShape(18.dp))
                        .padding(horizontal = 15.dp, vertical = 13.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconBadge(sceneIcons[g] ?: OmegaIconKind.Group, sizeDp = 36)
                            Spacer(Modifier.width(11.dp))
                            Column(Modifier.weight(1f)) {
                                Text(scene, color = DT.Ink, fontSize = 15.sp, lineHeight = 19.sp,
                                    fontWeight = FontWeight.SemiBold)
                                Text(desc + " · " + g, color = DT.Secondary, fontSize = 12.sp,
                                    lineHeight = 16.sp)
                            }
                            OmegaSwitch(on, onCheckedChange = { ruleEnabled[g] = it })
                        }
                        Row(verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Column(Modifier.weight(1.1f)) {
                                OmegaTextField(mainTexts[g] ?: "", { mainTexts[g] = it }, "主模型")
                            }
                            Text("→", color = DT.Tertiary, fontSize = 17.sp,
                                modifier = Modifier.padding(top = 18.dp))
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Box(Modifier.weight(1f)) {
                                        OmegaTextField(p1Texts[g] ?: "", { p1Texts[g] = it }, "备用一")
                                    }
                                    TagPill("P1", OmegaTokens.Accent, OmegaTokens.Accent.copy(alpha = 0.12f))
                                }
                                Row(verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Box(Modifier.weight(1f)) {
                                        OmegaTextField(p2Texts[g] ?: "", { p2Texts[g] = it }, "备用二")
                                    }
                                    TagPill("P2", DT.Secondary, DT.Fill)
                                }
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(if (on) "主模型失败自动切备用" else "未启用这条映射",
                                color = DT.Tertiary, fontSize = 12.sp, lineHeight = 16.sp,
                                modifier = Modifier.weight(1f))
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
                    Row(Modifier.fillMaxWidth().commercialCard(18)
                        .border(1.dp, DT.Stroke, RoundedCornerShape(18.dp))
                        .padding(horizontal = 15.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        IconBadge(OmegaIconKind.Group, sizeDp = 36)
                        Spacer(Modifier.width(11.dp))
                        Column(Modifier.weight(1f)) {
                            Text(scene, color = DT.Ink, fontSize = 15.sp, lineHeight = 19.sp,
                                fontWeight = FontWeight.SemiBold)
                            Text("自定义场景 · 主模型 $model", color = DT.Secondary,
                                fontSize = 12.sp, lineHeight = 16.sp)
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
                PrimaryButton("保存映射", Modifier.fillMaxWidth()) { saveMapping() }
                if (lastSaved > 0) Text("最后更新 " +
                    SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(Date(lastSaved)),
                    color = DT.Tertiary, fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }
        Spacer(Modifier.height(14.dp))
    }
}

@Composable
private fun OldFoldRow(count: Int, expanded: Boolean, onToggle: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
        .background(DT.FillSoft.copy(alpha = 0.7f))
        .pressScale { onToggle() }.padding(horizontal = 14.dp, vertical = 10.dp)
        .semantics { contentDescription = "更多旧模型 " + count + " 个" },
        verticalAlignment = Alignment.CenterVertically) {
        Text("更多旧模型（$count）默认折叠", color = DT.Secondary, fontSize = 13.sp,
            lineHeight = 17.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Text(if (expanded) "收起 ⌄" else "展开 ›", color = OmegaTokens.Accent, fontSize = 13.sp)
    }
}

@Composable
private fun ModelListCard(p: Provider, models: List<String>, currentProvider: String,
    currentModel: String, favorites: Set<String>, source: String,
    onPick: (String) -> Unit, onFav: (String) -> Unit) {
    Column(Modifier.fillMaxWidth().commercialCard(16)
        .border(1.dp, DT.Stroke, RoundedCornerShape(16.dp))) {
        models.take(60).forEachIndexed { i, id ->
            if (i > 0) DividerLine()
            val selected = p.name == currentProvider && id == currentModel
            val favKey = p.name + "|" + id
            Row(Modifier.fillMaxWidth()
                .background(if (selected) OmegaTokens.Accent.copy(alpha = 0.08f) else Color.Transparent)
                .pressScale { onPick(id) }
                .padding(horizontal = 14.dp, vertical = 10.dp)
                .semantics { contentDescription = id + if (selected) "，当前模型" else "，点选切换" },
                verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text(id, color = DT.Ink, fontSize = 14.sp, lineHeight = 18.sp,
                            fontWeight = FontWeight.SemiBold, maxLines = 1,
                            modifier = Modifier.weight(1f, fill = false))
                        if (selected) TagPill("当前", OmegaTokens.Accent,
                            OmegaTokens.Accent.copy(alpha = 0.12f))
                        else if (id == p.defaultModel) TagPill("默认", OmegaTokens.Accent,
                            OmegaTokens.Accent.copy(alpha = 0.12f))
                        if (ModelCatalog.isOldModel(id)) TagPill("旧模型", DT.Secondary, DT.Fill)
                        else ModelCatalog.modelTags(id).firstOrNull()?.let {
                            TagPill(it, Amber, Amber.copy(alpha = 0.12f))
                        }
                    }
                    Text(ModelCatalog.sourceOf(id) + " · " + p.name + " · " + source,
                        color = DT.Tertiary, fontSize = 11.sp, lineHeight = 15.sp, maxLines = 1)
                }
                StarToggle(favorites.contains(favKey)) { onFav(id) }
                if (selected) { Spacer(Modifier.width(4.dp)); CheckCircle() }
            }
        }
        if (models.size > 60) Text("只显示前 60 个，用搜索缩小范围。",
            color = DT.Secondary, fontSize = 12.sp, modifier = Modifier.padding(14.dp))
    }
}

/** 供应商详情：点开才改地址、Key、协议、分组、默认模型。Key 只存本机，脱敏显示。 */
@Composable
fun ProviderEditForm(vm: MainViewModel, p: Provider, ctx: Context,
    onDone: () -> Unit, onNote: (String) -> Unit = {}) {
    var name by remember(p.id) { mutableStateOf(p.name) }
    var url by remember(p.id) { mutableStateOf(p.baseUrl) }
    var defModel by remember(p.id) { mutableStateOf(p.defaultModel) }
    var group by remember(p.id) { mutableStateOf(p.group) }
    var protocol by remember(p.id) { mutableStateOf(p.protocol) }
    var keyInput by remember(p.id) { mutableStateOf("") }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (p.note.isNotEmpty()) Text(p.note, color = DT.Secondary, fontSize = 12.sp, lineHeight = 17.sp)
        OmegaTextField(name, { name = it }, "名字")
        OmegaTextField(url, { url = it },
            "地址 baseUrl" + if (p.needsAccountId) "（替换 {ACCOUNT_ID}）" else "")
        OmegaTextField(defModel, { defModel = it }, "默认模型")
        Text("Key：" + if (p.auth == "none") "免 Key（本机网关可不填）"
            else vm.maskedKeyFor(p.name) + "，只存本机",
            color = DT.Secondary, fontSize = 12.sp, lineHeight = 17.sp)
        if (p.auth != "none") {
            OmegaTextField(keyInput, { keyInput = it }, "填 Key（保存后清空输入框）")
            SmallBtn("保存 Key", modifier = Modifier.fillMaxWidth()) {
                if (keyInput.isBlank()) onNote("先填 Key，再保存。")
                else {
                    vm.setApiKeyFor(p.name, keyInput); keyInput = ""
                    onNote(p.name + " 的 Key 已保存到本机。")
                }
            }
        }
        Text("分组（本机 local / 免费 free / 官方 official / 自定义 custom）",
            color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp)
        ChipFlow(listOf("local", "free", "official", "custom"), group) { group = it }
        Text("协议", color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp)
        ChipFlow(listOf("openai", "gemini", "openrouter", "custom"), protocol) { protocol = it }
        PrimaryButton("保存修改", Modifier.fillMaxWidth()) {
            vm.upsertProvider(p.copy(name = name.trim().ifBlank { p.name }, baseUrl = url.trim(),
                defaultModel = defModel.trim(), group = group, protocol = protocol))
            onNote("已保存 " + name.trim().ifBlank { p.name } + " 的修改。")
            onDone()
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (p.keyUrl.isNotEmpty()) {
                SecondaryButton("去拿 Key", Modifier.weight(1f)) {
                    try { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(p.keyUrl))) }
                    catch (e: Exception) { onNote("打不开拿 Key 的页面：${e.message}") }
                }
            }
            DangerButton("删除供应商", Modifier.weight(1f)) {
                vm.deleteProvider(p.id); onNote("已删除供应商：" + p.name); onDone()
            }
        }
    }
}
