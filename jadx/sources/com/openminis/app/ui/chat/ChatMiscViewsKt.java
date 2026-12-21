package com.openminis.app.ui.chat;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowUpwardKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseFullscreenKt;
import androidx.compose.material.icons.filled.ContentCopyKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.LightbulbKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.PsychologyKt;
import androidx.compose.material.icons.filled.SyncKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.shell.ShellService;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.tools.BrowserUseTool;
import com.openminis.app.ui.components.MinisAlertDialogKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ChatPalette;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.intellij.markdown.ast.ASTNode;
import org.intellij.markdown.ast.ASTUtilKt;

/* JADX INFO: compiled from: ChatMiscViews.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a%\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\n\u001a'\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fH\u0001¢\u0006\u0002\u0010\u0010\u001a\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0015\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u0014\u001a5\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0018\u001a7\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"\u001a!\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\u0010.\u001a\u001b\u0010/\u001a\u00020\u00032\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fH\u0001¢\u0006\u0002\u00101\u001aA\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002042\u0006\u00109\u001a\u0002042\b\b\u0002\u0010:\u001a\u00020\u0012H\u0001¢\u0006\u0004\b;\u0010<\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'\"\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120$X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'¨\u0006=²\u0006\n\u0010>\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\f\u0010B\u001a\u0004\u0018\u00010+X\u008a\u0084\u0002"}, d2 = {"tableSeparatorLineRegex", "Lkotlin/text/Regex;", "BorderedMarkdownTable", "", "content", "", "node", "Lorg/intellij/markdown/ast/ASTNode;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "(Ljava/lang/String;Lorg/intellij/markdown/ast/ASTNode;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;I)V", "FallbackInfoBlock", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "onRevert", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/chat/AssistantBlock;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "isModelSwitchNotice", "", "ModelSwitchNoticeCard", "(Lcom/openminis/app/ui/chat/AssistantBlock;Landroidx/compose/runtime/Composer;I)V", "CompactSummarySheet", ShellService.KEY_COPY_SUMMARY, "onDismiss", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "parseInlineMarkdown", "Landroidx/compose/ui/text/AnnotatedString;", "text", "baseStyle", "inlineCodeText", "Landroidx/compose/ui/graphics/Color;", "inlineCodeBg", "linkColor", "parseInlineMarkdown-FLEW7EY", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;JJJ)Landroidx/compose/ui/text/AnnotatedString;", "LocalBrowserTabPool", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/openminis/app/browser/BrowserTabPool;", "getLocalBrowserTabPool", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalToolPreviewEnabled", "getLocalToolPreviewEnabled", "rememberBrowserLiveSnapshot", "Landroid/graphics/Bitmap;", "intervalMs", "", "(Lcom/openminis/app/ui/chat/AssistantBlock;JLandroidx/compose/runtime/Composer;II)Landroid/graphics/Bitmap;", "ResumeBanner", "onResume", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SwipeToSendHint", NotificationCompat.CATEGORY_PROGRESS, "", "armFraction", "location", "Landroidx/compose/ui/geometry/Offset;", "hoverAbovePx", "arrowHalfPx", "isEnqueue", "SwipeToSendHint-Liby8ZU", "(FFJFFZLandroidx/compose/runtime/Composer;II)V", "app_githubDebug", "menuExpanded", "showDetail", "copied", "showRevertConfirm", "snapshot"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatMiscViewsKt {
    private static final Regex tableSeparatorLineRegex = new Regex("^\\|?[\\s\\-:|]+\\|?$");
    private static final ProvidableCompositionLocal<BrowserTabPool> LocalBrowserTabPool = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChatMiscViewsKt.LocalBrowserTabPool$lambda$71();
        }
    }, 1, null);
    private static final ProvidableCompositionLocal<Boolean> LocalToolPreviewEnabled = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ChatMiscViewsKt.LocalToolPreviewEnabled$lambda$72());
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedMarkdownTable$lambda$24(String str, ASTNode aSTNode, TextStyle textStyle, int i, Composer composer, int i2) {
        BorderedMarkdownTable(str, aSTNode, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedMarkdownTable$lambda$6(String str, ASTNode aSTNode, TextStyle textStyle, int i, Composer composer, int i2) {
        BorderedMarkdownTable(str, aSTNode, textStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompactSummarySheet$lambda$63(String str, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        CompactSummarySheet(str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FallbackInfoBlock$lambda$25(AssistantBlock assistantBlock, Function0 function0, int i, int i2, Composer composer, int i3) {
        FallbackInfoBlock(assistantBlock, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FallbackInfoBlock$lambda$38(AssistantBlock assistantBlock, Function0 function0, int i, int i2, Composer composer, int i3) {
        FallbackInfoBlock(assistantBlock, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelSwitchNoticeCard$lambda$52(AssistantBlock assistantBlock, int i, Composer composer, int i2) {
        ModelSwitchNoticeCard(assistantBlock, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResumeBanner$lambda$80(Function0 function0, int i, Composer composer, int i2) {
        ResumeBanner(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeToSendHint_Liby8ZU$lambda$81(float f, float f2, long j, float f3, float f4, boolean z, int i, int i2, Composer composer, int i3) {
        m10350SwipeToSendHintLiby8ZU(f, f2, j, f3, f4, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeToSendHint_Liby8ZU$lambda$91(float f, float f2, long j, float f3, float f4, boolean z, int i, int i2, Composer composer, int i3) {
        m10350SwipeToSendHintLiby8ZU(f, f2, j, f3, f4, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:148:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:149:0x0608  */
    /* JADX WARN: Code duplicated, block: B:152:0x0631  */
    /* JADX WARN: Code duplicated, block: B:156:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:159:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:160:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:172:0x0796  */
    /* JADX WARN: Code duplicated, block: B:174:0x079e  */
    /* JADX WARN: Code duplicated, block: B:177:0x07db  */
    /* JADX WARN: Code duplicated, block: B:178:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:181:0x0879  */
    /* JADX WARN: Code duplicated, block: B:184:0x0885  */
    /* JADX WARN: Code duplicated, block: B:185:0x088b  */
    /* JADX WARN: Code duplicated, block: B:188:0x08be  */
    /* JADX WARN: Code duplicated, block: B:191:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:192:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:196:0x092e  */
    /* JADX WARN: Code duplicated, block: B:198:0x093b  */
    /* JADX WARN: Code duplicated, block: B:199:0x097c  */
    /* JADX WARN: Code duplicated, block: B:202:0x0997  */
    /* JADX WARN: Code duplicated, block: B:205:0x099f  */
    /* JADX WARN: Code duplicated, block: B:207:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:208:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:211:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:212:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:215:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:218:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:219:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:222:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:226:0x0aa1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:231:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:235:0x0cdc  */
    /* JADX WARN: Code duplicated, block: B:236:0x0cea  */
    /* JADX WARN: Code duplicated, block: B:239:0x0d73  */
    /* JADX WARN: Code duplicated, block: B:284:0x0c56 A[SYNTHETIC] */
    private static final void BorderedMarkdownTable(final String content, final ASTNode node, final TextStyle textStyle, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2;
        boolean invalid$iv;
        String str;
        Object it$iv;
        Object it$iv2;
        Object it$iv3;
        final MutableState menuExpanded$delegate;
        Object it$iv4;
        int $changed$iv;
        Alignment contentAlignment$iv;
        int compositeKeyHash$iv$iv;
        MutableState menuExpanded$delegate2;
        Modifier materialized$iv$iv;
        Function0<ComposeUiNode> constructor;
        Alignment.Horizontal horizontalAlignment$iv;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String str2;
        int $changed$iv2;
        Composer $composer$iv;
        Composer $composer3;
        List $this$forEachIndexed$iv;
        int index$iv;
        Composer $composer4;
        Object it$iv5;
        final MutableState menuExpanded$delegate3;
        Composer $composer5;
        final int i;
        List cells;
        boolean isHeaderRow;
        Modifier.Companion companionM260backgroundbw27NRU$default;
        int $changed$iv3;
        int rowIndex;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv2;
        Modifier materialized$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        int $changed$iv$iv$iv;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        List rows;
        MeasurePolicy measurePolicy$iv3;
        Composer $composer$iv2;
        int rowIndex2;
        RowScope $this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418;
        int colIndex;
        Composer $composer6;
        int i2;
        boolean z;
        Object obj;
        TextStyle cellStyle;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        int i3;
        Composer $composer7 = $composer.startRestartGroup(62282053);
        ComposerKt.sourceInformation($composer7, "C(BorderedMarkdownTable)297@14857L10,298@14905L10,299@14954L10,300@14998L10,311@15672L7,312@15696L24,313@15745L23,314@15793L34,315@15853L50,316@15934L56,317@16013L52,318@16093L58,319@16183L63,377@18577L8216:ChatMiscViews.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer7.changed(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer7.changedInstance(node) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer7.changed(textStyle) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer7.getSkipping()) {
            $composer7.skipToGroupEnd();
            $composer5 = $composer7;
            i = $changed;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(62282053, $dirty2, -1, "com.openminis.app.ui.chat.BorderedMarkdownTable (ChatMiscViews.kt:296)");
            }
            long borderColor = ChatColorsKt.getChatColors($composer7, 0).m12747getTableBorder0d7_KjU();
            long inlineCodeText = ChatColorsKt.getChatColors($composer7, 0).m12732getInlineCodeText0d7_KjU();
            long inlineCodeBg = ChatColorsKt.getChatColors($composer7, 0).m12731getInlineCodeBg0d7_KjU();
            long linkColor = ChatColorsKt.getChatColors($composer7, 0).m12738getLink0d7_KjU();
            TextStyle headerStyle = textStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? textStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer7, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer7.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer7, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer7, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer7.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer7);
                $composer7.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer7);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            GraphicsLayer graphicsLayer = GraphicsLayerScopeKt.rememberGraphicsLayer($composer7, 0);
            $composer7.startReplaceGroup(1892547396);
            ComposerKt.sourceInformation($composer7, "CC(remember):ChatMiscViews.kt#9igjgp");
            Object it$iv6 = $composer7.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer7.updateRememberedValue(value$iv);
                it$iv6 = value$iv;
            }
            MutableState menuExpanded$delegate4 = (MutableState) it$iv6;
            $composer7.endReplaceGroup();
            String copyTableLabel = StringResources_androidKt.stringResource(R.string.markdown_table_copy_table, $composer7, 0);
            String copyTableImageLabel = StringResources_androidKt.stringResource(R.string.markdown_table_copy_table_image, $composer7, 0);
            String copiedToast = StringResources_androidKt.stringResource(R.string.markdown_table_copied_toast, $composer7, 0);
            String imageCopiedToast = StringResources_androidKt.stringResource(R.string.markdown_table_image_copied_toast, $composer7, 0);
            String copyImageFailedToast = StringResources_androidKt.stringResource(R.string.markdown_table_image_copy_failed_toast, $composer7, 0);
            List rows2 = new ArrayList();
            Set headerRowIndices = new LinkedHashSet();
            Iterator<ASTNode> it = node.getChildren().iterator();
            while (it.hasNext()) {
                ASTNode child = it.next();
                String typeName = child.getType().toString();
                it = it;
                scope = scope;
                if (Intrinsics.areEqual(typeName, "TABLE_ROW") || Intrinsics.areEqual(typeName, "TABLE_HEADER")) {
                    ArrayList arrayList = new ArrayList();
                    for (ASTNode cellNode : child.getChildren()) {
                        child = child;
                        menuExpanded$delegate4 = menuExpanded$delegate4;
                        String cellType = cellNode.getType().toString();
                        graphicsLayer = graphicsLayer;
                        if (Intrinsics.areEqual(cellType, "TABLE_CELL") || Intrinsics.areEqual(cellType, "TABLE_HEADER_CELL")) {
                            arrayList.add(StringsKt.trim((CharSequence) ASTUtilKt.getTextInNode(cellNode, content).toString()).toString());
                        }
                    }
                    GraphicsLayer graphicsLayer2 = graphicsLayer;
                    MutableState menuExpanded$delegate5 = menuExpanded$delegate4;
                    if (arrayList.isEmpty()) {
                        menuExpanded$delegate4 = menuExpanded$delegate5;
                        graphicsLayer = graphicsLayer2;
                    } else {
                        if (Intrinsics.areEqual(typeName, "TABLE_HEADER")) {
                            headerRowIndices.add(Integer.valueOf(rows2.size()));
                        }
                        rows2.add(arrayList);
                        menuExpanded$delegate4 = menuExpanded$delegate5;
                        graphicsLayer = graphicsLayer2;
                    }
                }
            }
            final GraphicsLayer graphicsLayer3 = graphicsLayer;
            CoroutineScope scope2 = scope;
            MutableState menuExpanded$delegate6 = menuExpanded$delegate4;
            if (rows2.isEmpty()) {
                String strSubstring = content.substring(node.getStartOffset(), node.getEndOffset());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Iterable $this$filter$iv = StringsKt.lines(strSubstring);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it2 = (String) element$iv$iv;
                    if (!StringsKt.isBlank(it2)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List lines = (List) destination$iv$iv;
                Iterator it3 = lines.iterator();
                int i4 = 0;
                while (it3.hasNext()) {
                    int i5 = i4 + 1;
                    String line = (String) it3.next();
                    String trimmed = StringsKt.trim((CharSequence) line).toString();
                    List lines2 = lines;
                    Iterator it4 = it3;
                    if (tableSeparatorLineRegex.matches(trimmed)) {
                        i3 = i5;
                    } else {
                        Iterable $this$map$iv = StringsKt.split$default((CharSequence) trimmed, new String[]{"|"}, false, 0, 6, (Object) null);
                        i3 = i5;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String it5 = (String) item$iv$iv;
                            destination$iv$iv2.add(StringsKt.trim((CharSequence) it5).toString());
                            $this$map$iv = $this$map$iv;
                        }
                        Iterable $this$filter$iv2 = (List) destination$iv$iv2;
                        Collection destination$iv$iv3 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filter$iv2) {
                            Iterable $this$filter$iv3 = $this$filter$iv2;
                            String it6 = (String) element$iv$iv2;
                            if (it6.length() > 0) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                            $this$filter$iv2 = $this$filter$iv3;
                        }
                        ArrayList arrayList2 = (List) destination$iv$iv3;
                        if (!arrayList2.isEmpty()) {
                            if (rows2.isEmpty()) {
                                headerRowIndices.add(0);
                            }
                            rows2.add(arrayList2);
                        }
                    }
                    lines = lines2;
                    it3 = it4;
                    i4 = i3;
                }
            }
            if (rows2.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer7.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ChatMiscViewsKt.BorderedMarkdownTable$lambda$6(content, node, textStyle, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Iterator it7 = rows2.iterator();
            if (!it7.hasNext()) {
                throw new NoSuchElementException();
            }
            List it8 = (List) it7.next();
            int size = it8.size();
            while (it7.hasNext()) {
                List it9 = (List) it7.next();
                int size2 = it9.size();
                if (size < size2) {
                    size = size2;
                }
            }
            int colCount = size;
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer7, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv = (6 << 3) & 112;
            String str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer7, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer7, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer7.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer7, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv << 6) & 896) | 6;
            String str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer7.startReusableNode();
            if ($composer7.getInserting()) {
                function0 = constructor4;
                $composer7.createNode(function0);
            } else {
                function0 = constructor4;
                $composer7.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer7);
            boolean propagateMinConstraints$iv = false;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv4;
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv4;
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer7, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i7 = ((6 >> 6) & 112) | 6;
                $composer2 = $composer7;
                ComposerKt.sourceInformationMarkerStart($composer2, 1684683746, "C390@19318L512,404@20118L79,401@19935L23,400@19897L2,378@18627L3485,450@22203L24,451@22239L4548,448@22121L4666:ChatMiscViews.kt#6dln9g");
                Modifier modifierClip = ClipKt.clip(BorderKt.m272borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(1), borderColor, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)));
                $composer2.startReplaceGroup(192906433);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                invalid$iv = $composer2.changedInstance(graphicsLayer3);
                str = "C72@3469L9:Box.kt#2w3rfo";
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatMiscViewsKt.BorderedMarkdownTable$lambda$23$lambda$10$lambda$9(graphicsLayer3, (ContentDrawScope) obj2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer2.endReplaceGroup();
                Modifier modifierDrawWithContent = DrawModifierKt.drawWithContent(modifierClip, (Function1) it$iv);
                $composer2.startReplaceGroup(192931600);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv2;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(192925688);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    menuExpanded$delegate = menuExpanded$delegate6;
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.BorderedMarkdownTable$lambda$23$lambda$13$lambda$12(menuExpanded$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv3 = value$iv4;
                } else {
                    menuExpanded$delegate = menuExpanded$delegate6;
                }
                Function0 function5 = (Function0) it$iv3;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(192924451);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv4 = value$iv5;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv2 = ClickableKt.m304combinedClickableauXiCPI(modifierDrawWithContent, mutableInteractionSource, null, (444 & 4) != 0, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function5, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) it$iv4);
                $changed$iv = 0;
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                contentAlignment$iv = contentAlignment$iv2;
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                menuExpanded$delegate2 = menuExpanded$delegate;
                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
                horizontalAlignment$iv = horizontalAlignment$iv2;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer2.useNode();
                }
                function2 = function1;
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                $changed$iv2 = ($changed$iv$iv$iv3 >> 6) & 14;
                $composer$iv = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                $composer3 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer3, 1381661311, "C:ChatMiscViews.kt#6dln9g");
                $composer3.startReplaceGroup(460211871);
                ComposerKt.sourceInformation($composer3, "*409@20362L1553");
                $this$forEachIndexed$iv = rows2;
                index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    cells = (List) item$iv;
                    int compositeKeyHash$iv$iv5 = compositeKeyHash$iv$iv;
                    isHeaderRow = headerRowIndices.contains(Integer.valueOf(index$iv));
                    Set headerRowIndices2 = headerRowIndices;
                    int $changed$iv4 = $changed$iv2;
                    Modifier materialized$iv$iv4 = materialized$iv$iv;
                    int $changed$iv5 = $changed$iv;
                    Modifier modifierHeight = IntrinsicKt.height(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), IntrinsicSize.Min);
                    $composer3.startReplaceGroup(460220038);
                    ComposerKt.sourceInformation($composer3, "414@20594L10");
                    if (isHeaderRow) {
                        companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, ChatColorsKt.getChatColors($composer3, 0).m12740getSecondaryBg0d7_KjU(), null, 2, null);
                    } else {
                        companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv3 = modifierHeight.then(companionM260backgroundbw27NRU$default);
                    $changed$iv3 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    rowIndex = index$iv;
                    int rowIndex3 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, rowIndex3);
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Composer $composer8 = $composer2;
                    materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    $changed$iv$iv$iv = (($changed$iv$iv3 << 6) & 896) | 6;
                    Composer $composer$iv3 = $composer$iv;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor2;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    rows = rows2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv3 = measurePolicy$iv2;
                    } else {
                        measurePolicy$iv3 = measurePolicy$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = ($changed$iv$iv$iv >> 6) & 14;
                        $composer$iv2 = $composer3;
                        rowIndex2 = 0;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i10 = ((0 >> 6) & 112) | 6;
                        $this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1527631725, "C:ChatMiscViews.kt#6dln9g");
                        $composer$iv2.startReplaceGroup(-1296204432);
                        ComposerKt.sourceInformation($composer$iv2, "*429@21293L582");
                        colIndex = 0;
                        while (colIndex < colCount) {
                            $composer$iv2.startReplaceGroup(-1296203326);
                            ComposerKt.sourceInformation($composer$iv2, "420@20836L250");
                            if (colIndex > 0) {
                                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m892width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(1)), borderColor, null, 2, null), $composer$iv2, 0);
                            }
                            $composer$iv2.endReplaceGroup();
                            if (colIndex >= 0 || colIndex >= cells.size()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                obj = cells.get(colIndex);
                            } else {
                                obj = "";
                            }
                            String cellText = (String) obj;
                            if (isHeaderRow) {
                                cellStyle = headerStyle;
                            } else {
                                cellStyle = textStyle;
                            }
                            List cells2 = cells;
                            boolean isHeaderRow2 = isHeaderRow;
                            Modifier modifier$iv4 = PaddingKt.m836paddingVpY3zN4(RowScope.weight$default($this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(8));
                            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenterStart();
                            String str5 = str2;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, str5);
                            int $changed$iv$iv$iv4 = $changed$iv$iv$iv;
                            Modifier materialized$iv$iv5 = materialized$iv$iv2;
                            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                            int $changed$iv$iv4 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str3);
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                            CompositionLocalMap localMap$iv$iv5 = $composer$iv2.getCurrentCompositionLocalMap();
                            String str6 = str3;
                            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv4);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str4);
                            if (!($composer$iv2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv2.startReusableNode();
                            if ($composer$iv2.getInserting()) {
                                function4 = constructor3;
                                $composer$iv2.createNode(function4);
                            } else {
                                function4 = constructor3;
                                $composer$iv2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer$iv2);
                            String str7 = str4;
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                            String str8 = str;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, str8);
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            int i12 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, 366563336, "C435@21595L254:ChatMiscViews.kt#6dln9g");
                            TextStyle textStyle2 = cellStyle;
                            TextKt.m3226TextIbK3jfQ(m10351parseInlineMarkdownFLEW7EY(cellText, cellStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? cellStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? cellStyle.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? cellStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? cellStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? cellStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? cellStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? cellStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? cellStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? cellStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? cellStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? cellStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? cellStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? cellStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? cellStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? cellStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? cellStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? cellStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? cellStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? cellStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? cellStyle.platformStyle : null, (16777183 & 1048576) != 0 ? cellStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? cellStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? cellStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? cellStyle.paragraphStyle.getTextMotion() : null), inlineCodeText, inlineCodeBg, linkColor), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle2.m7406copyp1EtxEg((16777183 & 1) != 0 ? textStyle2.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle2.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle2.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle2.paragraphStyle.getTextMotion() : null), $composer$iv2, 0, 0, 131070);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer$iv2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            colIndex++;
                            str = str8;
                            $changed$iv$iv$iv = $changed$iv$iv$iv4;
                            $changed$iv3 = $changed$iv3;
                            materialized$iv$iv2 = materialized$iv$iv5;
                            propagateMinConstraints$iv = propagateMinConstraints$iv;
                            horizontalAlignment$iv = horizontalAlignment$iv;
                            cells = cells2;
                            isHeaderRow = isHeaderRow2;
                            colCount = colCount;
                            function2 = function2;
                            measurePolicy$iv3 = measurePolicy$iv3;
                            contentAlignment$iv = contentAlignment$iv;
                            $composer3 = $composer3;
                            str2 = str5;
                            str3 = str6;
                            str4 = str7;
                            rowIndex = rowIndex;
                            rowIndex2 = rowIndex2;
                        }
                        int colCount2 = colCount;
                        String str9 = str3;
                        String str10 = str4;
                        $composer6 = $composer3;
                        Function0<ComposeUiNode> function6 = function2;
                        Alignment contentAlignment$iv4 = contentAlignment$iv;
                        String str11 = str2;
                        i2 = rowIndex;
                        Alignment.Horizontal horizontalAlignment$iv3 = horizontalAlignment$iv;
                        String str12 = str;
                        boolean propagateMinConstraints$iv2 = propagateMinConstraints$iv;
                        $composer$iv2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        $composer6.startReplaceGroup(460265580);
                        ComposerKt.sourceInformation($composer6, "444@22032L38");
                        if (i2 < rows.size() - 1) {
                            DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, borderColor, $composer6, 0, 3);
                        }
                        $composer6.endReplaceGroup();
                        $composer3 = $composer6;
                        str = str12;
                        index$iv = index$iv2;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                        compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                        headerRowIndices = headerRowIndices2;
                        $changed$iv2 = $changed$iv4;
                        materialized$iv$iv = materialized$iv$iv4;
                        $changed$iv = $changed$iv5;
                        $composer2 = $composer8;
                        propagateMinConstraints$iv = propagateMinConstraints$iv2;
                        $composer$iv = $composer$iv3;
                        rows2 = rows;
                        horizontalAlignment$iv = horizontalAlignment$iv3;
                        colCount = colCount2;
                        function2 = function6;
                        contentAlignment$iv = contentAlignment$iv4;
                        str2 = str11;
                        str3 = str9;
                        str4 = str10;
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i13 = ($changed$iv$iv$iv >> 6) & 14;
                    $composer$iv2 = $composer3;
                    rowIndex2 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i14 = ((0 >> 6) & 112) | 6;
                    $this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1527631725, "C:ChatMiscViews.kt#6dln9g");
                    $composer$iv2.startReplaceGroup(-1296204432);
                    ComposerKt.sourceInformation($composer$iv2, "*429@21293L582");
                    colIndex = 0;
                    while (colIndex < colCount) {
                        $composer$iv2.startReplaceGroup(-1296203326);
                        ComposerKt.sourceInformation($composer$iv2, "420@20836L250");
                        if (colIndex > 0) {
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m892width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(1)), borderColor, null, 2, null), $composer$iv2, 0);
                        }
                        $composer$iv2.endReplaceGroup();
                        if (colIndex >= 0) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            obj = cells.get(colIndex);
                        } else {
                            obj = "";
                        }
                        String cellText2 = (String) obj;
                        if (isHeaderRow) {
                            cellStyle = headerStyle;
                        } else {
                            cellStyle = textStyle;
                        }
                        List cells3 = cells;
                        boolean isHeaderRow3 = isHeaderRow;
                        Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(RowScope.weight$default($this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(8));
                        Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenterStart();
                        String str13 = str2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, str13);
                        int $changed$iv$iv$iv6 = $changed$iv$iv$iv;
                        Modifier materialized$iv$iv7 = materialized$iv$iv2;
                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                        int $changed$iv$iv5 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str3);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer$iv2.getCurrentCompositionLocalMap();
                        String str14 = str3;
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv5);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str4);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            function4 = constructor3;
                            $composer$iv2.createNode(function4);
                        } else {
                            function4 = constructor3;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer$iv2);
                        String str15 = str4;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                        String str16 = str;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, str16);
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        int i16 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 366563336, "C435@21595L254:ChatMiscViews.kt#6dln9g");
                        TextStyle textStyle3 = cellStyle;
                        TextKt.m3226TextIbK3jfQ(m10351parseInlineMarkdownFLEW7EY(cellText2, cellStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? cellStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? cellStyle.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? cellStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? cellStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? cellStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? cellStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? cellStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? cellStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? cellStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? cellStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? cellStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? cellStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? cellStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? cellStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? cellStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? cellStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? cellStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? cellStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? cellStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? cellStyle.platformStyle : null, (16777183 & 1048576) != 0 ? cellStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? cellStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? cellStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? cellStyle.paragraphStyle.getTextMotion() : null), inlineCodeText, inlineCodeBg, linkColor), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle3.m7406copyp1EtxEg((16777183 & 1) != 0 ? textStyle3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle3.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? textStyle3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle3.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle3.paragraphStyle.getTextMotion() : null), $composer$iv2, 0, 0, 131070);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        colIndex++;
                        str = str16;
                        $changed$iv$iv$iv = $changed$iv$iv$iv6;
                        $changed$iv3 = $changed$iv3;
                        materialized$iv$iv2 = materialized$iv$iv7;
                        propagateMinConstraints$iv = propagateMinConstraints$iv;
                        horizontalAlignment$iv = horizontalAlignment$iv;
                        cells = cells3;
                        isHeaderRow = isHeaderRow3;
                        colCount = colCount;
                        function2 = function2;
                        measurePolicy$iv3 = measurePolicy$iv3;
                        contentAlignment$iv = contentAlignment$iv;
                        $composer3 = $composer3;
                        str2 = str13;
                        str3 = str14;
                        str4 = str15;
                        rowIndex = rowIndex;
                        rowIndex2 = rowIndex2;
                    }
                    int colCount3 = colCount;
                    String str17 = str3;
                    String str18 = str4;
                    $composer6 = $composer3;
                    Function0<ComposeUiNode> function7 = function2;
                    Alignment contentAlignment$iv6 = contentAlignment$iv;
                    String str19 = str2;
                    i2 = rowIndex;
                    Alignment.Horizontal horizontalAlignment$iv4 = horizontalAlignment$iv;
                    String str110 = str;
                    boolean propagateMinConstraints$iv3 = propagateMinConstraints$iv;
                    $composer$iv2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.startReplaceGroup(460265580);
                    ComposerKt.sourceInformation($composer6, "444@22032L38");
                    if (i2 < rows.size() - 1) {
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, borderColor, $composer6, 0, 3);
                    }
                    $composer6.endReplaceGroup();
                    $composer3 = $composer6;
                    str = str110;
                    index$iv = index$iv2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv5;
                    headerRowIndices = headerRowIndices2;
                    $changed$iv2 = $changed$iv4;
                    materialized$iv$iv = materialized$iv$iv4;
                    $changed$iv = $changed$iv5;
                    $composer2 = $composer8;
                    propagateMinConstraints$iv = propagateMinConstraints$iv3;
                    $composer$iv = $composer$iv3;
                    rows2 = rows;
                    horizontalAlignment$iv = horizontalAlignment$iv4;
                    colCount = colCount3;
                    function2 = function7;
                    contentAlignment$iv = contentAlignment$iv6;
                    str2 = str19;
                    str3 = str17;
                    str4 = str18;
                }
                $composer4 = $composer2;
                Composer $composer9 = $composer3;
                $composer9.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer9);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                boolean zBorderedMarkdownTable$lambda$1 = BorderedMarkdownTable$lambda$1(menuExpanded$delegate2);
                $composer4.startReplaceGroup(192998265);
                ComposerKt.sourceInformation($composer4, "CC(remember):ChatMiscViews.kt#9igjgp");
                it$iv5 = $composer4.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    menuExpanded$delegate3 = menuExpanded$delegate2;
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.BorderedMarkdownTable$lambda$23$lambda$22$lambda$21(menuExpanded$delegate3);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv6);
                    it$iv5 = value$iv6;
                } else {
                    menuExpanded$delegate3 = menuExpanded$delegate2;
                }
                $composer4.endReplaceGroup();
                $composer5 = $composer7;
                i = $changed;
                AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zBorderedMarkdownTable$lambda$1, (Function0) it$iv5, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-603584528, true, new ChatMiscViewsKt$BorderedMarkdownTable$2$7(node, content, context, copiedToast, scope2, graphicsLayer3, imageCopiedToast, copyImageFailedToast, copyTableLabel, menuExpanded$delegate3, copyTableImageLabel), $composer4, 54), $composer4, 48, 48, 2044);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer7);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i17 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer7, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i18 = ((6 >> 6) & 112) | 6;
            $composer2 = $composer7;
            ComposerKt.sourceInformationMarkerStart($composer2, 1684683746, "C390@19318L512,404@20118L79,401@19935L23,400@19897L2,378@18627L3485,450@22203L24,451@22239L4548,448@22121L4666:ChatMiscViews.kt#6dln9g");
            Modifier modifierClip2 = ClipKt.clip(BorderKt.m272borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(1), borderColor, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)));
            $composer2.startReplaceGroup(192906433);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            invalid$iv = $composer2.changedInstance(graphicsLayer3);
            str = "C72@3469L9:Box.kt#2w3rfo";
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatMiscViewsKt.BorderedMarkdownTable$lambda$23$lambda$10$lambda$9(graphicsLayer3, (ContentDrawScope) obj2);
                }
            };
            $composer2.updateRememberedValue(value$iv7);
            it$iv = value$iv7;
            $composer2.endReplaceGroup();
            Modifier modifierDrawWithContent2 = DrawModifierKt.drawWithContent(modifierClip2, (Function1) it$iv);
            $composer2.startReplaceGroup(192931600);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv8);
                it$iv2 = value$iv8;
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(192925688);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                menuExpanded$delegate = menuExpanded$delegate6;
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatMiscViewsKt.BorderedMarkdownTable$lambda$23$lambda$13$lambda$12(menuExpanded$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv9);
                it$iv3 = value$iv9;
            } else {
                menuExpanded$delegate = menuExpanded$delegate6;
            }
            Function0 function8 = (Function0) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(192924451);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer2.updateRememberedValue(value$iv10);
                it$iv4 = value$iv10;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv6 = ClickableKt.m304combinedClickableauXiCPI(modifierDrawWithContent2, mutableInteractionSource2, null, (444 & 4) != 0, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function8, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) it$iv4);
            $changed$iv = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
            contentAlignment$iv = contentAlignment$iv2;
            MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv5, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv6 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            menuExpanded$delegate2 = menuExpanded$delegate;
            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv8 = (($changed$iv$iv6 << 6) & 896) | 6;
            horizontalAlignment$iv = horizontalAlignment$iv5;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
                $composer2.useNode();
            }
            function2 = function1;
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            $changed$iv2 = ($changed$iv$iv$iv8 >> 6) & 14;
            $composer$iv = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i19 = ((0 >> 6) & 112) | 6;
            $composer3 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer3, 1381661311, "C:ChatMiscViews.kt#6dln9g");
            $composer3.startReplaceGroup(460211871);
            ComposerKt.sourceInformation($composer3, "*409@20362L1553");
            $this$forEachIndexed$iv = rows2;
            index$iv = 0;
            while (r85.hasNext()) {
                int index$iv3 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv3 = $this$forEachIndexed$iv;
                cells = (List) item$iv;
                int compositeKeyHash$iv$iv6 = compositeKeyHash$iv$iv;
                isHeaderRow = headerRowIndices.contains(Integer.valueOf(index$iv));
                Set headerRowIndices3 = headerRowIndices;
                int $changed$iv6 = $changed$iv2;
                Modifier materialized$iv$iv9 = materialized$iv$iv;
                int $changed$iv7 = $changed$iv;
                Modifier modifierHeight2 = IntrinsicKt.height(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), IntrinsicSize.Min);
                $composer3.startReplaceGroup(460220038);
                ComposerKt.sourceInformation($composer3, "414@20594L10");
                if (isHeaderRow) {
                    companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, ChatColorsKt.getChatColors($composer3, 0).m12740getSecondaryBg0d7_KjU(), null, 2, null);
                } else {
                    companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv7 = modifierHeight2.then(companionM260backgroundbw27NRU$default);
                $changed$iv3 = 0;
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                rowIndex = index$iv;
                int rowIndex4 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, rowIndex4);
                int $changed$iv$iv7 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                Composer $composer10 = $composer2;
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                $changed$iv$iv$iv = (($changed$iv$iv7 << 6) & 896) | 6;
                Composer $composer$iv4 = $composer$iv;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor2;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                rows = rows2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i110 = ($changed$iv$iv$iv >> 6) & 14;
                    $composer$iv2 = $composer3;
                    rowIndex2 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i111 = ((0 >> 6) & 112) | 6;
                    $this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1527631725, "C:ChatMiscViews.kt#6dln9g");
                    $composer$iv2.startReplaceGroup(-1296204432);
                    ComposerKt.sourceInformation($composer$iv2, "*429@21293L582");
                    colIndex = 0;
                    while (colIndex < colCount) {
                        $composer$iv2.startReplaceGroup(-1296203326);
                        ComposerKt.sourceInformation($composer$iv2, "420@20836L250");
                        if (colIndex > 0) {
                            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m892width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(1)), borderColor, null, 2, null), $composer$iv2, 0);
                        }
                        $composer$iv2.endReplaceGroup();
                        if (colIndex >= 0) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            obj = cells.get(colIndex);
                        } else {
                            obj = "";
                        }
                        String cellText3 = (String) obj;
                        if (isHeaderRow) {
                            cellStyle = headerStyle;
                        } else {
                            cellStyle = textStyle;
                        }
                        List cells4 = cells;
                        boolean isHeaderRow4 = isHeaderRow;
                        Modifier modifier$iv8 = PaddingKt.m836paddingVpY3zN4(RowScope.weight$default($this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(8));
                        Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenterStart();
                        String str111 = str2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, str111);
                        int $changed$iv$iv$iv9 = $changed$iv$iv$iv;
                        Modifier materialized$iv$iv10 = materialized$iv$iv2;
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                        int $changed$iv$iv8 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str3);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer$iv2.getCurrentCompositionLocalMap();
                        String str112 = str3;
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv8);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str4);
                        if (!($composer$iv2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv2.startReusableNode();
                        if ($composer$iv2.getInserting()) {
                            function4 = constructor3;
                            $composer$iv2.createNode(function4);
                        } else {
                            function4 = constructor3;
                            $composer$iv2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer$iv2);
                        String str113 = str4;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                        int i112 = ($changed$iv$iv$iv10 >> 6) & 14;
                        String str114 = str;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, str114);
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        int i113 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 366563336, "C435@21595L254:ChatMiscViews.kt#6dln9g");
                        TextStyle textStyle4 = cellStyle;
                        TextKt.m3226TextIbK3jfQ(m10351parseInlineMarkdownFLEW7EY(cellText3, cellStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? cellStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? cellStyle.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? cellStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? cellStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? cellStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? cellStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? cellStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? cellStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? cellStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? cellStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? cellStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? cellStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? cellStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? cellStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? cellStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? cellStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? cellStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? cellStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? cellStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? cellStyle.platformStyle : null, (16777183 & 1048576) != 0 ? cellStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? cellStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? cellStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? cellStyle.paragraphStyle.getTextMotion() : null), inlineCodeText, inlineCodeBg, linkColor), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle4.m7406copyp1EtxEg((16777183 & 1) != 0 ? textStyle4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle4.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? textStyle4.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle4.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle4.paragraphStyle.getTextMotion() : null), $composer$iv2, 0, 0, 131070);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer$iv2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        colIndex++;
                        str = str114;
                        $changed$iv$iv$iv = $changed$iv$iv$iv9;
                        $changed$iv3 = $changed$iv3;
                        materialized$iv$iv2 = materialized$iv$iv10;
                        propagateMinConstraints$iv = propagateMinConstraints$iv;
                        horizontalAlignment$iv = horizontalAlignment$iv;
                        cells = cells4;
                        isHeaderRow = isHeaderRow4;
                        colCount = colCount;
                        function2 = function2;
                        measurePolicy$iv3 = measurePolicy$iv3;
                        contentAlignment$iv = contentAlignment$iv;
                        $composer3 = $composer3;
                        str2 = str111;
                        str3 = str112;
                        str4 = str113;
                        rowIndex = rowIndex;
                        rowIndex2 = rowIndex2;
                    }
                    int colCount4 = colCount;
                    String str115 = str3;
                    String str116 = str4;
                    $composer6 = $composer3;
                    Function0<ComposeUiNode> function9 = function2;
                    Alignment contentAlignment$iv8 = contentAlignment$iv;
                    String str117 = str2;
                    i2 = rowIndex;
                    Alignment.Horizontal horizontalAlignment$iv6 = horizontalAlignment$iv;
                    String str118 = str;
                    boolean propagateMinConstraints$iv4 = propagateMinConstraints$iv;
                    $composer$iv2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.startReplaceGroup(460265580);
                    ComposerKt.sourceInformation($composer6, "444@22032L38");
                    if (i2 < rows.size() - 1) {
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, borderColor, $composer6, 0, 3);
                    }
                    $composer6.endReplaceGroup();
                    $composer3 = $composer6;
                    str = str118;
                    index$iv = index$iv3;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv3;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                    headerRowIndices = headerRowIndices3;
                    $changed$iv2 = $changed$iv6;
                    materialized$iv$iv = materialized$iv$iv9;
                    $changed$iv = $changed$iv7;
                    $composer2 = $composer10;
                    propagateMinConstraints$iv = propagateMinConstraints$iv4;
                    $composer$iv = $composer$iv4;
                    rows2 = rows;
                    horizontalAlignment$iv = horizontalAlignment$iv6;
                    colCount = colCount4;
                    function2 = function9;
                    contentAlignment$iv = contentAlignment$iv8;
                    str2 = str117;
                    str3 = str115;
                    str4 = str116;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i114 = ($changed$iv$iv$iv >> 6) & 14;
                $composer$iv2 = $composer3;
                rowIndex2 = 0;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i115 = ((0 >> 6) & 112) | 6;
                $this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -1527631725, "C:ChatMiscViews.kt#6dln9g");
                $composer$iv2.startReplaceGroup(-1296204432);
                ComposerKt.sourceInformation($composer$iv2, "*429@21293L582");
                colIndex = 0;
                while (colIndex < colCount) {
                    $composer$iv2.startReplaceGroup(-1296203326);
                    ComposerKt.sourceInformation($composer$iv2, "420@20836L250");
                    if (colIndex > 0) {
                        BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m892width3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(1)), borderColor, null, 2, null), $composer$iv2, 0);
                    }
                    $composer$iv2.endReplaceGroup();
                    if (colIndex >= 0) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        obj = cells.get(colIndex);
                    } else {
                        obj = "";
                    }
                    String cellText4 = (String) obj;
                    if (isHeaderRow) {
                        cellStyle = headerStyle;
                    } else {
                        cellStyle = textStyle;
                    }
                    List cells5 = cells;
                    boolean isHeaderRow5 = isHeaderRow;
                    Modifier modifier$iv9 = PaddingKt.m836paddingVpY3zN4(RowScope.weight$default($this$BorderedMarkdownTable_u24lambda_u2423_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(8));
                    Alignment contentAlignment$iv9 = Alignment.INSTANCE.getCenterStart();
                    String str119 = str2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1042775818, str119);
                    int $changed$iv$iv$iv11 = $changed$iv$iv$iv;
                    Modifier materialized$iv$iv12 = materialized$iv$iv2;
                    MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv9 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -1159599143, str3);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv2, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer$iv2.getCurrentCompositionLocalMap();
                    String str1110 = str3;
                    Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer$iv2, modifier$iv9);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv9 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -553112988, str4);
                    if (!($composer$iv2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv2.startReusableNode();
                    if ($composer$iv2.getInserting()) {
                        function4 = constructor3;
                        $composer$iv2.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer$iv2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer$iv2);
                    String str1111 = str4;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                    int i116 = ($changed$iv$iv$iv12 >> 6) & 14;
                    String str1112 = str;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, str1112);
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    int i117 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 366563336, "C435@21595L254:ChatMiscViews.kt#6dln9g");
                    TextStyle textStyle5 = cellStyle;
                    TextKt.m3226TextIbK3jfQ(m10351parseInlineMarkdownFLEW7EY(cellText4, cellStyle.m7406copyp1EtxEg((16777183 & 1) != 0 ? cellStyle.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? cellStyle.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? cellStyle.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? cellStyle.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? cellStyle.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? cellStyle.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? cellStyle.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? cellStyle.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? cellStyle.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? cellStyle.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? cellStyle.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? cellStyle.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? cellStyle.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? cellStyle.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? cellStyle.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? cellStyle.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? cellStyle.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? cellStyle.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? cellStyle.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? cellStyle.platformStyle : null, (16777183 & 1048576) != 0 ? cellStyle.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? cellStyle.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? cellStyle.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? cellStyle.paragraphStyle.getTextMotion() : null), inlineCodeText, inlineCodeBg, linkColor), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyle5.m7406copyp1EtxEg((16777183 & 1) != 0 ? textStyle5.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? textStyle5.spanStyle.getFontSize() : TextUnitKt.getSp(14), (16777183 & 4) != 0 ? textStyle5.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? textStyle5.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? textStyle5.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? textStyle5.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? textStyle5.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? textStyle5.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? textStyle5.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? textStyle5.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? textStyle5.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? textStyle5.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? textStyle5.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? textStyle5.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? textStyle5.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? textStyle5.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? textStyle5.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? textStyle5.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? textStyle5.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? textStyle5.platformStyle : null, (16777183 & 1048576) != 0 ? textStyle5.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? textStyle5.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? textStyle5.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? textStyle5.paragraphStyle.getTextMotion() : null), $composer$iv2, 0, 0, 131070);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer$iv2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    colIndex++;
                    str = str1112;
                    $changed$iv$iv$iv = $changed$iv$iv$iv11;
                    $changed$iv3 = $changed$iv3;
                    materialized$iv$iv2 = materialized$iv$iv12;
                    propagateMinConstraints$iv = propagateMinConstraints$iv;
                    horizontalAlignment$iv = horizontalAlignment$iv;
                    cells = cells5;
                    isHeaderRow = isHeaderRow5;
                    colCount = colCount;
                    function2 = function2;
                    measurePolicy$iv3 = measurePolicy$iv3;
                    contentAlignment$iv = contentAlignment$iv;
                    $composer3 = $composer3;
                    str2 = str119;
                    str3 = str1110;
                    str4 = str1111;
                    rowIndex = rowIndex;
                    rowIndex2 = rowIndex2;
                }
                int colCount5 = colCount;
                String str1113 = str3;
                String str1114 = str4;
                $composer6 = $composer3;
                Function0<ComposeUiNode> function10 = function2;
                Alignment contentAlignment$iv10 = contentAlignment$iv;
                String str1115 = str2;
                i2 = rowIndex;
                Alignment.Horizontal horizontalAlignment$iv7 = horizontalAlignment$iv;
                String str1116 = str;
                boolean propagateMinConstraints$iv5 = propagateMinConstraints$iv;
                $composer$iv2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer6.startReplaceGroup(460265580);
                ComposerKt.sourceInformation($composer6, "444@22032L38");
                if (i2 < rows.size() - 1) {
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, borderColor, $composer6, 0, 3);
                }
                $composer6.endReplaceGroup();
                $composer3 = $composer6;
                str = str1116;
                index$iv = index$iv3;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv3;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv6;
                headerRowIndices = headerRowIndices3;
                $changed$iv2 = $changed$iv6;
                materialized$iv$iv = materialized$iv$iv9;
                $changed$iv = $changed$iv7;
                $composer2 = $composer10;
                propagateMinConstraints$iv = propagateMinConstraints$iv5;
                $composer$iv = $composer$iv4;
                rows2 = rows;
                horizontalAlignment$iv = horizontalAlignment$iv7;
                colCount = colCount5;
                function2 = function10;
                contentAlignment$iv = contentAlignment$iv10;
                str2 = str1115;
                str3 = str1113;
                str4 = str1114;
            }
            $composer4 = $composer2;
            Composer $composer11 = $composer3;
            $composer11.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer11);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            boolean zBorderedMarkdownTable$lambda$2 = BorderedMarkdownTable$lambda$1(menuExpanded$delegate2);
            $composer4.startReplaceGroup(192998265);
            ComposerKt.sourceInformation($composer4, "CC(remember):ChatMiscViews.kt#9igjgp");
            it$iv5 = $composer4.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                menuExpanded$delegate3 = menuExpanded$delegate2;
                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatMiscViewsKt.BorderedMarkdownTable$lambda$23$lambda$22$lambda$21(menuExpanded$delegate3);
                    }
                };
                $composer4.updateRememberedValue(value$iv11);
                it$iv5 = value$iv11;
            } else {
                menuExpanded$delegate3 = menuExpanded$delegate2;
            }
            $composer4.endReplaceGroup();
            $composer5 = $composer7;
            i = $changed;
            AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zBorderedMarkdownTable$lambda$2, (Function0) it$iv5, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-603584528, true, new ChatMiscViewsKt$BorderedMarkdownTable$2$7(node, content, context, copiedToast, scope2, graphicsLayer3, imageCopiedToast, copyImageFailedToast, copyTableLabel, menuExpanded$delegate3, copyTableImageLabel), $composer4, 54), $composer4, 48, 48, 2044);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer7);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer5.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatMiscViewsKt.BorderedMarkdownTable$lambda$24(content, node, textStyle, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean BorderedMarkdownTable$lambda$1(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BorderedMarkdownTable$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedMarkdownTable$lambda$23$lambda$10$lambda$9(GraphicsLayer $graphicsLayer, final ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        DrawScope.m5780recordJVtK1S4$default(drawWithContent, $graphicsLayer, 0L, new Function1() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatMiscViewsKt.BorderedMarkdownTable$lambda$23$lambda$10$lambda$9$lambda$8(drawWithContent, (DrawScope) obj);
            }
        }, 1, null);
        GraphicsLayerKt.drawLayer(drawWithContent, $graphicsLayer);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedMarkdownTable$lambda$23$lambda$10$lambda$9$lambda$8(ContentDrawScope $this_drawWithContent, DrawScope record) {
        Intrinsics.checkNotNullParameter(record, "$this$record");
        $this_drawWithContent.drawContent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedMarkdownTable$lambda$23$lambda$13$lambda$12(MutableState $menuExpanded$delegate) {
        BorderedMarkdownTable$lambda$2($menuExpanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BorderedMarkdownTable$lambda$23$lambda$22$lambda$21(MutableState $menuExpanded$delegate) {
        BorderedMarkdownTable$lambda$2($menuExpanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0237  */
    /* JADX WARN: Code duplicated, block: B:96:0x0259  */
    public static final void FallbackInfoBlock(final AssistantBlock block, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        final Function0<Unit> function2;
        ImageVector info;
        Object value$iv;
        boolean hasDetail;
        final boolean hasDetail2;
        boolean invalid$iv;
        Object it$iv;
        Intrinsics.checkNotNullParameter(block, "block");
        Composer $composer2 = $composer.startRestartGroup(1882644532);
        ComposerKt.sourceInformation($composer2, "C(FallbackInfoBlock)550@27704L10,551@27738L10,574@29124L44,582@29480L3368,576@29201L3647,663@32976L22,661@32893L149:ChatMiscViews.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function1 = function0;
        } else if (($changed & 48) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function2 = function1;
        } else {
            function2 = i2 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1882644532, $dirty2, -1, "com.openminis.app.ui.chat.FallbackInfoBlock (ChatMiscViews.kt:545)");
            }
            $composer2.startReplaceGroup(921094918);
            ComposerKt.sourceInformation($composer2, "547@27636L28");
            if (isModelSwitchNotice(block)) {
                ModelSwitchNoticeCard(block, $composer2, $dirty2 & 14);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatMiscViewsKt.FallbackInfoBlock$lambda$25(block, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            final long divider = ChatColorsKt.getChatColors($composer2, 0).m12744getSeparator0d7_KjU();
            final long fg = ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
            switch (block.getToolName()) {
                case "memory":
                    info = PsychologyKt.getPsychology(Icons.INSTANCE.getDefault());
                    break;
                case "compact":
                    info = CloseFullscreenKt.getCloseFullscreen(Icons.INSTANCE.getDefault());
                    break;
                case "thinking":
                    info = LightbulbKt.getLightbulb(Icons.INSTANCE.getDefault());
                    break;
                default:
                    info = InfoKt.getInfo(Icons.INSTANCE.getDefault());
                    break;
            }
            final ImageVector icon = info;
            boolean hasDetail3 = block.getToolArgs().length() > 0;
            Object id = block.getId();
            $composer2.startReplaceGroup(921143831);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(id);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            final MutableState showDetail$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            Modifier modifierM836paddingVpY3zN4 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(10));
            $composer2.startReplaceGroup(921158547);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(icon) | $composer2.changed(fg) | (($dirty2 & 14) == 4) | $composer2.changed(hasDetail3) | $composer2.changed(showDetail$delegate) | $composer2.changed(divider);
            Object value$iv2 = $composer2.rememberedValue();
            if (invalid$iv3) {
                hasDetail = hasDetail3;
            } else {
                hasDetail = hasDetail3;
                if (value$iv2 != Composer.INSTANCE.getEmpty()) {
                    hasDetail2 = hasDetail;
                }
                $composer2.endReplaceGroup();
                SubcomposeLayoutKt.SubcomposeLayout(modifierM836paddingVpY3zN4, (Function2) value$iv2, $composer2, 6, 0);
                if (FallbackInfoBlock$lambda$27(showDetail$delegate) && hasDetail2) {
                    String toolArgs = block.getToolArgs();
                    $composer2.startReplaceGroup(921267073);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                    invalid$iv = $composer2.changed(showDetail$delegate);
                    it$iv = $composer2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatMiscViewsKt.FallbackInfoBlock$lambda$37$lambda$36(showDetail$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    CompactSummarySheet(toolArgs, (Function0) it$iv, function2, $composer2, ($dirty2 << 3) & 896, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            hasDetail2 = hasDetail;
            value$iv2 = new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatMiscViewsKt.FallbackInfoBlock$lambda$35$lambda$34(icon, fg, block, hasDetail2, showDetail$delegate, divider, (SubcomposeMeasureScope) obj, (Constraints) obj2);
                }
            };
            $composer2.updateRememberedValue(value$iv2);
            $composer2.endReplaceGroup();
            SubcomposeLayoutKt.SubcomposeLayout(modifierM836paddingVpY3zN4, (Function2) value$iv2, $composer2, 6, 0);
            if (FallbackInfoBlock$lambda$27(showDetail$delegate)) {
                String toolArgs2 = block.getToolArgs();
                $composer2.startReplaceGroup(921267073);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                invalid$iv = $composer2.changed(showDetail$delegate);
                it$iv = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.FallbackInfoBlock$lambda$37$lambda$36(showDetail$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                } else {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.FallbackInfoBlock$lambda$37$lambda$36(showDetail$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                }
                $composer2.endReplaceGroup();
                CompactSummarySheet(toolArgs2, (Function0) it$iv, function2, $composer2, ($dirty2 << 3) & 896, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatMiscViewsKt.FallbackInfoBlock$lambda$38(block, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean FallbackInfoBlock$lambda$27(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FallbackInfoBlock$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult FallbackInfoBlock$lambda$35$lambda$34(ImageVector $icon, long $fg, AssistantBlock $block, boolean $hasDetail, MutableState $showDetail$delegate, final long $divider, SubcomposeMeasureScope SubcomposeLayout, Constraints constraints) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
        final int totalWidth = Constraints.m7899getMaxWidthimpl(constraints.getValue());
        final int labelGap = SubcomposeLayout.mo416roundToPx0680j_4(Dp.m7946constructorimpl(8));
        final int ruleHeight = SubcomposeLayout.mo416roundToPx0680j_4(Dp.m7946constructorimpl(1));
        int labelMax = RangesKt.coerceAtLeast((int) (totalWidth * 0.8f), 0);
        Iterable $this$map$iv = SubcomposeLayout.subcompose("label", ComposableLambdaKt.composableLambdaInstance(-428398923, true, new ChatMiscViewsKt$FallbackInfoBlock$2$1$labelPlaceables$1($icon, $fg, $block, $hasDetail, $showDetail$delegate)));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Collection destination$iv$iv2 = destination$iv$iv;
        for (Object item$iv$iv : $this$map$iv) {
            Measurable it = (Measurable) item$iv$iv;
            Collection destination$iv$iv3 = destination$iv$iv2;
            destination$iv$iv3.add(it.mo6621measureBRTryo0(ConstraintsKt.Constraints$default(0, labelMax, 0, 0, 13, null)));
            destination$iv$iv2 = destination$iv$iv3;
        }
        final List labelPlaceables = (List) destination$iv$iv2;
        Iterator it2 = labelPlaceables.iterator();
        Integer num = null;
        if (it2.hasNext()) {
            Placeable it3 = (Placeable) it2.next();
            numValueOf = Integer.valueOf(it3.getWidth());
            while (it2.hasNext()) {
                Placeable it4 = (Placeable) it2.next();
                Integer numValueOf2 = Integer.valueOf(it4.getWidth());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        Integer num2 = numValueOf;
        int labelW = num2 != null ? num2.intValue() : 0;
        Iterator it5 = labelPlaceables.iterator();
        if (it5.hasNext()) {
            Placeable it6 = (Placeable) it5.next();
            Integer numValueOf3 = Integer.valueOf(it6.getHeight());
            loop1: while (true) {
                num = numValueOf3;
                do {
                    if (!it5.hasNext()) {
                        break loop1;
                    }
                    Placeable it7 = (Placeable) it5.next();
                    numValueOf3 = Integer.valueOf(it7.getHeight());
                } while (num.compareTo(numValueOf3) >= 0);
            }
        }
        Integer num3 = num;
        int labelH = num3 != null ? num3.intValue() : 0;
        int sideTotal = RangesKt.coerceAtLeast((totalWidth - labelW) - (labelGap * 2), 0);
        final int sideW = sideTotal / 2;
        Iterable $this$map$iv2 = SubcomposeLayout.subcompose("rules", ComposableLambdaKt.composableLambdaInstance(-1824464796, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$FallbackInfoBlock$2$1$rules$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num4) {
                invoke(composer, num4.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C637@32036L57,638@32106L57:ChatMiscViews.kt#6dln9g");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1824464796, $changed, -1, "com.openminis.app.ui.chat.FallbackInfoBlock.<anonymous>.<anonymous>.<anonymous> (ChatMiscViews.kt:637)");
                    }
                    BoxKt.Box(SizeKt.m873height3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, $divider, null, 2, null), Dp.m7946constructorimpl(1)), $composer, 0);
                    BoxKt.Box(SizeKt.m873height3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, $divider, null, 2, null), Dp.m7946constructorimpl(1)), $composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }));
        int $i$f$map = 0;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv2;
        int $i$f$mapTo = 0;
        for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
            Iterable $this$map$iv3 = $this$map$iv2;
            Measurable it8 = (Measurable) item$iv$iv2;
            destination$iv$iv4.add(it8.mo6621measureBRTryo0(Constraints.INSTANCE.m7909fixedJhjzzOo(sideW, ruleHeight)));
            $this$map$iv2 = $this$map$iv3;
            $i$f$map = $i$f$map;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            $i$f$mapTo = $i$f$mapTo;
        }
        final List rules = (List) destination$iv$iv4;
        final int rowHeight = Math.max(labelH, ruleHeight);
        return MeasureScope.layout$default(SubcomposeLayout, totalWidth, rowHeight, null, new Function1() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatMiscViewsKt.FallbackInfoBlock$lambda$35$lambda$34$lambda$33(rules, rowHeight, ruleHeight, sideW, labelGap, labelPlaceables, totalWidth, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FallbackInfoBlock$lambda$35$lambda$34$lambda$33(List $rules, int $rowHeight, int $ruleHeight, int $sideW, int $labelGap, List $labelPlaceables, int $totalWidth, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable placeable = (Placeable) CollectionsKt.getOrNull($rules, 0);
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(layout, placeable, 0, ($rowHeight - $ruleHeight) / 2, 0.0f, 4, null);
        }
        int x = $sideW + $labelGap;
        Iterator it = $labelPlaceables.iterator();
        while (it.hasNext()) {
            Placeable p = (Placeable) it.next();
            Placeable.PlacementScope.placeRelative$default(layout, p, x, ($rowHeight - p.getHeight()) / 2, 0.0f, 4, null);
            x += p.getWidth();
        }
        Placeable placeable2 = (Placeable) CollectionsKt.getOrNull($rules, 1);
        if (placeable2 != null) {
            Placeable.PlacementScope.placeRelative$default(layout, placeable2, $totalWidth - $sideW, ($rowHeight - $ruleHeight) / 2, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FallbackInfoBlock$lambda$37$lambda$36(MutableState $showDetail$delegate) {
        FallbackInfoBlock$lambda$28($showDetail$delegate, false);
        return Unit.INSTANCE;
    }

    public static final boolean isModelSwitchNotice(AssistantBlock block) {
        boolean z;
        Intrinsics.checkNotNullParameter(block, "block");
        if (!Intrinsics.areEqual(block.getKind(), "info")) {
            return false;
        }
        if (!(block.getToolName().length() == 0)) {
            return false;
        }
        if (!Intrinsics.areEqual(block.getToolTitle(), "Switched model")) {
            Iterator<String> it = StringsKt.lineSequence(block.getContent()).iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.startsWith$default(it2, "⚠️", false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0465 A[LOOP:0: B:104:0x045f->B:106:0x0465, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:116:0x0560  */
    /* JADX WARN: Code duplicated, block: B:119:0x056c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0570  */
    /* JADX WARN: Code duplicated, block: B:123:0x059e  */
    /* JADX WARN: Code duplicated, block: B:126:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:127:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:130:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:133:0x06fd  */
    private static final void ModelSwitchNoticeCard(final AssistantBlock block, Composer $composer, final int $changed) {
        Object element$iv;
        String strRemovePrefix;
        Function0<ComposeUiNode> function0;
        Iterator it;
        String str;
        Composer $composer2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Composer $composer3 = $composer.startRestartGroup(-2127833560);
        ComposerKt.sourceInformation($composer3, "C(ModelSwitchNoticeCard)689@34105L7,690@34129L76,691@34224L167,696@34491L102,710@35023L521,709@34989L2,701@34689L2091:ChatMiscViews.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(block) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2127833560, $dirty, -1, "com.openminis.app.ui.chat.ModelSwitchNoticeCard (ChatMiscViews.kt:688)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            String content = block.getContent();
            $composer3.startReplaceGroup(-355073857);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(content);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Iterable $this$filter$iv = StringsKt.lines(block.getContent());
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it2 = (String) element$iv$iv;
                    if (!StringsKt.isBlank(it2)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Object value$iv = (List) destination$iv$iv;
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            List lines = (List) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-355070726);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(lines);
            int $i$f$cache = 0;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                List $this$filter$iv2 = lines;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    String it3 = (String) element$iv$iv2;
                    boolean invalid$iv3 = invalid$iv2;
                    int $i$f$cache2 = $i$f$cache;
                    Object it$iv3 = it$iv2;
                    if (StringsKt.startsWith$default(it3, "⚠️", false, 2, (Object) null)) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                    invalid$iv2 = invalid$iv3;
                    $i$f$cache = $i$f$cache2;
                    it$iv2 = it$iv3;
                }
                List all = (List) destination$iv$iv2;
                if (all.size() > 9) {
                    all = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends String>) CollectionsKt.take(all, 4), "⋯ +" + (all.size() - 8)), (Iterable) CollectionsKt.takeLast(all, 4));
                }
                $composer3.updateRememberedValue(all);
                it$iv2 = all;
            }
            List reasons = (List) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-355062247);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(lines);
            int $i$f$cache3 = 0;
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                List $this$firstOrNull$iv = lines;
                Iterator it4 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it4.next();
                    List lines2 = lines;
                    String it5 = (String) element$iv;
                    boolean invalid$iv5 = invalid$iv4;
                    int $i$f$cache4 = $i$f$cache3;
                    Object it$iv5 = it$iv4;
                    if (!StringsKt.startsWith$default(it5, "⚠️", false, 2, (Object) null)) {
                        break;
                    }
                    lines = lines2;
                    $i$f$cache3 = $i$f$cache4;
                    invalid$iv4 = invalid$iv5;
                    it$iv4 = it$iv5;
                }
                String str2 = (String) element$iv;
                Object value$iv2 = (str2 == null || (strRemovePrefix = StringsKt.removePrefix(str2, (CharSequence) "🔄")) == null) ? null : StringsKt.trim((CharSequence) strRemovePrefix).toString();
                $composer3.updateRememberedValue(value$iv2);
                it$iv4 = value$iv2;
            }
            String switched = (String) it$iv4;
            $composer3.endReplaceGroup();
            long orange = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8));
            boolean z = true;
            Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), shape), Color.m5201copywmQWz5c(orange, (14 & 1) != 0 ? Color.m5205getAlphaimpl(orange) : 0.08f, (14 & 2) != 0 ? Color.m5209getRedimpl(orange) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(orange) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(orange) : 0.0f), null, 2, null), Dp.m7946constructorimpl((float) 0.5d), Color.m5201copywmQWz5c(orange, (14 & 1) != 0 ? Color.m5205getAlphaimpl(orange) : 0.14f, (14 & 2) != 0 ? Color.m5209getRedimpl(orange) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(orange) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(orange) : 0.0f), shape);
            $composer3.startReplaceGroup(-355044804);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changedInstance(context) | (($dirty & 14) == 4);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatMiscViewsKt.ModelSwitchNoticeCard$lambda$47$lambda$46(context, block);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv6 = value$iv3;
            }
            Function0 function1 = (Function0) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-355046411);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatMiscViews.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv7 = value$iv4;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m310combinedClickablehoGz1lA(modifierM272borderxT4_qwU, (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function1, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, (Function0) it$iv7), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(7));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                function0 = constructor2;
            } else {
                function0 = constructor2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1822781512, "C:ChatMiscViews.kt#6dln9g");
                $composer3.startReplaceGroup(-1444273530);
                ComposerKt.sourceInformation($composer3, "*728@35822L10,725@35729L230");
                for (it = reasons.iterator(); it.hasNext(); it = it) {
                    String line = (String) it.next();
                    long sp = TextUnitKt.getSp(10);
                    long jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                    TextKt.m3225Text4IGK_g(line, (Modifier) null, Color.m5201copywmQWz5c(jM12739getPrimaryText0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12739getPrimaryText0d7_KjU) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12739getPrimaryText0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12739getPrimaryText0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12739getPrimaryText0d7_KjU) : 0.0f), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1444263890);
                ComposerKt.sourceInformation($composer3, "734@36023L741");
                str = switched;
                if (str != null && str.length() != 0) {
                    z = false;
                }
                if (z) {
                    $composer2 = $composer3;
                } else {
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(5));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv2 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        localMap$iv$iv2 = localMap$iv$iv;
                    } else {
                        localMap$iv$iv2 = localMap$iv$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i4 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -898324764, "C738@36192L231,748@36601L10,744@36440L310:ChatMiscViews.kt#6dln9g");
                        $composer2 = $composer3;
                        IconKt.m2682Iconww6aTOc(SyncKt.getSync(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), Color.m5201copywmQWz5c(orange, (14 & 1) != 0 ? Color.m5205getAlphaimpl(orange) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(orange) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(orange) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(orange) : 0.0f), $composer3, 432, 0);
                        long sp2 = TextUnitKt.getSp(11);
                        FontWeight medium = FontWeight.INSTANCE.getMedium();
                        long jM12739getPrimaryText0d7_KjU2 = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                        TextKt.m3225Text4IGK_g(switched, (Modifier) null, Color.m5201copywmQWz5c(jM12739getPrimaryText0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12739getPrimaryText0d7_KjU2) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12739getPrimaryText0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12739getPrimaryText0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12739getPrimaryText0d7_KjU2) : 0.0f), sp2, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120786);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i6 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -898324764, "C738@36192L231,748@36601L10,744@36440L310:ChatMiscViews.kt#6dln9g");
                    $composer2 = $composer3;
                    IconKt.m2682Iconww6aTOc(SyncKt.getSync(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), Color.m5201copywmQWz5c(orange, (14 & 1) != 0 ? Color.m5205getAlphaimpl(orange) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(orange) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(orange) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(orange) : 0.0f), $composer3, 432, 0);
                    long sp3 = TextUnitKt.getSp(11);
                    FontWeight medium2 = FontWeight.INSTANCE.getMedium();
                    long jM12739getPrimaryText0d7_KjU3 = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                    TextKt.m3225Text4IGK_g(switched, (Modifier) null, Color.m5201copywmQWz5c(jM12739getPrimaryText0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12739getPrimaryText0d7_KjU3) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12739getPrimaryText0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12739getPrimaryText0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12739getPrimaryText0d7_KjU3) : 0.0f), sp3, (FontStyle) null, medium2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120786);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1822781512, "C:ChatMiscViews.kt#6dln9g");
            $composer3.startReplaceGroup(-1444273530);
            ComposerKt.sourceInformation($composer3, "*728@35822L10,725@35729L230");
            while (it.hasNext()) {
                String line2 = (String) it.next();
                long sp4 = TextUnitKt.getSp(10);
                long jM12739getPrimaryText0d7_KjU4 = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                TextKt.m3225Text4IGK_g(line2, (Modifier) null, Color.m5201copywmQWz5c(jM12739getPrimaryText0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12739getPrimaryText0d7_KjU4) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12739getPrimaryText0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12739getPrimaryText0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12739getPrimaryText0d7_KjU4) : 0.0f), sp4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1444263890);
            ComposerKt.sourceInformation($composer3, "734@36023L741");
            str = switched;
            if (str != null) {
                z = false;
            }
            if (z) {
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(5));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv3 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    int i10 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -898324764, "C738@36192L231,748@36601L10,744@36440L310:ChatMiscViews.kt#6dln9g");
                    $composer2 = $composer3;
                    IconKt.m2682Iconww6aTOc(SyncKt.getSync(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), Color.m5201copywmQWz5c(orange, (14 & 1) != 0 ? Color.m5205getAlphaimpl(orange) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(orange) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(orange) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(orange) : 0.0f), $composer3, 432, 0);
                    long sp5 = TextUnitKt.getSp(11);
                    FontWeight medium3 = FontWeight.INSTANCE.getMedium();
                    long jM12739getPrimaryText0d7_KjU5 = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                    TextKt.m3225Text4IGK_g(switched, (Modifier) null, Color.m5201copywmQWz5c(jM12739getPrimaryText0d7_KjU5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12739getPrimaryText0d7_KjU5) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12739getPrimaryText0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12739getPrimaryText0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12739getPrimaryText0d7_KjU5) : 0.0f), sp5, (FontStyle) null, medium3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120786);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                int i12 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -898324764, "C738@36192L231,748@36601L10,744@36440L310:ChatMiscViews.kt#6dln9g");
                $composer2 = $composer3;
                IconKt.m2682Iconww6aTOc(SyncKt.getSync(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), Color.m5201copywmQWz5c(orange, (14 & 1) != 0 ? Color.m5205getAlphaimpl(orange) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(orange) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(orange) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(orange) : 0.0f), $composer3, 432, 0);
                long sp6 = TextUnitKt.getSp(11);
                FontWeight medium4 = FontWeight.INSTANCE.getMedium();
                long jM12739getPrimaryText0d7_KjU6 = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                TextKt.m3225Text4IGK_g(switched, (Modifier) null, Color.m5201copywmQWz5c(jM12739getPrimaryText0d7_KjU6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12739getPrimaryText0d7_KjU6) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12739getPrimaryText0d7_KjU6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12739getPrimaryText0d7_KjU6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12739getPrimaryText0d7_KjU6) : 0.0f), sp6, (FontStyle) null, medium4, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120786);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatMiscViewsKt.ModelSwitchNoticeCard$lambda$52(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelSwitchNoticeCard$lambda$47$lambda$46(Context $context, AssistantBlock $block) {
        Object systemService = $context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager cb = (ClipboardManager) systemService;
        cb.setPrimaryClip(ClipData.newPlainText("error", $block.getContent()));
        Toast.makeText($context, $context.getString(R.string.image_copied_toast), 0).show();
        return Unit.INSTANCE;
    }

    private static final void CompactSummarySheet(final String summary, final Function0<Unit> function0, Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function2;
        final MutableState showRevertConfirm$delegate;
        Composer $composer2 = $composer.startRestartGroup(1090965253);
        ComposerKt.sourceInformation($composer2, "C(CompactSummarySheet)P(2)768@37198L7,769@37224L34,770@37288L34,771@37339L24,776@37478L645,792@38131L1491,773@37369L2253,833@39730L29,840@40168L112,832@39681L644:ChatMiscViews.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(summary) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function2 = function1;
        } else if (($changed & 384) == 0) {
            function2 = function1;
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            final Function0<Unit> function3 = i2 != 0 ? null : function2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1090965253, $dirty, -1, "com.openminis.app.ui.chat.CompactSummarySheet (ChatMiscViews.kt:767)");
            }
            ProvidableCompositionLocal<androidx.compose.ui.platform.ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localClipboardManager);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            androidx.compose.ui.platform.ClipboardManager clipboard = (androidx.compose.ui.platform.ClipboardManager) objConsume;
            $composer2.startReplaceGroup(-2019054676);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState copied$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-2019052628);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState showRevertConfirm$delegate2 = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            StandardChatSheetKt.StandardChatSheet("Compact Summary", function0, ComposableLambdaKt.rememberComposableLambda(-759012414, true, new AnonymousClass1(clipboard, summary, scope, copied$delegate), $composer2, 54), 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-325783329, true, new AnonymousClass2(function3, summary, showRevertConfirm$delegate2), $composer2, 54), $composer2, ($dirty & 112) | 196998, 24);
            if (CompactSummarySheet$lambda$57(showRevertConfirm$delegate2) && function3 != null) {
                $composer2.startReplaceGroup(-2018974489);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    showRevertConfirm$delegate = showRevertConfirm$delegate2;
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.CompactSummarySheet$lambda$60$lambda$59(showRevertConfirm$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                } else {
                    showRevertConfirm$delegate = showRevertConfirm$delegate2;
                }
                Function0 function4 = (Function0) it$iv3;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-2018960390);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                boolean invalid$iv = (($dirty & 112) == 32) | (($dirty & 896) == 256);
                Object it$iv4 = $composer2.rememberedValue();
                if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.CompactSummarySheet$lambda$62$lambda$61(function0, function3, showRevertConfirm$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer2.endReplaceGroup();
                MinisAlertDialogKt.m11113MinisAlertDialogdbPd8LY(function4, "Revert this compact?", "Revert", (Function0) it$iv4, "The summary will be discarded and the messages it covered will become active again. This may push the conversation past the model's context window — if that happens, long-press a message to re-compact from that point.", null, true, null, null, null, null, $composer2, 1597878, 0, 1952);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function5 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatMiscViewsKt.CompactSummarySheet$lambda$63(summary, function0, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CompactSummarySheet$lambda$54(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CompactSummarySheet$lambda$55(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean CompactSummarySheet$lambda$57(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CompactSummarySheet$lambda$58(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatMiscViewsKt$CompactSummarySheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatMiscViews.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ androidx.compose.ui.platform.ClipboardManager $clipboard;
        final /* synthetic */ MutableState<Boolean> $copied$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ String $summary;

        AnonymousClass1(androidx.compose.ui.platform.ClipboardManager clipboardManager, String str, CoroutineScope coroutineScope, MutableState<Boolean> mutableState) {
            this.$clipboard = clipboardManager;
            this.$summary = str;
            this.$scope = coroutineScope;
            this.$copied$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C777@37513L265,784@37780L333,777@37492L621:ChatMiscViews.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-759012414, $changed, -1, "com.openminis.app.ui.chat.CompactSummarySheet.<anonymous> (ChatMiscViews.kt:777)");
            }
            $composer.startReplaceGroup(1172673458);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$clipboard) | $composer.changed(this.$summary) | $composer.changedInstance(this.$scope);
            final androidx.compose.ui.platform.ClipboardManager clipboardManager = this.$clipboard;
            final String str = this.$summary;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$copied$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$CompactSummarySheet$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatMiscViewsKt.AnonymousClass1.invoke$lambda$1$lambda$0(clipboardManager, str, coroutineScope, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            final MutableState<Boolean> mutableState2 = this.$copied$delegate;
            IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableLambdaKt.rememberComposableLambda(-785558395, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt.CompactSummarySheet.1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C787@37943L36,785@37798L301:ChatMiscViews.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-785558395, $changed2, -1, "com.openminis.app.ui.chat.CompactSummarySheet.<anonymous>.<anonymous> (ChatMiscViews.kt:785)");
                        }
                        ImageVector check = ChatMiscViewsKt.CompactSummarySheet$lambda$54(mutableState2) ? CheckKt.getCheck(Icons.INSTANCE.getDefault()) : ContentCopyKt.getContentCopy(Icons.INSTANCE.getDefault());
                        String strStringResource = StringResources_androidKt.stringResource(R.string.common_copy, $composer2, 0);
                        $composer2.startReplaceGroup(1880362320);
                        ComposerKt.sourceInformation($composer2, "788@38056L10");
                        long jM9415getOk0d7_KjU = ChatMiscViewsKt.CompactSummarySheet$lambda$54(mutableState2) ? OmegaTokens.INSTANCE.m9415getOk0d7_KjU() : ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
                        $composer2.endReplaceGroup();
                        IconKt.m2682Iconww6aTOc(check, strStringResource, (Modifier) null, jM9415getOk0d7_KjU, $composer2, 0, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(androidx.compose.ui.platform.ClipboardManager $clipboard, String $summary, CoroutineScope $scope, MutableState $copied$delegate) {
            $clipboard.setText(new AnnotatedString($summary, null, 2, null));
            ChatMiscViewsKt.CompactSummarySheet$lambda$55($copied$delegate, true);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ChatMiscViewsKt$CompactSummarySheet$1$1$1$1($copied$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatMiscViewsKt$CompactSummarySheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatMiscViews.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onRevert;
        final /* synthetic */ MutableState<Boolean> $showRevertConfirm$delegate;
        final /* synthetic */ String $summary;

        AnonymousClass2(Function0<Unit> function0, String str, MutableState<Boolean> mutableState) {
            this.$onRevert = function0;
            this.$summary = str;
            this.$showRevertConfirm$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C793@38141L1475:ChatMiscViews.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-325783329, $changed, -1, "com.openminis.app.ui.chat.CompactSummarySheet.<anonymous> (ChatMiscViews.kt:793)");
                }
                Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Function0<Unit> function1 = this.$onRevert;
                final String str = this.$summary;
                final MutableState<Boolean> mutableState = this.$showRevertConfirm$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1838081286, "C797@38364L21,799@38469L221,794@38240L450:ChatMiscViews.kt#6dln9g");
                SelectionContainerKt.SelectionContainer(PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(12)), ComposableLambdaKt.rememberComposableLambda(-1028824474, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$CompactSummarySheet$2$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C803@38595L10,800@38487L189:ChatMiscViews.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1028824474, $changed2, -1, "com.openminis.app.ui.chat.CompactSummarySheet.<anonymous>.<anonymous>.<anonymous> (ChatMiscViews.kt:800)");
                            }
                            long sp = TextUnitKt.getSp(14);
                            TextKt.m3225Text4IGK_g(str, (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).m12739getPrimaryText0d7_KjU(), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(20), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 6, 130034);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 48, 0);
                $composer.startReplaceGroup(1880385391);
                ComposerKt.sourceInformation($composer, "808@38769L10,808@38743L47,810@38854L28,809@38807L785");
                if (function1 != null) {
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, ChatColorsKt.getChatColors($composer, 0).m12744getSeparator0d7_KjU(), $composer, 0, 3);
                    $composer.startReplaceGroup(1880389348);
                    ComposerKt.sourceInformation($composer, "CC(remember):ChatMiscViews.kt#9igjgp");
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$CompactSummarySheet$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatMiscViewsKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MinisButtonKt.MinisTextButton((Function0) it$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), false, null, null, null, null, null, null, ComposableSingletons$ChatMiscViewsKt.INSTANCE.m10512getLambda1$app_githubDebug(), $composer, 805306422, TarConstants.XSTAR_MAGIC_OFFSET);
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $showRevertConfirm$delegate) {
            ChatMiscViewsKt.CompactSummarySheet$lambda$58($showRevertConfirm$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompactSummarySheet$lambda$60$lambda$59(MutableState $showRevertConfirm$delegate) {
        CompactSummarySheet$lambda$58($showRevertConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompactSummarySheet$lambda$62$lambda$61(Function0 $onDismiss, Function0 $onRevert, MutableState $showRevertConfirm$delegate) {
        CompactSummarySheet$lambda$58($showRevertConfirm$delegate, false);
        $onDismiss.invoke();
        $onRevert.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: parseInlineMarkdown-FLEW7EY, reason: not valid java name */
    private static final AnnotatedString m10351parseInlineMarkdownFLEW7EY(String text, TextStyle baseStyle, long inlineCodeText, long inlineCodeBg, long linkColor) {
        AnnotatedString.Builder $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470 = new AnnotatedString.Builder(0, 1, null);
        int i = 0;
        while (i < text.length()) {
            if (StringsKt.startsWith$default(text, "***", i, false, 4, (Object) null)) {
                int end = StringsKt.indexOf$default((CharSequence) text, "***", i + 3, false, 4, (Object) null);
                if (end != -1) {
                    SpanStyle style$iv = new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), FontStyle.m7490boximpl(FontStyle.INSTANCE.m7499getItalic_LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65523, (DefaultConstructorMarker) null);
                    int index$iv = $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pushStyle(style$iv);
                    try {
                        String strSubstring = text.substring(i + 3, end);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(strSubstring);
                        Unit unit = Unit.INSTANCE;
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv);
                        i = end + 3;
                    } catch (Throwable th) {
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv);
                        throw th;
                    }
                } else {
                    $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(text.charAt(i));
                    i++;
                }
            } else if (StringsKt.startsWith$default(text, "**", i, false, 4, (Object) null)) {
                int end2 = StringsKt.indexOf$default((CharSequence) text, "**", i + 2, false, 4, (Object) null);
                if (end2 != -1) {
                    SpanStyle style$iv2 = new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null);
                    int index$iv2 = $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pushStyle(style$iv2);
                    try {
                        String strSubstring2 = text.substring(i + 2, end2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(strSubstring2);
                        Unit unit2 = Unit.INSTANCE;
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv2);
                        i = end2 + 2;
                    } catch (Throwable th2) {
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv2);
                        throw th2;
                    }
                } else {
                    $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(text.charAt(i));
                    i++;
                }
            } else if (StringsKt.startsWith$default(text, "~~", i, false, 4, (Object) null)) {
                int end3 = StringsKt.indexOf$default((CharSequence) text, "~~", i + 2, false, 4, (Object) null);
                if (end3 != -1) {
                    SpanStyle style$iv3 = new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getLineThrough(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null);
                    int index$iv3 = $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pushStyle(style$iv3);
                    try {
                        String strSubstring3 = text.substring(i + 2, end3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(strSubstring3);
                        Unit unit3 = Unit.INSTANCE;
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv3);
                        i = end3 + 2;
                    } catch (Throwable th3) {
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv3);
                        throw th3;
                    }
                } else {
                    $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(text.charAt(i));
                    i++;
                }
            } else if (text.charAt(i) == 96) {
                int end4 = StringsKt.indexOf$default((CharSequence) text, '`', i + 1, false, 4, (Object) null);
                if (end4 != -1) {
                    SpanStyle style$iv4 = new SpanStyle(inlineCodeText, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, inlineCodeBg, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63454, (DefaultConstructorMarker) null);
                    int index$iv4 = $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pushStyle(style$iv4);
                    try {
                        String strSubstring4 = text.substring(i + 1, end4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(strSubstring4);
                        Unit unit4 = Unit.INSTANCE;
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv4);
                        i = end4 + 1;
                    } catch (Throwable th4) {
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv4);
                        throw th4;
                    }
                } else {
                    $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(text.charAt(i));
                    i++;
                }
            } else if (text.charAt(i) == 91) {
                int closeBracket = StringsKt.indexOf$default((CharSequence) text, AbstractJsonLexerKt.END_LIST, i + 1, false, 4, (Object) null);
                if (closeBracket == -1 || closeBracket + 1 >= text.length() || text.charAt(closeBracket + 1) != '(') {
                    $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(text.charAt(i));
                    i++;
                } else {
                    int closeParen = StringsKt.indexOf$default((CharSequence) text, ')', closeBracket + 2, false, 4, (Object) null);
                    if (closeParen != -1) {
                        String linkText = text.substring(i + 1, closeBracket);
                        Intrinsics.checkNotNullExpressionValue(linkText, "substring(...)");
                        SpanStyle style$iv5 = new SpanStyle(linkColor, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61438, (DefaultConstructorMarker) null);
                        int index$iv5 = $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pushStyle(style$iv5);
                        try {
                            $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(linkText);
                            Unit unit5 = Unit.INSTANCE;
                            $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv5);
                            i = closeParen + 1;
                        } catch (Throwable th5) {
                            $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv5);
                            throw th5;
                        }
                    } else {
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(text.charAt(i));
                        i++;
                    }
                }
            } else if ((text.charAt(i) == 42 || text.charAt(i) == '_') && i + 1 < text.length() && text.charAt(i + 1) != text.charAt(i)) {
                char delimiter = text.charAt(i);
                int end5 = StringsKt.indexOf$default((CharSequence) text, delimiter, i + 1, false, 4, (Object) null);
                if (end5 != -1) {
                    SpanStyle style$iv6 = new SpanStyle(0L, 0L, (FontWeight) null, FontStyle.m7490boximpl(FontStyle.INSTANCE.m7499getItalic_LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65527, (DefaultConstructorMarker) null);
                    int index$iv6 = $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pushStyle(style$iv6);
                    try {
                        String strSubstring5 = text.substring(i + 1, end5);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(strSubstring5);
                        Unit unit6 = Unit.INSTANCE;
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv6);
                        i = end5 + 1;
                    } catch (Throwable th6) {
                        $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.pop(index$iv6);
                        throw th6;
                    }
                } else {
                    $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(text.charAt(i));
                    i++;
                }
            } else {
                char delimiter2 = text.charAt(i);
                $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.append(delimiter2);
                i++;
            }
        }
        return $this$parseInlineMarkdown_FLEW7EY_u24lambda_u2470.toAnnotatedString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserTabPool LocalBrowserTabPool$lambda$71() {
        return null;
    }

    public static final ProvidableCompositionLocal<BrowserTabPool> getLocalBrowserTabPool() {
        return LocalBrowserTabPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalToolPreviewEnabled$lambda$72() {
        return true;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalToolPreviewEnabled() {
        return LocalToolPreviewEnabled;
    }

    public static final Bitmap rememberBrowserLiveSnapshot(AssistantBlock block, long intervalMs, Composer $composer, int $changed, int i) {
        Intrinsics.checkNotNullParameter(block, "block");
        $composer.startReplaceGroup(-213156283);
        ComposerKt.sourceInformation($composer, "C(rememberBrowserLiveSnapshot)985@46264L7,990@46417L300,986@46307L410:ChatMiscViews.kt#6dln9g");
        if ((i & 2) != 0) {
            intervalMs = 3000;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-213156283, $changed, -1, "com.openminis.app.ui.chat.rememberBrowserLiveSnapshot (ChatMiscViews.kt:974)");
        }
        if (!Intrinsics.areEqual(block.getToolName(), BrowserUseTool.NAME)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return null;
        }
        boolean isLive = block.getToolStatus() == ToolBlockStatus.RUNNING || block.getToolStatus() == ToolBlockStatus.STREAMING || block.getToolStatus() == ToolBlockStatus.PENDING;
        if (!isLive) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return null;
        }
        ProvidableCompositionLocal<BrowserTabPool> providableCompositionLocal = LocalBrowserTabPool;
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(providableCompositionLocal);
        ComposerKt.sourceInformationMarkerEnd($composer);
        BrowserTabPool tabPool = (BrowserTabPool) objConsume;
        if (tabPool == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return null;
        }
        String id = block.getId();
        $composer.startReplaceGroup(418021989);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatMiscViews.kt#9igjgp");
        boolean invalid$iv = (((($changed & 112) ^ 48) > 32 && $composer.changed(intervalMs)) || ($changed & 48) == 32) | $composer.changedInstance(tabPool);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = (Function2) new ChatMiscViewsKt$rememberBrowserLiveSnapshot$snapshot$2$1(tabPool, intervalMs, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        State snapshot$delegate = SnapshotStateKt.produceState(null, id, tabPool, (Function2) it$iv, $composer, 6);
        Bitmap bitmapRememberBrowserLiveSnapshot$lambda$74 = rememberBrowserLiveSnapshot$lambda$74(snapshot$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return bitmapRememberBrowserLiveSnapshot$lambda$74;
    }

    private static final Bitmap rememberBrowserLiveSnapshot$lambda$74(State<Bitmap> state) {
        Object thisObj$iv = state.getValue();
        return (Bitmap) thisObj$iv;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0242  */
    /* JADX WARN: Code duplicated, block: B:38:0x024e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0254  */
    /* JADX WARN: Code duplicated, block: B:42:0x0287  */
    /* JADX WARN: Code duplicated, block: B:45:0x029a  */
    /* JADX WARN: Code duplicated, block: B:46:0x029d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0355  */
    /* JADX WARN: Code duplicated, block: B:51:0x036d  */
    /* JADX WARN: Code duplicated, block: B:54:0x038d  */
    /* JADX WARN: Code duplicated, block: B:55:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x042b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0438  */
    /* JADX WARN: Code duplicated, block: B:66:0x0442  */
    /* JADX WARN: Code duplicated, block: B:69:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0501  */
    /* JADX WARN: Code duplicated, block: B:76:0x0532  */
    /* JADX WARN: Code duplicated, block: B:80:0x0548 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0659  */
    public static final void ResumeBanner(final Function0<Unit> onResume, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Modifier modifier$iv$iv;
        Arrangement.Horizontal horizontalArrangement$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        String str;
        long jM12741getSecondaryText0d7_KjU;
        boolean invalid$iv;
        Object it$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        Composer $composer2 = $composer.startRestartGroup(-1493561007);
        ComposerKt.sourceInformation($composer2, "C(ResumeBanner)1027@48108L1935:ChatMiscViews.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onResume) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1493561007, $dirty, -1, "com.openminis.app.ui.chat.ResumeBanner (ChatMiscViews.kt:1017)");
            }
            long orange = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            boolean showCrashWarning = LaunchCycleBeacon.INSTANCE.getLastCycleWasCrash();
            boolean z = true;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(2), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), Color.m5201copywmQWz5c(orange, (14 & 1) != 0 ? Color.m5205getAlphaimpl(orange) : 0.08f, (14 & 2) != 0 ? Color.m5209getRedimpl(orange) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(orange) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(orange) : 0.0f), null, 2, null), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(6));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor3;
                $composer2.createNode(function0);
            } else {
                function0 = constructor3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                modifier$iv$iv = modifier$iv;
                horizontalArrangement$iv = horizontalArrangement$iv2;
            } else {
                modifier$iv$iv = modifier$iv;
                horizontalArrangement$iv = horizontalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$ResumeBanner_u24lambda_u2479 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 266353047, "C1036@48435L794,1061@49394L14,1057@49238L799:ChatMiscViews.kt#6dln9g");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Modifier modifier$iv$iv2 = RowScope.weight$default($this$ResumeBanner_u24lambda_u2479, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i4 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1692957009, "C1040@48568L197,1046@48778L39,1047@48830L389:ChatMiscViews.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), orange, $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                    if (showCrashWarning) {
                        $composer2.startReplaceGroup(-1692663905);
                        ComposerKt.sourceInformation($composer2, "1049@48903L50");
                        String strStringResource = StringResources_androidKt.stringResource(R.string.chat_resume_crash_warning, $composer2, 0);
                        $composer2.endReplaceGroup();
                        str = strStringResource;
                    } else {
                        $composer2.startReplaceGroup(-1692568859);
                        ComposerKt.sourceInformation($composer2, "1051@48999L44");
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.resume_banner_title, $composer2, 0);
                        $composer2.endReplaceGroup();
                        str = strStringResource2;
                    }
                    long sp = TextUnitKt.getSp(11);
                    if (showCrashWarning) {
                        $composer2.startReplaceGroup(499596398);
                        ComposerKt.sourceInformation($composer2, "1054@49157L11");
                        jM12741getSecondaryText0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError();
                    } else {
                        $composer2.startReplaceGroup(499597110);
                        ComposerKt.sourceInformation($composer2, "1054@49180L10");
                        jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
                    }
                    $composer2.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(str, (Modifier) null, jM12741getSecondaryText0d7_KjU, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), orange, null, 2, null);
                    $composer2.startReplaceGroup(-1792494184);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                    if (($dirty & 14) != 4) {
                        z = false;
                    }
                    invalid$iv = z;
                    it$iv = $composer2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatMiscViewsKt.ResumeBanner$lambda$79$lambda$77$lambda$76(onResume);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3));
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function2 = constructor2;
                        $composer2.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i6 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1691981532, "C1065@49557L202,1071@49772L39,1073@49853L38,1072@49824L203:ChatMiscViews.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, 3504, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.resume_action, $composer2, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200064, 0, 131026);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i8 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1692957009, "C1040@48568L197,1046@48778L39,1047@48830L389:ChatMiscViews.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), orange, $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                if (showCrashWarning) {
                    $composer2.startReplaceGroup(-1692663905);
                    ComposerKt.sourceInformation($composer2, "1049@48903L50");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.chat_resume_crash_warning, $composer2, 0);
                    $composer2.endReplaceGroup();
                    str = strStringResource3;
                } else {
                    $composer2.startReplaceGroup(-1692568859);
                    ComposerKt.sourceInformation($composer2, "1051@48999L44");
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.resume_banner_title, $composer2, 0);
                    $composer2.endReplaceGroup();
                    str = strStringResource4;
                }
                long sp2 = TextUnitKt.getSp(11);
                if (showCrashWarning) {
                    $composer2.startReplaceGroup(499596398);
                    ComposerKt.sourceInformation($composer2, "1054@49157L11");
                    jM12741getSecondaryText0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError();
                } else {
                    $composer2.startReplaceGroup(499597110);
                    ComposerKt.sourceInformation($composer2, "1054@49180L10");
                    jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
                }
                $composer2.endReplaceGroup();
                TextKt.m3225Text4IGK_g(str, (Modifier) null, jM12741getSecondaryText0d7_KjU, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierM260backgroundbw27NRU$default2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), orange, null, 2, null);
                $composer2.startReplaceGroup(-1792494184);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                if (($dirty & 14) != 4) {
                    z = false;
                }
                invalid$iv = z;
                it$iv = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.ResumeBanner$lambda$79$lambda$77$lambda$76(onResume);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                } else {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.ResumeBanner$lambda$79$lambda$77$lambda$76(onResume);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv = value$iv3;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default2, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor2;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                int i10 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1691981532, "C1065@49557L202,1071@49772L39,1073@49853L38,1072@49824L203:ChatMiscViews.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.resume_action, $composer2, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200064, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i12 = ((384 >> 6) & 112) | 6;
            RowScope $this$ResumeBanner_u24lambda_u24710 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 266353047, "C1036@48435L794,1061@49394L14,1057@49238L799:ChatMiscViews.kt#6dln9g");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifier$iv$iv3 = RowScope.weight$default($this$ResumeBanner_u24lambda_u24710, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv5 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                int i14 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1692957009, "C1040@48568L197,1046@48778L39,1047@48830L389:ChatMiscViews.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), orange, $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                if (showCrashWarning) {
                    $composer2.startReplaceGroup(-1692663905);
                    ComposerKt.sourceInformation($composer2, "1049@48903L50");
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.chat_resume_crash_warning, $composer2, 0);
                    $composer2.endReplaceGroup();
                    str = strStringResource5;
                } else {
                    $composer2.startReplaceGroup(-1692568859);
                    ComposerKt.sourceInformation($composer2, "1051@48999L44");
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.resume_banner_title, $composer2, 0);
                    $composer2.endReplaceGroup();
                    str = strStringResource6;
                }
                long sp3 = TextUnitKt.getSp(11);
                if (showCrashWarning) {
                    $composer2.startReplaceGroup(499596398);
                    ComposerKt.sourceInformation($composer2, "1054@49157L11");
                    jM12741getSecondaryText0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError();
                } else {
                    $composer2.startReplaceGroup(499597110);
                    ComposerKt.sourceInformation($composer2, "1054@49180L10");
                    jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
                }
                $composer2.endReplaceGroup();
                TextKt.m3225Text4IGK_g(str, (Modifier) null, jM12741getSecondaryText0d7_KjU, sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierM260backgroundbw27NRU$default3 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), orange, null, 2, null);
                $composer2.startReplaceGroup(-1792494184);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
                if (($dirty & 14) != 4) {
                    z = false;
                }
                invalid$iv = z;
                it$iv = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.ResumeBanner$lambda$79$lambda$77$lambda$76(onResume);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                } else {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatMiscViewsKt.ResumeBanner$lambda$79$lambda$77$lambda$76(onResume);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv4 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default3, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3));
                Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv4, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor2;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                int i16 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1691981532, "C1065@49557L202,1071@49772L39,1073@49853L38,1072@49824L203:ChatMiscViews.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, 3504, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.resume_action, $composer2, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200064, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
            int i18 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1692957009, "C1040@48568L197,1046@48778L39,1047@48830L389:ChatMiscViews.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), orange, $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            if (showCrashWarning) {
                $composer2.startReplaceGroup(-1692663905);
                ComposerKt.sourceInformation($composer2, "1049@48903L50");
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.chat_resume_crash_warning, $composer2, 0);
                $composer2.endReplaceGroup();
                str = strStringResource7;
            } else {
                $composer2.startReplaceGroup(-1692568859);
                ComposerKt.sourceInformation($composer2, "1051@48999L44");
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.resume_banner_title, $composer2, 0);
                $composer2.endReplaceGroup();
                str = strStringResource8;
            }
            long sp4 = TextUnitKt.getSp(11);
            if (showCrashWarning) {
                $composer2.startReplaceGroup(499596398);
                ComposerKt.sourceInformation($composer2, "1054@49157L11");
                jM12741getSecondaryText0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError();
            } else {
                $composer2.startReplaceGroup(499597110);
                ComposerKt.sourceInformation($composer2, "1054@49180L10");
                jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
            }
            $composer2.endReplaceGroup();
            TextKt.m3225Text4IGK_g(str, (Modifier) null, jM12741getSecondaryText0d7_KjU, sp4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM260backgroundbw27NRU$default4 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), orange, null, 2, null);
            $composer2.startReplaceGroup(-1792494184);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatMiscViews.kt#9igjgp");
            if (($dirty & 14) != 4) {
                z = false;
            }
            invalid$iv = z;
            it$iv = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatMiscViewsKt.ResumeBanner$lambda$79$lambda$77$lambda$76(onResume);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv = value$iv6;
            } else {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatMiscViewsKt.ResumeBanner$lambda$79$lambda$77$lambda$76(onResume);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv = value$iv7;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default4, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3));
            Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv5, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor2;
                $composer2.createNode(function2);
            } else {
                function2 = constructor2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
            int i110 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1691981532, "C1065@49557L202,1071@49772L39,1073@49853L38,1072@49824L203:ChatMiscViews.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.resume_action, $composer2, 0), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 200064, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatMiscViewsKt.ResumeBanner$lambda$80(onResume, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResumeBanner$lambda$79$lambda$77$lambda$76(Function0 $onResume) {
        $onResume.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SwipeToSendHint-Liby8ZU, reason: not valid java name */
    public static final void m10350SwipeToSendHintLiby8ZU(final float progress, final float armFraction, final long location, final float hoverAbovePx, final float arrowHalfPx, boolean isEnqueue, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean isEnqueue2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-576299897);
        ComposerKt.sourceInformation($composer3, "C(SwipeToSendHint)P(5!1,4:c#ui.geometry.Offset,2)1112@51547L10,1122@52106L7,1131@52480L200,1126@52266L1869:ChatMiscViews.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(progress) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(armFraction) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(location) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(hoverAbovePx) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changed(arrowHalfPx) ? 16384 : 8192;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z = isEnqueue;
        } else if ((196608 & $changed) == 0) {
            z = isEnqueue;
            $dirty |= $composer3.changed(z) ? 131072 : 65536;
        } else {
            z = isEnqueue;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            isEnqueue2 = z;
            $composer2 = $composer3;
        } else {
            isEnqueue2 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-576299897, $dirty2, -1, "com.openminis.app.ui.chat.SwipeToSendHint (ChatMiscViews.kt:1110)");
            }
            if (progress <= 0.0f) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final boolean z2 = isEnqueue2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatMiscViewsKt.SwipeToSendHint_Liby8ZU$lambda$81(progress, armFraction, location, hoverAbovePx, arrowHalfPx, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ChatPalette palette = ChatColorsKt.getChatColors($composer3, 0);
            long chipBg = palette.m12742getSendButton0d7_KjU();
            long chipFg = palette.m12725getBackground0d7_KjU();
            float capsuleStart = RangesKt.coerceAtLeast(armFraction - 0.4f, 0.0f);
            float capsuleSpan = RangesKt.coerceAtLeast(armFraction - capsuleStart, 1.0E-4f);
            final float capsuleAlpha = RangesKt.coerceIn((progress - capsuleStart) / capsuleSpan, 0.0f, 1.0f);
            final float rootAlpha = RangesKt.coerceIn(progress * 1.4f, 0.0f, 1.0f);
            final float scale = (0.18f * progress) + 0.9f;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density = (Density) objConsume;
            int bits$iv$iv$iv = (int) (location >> 32);
            float xDp = density.mo418toDpu2uoSUM(Float.intBitsToFloat(bits$iv$iv$iv) - arrowHalfPx);
            int bits$iv$iv$iv2 = (int) (location & 4294967295L);
            float yDp = density.mo418toDpu2uoSUM((Float.intBitsToFloat(bits$iv$iv$iv2) - hoverAbovePx) - arrowHalfPx);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            Modifier modifierM789offsetVpY3zN4 = OffsetKt.m789offsetVpY3zN4(Modifier.INSTANCE, xDp, yDp);
            $composer3.startReplaceGroup(1930376410);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(rootAlpha) | $composer3.changed(scale);
            Object value$iv = $composer3.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatMiscViewsKt.SwipeToSendHint_Liby8ZU$lambda$85$lambda$84(rootAlpha, scale, (GraphicsLayerScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv$iv = GraphicsLayerModifierKt.graphicsLayer(modifierM789offsetVpY3zN4, (Function1) value$iv);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 934484112, "C1141@52879L398,1162@53685L24,1157@53481L648:ChatMiscViews.kt#6dln9g");
            Modifier modifier$iv = BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(34)), chipBg, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            $composer2 = $composer3;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 53957900, "C1147@53068L199:ChatMiscViews.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(ArrowUpwardKt.getArrowUpward(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), chipFg, $composer3, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifierM837paddingVpY3zN4$default = PaddingKt.m837paddingVpY3zN4$default(BackgroundKt.m259backgroundbw27NRU(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(34)), chipBg, RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7946constructorimpl(14), 0.0f, 2, null);
            $composer3.startReplaceGroup(-1770946103);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatMiscViews.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(capsuleAlpha);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatMiscViewsKt.SwipeToSendHint_Liby8ZU$lambda$90$lambda$88$lambda$87(capsuleAlpha, (GraphicsLayerScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv2 = GraphicsLayerModifierKt.graphicsLayer(modifierM837paddingVpY3zN4$default, (Function1) it$iv);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor3);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 54672388, "C1166@53813L175,1165@53784L335:ChatMiscViews.kt#6dln9g");
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(isEnqueue2 ? R.string.composer_swipe_release_to_queue : R.string.composer_swipe_release_to_send, $composer3, 0), (Modifier) null, chipFg, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final boolean z3 = isEnqueue2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatMiscViewsKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatMiscViewsKt.SwipeToSendHint_Liby8ZU$lambda$91(progress, armFraction, location, hoverAbovePx, arrowHalfPx, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeToSendHint_Liby8ZU$lambda$85$lambda$84(float $rootAlpha, float $scale, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha($rootAlpha);
        graphicsLayer.setScaleX($scale);
        graphicsLayer.setScaleY($scale);
        graphicsLayer.mo5405setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.0f, 0.5f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeToSendHint_Liby8ZU$lambda$90$lambda$88$lambda$87(float $capsuleAlpha, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha($capsuleAlpha);
        return Unit.INSTANCE;
    }
}
