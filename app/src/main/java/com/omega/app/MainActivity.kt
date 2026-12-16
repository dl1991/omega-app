package com.omega.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = OmegaTokens.Accent,
                    secondary = OmegaTokens.Pink,
                    background = OmegaTokens.Bg,
                    surface = Color.White,
                    onBackground = OmegaTokens.Ink,
                    onSurface = OmegaTokens.Ink,
                )
            ) { OmegaApp() }
        }
    }
}

// Omega 设计令牌：简洁深色、极光毛玻璃、细线图标、白色团子单色
object OmegaTokens {
    val Bg = Color(0xFFF5F7FB)
    val Ink = Color(0xFF17202A)
    val Muted = Color(0xFF7A8699)
    val Accent = Color(0xFF2E7CF6)
    val Pink = Color(0xFFE85D8A)
    val Mint = Color(0xFF0E9F7A)
    val Glass = Color.White
    val GlassStrong = Color(0xFFEEF4FF)
    val Stroke = Color(0xFFE3E9F2)
    val Radius = 16.dp
}

@Composable
fun AuroraBackground(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize().background(OmegaTokens.Bg))
}

@Composable
fun GlassCard(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.99f else 1f, spring(dampingRatio = 0.6f, stiffness = 420f), label = "press")
    var m = modifier.fillMaxWidth().scale(scale)
        .clip(RoundedCornerShape(OmegaTokens.Radius))
        .background(Color.White)
        .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(OmegaTokens.Radius))
    if (onClick != null) m = m.clickable(interactionSource = interaction, indication = null) { onClick() }
    Box(m) { Column(Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) { content() } }
}

@Composable
fun PageTitle(title: String, sub: String = "") {
    Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 4.dp)) {
        Text(title, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = OmegaTokens.Ink)
        if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted, fontSize = 13.sp)
    }
}

@Composable
fun Chip(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.clip(RoundedCornerShape(50))
            .background(if (selected) OmegaTokens.Accent else Color.White)
            .border(1.dp, if (selected) OmegaTokens.Accent else OmegaTokens.Stroke, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 7.dp)
            .semantics { contentDescription = label }
    ) { Text(label, color = if (selected) Color.White else OmegaTokens.Muted, fontSize = 13.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium) }
}

/** 白色团子头像：单色、闭眼微笑，不要五颜六色，不要机器人脑袋 */
@Composable
fun BlobAvatar(sizeDp: Int = 40) {
    Canvas(Modifier.size(sizeDp.dp).semantics { contentDescription = "Omega 白色团子头像" }) {
        val w = size.width; val h = size.height
        drawRoundRect(Color(0xFF17202A), cornerRadius = CornerRadius(w * 0.30f, w * 0.30f))
        drawRoundRect(OmegaTokens.Stroke, cornerRadius = CornerRadius(w * 0.30f, w * 0.30f), style = Stroke(1.5f))
        val blob = Path().apply {
            moveTo(w * 0.24f, h * 0.86f)
            cubicTo(w * 0.20f, h * 0.52f, w * 0.34f, h * 0.30f, w * 0.56f, h * 0.30f)
            cubicTo(w * 0.78f, h * 0.30f, w * 0.86f, h * 0.52f, w * 0.84f, h * 0.86f)
            close()
        }
        drawPath(blob, Color.White)
        val sw = w * 0.045f
        drawArc(Color(0xFF17202A), 15f, 140f, false, Offset(w * 0.38f, h * 0.50f), Size(w * 0.14f, h * 0.10f), style = Stroke(sw, cap = StrokeCap.Round))
        drawArc(Color(0xFF17202A), 15f, 140f, false, Offset(w * 0.60f, h * 0.50f), Size(w * 0.14f, h * 0.10f), style = Stroke(sw, cap = StrokeCap.Round))
        drawArc(Color(0xFF17202A), 20f, 130f, false, Offset(w * 0.47f, h * 0.60f), Size(w * 0.18f, h * 0.13f), style = Stroke(sw, cap = StrokeCap.Round))
    }
}

