package com.omega.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.text.TextStyle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.omega.app.core.OmegaCore
import com.omega.app.core.DisplayMode
import com.omega.app.core.DisplaySessionStore
import com.omega.app.hands.PreviewFrameStore
import com.omega.app.ui.MainViewModel
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 分享接收：文本/文件落数据家
        try {
            val shared = intent?.getStringExtra(android.content.Intent.EXTRA_TEXT)
            if (!shared.isNullOrBlank()) {
                val dir = java.io.File(filesDir, "omega-home/sandbox").apply { mkdirs() }
                java.io.File(dir, "shared-${System.currentTimeMillis()}.txt").writeText(shared)
            }
            val uri = intent?.getParcelableExtra<android.net.Uri>(android.content.Intent.EXTRA_STREAM)
            if (uri != null) {
                val dir = java.io.File(filesDir, "omega-home/sandbox").apply { mkdirs() }
                contentResolver.openInputStream(uri)?.use { input ->
                    java.io.File(dir, "shared-${System.currentTimeMillis()}.bin").outputStream().use { input.copyTo(it) }
                }
            }
        } catch (e: Exception) {}
        try {
            val home = java.io.File(filesDir, "omega-home").apply { mkdirs() }
            com.omega.app.features.CrashLog.install(home)
            if (com.omega.app.features.ProactiveStore(home).config().enabled)
                com.omega.app.features.OmegaForegroundService.start(this)
        } catch (e: Exception) {}
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = OmegaTokens.Accent,
                    secondary = OmegaTokens.Pink,
                    background = OmegaTokens.Bg,
                    surface = Color(0xFF1E1C2E),
                    onBackground = OmegaTokens.Ink,
                    onSurface = OmegaTokens.Ink,
                )
            ) { OmegaApp() }
        }
    }
}

// Omega 设计令牌：简洁深色、极光毛玻璃、细线图标、白色团子单色
object OmegaTokens {
    var Bg = Color(0xFF0B0D1A)
    var Ink = Color(0xFFF2F0FA)
    var Muted = Color(0xFFA49EC4)
    var Accent = Color(0xFF8B7CF6)
    var Pink = Color(0xFFFF6B5E)
    var Mint = Color(0xFF4ADE80)
    var Glass = Color(0xFF1E1C2E)
    var GlassStrong = Color(0xFF2A2739)
    var Stroke = Color(0xFF34304A)
    val Radius = 20.dp
    fun apply(a: com.omega.app.features.Appearance, systemDark: Boolean) {
        Bg = Color(0xFF0B0D1A); Ink = Color(0xFFF2F0FA); Muted = Color(0xFFA49EC4)
        Accent = Color(0xFF8B7CF6); Glass = Color(0xFF1E1C2E)
        GlassStrong = Color(0xFF2A2739); Stroke = Color(0xFF34304A)
    }
}

@Composable
fun AuroraBackground(modifier: Modifier = Modifier) {
    // 旧 omega 深色星空底
    Box(modifier.fillMaxSize().background(
        androidx.compose.ui.graphics.Brush.verticalGradient(
            listOf(Color(0xFF0B0D1A), Color(0xFF12102A), Color(0xFF0B0D1A))))) {
        Canvas(Modifier.fillMaxSize()) {
            var seed = 42L
            fun rnd(): Float { seed = seed * 6364136223846793005L + 1442695040888963407L; return ((seed ushr 33) % 10000) / 10000f }
            repeat(90) {
                drawCircle(Color.White.copy(alpha = 0.15f + rnd() * 0.55f), 1f + rnd() * 2.2f,
                    Offset(rnd() * size.width, rnd() * size.height))
            }
        }
    }
}

@Composable
fun GlassCard(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.99f else 1f, spring(dampingRatio = 0.6f, stiffness = 420f), label = "press")
    var m = modifier.fillMaxWidth().scale(scale).commercialCard(20)
    if (onClick != null) m = m.clickable(interactionSource = interaction, indication = null) { onClick() }
    Box(m) { Column(Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) { content() } }
}

@Composable
fun PageTitle(title: String, sub: String = "") {
    Column(Modifier.padding(start = DT.PagePad, end = DT.PagePad, top = 12.dp, bottom = 6.dp)) {
        Text(title, fontSize = DT.PageTitle, lineHeight = DT.PageTitleLine, fontFamily = DT.Serif, fontWeight = FontWeight.Medium, color = DT.Ink)
        if (sub.isNotEmpty()) Text(sub, color = DT.Secondary, fontSize = 13.sp, lineHeight = 18.sp)
    }
}

@Composable
fun Chip(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.clip(RoundedCornerShape(50))
            .background(if (selected) Color(0xFF8B7CF6) else DT.Card)
            .border(1.dp, if (selected) Color(0xFF8B7CF6) else OmegaTokens.Stroke, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 5.dp)
            .semantics { contentDescription = label }
    ) { Text(label, color = if (selected) Color.White else OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 16.sp, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal) }
}

/** 固定包子形象：全页共用同一资产 */
@Composable
fun BlobAvatar(sizeDp: Int = 40) { BunAvatar(sizeDp, (sizeDp*0.36f).toInt()) }

// ---------- 自绘细线图标：统一线宽圆角，覆盖全部现有功能 ----------
enum class OmegaIconKind {
    Chat, Tasks, Files, Cocoon, Mine, Agent, SubAgent, Memory, FindMemory, Skill, SaveSkill,
    Lesson, Evolution, Rollback, Model, Provider, Group, TestConn, Sandbox, Terminal, Calc,
    Plugin, ConnectApp, Connector, Briefing, Reminder, Voice, Approval, Ledger, Settings,
    Clock, Device, ReadScreen, Click, Input, Back, Home, OpenApp, Web, Check, Send, Mic, Plus, ArrowUp, Edit, More, Spark
}

private fun DrawScope.ln(x1: Float, y1: Float, x2: Float, y2: Float, c: Color, w: Float) =
    drawLine(c, Offset(size.width * x1, size.height * y1), Offset(size.width * x2, size.height * y2), w, StrokeCap.Round)

private fun DrawScope.circ(cx: Float, cy: Float, r: Float, c: Color, w: Float) =
    drawCircle(c, size.width * r, Offset(size.width * cx, size.height * cy), style = Stroke(w, cap = StrokeCap.Round))

private fun DrawScope.dot(cx: Float, cy: Float, r: Float, c: Color) =
    drawCircle(c, size.width * r, Offset(size.width * cx, size.height * cy))

private fun DrawScope.rrect(x: Float, y: Float, ww: Float, hh: Float, c: Color, w: Float) =
    drawRoundRect(c, Offset(size.width * x, size.height * y), Size(size.width * ww, size.height * hh),
        CornerRadius(size.width * 0.10f, size.width * 0.10f), style = Stroke(w, join = StrokeJoin.Round))

private fun DrawScope.arc(x: Float, y: Float, ww: Float, hh: Float, start: Float, sweep: Float, c: Color, w: Float) =
    drawArc(c, start, sweep, false, Offset(size.width * x, size.height * y), Size(size.width * ww, size.height * hh),
        style = Stroke(w, cap = StrokeCap.Round))

