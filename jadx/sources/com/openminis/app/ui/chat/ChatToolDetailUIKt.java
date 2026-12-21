package com.openminis.app.ui.chat;

import android.graphics.Bitmap;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.util.UrlLinkifierKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ChatToolDetailUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0084\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u0001¢\u0006\u0002\u0010\u0011\u001a\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0000\u001a\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0000\u001a\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\u001e\u001a\u00020\u000bH\u0002\u001a\u0016\u0010\u001f\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H\u0002\u001a;\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*H\u0003¢\u0006\u0004\b+\u0010,\u001ac\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020$2\u0006\u00103\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u00104\u001a\u00020$2\u0006\u00105\u001a\u00020*2\u0006\u0010%\u001a\u00020&2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b7\u00108\"\u000e\u0010\u0019\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u00069²\u0006\n\u0010:\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020*X\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010=X\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u0004\u0018\u00010=X\u008a\u0084\u0002²\u0006\n\u0010?\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020*X\u008a\u0084\u0002"}, d2 = {"ToolDetailSheet", "", "toolBlocks", "", "Lcom/openminis/app/ui/chat/AssistantBlock;", "initialIndex", "", "onDismiss", "Lkotlin/Function0;", "onOpenTerminalWithCommand", "Lkotlin/Function1;", "", "onOpenBrowserForUrl", "onOpenAgentTranscript", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "childSessionId", "(Ljava/util/List;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "extractShellCommand", "args", "Lorg/json/JSONObject;", "block", "extractPartialJsonString", "key", "json", "LAZY_TOOL_CHUNK_LINES", "LAZY_TOOL_INITIAL_CHUNKS", "LAZY_TOOL_BATCH_CHUNKS", "LAZY_TOOL_INITIAL_BYTE_CAP", "chunkToolOutput", "text", "initialRevealChunks", "chunks", "LazyRevealToolText", "bodyText", "color", "Landroidx/compose/ui/graphics/Color;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "modifier", "Landroidx/compose/ui/Modifier;", "linkify", "", "LazyRevealToolText-8V94_ZQ", "(Ljava/lang/String;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "EditorCard", ChatSearchUnits.TITLE, "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconTint", "titleColor", "sizeColor", "bodyColor", "isStreaming", "trailingText", "EditorCard-G5tiGz4", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JJJLjava/lang/String;JZLandroidx/compose/foundation/ScrollState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "currentIdx", "copyDone", "savedBitmap", "Landroid/graphics/Bitmap;", "bitmap", "revealed", "nearBottom"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatToolDetailUIKt {
    private static final int LAZY_TOOL_BATCH_CHUNKS = 5;
    private static final int LAZY_TOOL_CHUNK_LINES = 40;
    private static final int LAZY_TOOL_INITIAL_BYTE_CAP = 10240;
    private static final int LAZY_TOOL_INITIAL_CHUNKS = 5;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditorCard_G5tiGz4$lambda$30(String str, ImageVector imageVector, long j, long j2, long j3, String str2, long j4, boolean z, ScrollState scrollState, String str3, int i, int i2, Composer composer, int i3) {
        m10453EditorCardG5tiGz4(str, imageVector, j, j2, j3, str2, j4, z, scrollState, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LazyRevealToolText_8V94_ZQ$lambda$25(String str, long j, ScrollState scrollState, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        m10454LazyRevealToolText8V94_ZQ(str, j, scrollState, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolDetailSheet$lambda$7(List list, int i, Function0 function0, Function1 function1, Function1 function2, Function1 function3, int i2, int i3, Composer composer, int i4) {
        ToolDetailSheet(list, i, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolDetailSheet$lambda$8(List list, int i, Function0 function0, Function1 function1, Function1 function2, Function1 function3, int i2, int i3, Composer composer, int i4) {
        ToolDetailSheet(list, i, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: access$EditorCard-G5tiGz4, reason: not valid java name */
    public static final /* synthetic */ void m10455access$EditorCardG5tiGz4(String title, ImageVector icon, long iconTint, long titleColor, long sizeColor, String bodyText, long bodyColor, boolean isStreaming, ScrollState scrollState, String trailingText, Composer $composer, int $changed, int $default) {
        m10453EditorCardG5tiGz4(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, trailingText, $composer, $changed, $default);
    }

    public static final /* synthetic */ int access$ToolDetailSheet$lambda$5(MutableState $currentIdx$delegate) {
        return ToolDetailSheet$lambda$5($currentIdx$delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolDetailSheet$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolDetailSheet$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void ToolDetailSheet(final List<AssistantBlock> toolBlocks, final int initialIndex, final Function0<Unit> onDismiss, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function4;
        Function1<? super String, Unit> function5;
        Function1<? super String, Unit> function6;
        Function1<? super String, Unit> function7;
        Function1<? super String, Unit> function8;
        Function1<? super String, Unit> function9;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(toolBlocks, "toolBlocks");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(-1672642661);
        ComposerKt.sourceInformation($composer3, "C(ToolDetailSheet)P(5!2,4,3)283@14278L2,284@14326L2,289@14562L59,290@14644L92,303@15213L61975,298@15040L62148:ChatToolDetailUI.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(toolBlocks) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(initialIndex) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            function4 = function1;
        } else if (($changed & 3072) == 0) {
            function4 = function1;
            $dirty |= $composer3.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function1;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            function5 = function2;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function5 = function2;
            $dirty |= $composer3.changedInstance(function5) ? 16384 : 8192;
        } else {
            function5 = function2;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function6 = function3;
        } else if ((196608 & $changed) == 0) {
            function6 = function3;
            $dirty |= $composer3.changedInstance(function6) ? 131072 : 65536;
        } else {
            function6 = function3;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function7 = function4;
            function8 = function5;
            function9 = function6;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(-2020821370);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatToolDetailUI.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatToolDetailUIKt.ToolDetailSheet$lambda$1$lambda$0((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function7 = (Function1) it$iv;
            } else {
                function7 = function4;
            }
            if (i3 != 0) {
                $composer3.startReplaceGroup(-2020819834);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatToolDetailUI.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatToolDetailUIKt.ToolDetailSheet$lambda$3$lambda$2((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer3.endReplaceGroup();
                function8 = (Function1) it$iv2;
            } else {
                function8 = function5;
            }
            function9 = i4 != 0 ? null : function6;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1672642661, $dirty2, -1, "com.openminis.app.ui.chat.ToolDetailSheet (ChatToolDetailUI.kt:288)");
            }
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, 2);
            $composer3.startReplaceGroup(-2020809568);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatToolDetailUI.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(RangesKt.coerceIn(initialIndex, 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(toolBlocks), 0))), null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState currentIdx$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            AssistantBlock block = (AssistantBlock) CollectionsKt.getOrNull(toolBlocks, ToolDetailSheet$lambda$5(currentIdx$delegate));
            if (block == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function1<? super String, Unit> function10 = function7;
                    final Function1<? super String, Unit> function11 = function8;
                    final Function1<? super String, Unit> function12 = function9;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatToolDetailUIKt.ToolDetailSheet$lambda$7(toolBlocks, initialIndex, onDismiss, function10, function11, function12, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
                onDismiss.invoke();
                return;
            }
            boolean isLive = block.getToolStatus() == ToolBlockStatus.RUNNING || block.getToolStatus() == ToolBlockStatus.STREAMING || block.getToolStatus() == ToolBlockStatus.PENDING;
            long toolAccent = ChatToolFormattingKt.toolAccentColor(block.getToolName());
            $composer2 = $composer3;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, new Function2<Composer, Integer, WindowInsets>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt.ToolDetailSheet.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ WindowInsets invoke(Composer composer, Integer num) {
                    return invoke(composer, num.intValue());
                }

                public final WindowInsets invoke(Composer $composer4, int $changed2) {
                    $composer4.startReplaceGroup(-513578158);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-513578158, $changed2, -1, "com.openminis.app.ui.chat.ToolDetailSheet.<anonymous> (ChatToolDetailUI.kt:302)");
                    }
                    WindowInsets windowInsetsWindowInsets$default = WindowInsetsKt.WindowInsets$default(0, 0, 0, 0, 14, null);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    $composer4.endReplaceGroup();
                    return windowInsetsWindowInsets$default;
                }
            }, null, ComposableLambdaKt.rememberComposableLambda(1670838430, true, new AnonymousClass4(block, onDismiss, toolBlocks, function9, function7, function8, isLive, toolAccent, currentIdx$delegate), $composer3, 54), $composer2, (($dirty2 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 384, 2554);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Function1<? super String, Unit> function13 = function7;
            final Function1<? super String, Unit> function14 = function8;
            final Function1<? super String, Unit> function15 = function9;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatToolDetailUIKt.ToolDetailSheet$lambda$8(toolBlocks, initialIndex, onDismiss, function13, function14, function15, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ToolDetailSheet$lambda$5(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ToolDetailSheet$lambda$6(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatToolDetailUIKt$ToolDetailSheet$4, reason: invalid class name */
    /* JADX INFO: compiled from: ChatToolDetailUI.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ AssistantBlock $block;
        final /* synthetic */ MutableState<Integer> $currentIdx$delegate;
        final /* synthetic */ boolean $isLive;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function1<String, Unit> $onOpenAgentTranscript;
        final /* synthetic */ Function1<String, Unit> $onOpenBrowserForUrl;
        final /* synthetic */ Function1<String, Unit> $onOpenTerminalWithCommand;
        final /* synthetic */ long $toolAccent;
        final /* synthetic */ List<AssistantBlock> $toolBlocks;

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatToolDetailUIKt$ToolDetailSheet$4$WhenMappings */
        /* JADX INFO: compiled from: ChatToolDetailUI.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ToolBlockStatus.values().length];
                try {
                    iArr[ToolBlockStatus.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ToolBlockStatus.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ToolBlockStatus.CANCELLED.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ToolBlockStatus.TIMEOUT.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(AssistantBlock assistantBlock, Function0<Unit> function0, List<AssistantBlock> list, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, boolean z, long j, MutableState<Integer> mutableState) {
            this.$block = assistantBlock;
            this.$onDismiss = function0;
            this.$toolBlocks = list;
            this.$onOpenAgentTranscript = function1;
            this.$onOpenTerminalWithCommand = function2;
            this.$onOpenBrowserForUrl = function3;
            this.$isLive = z;
            this.$toolAccent = j;
            this.$currentIdx$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 141861. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        public final void invoke(androidx.compose.foundation.layout.ColumnScope r187, androidx.compose.runtime.Composer r188, int r189) {
            /*
                Method dump skipped, instruction units count: 14186
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatToolDetailUIKt.AnonymousClass4.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$71$lambda$19$lambda$1$lambda$0(Function0 $onDismiss) {
            $onDismiss.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$71$lambda$19$lambda$4(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$71$lambda$19$lambda$5(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$71$lambda$19$lambda$16$lambda$15(boolean $isAgentTool, String $agentChildId, Function1 $onOpenAgentTranscript, boolean $isShellTool, JSONObject $toolArgsForAction, AssistantBlock $block, Function0 $onDismiss, Function1 $onOpenTerminalWithCommand, boolean $hasBrowserUrl, String $browserActionUrl, Function1 $onOpenBrowserForUrl, ClipboardManager $clipboardManager, MutableState $copyDone$delegate) {
            if ($isAgentTool) {
                if ($agentChildId != null && $onOpenAgentTranscript != null) {
                    $onOpenAgentTranscript.invoke($agentChildId);
                }
            } else if ($isShellTool) {
                String command = ChatToolDetailUIKt.extractShellCommand($toolArgsForAction, $block);
                if (!StringsKt.isBlank(command) && !Intrinsics.areEqual(command, "Shell command")) {
                    AppLogger.INSTANCE.info("ChatScreen", "opening terminal with prefill: " + StringsKt.take(command, 120));
                    $onDismiss.invoke();
                    $onOpenTerminalWithCommand.invoke(command);
                }
            } else if ($hasBrowserUrl) {
                AppLogger.INSTANCE.info("ChatScreen", "browser_use action → open in session pool: " + StringsKt.take($browserActionUrl, 160));
                $onOpenBrowserForUrl.invoke($browserActionUrl);
            } else {
                if ($block.getContent().length() > 0) {
                    $clipboardManager.setText(new AnnotatedString($block.getContent(), null, 2, null));
                    invoke$lambda$71$lambda$19$lambda$5($copyDone$delegate, true);
                }
            }
            return Unit.INSTANCE;
        }

        private static final Bitmap invoke$lambda$71$lambda$57$lambda$39(State<Bitmap> state) {
            Object thisObj$iv = state.getValue();
            return (Bitmap) thisObj$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$71$lambda$57$lambda$47$lambda$42$lambda$41$lambda$40(ClipboardManager $clipboardManager, String $resolvedUrl) {
            $clipboardManager.setText(new AnnotatedString($resolvedUrl, null, 2, null));
            return Unit.INSTANCE;
        }

        private static final Bitmap invoke$lambda$71$lambda$57$lambda$52(State<Bitmap> state) {
            Object thisObj$iv = state.getValue();
            return (Bitmap) thisObj$iv;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$71$lambda$70$lambda$69$lambda$65$lambda$64(MutableState $currentIdx$delegate) {
            if (ChatToolDetailUIKt.ToolDetailSheet$lambda$5($currentIdx$delegate) > 0) {
                ChatToolDetailUIKt.ToolDetailSheet$lambda$6($currentIdx$delegate, ChatToolDetailUIKt.ToolDetailSheet$lambda$5($currentIdx$delegate) - 1);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67(List $toolBlocks, MutableState $currentIdx$delegate) {
            if (ChatToolDetailUIKt.ToolDetailSheet$lambda$5($currentIdx$delegate) < CollectionsKt.getLastIndex($toolBlocks)) {
                ChatToolDetailUIKt.ToolDetailSheet$lambda$6($currentIdx$delegate, ChatToolDetailUIKt.ToolDetailSheet$lambda$5($currentIdx$delegate) + 1);
            }
            return Unit.INSTANCE;
        }
    }

    public static final String extractShellCommand(JSONObject args, AssistantBlock block) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(block, "block");
        String fromArgs = args.optString(DshToolRegistry.COMMAND_TOOL, "");
        Intrinsics.checkNotNull(fromArgs);
        boolean z = true;
        if (fromArgs.length() > 0) {
            return fromArgs;
        }
        String partial = extractPartialJsonString(DshToolRegistry.COMMAND_TOOL, block.getToolArgs());
        String str = partial;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (!z) {
            return partial;
        }
        if (StringsKt.startsWith$default(block.getContent(), "$ ", false, 2, (Object) null)) {
            String str2 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(block.getContent()));
            String firstLine = str2 != null ? str2 : "";
            return firstLine.length() > 2 ? StringsKt.drop(firstLine, 2) : "Shell command";
        }
        return "Shell command";
    }

    public static final String extractPartialJsonString(String key, String json) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.length() == 0) {
            return null;
        }
        List<String> patterns = CollectionsKt.listOf((Object[]) new String[]{"\"" + key + "\": \"", "\"" + key + "\":\""});
        for (String p : patterns) {
            int at = StringsKt.indexOf$default((CharSequence) json, p, 0, false, 6, (Object) null);
            if (at >= 0) {
                String after = json.substring(p.length() + at);
                Intrinsics.checkNotNullExpressionValue(after, "substring(...)");
                int n = after.length();
                int i = 0;
                while (i < n) {
                    char c = after.charAt(i);
                    if (c == '\\') {
                        i += 2;
                    } else {
                        if (c == '\"') {
                            String strSubstring = after.substring(0, i);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strSubstring, "\\n", StringUtils.LF, false, 4, (Object) null), "\\t", "\t", false, 4, (Object) null), "\\\"", "\"", false, 4, (Object) null), "\\/", "/", false, 4, (Object) null), "\\\\", "\\", false, 4, (Object) null);
                        }
                        i++;
                    }
                }
                return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(after, "\\n", StringUtils.LF, false, 4, (Object) null), "\\t", "\t", false, 4, (Object) null), "\\\"", "\"", false, 4, (Object) null), "\\/", "/", false, 4, (Object) null), "\\\\", "\\", false, 4, (Object) null);
            }
        }
        return null;
    }

    private static final List<String> chunkToolOutput(String text) {
        if (text.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List lines = StringsKt.split$default((CharSequence) text, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
        ArrayList out = new ArrayList((lines.size() / 40) + 1);
        int i = 0;
        while (i < lines.size()) {
            int end = Math.min(i + 40, lines.size());
            out.add(CollectionsKt.joinToString$default(lines.subList(i, end), StringUtils.LF, null, null, 0, null, null, 62, null));
            i = end;
        }
        return out;
    }

    private static final int initialRevealChunks(List<String> list) {
        if (list.isEmpty()) {
            return 0;
        }
        int count = 0;
        int bytes = 0;
        for (String chunk : CollectionsKt.take(list, 5)) {
            byte[] bytes2 = chunk.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            bytes += bytes2.length;
            count++;
            if (bytes >= 10240) {
                break;
            }
        }
        return RangesKt.coerceAtLeast(count, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: LazyRevealToolText-8V94_ZQ, reason: not valid java name */
    public static final void m10454LazyRevealToolText8V94_ZQ(final String bodyText, final long color, final ScrollState scrollState, Modifier modifier, boolean linkify, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean z;
        Modifier modifier3;
        boolean linkify2;
        ChatToolDetailUIKt$LazyRevealToolText$1$1 value$iv;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-192508174);
        ComposerKt.sourceInformation($composer2, "C(LazyRevealToolText)P(!1,1:c#ui.graphics.Color,4,3)1482@83909L48,1485@84124L66,1487@84239L121,1490@84409L7,1491@84437L244,1500@84939L172,1506@85160L142,1506@85116L186,1512@85308L1577:ChatToolDetailUI.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(bodyText) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(scrollState) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            z = linkify;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            z = linkify;
            $dirty |= $composer2.changed(z) ? 16384 : 8192;
        } else {
            z = linkify;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            linkify2 = z;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            linkify2 = i3 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-192508174, $dirty2, -1, "com.openminis.app.ui.chat.LazyRevealToolText (ChatToolDetailUI.kt:1481)");
            }
            $composer2.startReplaceGroup(-605219192);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatToolDetailUI.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = chunkToolOutput(bodyText);
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            List chunks = (List) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-605212294);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatToolDetailUI.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(initialRevealChunks(chunks)), null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            final MutableState revealed$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            final int total = chunks.size();
            int iLazyRevealToolText_8V94_ZQ$lambda$11 = LazyRevealToolText_8V94_ZQ$lambda$11(revealed$delegate);
            $composer2.startReplaceGroup(-605208559);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatToolDetailUI.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(iLazyRevealToolText_8V94_ZQ$lambda$11) | (($dirty2 & 14) == 4);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                int iLazyRevealToolText_8V94_ZQ$lambda$12 = LazyRevealToolText_8V94_ZQ$lambda$11(revealed$delegate);
                int $i$f$cache = RangesKt.coerceAtLeast(total, 1);
                Object value$iv4 = CollectionsKt.joinToString$default(CollectionsKt.take(chunks, RangesKt.coerceIn(iLazyRevealToolText_8V94_ZQ$lambda$12, 1, $i$f$cache)), StringUtils.LF, null, null, 0, null, null, 62, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            String shownText = (String) it$iv3;
            $composer2.endReplaceGroup();
            ProvidableCompositionLocal<Function1<String, Unit>> localMarkdownUrlClickHandler = StreamingMarkdownTextKt.getLocalMarkdownUrlClickHandler();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localMarkdownUrlClickHandler);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Function1 urlClick = (Function1) objConsume;
            $composer2.startReplaceGroup(-605202100);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatToolDetailUI.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(shownText) | $composer2.changed(urlClick) | ((57344 & $dirty2) == 16384);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (!linkify2 || urlClick == null) ? new AnnotatedString(shownText, null, 2, null) : UrlLinkifierKt.m12776linkifyUrlsmxwnekA$default(shownText, urlClick, 0L, 4, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            AnnotatedString displayed = (AnnotatedString) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-605186108);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatToolDetailUI.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ChatToolDetailUIKt.LazyRevealToolText_8V94_ZQ$lambda$16$lambda$15(scrollState));
                    }
                });
                $composer2.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            State nearBottom$delegate = (State) it$iv5;
            $composer2.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(LazyRevealToolText_8V94_ZQ$lambda$17(nearBottom$delegate));
            Integer numValueOf = Integer.valueOf(LazyRevealToolText_8V94_ZQ$lambda$11(revealed$delegate));
            Integer numValueOf2 = Integer.valueOf(total);
            $composer2.startReplaceGroup(-605179066);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatToolDetailUI.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changed(revealed$delegate) | $composer2.changed(total);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv = new ChatToolDetailUIKt$LazyRevealToolText$1$1(total, nearBottom$delegate, revealed$delegate, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv6;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, numValueOf, numValueOf2, (Function2) value$iv, $composer2, 0);
            int $changed$iv = ($dirty2 >> 9) & 14;
            Modifier modifier$iv = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 910655631, "C1513@85346L229:ChatToolDetailUI.kt#6dln9g");
            TextKt.m3226TextIbK3jfQ(displayed, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), color, TextUnitKt.getSp(13), null, null, FontFamily.INSTANCE.getMonospace(), 0L, null, null, TextUnitKt.getSp(18), 0, false, 0, 0, null, null, null, $composer2, (($dirty2 << 3) & 896) | 3120, 6, 261040);
            $composer2.startReplaceGroup(29383366);
            ComposerKt.sourceInformation($composer2, "1525@85843L41,1526@85897L972");
            if (LazyRevealToolText_8V94_ZQ$lambda$11(revealed$delegate) < total) {
                int remainingChunks = total - LazyRevealToolText_8V94_ZQ$lambda$11(revealed$delegate);
                int nextLines = Math.min(5, remainingChunks) * 40;
                int remainingLines = remainingChunks * 40;
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer2, 6);
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m695spacedByD5KLDUw(Dp.m7946constructorimpl(20), Alignment.INSTANCE.getCenterHorizontally());
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv2 = (438 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor2;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i7 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 8768619, "C1536@86408L114,1531@86149L392,1545@86816L20,1540@86558L297:ChatToolDetailUI.kt#6dln9g");
                String str = "Load more (" + nextLines + " lines)";
                long sp = TextUnitKt.getSp(13);
                FontWeight medium = FontWeight.INSTANCE.getMedium();
                long jM5201copywmQWz5c = Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f);
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer2.startReplaceGroup(1524311208);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatToolDetailUI.kt#9igjgp");
                boolean invalid$iv6 = $composer2.changed(revealed$delegate) | $composer2.changed(total);
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv6 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatToolDetailUIKt.LazyRevealToolText_8V94_ZQ$lambda$24$lambda$23$lambda$20$lambda$19(total, revealed$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv7 = value$iv7;
                }
                $composer2.endReplaceGroup();
                TextKt.m3225Text4IGK_g(str, ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv7), jM5201copywmQWz5c, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131024);
                String str2 = "Load all (~" + remainingLines + ")";
                long sp2 = TextUnitKt.getSp(13);
                FontWeight medium2 = FontWeight.INSTANCE.getMedium();
                long jM5201copywmQWz5c2 = Color.m5201copywmQWz5c(color, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color) : 0.0f);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                $composer2.startReplaceGroup(1524324170);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatToolDetailUI.kt#9igjgp");
                boolean invalid$iv7 = $composer2.changed(revealed$delegate) | $composer2.changed(total);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv7 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatToolDetailUIKt.LazyRevealToolText_8V94_ZQ$lambda$24$lambda$23$lambda$22$lambda$21(total, revealed$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                }
                $composer2.endReplaceGroup();
                TextKt.m3225Text4IGK_g(str2, ClickableKt.m300clickableoSLSa3U(companion2, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv8), jM5201copywmQWz5c2, sp2, (FontStyle) null, medium2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131024);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            }
            $composer2.endReplaceGroup();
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
            final Modifier modifier4 = modifier3;
            final boolean z2 = linkify2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatToolDetailUIKt.LazyRevealToolText_8V94_ZQ$lambda$25(bodyText, color, scrollState, modifier4, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int LazyRevealToolText_8V94_ZQ$lambda$11(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LazyRevealToolText_8V94_ZQ$lambda$12(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LazyRevealToolText_8V94_ZQ$lambda$17(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LazyRevealToolText_8V94_ZQ$lambda$16$lambda$15(ScrollState $scrollState) {
        int max = $scrollState.getMaxValue();
        return max > 0 && max != Integer.MAX_VALUE && $scrollState.getValue() >= max + (-600);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LazyRevealToolText_8V94_ZQ$lambda$24$lambda$23$lambda$20$lambda$19(int $total, MutableState $revealed$delegate) {
        LazyRevealToolText_8V94_ZQ$lambda$12($revealed$delegate, RangesKt.coerceAtMost(LazyRevealToolText_8V94_ZQ$lambda$11($revealed$delegate) + 5, $total));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LazyRevealToolText_8V94_ZQ$lambda$24$lambda$23$lambda$22$lambda$21(int $total, MutableState $revealed$delegate) {
        LazyRevealToolText_8V94_ZQ$lambda$12($revealed$delegate, $total);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x011f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0123  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0133  */
    /* JADX WARN: Code duplicated, block: B:110:0x013f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0153  */
    /* JADX WARN: Code duplicated, block: B:118:0x015b  */
    /* JADX WARN: Code duplicated, block: B:121:0x017c  */
    /* JADX WARN: Code duplicated, block: B:122:0x017e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:125:0x0185  */
    /* JADX WARN: Code duplicated, block: B:127:0x0189  */
    /* JADX WARN: Code duplicated, block: B:128:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:131:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:135:0x01df  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:147:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:150:0x0302  */
    /* JADX WARN: Code duplicated, block: B:154:0x0318 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x0428  */
    /* JADX WARN: Code duplicated, block: B:161:0x0434  */
    /* JADX WARN: Code duplicated, block: B:162:0x043a  */
    /* JADX WARN: Code duplicated, block: B:165:0x046b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0481 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x0582  */
    /* JADX WARN: Code duplicated, block: B:176:0x058e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0594  */
    /* JADX WARN: Code duplicated, block: B:180:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:184:0x05dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:190:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:191:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:194:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:195:0x070e  */
    /* JADX WARN: Code duplicated, block: B:199:0x0773  */
    /* JADX WARN: Code duplicated, block: B:200:0x0775  */
    /* JADX WARN: Code duplicated, block: B:202:0x0778  */
    /* JADX WARN: Code duplicated, block: B:203:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:205:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:207:0x083d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0849  */
    /* JADX WARN: Code duplicated, block: B:211:0x084f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0880  */
    /* JADX WARN: Code duplicated, block: B:218:0x0896 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x0931  */
    /* JADX WARN: Code duplicated, block: B:224:0x0966  */
    /* JADX WARN: Code duplicated, block: B:227:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:230:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:231:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:91:0x0103  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x011a  */
    /* JADX INFO: renamed from: EditorCard-G5tiGz4, reason: not valid java name */
    public static final void m10453EditorCardG5tiGz4(final String title, final ImageVector icon, final long iconTint, final long titleColor, final long sizeColor, final String bodyText, final long bodyColor, final boolean isStreaming, final ScrollState scrollState, String trailingText, Composer $composer, final int $changed, final int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String trailingText2;
        int i7;
        int bytes;
        boolean z;
        String str;
        String sizeLabel;
        boolean isDark;
        long j;
        long j2;
        long j3;
        int $dirty;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String trailingText3;
        Composer $composer2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        boolean z2;
        int compositeKeyHash$iv$iv4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        StringBuilder sb;
        StringBuilder sbAppend;
        String str2;
        long jM5201copywmQWz5c;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer3 = $composer.startRestartGroup(-1636191807);
        ComposerKt.sourceInformation($composer3, "C(EditorCard)P(7,2,3:c#ui.graphics.Color,8:c#ui.graphics.Color,6:c#ui.graphics.Color,1,0:c#ui.graphics.Color)1582@88229L10,1587@88468L4120:ChatToolDetailUI.kt#6dln9g");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(icon) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(iconTint) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(titleColor) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty2 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer3.changed(sizeColor) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if ((196608 & $changed) == 0) {
                i2 = $composer3.changed(bodyText) ? 131072 : 65536;
            }
            if ((i & 64) != 0) {
                if ((1572864 & $changed) == 0) {
                    if ($composer3.changed(bodyColor)) {
                        i3 = 1048576;
                    } else {
                        i3 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if ((12582912 & $changed) == 0) {
                        if ($composer3.changed(isStreaming)) {
                            i4 = 8388608;
                        } else {
                            i4 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if ((100663296 & $changed) == 0) {
                            if ($composer3.changed(scrollState)) {
                                i5 = 67108864;
                            } else {
                                i5 = 33554432;
                            }
                        }
                        i6 = i & 512;
                        if (i6 != 0) {
                            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                            trailingText2 = trailingText;
                        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                            trailingText2 = trailingText;
                            if ($composer3.changed(trailingText2)) {
                                i7 = 536870912;
                            } else {
                                i7 = 268435456;
                            }
                            $dirty2 |= i7;
                        } else {
                            trailingText2 = trailingText;
                        }
                        if (($dirty2 & 306783379) == 306783378 || !$composer3.getSkipping()) {
                            if (i6 != 0) {
                                trailingText2 = null;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                            }
                            byte[] bytes2 = bodyText.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                            bytes = bytes2.length;
                            if (bodyText.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                str = null;
                            } else if (bytes >= 1024) {
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            } else {
                                str = bytes + " B";
                            }
                            sizeLabel = str;
                            isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                            if (isDark) {
                                j = 4279900698L;
                            } else {
                                j = 4293980400L;
                            }
                            long cardBg = ColorKt.Color(j);
                            if (isDark) {
                                j2 = 4280361249L;
                            } else {
                                j2 = 4293651435L;
                            }
                            long headerBg = ColorKt.Color(j2);
                            if (isDark) {
                                j3 = 4282400832L;
                            } else {
                                j3 = 4291940817L;
                            }
                            long cardBorder = ColorKt.Color(j3);
                            $dirty = $dirty2;
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                            trailingText3 = trailingText2;
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i8 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i9 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                            $composer2 = $composer3;
                            Modifier modifier$iv2 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            int i11 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv3 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function2 = constructor3;
                                $composer3.createNode(function2);
                            } else {
                                function2 = constructor3;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i12 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i13 = ((432 >> 6) & 112) | 6;
                            RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2426 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2426, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                            $composer3.startReplaceGroup(1176952258);
                            ComposerKt.sourceInformation($composer3, "1620@89771L279");
                            if (sizeLabel != null) {
                                if (isStreaming) {
                                    sb = new StringBuilder();
                                    sbAppend = sb.append("(").append(sizeLabel);
                                    str2 = " received)";
                                } else {
                                    sb = new StringBuilder();
                                    sbAppend = sb.append("(").append(sizeLabel);
                                    str2 = ")";
                                }
                                String string = sbAppend.append(str2).toString();
                                long sp = TextUnitKt.getSp(11);
                                if (isStreaming) {
                                    long jM9419getWarn0d7_KjU = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                    jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU) : 0.0f);
                                } else {
                                    jM5201copywmQWz5c = sizeColor;
                                }
                                TextKt.m3225Text4IGK_g(string, (Modifier) null, jM5201copywmQWz5c, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder, $composer3, 48, 1);
                            if (bodyText.length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                $composer3.startReplaceGroup(-673684981);
                                ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                        invoke(composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer4, int $changed2) {
                                        ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                            }
                                            ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer4.skipToGroupEnd();
                                    }
                                }, $composer3, 54), $composer3, 48, 1);
                                $composer3.endReplaceGroup();
                            } else if (isStreaming) {
                                $composer3.startReplaceGroup(-672161734);
                                ComposerKt.sourceInformation($composer3, "1656@91800L443");
                                Modifier modifier$iv$iv2 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                int $changed$iv$iv4 = (54 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    function3 = constructor4;
                                    $composer3.createNode(function3);
                                } else {
                                    function3 = constructor4;
                                    $composer3.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                int i14 = ($changed$iv$iv$iv4 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i15 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                                int $this$dp$iv = $dirty >> 3;
                                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv & 112) | 390, 24);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endReplaceGroup();
                            } else {
                                $composer3.startReplaceGroup(-671705259);
                                $composer3.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.startReplaceGroup(-1621571360);
                            ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                            if (trailingText3 != null) {
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                                TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            $composer3.skipToGroupEnd();
                            $composer2 = $composer3;
                            trailingText3 = trailingText2;
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final String str3 = trailingText3;
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i5 = 100663296;
                    $dirty2 |= i5;
                    i6 = i & 512;
                    if (i6 != 0) {
                        $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                        trailingText2 = trailingText;
                    } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        trailingText2 = trailingText;
                        if ($composer3.changed(trailingText2)) {
                            i7 = 536870912;
                        } else {
                            i7 = 268435456;
                        }
                        $dirty2 |= i7;
                    } else {
                        trailingText2 = trailingText;
                    }
                    if (($dirty2 & 306783379) == 306783378) {
                        if (i6 != 0) {
                            trailingText2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                        }
                        byte[] bytes3 = bodyText.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                        bytes = bytes3.length;
                        if (bodyText.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = null;
                        } else if (bytes >= 1024) {
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = bytes + " B";
                        }
                        sizeLabel = str;
                        isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                        if (isDark) {
                            j = 4279900698L;
                        } else {
                            j = 4293980400L;
                        }
                        long cardBg2 = ColorKt.Color(j);
                        if (isDark) {
                            j2 = 4280361249L;
                        } else {
                            j2 = 4293651435L;
                        }
                        long headerBg2 = ColorKt.Color(j2);
                        if (isDark) {
                            j3 = 4282400832L;
                        } else {
                            j3 = 4291940817L;
                        }
                        long cardBorder2 = ColorKt.Color(j3);
                        $dirty = $dirty2;
                        Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        trailingText3 = trailingText2;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i16 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        int i17 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                        $composer2 = $composer3;
                        Modifier modifier$iv4 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg2, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder2, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv6 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i18 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                        int i19 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                        Modifier modifier$iv$iv3 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg2, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv7 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i110 = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i111 = ((432 >> 6) & 112) | 6;
                        RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2427, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                        $composer3.startReplaceGroup(1176952258);
                        ComposerKt.sourceInformation($composer3, "1620@89771L279");
                        if (sizeLabel != null) {
                            if (isStreaming) {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = " received)";
                            } else {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = ")";
                            }
                            String string2 = sbAppend.append(str2).toString();
                            long sp2 = TextUnitKt.getSp(11);
                            if (isStreaming) {
                                long jM9419getWarn0d7_KjU2 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU2) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU2) : 0.0f);
                            } else {
                                jM5201copywmQWz5c = sizeColor;
                            }
                            TextKt.m3225Text4IGK_g(string2, (Modifier) null, jM5201copywmQWz5c, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder2, $composer3, 48, 1);
                        if (bodyText.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3.startReplaceGroup(-673684981);
                            ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                        }
                                        ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48, 1);
                            $composer3.endReplaceGroup();
                        } else if (isStreaming) {
                            $composer3.startReplaceGroup(-672161734);
                            ComposerKt.sourceInformation($composer3, "1656@91800L443");
                            Modifier modifier$iv$iv4 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                            int $changed$iv$iv8 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv4);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor4;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash8);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                            int i112 = ($changed$iv$iv$iv8 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            int i113 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                            int $this$dp$iv2 = $dirty >> 3;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv2 & 112) | 390, 24);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-671705259);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1621571360);
                        ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                        if (trailingText3 != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        if (i6 != 0) {
                            trailingText2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                        }
                        byte[] bytes4 = bodyText.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                        bytes = bytes4.length;
                        if (bodyText.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = null;
                        } else if (bytes >= 1024) {
                            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = bytes + " B";
                        }
                        sizeLabel = str;
                        isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                        if (isDark) {
                            j = 4279900698L;
                        } else {
                            j = 4293980400L;
                        }
                        long cardBg3 = ColorKt.Color(j);
                        if (isDark) {
                            j2 = 4280361249L;
                        } else {
                            j2 = 4293651435L;
                        }
                        long headerBg3 = ColorKt.Color(j2);
                        if (isDark) {
                            j3 = 4282400832L;
                        } else {
                            j3 = 4291940817L;
                        }
                        long cardBorder3 = ColorKt.Color(j3);
                        $dirty = $dirty2;
                        Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv9 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        trailingText3 = trailingText2;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                        int i114 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        int i115 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                        $composer2 = $composer3;
                        Modifier modifier$iv6 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg3, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder3, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv10 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                        int i116 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                        int i117 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                        Modifier modifier$iv$iv5 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg3, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_6, centerVertically3, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv11 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv5);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                        int i118 = ($changed$iv$iv$iv11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i119 = ((432 >> 6) & 112) | 6;
                        RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2428 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2428, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                        $composer3.startReplaceGroup(1176952258);
                        ComposerKt.sourceInformation($composer3, "1620@89771L279");
                        if (sizeLabel != null) {
                            if (isStreaming) {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = " received)";
                            } else {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = ")";
                            }
                            String string3 = sbAppend.append(str2).toString();
                            long sp3 = TextUnitKt.getSp(11);
                            if (isStreaming) {
                                long jM9419getWarn0d7_KjU3 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU3) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU3) : 0.0f);
                            } else {
                                jM5201copywmQWz5c = sizeColor;
                            }
                            TextKt.m3225Text4IGK_g(string3, (Modifier) null, jM5201copywmQWz5c, sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder3, $composer3, 48, 1);
                        if (bodyText.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3.startReplaceGroup(-673684981);
                            ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                        }
                                        ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48, 1);
                            $composer3.endReplaceGroup();
                        } else if (isStreaming) {
                            $composer3.startReplaceGroup(-672161734);
                            ComposerKt.sourceInformation($composer3, "1656@91800L443");
                            Modifier modifier$iv$iv6 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                            int $changed$iv$iv12 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv6);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor4;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash12);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                            int i1110 = ($changed$iv$iv$iv12 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            int i1111 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                            int $this$dp$iv3 = $dirty >> 3;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv3 & 112) | 390, 24);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-671705259);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1621571360);
                        ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                        if (trailingText3 != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                        }
                        $composer3.endReplaceGroup();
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
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str4 = trailingText3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 = 12582912;
                $dirty2 |= i4;
                if ((i & 256) != 0) {
                    if ((100663296 & $changed) == 0) {
                        if ($composer3.changed(scrollState)) {
                            i5 = 67108864;
                        } else {
                            i5 = 33554432;
                        }
                    }
                    i6 = i & 512;
                    if (i6 != 0) {
                        $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                        trailingText2 = trailingText;
                    } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        trailingText2 = trailingText;
                        if ($composer3.changed(trailingText2)) {
                            i7 = 536870912;
                        } else {
                            i7 = 268435456;
                        }
                        $dirty2 |= i7;
                    } else {
                        trailingText2 = trailingText;
                    }
                    if (($dirty2 & 306783379) == 306783378) {
                        if (i6 != 0) {
                            trailingText2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                        }
                        byte[] bytes5 = bodyText.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                        bytes = bytes5.length;
                        if (bodyText.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = null;
                        } else if (bytes >= 1024) {
                            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = bytes + " B";
                        }
                        sizeLabel = str;
                        isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                        if (isDark) {
                            j = 4279900698L;
                        } else {
                            j = 4293980400L;
                        }
                        long cardBg4 = ColorKt.Color(j);
                        if (isDark) {
                            j2 = 4280361249L;
                        } else {
                            j2 = 4293651435L;
                        }
                        long headerBg4 = ColorKt.Color(j2);
                        if (isDark) {
                            j3 = 4282400832L;
                        } else {
                            j3 = 4291940817L;
                        }
                        long cardBorder4 = ColorKt.Color(j3);
                        $dirty = $dirty2;
                        Modifier modifier$iv7 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv7 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv13 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        trailingText3 = trailingText2;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash13);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1112 = ($changed$iv$iv$iv13 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                        int i1113 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                        $composer2 = $composer3;
                        Modifier modifier$iv8 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg4, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder4, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv8 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv14 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash14);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1114 = ($changed$iv$iv$iv14 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                        int i1115 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                        Modifier modifier$iv$iv7 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg4, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_7 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_7, centerVertically4, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv15 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv7);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1116 = ($changed$iv$iv$iv15 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i1117 = ((432 >> 6) & 112) | 6;
                        RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2429 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2429, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                        $composer3.startReplaceGroup(1176952258);
                        ComposerKt.sourceInformation($composer3, "1620@89771L279");
                        if (sizeLabel != null) {
                            if (isStreaming) {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = " received)";
                            } else {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = ")";
                            }
                            String string4 = sbAppend.append(str2).toString();
                            long sp4 = TextUnitKt.getSp(11);
                            if (isStreaming) {
                                long jM9419getWarn0d7_KjU4 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU4) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU4) : 0.0f);
                            } else {
                                jM5201copywmQWz5c = sizeColor;
                            }
                            TextKt.m3225Text4IGK_g(string4, (Modifier) null, jM5201copywmQWz5c, sp4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder4, $composer3, 48, 1);
                        if (bodyText.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3.startReplaceGroup(-673684981);
                            ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                        }
                                        ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48, 1);
                            $composer3.endReplaceGroup();
                        } else if (isStreaming) {
                            $composer3.startReplaceGroup(-672161734);
                            ComposerKt.sourceInformation($composer3, "1656@91800L443");
                            Modifier modifier$iv$iv8 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                            Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                            int $changed$iv$iv16 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv16 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv8);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor4;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash16);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                            int i1118 = ($changed$iv$iv$iv16 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                            int i1119 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                            int $this$dp$iv4 = $dirty >> 3;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv4 & 112) | 390, 24);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-671705259);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1621571360);
                        ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                        if (trailingText3 != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        if (i6 != 0) {
                            trailingText2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                        }
                        byte[] bytes6 = bodyText.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                        bytes = bytes6.length;
                        if (bodyText.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = null;
                        } else if (bytes >= 1024) {
                            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = bytes + " B";
                        }
                        sizeLabel = str;
                        isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                        if (isDark) {
                            j = 4279900698L;
                        } else {
                            j = 4293980400L;
                        }
                        long cardBg5 = ColorKt.Color(j);
                        if (isDark) {
                            j2 = 4280361249L;
                        } else {
                            j2 = 4293651435L;
                        }
                        long headerBg5 = ColorKt.Color(j2);
                        if (isDark) {
                            j3 = 4282400832L;
                        } else {
                            j3 = 4291940817L;
                        }
                        long cardBorder5 = ColorKt.Color(j3);
                        $dirty = $dirty2;
                        Modifier modifier$iv9 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv9 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv17 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv17 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        trailingText3 = trailingText2;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash17);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv17, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11110 = ($changed$iv$iv$iv17 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                        int i11111 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                        $composer2 = $composer3;
                        Modifier modifier$iv10 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg5, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder5, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv10 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv18 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv18 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash18);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv18, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11112 = ($changed$iv$iv$iv18 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                        int i11113 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                        Modifier modifier$iv$iv9 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg5, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                        Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_8 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_8, centerVertically5, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv19 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv19 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv9);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash19);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv19, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11114 = ($changed$iv$iv$iv19 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i11115 = ((432 >> 6) & 112) | 6;
                        RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24210 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24210, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                        $composer3.startReplaceGroup(1176952258);
                        ComposerKt.sourceInformation($composer3, "1620@89771L279");
                        if (sizeLabel != null) {
                            if (isStreaming) {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = " received)";
                            } else {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = ")";
                            }
                            String string5 = sbAppend.append(str2).toString();
                            long sp5 = TextUnitKt.getSp(11);
                            if (isStreaming) {
                                long jM9419getWarn0d7_KjU5 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU5) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU5) : 0.0f);
                            } else {
                                jM5201copywmQWz5c = sizeColor;
                            }
                            TextKt.m3225Text4IGK_g(string5, (Modifier) null, jM5201copywmQWz5c, sp5, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder5, $composer3, 48, 1);
                        if (bodyText.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3.startReplaceGroup(-673684981);
                            ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                        }
                                        ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48, 1);
                            $composer3.endReplaceGroup();
                        } else if (isStreaming) {
                            $composer3.startReplaceGroup(-672161734);
                            ComposerKt.sourceInformation($composer3, "1656@91800L443");
                            Modifier modifier$iv$iv10 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                            Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                            int $changed$iv$iv110 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv110 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv10);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor4;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash110);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv110, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11116 = ($changed$iv$iv$iv110 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                            int i11117 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                            int $this$dp$iv5 = $dirty >> 3;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv5 & 112) | 390, 24);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-671705259);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1621571360);
                        ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                        if (trailingText3 != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                        }
                        $composer3.endReplaceGroup();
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
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str5 = trailingText3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 = 100663296;
                $dirty2 |= i5;
                i6 = i & 512;
                if (i6 != 0) {
                    $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                    trailingText2 = trailingText;
                } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    trailingText2 = trailingText;
                    if ($composer3.changed(trailingText2)) {
                        i7 = 536870912;
                    } else {
                        i7 = 268435456;
                    }
                    $dirty2 |= i7;
                } else {
                    trailingText2 = trailingText;
                }
                if (($dirty2 & 306783379) == 306783378) {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes7 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes7, "getBytes(...)");
                    bytes = bytes7.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg6 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg6 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder6 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv11 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv11 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv111 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash111);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11118 = ($changed$iv$iv$iv111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                    int i11119 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv12 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg6, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder6, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv12 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv112 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111110 = ($changed$iv$iv$iv112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                    int i111111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv11 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg6, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_9 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_9, centerVertically6, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv113 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv113 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111112 = ($changed$iv$iv$iv113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i111113 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24211 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24211, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string6 = sbAppend.append(str2).toString();
                        long sp6 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU6 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU6) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU6) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string6, (Modifier) null, jM5201copywmQWz5c, sp6, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder6, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv12 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                        int $changed$iv$iv114 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv114 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv12);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash114);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv114, ComposeUiNode.INSTANCE.getSetModifier());
                        int i111114 = ($changed$iv$iv$iv114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                        int i111115 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv6 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv6 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes8 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes8, "getBytes(...)");
                    bytes = bytes8.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg7 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg7 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder7 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv13 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv13 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv115 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv115 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv115 = (($changed$iv$iv115 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash115);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111116 = ($changed$iv$iv$iv115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                    int i111117 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv14 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg7, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder7, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv14 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv116 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash116);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111118 = ($changed$iv$iv$iv116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
                    int i111119 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv13 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg7, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_10 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_10, centerVertically7, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv117 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv117 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv13);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv117 = (($changed$iv$iv117 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash117);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111110 = ($changed$iv$iv$iv117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1111111 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24212 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24212, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string7 = sbAppend.append(str2).toString();
                        long sp7 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU7 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU7) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU7) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string7, (Modifier) null, jM5201copywmQWz5c, sp7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder7, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv14 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                        int $changed$iv$iv118 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv118 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv14);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv118 = (($changed$iv$iv118 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash118);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv118, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111112 = ($changed$iv$iv$iv118 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                        int i1111113 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv7 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv7 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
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
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str6 = trailingText3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 = 1572864;
            $dirty2 |= i3;
            if ((i & 128) != 0) {
                if ((12582912 & $changed) == 0) {
                    if ($composer3.changed(isStreaming)) {
                        i4 = 8388608;
                    } else {
                        i4 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if ((100663296 & $changed) == 0) {
                        if ($composer3.changed(scrollState)) {
                            i5 = 67108864;
                        } else {
                            i5 = 33554432;
                        }
                    }
                    i6 = i & 512;
                    if (i6 != 0) {
                        $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                        trailingText2 = trailingText;
                    } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        trailingText2 = trailingText;
                        if ($composer3.changed(trailingText2)) {
                            i7 = 536870912;
                        } else {
                            i7 = 268435456;
                        }
                        $dirty2 |= i7;
                    } else {
                        trailingText2 = trailingText;
                    }
                    if (($dirty2 & 306783379) == 306783378) {
                        if (i6 != 0) {
                            trailingText2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                        }
                        byte[] bytes9 = bodyText.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes9, "getBytes(...)");
                        bytes = bytes9.length;
                        if (bodyText.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = null;
                        } else if (bytes >= 1024) {
                            StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = bytes + " B";
                        }
                        sizeLabel = str;
                        isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                        if (isDark) {
                            j = 4279900698L;
                        } else {
                            j = 4293980400L;
                        }
                        long cardBg8 = ColorKt.Color(j);
                        if (isDark) {
                            j2 = 4280361249L;
                        } else {
                            j2 = 4293651435L;
                        }
                        long headerBg8 = ColorKt.Color(j2);
                        if (isDark) {
                            j3 = 4282400832L;
                        } else {
                            j3 = 4291940817L;
                        }
                        long cardBorder8 = ColorKt.Color(j3);
                        $dirty = $dirty2;
                        Modifier modifier$iv15 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv15 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv15 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv15, horizontalAlignment$iv15, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv119 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv119 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv119 = (($changed$iv$iv119 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        trailingText3 = trailingText2;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash119);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv119, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111114 = ($changed$iv$iv$iv119 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
                        int i1111115 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                        $composer2 = $composer3;
                        Modifier modifier$iv16 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg8, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder8, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv16 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv16 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv16, horizontalAlignment$iv16, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1110 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1110 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv16);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1110 = (($changed$iv$iv1110 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1110);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1110, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111116 = ($changed$iv$iv$iv1110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance16 = ColumnScopeInstance.INSTANCE;
                        int i1111117 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                        Modifier modifier$iv$iv15 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg8, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                        Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_11 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_11, centerVertically8, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv1111 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1111 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv15);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111 = (($changed$iv$iv1111 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1111);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1111, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111118 = ($changed$iv$iv$iv1111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i1111119 = ((432 >> 6) & 112) | 6;
                        RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24213 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24213, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                        $composer3.startReplaceGroup(1176952258);
                        ComposerKt.sourceInformation($composer3, "1620@89771L279");
                        if (sizeLabel != null) {
                            if (isStreaming) {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = " received)";
                            } else {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = ")";
                            }
                            String string8 = sbAppend.append(str2).toString();
                            long sp8 = TextUnitKt.getSp(11);
                            if (isStreaming) {
                                long jM9419getWarn0d7_KjU8 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU8) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU8) : 0.0f);
                            } else {
                                jM5201copywmQWz5c = sizeColor;
                            }
                            TextKt.m3225Text4IGK_g(string8, (Modifier) null, jM5201copywmQWz5c, sp8, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder8, $composer3, 48, 1);
                        if (bodyText.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3.startReplaceGroup(-673684981);
                            ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                        }
                                        ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48, 1);
                            $composer3.endReplaceGroup();
                        } else if (isStreaming) {
                            $composer3.startReplaceGroup(-672161734);
                            ComposerKt.sourceInformation($composer3, "1656@91800L443");
                            Modifier modifier$iv$iv16 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                            Alignment contentAlignment$iv8 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv1112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                            int $changed$iv$iv1112 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv1112 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv16);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv1112 = (($changed$iv$iv1112 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor4;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1112);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1112, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11111110 = ($changed$iv$iv$iv1112 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                            int i11111111 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                            int $this$dp$iv8 = $dirty >> 3;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv8 & 112) | 390, 24);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-671705259);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1621571360);
                        ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                        if (trailingText3 != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        if (i6 != 0) {
                            trailingText2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                        }
                        byte[] bytes10 = bodyText.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes10, "getBytes(...)");
                        bytes = bytes10.length;
                        if (bodyText.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = null;
                        } else if (bytes >= 1024) {
                            StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
                            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = bytes + " B";
                        }
                        sizeLabel = str;
                        isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                        if (isDark) {
                            j = 4279900698L;
                        } else {
                            j = 4293980400L;
                        }
                        long cardBg9 = ColorKt.Color(j);
                        if (isDark) {
                            j2 = 4280361249L;
                        } else {
                            j2 = 4293651435L;
                        }
                        long headerBg9 = ColorKt.Color(j2);
                        if (isDark) {
                            j3 = 4282400832L;
                        } else {
                            j3 = 4291940817L;
                        }
                        long cardBorder9 = ColorKt.Color(j3);
                        $dirty = $dirty2;
                        Modifier modifier$iv17 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv17 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv17 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv17, horizontalAlignment$iv17, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1113 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1113 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv17);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1113 = (($changed$iv$iv1113 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        trailingText3 = trailingText2;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv1113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash1113);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1113, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111112 = ($changed$iv$iv$iv1113 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance17 = ColumnScopeInstance.INSTANCE;
                        int i11111113 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                        $composer2 = $composer3;
                        Modifier modifier$iv18 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg9, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder9, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv18 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv18 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv18, horizontalAlignment$iv18, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1114 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1114 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv18);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1114 = (($changed$iv$iv1114 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1114);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1114, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111114 = ($changed$iv$iv$iv1114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance18 = ColumnScopeInstance.INSTANCE;
                        int i11111115 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                        Modifier modifier$iv$iv17 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg9, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                        Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_12 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_12, centerVertically9, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv1115 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1115 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv17);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1115 = (($changed$iv$iv1115 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1115);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1115, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111116 = ($changed$iv$iv$iv1115 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i11111117 = ((432 >> 6) & 112) | 6;
                        RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24214 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24214, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                        $composer3.startReplaceGroup(1176952258);
                        ComposerKt.sourceInformation($composer3, "1620@89771L279");
                        if (sizeLabel != null) {
                            if (isStreaming) {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = " received)";
                            } else {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = ")";
                            }
                            String string9 = sbAppend.append(str2).toString();
                            long sp9 = TextUnitKt.getSp(11);
                            if (isStreaming) {
                                long jM9419getWarn0d7_KjU9 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU9, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU9) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU9) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU9) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU9) : 0.0f);
                            } else {
                                jM5201copywmQWz5c = sizeColor;
                            }
                            TextKt.m3225Text4IGK_g(string9, (Modifier) null, jM5201copywmQWz5c, sp9, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder9, $composer3, 48, 1);
                        if (bodyText.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3.startReplaceGroup(-673684981);
                            ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                        }
                                        ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48, 1);
                            $composer3.endReplaceGroup();
                        } else if (isStreaming) {
                            $composer3.startReplaceGroup(-672161734);
                            ComposerKt.sourceInformation($composer3, "1656@91800L443");
                            Modifier modifier$iv$iv18 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                            Alignment contentAlignment$iv9 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv1116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                            int $changed$iv$iv1116 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv1116 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv18);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv1116 = (($changed$iv$iv1116 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor4;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1116);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1116, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11111118 = ($changed$iv$iv$iv1116 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                            int i11111119 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                            int $this$dp$iv9 = $dirty >> 3;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv9 & 112) | 390, 24);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-671705259);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1621571360);
                        ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                        if (trailingText3 != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                        }
                        $composer3.endReplaceGroup();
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
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str7 = trailingText3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 = 100663296;
                $dirty2 |= i5;
                i6 = i & 512;
                if (i6 != 0) {
                    $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                    trailingText2 = trailingText;
                } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    trailingText2 = trailingText;
                    if ($composer3.changed(trailingText2)) {
                        i7 = 536870912;
                    } else {
                        i7 = 268435456;
                    }
                    $dirty2 |= i7;
                } else {
                    trailingText2 = trailingText;
                }
                if (($dirty2 & 306783379) == 306783378) {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes11 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes11, "getBytes(...)");
                    bytes = bytes11.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject10 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg10 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg10 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder10 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv19 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv19 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv19 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv19, horizontalAlignment$iv19, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1117 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1117 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv19);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1117 = (($changed$iv$iv1117 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv1117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash1117);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111110 = ($changed$iv$iv$iv1117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance19 = ColumnScopeInstance.INSTANCE;
                    int i111111111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv110 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg10, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder10, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv110 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv110 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv110, horizontalAlignment$iv110, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1118 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1118 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv110);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1118 = (($changed$iv$iv1118 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1118);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111112 = ($changed$iv$iv$iv1118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance110 = ColumnScopeInstance.INSTANCE;
                    int i111111113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv19 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg10, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_13 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1119 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_13, centerVertically10, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv1119 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1119 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv19);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1119 = (($changed$iv$iv1119 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1119);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111114 = ($changed$iv$iv$iv1119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i111111115 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24215 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24215, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string10 = sbAppend.append(str2).toString();
                        long sp10 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU10 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU10, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU10) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU10) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU10) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU10) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string10, (Modifier) null, jM5201copywmQWz5c, sp10, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder10, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv110 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv10 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                        int $changed$iv$iv11110 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11110 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv110);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11110 = (($changed$iv$iv11110 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11110);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11110, ComposeUiNode.INSTANCE.getSetModifier());
                        int i111111116 = ($changed$iv$iv$iv11110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                        int i111111117 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv10 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv10 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes12 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes12, "getBytes(...)");
                    bytes = bytes12.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject11 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg11 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg11 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder11 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv111 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv111 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv111 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111, horizontalAlignment$iv111, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11111 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111 = (($changed$iv$iv11111 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11111);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111118 = ($changed$iv$iv$iv11111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance111 = ColumnScopeInstance.INSTANCE;
                    int i111111119 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv112 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg11, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder11, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv112 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv112 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv112, horizontalAlignment$iv112, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11112 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11112 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv112);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11112 = (($changed$iv$iv11112 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111110 = ($changed$iv$iv$iv11112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance112 = ColumnScopeInstance.INSTANCE;
                    int i1111111111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv111 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg11, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_14 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_14, centerVertically11, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv11113 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11113 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11113 = (($changed$iv$iv11113 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111112 = ($changed$iv$iv$iv11113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1111111113 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24216 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24216, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string11 = sbAppend.append(str2).toString();
                        long sp11 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU11 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU11, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU11) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU11) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU11) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU11) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string11, (Modifier) null, jM5201copywmQWz5c, sp11, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder11, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv112 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv11 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                        int $changed$iv$iv11114 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11114 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv112);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11114 = (($changed$iv$iv11114 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11114);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11114, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111111114 = ($changed$iv$iv$iv11114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                        int i1111111115 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv11 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv11 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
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
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str8 = trailingText3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str8, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 = 12582912;
            $dirty2 |= i4;
            if ((i & 256) != 0) {
                if ((100663296 & $changed) == 0) {
                    if ($composer3.changed(scrollState)) {
                        i5 = 67108864;
                    } else {
                        i5 = 33554432;
                    }
                }
                i6 = i & 512;
                if (i6 != 0) {
                    $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                    trailingText2 = trailingText;
                } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    trailingText2 = trailingText;
                    if ($composer3.changed(trailingText2)) {
                        i7 = 536870912;
                    } else {
                        i7 = 268435456;
                    }
                    $dirty2 |= i7;
                } else {
                    trailingText2 = trailingText;
                }
                if (($dirty2 & 306783379) == 306783378) {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes13 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes13, "getBytes(...)");
                    bytes = bytes13.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject12 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg12 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg12 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder12 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv113 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv113 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv113 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv113, horizontalAlignment$iv113, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11115 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11115 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv113);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11115 = (($changed$iv$iv11115 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11115);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111116 = ($changed$iv$iv$iv11115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance113 = ColumnScopeInstance.INSTANCE;
                    int i1111111117 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv114 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg12, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder12, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv114 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv114 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv114, horizontalAlignment$iv114, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11116 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11116 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv114);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11116 = (($changed$iv$iv11116 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11116);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111118 = ($changed$iv$iv$iv11116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance114 = ColumnScopeInstance.INSTANCE;
                    int i1111111119 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv113 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg12, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_15 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11117 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_15, centerVertically12, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv11117 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11117 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv113);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11117 = (($changed$iv$iv11117 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11117);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111110 = ($changed$iv$iv$iv11117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i11111111111 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24217 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24217, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string12 = sbAppend.append(str2).toString();
                        long sp12 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU12 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU12, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU12) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU12) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU12) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU12) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string12, (Modifier) null, jM5201copywmQWz5c, sp12, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder12, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv114 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv12 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
                        int $changed$iv$iv11118 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11118 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv114);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11118 = (($changed$iv$iv11118 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11118);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11118, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111111112 = ($changed$iv$iv$iv11118 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                        int i11111111113 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv12 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv12 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes14 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes14, "getBytes(...)");
                    bytes = bytes14.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject13 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg13 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg13 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder13 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv115 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv115 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv115 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv115, horizontalAlignment$iv115, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11119 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11119 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv115);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11119 = (($changed$iv$iv11119 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11119);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111114 = ($changed$iv$iv$iv11119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance115 = ColumnScopeInstance.INSTANCE;
                    int i11111111115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv116 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg13, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder13, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv116 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv116 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv111110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv116, horizontalAlignment$iv116, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv111110 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111110 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv116);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111110 = (($changed$iv$iv111110 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111110);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111116 = ($changed$iv$iv$iv111110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance116 = ColumnScopeInstance.INSTANCE;
                    int i11111111117 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv115 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg13, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_16 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_16, centerVertically13, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv111111 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111111 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv115);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111111 = (($changed$iv$iv111111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash111111);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111118 = ($changed$iv$iv$iv111111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i11111111119 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24218 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24218, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string13 = sbAppend.append(str2).toString();
                        long sp13 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU13 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU13, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU13) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU13) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU13) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU13) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string13, (Modifier) null, jM5201copywmQWz5c, sp13, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder13, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv116 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv13 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv111112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv13, false);
                        int $changed$iv$iv111112 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv111112 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv111112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv116);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv111112 = (($changed$iv$iv111112 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111112);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv111112, ComposeUiNode.INSTANCE.getSetModifier());
                        int i111111111110 = ($changed$iv$iv$iv111112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                        int i111111111111 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv13 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv13 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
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
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str9 = trailingText3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str9, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 = 100663296;
            $dirty2 |= i5;
            i6 = i & 512;
            if (i6 != 0) {
                $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                trailingText2 = trailingText;
            } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                trailingText2 = trailingText;
                if ($composer3.changed(trailingText2)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                $dirty2 |= i7;
            } else {
                trailingText2 = trailingText;
            }
            if (($dirty2 & 306783379) == 306783378) {
                if (i6 != 0) {
                    trailingText2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                }
                byte[] bytes15 = bodyText.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes15, "getBytes(...)");
                bytes = bytes15.length;
                if (bodyText.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = null;
                } else if (bytes >= 1024) {
                    StringCompanionObject stringCompanionObject14 = StringCompanionObject.INSTANCE;
                    str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = bytes + " B";
                }
                sizeLabel = str;
                isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                if (isDark) {
                    j = 4279900698L;
                } else {
                    j = 4293980400L;
                }
                long cardBg14 = ColorKt.Color(j);
                if (isDark) {
                    j2 = 4280361249L;
                } else {
                    j2 = 4293651435L;
                }
                long headerBg14 = ColorKt.Color(j2);
                if (isDark) {
                    j3 = 4282400832L;
                } else {
                    j3 = 4291940817L;
                }
                long cardBorder14 = ColorKt.Color(j3);
                $dirty = $dirty2;
                Modifier modifier$iv117 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv117 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv117 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv117, horizontalAlignment$iv117, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111113 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111113 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv117);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111113 = (($changed$iv$iv111113 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                trailingText3 = trailingText2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash111113);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111113, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111112 = ($changed$iv$iv$iv111113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance117 = ColumnScopeInstance.INSTANCE;
                int i111111111113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                $composer2 = $composer3;
                Modifier modifier$iv118 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg14, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder14, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv118 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv118 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv118, horizontalAlignment$iv118, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111114 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111114 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv118);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111114 = (($changed$iv$iv111114 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111114);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111114, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111114 = ($changed$iv$iv$iv111114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance118 = ColumnScopeInstance.INSTANCE;
                int i111111111115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                Modifier modifier$iv$iv117 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg14, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_17 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv111115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_17, centerVertically14, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv111115 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111115 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv117);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111115 = (($changed$iv$iv111115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash111115);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111115, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111116 = ($changed$iv$iv$iv111115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111111111117 = ((432 >> 6) & 112) | 6;
                RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24219 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u24219, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                $composer3.startReplaceGroup(1176952258);
                ComposerKt.sourceInformation($composer3, "1620@89771L279");
                if (sizeLabel != null) {
                    if (isStreaming) {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = " received)";
                    } else {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = ")";
                    }
                    String string14 = sbAppend.append(str2).toString();
                    long sp14 = TextUnitKt.getSp(11);
                    if (isStreaming) {
                        long jM9419getWarn0d7_KjU14 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU14, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU14) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU14) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU14) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU14) : 0.0f);
                    } else {
                        jM5201copywmQWz5c = sizeColor;
                    }
                    TextKt.m3225Text4IGK_g(string14, (Modifier) null, jM5201copywmQWz5c, sp14, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder14, $composer3, 48, 1);
                if (bodyText.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer3.startReplaceGroup(-673684981);
                    ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                }
                                ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 48, 1);
                    $composer3.endReplaceGroup();
                } else if (isStreaming) {
                    $composer3.startReplaceGroup(-672161734);
                    ComposerKt.sourceInformation($composer3, "1656@91800L443");
                    Modifier modifier$iv$iv118 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                    Alignment contentAlignment$iv14 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv14, false);
                    int $changed$iv$iv111116 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111116 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv118);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111116 = (($changed$iv$iv111116 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111116);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv111116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111118 = ($changed$iv$iv$iv111116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                    int i111111111119 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                    int $this$dp$iv14 = $dirty >> 3;
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv14 & 112) | 390, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-671705259);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1621571360);
                ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                if (trailingText3 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (i6 != 0) {
                    trailingText2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                }
                byte[] bytes16 = bodyText.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes16, "getBytes(...)");
                bytes = bytes16.length;
                if (bodyText.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = null;
                } else if (bytes >= 1024) {
                    StringCompanionObject stringCompanionObject15 = StringCompanionObject.INSTANCE;
                    str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = bytes + " B";
                }
                sizeLabel = str;
                isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                if (isDark) {
                    j = 4279900698L;
                } else {
                    j = 4293980400L;
                }
                long cardBg15 = ColorKt.Color(j);
                if (isDark) {
                    j2 = 4280361249L;
                } else {
                    j2 = 4293651435L;
                }
                long headerBg15 = ColorKt.Color(j2);
                if (isDark) {
                    j3 = 4282400832L;
                } else {
                    j3 = 4291940817L;
                }
                long cardBorder15 = ColorKt.Color(j3);
                $dirty = $dirty2;
                Modifier modifier$iv119 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv119 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv119 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv119, horizontalAlignment$iv119, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111117 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111117 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv119);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111117 = (($changed$iv$iv111117 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                trailingText3 = trailingText2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash111117);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111117, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111110 = ($changed$iv$iv$iv111117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance119 = ColumnScopeInstance.INSTANCE;
                int i1111111111111 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                $composer2 = $composer3;
                Modifier modifier$iv1110 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg15, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder15, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv1110 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv1110 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1110, horizontalAlignment$iv1110, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111118 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111118 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1110);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111118 = (($changed$iv$iv111118 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111118);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111118, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111112 = ($changed$iv$iv$iv111118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance1110 = ColumnScopeInstance.INSTANCE;
                int i1111111111113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                Modifier modifier$iv$iv119 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg15, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_18 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv111119 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_18, centerVertically15, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv111119 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111119 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv119);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111119 = (($changed$iv$iv111119 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash111119);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111119, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111114 = ($changed$iv$iv$iv111119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1111111111115 = ((432 >> 6) & 112) | 6;
                RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242110 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242110, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                $composer3.startReplaceGroup(1176952258);
                ComposerKt.sourceInformation($composer3, "1620@89771L279");
                if (sizeLabel != null) {
                    if (isStreaming) {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = " received)";
                    } else {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = ")";
                    }
                    String string15 = sbAppend.append(str2).toString();
                    long sp15 = TextUnitKt.getSp(11);
                    if (isStreaming) {
                        long jM9419getWarn0d7_KjU15 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU15, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU15) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU15) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU15) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU15) : 0.0f);
                    } else {
                        jM5201copywmQWz5c = sizeColor;
                    }
                    TextKt.m3225Text4IGK_g(string15, (Modifier) null, jM5201copywmQWz5c, sp15, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder15, $composer3, 48, 1);
                if (bodyText.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer3.startReplaceGroup(-673684981);
                    ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                }
                                ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 48, 1);
                    $composer3.endReplaceGroup();
                } else if (isStreaming) {
                    $composer3.startReplaceGroup(-672161734);
                    ComposerKt.sourceInformation($composer3, "1656@91800L443");
                    Modifier modifier$iv$iv1110 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                    Alignment contentAlignment$iv15 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1111110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv15, false);
                    int $changed$iv$iv1111110 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111110 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1110);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111110 = (($changed$iv$iv1111110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1111110);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1111110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111111116 = ($changed$iv$iv$iv1111110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                    int i1111111111117 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                    int $this$dp$iv15 = $dirty >> 3;
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv15 & 112) | 390, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-671705259);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1621571360);
                ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                if (trailingText3 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                }
                $composer3.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str10 = trailingText3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str10, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i2 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        $dirty2 |= i2;
        if ((i & 64) != 0) {
            if ((1572864 & $changed) == 0) {
                if ($composer3.changed(bodyColor)) {
                    i3 = 1048576;
                } else {
                    i3 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if ((12582912 & $changed) == 0) {
                    if ($composer3.changed(isStreaming)) {
                        i4 = 8388608;
                    } else {
                        i4 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if ((100663296 & $changed) == 0) {
                        if ($composer3.changed(scrollState)) {
                            i5 = 67108864;
                        } else {
                            i5 = 33554432;
                        }
                    }
                    i6 = i & 512;
                    if (i6 != 0) {
                        $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                        trailingText2 = trailingText;
                    } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        trailingText2 = trailingText;
                        if ($composer3.changed(trailingText2)) {
                            i7 = 536870912;
                        } else {
                            i7 = 268435456;
                        }
                        $dirty2 |= i7;
                    } else {
                        trailingText2 = trailingText;
                    }
                    if (($dirty2 & 306783379) == 306783378) {
                        if (i6 != 0) {
                            trailingText2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                        }
                        byte[] bytes17 = bodyText.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes17, "getBytes(...)");
                        bytes = bytes17.length;
                        if (bodyText.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = null;
                        } else if (bytes >= 1024) {
                            StringCompanionObject stringCompanionObject16 = StringCompanionObject.INSTANCE;
                            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = bytes + " B";
                        }
                        sizeLabel = str;
                        isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                        if (isDark) {
                            j = 4279900698L;
                        } else {
                            j = 4293980400L;
                        }
                        long cardBg16 = ColorKt.Color(j);
                        if (isDark) {
                            j2 = 4280361249L;
                        } else {
                            j2 = 4293651435L;
                        }
                        long headerBg16 = ColorKt.Color(j2);
                        if (isDark) {
                            j3 = 4282400832L;
                        } else {
                            j3 = 4291940817L;
                        }
                        long cardBorder16 = ColorKt.Color(j3);
                        $dirty = $dirty2;
                        Modifier modifier$iv1111 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv1111 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv1111 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1111111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1111, horizontalAlignment$iv1111, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1111111 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1111111 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1111);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111111 = (($changed$iv$iv1111111 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        trailingText3 = trailingText2;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv1111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv1111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash1111111);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1111111, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111111111118 = ($changed$iv$iv$iv1111111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance1111 = ColumnScopeInstance.INSTANCE;
                        int i1111111111119 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                        $composer2 = $composer3;
                        Modifier modifier$iv1112 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg16, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder16, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv1112 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv1112 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1111112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1112, horizontalAlignment$iv1112, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1111112 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1111112 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1112);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111112 = (($changed$iv$iv1111112 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1111112);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111112, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111111111110 = ($changed$iv$iv$iv1111112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance1112 = ColumnScopeInstance.INSTANCE;
                        int i11111111111111 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                        Modifier modifier$iv$iv1111 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg16, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                        Alignment.Vertical centerVertically16 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_19 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1111113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_19, centerVertically16, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv1111113 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1111113 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1111);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111113 = (($changed$iv$iv1111113 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1111113);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1111113, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111111111112 = ($changed$iv$iv$iv1111113 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i11111111111113 = ((432 >> 6) & 112) | 6;
                        RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242111 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242111, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                        $composer3.startReplaceGroup(1176952258);
                        ComposerKt.sourceInformation($composer3, "1620@89771L279");
                        if (sizeLabel != null) {
                            if (isStreaming) {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = " received)";
                            } else {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = ")";
                            }
                            String string16 = sbAppend.append(str2).toString();
                            long sp16 = TextUnitKt.getSp(11);
                            if (isStreaming) {
                                long jM9419getWarn0d7_KjU16 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU16, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU16) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU16) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU16) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU16) : 0.0f);
                            } else {
                                jM5201copywmQWz5c = sizeColor;
                            }
                            TextKt.m3225Text4IGK_g(string16, (Modifier) null, jM5201copywmQWz5c, sp16, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder16, $composer3, 48, 1);
                        if (bodyText.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3.startReplaceGroup(-673684981);
                            ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                        }
                                        ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48, 1);
                            $composer3.endReplaceGroup();
                        } else if (isStreaming) {
                            $composer3.startReplaceGroup(-672161734);
                            ComposerKt.sourceInformation($composer3, "1656@91800L443");
                            Modifier modifier$iv$iv1112 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                            Alignment contentAlignment$iv16 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv1111114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv16, false);
                            int $changed$iv$iv1111114 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv1111114 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv1111114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1112);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv1111114 = (($changed$iv$iv1111114 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor4;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1111114);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1111114, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11111111111114 = ($changed$iv$iv$iv1111114 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                            int i11111111111115 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                            int $this$dp$iv16 = $dirty >> 3;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv16 & 112) | 390, 24);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-671705259);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1621571360);
                        ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                        if (trailingText3 != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        if (i6 != 0) {
                            trailingText2 = null;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                        }
                        byte[] bytes18 = bodyText.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes18, "getBytes(...)");
                        bytes = bytes18.length;
                        if (bodyText.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str = null;
                        } else if (bytes >= 1024) {
                            StringCompanionObject stringCompanionObject17 = StringCompanionObject.INSTANCE;
                            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = bytes + " B";
                        }
                        sizeLabel = str;
                        isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                        if (isDark) {
                            j = 4279900698L;
                        } else {
                            j = 4293980400L;
                        }
                        long cardBg17 = ColorKt.Color(j);
                        if (isDark) {
                            j2 = 4280361249L;
                        } else {
                            j2 = 4293651435L;
                        }
                        long headerBg17 = ColorKt.Color(j2);
                        if (isDark) {
                            j3 = 4282400832L;
                        } else {
                            j3 = 4291940817L;
                        }
                        long cardBorder17 = ColorKt.Color(j3);
                        $dirty = $dirty2;
                        Modifier modifier$iv1113 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv1113 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv1113 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1111115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1113, horizontalAlignment$iv1113, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1111115 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1111115 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1113);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111115 = (($changed$iv$iv1111115 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        trailingText3 = trailingText2;
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv1111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv1111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash1111115);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1111115, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111111111116 = ($changed$iv$iv$iv1111115 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance1113 = ColumnScopeInstance.INSTANCE;
                        int i11111111111117 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                        $composer2 = $composer3;
                        Modifier modifier$iv1114 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg17, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder17, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv1114 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv1114 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1111116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1114, horizontalAlignment$iv1114, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv1111116 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1111116 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1114);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111116 = (($changed$iv$iv1111116 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1111116);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111116, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111111111118 = ($changed$iv$iv$iv1111116 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance1114 = ColumnScopeInstance.INSTANCE;
                        int i11111111111119 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                        Modifier modifier$iv$iv1113 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg17, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                        Alignment.Vertical centerVertically17 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_110 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1111117 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_110, centerVertically17, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv1111117 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1111117 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1113);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111117 = (($changed$iv$iv1111117 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1111117);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1111117, ComposeUiNode.INSTANCE.getSetModifier());
                        int i111111111111110 = ($changed$iv$iv$iv1111117 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i111111111111111 = ((432 >> 6) & 112) | 6;
                        RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242112 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                        TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242112, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                        $composer3.startReplaceGroup(1176952258);
                        ComposerKt.sourceInformation($composer3, "1620@89771L279");
                        if (sizeLabel != null) {
                            if (isStreaming) {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = " received)";
                            } else {
                                sb = new StringBuilder();
                                sbAppend = sb.append("(").append(sizeLabel);
                                str2 = ")";
                            }
                            String string17 = sbAppend.append(str2).toString();
                            long sp17 = TextUnitKt.getSp(11);
                            if (isStreaming) {
                                long jM9419getWarn0d7_KjU17 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                                jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU17, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU17) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU17) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU17) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU17) : 0.0f);
                            } else {
                                jM5201copywmQWz5c = sizeColor;
                            }
                            TextKt.m3225Text4IGK_g(string17, (Modifier) null, jM5201copywmQWz5c, sp17, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder17, $composer3, 48, 1);
                        if (bodyText.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            $composer3.startReplaceGroup(-673684981);
                            ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                            SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                        }
                                        ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48, 1);
                            $composer3.endReplaceGroup();
                        } else if (isStreaming) {
                            $composer3.startReplaceGroup(-672161734);
                            ComposerKt.sourceInformation($composer3, "1656@91800L443");
                            Modifier modifier$iv$iv1114 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                            Alignment contentAlignment$iv17 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv1111118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv17, false);
                            int $changed$iv$iv1111118 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv1111118 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv1111118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1114);
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv1111118 = (($changed$iv$iv1111118 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function3 = constructor4;
                                $composer3.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1111118);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1111118, ComposeUiNode.INSTANCE.getSetModifier());
                            int i111111111111112 = ($changed$iv$iv$iv1111118 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                            int i111111111111113 = ((54 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                            int $this$dp$iv17 = $dirty >> 3;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv17 & 112) | 390, 24);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-671705259);
                            $composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1621571360);
                        ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                        if (trailingText3 != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                        }
                        $composer3.endReplaceGroup();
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
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final String str11 = trailingText3;
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str11, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 = 100663296;
                $dirty2 |= i5;
                i6 = i & 512;
                if (i6 != 0) {
                    $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                    trailingText2 = trailingText;
                } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    trailingText2 = trailingText;
                    if ($composer3.changed(trailingText2)) {
                        i7 = 536870912;
                    } else {
                        i7 = 268435456;
                    }
                    $dirty2 |= i7;
                } else {
                    trailingText2 = trailingText;
                }
                if (($dirty2 & 306783379) == 306783378) {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes19 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes19, "getBytes(...)");
                    bytes = bytes19.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject18 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg18 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg18 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder18 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv1115 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv1115 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv1115 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1111119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1115, horizontalAlignment$iv1115, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1111119 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111119 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1115);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111119 = (($changed$iv$iv1111119 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv1111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv1111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash1111119);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1111119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111114 = ($changed$iv$iv$iv1111119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1115 = ColumnScopeInstance.INSTANCE;
                    int i111111111111115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv1116 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg18, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder18, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv1116 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv1116 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11111110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1116, horizontalAlignment$iv1116, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11111110 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111110 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1116);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111110 = (($changed$iv$iv11111110 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11111110);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11111110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111116 = ($changed$iv$iv$iv11111110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1116 = ColumnScopeInstance.INSTANCE;
                    int i111111111111117 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv1115 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg18, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically18 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_111 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11111111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_111, centerVertically18, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv11111111 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111111 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1115);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111111 = (($changed$iv$iv11111111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11111111);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11111111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111118 = ($changed$iv$iv$iv11111111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i111111111111119 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242113 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242113, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string18 = sbAppend.append(str2).toString();
                        long sp18 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU18 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU18, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU18) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU18) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU18) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU18) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string18, (Modifier) null, jM5201copywmQWz5c, sp18, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder18, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv1116 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv18 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11111112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv18, false);
                        int $changed$iv$iv11111112 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11111112 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11111112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1116);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11111112 = (($changed$iv$iv11111112 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11111112);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11111112, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111111111111110 = ($changed$iv$iv$iv11111112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                        int i1111111111111111 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv18 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv18 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes110 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes110, "getBytes(...)");
                    bytes = bytes110.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject19 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg19 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg19 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder19 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv1117 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv1117 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv1117 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11111113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1117, horizontalAlignment$iv1117, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11111113 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111113 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1117);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111113 = (($changed$iv$iv11111113 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11111113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11111113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111111111112 = ($changed$iv$iv$iv11111113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1117 = ColumnScopeInstance.INSTANCE;
                    int i1111111111111113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv1118 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg19, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder19, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv1118 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv1118 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11111114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1118, horizontalAlignment$iv1118, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11111114 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111114 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1118);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111114 = (($changed$iv$iv11111114 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11111114);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11111114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111111111114 = ($changed$iv$iv$iv11111114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1118 = ColumnScopeInstance.INSTANCE;
                    int i1111111111111115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv1117 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg19, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically19 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_112 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11111115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_112, centerVertically19, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv11111115 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111115 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1117);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111115 = (($changed$iv$iv11111115 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11111115);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11111115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111111111116 = ($changed$iv$iv$iv11111115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1111111111111117 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242114 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242114, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string19 = sbAppend.append(str2).toString();
                        long sp19 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU19 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU19, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU19) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU19) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU19) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU19) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string19, (Modifier) null, jM5201copywmQWz5c, sp19, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder19, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv1118 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv19 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11111116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv19, false);
                        int $changed$iv$iv11111116 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11111116 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11111116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1118);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11111116 = (($changed$iv$iv11111116 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11111116);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11111116, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111111111111118 = ($changed$iv$iv$iv11111116 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                        int i1111111111111119 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv19 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv19 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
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
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str12 = trailingText3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str12, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 = 12582912;
            $dirty2 |= i4;
            if ((i & 256) != 0) {
                if ((100663296 & $changed) == 0) {
                    if ($composer3.changed(scrollState)) {
                        i5 = 67108864;
                    } else {
                        i5 = 33554432;
                    }
                }
                i6 = i & 512;
                if (i6 != 0) {
                    $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                    trailingText2 = trailingText;
                } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    trailingText2 = trailingText;
                    if ($composer3.changed(trailingText2)) {
                        i7 = 536870912;
                    } else {
                        i7 = 268435456;
                    }
                    $dirty2 |= i7;
                } else {
                    trailingText2 = trailingText;
                }
                if (($dirty2 & 306783379) == 306783378) {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes111 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes111, "getBytes(...)");
                    bytes = bytes111.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject110 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg110 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg110 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder110 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv1119 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv1119 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv1119 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11111117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1119, horizontalAlignment$iv1119, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11111117 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111117 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1119);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111117 = (($changed$iv$iv11111117 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11111117);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11111117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111110 = ($changed$iv$iv$iv11111117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance1119 = ColumnScopeInstance.INSTANCE;
                    int i11111111111111111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv11110 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg110, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder110, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv11110 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv11110 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11111118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11110, horizontalAlignment$iv11110, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11111118 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111118 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11110);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111118 = (($changed$iv$iv11111118 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11111118);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11111118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111112 = ($changed$iv$iv$iv11111118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11110 = ColumnScopeInstance.INSTANCE;
                    int i11111111111111113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv1119 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg110, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically110 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_113 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11111119 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_113, centerVertically110, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv11111119 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111119 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1119);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111119 = (($changed$iv$iv11111119 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11111119);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11111119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111114 = ($changed$iv$iv$iv11111119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i11111111111111115 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242115 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242115, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string110 = sbAppend.append(str2).toString();
                        long sp110 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU110 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU110, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU110) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU110) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU110) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU110) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string110, (Modifier) null, jM5201copywmQWz5c, sp110, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder110, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv11110 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv110 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv111111110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv110, false);
                        int $changed$iv$iv111111110 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv111111110 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv111111110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11110);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv111111110 = (($changed$iv$iv111111110 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111111110);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv111111110, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111111111111116 = ($changed$iv$iv$iv111111110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
                        int i11111111111111117 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv110 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv110 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes112 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes112, "getBytes(...)");
                    bytes = bytes112.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject111 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg111 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg111 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder111 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv11111 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv11111 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv11111 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv111111111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11111, horizontalAlignment$iv11111, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv111111111 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111111111 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11111);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111111111 = (($changed$iv$iv111111111 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash111111111);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111111111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111118 = ($changed$iv$iv$iv111111111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11111 = ColumnScopeInstance.INSTANCE;
                    int i11111111111111119 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv11112 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg111, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder111, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv11112 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv11112 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv111111112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11112, horizontalAlignment$iv11112, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv111111112 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111111112 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11112);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111111112 = (($changed$iv$iv111111112 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv111111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111111112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111111112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111111110 = ($changed$iv$iv$iv111111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11112 = ColumnScopeInstance.INSTANCE;
                    int i111111111111111111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv11111 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg111, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically111 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_114 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111111113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_114, centerVertically111, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv111111113 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111111113 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11111);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111111113 = (($changed$iv$iv111111113 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash111111113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111111113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111111112 = ($changed$iv$iv$iv111111113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i111111111111111113 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242116 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242116, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string111 = sbAppend.append(str2).toString();
                        long sp111 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU111 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU111, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU111) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU111) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU111) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU111) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string111, (Modifier) null, jM5201copywmQWz5c, sp111, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder111, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv11112 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv111 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv111111114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv111, false);
                        int $changed$iv$iv111111114 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv111111114 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv111111114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11112);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv111111114 = (($changed$iv$iv111111114 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111111114);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv111111114, ComposeUiNode.INSTANCE.getSetModifier());
                        int i111111111111111114 = ($changed$iv$iv$iv111111114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                        int i111111111111111115 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv111 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv111 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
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
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str13 = trailingText3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str13, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 = 100663296;
            $dirty2 |= i5;
            i6 = i & 512;
            if (i6 != 0) {
                $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                trailingText2 = trailingText;
            } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                trailingText2 = trailingText;
                if ($composer3.changed(trailingText2)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                $dirty2 |= i7;
            } else {
                trailingText2 = trailingText;
            }
            if (($dirty2 & 306783379) == 306783378) {
                if (i6 != 0) {
                    trailingText2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                }
                byte[] bytes113 = bodyText.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes113, "getBytes(...)");
                bytes = bytes113.length;
                if (bodyText.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = null;
                } else if (bytes >= 1024) {
                    StringCompanionObject stringCompanionObject112 = StringCompanionObject.INSTANCE;
                    str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = bytes + " B";
                }
                sizeLabel = str;
                isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                if (isDark) {
                    j = 4279900698L;
                } else {
                    j = 4293980400L;
                }
                long cardBg112 = ColorKt.Color(j);
                if (isDark) {
                    j2 = 4280361249L;
                } else {
                    j2 = 4293651435L;
                }
                long headerBg112 = ColorKt.Color(j2);
                if (isDark) {
                    j3 = 4282400832L;
                } else {
                    j3 = 4291940817L;
                }
                long cardBorder112 = ColorKt.Color(j3);
                $dirty = $dirty2;
                Modifier modifier$iv11113 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv11113 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv11113 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111111115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11113, horizontalAlignment$iv11113, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111111115 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111115 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11113);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111115 = (($changed$iv$iv111111115 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                trailingText3 = trailingText2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash111111115);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111111115, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111111111116 = ($changed$iv$iv$iv111111115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11113 = ColumnScopeInstance.INSTANCE;
                int i111111111111111117 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                $composer2 = $composer3;
                Modifier modifier$iv11114 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg112, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder112, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv11114 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv11114 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111111116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11114, horizontalAlignment$iv11114, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111111116 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111116 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11114);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111116 = (($changed$iv$iv111111116 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv111111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111111116);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111111116, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111111111118 = ($changed$iv$iv$iv111111116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11114 = ColumnScopeInstance.INSTANCE;
                int i111111111111111119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                Modifier modifier$iv$iv11113 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg112, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical centerVertically112 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_115 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv111111117 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_115, centerVertically112, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv111111117 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111117 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11113);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111117 = (($changed$iv$iv111111117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash111111117);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111111117, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111110 = ($changed$iv$iv$iv111111117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1111111111111111111 = ((432 >> 6) & 112) | 6;
                RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242117 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242117, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                $composer3.startReplaceGroup(1176952258);
                ComposerKt.sourceInformation($composer3, "1620@89771L279");
                if (sizeLabel != null) {
                    if (isStreaming) {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = " received)";
                    } else {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = ")";
                    }
                    String string112 = sbAppend.append(str2).toString();
                    long sp112 = TextUnitKt.getSp(11);
                    if (isStreaming) {
                        long jM9419getWarn0d7_KjU112 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU112, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU112) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU112) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU112) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU112) : 0.0f);
                    } else {
                        jM5201copywmQWz5c = sizeColor;
                    }
                    TextKt.m3225Text4IGK_g(string112, (Modifier) null, jM5201copywmQWz5c, sp112, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder112, $composer3, 48, 1);
                if (bodyText.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer3.startReplaceGroup(-673684981);
                    ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                }
                                ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 48, 1);
                    $composer3.endReplaceGroup();
                } else if (isStreaming) {
                    $composer3.startReplaceGroup(-672161734);
                    ComposerKt.sourceInformation($composer3, "1656@91800L443");
                    Modifier modifier$iv$iv11114 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                    Alignment contentAlignment$iv112 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111111118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv112, false);
                    int $changed$iv$iv111111118 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111111118 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11114);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111111118 = (($changed$iv$iv111111118 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111111118);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv111111118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111111111111112 = ($changed$iv$iv$iv111111118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
                    int i1111111111111111113 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                    int $this$dp$iv112 = $dirty >> 3;
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv112 & 112) | 390, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-671705259);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1621571360);
                ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                if (trailingText3 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (i6 != 0) {
                    trailingText2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                }
                byte[] bytes114 = bodyText.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes114, "getBytes(...)");
                bytes = bytes114.length;
                if (bodyText.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = null;
                } else if (bytes >= 1024) {
                    StringCompanionObject stringCompanionObject113 = StringCompanionObject.INSTANCE;
                    str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = bytes + " B";
                }
                sizeLabel = str;
                isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                if (isDark) {
                    j = 4279900698L;
                } else {
                    j = 4293980400L;
                }
                long cardBg113 = ColorKt.Color(j);
                if (isDark) {
                    j2 = 4280361249L;
                } else {
                    j2 = 4293651435L;
                }
                long headerBg113 = ColorKt.Color(j2);
                if (isDark) {
                    j3 = 4282400832L;
                } else {
                    j3 = 4291940817L;
                }
                long cardBorder113 = ColorKt.Color(j3);
                $dirty = $dirty2;
                Modifier modifier$iv11115 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv11115 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv11115 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111111119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11115, horizontalAlignment$iv11115, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111111119 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111119 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11115);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111119 = (($changed$iv$iv111111119 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                trailingText3 = trailingText2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash111111119);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111111119, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111114 = ($changed$iv$iv$iv111111119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11115 = ColumnScopeInstance.INSTANCE;
                int i1111111111111111115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                $composer2 = $composer3;
                Modifier modifier$iv11116 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg113, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder113, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv11116 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv11116 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv1111111110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11116, horizontalAlignment$iv11116, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv1111111110 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv1111111110 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111111110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11116);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1111111110 = (($changed$iv$iv1111111110 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1111111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1111111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1111111110);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111111110, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111116 = ($changed$iv$iv$iv1111111110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance11116 = ColumnScopeInstance.INSTANCE;
                int i1111111111111111117 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                Modifier modifier$iv$iv11115 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg113, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical centerVertically113 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_116 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv1111111111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_116, centerVertically113, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv1111111111 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv1111111111 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111111111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11115);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1111111111 = (($changed$iv$iv1111111111 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1111111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1111111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1111111111);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1111111111, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111118 = ($changed$iv$iv$iv1111111111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1111111111111111119 = ((432 >> 6) & 112) | 6;
                RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242118 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242118, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                $composer3.startReplaceGroup(1176952258);
                ComposerKt.sourceInformation($composer3, "1620@89771L279");
                if (sizeLabel != null) {
                    if (isStreaming) {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = " received)";
                    } else {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = ")";
                    }
                    String string113 = sbAppend.append(str2).toString();
                    long sp113 = TextUnitKt.getSp(11);
                    if (isStreaming) {
                        long jM9419getWarn0d7_KjU113 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU113, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU113) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU113) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU113) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU113) : 0.0f);
                    } else {
                        jM5201copywmQWz5c = sizeColor;
                    }
                    TextKt.m3225Text4IGK_g(string113, (Modifier) null, jM5201copywmQWz5c, sp113, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder113, $composer3, 48, 1);
                if (bodyText.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer3.startReplaceGroup(-673684981);
                    ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                }
                                ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 48, 1);
                    $composer3.endReplaceGroup();
                } else if (isStreaming) {
                    $composer3.startReplaceGroup(-672161734);
                    ComposerKt.sourceInformation($composer3, "1656@91800L443");
                    Modifier modifier$iv$iv11116 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                    Alignment contentAlignment$iv113 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1111111112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv113, false);
                    int $changed$iv$iv1111111112 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111111112 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111111112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11116);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111111112 = (($changed$iv$iv1111111112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1111111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1111111112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1111111112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111111110 = ($changed$iv$iv$iv1111111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.INSTANCE;
                    int i11111111111111111111 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                    int $this$dp$iv113 = $dirty >> 3;
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv113 & 112) | 390, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-671705259);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1621571360);
                ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                if (trailingText3 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                }
                $composer3.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str14 = trailingText3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str14, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 = 1572864;
        $dirty2 |= i3;
        if ((i & 128) != 0) {
            if ((12582912 & $changed) == 0) {
                if ($composer3.changed(isStreaming)) {
                    i4 = 8388608;
                } else {
                    i4 = 4194304;
                }
            }
            if ((i & 256) != 0) {
                if ((100663296 & $changed) == 0) {
                    if ($composer3.changed(scrollState)) {
                        i5 = 67108864;
                    } else {
                        i5 = 33554432;
                    }
                }
                i6 = i & 512;
                if (i6 != 0) {
                    $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                    trailingText2 = trailingText;
                } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    trailingText2 = trailingText;
                    if ($composer3.changed(trailingText2)) {
                        i7 = 536870912;
                    } else {
                        i7 = 268435456;
                    }
                    $dirty2 |= i7;
                } else {
                    trailingText2 = trailingText;
                }
                if (($dirty2 & 306783379) == 306783378) {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes115 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes115, "getBytes(...)");
                    bytes = bytes115.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject114 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg114 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg114 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder114 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv11117 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv11117 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv11117 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1111111113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11117, horizontalAlignment$iv11117, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1111111113 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111111113 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111111113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11117);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111111113 = (($changed$iv$iv1111111113 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv1111111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv1111111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash1111111113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1111111113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111111112 = ($changed$iv$iv$iv1111111113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11117 = ColumnScopeInstance.INSTANCE;
                    int i11111111111111111113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv11118 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg114, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder114, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv11118 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv11118 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1111111114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11118, horizontalAlignment$iv11118, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1111111114 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111111114 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111111114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11118);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111111114 = (($changed$iv$iv1111111114 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1111111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1111111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1111111114);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111111114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111111114 = ($changed$iv$iv$iv1111111114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11118 = ColumnScopeInstance.INSTANCE;
                    int i11111111111111111115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv11117 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg114, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically114 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_117 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1111111115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_117, centerVertically114, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv1111111115 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111111115 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111111115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11117);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111111115 = (($changed$iv$iv1111111115 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1111111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1111111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1111111115);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1111111115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111111116 = ($changed$iv$iv$iv1111111115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i11111111111111111117 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242119 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u242119, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string114 = sbAppend.append(str2).toString();
                        long sp114 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU114 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU114, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU114) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU114) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU114) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU114) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string114, (Modifier) null, jM5201copywmQWz5c, sp114, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder114, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv11118 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv114 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1111111116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv114, false);
                        int $changed$iv$iv1111111116 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv1111111116 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1111111116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11118);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1111111116 = (($changed$iv$iv1111111116 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1111111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1111111116);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1111111116, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11111111111111111118 = ($changed$iv$iv$iv1111111116 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.INSTANCE;
                        int i11111111111111111119 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv114 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv114 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i6 != 0) {
                        trailingText2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                    }
                    byte[] bytes116 = bodyText.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes116, "getBytes(...)");
                    bytes = bytes116.length;
                    if (bodyText.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str = null;
                    } else if (bytes >= 1024) {
                        StringCompanionObject stringCompanionObject115 = StringCompanionObject.INSTANCE;
                        str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = bytes + " B";
                    }
                    sizeLabel = str;
                    isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                    if (isDark) {
                        j = 4279900698L;
                    } else {
                        j = 4293980400L;
                    }
                    long cardBg115 = ColorKt.Color(j);
                    if (isDark) {
                        j2 = 4280361249L;
                    } else {
                        j2 = 4293651435L;
                    }
                    long headerBg115 = ColorKt.Color(j2);
                    if (isDark) {
                        j3 = 4282400832L;
                    } else {
                        j3 = 4291940817L;
                    }
                    long cardBorder115 = ColorKt.Color(j3);
                    $dirty = $dirty2;
                    Modifier modifier$iv11119 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv11119 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv11119 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1111111117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11119, horizontalAlignment$iv11119, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1111111117 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111111117 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111111117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11119);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111111117 = (($changed$iv$iv1111111117 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    trailingText3 = trailingText2;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv1111111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv1111111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash1111111117);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1111111117, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111111111110 = ($changed$iv$iv$iv1111111117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11119 = ColumnScopeInstance.INSTANCE;
                    int i111111111111111111111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                    $composer2 = $composer3;
                    Modifier modifier$iv111110 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg115, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder115, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv111110 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv111110 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1111111118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111110, horizontalAlignment$iv111110, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv1111111118 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111111118 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111111118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111110);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111111118 = (($changed$iv$iv1111111118 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1111111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1111111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1111111118);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111111118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111111111112 = ($changed$iv$iv$iv1111111118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance111110 = ColumnScopeInstance.INSTANCE;
                    int i111111111111111111113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                    Modifier modifier$iv$iv11119 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg115, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                    Alignment.Vertical centerVertically115 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_118 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1111111119 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_118, centerVertically115, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv1111111119 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111111119 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111111119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11119);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1111111119 = (($changed$iv$iv1111111119 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1111111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1111111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1111111119);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1111111119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111111111114 = ($changed$iv$iv$iv1111111119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i111111111111111111115 = ((432 >> 6) & 112) | 6;
                    RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421110 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421110, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                    $composer3.startReplaceGroup(1176952258);
                    ComposerKt.sourceInformation($composer3, "1620@89771L279");
                    if (sizeLabel != null) {
                        if (isStreaming) {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = " received)";
                        } else {
                            sb = new StringBuilder();
                            sbAppend = sb.append("(").append(sizeLabel);
                            str2 = ")";
                        }
                        String string115 = sbAppend.append(str2).toString();
                        long sp115 = TextUnitKt.getSp(11);
                        if (isStreaming) {
                            long jM9419getWarn0d7_KjU115 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU115, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU115) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU115) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU115) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU115) : 0.0f);
                        } else {
                            jM5201copywmQWz5c = sizeColor;
                        }
                        TextKt.m3225Text4IGK_g(string115, (Modifier) null, jM5201copywmQWz5c, sp115, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder115, $composer3, 48, 1);
                    if (bodyText.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        $composer3.startReplaceGroup(-673684981);
                        ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                    }
                                    ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48, 1);
                        $composer3.endReplaceGroup();
                    } else if (isStreaming) {
                        $composer3.startReplaceGroup(-672161734);
                        ComposerKt.sourceInformation($composer3, "1656@91800L443");
                        Modifier modifier$iv$iv111110 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                        Alignment contentAlignment$iv115 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11111111110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv115, false);
                        int $changed$iv$iv11111111110 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11111111110 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11111111110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111110);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11111111110 = (($changed$iv$iv11111111110 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor4;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11111111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11111111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11111111110);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11111111110, ComposeUiNode.INSTANCE.getSetModifier());
                        int i111111111111111111116 = ($changed$iv$iv$iv11111111110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance115 = BoxScopeInstance.INSTANCE;
                        int i111111111111111111117 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                        int $this$dp$iv115 = $dirty >> 3;
                        ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv115 & 112) | 390, 24);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-671705259);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1621571360);
                    ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                    if (trailingText3 != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                    }
                    $composer3.endReplaceGroup();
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
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final String str15 = trailingText3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str15, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 = 100663296;
            $dirty2 |= i5;
            i6 = i & 512;
            if (i6 != 0) {
                $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                trailingText2 = trailingText;
            } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                trailingText2 = trailingText;
                if ($composer3.changed(trailingText2)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                $dirty2 |= i7;
            } else {
                trailingText2 = trailingText;
            }
            if (($dirty2 & 306783379) == 306783378) {
                if (i6 != 0) {
                    trailingText2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                }
                byte[] bytes117 = bodyText.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes117, "getBytes(...)");
                bytes = bytes117.length;
                if (bodyText.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = null;
                } else if (bytes >= 1024) {
                    StringCompanionObject stringCompanionObject116 = StringCompanionObject.INSTANCE;
                    str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = bytes + " B";
                }
                sizeLabel = str;
                isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                if (isDark) {
                    j = 4279900698L;
                } else {
                    j = 4293980400L;
                }
                long cardBg116 = ColorKt.Color(j);
                if (isDark) {
                    j2 = 4280361249L;
                } else {
                    j2 = 4293651435L;
                }
                long headerBg116 = ColorKt.Color(j2);
                if (isDark) {
                    j3 = 4282400832L;
                } else {
                    j3 = 4291940817L;
                }
                long cardBorder116 = ColorKt.Color(j3);
                $dirty = $dirty2;
                Modifier modifier$iv111111 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv111111 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv111111 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11111111111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111111, horizontalAlignment$iv111111, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11111111111 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11111111111 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111111111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111111);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111111111 = (($changed$iv$iv11111111111 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                trailingText3 = trailingText2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11111111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11111111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11111111111);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11111111111, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111111111111118 = ($changed$iv$iv$iv11111111111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance111111 = ColumnScopeInstance.INSTANCE;
                int i111111111111111111119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                $composer2 = $composer3;
                Modifier modifier$iv111112 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg116, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder116, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv111112 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv111112 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11111111112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111112, horizontalAlignment$iv111112, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11111111112 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11111111112 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111111112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111112);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111111112 = (($changed$iv$iv11111111112 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11111111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11111111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11111111112);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11111111112, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111111110 = ($changed$iv$iv$iv11111111112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance111112 = ColumnScopeInstance.INSTANCE;
                int i1111111111111111111111 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                Modifier modifier$iv$iv111111 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg116, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical centerVertically116 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_119 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11111111113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_119, centerVertically116, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv11111111113 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11111111113 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111111113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111111);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111111113 = (($changed$iv$iv11111111113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11111111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11111111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11111111113);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11111111113, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111111112 = ($changed$iv$iv$iv11111111113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1111111111111111111113 = ((432 >> 6) & 112) | 6;
                RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421111 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421111, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                $composer3.startReplaceGroup(1176952258);
                ComposerKt.sourceInformation($composer3, "1620@89771L279");
                if (sizeLabel != null) {
                    if (isStreaming) {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = " received)";
                    } else {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = ")";
                    }
                    String string116 = sbAppend.append(str2).toString();
                    long sp116 = TextUnitKt.getSp(11);
                    if (isStreaming) {
                        long jM9419getWarn0d7_KjU116 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU116, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU116) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU116) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU116) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU116) : 0.0f);
                    } else {
                        jM5201copywmQWz5c = sizeColor;
                    }
                    TextKt.m3225Text4IGK_g(string116, (Modifier) null, jM5201copywmQWz5c, sp116, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder116, $composer3, 48, 1);
                if (bodyText.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer3.startReplaceGroup(-673684981);
                    ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                }
                                ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 48, 1);
                    $composer3.endReplaceGroup();
                } else if (isStreaming) {
                    $composer3.startReplaceGroup(-672161734);
                    ComposerKt.sourceInformation($composer3, "1656@91800L443");
                    Modifier modifier$iv$iv111112 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                    Alignment contentAlignment$iv116 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11111111114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv116, false);
                    int $changed$iv$iv11111111114 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111111114 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111111114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111112);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111111114 = (($changed$iv$iv11111111114 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11111111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11111111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11111111114);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11111111114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1111111111111111111114 = ($changed$iv$iv$iv11111111114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance116 = BoxScopeInstance.INSTANCE;
                    int i1111111111111111111115 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                    int $this$dp$iv116 = $dirty >> 3;
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv116 & 112) | 390, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-671705259);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1621571360);
                ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                if (trailingText3 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (i6 != 0) {
                    trailingText2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                }
                byte[] bytes118 = bodyText.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes118, "getBytes(...)");
                bytes = bytes118.length;
                if (bodyText.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = null;
                } else if (bytes >= 1024) {
                    StringCompanionObject stringCompanionObject117 = StringCompanionObject.INSTANCE;
                    str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = bytes + " B";
                }
                sizeLabel = str;
                isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                if (isDark) {
                    j = 4279900698L;
                } else {
                    j = 4293980400L;
                }
                long cardBg117 = ColorKt.Color(j);
                if (isDark) {
                    j2 = 4280361249L;
                } else {
                    j2 = 4293651435L;
                }
                long headerBg117 = ColorKt.Color(j2);
                if (isDark) {
                    j3 = 4282400832L;
                } else {
                    j3 = 4291940817L;
                }
                long cardBorder117 = ColorKt.Color(j3);
                $dirty = $dirty2;
                Modifier modifier$iv111113 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv111113 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv111113 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11111111115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111113, horizontalAlignment$iv111113, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11111111115 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11111111115 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111111115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111113);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111111115 = (($changed$iv$iv11111111115 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                trailingText3 = trailingText2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11111111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11111111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11111111115);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11111111115, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111111116 = ($changed$iv$iv$iv11111111115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance111113 = ColumnScopeInstance.INSTANCE;
                int i1111111111111111111117 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                $composer2 = $composer3;
                Modifier modifier$iv111114 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg117, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder117, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv111114 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv111114 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11111111116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111114, horizontalAlignment$iv111114, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11111111116 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11111111116 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111111116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111114);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111111116 = (($changed$iv$iv11111111116 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11111111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11111111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11111111116);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11111111116, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111111118 = ($changed$iv$iv$iv11111111116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance111114 = ColumnScopeInstance.INSTANCE;
                int i1111111111111111111119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                Modifier modifier$iv$iv111113 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg117, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical centerVertically117 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_1110 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11111111117 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_1110, centerVertically117, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv11111111117 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11111111117 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111111117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111113);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111111117 = (($changed$iv$iv11111111117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11111111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11111111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11111111117);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11111111117, ComposeUiNode.INSTANCE.getSetModifier());
                int i11111111111111111111110 = ($changed$iv$iv$iv11111111117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11111111111111111111111 = ((432 >> 6) & 112) | 6;
                RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421112 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421112, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                $composer3.startReplaceGroup(1176952258);
                ComposerKt.sourceInformation($composer3, "1620@89771L279");
                if (sizeLabel != null) {
                    if (isStreaming) {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = " received)";
                    } else {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = ")";
                    }
                    String string117 = sbAppend.append(str2).toString();
                    long sp117 = TextUnitKt.getSp(11);
                    if (isStreaming) {
                        long jM9419getWarn0d7_KjU117 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU117, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU117) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU117) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU117) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU117) : 0.0f);
                    } else {
                        jM5201copywmQWz5c = sizeColor;
                    }
                    TextKt.m3225Text4IGK_g(string117, (Modifier) null, jM5201copywmQWz5c, sp117, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder117, $composer3, 48, 1);
                if (bodyText.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer3.startReplaceGroup(-673684981);
                    ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                }
                                ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 48, 1);
                    $composer3.endReplaceGroup();
                } else if (isStreaming) {
                    $composer3.startReplaceGroup(-672161734);
                    ComposerKt.sourceInformation($composer3, "1656@91800L443");
                    Modifier modifier$iv$iv111114 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                    Alignment contentAlignment$iv117 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11111111118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv117, false);
                    int $changed$iv$iv11111111118 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11111111118 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111111118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111114);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11111111118 = (($changed$iv$iv11111111118 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11111111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11111111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11111111118);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11111111118, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11111111111111111111112 = ($changed$iv$iv$iv11111111118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance117 = BoxScopeInstance.INSTANCE;
                    int i11111111111111111111113 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                    int $this$dp$iv117 = $dirty >> 3;
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv117 & 112) | 390, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-671705259);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1621571360);
                ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                if (trailingText3 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                }
                $composer3.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str16 = trailingText3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str16, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 = 12582912;
        $dirty2 |= i4;
        if ((i & 256) != 0) {
            if ((100663296 & $changed) == 0) {
                if ($composer3.changed(scrollState)) {
                    i5 = 67108864;
                } else {
                    i5 = 33554432;
                }
            }
            i6 = i & 512;
            if (i6 != 0) {
                $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
                trailingText2 = trailingText;
            } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
                trailingText2 = trailingText;
                if ($composer3.changed(trailingText2)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                $dirty2 |= i7;
            } else {
                trailingText2 = trailingText;
            }
            if (($dirty2 & 306783379) == 306783378) {
                if (i6 != 0) {
                    trailingText2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                }
                byte[] bytes119 = bodyText.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes119, "getBytes(...)");
                bytes = bytes119.length;
                if (bodyText.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = null;
                } else if (bytes >= 1024) {
                    StringCompanionObject stringCompanionObject118 = StringCompanionObject.INSTANCE;
                    str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = bytes + " B";
                }
                sizeLabel = str;
                isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                if (isDark) {
                    j = 4279900698L;
                } else {
                    j = 4293980400L;
                }
                long cardBg118 = ColorKt.Color(j);
                if (isDark) {
                    j2 = 4280361249L;
                } else {
                    j2 = 4293651435L;
                }
                long headerBg118 = ColorKt.Color(j2);
                if (isDark) {
                    j3 = 4282400832L;
                } else {
                    j3 = 4291940817L;
                }
                long cardBorder118 = ColorKt.Color(j3);
                $dirty = $dirty2;
                Modifier modifier$iv111115 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv111115 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv111115 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11111111119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111115, horizontalAlignment$iv111115, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11111111119 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11111111119 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111111119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111115);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111111119 = (($changed$iv$iv11111111119 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                trailingText3 = trailingText2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11111111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11111111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11111111119);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11111111119, ComposeUiNode.INSTANCE.getSetModifier());
                int i11111111111111111111114 = ($changed$iv$iv$iv11111111119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance111115 = ColumnScopeInstance.INSTANCE;
                int i11111111111111111111115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                $composer2 = $composer3;
                Modifier modifier$iv111116 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg118, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder118, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv111116 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv111116 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111111111110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111116, horizontalAlignment$iv111116, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111111111110 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111111110 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111111110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111116);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111111110 = (($changed$iv$iv111111111110 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111111111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv111111111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111111111110);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111111111110, ComposeUiNode.INSTANCE.getSetModifier());
                int i11111111111111111111116 = ($changed$iv$iv$iv111111111110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance111116 = ColumnScopeInstance.INSTANCE;
                int i11111111111111111111117 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                Modifier modifier$iv$iv111115 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg118, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical centerVertically118 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_1111 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv111111111111 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_1111, centerVertically118, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv111111111111 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111111111 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111111111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111115);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111111111 = (($changed$iv$iv111111111111 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111111111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111111111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash111111111111);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111111111111, ComposeUiNode.INSTANCE.getSetModifier());
                int i11111111111111111111118 = ($changed$iv$iv$iv111111111111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11111111111111111111119 = ((432 >> 6) & 112) | 6;
                RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421113 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421113, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                $composer3.startReplaceGroup(1176952258);
                ComposerKt.sourceInformation($composer3, "1620@89771L279");
                if (sizeLabel != null) {
                    if (isStreaming) {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = " received)";
                    } else {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = ")";
                    }
                    String string118 = sbAppend.append(str2).toString();
                    long sp118 = TextUnitKt.getSp(11);
                    if (isStreaming) {
                        long jM9419getWarn0d7_KjU118 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU118, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU118) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU118) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU118) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU118) : 0.0f);
                    } else {
                        jM5201copywmQWz5c = sizeColor;
                    }
                    TextKt.m3225Text4IGK_g(string118, (Modifier) null, jM5201copywmQWz5c, sp118, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder118, $composer3, 48, 1);
                if (bodyText.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer3.startReplaceGroup(-673684981);
                    ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                }
                                ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 48, 1);
                    $composer3.endReplaceGroup();
                } else if (isStreaming) {
                    $composer3.startReplaceGroup(-672161734);
                    ComposerKt.sourceInformation($composer3, "1656@91800L443");
                    Modifier modifier$iv$iv111116 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                    Alignment contentAlignment$iv118 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111111111112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv118, false);
                    int $changed$iv$iv111111111112 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111111111112 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111111112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111116);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111111111112 = (($changed$iv$iv111111111112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111111111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111111111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111111111112);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv111111111112, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111111111111110 = ($changed$iv$iv$iv111111111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance118 = BoxScopeInstance.INSTANCE;
                    int i111111111111111111111111 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                    int $this$dp$iv118 = $dirty >> 3;
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv118 & 112) | 390, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-671705259);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1621571360);
                ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                if (trailingText3 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                if (i6 != 0) {
                    trailingText2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
                }
                byte[] bytes1110 = bodyText.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes1110, "getBytes(...)");
                bytes = bytes1110.length;
                if (bodyText.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = null;
                } else if (bytes >= 1024) {
                    StringCompanionObject stringCompanionObject119 = StringCompanionObject.INSTANCE;
                    str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = bytes + " B";
                }
                sizeLabel = str;
                isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
                if (isDark) {
                    j = 4279900698L;
                } else {
                    j = 4293980400L;
                }
                long cardBg119 = ColorKt.Color(j);
                if (isDark) {
                    j2 = 4280361249L;
                } else {
                    j2 = 4293651435L;
                }
                long headerBg119 = ColorKt.Color(j2);
                if (isDark) {
                    j3 = 4282400832L;
                } else {
                    j3 = 4291940817L;
                }
                long cardBorder119 = ColorKt.Color(j3);
                $dirty = $dirty2;
                Modifier modifier$iv111117 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv111117 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv111117 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111111111113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111117, horizontalAlignment$iv111117, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111111111113 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111111113 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111111113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111117);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111111113 = (($changed$iv$iv111111111113 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                trailingText3 = trailingText2;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111111111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111111111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash111111111113);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111111111113, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111111111111111112 = ($changed$iv$iv$iv111111111113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance111117 = ColumnScopeInstance.INSTANCE;
                int i111111111111111111111113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
                $composer2 = $composer3;
                Modifier modifier$iv111118 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg119, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder119, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv111118 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv111118 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv111111111114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111118, horizontalAlignment$iv111118, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv111111111114 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111111114 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111111114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111118);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111111114 = (($changed$iv$iv111111111114 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111111111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv111111111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111111111114);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111111111114, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111111111111111114 = ($changed$iv$iv$iv111111111114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance111118 = ColumnScopeInstance.INSTANCE;
                int i111111111111111111111115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
                Modifier modifier$iv$iv111117 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg119, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical centerVertically119 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_1112 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv111111111115 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_1112, centerVertically119, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv111111111115 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv111111111115 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111111111115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111117);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv111111111115 = (($changed$iv$iv111111111115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111111111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111111111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash111111111115);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111111111115, ComposeUiNode.INSTANCE.getSetModifier());
                int i111111111111111111111116 = ($changed$iv$iv$iv111111111115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111111111111111111111117 = ((432 >> 6) & 112) | 6;
                RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421114 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421114, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
                $composer3.startReplaceGroup(1176952258);
                ComposerKt.sourceInformation($composer3, "1620@89771L279");
                if (sizeLabel != null) {
                    if (isStreaming) {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = " received)";
                    } else {
                        sb = new StringBuilder();
                        sbAppend = sb.append("(").append(sizeLabel);
                        str2 = ")";
                    }
                    String string119 = sbAppend.append(str2).toString();
                    long sp119 = TextUnitKt.getSp(11);
                    if (isStreaming) {
                        long jM9419getWarn0d7_KjU119 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU119, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU119) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU119) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU119) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU119) : 0.0f);
                    } else {
                        jM5201copywmQWz5c = sizeColor;
                    }
                    TextKt.m3225Text4IGK_g(string119, (Modifier) null, jM5201copywmQWz5c, sp119, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder119, $composer3, 48, 1);
                if (bodyText.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    $composer3.startReplaceGroup(-673684981);
                    ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                    SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                                }
                                ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer3, 54), $composer3, 48, 1);
                    $composer3.endReplaceGroup();
                } else if (isStreaming) {
                    $composer3.startReplaceGroup(-672161734);
                    ComposerKt.sourceInformation($composer3, "1656@91800L443");
                    Modifier modifier$iv$iv111118 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                    Alignment contentAlignment$iv119 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111111111116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv119, false);
                    int $changed$iv$iv111111111116 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111111111116 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111111116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111118);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111111111116 = (($changed$iv$iv111111111116 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor4;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111111111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111111111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111111111116);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv111111111116, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111111111111111111111118 = ($changed$iv$iv$iv111111111116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance119 = BoxScopeInstance.INSTANCE;
                    int i111111111111111111111119 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                    int $this$dp$iv119 = $dirty >> 3;
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv119 & 112) | 390, 24);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-671705259);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1621571360);
                ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
                if (trailingText3 != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
                }
                $composer3.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final String str17 = trailingText3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str17, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 = 100663296;
        $dirty2 |= i5;
        i6 = i & 512;
        if (i6 != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
            trailingText2 = trailingText;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            trailingText2 = trailingText;
            if ($composer3.changed(trailingText2)) {
                i7 = 536870912;
            } else {
                i7 = 268435456;
            }
            $dirty2 |= i7;
        } else {
            trailingText2 = trailingText;
        }
        if (($dirty2 & 306783379) == 306783378) {
            if (i6 != 0) {
                trailingText2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
            }
            byte[] bytes1111 = bodyText.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes1111, "getBytes(...)");
            bytes = bytes1111.length;
            if (bodyText.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = null;
            } else if (bytes >= 1024) {
                StringCompanionObject stringCompanionObject1110 = StringCompanionObject.INSTANCE;
                str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = bytes + " B";
            }
            sizeLabel = str;
            isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
            if (isDark) {
                j = 4279900698L;
            } else {
                j = 4293980400L;
            }
            long cardBg1110 = ColorKt.Color(j);
            if (isDark) {
                j2 = 4280361249L;
            } else {
                j2 = 4293651435L;
            }
            long headerBg1110 = ColorKt.Color(j2);
            if (isDark) {
                j3 = 4282400832L;
            } else {
                j3 = 4291940817L;
            }
            long cardBorder1110 = ColorKt.Color(j3);
            $dirty = $dirty2;
            Modifier modifier$iv111119 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv111119 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv111119 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv111111111117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv111119, horizontalAlignment$iv111119, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv111111111117 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv111111111117 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv111111111117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111119);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv111111111117 = (($changed$iv$iv111111111117 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            trailingText3 = trailingText2;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv111111111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv111111111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash111111111117);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv111111111117, ComposeUiNode.INSTANCE.getSetModifier());
            int i1111111111111111111111110 = ($changed$iv$iv$iv111111111117 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance111119 = ColumnScopeInstance.INSTANCE;
            int i1111111111111111111111111 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
            $composer2 = $composer3;
            Modifier modifier$iv1111110 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg1110, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder1110, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv1111110 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv1111110 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv111111111118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1111110, horizontalAlignment$iv1111110, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv111111111118 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv111111111118 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv111111111118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1111110);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv111111111118 = (($changed$iv$iv111111111118 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv111111111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv111111111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash111111111118);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv111111111118, ComposeUiNode.INSTANCE.getSetModifier());
            int i1111111111111111111111112 = ($changed$iv$iv$iv111111111118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance1111110 = ColumnScopeInstance.INSTANCE;
            int i1111111111111111111111113 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
            Modifier modifier$iv$iv111119 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg1110, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
            Alignment.Vertical centerVertically1110 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_1113 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv111111111119 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_1113, centerVertically1110, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv111111111119 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv111111111119 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv111111111119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv111119);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv111111111119 = (($changed$iv$iv111111111119 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor3;
                $composer3.createNode(function2);
            } else {
                function2 = constructor3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111111111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111111111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111111111119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash111111111119);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111111111119, ComposeUiNode.INSTANCE.getSetModifier());
            int i1111111111111111111111114 = ($changed$iv$iv$iv111111111119 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i1111111111111111111111115 = ((432 >> 6) & 112) | 6;
            RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421115 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421115, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
            $composer3.startReplaceGroup(1176952258);
            ComposerKt.sourceInformation($composer3, "1620@89771L279");
            if (sizeLabel != null) {
                if (isStreaming) {
                    sb = new StringBuilder();
                    sbAppend = sb.append("(").append(sizeLabel);
                    str2 = " received)";
                } else {
                    sb = new StringBuilder();
                    sbAppend = sb.append("(").append(sizeLabel);
                    str2 = ")";
                }
                String string1110 = sbAppend.append(str2).toString();
                long sp1110 = TextUnitKt.getSp(11);
                if (isStreaming) {
                    long jM9419getWarn0d7_KjU1110 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU1110, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU1110) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU1110) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU1110) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU1110) : 0.0f);
                } else {
                    jM5201copywmQWz5c = sizeColor;
                }
                TextKt.m3225Text4IGK_g(string1110, (Modifier) null, jM5201copywmQWz5c, sp1110, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder1110, $composer3, 48, 1);
            if (bodyText.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                $composer3.startReplaceGroup(-673684981);
                ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                            }
                            ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 48, 1);
                $composer3.endReplaceGroup();
            } else if (isStreaming) {
                $composer3.startReplaceGroup(-672161734);
                ComposerKt.sourceInformation($composer3, "1656@91800L443");
                Modifier modifier$iv$iv1111110 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                Alignment contentAlignment$iv1110 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv1111111111110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv1110, false);
                int $changed$iv$iv1111111111110 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv1111111111110 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111111111110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1111110);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1111111111110 = (($changed$iv$iv1111111111110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor4;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1111111111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111111111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111111110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1111111111110);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1111111111110, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111111111111111111116 = ($changed$iv$iv$iv1111111111110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance1110 = BoxScopeInstance.INSTANCE;
                int i1111111111111111111111117 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                int $this$dp$iv1110 = $dirty >> 3;
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv1110 & 112) | 390, 24);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-671705259);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1621571360);
            ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
            if (trailingText3 != null) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i6 != 0) {
                trailingText2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1636191807, $dirty2, -1, "com.openminis.app.ui.chat.EditorCard (ChatToolDetailUI.kt:1564)");
            }
            byte[] bytes1112 = bodyText.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes1112, "getBytes(...)");
            bytes = bytes1112.length;
            if (bodyText.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = null;
            } else if (bytes >= 1024) {
                StringCompanionObject stringCompanionObject1111 = StringCompanionObject.INSTANCE;
                str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) bytes) / 1024.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = bytes + " B";
            }
            sizeLabel = str;
            isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
            if (isDark) {
                j = 4279900698L;
            } else {
                j = 4293980400L;
            }
            long cardBg1111 = ColorKt.Color(j);
            if (isDark) {
                j2 = 4280361249L;
            } else {
                j2 = 4293651435L;
            }
            long headerBg1111 = ColorKt.Color(j2);
            if (isDark) {
                j3 = 4282400832L;
            } else {
                j3 = 4291940817L;
            }
            long cardBorder1111 = ColorKt.Color(j3);
            $dirty = $dirty2;
            Modifier modifier$iv1111111 = PaddingKt.m836paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), scrollState, false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv1111111 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv1111111 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv1111111111111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1111111, horizontalAlignment$iv1111111, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv1111111111111 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv1111111111111 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111111111111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1111111);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv1111111111111 = (($changed$iv$iv1111111111111 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            trailingText3 = trailingText2;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv1111111111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv1111111111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111111111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash1111111111111);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1111111111111, ComposeUiNode.INSTANCE.getSetModifier());
            int i1111111111111111111111118 = ($changed$iv$iv$iv1111111111111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance1111111 = ColumnScopeInstance.INSTANCE;
            int i1111111111111111111111119 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1267408887, "C1593@88648L3619:ChatToolDetailUI.kt#6dln9g");
            $composer2 = $composer3;
            Modifier modifier$iv1111112 = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), cardBg1111, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), cardBorder1111, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv1111112 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv1111112 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv1111111111112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv1111112, horizontalAlignment$iv1111112, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv1111111111112 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv1111111111112 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111111111112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv1111112);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv1111111111112 = (($changed$iv$iv1111111111112 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1111111111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1111111111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111111112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1111111111112);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111111111112, ComposeUiNode.INSTANCE.getSetModifier());
            int i11111111111111111111111110 = ($changed$iv$iv$iv1111111111112 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance1111112 = ColumnScopeInstance.INSTANCE;
            int i11111111111111111111111111 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -674905388, "C1601@88927L1155,1627@90095L57:ChatToolDetailUI.kt#6dln9g");
            Modifier modifier$iv$iv1111111 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), headerBg1111, null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
            Alignment.Vertical centerVertically1111 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_1114 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv1111111111113 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_1114, centerVertically1111, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv1111111111113 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv1111111111113 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111111111113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1111111);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv1111111111113 = (($changed$iv$iv1111111111113 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor3;
                $composer3.createNode(function2);
            } else {
                function2 = constructor3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1111111111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1111111111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111111113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1111111111113);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1111111111113, ComposeUiNode.INSTANCE.getSetModifier());
            int i11111111111111111111111112 = ($changed$iv$iv$iv1111111111113 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i11111111111111111111111113 = ((432 >> 6) & 112) | 6;
            RowScope $this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421116 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 2125351105, "C1609@89278L87,1610@89382L327:ChatToolDetailUI.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$EditorCard_G5tiGz4_u24lambda_u2429_u24lambda_u2428_u24lambda_u2421116, Modifier.INSTANCE, 1.0f, false, 2, null), titleColor, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty & 14) | 199680 | (($dirty >> 3) & 896), 3120, 120784);
            $composer3.startReplaceGroup(1176952258);
            ComposerKt.sourceInformation($composer3, "1620@89771L279");
            if (sizeLabel != null) {
                if (isStreaming) {
                    sb = new StringBuilder();
                    sbAppend = sb.append("(").append(sizeLabel);
                    str2 = " received)";
                } else {
                    sb = new StringBuilder();
                    sbAppend = sb.append("(").append(sizeLabel);
                    str2 = ")";
                }
                String string1111 = sbAppend.append(str2).toString();
                long sp1111 = TextUnitKt.getSp(11);
                if (isStreaming) {
                    long jM9419getWarn0d7_KjU1111 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU1111, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU1111) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU1111) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU1111) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU1111) : 0.0f);
                } else {
                    jM5201copywmQWz5c = sizeColor;
                }
                TextKt.m3225Text4IGK_g(string1111, (Modifier) null, jM5201copywmQWz5c, sp1111, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            DividerKt.m2604HorizontalDivider9IZ8Weo(null, Dp.m7946constructorimpl((float) 0.5d), cardBorder1111, $composer3, 48, 1);
            if (bodyText.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                $composer3.startReplaceGroup(-673684981);
                ComposerKt.sourceInformation($composer3, "1642@91125L620,1642@91106L639");
                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(658835819, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$EditorCard$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C1646@91383L344:ChatToolDetailUI.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(658835819, $changed2, -1, "com.openminis.app.ui.chat.EditorCard.<anonymous>.<anonymous>.<anonymous> (ChatToolDetailUI.kt:1646)");
                            }
                            ChatToolDetailUIKt.m10454LazyRevealToolText8V94_ZQ(bodyText, bodyColor, scrollState, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(14)), false, $composer4, 3072, 16);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 48, 1);
                $composer3.endReplaceGroup();
            } else if (isStreaming) {
                $composer3.startReplaceGroup(-672161734);
                ComposerKt.sourceInformation($composer3, "1656@91800L443");
                Modifier modifier$iv$iv1111112 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(32), 1, null);
                Alignment contentAlignment$iv1111 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv1111111111114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv1111, false);
                int $changed$iv$iv1111111111114 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv1111111111114 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111111111114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv1111112);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1111111111114 = (($changed$iv$iv1111111111114 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor4;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1111111111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111111111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111111111114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1111111111114);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1111111111114, ComposeUiNode.INSTANCE.getSetModifier());
                int i11111111111111111111111114 = ($changed$iv$iv$iv1111111111114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance1111 = BoxScopeInstance.INSTANCE;
                int i11111111111111111111111115 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2128066488, "C1662@92034L191:ChatToolDetailUI.kt#6dln9g");
                int $this$dp$iv1111 = $dirty >> 3;
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), iconTint, Dp.m7946constructorimpl(2), 0L, 0, $composer3, ($this$dp$iv1111 & 112) | 390, 24);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-671705259);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1621571360);
            ComposerKt.sourceInformation($composer3, "1671@92316L40,1675@92470L10,1672@92369L203");
            if (trailingText3 != null) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                TextKt.m3225Text4IGK_g(trailingText3, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty >> 27) & 14) | 3120, 0, 131056);
            }
            $composer3.endReplaceGroup();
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
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str18 = trailingText3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatToolDetailUIKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatToolDetailUIKt.EditorCard_G5tiGz4$lambda$30(title, icon, iconTint, titleColor, sizeColor, bodyText, bodyColor, isStreaming, scrollState, str18, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