// ---------- 自绘细线图标：统一线宽圆角，覆盖全部现有功能 ----------
enum class OmegaIconKind {
    Chat, Tasks, Files, Cocoon, Mine, Agent, SubAgent, Memory, FindMemory, Skill, SaveSkill,
    Lesson, Evolution, Rollback, Model, Provider, Group, TestConn, Sandbox, Terminal, Calc,
    Plugin, ConnectApp, Connector, Briefing, Reminder, Voice, Approval, Ledger, Settings,
    Clock, Device, ReadScreen, Click, Input, Back, Home, OpenApp, Web, Check, Send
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
            OmegaIconKind.Settings -> { circ(0.50f, 0.50f, 0.16f, c, w); for (a in 0..7) { val r = a * Math.PI / 4; ln(0.50f + 0.26f * kotlin.math.cos(r).toFloat(), 0.50f + 0.26f * kotlin.math.sin(r).toFloat(), 0.50f + 0.36f * kotlin.math.cos(r).toFloat(), 0.50f + 0.36f * kotlin.math.sin(r).toFloat(), c, w) } }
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
        color = OmegaTokens.Pink.copy(alpha = alpha),
        fontSize = 16.sp, fontWeight = FontWeight.Medium
    )
}

@Composable
fun OmegaTextField(value: String, onChange: (String) -> Unit, label: String, modifier: Modifier = Modifier, minLines: Int = 1) {
    Column(modifier.fillMaxWidth()) {
        Text(label, color = OmegaTokens.Muted, fontSize = 12.sp, fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(start = 4.dp, bottom = 5.dp))
        OutlinedTextField(
            value = value, onValueChange = onChange, minLines = minLines,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = OmegaTokens.Ink, unfocusedTextColor = OmegaTokens.Ink,
                focusedBorderColor = OmegaTokens.Accent, unfocusedBorderColor = Color.Transparent,
                cursorColor = OmegaTokens.Accent,
                focusedContainerColor = Color(0xFFF0F3F8), unfocusedContainerColor = Color(0xFFF0F3F8)
            )
        )
    }
}

@Composable
fun OmegaButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    PrimaryButton(text, modifier) { onClick() }
}