@Composable
fun OmegaIcon(kind: OmegaIconKind, color: Color = OmegaTokens.Ink, sizeDp: Int = 24) {
    Canvas(Modifier.size(sizeDp.dp)) {
        val w = size.width * 0.075f
        val c = color
        when (kind) {
            OmegaIconKind.Chat -> { rrect(0.14f, 0.18f, 0.72f, 0.52f, c, w); ln(0.30f, 0.70f, 0.28f, 0.86f, c, w); ln(0.28f, 0.86f, 0.48f, 0.70f, c, w); dot(0.35f, 0.44f, 0.045f, c); dot(0.50f, 0.44f, 0.045f, c); dot(0.65f, 0.44f, 0.045f, c) }
            OmegaIconKind.Tasks -> { rrect(0.20f, 0.14f, 0.60f, 0.72f, c, w); ln(0.32f, 0.38f, 0.42f, 0.48f, c, w); ln(0.42f, 0.48f, 0.58f, 0.28f, c, w); ln(0.32f, 0.66f, 0.68f, 0.66f, c, w) }
            OmegaIconKind.Files -> { ln(0.28f, 0.14f, 0.58f, 0.14f, c, w); ln(0.58f, 0.14f, 0.74f, 0.30f, c, w); ln(0.74f, 0.30f, 0.74f, 0.86f, c, w); ln(0.74f, 0.86f, 0.28f, 0.86f, c, w); ln(0.28f, 0.86f, 0.28f, 0.14f, c, w); ln(0.40f, 0.52f, 0.62f, 0.52f, c, w); ln(0.40f, 0.66f, 0.62f, 0.66f, c, w) }
            OmegaIconKind.Cocoon -> { circ(0.50f, 0.50f, 0.34f, c, w); arc(0.28f, 0.28f, 0.44f, 0.44f, -60f, 200f, c, w); dot(0.50f, 0.50f, 0.05f, c) }
            OmegaIconKind.Mine -> { circ(0.50f, 0.36f, 0.17f, c, w); arc(0.22f, 0.55f, 0.56f, 0.48f, 200f, 140f, c, w) }
            OmegaIconKind.Agent -> { arc(0.24f, 0.26f, 0.52f, 0.52f, 180f, 180f, c, w); ln(0.24f, 0.52f, 0.24f, 0.78f, c, w); ln(0.76f, 0.52f, 0.76f, 0.78f, c, w); ln(0.24f, 0.78f, 0.76f, 0.78f, c, w); arc(0.36f, 0.52f, 0.12f, 0.09f, 15f, 140f, c, w); arc(0.54f, 0.52f, 0.12f, 0.09f, 15f, 140f, c, w) }
            OmegaIconKind.SubAgent -> { circ(0.36f, 0.42f, 0.18f, c, w); circ(0.64f, 0.42f, 0.18f, c, w); arc(0.18f, 0.58f, 0.36f, 0.30f, 200f, 140f, c, w); arc(0.46f, 0.58f, 0.36f, 0.30f, 200f, 140f, c, w) }
            OmegaIconKind.Memory -> { rrect(0.22f, 0.16f, 0.56f, 0.68f, c, w); ln(0.38f, 0.16f, 0.38f, 0.84f, c, w); ln(0.50f, 0.36f, 0.66f, 0.36f, c, w); ln(0.50f, 0.52f, 0.66f, 0.52f, c, w) }
            OmegaIconKind.FindMemory -> { circ(0.44f, 0.44f, 0.26f, c, w); ln(0.64f, 0.64f, 0.84f, 0.84f, c, w); ln(0.36f, 0.44f, 0.52f, 0.44f, c, w) }
            OmegaIconKind.Skill -> { ln(0.50f, 0.14f, 0.60f, 0.40f, c, w); ln(0.60f, 0.40f, 0.86f, 0.42f, c, w); ln(0.86f, 0.42f, 0.64f, 0.58f, c, w); ln(0.64f, 0.58f, 0.72f, 0.84f, c, w); ln(0.72f, 0.84f, 0.50f, 0.68f, c, w); ln(0.50f, 0.68f, 0.28f, 0.84f, c, w); ln(0.28f, 0.84f, 0.36f, 0.58f, c, w); ln(0.36f, 0.58f, 0.14f, 0.42f, c, w); ln(0.14f, 0.42f, 0.40f, 0.40f, c, w); ln(0.40f, 0.40f, 0.50f, 0.14f, c, w) }
            OmegaIconKind.SaveSkill -> { rrect(0.20f, 0.18f, 0.60f, 0.64f, c, w); ln(0.50f, 0.34f, 0.50f, 0.62f, c, w); ln(0.36f, 0.48f, 0.64f, 0.48f, c, w) }
            OmegaIconKind.Lesson -> { rrect(0.24f, 0.14f, 0.52f, 0.72f, c, w); ln(0.38f, 0.34f, 0.62f, 0.34f, c, w); ln(0.38f, 0.50f, 0.62f, 0.50f, c, w); ln(0.38f, 0.66f, 0.52f, 0.66f, c, w) }
            OmegaIconKind.Evolution -> { arc(0.20f, 0.20f, 0.60f, 0.60f, -40f, 260f, c, w); ln(0.80f, 0.30f, 0.68f, 0.42f, c, w); ln(0.80f, 0.30f, 0.64f, 0.28f, c, w); dot(0.50f, 0.50f, 0.05f, c) }
            OmegaIconKind.Rollback -> { arc(0.22f, 0.24f, 0.56f, 0.56f, 120f, 250f, c, w); ln(0.24f, 0.24f, 0.24f, 0.44f, c, w); ln(0.24f, 0.24f, 0.44f, 0.24f, c, w) }
            OmegaIconKind.Model -> { circ(0.50f, 0.50f, 0.16f, c, w); circ(0.50f, 0.18f, 0.07f, c, w); circ(0.82f, 0.50f, 0.07f, c, w); circ(0.50f, 0.82f, 0.07f, c, w); circ(0.18f, 0.50f, 0.07f, c, w); ln(0.50f, 0.25f, 0.50f, 0.34f, c, w); ln(0.66f, 0.50f, 0.75f, 0.50f, c, w) }
            OmegaIconKind.Provider -> { rrect(0.16f, 0.24f, 0.68f, 0.24f, c, w); rrect(0.16f, 0.56f, 0.68f, 0.24f, c, w); dot(0.28f, 0.36f, 0.04f, c); dot(0.28f, 0.68f, 0.04f, c) }
            OmegaIconKind.Group -> { rrect(0.14f, 0.14f, 0.32f, 0.32f, c, w); rrect(0.54f, 0.14f, 0.32f, 0.32f, c, w); rrect(0.14f, 0.54f, 0.32f, 0.32f, c, w); rrect(0.54f, 0.54f, 0.32f, 0.32f, c, w) }
            OmegaIconKind.TestConn -> { ln(0.30f, 0.70f, 0.50f, 0.50f, c, w); arc(0.30f, 0.30f, 0.40f, 0.40f, -120f, 120f, c, w); arc(0.20f, 0.20f, 0.60f, 0.60f, -120f, 120f, c, w); dot(0.30f, 0.70f, 0.05f, c) }
            OmegaIconKind.Sandbox -> { ln(0.50f, 0.14f, 0.84f, 0.32f, c, w); ln(0.84f, 0.32f, 0.84f, 0.68f, c, w); ln(0.84f, 0.68f, 0.50f, 0.86f, c, w); ln(0.50f, 0.86f, 0.16f, 0.68f, c, w); ln(0.16f, 0.68f, 0.16f, 0.32f, c, w); ln(0.16f, 0.32f, 0.50f, 0.14f, c, w); ln(0.16f, 0.32f, 0.50f, 0.50f, c, w); ln(0.84f, 0.32f, 0.50f, 0.50f, c, w); ln(0.50f, 0.50f, 0.50f, 0.86f, c, w) }
            OmegaIconKind.Terminal -> { rrect(0.12f, 0.18f, 0.76f, 0.64f, c, w); ln(0.26f, 0.38f, 0.40f, 0.50f, c, w); ln(0.40f, 0.50f, 0.26f, 0.62f, c, w); ln(0.50f, 0.64f, 0.70f, 0.64f, c, w) }
            OmegaIconKind.Calc -> { rrect(0.24f, 0.14f, 0.52f, 0.72f, c, w); ln(0.36f, 0.32f, 0.64f, 0.32f, c, w); dot(0.38f, 0.52f, 0.04f, c); dot(0.50f, 0.52f, 0.04f, c); dot(0.62f, 0.52f, 0.04f, c); dot(0.38f, 0.68f, 0.04f, c); dot(0.50f, 0.68f, 0.04f, c); dot(0.62f, 0.68f, 0.04f, c) }
            OmegaIconKind.Plugin -> { ln(0.38f, 0.14f, 0.38f, 0.34f, c, w); ln(0.62f, 0.14f, 0.62f, 0.34f, c, w); arc(0.24f, 0.30f, 0.52f, 0.44f, 0f, 180f, c, w); ln(0.50f, 0.52f, 0.50f, 0.86f, c, w) }
            OmegaIconKind.ConnectApp -> { rrect(0.14f, 0.14f, 0.30f, 0.30f, c, w); rrect(0.56f, 0.56f, 0.30f, 0.30f, c, w); ln(0.44f, 0.29f, 0.71f, 0.56f, c, w) }
            OmegaIconKind.Connector -> { ln(0.36f, 0.64f, 0.64f, 0.36f, c, w); arc(0.14f, 0.44f, 0.42f, 0.42f, 90f, 180f, c, w); arc(0.44f, 0.14f, 0.42f, 0.42f, -90f, 180f, c, w) }
            OmegaIconKind.Briefing -> { circ(0.50f, 0.44f, 0.20f, c, w); ln(0.50f, 0.12f, 0.50f, 0.18f, c, w); ln(0.20f, 0.44f, 0.26f, 0.44f, c, w); ln(0.74f, 0.44f, 0.80f, 0.44f, c, w); ln(0.18f, 0.80f, 0.82f, 0.80f, c, w) }
            OmegaIconKind.Reminder -> { arc(0.28f, 0.22f, 0.44f, 0.50f, 180f, 180f, c, w); ln(0.28f, 0.47f, 0.24f, 0.72f, c, w); ln(0.72f, 0.47f, 0.76f, 0.72f, c, w); ln(0.24f, 0.72f, 0.76f, 0.72f, c, w); dot(0.50f, 0.84f, 0.05f, c) }
            OmegaIconKind.Voice -> { ln(0.20f, 0.42f, 0.34f, 0.42f, c, w); ln(0.34f, 0.42f, 0.54f, 0.26f, c, w); ln(0.54f, 0.26f, 0.54f, 0.74f, c, w); ln(0.54f, 0.74f, 0.34f, 0.58f, c, w); ln(0.34f, 0.58f, 0.20f, 0.58f, c, w); arc(0.58f, 0.34f, 0.28f, 0.32f, -70f, 140f, c, w) }
            OmegaIconKind.Approval -> { ln(0.50f, 0.12f, 0.80f, 0.24f, c, w); ln(0.80f, 0.24f, 0.80f, 0.52f, c, w); arc(0.20f, 0.28f, 0.60f, 0.60f, 0f, 180f, c, w); ln(0.20f, 0.52f, 0.20f, 0.24f, c, w); ln(0.20f, 0.24f, 0.50f, 0.12f, c, w); ln(0.38f, 0.50f, 0.47f, 0.60f, c, w); ln(0.47f, 0.60f, 0.64f, 0.38f, c, w) }
            OmegaIconKind.Ledger -> { rrect(0.20f, 0.16f, 0.60f, 0.68f, c, w); circ(0.50f, 0.42f, 0.13f, c, w); arc(0.32f, 0.58f, 0.36f, 0.28f, 200f, 140f, c, w) }
            OmegaIconKind.Settings -> { circ(0.50f, 0.50f, 0.13f, c, w); circ(0.50f, 0.50f, 0.27f, c, w); for (a in 0..7) { val r = a * Math.PI / 4; ln(0.50f + 0.27f * kotlin.math.cos(r).toFloat(), 0.50f + 0.27f * kotlin.math.sin(r).toFloat(), 0.50f + 0.36f * kotlin.math.cos(r).toFloat(), 0.50f + 0.36f * kotlin.math.sin(r).toFloat(), c, w * 1.5f) } }
            OmegaIconKind.Clock -> { circ(0.50f, 0.50f, 0.36f, c, w); ln(0.50f, 0.50f, 0.50f, 0.30f, c, w); ln(0.50f, 0.50f, 0.64f, 0.58f, c, w) }
            OmegaIconKind.Device -> { rrect(0.30f, 0.12f, 0.40f, 0.76f, c, w); ln(0.44f, 0.78f, 0.56f, 0.78f, c, w) }
            OmegaIconKind.ReadScreen -> { rrect(0.24f, 0.12f, 0.52f, 0.76f, c, w); circ(0.50f, 0.46f, 0.13f, c, w); dot(0.50f, 0.46f, 0.04f, c); ln(0.38f, 0.72f, 0.62f, 0.72f, c, w) }
            OmegaIconKind.Click -> { circ(0.50f, 0.50f, 0.30f, c, w); dot(0.50f, 0.50f, 0.06f, c); ln(0.50f, 0.08f, 0.50f, 0.20f, c, w); ln(0.50f, 0.80f, 0.50f, 0.92f, c, w); ln(0.08f, 0.50f, 0.20f, 0.50f, c, w); ln(0.80f, 0.50f, 0.92f, 0.50f, c, w) }
            OmegaIconKind.Input -> { rrect(0.12f, 0.28f, 0.76f, 0.44f, c, w); ln(0.26f, 0.44f, 0.34f, 0.44f, c, w); ln(0.44f, 0.44f, 0.52f, 0.44f, c, w); ln(0.62f, 0.44f, 0.70f, 0.44f, c, w); ln(0.34f, 0.60f, 0.66f, 0.60f, c, w) }
            OmegaIconKind.Back -> { ln(0.72f, 0.50f, 0.28f, 0.50f, c, w); ln(0.44f, 0.32f, 0.26f, 0.50f, c, w); ln(0.26f, 0.50f, 0.44f, 0.68f, c, w) }
            OmegaIconKind.Home -> { ln(0.16f, 0.48f, 0.50f, 0.18f, c, w); ln(0.50f, 0.18f, 0.84f, 0.48f, c, w); ln(0.26f, 0.42f, 0.26f, 0.84f, c, w); ln(0.74f, 0.42f, 0.74f, 0.84f, c, w); ln(0.26f, 0.84f, 0.74f, 0.84f, c, w) }
            OmegaIconKind.OpenApp -> { rrect(0.18f, 0.18f, 0.64f, 0.64f, c, w); ln(0.50f, 0.64f, 0.50f, 0.36f, c, w); ln(0.38f, 0.48f, 0.50f, 0.36f, c, w); ln(0.50f, 0.36f, 0.62f, 0.48f, c, w) }
            OmegaIconKind.Web -> { circ(0.50f, 0.50f, 0.36f, c, w); ln(0.14f, 0.50f, 0.86f, 0.50f, c, w); arc(0.34f, 0.14f, 0.32f, 0.72f, 90f, 180f, c, w); arc(0.34f, 0.14f, 0.32f, 0.72f, -90f, 180f, c, w) }
            OmegaIconKind.Check -> { ln(0.24f, 0.52f, 0.42f, 0.70f, c, w); ln(0.42f, 0.70f, 0.78f, 0.30f, c, w) }
            OmegaIconKind.Mic -> { rrect(0.38f, 0.12f, 0.24f, 0.42f, c, w); arc(0.26f, 0.34f, 0.48f, 0.40f, 0f, 180f, c, w); ln(0.50f, 0.74f, 0.50f, 0.88f, c, w); ln(0.36f, 0.88f, 0.64f, 0.88f, c, w) }
            OmegaIconKind.Plus -> { ln(0.50f, 0.20f, 0.50f, 0.80f, c, w); ln(0.20f, 0.50f, 0.80f, 0.50f, c, w) }
            OmegaIconKind.ArrowUp -> { ln(0.50f, 0.82f, 0.50f, 0.20f, c, w); ln(0.28f, 0.42f, 0.50f, 0.20f, c, w); ln(0.50f, 0.20f, 0.72f, 0.42f, c, w) }
            OmegaIconKind.Edit -> { ln(0.20f, 0.80f, 0.24f, 0.62f, c, w); ln(0.24f, 0.62f, 0.66f, 0.20f, c, w); ln(0.66f, 0.20f, 0.80f, 0.34f, c, w); ln(0.80f, 0.34f, 0.38f, 0.76f, c, w); ln(0.38f, 0.76f, 0.20f, 0.80f, c, w) }
            OmegaIconKind.More -> { dot(0.28f, 0.50f, 0.055f, c); dot(0.50f, 0.50f, 0.055f, c); dot(0.72f, 0.50f, 0.055f, c) }
            OmegaIconKind.Spark -> { ln(0.50f, 0.14f, 0.56f, 0.42f, c, w); ln(0.56f, 0.42f, 0.86f, 0.50f, c, w); ln(0.86f, 0.50f, 0.56f, 0.58f, c, w); ln(0.56f, 0.58f, 0.50f, 0.86f, c, w); ln(0.50f, 0.86f, 0.44f, 0.58f, c, w); ln(0.44f, 0.58f, 0.14f, 0.50f, c, w); ln(0.14f, 0.50f, 0.44f, 0.42f, c, w); ln(0.44f, 0.42f, 0.50f, 0.14f, c, w) }
            OmegaIconKind.Send -> { ln(0.16f, 0.50f, 0.84f, 0.18f, c, w); ln(0.84f, 0.18f, 0.56f, 0.84f, c, w); ln(0.56f, 0.84f, 0.44f, 0.56f, c, w); ln(0.44f, 0.56f, 0.16f, 0.50f, c, w); ln(0.44f, 0.56f, 0.84f, 0.18f, c, w) }
        }
    }
}

@Composable
fun ThinkingText() {
    val transition = rememberInfiniteTransition(label = "thinking")
    val alpha by transition.animateFloat(0.35f, 1f, infiniteRepeatable(tween(700), RepeatMode.Reverse), label = "alpha")
    val phase by transition.animateFloat(0f, 3.99f, infiniteRepeatable(tween(1400), RepeatMode.Restart), label = "dots")
    val lift = sin(phase * 1.57f) * 2f
    Text(
        "思考中" + ".".repeat(phase.toInt() + 1),
        Modifier.padding(start = 14.dp, top = (8 + lift).dp, bottom = 8.dp),
        color = OmegaTokens.Muted.copy(alpha = alpha),
        fontSize = 14.sp, fontWeight = FontWeight.Medium
    )
}

@Composable
fun OmegaTextField(value: String, onChange: (String) -> Unit, label: String, modifier: Modifier = Modifier, minLines: Int = 1) {
    Column(modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value, onValueChange = onChange, minLines = minLines,
            singleLine = minLines == 1,
            placeholder = { Text(label, color = OmegaTokens.Muted, fontSize = 13.sp) },
            modifier = Modifier.fillMaxWidth().heightIn(min = 44.dp),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = OmegaTokens.Ink, unfocusedTextColor = OmegaTokens.Ink,
                focusedBorderColor = OmegaTokens.Ink, unfocusedBorderColor = OmegaTokens.Stroke,
                cursorColor = OmegaTokens.Accent,
                focusedContainerColor = DT.Card, unfocusedContainerColor = DT.Card
            )
        )
    }
}

@Composable
fun OmegaButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    PrimaryButton(text, modifier) { onClick() }
}