@Composable
fun EntryRow(kind: OmegaIconKind, label: String, sub: String = "", status: String = "", onClick: () -> Unit) {
    Box(Modifier.padding(horizontal = 16.dp, vertical = 3.dp)) {
        GroupCard { ListRow(kind, label, sub, status = status) { onClick() } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OmegaApp(vm: MainViewModel = viewModel()) {
    var tab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        Triple("对话", OmegaIconKind.Chat, 0),
        Triple("事项", OmegaIconKind.Tasks, 1),
        Triple("文件", OmegaIconKind.Files, 2),
        Triple("信息茧房", OmegaIconKind.Cocoon, 3),
        Triple("我的", OmegaIconKind.Mine, 4),
    )
    Box(Modifier.fillMaxSize().background(OmegaTokens.Bg)) {
        AuroraBackground()
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                Row(
                    Modifier.fillMaxWidth().statusBarsPadding().padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BlobAvatar(32)
                    Spacer(Modifier.width(10.dp))
                    Text("Omega", color = OmegaTokens.Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Row(
                        Modifier.clip(RoundedCornerShape(50)).background(Color(0xFFEEF2F8))
                            .padding(3.dp)
                    ) {
                        listOf("智能体" to 0, "信息茧房" to 3).forEach { (label, target) ->
                            val on = (target == 0 && tab != 3) || (target == 3 && tab == 3)
                            Box(
                                Modifier.clip(RoundedCornerShape(50))
                                    .background(if (on) OmegaTokens.Accent else Color.Transparent)
                                    .clickable { tab = target }
                                    .padding(horizontal = 12.dp, vertical = 5.dp)
                                    .semantics { contentDescription = label }
                            ) { Text(label, color = if (on) Color.White else OmegaTokens.Muted, fontSize = 13.sp) }
                        }
                    }
                }
            },
            bottomBar = {
                Row(
                    Modifier.fillMaxWidth().navigationBarsPadding().background(Color.White).border(1.dp, OmegaTokens.Stroke).padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    tabs.forEach { (label, kind, idx) ->
                        val on = tab == idx
                        val scale by animateFloatAsState(if (on) 1.06f else 1f, spring(dampingRatio = 0.5f, stiffness = 380f), label = "tab")
                        Column(
                            Modifier.weight(1f).scale(scale)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.Transparent)
                                .clickable { tab = idx }
                                .padding(vertical = 4.dp)
                                .semantics { contentDescription = label + "页" },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            OmegaIcon(kind, if (on) OmegaTokens.Accent else OmegaTokens.Muted, 22)
                            Text(label, color = if (on) OmegaTokens.Accent else OmegaTokens.Muted, fontSize = 10.sp)
                        }
                    }
                }
            }
        ) { padding ->
            Column(Modifier.padding(padding).fillMaxSize()) {
                when (tab) {
                    0 -> ChatScreen(vm)
                    1 -> TasksScreen(vm)
                    2 -> FilesScreen(vm)
                    3 -> CocoonScreen(vm)
                    else -> MineScreen(vm) { tab = 0 }
                }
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
    val terminal by vm.terminal.collectAsState()
    var input by remember { mutableStateOf("") }
    var showSessions by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }
    var renameId by remember { mutableStateOf<String?>(null) }
    var renameText by remember { mutableStateOf("") }
    val sessions by vm.sessions.collectAsState()
    val currentId by vm.currentId.collectAsState()
    val listState = rememberLazyListState()
    val voiceLauncher = androidx.activity.compose.rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()) { r ->
        val txt = r.data?.getStringArrayListExtra(android.speech.RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
        if (!txt.isNullOrBlank()) { input = txt; vm.send(txt); input = "" }
    }
    LaunchedEffect(messages.size, busy) {
        val n = messages.size + if (busy) 1 else 0
        if (n > 0) listState.animateScrollToItem(n - 1)
    }
    Box(Modifier.fillMaxSize()) {
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Chip("会话 ${sessions.size}", false) { showSessions = true }
            Spacer(Modifier.width(8.dp))
            Text(vm.currentTitle, color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.weight(1f))
            Chip("新建", false) { vm.newSession() }
        }
        Row(
            Modifier.padding(horizontal = 16.dp, vertical = 2.dp).fillMaxWidth()
                .clip(RoundedCornerShape(14.dp)).background(Color.White)
                .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(14.dp))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BlobAvatar(26)
            Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f)) {
                Text(vm.providerName + " · " + vm.model, color = OmegaTokens.Ink, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                Text(if (busy) "思考中，任务进行中" else "就绪，说一句话就办", color = OmegaTokens.Muted, fontSize = 11.sp)
            }
            StatusPill(if (busy) "忙碌" else "就绪", !busy)
        }
        Row(Modifier.padding(horizontal = 16.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            OmegaIcon(OmegaIconKind.Terminal, OmegaTokens.Mint, 18)
            Text(terminal.lineSequence().firstOrNull()?.take(28) ?: "终端就绪", color = OmegaTokens.Muted, fontFamily = FontFamily.Monospace, fontSize = 11.sp, modifier = Modifier.weight(1f))
            Chip("ls", false) { vm.runSandbox("ls -la") }
            Chip("简报", false) { vm.send("简报") }
            Chip("读屏", false) { vm.send("读屏") }
            Chip("报时", false) { vm.send("几点") }
        }
        LazyColumn(state = listState, modifier = Modifier.weight(1f)) {
            items(messages) { m ->
                val mine = m.who == "主人"
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start,
                    verticalAlignment = Alignment.Top
                ) {
                    if (!mine) { BlobAvatar(32); Spacer(Modifier.width(8.dp)) }
                    Box(
                        Modifier.fillMaxWidth(0.82f).clip(RoundedCornerShape(22.dp))
                            .background(if (mine) Color(0xFFDCEBFF) else Color.White)
                            .border(1.dp, if (mine) OmegaTokens.Accent.copy(alpha = 0.5f) else OmegaTokens.Stroke, RoundedCornerShape(22.dp))
                            .padding(14.dp)
                    ) {
                        val mono = m.text.contains("退出码") || m.text.contains("\n$")
                        Text(
                            m.text, color = OmegaTokens.Ink, fontSize = 15.sp,
                            fontFamily = if (mono) FontFamily.Monospace else FontFamily.Default
                        )
                    }
                }
            }
            if (busy) item { ThinkingText() }
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = input, onValueChange = { input = it },
                placeholder = { Text("发消息或按住说话…", color = OmegaTokens.Muted) },
                modifier = Modifier.weight(1f).semantics { contentDescription = "输入框" },
                shape = RoundedCornerShape(50),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = OmegaTokens.Ink, unfocusedTextColor = OmegaTokens.Ink,
                    focusedBorderColor = OmegaTokens.Accent, unfocusedBorderColor = OmegaTokens.Stroke,
                    cursorColor = OmegaTokens.Accent,
                    focusedContainerColor = Color.White, unfocusedContainerColor = Color.White
                )
            )
            Spacer(Modifier.width(8.dp))
            Box(
                Modifier.size(44.dp).clip(CircleShape).background(Color.White)
                    .border(1.dp, OmegaTokens.Stroke, CircleShape)
                    .clickable { try { voiceLauncher.launch(voiceIntent()) } catch (e: Exception) {} }
                    .semantics { contentDescription = "语音输入" },
                contentAlignment = Alignment.Center
            ) { OmegaIcon(OmegaIconKind.Voice, OmegaTokens.Accent, 22) }
            Spacer(Modifier.width(8.dp))
            Box(
                Modifier.size(44.dp).clip(CircleShape)
                    .background(if (busy) OmegaTokens.Muted else OmegaTokens.Accent)
                    .clickable(enabled = !busy) { vm.send(input); input = "" }
                    .semantics { contentDescription = "发送按钮" },
                contentAlignment = Alignment.Center
            ) { OmegaIcon(OmegaIconKind.Send, Color.White, 24) }
        }
    }
    if (showSessions) {
        Box(Modifier.fillMaxSize().background(Color(0x66000000)).clickable { showSessions = false })
        Column(
            Modifier.fillMaxHeight().width(308.dp).background(Color.White)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BlobAvatar(34)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("Omega", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("会话抽屉", color = OmegaTokens.Muted, fontSize = 12.sp)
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
                        Column(
                            Modifier.fillMaxWidth().padding(vertical = 3.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (on) OmegaTokens.GlassStrong else Color(0xFFF7F9FC))
                                .clickable { vm.switchSession(sess.id); showSessions = false }
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Text(sess.title, color = if (on) OmegaTokens.Accent else OmegaTokens.Ink,
                                fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("${sess.messages.size} 条消息" + if (on) " · 当前" else "",
                                color = OmegaTokens.Muted, fontSize = 12.sp)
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
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            filters.forEachIndexed { i, f -> Chip(f, filter == i) { filter = i } }
        }
        Spacer(Modifier.height(8.dp))
        if (lines.isEmpty()) {
            Box(Modifier.padding(horizontal = 16.dp)) {
                EmptyState(OmegaIconKind.Tasks, "暂无事项", "在对话里交代一件事，这里就会出现进度和审批状态。")
            }
        }
        LazyColumn {
            items(lines.reversed()) { line ->
                GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 3.dp)) {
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
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            filters.forEachIndexed { i, f -> Chip(f, filter == i) { filter = i } }
        }
        Spacer(Modifier.height(8.dp))
        if (files.isEmpty()) {
            Box(Modifier.padding(horizontal = 16.dp)) {
                EmptyState(OmegaIconKind.Files, "还没有文件", "让智能体写文件，或在下面新建、运行命令生成。")
            }
        }
        var newName by remember { mutableStateOf("note.txt") }
        var newText by remember { mutableStateOf("") }
        var frefresh by remember { mutableIntStateOf(0) }
        key(frefresh) {
        files.forEach { f ->
            EntryRow(OmegaIconKind.Files, f, "点预览，长按删除走下面") { vm.runSandbox("cat \"$f\" | head -n 40") }
        }
        }
        Box(Modifier.padding(horizontal = 16.dp)) {
            SectionCard("新建文件", "写进数据家沙箱目录", OmegaIconKind.SaveSkill) {
                OmegaTextField(newName, { newName = it }, "文件名")
                OmegaTextField(newText, { newText = it }, "文件内容", minLines = 3)
                ButtonRow("新建文件", "删除该文件",
                    onPrimary = { vm.createFile(newName, newText); frefresh++ },
                    onSecondary = { vm.deleteFile(newName); frefresh++ })
            }
        }
        Spacer(Modifier.height(10.dp))
        Box(Modifier.padding(horizontal = 16.dp)) {
            SectionCard("终端", "在沙箱目录运行命令", OmegaIconKind.Terminal) {
                Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color(0xFF101820)).padding(14.dp)) {
                    Text(terminal.ifBlank { "$ 待运行" }, color = Color(0xFF7EE2B8), fontFamily = FontFamily.Monospace, fontSize = 13.sp, lineHeight = 19.sp)
                }
                OmegaTextField(cmd, { cmd = it }, "命令")
                PrimaryButton("运行命令", Modifier.fillMaxWidth()) { vm.runSandbox(cmd) }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun CocoonScreen(vm: MainViewModel) {
    var filter by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("信息茧房", "只装你关心的，越用越懂你")
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("最近", filter == 0) { filter = 0 }
            Chip("收藏", filter == 1) { filter = 1 }
        }
        Spacer(Modifier.height(8.dp))
        GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                OmegaIcon(OmegaIconKind.Briefing, OmegaTokens.Pink, 24)
                Spacer(Modifier.width(8.dp))
                Text("晨间小报", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
            Spacer(Modifier.height(6.dp))
            Text("今日 Top3", color = OmegaTokens.Accent, fontSize = 13.sp)
            Text(vm.briefing(), color = OmegaTokens.Ink, fontSize = 14.sp)
            Text(
                if (filter == 1) "收藏：暂无，在对话里说记住即可收藏。" else "最近记忆：" + (vm.memory().lastOrNull() ?: "暂无"),
                color = OmegaTokens.Muted, fontSize = 13.sp
            )
            OmegaButton("生成今日简报") { vm.send("简报") }
        }
        GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                OmegaIcon(OmegaIconKind.SubAgent, OmegaTokens.Ink, 24)
                Spacer(Modifier.width(8.dp))
                Text("子智能体", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
            Spacer(Modifier.height(8.dp))
            OmegaCore.agents.forEach { a ->
                Row(Modifier.padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                    BlobAvatar(30)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(a.role, color = OmegaTokens.Ink, fontSize = 15.sp)
                        Text(if (a.resident) "常驻" else "临时，干完退役沉淀", color = OmegaTokens.Muted, fontSize = 12.sp)
                    }
                    Box(Modifier.size(8.dp).clip(CircleShape).background(OmegaTokens.Mint))
                }
            }
        }
        Spacer(Modifier.height(16.dp))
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
    else -> "读屏点击输入都在一页"
}

@Composable
fun MineScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var section by remember { mutableStateOf("菜单") }
    if (section != "菜单") {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.padding(start = 12.dp, top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.clip(RoundedCornerShape(50)).background(OmegaTokens.Glass)
                        .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(50))
                        .clickable { section = "菜单" }.padding(horizontal = 14.dp, vertical = 8.dp)
                        .semantics { contentDescription = "返回我的菜单" }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OmegaIcon(OmegaIconKind.Back, OmegaTokens.Ink, 18)
                        Spacer(Modifier.width(4.dp))
                        Text("我的", color = OmegaTokens.Ink, fontSize = 14.sp)
                    }
                }
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(section, color = OmegaTokens.Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Text(sectionSub(section), color = OmegaTokens.Muted, fontSize = 12.sp)
                }
            }
            Box(Modifier.weight(1f)) {
                when (section) {
                    "连接应用" -> ConnectScreen(vm)
                    "模型与供应商" -> ModelScreen(vm)
                    "沙箱终端" -> SandboxScreen(vm)
                    "插件与技能导入" -> PluginSkillScreen(vm)
                    "技能与进化" -> SkillScreen(vm)
                    "记忆" -> MemoryScreen(vm)
                    "信息茧房" -> CocoonScreen(vm)
                    "子智能体派活" -> DispatchScreen(vm, onGoChat)
                    "浏览器" -> BrowserScreen(vm)
                    "定时与提醒" -> ScheduleScreen(vm)
                    "邮箱接码" -> MailScreen(vm)
                    "通知监听" -> NotifyScreen(vm)
                    "目标" -> GoalScreen(vm)
                    "权限中心" -> PermissionGuideScreen(vm)
                    "管家小事" -> ButlerScreen(vm, onGoChat)
                    "手脚操控" -> HandsScreen(vm, onGoChat)
                    else -> SettingsScreen(vm)
                }
            }
        }
        return
    }
    val groups: List<Pair<String, List<Entry>>> = listOf(
        "智能体" to listOf(
            Entry(OmegaIconKind.SubAgent, "子智能体派活", "日常、编程、手脚，选角色派活", "子智能体派活"),
            Entry(OmegaIconKind.Cocoon, "信息茧房", "晨间小报、收藏、子智能体状态", "信息茧房"),
        ),
        "记忆进化" to listOf(
            Entry(OmegaIconKind.Memory, "记忆", "可看可搜可清空", "记忆"),
            Entry(OmegaIconKind.Skill, "技能与进化", "技能、沉淀、教训、回滚", "技能与进化"),
        ),
        "模型" to listOf(
            Entry(OmegaIconKind.Model, "模型与供应商", "供应商、模型组、Key、测试连接", "模型与供应商"),
        ),
        "工具" to listOf(
            Entry(OmegaIconKind.Sandbox, "沙箱终端", "Alpine Linux、命令、文件挂载", "沙箱终端"),
            Entry(OmegaIconKind.Web, "浏览器", "内置浏览器，登录态保存", "浏览器"),
            Entry(OmegaIconKind.Plugin, "插件与技能导入", "清单预检、启用停用、熔断", "插件与技能导入"),
            Entry(OmegaIconKind.ConnectApp, "连接应用", "网关、邮箱、微信等", "连接应用"),
            Entry(OmegaIconKind.ReadScreen, "手脚操控", "读屏、点击、输入、打开应用", "手脚操控"),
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
            Entry(OmegaIconKind.Approval, "权限中心", "通知、无障碍、闹钟、麦克风", "权限中心"),
        ),
    )
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            Column(Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BlobAvatar(40)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Omega", color = OmegaTokens.Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("私人管家 · 编程智能体", color = OmegaTokens.Muted, fontSize = 13.sp)
                    }
                }
            }
        }
        groups.forEach { (title, entries) ->
            item {
                Text(
                    title, color = OmegaTokens.Muted, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 2.dp)
                )
            }
            items(entries) { e -> EntryRow(e.kind, e.label, e.sub) { section = e.section } }
        }
        item { Spacer(Modifier.height(18.dp)) }
    }
}