@Composable
fun EntryRow(kind: OmegaIconKind, label: String, sub: String = "", status: String = "", statusOk: Boolean = true, onClick: () -> Unit) {
    ListRow(kind, label, sub, status = status, statusOk = statusOk) { onClick() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OmegaApp(vm: MainViewModel = viewModel()) {
    var tab by remember { mutableIntStateOf(0) }
    val appearance by vm.appearance.collectAsState()
    val systemDark = isSystemInDarkTheme()
    OmegaTokens.apply(appearance, systemDark)
    val darkNow = appearance.mode == "深色" || (appearance.mode == "跟随系统" && systemDark) || appearance.bg == "深夜"
    val density = LocalDensity.current
    val tabs = listOf(
        Triple("对话", OmegaIconKind.Chat, 0),
        Triple("事项", OmegaIconKind.Tasks, 1),
        Triple("文件", OmegaIconKind.Files, 2),
        Triple("信息茧房", OmegaIconKind.Cocoon, 3),
        Triple("我的", OmegaIconKind.Mine, 4),
    )
    CompositionLocalProvider(LocalDensity provides Density(density.density, minOf(density.fontScale, 1f) * appearance.fontScale)) {
    Box(Modifier.fillMaxSize().background(OmegaTokens.Bg)) {
        AuroraBackground()
        Scaffold(
            containerColor = Color.Transparent,
            topBar = { Box(Modifier.statusBarsPadding()) },
            bottomBar = { FixedBottomNav(tab) {
                vm.pendingSection = when (it) { 2 -> "手脚操控"; 3 -> "菜单"; else -> vm.pendingSection }
                tab = it } }
        ) { padding ->
            Column(Modifier.padding(padding).fillMaxSize()) {
                // Hermes 切页：淡入上移弹簧，不硬切
                androidx.compose.animation.AnimatedContent(
                    targetState = tab, label = "page",
                    transitionSpec = {
                        (androidx.compose.animation.fadeIn(tween(240)) +
                            androidx.compose.animation.slideInVertically(FusionMotion.pageSpring()) { it / 24 })
                            .togetherWith(androidx.compose.animation.fadeOut(tween(140)))
                    }
                ) { t ->
                    when (t) {
                        0 -> ChatScreen(vm) { vm.pendingSection = "模型与供应商"; tab = 3 }
                        1 -> TasksScreenB(vm)
                        else -> MineScreen(vm) { tab = 0 }
                    }
                }
            }
        }
    }
    val showOnboarding by vm.showOnboarding.collectAsState()
    if (showOnboarding) OnboardingOverlay(vm) { tab = 3 }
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
fun ChatScreen(vm: MainViewModel, onGoModel: () -> Unit = {}) {
    val messages by vm.messages.collectAsState()
    val busy by vm.busy.collectAsState()
    val taskState by vm.taskState.collectAsState()
    val displayState by DisplaySessionStore.state.collectAsState()
    val previewFrame by PreviewFrameStore.frame.collectAsState()
    var toastText by remember { mutableStateOf("") }
    LaunchedEffect(taskState.finishedNote, taskState.startedAt) {
        if (taskState.finishedNote.isNotBlank()) {
            toastText = taskState.finishedNote
            kotlinx.coroutines.delay(2400)
            toastText = ""
        }
    }
    val gatewayOk by vm.gatewayOk.collectAsState()
    LaunchedEffect(Unit) { vm.checkGateway() }
    var input by remember { mutableStateOf("") }
    var showSessions by remember { mutableStateOf(false) }
    var showPlus by remember { mutableStateOf(false) }
    var note by remember { mutableStateOf("") }
    var query by remember { mutableStateOf("") }
    var renameId by remember { mutableStateOf<String?>(null) }
    var renameText by remember { mutableStateOf("") }
    val sessions by vm.sessions.collectAsState()
    val currentId by vm.currentId.collectAsState()
    val pending by vm.pendingApproval.collectAsState()
    val listState = rememberLazyListState()
    val voiceLauncher = androidx.activity.compose.rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()) { r ->
        val txt = r.data?.getStringArrayListExtra(android.speech.RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
        if (!txt.isNullOrBlank()) { vm.send(txt) } else note = "没听清，再点麦克风说一次，或直接打字。"
    }
    LaunchedEffect(messages.size, busy, taskState.title) {
        val n = messages.size + if (taskState.title.isNotBlank()) 1 else 0
        if (n > 0) listState.animateScrollToItem(n - 1)
    }
    val nowLabel = remember { java.text.SimpleDateFormat("今天 HH:mm", java.util.Locale.CHINA).format(java.util.Date()) }
    fun timeLabel(at: Long) = java.text.SimpleDateFormat("HH:mm", java.util.Locale.CHINA).format(java.util.Date(at))
    Box(Modifier.fillMaxSize()) {
    Column(Modifier.fillMaxSize()) {
        // 旧 omega 页头照旧：左汉堡、居中会话标题、模型绿点、右更多；包子呼吸光环在标题旁
        Row(Modifier.padding(start = 16.dp, end = 16.dp, top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(42.dp).pressScale { showSessions = true }
                .semantics { contentDescription = "会话列表" }, contentAlignment = Alignment.Center) {
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    repeat(3) { Box(Modifier.width(24.dp).height(2.5.dp).clip(RoundedCornerShape(50)).background(DT.Ink)) }
                }
            }
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(vm.currentTitle.ifBlank { "Omega" }, color = DT.Ink, fontSize = 19.sp, lineHeight = 24.sp,
                    fontWeight = FontWeight.SemiBold, maxLines = 1)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(7.dp).clip(CircleShape).background(
                        when { busy -> DT.Gold; gatewayOk == true -> DT.Success; gatewayOk == false -> DT.Danger; else -> DT.Tertiary }))
                    Spacer(Modifier.width(6.dp))
                    Text(vm.providerName.substringBefore(" ") + " · " + vm.model + when (gatewayOk) { false -> " · 未连通"; true -> " · 已连通"; else -> "" } + " ⌄",
                        color = if (gatewayOk == false) DT.Danger else DT.Secondary, fontSize = 12.sp, maxLines = 1,
                        modifier = Modifier.clickable { onGoModel() }.semantics { contentDescription = "去模型页" })
                }
            }
            BreathingBun(34, active = busy)
            Box(Modifier.size(42.dp).pressScale { showPlus = !showPlus }
                .semantics { contentDescription = "更多" }, contentAlignment = Alignment.Center) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(3) { Box(Modifier.size(4.dp).clip(CircleShape).background(DT.Ink)) }
                }
            }
        }
        SlideToast(toastText, toastText.isNotBlank())
        if (displayState.mode == DisplayMode.CAPSULE && displayState.taskTitle.isNotBlank()) {
            DisplayCapsule(display = displayState, onTap = { vm.displayCapsuleTap() },
                onPauseResume = { vm.displayPauseResume() }, onStop = { vm.stopTask() })
        }
        LazyColumn(state = listState, modifier = Modifier.weight(1f), contentPadding = PaddingValues(top = 6.dp, bottom = 6.dp)) {
            items(messages) { m ->
                val mine = m.who == "主人"
                Column(Modifier.fillMaxWidth().padding(horizontal = DT.PagePad, vertical = 4.dp),
                    horizontalAlignment = if (mine) Alignment.End else Alignment.Start) {
                    Row(horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start,
                        verticalAlignment = Alignment.Top) {
                        if (!mine) { BreathingBun(30, active = busy); Spacer(Modifier.width(9.dp)) }
                        val bubbleShape = RoundedCornerShape(DT.BubbleRadius.dp)
                        Box(
                            Modifier.fillMaxWidth(0.82f).clip(bubbleShape)
                                .background(if (mine) DT.UserBubble else Color.Transparent)
                                .border(1.dp, Color.Transparent, bubbleShape)
                                .padding(horizontal = 15.dp, vertical = 12.dp)
                        ) {
                            val mono = m.text.contains("退出码") || m.text.contains("\n$")
                            if (mono) Text(m.text, color = DT.Ink, fontSize = 14.sp, lineHeight = 20.sp, fontFamily = FontFamily.Monospace)
                            else MarkdownText(m.text, 15)
                        }
                    }
                    Text(timeLabel(m.at) + if (mine) " ✓" else "", color = DT.Tertiary, fontSize = 11.sp,
                        modifier = Modifier.padding(start = if (mine) 0.dp else 41.dp, top = 4.dp))
                }
            }
            if (taskState.title.isNotBlank() && displayState.mode != DisplayMode.CAPSULE) item {
                ProcessCard(
                    title = taskState.title,
                    currentStep = taskState.currentStep,
                    steps = taskState.steps.map { ProcessStep(it.label, it.done, it.seconds) },
                    toolLabel = taskState.toolLabel,
                    startedAt = taskState.startedAt,
                    running = taskState.running,
                    onStop = { vm.stopTask() },
                    display = displayState,
                    preview = previewFrame,
                    onExpand = { vm.displayExpand() },
                    onShrink = { vm.displayShrink() },
                    onPauseResume = { vm.displayPauseResume() },
                    onTakeover = { vm.displayTakeover() },
                    onHandBack = { vm.displayHandBack() },
                    onConfirmSensitive = { vm.displayConfirmSensitive() })
            } else if (busy) item { ThinkingText() }
            // 空状态填满编排：今日概览真实计数 + 编号建议（不造假数据）
            if (messages.size <= 2 && !busy) item {
                val planSteps = vm.planStore.load().second
                val todo = planSteps.count { !it.done }
                val fileCount = vm.sandboxFiles().size
                val feedCount = vm.feedStore.list().size
                val waitCount = if (pending != null) 1 else 0
                Column(Modifier.padding(horizontal = DT.PagePad, vertical = 8.dp)
                    .fillMaxWidth().commercialCard().padding(DT.CardPad)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("今日概览", color = DT.Ink, fontSize = 16.sp, lineHeight = 21.sp,
                            fontFamily = DT.Serif, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                        Text(todayLabel(), color = DT.Secondary, fontSize = 11.sp)
                    }
                    Box(Modifier.padding(top = 7.dp).width(30.dp).height(2.dp).background(Color(0xFFE8C98A)))
                    Spacer(Modifier.height(10.dp))
                    StatStrip(listOf(
                        Triple("$todo", "待办事项", DT.Ink),
                        Triple("$fileCount", "文件", DT.Ink),
                        Triple("$feedCount", "茧房条数", DT.Ink),
                        Triple("$waitCount", "待审批", if (waitCount > 0) DT.Danger else DT.Ink)
                    ))
                    Spacer(Modifier.height(8.dp))
                    listOf(
                        Triple("01", if (todo > 0) "先处理 $todo 项待办" else "交代一件事，我来拆步", "事项"),
                        Triple("02", if (feedCount > 0) "茧房已收 $feedCount 条，看晨间小报" else "刷新茧房，收今天的重要信息", "简报"),
                        Triple("03", if (fileCount > 0) "沙箱里有 $fileCount 个文件，可让我总结" else "让我写个文件或跑条命令", "文件")
                    ).forEachIndexed { i, (no, title, tag) ->
                        Row(Modifier.fillMaxWidth().clickable {
                                when (i) { 0 -> input = "帮我制定计划："; 1 -> vm.send("简报"); else -> input = "总结文件：" }
                            }.padding(vertical = 9.dp).semantics { contentDescription = title },
                            verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(26.dp).clip(CircleShape).background(DT.FillSoft),
                                contentAlignment = Alignment.Center) {
                                Text(no, color = DT.Secondary, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                            }
                            Spacer(Modifier.width(12.dp))
                            Text(title, color = DT.Ink, fontSize = 14.sp, lineHeight = 19.sp, modifier = Modifier.weight(1f))
                            Text(tag, color = DT.Tertiary, fontSize = 11.sp)
                            Text("  ›", color = DT.Tertiary, fontSize = 15.sp)
                        }
                        if (i < 2) Box(Modifier.fillMaxWidth().padding(start = 38.dp).height(1.dp).background(DT.Divider))
                    }
                }
            }
        }
        if (note.isNotEmpty()) Text(note, color = DT.Danger, fontSize = 12.sp,
            modifier = Modifier.padding(horizontal = DT.PagePad, vertical = 2.dp))
        if (showPlus) {
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                .padding(horizontal = DT.PagePad, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip("新建会话", false) { vm.newSession(); showPlus = false }
                Chip("会话列表 ${sessions.size}", false) { showSessions = true; showPlus = false }
                Chip("晨间简报", false) { vm.send("简报"); showPlus = false }
                Chip("总结文件", false) { input = "总结文件："; showPlus = false }
                Chip("去模型页", false) { onGoModel(); showPlus = false }
            }
        }
        // 快捷胶囊带小图标（设计稿）
        Row(Modifier.fillMaxWidth()
            .padding(horizontal = DT.PagePad, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            listOf(
                Triple(OmegaIconKind.Spark, "今日") { vm.send("简报") },
                Triple(OmegaIconKind.Lesson, "周报") { input = "帮我写周报" },
                Triple(OmegaIconKind.Clock, "提醒") { input = "提醒我 " },
                Triple(OmegaIconKind.Files, "总结") { input = "总结文件：" }
            ).forEach { (kind, label, act) ->
                Row(Modifier.clip(RoundedCornerShape(50)).background(DT.Card)
                    .border(1.dp, DT.Stroke, RoundedCornerShape(50))
                    .pressScale { act() }.padding(horizontal = 10.dp, vertical = 8.dp)
                    .semantics { contentDescription = "快捷：" + label },
                    verticalAlignment = Alignment.CenterVertically) {
                    OmegaIcon(kind, DT.Ink, 16)
                    Spacer(Modifier.width(6.dp))
                    Text(label, color = DT.Ink, fontSize = 12.sp, lineHeight = 16.sp, maxLines = 1)
                }
            }
        }
        // 输入框：细描边大胶囊，加号 / 占位 / 麦克风 / 黑圆上箭头（设计稿）
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(28.dp)).background(Color(0xFF1B1929))
            .border(1.dp, DT.Stroke, RoundedCornerShape(28.dp))
            .padding(start = 10.dp, end = 10.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(36.dp).clip(CircleShape).background(DT.FillSoft)
                .pressScale { showPlus = !showPlus }.semantics { contentDescription = "更多操作" },
                contentAlignment = Alignment.Center) { OmegaIcon(OmegaIconKind.Plus, DT.Ink, 20) }
            Spacer(Modifier.width(10.dp))
            Box(Modifier.weight(1f)) {
                if (input.isEmpty()) Text("发消息…", color = DT.Tertiary, fontSize = 14.sp, maxLines = 1)
                BasicTextField(value = input, onValueChange = { input = it }, singleLine = false,
                    textStyle = TextStyle(color = DT.Ink, fontSize = 15.sp, lineHeight = 20.sp),
                    modifier = Modifier.fillMaxWidth().heightIn(max = 96.dp).semantics { contentDescription = "输入框" })
            }
            Box(Modifier.size(38.dp).clip(CircleShape)
                .clickable { try { voiceLauncher.launch(voiceIntent()) } catch (e: Exception) { note = "这台设备没有语音识别，改打字吧。" } }
                .semantics { contentDescription = "语音输入" },
                contentAlignment = Alignment.Center) { OmegaIcon(OmegaIconKind.Mic, DT.Ink, 21) }
            Box(Modifier.size(46.dp).clip(CircleShape)
                .background(if (busy) Color(0xFFFF3B30) else if (input.isBlank()) DT.Fill else Color(0xFF8B7CF6))
                .pressScale { if (busy) vm.stopTask() else if (input.isNotBlank()) { vm.send(input); input = ""; note = "" } }
                .semantics { contentDescription = if (busy) "停止按钮" else "发送按钮" },
                contentAlignment = Alignment.Center) {
                if (busy) Box(Modifier.size(16.dp).clip(RoundedCornerShape(3.dp)).background(Color.White))
                else OmegaIcon(OmegaIconKind.ArrowUp, Color.White, 21)
            }
        }
        Spacer(Modifier.height(6.dp))
    }
    if (displayState.mode == DisplayMode.EXPANDED) {
        VirtualDisplayExpanded(display = displayState, preview = previewFrame,
            onCollapse = { vm.displayCollapse() }, onShrink = { vm.displayShrink() },
            onPauseResume = { vm.displayPauseResume() }, onTakeover = { vm.displayTakeover() },
            onHandBack = { vm.displayHandBack() }, onStop = { vm.stopTask() },
            onTapNormalized = { x, y -> vm.displayTapNormalized(x, y) })
    }
    if (showSessions) {
        Box(Modifier.fillMaxSize().background(Color(0x66000000)).clickable { showSessions = false })
        Column(Modifier.fillMaxHeight().width(308.dp).background(DT.Bg)
            .padding(horizontal = 16.dp, vertical = 14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BunAvatar(38)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("Omega", color = DT.Ink, fontFamily = DT.Serif, fontWeight = FontWeight.Medium, fontSize = 18.sp)
                    Text("会话抽屉", color = DT.Secondary, fontSize = 12.sp)
                }
                Chip("关闭", false) { showSessions = false }
            }
            Spacer(Modifier.height(12.dp))
            PrimaryButton("新建会话", Modifier.fillMaxWidth()) { vm.newSession(); showSessions = false }
            Spacer(Modifier.height(10.dp))
            OmegaTextField(query, { query = it }, "搜索会话")
            Spacer(Modifier.height(8.dp))
            val shown = if (query.isBlank()) sessions else vm.searchSessions(query)
            if (shown.isEmpty()) {
                EmptyState(OmegaIconKind.Chat, "暂无会话", "点新建会话开始。")
            } else {
                LazyColumn(Modifier.weight(1f)) {
                    items(shown) { sess ->
                        val on = sess.id == currentId
                        Column(Modifier.fillMaxWidth().padding(vertical = 3.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (on) DT.Selected else DT.Card)
                            .border(1.dp, DT.Stroke, RoundedCornerShape(16.dp))
                            .clickable { vm.switchSession(sess.id); showSessions = false }
                            .padding(horizontal = 12.dp, vertical = 10.dp)) {
                            Text(sess.title, color = DT.Ink, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                            Text("${sess.messages.size} 条消息" + if (on) " · 当前" else "",
                                color = DT.Secondary, fontSize = 12.sp)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TextButton(onClick = { renameId = sess.id; renameText = sess.title }) { Text("改名") }
                                TextButton(onClick = { vm.deleteSession(sess.id) }) { Text("删除") }
                            }
                        }
                    }
                }
            }
            if (renameId != null) {
                OmegaTextField(renameText, { renameText = it }, "新名字")
                PrimaryButton("保存名字", Modifier.fillMaxWidth()) { vm.renameSession(renameId!!, renameText); renameId = null }
            }
        }
    }
    }
}

@Composable
fun TasksScreen(vm: MainViewModel) {
    var filter by remember { mutableIntStateOf(0) }
    val filters = listOf("全部", "进行中", "已完成", "待回复")
    val events = vm.events()
    val lines = when (filter) {
        1 -> events.filter { it.contains("收到任务") || it.contains("等待批准") }
        2 -> events.filter { it.contains("完成") || it.contains("已批准") }
        3 -> events.filter { it.contains("等待批准") }
        else -> events
    }
    Column(Modifier.fillMaxSize()) {
        PageTitle("事项", "任务进度、审批和提醒都在这里")
        Row(Modifier.padding(horizontal = DT.PagePad), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            filters.forEachIndexed { i, f -> Chip(f, filter == i) { filter = i } }
        }
        Spacer(Modifier.height(8.dp))
        var planRefresh by remember { mutableIntStateOf(0) }
        val (planTask, planSteps) = remember(planRefresh) { vm.planStore.load() }
        if (planSteps.isNotEmpty()) {
            Box(Modifier.padding(horizontal = DT.PagePad, vertical = 4.dp)) {
                SectionCard("规划拆步", planTask, OmegaIconKind.Tasks) {
                    planSteps.forEachIndexed { i, step ->
                        ListRow(if (step.done) OmegaIconKind.Check else OmegaIconKind.Clock,
                            "${i + 1}. ${step.title}", if (step.done) "已完成" else "点按标记完成",
                            status = if (step.done) "完成" else "进行中", statusOk = step.done) {
                            vm.planStore.toggle(i); planRefresh++ }
                    }
                }
            }
        }
        if (lines.isEmpty()) {
            Box(Modifier.padding(horizontal = DT.PagePad)) {
                EmptyState(OmegaIconKind.Tasks, "暂无事项", "在对话里交代一件事，这里就会出现进度和审批状态。")
            }
        }
        LazyColumn {
            items(lines.reversed()) { line ->
                GlassCard(Modifier.padding(horizontal = DT.PagePad, vertical = 3.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OmegaIcon(
                            if (line.contains("完成")) OmegaIconKind.Check else OmegaIconKind.Clock,
                            if (line.contains("完成")) OmegaTokens.Mint else OmegaTokens.Pink, 22
                        )
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            val ev = com.omega.app.features.EventFlow.parse(line)
                            Text((ev?.label ?: "") + " · " + (ev?.title ?: line), color = OmegaTokens.Ink, fontSize = 14.sp)
                            Text(ev?.time ?: "", color = OmegaTokens.Muted, fontSize = 11.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FilesScreen(vm: MainViewModel) {
    var filter by remember { mutableIntStateOf(0) }
    val filters = listOf("全部", "文档", "PDF", "图片", "其他")
    var cmd by remember { mutableStateOf("ls -la") }
    val terminal by vm.terminal.collectAsState()
    val all = vm.sandboxFiles()
    val files = all.filter { f ->
        val e = f.substringAfterLast('.', "").lowercase()
        when (filter) {
            1 -> e in listOf("txt", "md", "doc", "docx", "kt", "py", "js", "json")
            2 -> e == "pdf"
            3 -> e in listOf("png", "jpg", "jpeg", "webp", "gif")
            4 -> e !in listOf("txt", "md", "doc", "docx", "kt", "py", "js", "json", "pdf", "png", "jpg", "jpeg", "webp", "gif")
            else -> true
        }
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("文件", "数据家和沙箱的代码文件")
        Row(Modifier.padding(horizontal = DT.PagePad), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            filters.forEachIndexed { i, f -> Chip(f, filter == i) { filter = i } }
        }
        Spacer(Modifier.height(8.dp))
        if (files.isEmpty()) {
            Box(Modifier.padding(horizontal = DT.PagePad)) {
                EmptyState(OmegaIconKind.Files, "还没有文件", "让智能体写文件，或在下面新建、运行命令生成。")
            }
        }
        var newName by remember { mutableStateOf("note.txt") }
        var newText by remember { mutableStateOf("") }
        var frefresh by remember { mutableIntStateOf(0) }
        key(frefresh) {
        if (files.isNotEmpty()) Box(Modifier.padding(horizontal = DT.PagePad)) {
            GroupCard {
                files.forEachIndexed { i, f ->
                    if (i > 0) DividerLine()
                    EntryRow(OmegaIconKind.Files, f, "点预览") { vm.runSandbox("cat \"$f\" | head -n 40") }
                }
            }
        }
        }
        Box(Modifier.padding(horizontal = DT.PagePad)) {
            SectionCard("新建文件", "写进数据家沙箱目录", OmegaIconKind.SaveSkill) {
                OmegaTextField(newName, { newName = it }, "文件名")
                OmegaTextField(newText, { newText = it }, "文件内容", minLines = 3)
                ButtonRow("新建文件", "删除该文件",
                    onPrimary = { vm.createFile(newName, newText); frefresh++ },
                    onSecondary = { vm.deleteFile(newName); frefresh++ })
            }
        }
        Spacer(Modifier.height(10.dp))
        Box(Modifier.padding(horizontal = DT.PagePad)) {
            SectionCard("终端", "在沙箱目录运行命令", OmegaIconKind.Terminal) {
                Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color(0xFF211D19)).padding(14.dp)) {
                    Text(terminal.ifBlank { "$ 待运行" }, color = Color(0xFFD8CDB8), fontFamily = FontFamily.Monospace, fontSize = 13.sp, lineHeight = 19.sp)
                }
                OmegaTextField(cmd, { cmd = it }, "命令")
                PrimaryButton("运行命令", Modifier.fillMaxWidth()) { vm.runSandbox(cmd) }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun CocoonScreen(vm: MainViewModel, onGoChat: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        FeedScreen(vm, onGoChat)
    }
}

data class Entry(val kind: OmegaIconKind, val label: String, val sub: String, val section: String)

fun sectionSub(section: String): String = when (section) {
    "子智能体派活" -> "选角色派活，结果回对话"
    "记忆" -> "可看可搜，清空需谨慎"
    "技能与进化" -> "技能、教训、回滚都在这里"
    "模型与供应商" -> "供应商、模型组、测试连接"
    "沙箱终端" -> "Alpine 真终端，文件挂载"
    "插件与技能导入" -> "预检装载，失败熔断"
    "连接应用" -> "已连接和可连接"
    "浏览器" -> "登录态保存在本机"
    "定时与提醒" -> "闹钟通知，开机恢复"
    "邮箱接码" -> "授权码只存本机"
    "通知监听" -> "看通知并回复"
    "目标" -> "长期目标，可勾完成"
    "权限中心" -> "按需开启，不乱要"
    "信息茧房" -> "晨间小报、收藏、子智能体"
    "个人设置" -> "网关、模型、语音"
    "管家小事" -> "提醒、语音、审批、台账"
    "群聊编排" -> "多角色轮流发言"
    "主动引擎" -> "信号、免打扰、保活"
    "Soul人格" -> "性格风格审美注入对话"
    "插件宿主与技能" -> "工具真运行，技能注入"
    "连接目录" -> "网页登录自动取码、邮箱、Key"
    "虚拟屏与悬浮窗" -> "悬浮球真跑，虚拟屏明说"
    "OCR识别" -> "离线中文识别"
    "远程连接电脑" -> "配对码局域网状态页"
    "外观设置" -> "深浅色主题字号"
    "诊断与日志" -> "自检、用量、崩溃记录"
    "备份恢复" -> "导出导入、存储、环境变量"
    "新手引导" -> "五步，可重看"
    else -> "读屏点击输入都在一页"
}

@Composable
fun MineScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var section by remember { mutableStateOf(vm.pendingSection.ifBlank { "菜单" }) }
    LaunchedEffect(vm.pendingSection) { if (vm.pendingSection.isNotBlank()) { section = vm.pendingSection; vm.pendingSection = "" } }
    androidx.activity.compose.BackHandler(section != "菜单") { section = "菜单" }
    if (section != "菜单") {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.padding(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.clip(RoundedCornerShape(50)).background(OmegaTokens.Glass)
                        .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(50))
                        .clickable { section = "菜单" }.padding(horizontal = 11.dp, vertical = 5.dp)
                        .semantics { contentDescription = "返回我的菜单" }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OmegaIcon(OmegaIconKind.Back, OmegaTokens.Ink, 18)
                        Spacer(Modifier.width(4.dp))
                        Text(if (section == "手脚操控") "设备" else "我的", color = OmegaTokens.Ink, fontSize = 14.sp)
                    }
                }
                Spacer(Modifier.width(10.dp))
                Text(section, color = OmegaTokens.Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(8.dp))
                Text(sectionSub(section), color = OmegaTokens.Muted, fontSize = 11.sp, maxLines = 1, modifier = Modifier.weight(1f))
            }
            Box(Modifier.weight(1f)) {
                when (section) {
                    "连接目录" -> ConnectDirectoryScreen(vm) { section = it }
                    "模型与供应商" -> ModelScreen(vm)
                    "沙箱终端" -> SandboxScreen(vm)
                    "插件宿主与技能" -> PluginHostScreen(vm, onGoChat)
                    "技能与进化" -> SkillScreen(vm)
                    "记忆" -> MemoryScreen(vm)
                    "信息茧房" -> CocoonScreen(vm, onGoChat)
                    "子智能体派活" -> DispatchScreen(vm, onGoChat)
                    "浏览器" -> BrowserScreen(vm)
                    "定时与提醒" -> ScheduleScreen(vm)
                    "邮箱接码" -> MailScreen(vm)
                    "通知监听" -> NotifyScreen(vm)
                    "目标" -> GoalScreen(vm)
                    "权限中心" -> PermissionGuideScreen(vm)
                    "管家小事" -> ButlerScreen(vm, onGoChat)
                    "手脚操控" -> HandsScreen(vm, onGoChat)
                    "群聊编排" -> GroupChatScreen(vm)
                    "主动引擎" -> ProactiveScreen(vm)
                    "Soul人格" -> SoulScreen(vm)
                    "虚拟屏与悬浮窗" -> VirtualFloatScreen(vm, onGoChat)
                    "OCR识别" -> OcrScreen(vm, onGoChat)
                    "远程连接电脑" -> RemoteScreen(vm)
                    "外观设置" -> AppearanceScreen(vm)
                    "诊断与日志" -> DiagnosticsScreen(vm)
                    "备份恢复" -> BackupScreen(vm)
                    "新手引导" -> { vm.reopenOnboarding(); section = "菜单" }
                    else -> SettingsScreen(vm)
                }
            }
        }
        return
    }
    val groups: List<Pair<String, List<Entry>>> = listOf(
        "智能体" to listOf(
            Entry(OmegaIconKind.SubAgent, "子智能体派活", "日常、编程、手脚，选角色派活", "子智能体派活"),
            Entry(OmegaIconKind.Chat, "群聊编排", "选 2 到 4 角色轮流发言，规划拆步", "群聊编排"),
            Entry(OmegaIconKind.Cocoon, "信息茧房", "晨间小报真抓取、收藏、动态卡", "信息茧房"),
            Entry(OmegaIconKind.Briefing, "主动引擎", "信号、免打扰、保活自启", "主动引擎"),
        ),
        "记忆进化" to listOf(
            Entry(OmegaIconKind.Memory, "记忆", "可看可搜可清空", "记忆"),
            Entry(OmegaIconKind.Skill, "技能与进化", "技能、沉淀、教训、回滚", "技能与进化"),
            Entry(OmegaIconKind.Agent, "Soul人格", "名字、性格、风格、审美", "Soul人格"),
        ),
        "模型" to listOf(
            Entry(OmegaIconKind.Model, "模型与供应商", "供应商、模型组、Key、测试连接", "模型与供应商"),
        ),
        "工具" to listOf(
            Entry(OmegaIconKind.Sandbox, "沙箱终端", "Alpine Linux、命令、文件挂载", "沙箱终端"),
            Entry(OmegaIconKind.Web, "浏览器", "内置浏览器，登录态保存", "浏览器"),
            Entry(OmegaIconKind.Plugin, "插件宿主与技能", "工具真运行、审批三档、技能导入", "插件宿主与技能"),
            Entry(OmegaIconKind.ConnectApp, "连接", "网页登录自动取码、邮箱接码、API Key", "连接目录"),
            Entry(OmegaIconKind.ReadScreen, "手脚操控", "读屏、点击、输入、打开应用", "手脚操控"),
            Entry(OmegaIconKind.Device, "虚拟屏与悬浮窗", "悬浮包子球、能力自检", "虚拟屏与悬浮窗"),
            Entry(OmegaIconKind.FindMemory, "OCR识别", "选图拍照，离线中文识别", "OCR识别"),
            Entry(OmegaIconKind.Connector, "远程连接电脑", "配对码、局域网、SSH 登记", "远程连接电脑"),
        ),
        "管家" to listOf(
            Entry(OmegaIconKind.Reminder, "定时与提醒", "闹钟通知，开机恢复", "定时与提醒"),
            Entry(OmegaIconKind.Ledger, "邮箱接码", "IMAP 取验证码", "邮箱接码"),
            Entry(OmegaIconKind.Connector, "通知监听", "看通知并回复", "通知监听"),
            Entry(OmegaIconKind.Tasks, "目标", "长期目标，可勾完成", "目标"),
            Entry(OmegaIconKind.Briefing, "管家小事", "提醒、语音、审批、账号台账", "管家小事"),
        ),
        "系统" to listOf(
            Entry(OmegaIconKind.Settings, "个人设置", "网关、模型、语音播报", "个人设置"),
            Entry(OmegaIconKind.Skill, "外观设置", "深浅色、主题色、背景、字号", "外观设置"),
            Entry(OmegaIconKind.Approval, "权限中心", "通知、无障碍、闹钟、麦克风、悬浮窗", "权限中心"),
            Entry(OmegaIconKind.Check, "诊断与日志", "自检、用量、日志导出、崩溃记录", "诊断与日志"),
            Entry(OmegaIconKind.SaveSkill, "备份恢复", "导出导入、存储管理、环境变量", "备份恢复"),
            Entry(OmegaIconKind.Agent, "新手引导", "五步引导，可重看", "新手引导"),
        ),
    )
    val sessions by vm.sessions.collectAsState()
    val gatewayOk by vm.gatewayOk.collectAsState()
    LaunchedEffect(Unit) { vm.checkGateway() }
    val pluginCount = remember { vm.pluginStore.list().size }
    val skillCount = remember { vm.skillStore.list().count { it.enabled } }
    // B 稿我的页：大标题+齿轮 / 大头像资料头 / 统计三格 / 模型沙箱插件技能卡 / 系统卡 / 其余分组 / 版本页脚
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(horizontal = DT.PagePad)) {
        item {
            Row(Modifier.fillMaxWidth().padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("我的", color = DT.Ink, fontSize = DT.PageTitle, lineHeight = DT.PageTitleLine, fontFamily = DT.Serif,
                    fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                OmegaIcon(OmegaIconKind.Settings, DT.Ink, 25)
            }
            Spacer(Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                BunAvatar(DT.ProfileAvatar)
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text("白团子", color = DT.Ink, fontSize = DT.ProfileName,
                        lineHeight = DT.ProfileNameLine, fontWeight = FontWeight.SemiBold)
                    Text("当前模型 ${vm.model}" + when (gatewayOk) { false -> " · 未连通"; true -> " · 已连通"; else -> " · 检查中" }, color = if (gatewayOk == false) DT.Danger else DT.Secondary, fontSize = 12.sp, lineHeight = 17.sp, maxLines = 1)
                    Text("一只小包子，慢慢变强中。", color = DT.Secondary, fontSize = 13.sp, lineHeight = 18.sp)
                }
                Text("›", color = DT.Tertiary, fontSize = 20.sp)
            }
            Spacer(Modifier.height(18.dp))
            StatStrip(listOf(
                Triple("${sessions.size}", "对话", DT.Ink),
                Triple("${vm.events().size}", "事项", DT.Ink),
                Triple("${vm.sandboxFiles().size}", "文件", DT.Ink)
            ))
            Spacer(Modifier.height(16.dp))
            GroupCard {
                EntryRow(OmegaIconKind.Model, "模型", "当前使用 ${vm.model} · ${vm.providerName}", status = when (gatewayOk) { false -> "未连通"; true -> "已连通"; else -> "检查中" }, statusOk = gatewayOk == true) { section = "模型与供应商" }
                EntryRow(OmegaIconKind.Sandbox, "沙箱", "隔离运行 · Alpine 终端") { section = "沙箱终端" }
                EntryRow(OmegaIconKind.Plugin, "插件", "已安装 $pluginCount 个") { section = "插件宿主与技能" }
                EntryRow(OmegaIconKind.Skill, "技能", "已启用 $skillCount 个") { section = "技能与进化" }
            }
            Spacer(Modifier.height(14.dp))
            GroupCard {
                EntryRow(OmegaIconKind.Reminder, "通知设置", "定时与提醒、通知监听") { section = "定时与提醒" }
                DividerLine()
                EntryRow(OmegaIconKind.Approval, "隐私与安全", "权限中心、账号台账") { section = "权限中心" }
                DividerLine()
                EntryRow(OmegaIconKind.FindMemory, "帮助与反馈", "新手引导、诊断与日志") { section = "新手引导" }
            }
        }
        groups.forEach { (title, entries) ->
            item {
                Text(title, color = DT.Ink, fontSize = 15.sp, lineHeight = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 2.dp, top = DT.GroupGap, bottom = 8.dp))
                GroupCard {
                    entries.forEachIndexed { i, e ->
                        if (i > 0) DividerLine()
                        EntryRow(e.kind, e.label, e.sub) { section = e.section }
                    }
                }
            }
        }
        item {
            Spacer(Modifier.height(26.dp))
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Omega v2.14.3", color = DT.Secondary, fontSize = 12.sp)
                Text("让每一次对话更简单", color = DT.Tertiary, fontSize = 11.sp)
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun ButlerScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var note by remember { mutableStateOf("") }
    FeaturePage("管家小事", "提醒、语音、审批、账号台账") {
        GroupCard {
            ListRow(OmegaIconKind.Reminder, "提醒", "一分钟后提醒示例，到点通知") { vm.send("提醒 1分钟 看一下 Omega"); onGoChat() }
            DividerLine()
            ListRow(OmegaIconKind.Voice, "语音播报", "开关朗读回复", status = if (vm.voiceOn) "已开启" else "已关闭", statusOk = vm.voiceOn) { note = vm.toggleVoice() }
            DividerLine()
            ListRow(OmegaIconKind.Approval, "审批", "删除、发送、花钱先批准", status = "闸门开") { note = "高风险动作会停在审批闸门，你批准才执行。" }
            DividerLine()
            ListRow(OmegaIconKind.Ledger, "账号台账", "只记服务和账号，密码不落盘") { vm.send("账号"); onGoChat() }
        }
        NoteBar(note)
    }
}

@Composable
fun HandsScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var target by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    fun needTarget(action: String): Boolean {
        if (target.isBlank()) { note = "先在上面填要$action 的文字、应用名或网址。"; return false }
        return true
    }
    FeaturePage("读屏点按", "先在系统无障碍里打开 Omega 手脚，才能读屏点按") {
        SectionCard("目标", "点击、输入、打开应用、网页抓取共用", OmegaIconKind.Click) {
            OmegaTextField(target, { target = it }, "文字、应用名或网址")
            NoteBar(note, isError = note.isNotEmpty())
        }
        GroupCard {
            ListRow(OmegaIconKind.ReadScreen, "读屏", "读当前屏幕文字，密码框跳过") { vm.send("读屏"); onGoChat() }
            DividerLine()
            ListRow(OmegaIconKind.Click, "点击", "按上面文字点按") { if (needTarget("点击")) { vm.send("点击 $target"); onGoChat() } }
            DividerLine()
            ListRow(OmegaIconKind.Input, "输入", "把上面文字打进输入框") { if (needTarget("输入")) { vm.send("输入 $target"); onGoChat() } }
            DividerLine()
            ListRow(OmegaIconKind.OpenApp, "打开应用", "按名字打开应用") { if (needTarget("打开")) { vm.send("打开 $target"); onGoChat() } }
            DividerLine()
            ListRow(OmegaIconKind.Web, "网页抓取", "抓上面网址正文") { if (needTarget("抓取")) { vm.send("打开网页 $target"); onGoChat() } }
            DividerLine()
            ListRow(OmegaIconKind.Back, "返回", "系统返回") { vm.send("返回"); onGoChat() }
            DividerLine()
            ListRow(OmegaIconKind.Home, "桌面", "回主屏幕") { vm.send("桌面"); onGoChat() }
        }
    }
}

@Composable
fun MemoryScreen(vm: MainViewModel) {
    var refresh by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    var confirmClear by remember { mutableStateOf(false) }
    FeaturePage("记忆", "可看可搜，越用越懂你") {
        OmegaTextField(query, { query = it }, "找记忆")
        key(refresh) {
            val lines = vm.memory().filter { query.isBlank() || it.contains(query) }
            if (lines.isEmpty()) {
                EmptyState(
                    OmegaIconKind.Memory,
                    if (query.isBlank()) "暂无记忆" else "没搜到",
                    if (query.isBlank()) "在对话里说「记住」加内容，这里就会存下来。" else "换个关键词再搜。",
                    if (query.isBlank()) "" else "清空搜索"
                ) { query = "" }
            } else {
                GroupTitle("共 ${lines.size} 条")
                GroupCard {
                    lines.forEachIndexed { i, line ->
                        if (i > 0) DividerLine()
                        ListRow(OmegaIconKind.Memory, line, "", showChevron = false, tint = OmegaTokens.Pink)
                    }
                }
                if (confirmClear) {
                    SectionCard("确认清空？", "全部记忆删掉，不能恢复", OmegaIconKind.Reminder) {
                        ButtonRow("确认清空", "取消",
                            onPrimary = { vm.clearMemory(); confirmClear = false; refresh++ },
                            onSecondary = { confirmClear = false })
                    }
                } else {
                    DangerButton("清空全部记忆", Modifier.fillMaxWidth()) { confirmClear = true }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(vm: MainViewModel) {
    var gateway by remember { mutableStateOf(vm.gateway) }
    var model by remember { mutableStateOf(vm.model) }
    var note by remember { mutableStateOf("") }
    FeaturePage("个人设置", "网关、模型、语音") {
        SectionCard("模型网关", "默认接 Magpie 本机网关", OmegaIconKind.Provider) {
            OmegaTextField(gateway, { gateway = it }, "模型网关地址")
            OmegaTextField(model, { model = it }, "模型名，auto 自动选")
            ButtonRow("保存设置", "测试连接",
                onPrimary = { vm.gateway = gateway.trim(); vm.model = model.trim(); note = "设置已保存。" },
                onSecondary = { vm.testModel(); note = "正在测试连接，结果在对话页。" })
            NoteBar(note)
        }
        GroupCard {
            ListRow(OmegaIconKind.Voice, "语音播报", "朗读智能体回复", status = if (vm.voiceOn) "已开启" else "已关闭", statusOk = vm.voiceOn) { note = vm.toggleVoice() }
            DividerLine()
            ListRow(OmegaIconKind.Approval, "隐私底线", "账号密码不外露，密钥只存本机", status = "坚守", showChevron = false)
            DividerLine()
            ListRow(OmegaIconKind.Agent, "版本", "Omega 2.4.0，一个核心其他转换", showChevron = false)
        }
    }
}

@Composable
fun SandboxScreen(vm: MainViewModel) {
    val engine = vm.terminalEngine
    var cmd by remember { mutableStateOf("") }
    var alpineMode by remember { mutableStateOf(engine.alpineReady.value) }
    var timeoutText by remember { mutableStateOf("120") }
    var showHistory by remember { mutableStateOf(false) }
    var confirmRemove by remember { mutableStateOf(false) }
    val output by engine.output.collectAsState()
    val running by engine.running.collectAsState()
    val installing by engine.installing.collectAsState()
    val installNote by engine.installNote.collectAsState()
    val alpineReady by engine.alpineReady.collectAsState()
    val history by engine.history.collectAsState()
    val jobs by engine.jobs.collectAsState()
    val scroll = rememberScrollState()
    LaunchedEffect(output) { scroll.animateScrollTo(scroll.maxValue) }
    FeaturePage("沙箱", "真终端 / Alpine 状态 · /workspace 挂载") {
        SectionCard("终端", if (alpineMode) "Alpine 里运行，工作目录 /root，文件在 /workspace" else "系统 sh 运行，工作目录是沙箱目录", OmegaIconKind.Terminal) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip("Alpine", alpineMode) { alpineMode = true }
                Chip("系统", !alpineMode) { alpineMode = false }
                Chip("历史 ${history.size}", showHistory) { showHistory = !showHistory }
            }
            OmegaTextField(cmd, { cmd = it }, "命令，如 uname -m")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip("uname -m", false) { cmd = "uname -m"; engine.run("uname -m", alpineMode, 30) }
                Chip("echo 测试", false) { cmd = "echo hello-omega > a.txt; cat a.txt"; engine.run("echo hello-omega > a.txt; cat a.txt", alpineMode, 30) }
                Chip("装 python3", false) { alpineMode = true; cmd = "apk add --no-cache python3 && python3 --version" }
            }
            PrimaryButton("运行", Modifier.fillMaxWidth(), enabled = !running && cmd.isNotBlank()) {
                engine.run(cmd, alpineMode, timeoutText.toLongOrNull() ?: 120); cmd = ""
            }
            Box(
                Modifier.fillMaxWidth().height(180.dp).clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF211D19)).padding(14.dp)
            ) {
                Text(
                    output.ifBlank { "$ 待运行" },
                    color = Color(0xFFE8DFCE), fontFamily = FontFamily.Monospace,
                    fontSize = 13.sp, lineHeight = 19.sp,
                    modifier = Modifier.fillMaxSize().verticalScroll(scroll)
                )
            }
            if (running) LoadingRow("运行中，可点停止。超时自动熔断。")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.weight(1f)) { OmegaTextField(timeoutText, { timeoutText = it }, "超时秒数") }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PrimaryButton("运行", Modifier.weight(1f), enabled = !running && cmd.isNotBlank()) {
                    engine.run(cmd, alpineMode, timeoutText.toLongOrNull() ?: 120); cmd = ""
                }
                SecondaryButton("后台运行", Modifier.weight(1f)) {
                    if (cmd.isNotBlank()) { engine.run(cmd, alpineMode, 30, background = true); cmd = "" }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                DangerButton("停止", Modifier.weight(1f)) { engine.stop() }
                SecondaryButton("清屏", Modifier.weight(1f)) { engine.clearOutput() }
            }
            if (showHistory) {
                if (history.isEmpty()) {
                    Text("暂无历史命令。", color = OmegaTokens.Muted, fontSize = 13.sp)
                } else {
                    history.reversed().take(20).forEach { h ->
                        Row(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(DT.Card)
                                .clickable { cmd = h }.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OmegaIcon(OmegaIconKind.Clock, OmegaTokens.Muted, 18)
                            Spacer(Modifier.width(8.dp))
                            Text(h, color = OmegaTokens.Ink, fontFamily = FontFamily.Monospace, fontSize = 13.sp, modifier = Modifier.weight(1f))
                        }
                    }
                    DangerButton("清空历史", Modifier.fillMaxWidth()) { engine.clearHistory() }
                }
            }
            if (jobs.isNotEmpty()) {
                GroupTitle("后台任务")
                jobs.forEach { Text(it, color = OmegaTokens.Muted, fontSize = 12.sp) }
            }
        }
        SectionCard(
            "Alpine Linux",
            when {
                alpineReady -> "已安装，rootfs 约 ${engine.rootfsSizeMb()}MB。apk add 可装 python3、node。"
                installing -> "正在下载安装，包体积约 3.9MB，装完约 15MB。"
                else -> "未安装。首次点安装从 Alpine 官方源下载 rootfs 约 3.9MB，校验后解压到数据家。"
            },
            OmegaIconKind.Sandbox
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                StatusPill(if (alpineReady) "Alpine 就绪" else "未安装", alpineReady)
                Spacer(Modifier.width(8.dp))
                StatusPill(if (engine.prootAvailable()) "proot 已打包" else "proot 缺失", engine.prootAvailable())
            }
            if (installing) LoadingRow(installNote.ifBlank { "安装中…" }) else NoteBar(installNote, isError = installNote.contains("失败") || installNote.contains("缺失"))
            if (!alpineReady) {
                PrimaryButton(if (installing) "安装中…" else "安装 Alpine", Modifier.fillMaxWidth(), enabled = !installing) { engine.installAlpine() }
            } else if (confirmRemove) {
                ButtonRow("确认删除 rootfs", "取消",
                    onPrimary = { engine.removeAlpine(); confirmRemove = false; alpineMode = false },
                    onSecondary = { confirmRemove = false })
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SecondaryButton("装 python3", Modifier.weight(1f)) { cmd = "apk add --no-cache python3 && python3 --version"; alpineMode = true }
                    SecondaryButton("装 nodejs", Modifier.weight(1f)) { cmd = "apk add --no-cache nodejs && node --version"; alpineMode = true }
                    DangerButton("删除", Modifier.weight(0.7f)) { confirmRemove = true }
                }
            }
        }
        GroupTitle("沙箱文件，点预览")
        val files = vm.sandboxFiles()
        if (files.isEmpty()) {
            EmptyState(OmegaIconKind.Files, "沙箱暂无文件", "在终端运行 echo hello > /workspace/a.txt 就会出现在这里。")
        } else {
            GroupCard {
                files.take(50).forEachIndexed { i, f ->
                    if (i > 0) DividerLine()
                    ListRow(OmegaIconKind.Files, f, "沙箱文件") { cmd = "cat /workspace/$f"; alpineMode = alpineReady }
                }
            }
        }
    }
}