@Composable
fun ConnectScreen(vm: MainViewModel) {
    var query by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    val apps = listOf(
        Triple("Magpie 网关", "本机模型网关，点测连通", "已连接"),
        Triple("微信", "点打开应用，无官方接口", "可打开"),
        Triple("QQ", "点打开应用，无官方接口", "可打开"),
        Triple("飞书", "点打开应用，无官方接口", "可打开"),
        Triple("QQ邮箱", "点走邮箱接码取验证码", "接码"),
        Triple("网易邮箱", "点走邮箱接码取验证码", "接码"),
        Triple("Gmail", "点走邮箱接码取验证码", "接码"),
    ).filter { query.isBlank() || it.first.contains(query, ignoreCase = true) }
    FeaturePage("连接应用", "已连接和可连接，密钥不落盘") {
        OmegaTextField(query, { query = it }, "搜索应用")
        if (apps.isEmpty()) {
            EmptyState(OmegaIconKind.ConnectApp, "没找到这个应用", "换个名字搜，或在对话里说打开应用名。", "清空搜索") { query = "" }
        } else {
            GroupCard {
                apps.forEachIndexed { i, (name, sub, status) ->
                    if (i > 0) DividerLine()
                    ListRow(OmegaIconKind.Connector, name, sub, status = status, statusOk = status == "已连接") {
                        when {
                            name.contains("Magpie") -> { vm.testModel(); note = "正在测 Magpie 连通，结果在对话页。" }
                            name.contains("邮箱") || name.contains("Gmail") -> { vm.fetchMailCode(); note = "正在邮箱取码，结果在邮箱接码页。" }
                            else -> { vm.send("打开 $name"); note = "已请求打开 $name。" }
                        }
                    }
                }
            }
        }
        NoteBar(note)
        SectionCard("连接说明", "", OmegaIconKind.Approval) {
            Text("微信、QQ、飞书没有给个人智能体的官方接口，这里只能打开应用加手脚操控，不假装已接通。邮箱走 IMAP 接码，网关走本机 Magpie。", color = OmegaTokens.Muted, fontSize = 13.sp, lineHeight = 20.sp)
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
    FeaturePage("手脚", "先在系统无障碍里打开 Omega 手脚，才能读屏点按") {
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
            ListRow(OmegaIconKind.Agent, "版本", "Omega 2.3.0，一个核心其他转换", showChevron = false)
        }
    }
}

@Composable
fun ModelScreen(vm: MainViewModel) {
    var refresh by remember { mutableIntStateOf(0) }
    var keyInput by remember { mutableStateOf("") }
    var manualModel by remember { mutableStateOf("") }
    var editId by remember { mutableStateOf<String?>(null) }
    var note by remember { mutableStateOf("") }
    val modelIds by vm.modelIds.collectAsState()
    val modelNote by vm.modelNote.collectAsState()
    val ctx = androidx.compose.ui.platform.LocalContext.current
    FeaturePage("模型与供应商", "当前 ${vm.providerName} · ${vm.model}。预置可改，模型从接口拉。") {
        SectionCard("当前供应商", vm.maskedKey() + "，Key 只存本机脱敏。Magpie 可不填。", OmegaIconKind.Model) {
            OmegaTextField(keyInput, { keyInput = it }, "填 Key（保存后清空）")
            ButtonRow("保存 Key", "拉取模型",
                onPrimary = { vm.setApiKey(keyInput); keyInput = ""; note = "Key 已保存到本机。" },
                onSecondary = { vm.fetchModels() })
            ButtonRow("测试连接", "查用量",
                onPrimary = { vm.testModel() },
                onSecondary = { vm.usageInfo() })
            if (modelNote.contains("正在") || modelNote.contains("拉取中")) LoadingRow(modelNote)
            else NoteBar(modelNote, isError = modelNote.contains("失败"))
            NoteBar(note)
            OmegaTextField(manualModel, { manualModel = it }, "手动填模型名（默认模型可改）")
            SecondaryButton("设为当前模型", Modifier.fillMaxWidth()) {
                if (manualModel.isNotBlank()) { vm.pickModel(manualModel.trim()); refresh++ }
            }
        }
        if (modelIds.isNotEmpty()) {
            GroupTitle("接口拉到的模型，点选生效")
            GroupCard {
                modelIds.take(80).forEachIndexed { i, id ->
                    if (i > 0) DividerLine()
                    ListRow(OmegaIconKind.Model, id, "", status = if (id == vm.model) "使用中" else "", showChevron = false) {
                        vm.pickModel(id); refresh++
                    }
                }
            }
        }
        key(refresh) {
            val providers = vm.providerList()
            listOf("local" to "本机", "free" to "免费", "official" to "官方", "custom" to "自定义").forEach { (g, label) ->
                val inGroup = providers.filter { it.group == g }
                if (inGroup.isNotEmpty()) {
                    GroupTitle(label)
                    GroupCard {
                        inGroup.forEachIndexed { i, p ->
                            if (i > 0) DividerLine()
                            Column {
                                ListRow(
                                    OmegaIconKind.Provider, p.name,
                                    p.effectiveBaseUrl().ifBlank { "地址未填，点编辑补" },
                                    status = if (p.name == vm.providerName) "使用中" else p.protocol,
                                    statusOk = p.name == vm.providerName
                                ) { editId = if (editId == p.id) null else p.id }
                                if (editId == p.id) {
                                    ProviderEditForm(vm, p, ctx,
                                        onDone = { editId = null; refresh++ },
                                        onUse = { vm.useProvider(p); refresh++ })
                                } else {
                                    Row(
                                        Modifier.padding(start = 64.dp, end = 14.dp, bottom = 12.dp),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        SecondaryButton("使用", Modifier.weight(1f)) { vm.useProvider(p); refresh++ }
                                        SecondaryButton("编辑", Modifier.weight(1f)) { editId = p.id }
                                    }
                                }
                            }
                        }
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
            PrimaryButton("添加", Modifier.fillMaxWidth()) {
                if (newName.isNotBlank() && newUrl.isNotBlank()) {
                    vm.upsertProvider(
                        com.omega.app.data.Provider(
                            id = "custom-" + System.currentTimeMillis(), name = newName.trim(),
                            group = "custom", baseUrl = newUrl.trim(), defaultModel = newModel.trim()
                        )
                    )
                    newName = ""; newUrl = ""; newModel = ""; refresh++; note = "供应商已添加。"
                } else note = "名字和地址都要填。"
            }
        }
        SectionCard("模型组映射", "按用途映射到模型名，可改，点使用生效", OmegaIconKind.Group) {
            com.omega.app.data.ModelCatalog.groupSeeds.forEach { (g, _) ->
                var text by remember(refresh, g) { mutableStateOf(vm.groupModel(g)) }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Column(Modifier.width(64.dp)) {
                        Text(g, color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(com.omega.app.data.ModelCatalog.groupLabels[g] ?: "", color = OmegaTokens.Muted, fontSize = 11.sp)
                    }
                    Box(Modifier.weight(1f)) { OmegaTextField(text, { text = it }, "映射模型") }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SecondaryButton("保存映射", Modifier.weight(1f)) { vm.setGroupModel(g, text); note = "$g 已映射到 $text。" }
                    SecondaryButton("使用该组", Modifier.weight(1f)) { vm.setGroupModel(g, text); vm.applyGroup(g); refresh++ }
                }
            }
        }
    }
}

@Composable
fun ProviderEditForm(
    vm: MainViewModel,
    p: com.omega.app.data.Provider,
    ctx: android.content.Context,
    onDone: () -> Unit,
    onUse: () -> Unit
) {
    var name by remember(p.id) { mutableStateOf(p.name) }
    var url by remember(p.id) { mutableStateOf(p.baseUrl) }
    var defModel by remember(p.id) { mutableStateOf(p.defaultModel) }
    var group by remember(p.id) { mutableStateOf(p.group) }
    var protocol by remember(p.id) { mutableStateOf(p.protocol) }
    Column(
        Modifier.padding(start = 64.dp, end = 14.dp, bottom = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (p.note.isNotEmpty()) Text(p.note, color = OmegaTokens.Muted, fontSize = 12.sp, lineHeight = 18.sp)
        if (p.models.isNotEmpty()) Text("预置模型参考：" + p.models.joinToString("、"), color = OmegaTokens.Muted, fontSize = 12.sp)
        OmegaTextField(name, { name = it }, "名字")
        OmegaTextField(url, { url = it }, "地址 baseUrl" + if (p.needsAccountId) "（替换 {ACCOUNT_ID}）" else "")
        OmegaTextField(defModel, { defModel = it }, "默认模型")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("free", "official", "custom", "local").forEach { g ->
                Chip(g, group == g) { group = g }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("openai", "gemini", "openrouter", "custom").forEach { pr ->
                Chip(pr, protocol == pr) { protocol = pr }
            }
        }
        ButtonRow("保存修改", "使用这个",
            onPrimary = {
                vm.upsertProvider(p.copy(name = name.trim(), baseUrl = url.trim(), defaultModel = defModel.trim(), group = group, protocol = protocol))
                onDone()
            },
            onSecondary = { onUse() })
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (p.keyUrl.isNotEmpty()) {
                SecondaryButton("去拿 Key", Modifier.weight(1f)) {
                    try { ctx.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(p.keyUrl))) } catch (e: Exception) {}
                }
            }
            DangerButton("删除供应商", Modifier.weight(1f)) { vm.deleteProvider(p.id); onDone() }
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
    FeaturePage("沙箱", "Alpine Linux 真终端，沙箱目录挂载到 /workspace") {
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
        SectionCard("终端", if (alpineMode) "Alpine 里运行，工作目录 /root，文件在 /workspace" else "系统 sh 运行，工作目录是沙箱目录", OmegaIconKind.Terminal) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip("Alpine", alpineMode) { alpineMode = true }
                Chip("系统", !alpineMode) { alpineMode = false }
                Chip("历史 ${history.size}", showHistory) { showHistory = !showHistory }
            }
            Box(
                Modifier.fillMaxWidth().height(300.dp).clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFF101820)).padding(14.dp)
            ) {
                Text(
                    output.ifBlank { "$ 待运行" },
                    color = Color(0xFFD7E3F4), fontFamily = FontFamily.Monospace,
                    fontSize = 13.sp, lineHeight = 19.sp,
                    modifier = Modifier.fillMaxSize().verticalScroll(scroll)
                )
            }
            if (running) LoadingRow("运行中，可点停止。超时自动熔断。")
            OmegaTextField(cmd, { cmd = it }, "命令")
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
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(Color(0xFFF0F3F8))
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