@Composable
fun SkillScreen(vm: MainViewModel) {
    var name by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    FeaturePage("技能与进化", "教训自动生效，技能沉淀带版本备份") {
        key(refresh) {
            val skills = vm.skills()
            GroupTitle("已沉淀技能")
            if (skills.isEmpty()) {
                EmptyState(OmegaIconKind.Skill, "暂无技能", "把一次做成的做法沉淀下来，下次直接复用。")
            } else {
                GroupCard {
                    skills.forEachIndexed { i, s ->
                        if (i > 0) DividerLine()
                        ListRow(OmegaIconKind.Skill, s, "已沉淀，带版本备份", status = "可用", tint = OmegaTokens.Pink)
                    }
                }
            }
            val lessons = vm.lessons()
            GroupTitle("教训，自动拼进模型提示词")
            if (lessons.isEmpty()) {
                EmptyState(OmegaIconKind.Lesson, "暂无教训", "在对话里说「教训」加内容，或纠正一次就会记下。")
            } else {
                GroupCard {
                    lessons.forEachIndexed { i, l ->
                        if (i > 0) DividerLine()
                        ListRow(OmegaIconKind.Lesson, l, "", showChevron = false)
                    }
                }
                SecondaryButton("回滚上一版教训", Modifier.fillMaxWidth()) { vm.send("回滚"); note = "已请求回滚，结果在对话页。" }
            }
        }
        SectionCard("沉淀技能", "名字加做法，保存后可复用", OmegaIconKind.SaveSkill) {
            OmegaTextField(name, { name = it }, "技能名字")
            OmegaTextField(content, { content = it }, "技能内容", minLines = 3)
            PrimaryButton("沉淀技能", Modifier.fillMaxWidth()) {
                if (name.isNotBlank() && content.isNotBlank()) {
                    vm.saveSkill(name, content); name = ""; content = ""; refresh++; note = "技能已沉淀。"
                } else note = "名字和内容都要填。"
            }
            NoteBar(note, isError = note.contains("都要填"))
        }
        SectionCard("进化规则", "", OmegaIconKind.Evolution) {
            Text("教训自动生效能回滚；高风险动作仍先审批。进化只改记忆和技能，不改自身代码。", color = OmegaTokens.Muted, fontSize = 13.sp, lineHeight = 20.sp)
        }
    }
}
