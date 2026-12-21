package com.openminis.app.ui.chat.share;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DarkModeKt;
import androidx.compose.material.icons.outlined.HeightKt;
import androidx.compose.material.icons.outlined.LightModeKt;
import androidx.compose.material.icons.outlined.PhoneAndroidKt;
import androidx.compose.material.icons.outlined.TableChartKt;
import androidx.compose.material.icons.outlined.TabletAndroidKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.SecureFlagPolicy;
import androidx.core.content.FileProvider;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.StreamingMarkdownTextKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ChatPalette;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatSharePreviewScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001aG\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0001¢\u0006\u0002\u0010\r\u001aG\u0010\u000e\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010\r\u001a\u0015\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a \u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0000¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002²\u0006\u0018\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010 X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0006X\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010#X\u008a\u008e\u0002"}, d2 = {"ChatSharePreviewDialog", "", "groups", "", "Lcom/openminis/app/ui/chat/share/ChatShareCell;", "count", "", "request", "Lcom/openminis/app/ui/chat/share/ChatShareRequest;", "state", "Lcom/openminis/app/ui/chat/share/ChatSharePreviewState;", "onDismiss", "Lkotlin/Function0;", "(Ljava/util/List;ILcom/openminis/app/ui/chat/share/ChatShareRequest;Lcom/openminis/app/ui/chat/share/ChatSharePreviewState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ChatSharePreviewContent", "ChatShareImagePreview", "result", "Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Result;", "(Lcom/openminis/app/ui/chat/share/ChatExportRenderer$Result;Landroidx/compose/runtime/Composer;I)V", "ChatSharePdfPreview", "shareExport", "context", "Landroid/content/Context;", "file", "Ljava/io/File;", "format", "Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;", "app_githubDebug", "storedFormat", "toast", "Lcom/openminis/app/ui/chat/share/ChatShareToastMessage;", "progress", "Lkotlin/Pair;", "errorRes", "activeKey", "Lcom/openminis/app/ui/chat/share/RenderKey;"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ChatSharePreviewScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareImagePreview$lambda$53(ChatExportRenderer.Result result, int i, Composer composer, int i2) {
        ChatShareImagePreview(result, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePdfPreview$lambda$56(ChatExportRenderer.Result result, int i, Composer composer, int i2) {
        ChatSharePdfPreview(result, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePdfPreview$lambda$61(ChatExportRenderer.Result result, int i, Composer composer, int i2) {
        ChatSharePdfPreview(result, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ChatSharePreviewContent$lambda$47(List list, int i, ChatShareRequest chatShareRequest, ChatSharePreviewState chatSharePreviewState, Function0 function0, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        ChatSharePreviewContent(list, i, chatShareRequest, chatSharePreviewState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePreviewDialog$lambda$0(List list, int i, ChatShareRequest chatShareRequest, ChatSharePreviewState chatSharePreviewState, Function0 function0, int i2, Composer composer, int i3) {
        ChatSharePreviewDialog(list, i, chatShareRequest, chatSharePreviewState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void ChatSharePreviewDialog(final List<? extends List<ChatShareCell>> list, final int count, final ChatShareRequest request, final ChatSharePreviewState state, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(list, "groups");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-224027888);
        ComposerKt.sourceInformation($composer2, "C(ChatSharePreviewDialog)P(1!1,3,4)80@3564L230,77@3408L386:ChatSharePreviewScreen.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(count) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(request) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(state) ? 2048 : ChatShareImageStrips.STRIP;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-224027888, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatSharePreviewDialog (ChatSharePreviewScreen.kt:76)");
            }
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, (SecureFlagPolicy) null, false, false, (String) null, 39, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(213184921, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt.ChatSharePreviewDialog.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C81@3574L27,82@3675L11,82@3699L89,82@3610L178:ChatSharePreviewScreen.kt#nvadn7");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(213184921, $changed2, -1, "com.openminis.app.ui.chat.share.ChatSharePreviewDialog.<anonymous> (ChatSharePreviewScreen.kt:81)");
                        }
                        ChatShareSelectionScreenKt.ChatShareDialogSystemBars($composer3, 0);
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        long j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground-0d7_KjU();
                        final List<List<ChatShareCell>> list2 = list;
                        final int i = count;
                        final ChatShareRequest chatShareRequest = request;
                        final ChatSharePreviewState chatSharePreviewState = state;
                        final Function0<Unit> function1 = function0;
                        SurfaceKt.Surface-T9BRK9s(modifierFillMaxSize$default, (Shape) null, j, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(604372382, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt.ChatSharePreviewDialog.1.1
                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final void invoke(Composer $composer4, int $changed3) throws NoWhenBranchMatchedException {
                                ComposerKt.sourceInformation($composer4, "C83@3713L65:ChatSharePreviewScreen.kt#nvadn7");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(604372382, $changed3, -1, "com.openminis.app.ui.chat.share.ChatSharePreviewDialog.<anonymous>.<anonymous> (ChatSharePreviewScreen.kt:83)");
                                    }
                                    ChatSharePreviewScreenKt.ChatSharePreviewContent(list2, i, chatShareRequest, chatSharePreviewState, function1, $composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 12582918, 122);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 12) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSharePreviewScreenKt.ChatSharePreviewDialog$lambda$0(list, count, request, state, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void ChatSharePreviewContent(final List<? extends List<ChatShareCell>> list, final int count, final ChatShareRequest request, final ChatSharePreviewState state, final Function0<Unit> function0, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        int $dirty;
        ChatExportStage stage;
        int i;
        MutableState toast$delegate;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2;
        Composer $composer$iv;
        String str;
        final MutableState storedFormat$delegate;
        final MutableState storedFormat$delegate2;
        Function0 factory$iv$iv$iv3;
        Composer $composer3 = $composer.startRestartGroup(1411740547);
        ComposerKt.sourceInformation($composer3, "C(ChatSharePreviewContent)P(1!1,3,4)127@5585L7,128@5618L7,129@5643L28,130@5690L27,131@5753L7,132@5784L70,133@5883L33,133@5859L57,134@5936L54,143@6362L59,146@6512L268,151@6898L485,164@7671L57,165@7749L50,166@7820L39,171@8059L45,174@8176L2260,221@10442L6203:ChatSharePreviewScreen.kt#nvadn7");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(count) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changedInstance(request) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(state) ? 2048 : ChatShareImageStrips.STRIP;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1411740547, $dirty3, -1, "com.openminis.app.ui.chat.share.ChatSharePreviewContent (ChatSharePreviewScreen.kt:126)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            CompositionLocal this_$iv2 = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            View view = (View) objConsume2;
            CompositionContext parent = ComposablesKt.rememberCompositionContext($composer3, 0);
            Function2 prewarm = StreamingMarkdownTextKt.rememberMarkdownPrewarmer($composer3, 0);
            CompositionLocal this_$iv3 = ChatColorsKt.getLocalChatPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean appDark = ((ChatPalette) objConsume3).isDark();
            $composer3.startReplaceGroup(231347901);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                View rootView = view.getRootView();
                Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                Object value$iv = new ChatExportStage((ViewGroup) rootView, view, parent);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final ChatExportStage stage2 = (ChatExportStage) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(231351032);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(stage2);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj) {
                        return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$4$lambda$3(stage2, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(stage2, (Function1) it$iv2, $composer3, 0);
            $composer3.startReplaceGroup(231352749);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(stage2);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new ChatExportRenderer(stage2, prewarm);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            ChatExportRenderer renderer = (ChatExportRenderer) it$iv3;
            $composer3.endReplaceGroup();
            Boolean darkChoice = state.getDarkChoice();
            final boolean dark = darkChoice != null ? darkChoice.booleanValue() : appDark;
            $composer3.startReplaceGroup(231366386);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            Object value$iv4 = $composer3.rememberedValue();
            if (value$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default(ChatSharePrefs.INSTANCE.format(context), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
            }
            MutableState storedFormat$delegate3 = (MutableState) value$iv4;
            $composer3.endReplaceGroup();
            final SnapshotStateMap<RenderKey, Rendered> rendered = state.getRendered();
            SnapshotStateMap<Boolean, Boolean> imageFailedWidths = state.getImageFailedWidths();
            EffectsKt.DisposableEffect(state, new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj) {
                    return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$18(state, rendered, state, (DisposableEffectScope) obj);
                }
            }, $composer3, ($dirty3 >> 9) & 14);
            $composer3.startReplaceGroup(231383964);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(list);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                int i2 = 0;
                LinkedHashMap m = new LinkedHashMap();
                Iterable $this$forEach$iv = request.getMessages();
                for (Object element$iv : $this$forEach$iv) {
                    boolean invalid$iv4 = invalid$iv3;
                    ChatMessage it = (ChatMessage) element$iv;
                    m.putIfAbsent(it.getId(), it);
                    invalid$iv3 = invalid$iv4;
                    it$iv4 = it$iv4;
                    $dirty3 = $dirty3;
                }
                $dirty = $dirty3;
                List<ChatShareEstimateInput> listEstimateInputs = ChatShareContent.INSTANCE.estimateInputs(list, m);
                Iterable $this$associateWith$iv = CollectionsKt.listOf(new Boolean[]{false, true});
                Object result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
                Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;
                int $i$f$associateWithTo = 0;
                for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
                    Iterable $this$associateWith$iv2 = $this$associateWith$iv;
                    int $i$f$associateWithTo2 = $i$f$associateWithTo;
                    boolean wide = ((Boolean) element$iv$iv).booleanValue();
                    ((Map) result$iv).put(element$iv$iv, Boolean.valueOf(ChatShareHeightEstimate.INSTANCE.tooTallForImage(ChatShareHeightEstimate.INSTANCE.points(listEstimateInputs, ChatExportRenderer.INSTANCE.rowWidthDp(wide, context)))));
                    $this$associateWith$iv = $this$associateWith$iv2;
                    $this$associateWithTo$iv$iv = $this$associateWithTo$iv$iv;
                    $i$f$associateWithTo = $i$f$associateWithTo2;
                    stage2 = stage2;
                    i2 = i2;
                }
                stage = stage2;
                Object value$iv5 = (Map) result$iv;
                $composer3.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            } else {
                $dirty = $dirty3;
                stage = stage2;
            }
            Map estimatedTooTall = (Map) it$iv4;
            $composer3.endReplaceGroup();
            boolean imageUnavailable = Intrinsics.areEqual(estimatedTooTall.get(Boolean.valueOf(state.getWideLayout())), true) || Intrinsics.areEqual(imageFailedWidths.get(Boolean.valueOf(state.getWideLayout())), true);
            ChatExportOptions.Format format = imageUnavailable ? ChatExportOptions.Format.PDF : ChatSharePreviewContent$lambda$15(storedFormat$delegate3);
            $composer3.startReplaceGroup(231408272);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv5 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(231410761);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv6 = mutableStateMutableStateOf$default2;
            }
            MutableState progress$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(231413022);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default3);
                it$iv7 = mutableStateMutableStateOf$default3;
            }
            MutableState errorRes$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(231420676);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                i = 2;
                toast$delegate = null;
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default4);
                it$iv8 = mutableStateMutableStateOf$default4;
            } else {
                i = 2;
                toast$delegate = null;
            }
            MutableState activeKey$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            RenderKey key = new RenderKey(format, state.getWideLayout(), dark, state.getAdaptiveTables());
            int i3 = i;
            EffectsKt.LaunchedEffect(key, new AnonymousClass3(rendered, key, list, renderer, request, state, imageFailedWidths, state, context, errorRes$delegate, activeKey$delegate, progress$delegate, null), $composer3, 0);
            Modifier modifier$iv = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, toast$delegate));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i5 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$ChatSharePreviewContent_u24lambda_u2446 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 794255168, "C224@10587L54,225@10665L38,227@10770L590,223@10550L821,246@11522L7,242@11380L2630,293@14062L7,293@14019L81,294@14121L47,295@14190L48,296@14262L50,297@14340L49,298@14414L46,299@14486L47,300@14559L82,301@14667L95,302@14793L89,303@14908L47,305@15060L1579:ChatSharePreviewScreen.kt#nvadn7");
            Rendered current = (Rendered) rendered.get(key);
            ChatShareSelectionScreenKt.ChatShareTopBar(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(count)}, $composer3, 0), StringResources_androidKt.stringResource(R.string.common_cancel, $composer3, 0), function0, null, null, ComposableLambdaKt.rememberComposableLambda(-358313618, true, new ChatSharePreviewScreenKt$ChatSharePreviewContent$4$1(current, context, key), $composer3, 54), $composer3, (($dirty >> 6) & 896) | 196608, 24);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatSharePreviewContent_u24lambda_u2446, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            CompositionLocal this_$iv4 = ChatColorsKt.getLocalChatPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer3.consume(this_$iv4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(modifierFillMaxWidth$default, ((ChatPalette) objConsume4).getSecondaryBg-0d7_KjU(), (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            $composer2 = $composer3;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i7 = ((0 >> 6) & 112) | 6;
            BoxScope $this$ChatSharePreviewContent_u24lambda_u2446_u24lambda_u2442 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -844942546, "C283@13421L50,287@13620L60,288@13715L55,284@13484L386,291@13914L34,291@13883L117:ChatSharePreviewScreen.kt#nvadn7");
            $composer3.startReplaceGroup(249836563);
            ComposerKt.sourceInformation($composer3, "");
            if (current != null) {
                $composer3.startMovableGroup(249846376, current.getResult().getFile());
                ComposerKt.sourceInformation($composer3, "");
                if (key.getFormat() == ChatExportOptions.Format.PDF) {
                    $composer3.startReplaceGroup(249849240);
                    ComposerKt.sourceInformation($composer3, "253@11980L35");
                    ChatSharePdfPreview(current.getResult(), $composer3, 0);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(249851194);
                    ComposerKt.sourceInformation($composer3, "254@12041L37");
                    ChatShareImagePreview(current.getResult(), $composer3, 0);
                    $composer3.endReplaceGroup();
                }
                $composer3.endMovableGroup();
            }
            $composer3.endReplaceGroup();
            Pair<Integer, Integer> pairChatSharePreviewContent$lambda$27 = ChatSharePreviewContent$lambda$27(progress$delegate);
            Integer err = ChatSharePreviewContent$lambda$30(errorRes$delegate);
            if (pairChatSharePreviewContent$lambda$27 != null) {
                $composer3.startReplaceGroup(-844364769);
                ComposerKt.sourceInformation($composer3, "266@12590L11,260@12216L878");
                Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                $composer$iv = $composer3;
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                Modifier modifier$iv$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip($this$ChatSharePreviewContent_u24lambda_u2446_u24lambda_u2442.align(Modifier.Companion, Alignment.Companion.getCenter()), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh-0d7_KjU(), 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(20));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(vertical, centerHorizontally, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv3 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i9 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2006781936, "C269@12725L80,271@12866L44,273@13025L11,270@12826L250:ChatSharePreviewScreen.kt#nvadn7");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), 0L, Dp.constructor-impl((float) 2.5d), 0L, 0, $composer3, 390, 26);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_creating, $composer3, 0) + " " + pairChatSharePreviewContent$lambda$27.getFirst() + "/" + pairChatSharePreviewContent$lambda$27.getSecond(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            } else {
                $composer$iv = $composer3;
                str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                if (err == null || current != null) {
                    $composer3.startReplaceGroup(-843206547);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-843441031);
                    ComposerKt.sourceInformation($composer3, "278@13201L19,277@13168L212");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(err.intValue(), $composer3, 0), PaddingKt.padding-3ABfNKs($this$ChatSharePreviewContent_u24lambda_u2446_u24lambda_u2442.align(Modifier.Companion, Alignment.Companion.getCenter()), Dp.constructor-impl(16)), OmegaTokens.INSTANCE.getBad-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131064);
                    $composer3.endReplaceGroup();
                }
            }
            final String tooLong = StringResources_androidKt.stringResource(R.string.chat_share_too_long_image, $composer3, 0);
            $composer3.startReplaceGroup(249901745);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changedInstance(context);
            Object it$iv9 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
                storedFormat$delegate = storedFormat$delegate3;
                Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda12
                    public final Object invoke(Object obj) {
                        return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$46$lambda$42$lambda$37$lambda$36(context, storedFormat$delegate, (ChatExportOptions.Format) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv9 = value$iv6;
            } else {
                storedFormat$delegate = storedFormat$delegate3;
            }
            Function1 function1 = (Function1) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(249904780);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changed(tooLong);
            Object it$iv10 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv10 == Composer.Companion.getEmpty()) {
                storedFormat$delegate2 = mutableState;
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$46$lambda$42$lambda$39$lambda$38(tooLong, storedFormat$delegate2);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv10 = value$iv7;
            } else {
                storedFormat$delegate2 = mutableState;
            }
            $composer3.endReplaceGroup();
            ChatSharePreviewControlsKt.ChatShareFormatSwitch(format, imageUnavailable, function1, (Function0) it$iv10, PaddingKt.padding-qDBjuR0$default($this$ChatSharePreviewContent_u24lambda_u2446_u24lambda_u2442.align(Modifier.Companion, Alignment.Companion.getTopCenter()), 0.0f, Dp.constructor-impl(10), 0.0f, 0.0f, 13, (Object) null), $composer3, 0, 0);
            ChatShareToastMessage chatShareToastMessageChatSharePreviewContent$lambda$24 = ChatSharePreviewContent$lambda$24(storedFormat$delegate2);
            $composer3.startReplaceGroup(249911127);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke(Object obj) {
                        return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$46$lambda$42$lambda$41$lambda$40(storedFormat$delegate2, (ChatShareToastMessage) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
                it$iv11 = value$iv8;
            }
            $composer3.endReplaceGroup();
            ChatSharePreviewControlsKt.ChatShareToast(chatShareToastMessageChatSharePreviewContent$lambda$24, (Function1) it$iv11, $this$ChatSharePreviewContent_u24lambda_u2446_u24lambda_u2442.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), $composer3, 48, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            CompositionLocal this_$iv5 = ChatColorsKt.getLocalChatPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, str);
            Object objConsume5 = $composer3.consume(this_$iv5);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume5).getSeparator-0d7_KjU(), $composer3, 48, 1);
            final String phone = StringResources_androidKt.stringResource(R.string.chat_share_width_phone, $composer3, 0);
            final String tablet = StringResources_androidKt.stringResource(R.string.chat_share_width_tablet, $composer3, 0);
            final String adaptive = StringResources_androidKt.stringResource(R.string.chat_share_table_adaptive, $composer3, 0);
            final String defaultWidth = StringResources_androidKt.stringResource(R.string.chat_share_table_default, $composer3, 0);
            final String darkLabel = StringResources_androidKt.stringResource(R.string.appearance_theme_dark, $composer3, 0);
            final String lightLabel = StringResources_androidKt.stringResource(R.string.appearance_theme_light, $composer3, 0);
            String widthLabel = StringResources_androidKt.stringResource(R.string.chat_share_width_label, new Object[]{state.getWideLayout() ? tablet : phone}, $composer3, 0);
            String tableLabel = StringResources_androidKt.stringResource(R.string.chat_share_table_label, new Object[]{state.getAdaptiveTables() ? adaptive : defaultWidth}, $composer3, 0);
            String appearanceLabel = StringResources_androidKt.stringResource(R.string.chat_share_appearance_label, new Object[]{dark ? darkLabel : lightLabel}, $composer3, 0);
            final String switchedTo = StringResources_androidKt.stringResource(R.string.chat_share_switched_to, $composer3, 0);
            ChatShareControl[] chatShareControlArr = new ChatShareControl[3];
            final MutableState toast$delegate2 = storedFormat$delegate2;
            chatShareControlArr[0] = new ChatShareControl(state.getWideLayout() ? TabletAndroidKt.getTabletAndroid(Icons.Outlined.INSTANCE) : PhoneAndroidKt.getPhoneAndroid(Icons.Outlined.INSTANCE), widthLabel, state.getWideLayout(), new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$46$lambda$43(context, tablet, phone, state, switchedTo, toast$delegate2);
                }
            }, 0.0f, 16, null);
            chatShareControlArr[1] = new ChatShareControl(state.getAdaptiveTables() ? HeightKt.getHeight(Icons.Outlined.INSTANCE) : TableChartKt.getTableChart(Icons.Outlined.INSTANCE), tableLabel, state.getAdaptiveTables(), new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$46$lambda$44(context, adaptive, defaultWidth, state, switchedTo, toast$delegate2);
                }
            }, state.getAdaptiveTables() ? 90.0f : 0.0f);
            chatShareControlArr[i3] = new ChatShareControl(dark ? DarkModeKt.getDarkMode(Icons.Filled.INSTANCE) : LightModeKt.getLightMode(Icons.Outlined.INSTANCE), appearanceLabel, dark, new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$46$lambda$45(dark, context, darkLabel, lightLabel, state, switchedTo, toast$delegate2);
                }
            }, 0.0f, 16, null);
            ChatSharePreviewControlsKt.ChatShareControlStrip(CollectionsKt.listOf(chatShareControlArr), $composer3, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$47(list, count, request, state, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatSharePreviewContent$lambda$4$lambda$3(final ChatExportStage $stage, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$lambda$4$lambda$3$$inlined$onDispose$1
            public void dispose() {
                $stage.dispose();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> ChatSharePreviewContent$lambda$12(ChatSharePreviewState $subtitle$delegate) {
        return $subtitle$delegate.getSubtitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatSharePreviewContent$lambda$13(ChatSharePreviewState $subtitle$delegate, List<String> list) {
        $subtitle$delegate.setSubtitle(list);
    }

    private static final ChatExportOptions.Format ChatSharePreviewContent$lambda$15(MutableState<ChatExportOptions.Format> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ChatExportOptions.Format) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatSharePreviewContent$lambda$18(final ChatSharePreviewState $state, SnapshotStateMap $rendered, ChatSharePreviewState $darkChoice$delegate, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        AppLogger.INSTANCE.info("ChatExport", "[ChatShare] preview composed state=" + $state.getId() + " cached=" + $rendered.size() + " dark=" + $darkChoice$delegate.getDarkChoice());
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$lambda$18$$inlined$onDispose$1
            public void dispose() {
                AppLogger.INSTANCE.info("ChatExport", "[ChatShare] preview left composition state=" + $state.getId());
            }
        };
    }

    private static final ChatShareToastMessage ChatSharePreviewContent$lambda$24(MutableState<ChatShareToastMessage> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ChatShareToastMessage) $this$getValue$iv.getValue();
    }

    private static final Pair<Integer, Integer> ChatSharePreviewContent$lambda$27(MutableState<Pair<Integer, Integer>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Pair) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatSharePreviewContent$lambda$28(MutableState<Pair<Integer, Integer>> mutableState, Pair<Integer, Integer> pair) {
        mutableState.setValue(pair);
    }

    private static final Integer ChatSharePreviewContent$lambda$30(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Integer) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatSharePreviewContent$lambda$31(MutableState<Integer> mutableState, Integer num) {
        mutableState.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RenderKey ChatSharePreviewContent$lambda$33(MutableState<RenderKey> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (RenderKey) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatSharePreviewContent$lambda$34(MutableState<RenderKey> mutableState, RenderKey renderKey) {
        mutableState.setValue(renderKey);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChatSharePreviewScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3", f = "ChatSharePreviewScreen.kt", i = {VoiceCorrectionDb.SCHEMA_VERSION}, l = {180, 189, 195}, m = "invokeSuspend", n = {"parts"}, s = {"L$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<RenderKey> $activeKey$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Integer> $errorRes$delegate;
        final /* synthetic */ List<List<ChatShareCell>> $groups;
        final /* synthetic */ SnapshotStateMap<Boolean, Boolean> $imageFailedWidths;
        final /* synthetic */ RenderKey $key;
        final /* synthetic */ MutableState<Pair<Integer, Integer>> $progress$delegate;
        final /* synthetic */ SnapshotStateMap<RenderKey, Rendered> $rendered;
        final /* synthetic */ ChatExportRenderer $renderer;
        final /* synthetic */ ChatShareRequest $request;
        final /* synthetic */ ChatSharePreviewState $state;
        final /* synthetic */ ChatSharePreviewState $subtitle$delegate;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(SnapshotStateMap<RenderKey, Rendered> snapshotStateMap, RenderKey renderKey, List<? extends List<ChatShareCell>> list, ChatExportRenderer chatExportRenderer, ChatShareRequest chatShareRequest, ChatSharePreviewState chatSharePreviewState, SnapshotStateMap<Boolean, Boolean> snapshotStateMap2, ChatSharePreviewState chatSharePreviewState2, Context context, MutableState<Integer> mutableState, MutableState<RenderKey> mutableState2, MutableState<Pair<Integer, Integer>> mutableState3, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$rendered = snapshotStateMap;
            this.$key = renderKey;
            this.$groups = list;
            this.$renderer = chatExportRenderer;
            this.$request = chatShareRequest;
            this.$state = chatSharePreviewState;
            this.$imageFailedWidths = snapshotStateMap2;
            this.$subtitle$delegate = chatSharePreviewState2;
            this.$context = context;
            this.$errorRes$delegate = mutableState;
            this.$activeKey$delegate = mutableState2;
            this.$progress$delegate = mutableState3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.$rendered, this.$key, this.$groups, this.$renderer, this.$request, this.$state, this.$imageFailedWidths, this.$subtitle$delegate, this.$context, this.$errorRes$delegate, this.$activeKey$delegate, this.$progress$delegate, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:126:0x00d0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:128:0x008e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:68:0x0125  */
        /* JADX WARN: Code duplicated, block: B:70:0x0145 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:72:0x0149  */
        /* JADX WARN: Code duplicated, block: B:76:0x01bc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:77:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:81:0x0207  */
        /* JADX WARN: Code duplicated, block: B:96:0x0259 A[PHI: r2
          0x0259: PHI (r2v9 '$result' java.lang.Object) = (r2v4 '$result' java.lang.Object), (r2v7 '$result' java.lang.Object), (r2v11 '$result' java.lang.Object) binds: [B:95:0x0257, B:100:0x02a2, B:104:0x02eb] A[DONT_GENERATE, DONT_INLINE]] */
        public final Object invokeSuspend(Object obj) {
            Object $result;
            List<String> listChatSharePreviewContent$lambda$12;
            Object $result2;
            ChatShareRequest chatShareRequest;
            ChatSharePreviewState chatSharePreviewState;
            Object $result3;
            Object element$iv;
            ChatMessage chatMessage;
            ChatMessage it;
            Long date;
            List<String> list;
            Object $result4;
            List<String> list2;
            Object objRender;
            Object $result5;
            Exception e;
            CancellationException e2;
            ChatExportError e3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        $result = obj;
                        if (this.$rendered.get(this.$key) != null) {
                            return Unit.INSTANCE;
                        }
                        listChatSharePreviewContent$lambda$12 = ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$12(this.$subtitle$delegate);
                        if (listChatSharePreviewContent$lambda$12 == null) {
                            List<List<ChatShareCell>> list3 = this.$groups;
                            chatShareRequest = this.$request;
                            chatSharePreviewState = this.$subtitle$delegate;
                            Iterable $this$forEach$iv$iv$iv = CollectionsKt.flatten(list3);
                            Collection destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                                ChatShareCell c = (ChatShareCell) element$iv$iv;
                                Iterable $this$firstOrNull$iv = chatShareRequest.getMessages();
                                Iterator it2 = $this$firstOrNull$iv.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        it = (ChatMessage) element$iv;
                                    } else {
                                        element$iv = null;
                                    }
                                    chatMessage = (ChatMessage) element$iv;
                                    if (chatMessage != null) {
                                        destination$iv$iv.add(chatMessage);
                                    }
                                } while (!Intrinsics.areEqual(it.getId(), c.getMessageId()));
                                chatMessage = (ChatMessage) element$iv;
                                if (chatMessage != null) {
                                    destination$iv$iv.add(chatMessage);
                                }
                            }
                            List covered = (List) destination$iv$iv;
                            try {
                                Function2<List<ChatMessage>, Continuation<? super Long>, Object> loadDate = chatShareRequest.getLoadDate();
                                this.L$0 = chatShareRequest;
                                this.L$1 = chatSharePreviewState;
                                this.label = 1;
                                Object objInvoke = loadDate.invoke(covered, this);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result = objInvoke;
                                $result3 = $result;
                                try {
                                    date = (Long) $result;
                                } catch (CancellationException e4) {
                                    throw e4;
                                } catch (Exception e5) {
                                    $result = $result3;
                                    $result3 = $result;
                                    date = null;
                                }
                                List<String> listChatExportSubtitle$default = ChatExportHeaderKt.chatExportSubtitle$default(chatShareRequest.getModelName(), date, null, 4, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$13(chatSharePreviewState, listChatExportSubtitle$default);
                                $result2 = $result3;
                                listChatSharePreviewContent$lambda$12 = listChatExportSubtitle$default;
                            } catch (CancellationException e6) {
                                throw e6;
                            } catch (Exception e7) {
                                $result3 = $result;
                                date = null;
                                List<String> listChatExportSubtitle$default2 = ChatExportHeaderKt.chatExportSubtitle$default(chatShareRequest.getModelName(), date, null, 4, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$13(chatSharePreviewState, listChatExportSubtitle$default2);
                                $result2 = $result3;
                                listChatSharePreviewContent$lambda$12 = listChatExportSubtitle$default2;
                                list = listChatSharePreviewContent$lambda$12;
                                if (this.$rendered.isEmpty()) {
                                    this.L$0 = list;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, null), (Continuation) this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result4 = $result2;
                                    list2 = list;
                                } else {
                                    $result4 = $result2;
                                    list2 = list;
                                }
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, this.$key);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, TuplesKt.to(Boxing.boxInt(0), Boxing.boxInt(this.$groups.size())));
                                ChatExportRenderer chatExportRenderer = this.$renderer;
                                List<List<ChatShareCell>> list4 = this.$groups;
                                List<ChatMessage> messages = this.$request.getMessages();
                                String title = this.$request.getTitle();
                                ChatExportOptions chatExportOptions = new ChatExportOptions(this.$key.getFormat(), this.$key.getWideLayout(), this.$key.getDark(), this.$key.getAdaptiveTables());
                                final RenderKey renderKey = this.$key;
                                final MutableState<RenderKey> mutableState = this.$activeKey$delegate;
                                final MutableState<Pair<Integer, Integer>> mutableState2 = this.$progress$delegate;
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 3;
                                objRender = chatExportRenderer.render(list4, messages, title, list2, chatExportOptions, new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj2, Object obj3) {
                                        return ChatSharePreviewScreenKt.AnonymousClass3.invokeSuspend$lambda$4(renderKey, mutableState, mutableState2, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                                    }
                                }, (Continuation) this);
                                if (objRender == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result5 = objRender;
                                ChatExportRenderer.Result result = (ChatExportRenderer.Result) $result5;
                                this.$rendered.put(this.$key, new Rendered(result));
                                AppLogger.INSTANCE.info("ChatExport", "[ChatShare] rendered state=" + this.$state.getId() + " key=" + this.$key);
                                if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                    ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                    ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                                }
                                return Unit.INSTANCE;
                            }
                        } else {
                            $result2 = $result;
                        }
                        list = listChatSharePreviewContent$lambda$12;
                        if (this.$rendered.isEmpty()) {
                            this.L$0 = list;
                            this.L$1 = null;
                            this.label = 2;
                            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result4 = $result2;
                            list2 = list;
                        } else {
                            $result4 = $result2;
                            list2 = list;
                        }
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, null);
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, this.$key);
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, TuplesKt.to(Boxing.boxInt(0), Boxing.boxInt(this.$groups.size())));
                        try {
                            ChatExportRenderer chatExportRenderer2 = this.$renderer;
                            List<List<ChatShareCell>> list5 = this.$groups;
                            List<ChatMessage> messages2 = this.$request.getMessages();
                            String title2 = this.$request.getTitle();
                            ChatExportOptions chatExportOptions2 = new ChatExportOptions(this.$key.getFormat(), this.$key.getWideLayout(), this.$key.getDark(), this.$key.getAdaptiveTables());
                            final RenderKey renderKey2 = this.$key;
                            final MutableState mutableState3 = this.$activeKey$delegate;
                            final MutableState mutableState4 = this.$progress$delegate;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 3;
                            objRender = chatExportRenderer2.render(list5, messages2, title2, list2, chatExportOptions2, new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj2, Object obj3) {
                                    return ChatSharePreviewScreenKt.AnonymousClass3.invokeSuspend$lambda$4(renderKey2, mutableState3, mutableState4, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                                }
                            }, (Continuation) this);
                            if (objRender == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result5 = objRender;
                            ChatExportRenderer.Result result2 = (ChatExportRenderer.Result) $result5;
                            this.$rendered.put(this.$key, new Rendered(result2));
                            AppLogger.INSTANCE.info("ChatExport", "[ChatShare] rendered state=" + this.$state.getId() + " key=" + this.$key);
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                            return Unit.INSTANCE;
                        } catch (ChatExportError.ImageTooLarge e8) {
                            $result5 = $result4;
                            AppLogger.INSTANCE.info("ChatExport", "[ChatExport] image too tall at wide=" + this.$key.getWideLayout() + " - switching to PDF");
                            this.$imageFailedWidths.put(Boxing.boxBoolean(this.$key.getWideLayout()), Boxing.boxBoolean(true));
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                        } catch (ChatExportError e9) {
                            e3 = e9;
                            $result5 = $result4;
                            AppLogger.INSTANCE.info("ChatExport", "[ChatExport] failed: " + Reflection.getOrCreateKotlinClass(e3.getClass()).getSimpleName());
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, Boxing.boxInt(e3.getMessageRes()));
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                        } catch (CancellationException e10) {
                            e2 = e10;
                            AppLogger.INSTANCE.info("ChatExport", "[ChatExport] superseded or cancelled");
                            throw e2;
                        } catch (Exception e11) {
                            e = e11;
                            $result5 = $result4;
                            AppLogger.INSTANCE.error("ChatExport", "[ChatExport] failed: " + e.getMessage());
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, Boxing.boxInt(R.string.chat_share_error_write_failed));
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                        } catch (Throwable th) {
                            e = th;
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                            throw e;
                        }
                        break;
                        break;
                    case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                        $result = obj;
                        chatSharePreviewState = (ChatSharePreviewState) this.L$1;
                        chatShareRequest = (ChatShareRequest) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            $result3 = $result;
                            date = (Long) $result;
                            break;
                        } catch (CancellationException e12) {
                            throw e12;
                        } catch (Exception e13) {
                            $result3 = $result;
                            date = null;
                            List<String> listChatExportSubtitle$default3 = ChatExportHeaderKt.chatExportSubtitle$default(chatShareRequest.getModelName(), date, null, 4, null);
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$13(chatSharePreviewState, listChatExportSubtitle$default3);
                            $result2 = $result3;
                            listChatSharePreviewContent$lambda$12 = listChatExportSubtitle$default3;
                            list = listChatSharePreviewContent$lambda$12;
                            if (this.$rendered.isEmpty()) {
                                this.L$0 = list;
                                this.L$1 = null;
                                this.label = 2;
                                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, null), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result4 = $result2;
                                list2 = list;
                            } else {
                                $result4 = $result2;
                                list2 = list;
                            }
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, null);
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, this.$key);
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, TuplesKt.to(Boxing.boxInt(0), Boxing.boxInt(this.$groups.size())));
                            ChatExportRenderer chatExportRenderer3 = this.$renderer;
                            List<List<ChatShareCell>> list6 = this.$groups;
                            List<ChatMessage> messages3 = this.$request.getMessages();
                            String title3 = this.$request.getTitle();
                            ChatExportOptions chatExportOptions3 = new ChatExportOptions(this.$key.getFormat(), this.$key.getWideLayout(), this.$key.getDark(), this.$key.getAdaptiveTables());
                            final RenderKey renderKey3 = this.$key;
                            final MutableState mutableState5 = this.$activeKey$delegate;
                            final MutableState mutableState6 = this.$progress$delegate;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 3;
                            objRender = chatExportRenderer3.render(list6, messages3, title3, list2, chatExportOptions3, new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj2, Object obj3) {
                                    return ChatSharePreviewScreenKt.AnonymousClass3.invokeSuspend$lambda$4(renderKey3, mutableState5, mutableState6, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                                }
                            }, (Continuation) this);
                            if (objRender == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result5 = objRender;
                            ChatExportRenderer.Result result3 = (ChatExportRenderer.Result) $result5;
                            this.$rendered.put(this.$key, new Rendered(result3));
                            AppLogger.INSTANCE.info("ChatExport", "[ChatShare] rendered state=" + this.$state.getId() + " key=" + this.$key);
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                            return Unit.INSTANCE;
                        }
                        List<String> listChatExportSubtitle$default4 = ChatExportHeaderKt.chatExportSubtitle$default(chatShareRequest.getModelName(), date, null, 4, null);
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$13(chatSharePreviewState, listChatExportSubtitle$default4);
                        $result2 = $result3;
                        listChatSharePreviewContent$lambda$12 = listChatExportSubtitle$default4;
                        list = listChatSharePreviewContent$lambda$12;
                        if (this.$rendered.isEmpty()) {
                            this.L$0 = list;
                            this.L$1 = null;
                            this.label = 2;
                            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$context, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result4 = $result2;
                            list2 = list;
                        } else {
                            $result4 = $result2;
                            list2 = list;
                        }
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, null);
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, this.$key);
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, TuplesKt.to(Boxing.boxInt(0), Boxing.boxInt(this.$groups.size())));
                        ChatExportRenderer chatExportRenderer4 = this.$renderer;
                        List<List<ChatShareCell>> list7 = this.$groups;
                        List<ChatMessage> messages4 = this.$request.getMessages();
                        String title4 = this.$request.getTitle();
                        ChatExportOptions chatExportOptions4 = new ChatExportOptions(this.$key.getFormat(), this.$key.getWideLayout(), this.$key.getDark(), this.$key.getAdaptiveTables());
                        final RenderKey renderKey4 = this.$key;
                        final MutableState mutableState7 = this.$activeKey$delegate;
                        final MutableState mutableState8 = this.$progress$delegate;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 3;
                        objRender = chatExportRenderer4.render(list7, messages4, title4, list2, chatExportOptions4, new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj2, Object obj3) {
                                return ChatSharePreviewScreenKt.AnonymousClass3.invokeSuspend$lambda$4(renderKey4, mutableState7, mutableState8, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                            }
                        }, (Continuation) this);
                        if (objRender == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result5 = objRender;
                        ChatExportRenderer.Result result4 = (ChatExportRenderer.Result) $result5;
                        this.$rendered.put(this.$key, new Rendered(result4));
                        AppLogger.INSTANCE.info("ChatExport", "[ChatShare] rendered state=" + this.$state.getId() + " key=" + this.$key);
                        if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                        }
                        return Unit.INSTANCE;
                    case 2:
                        $result2 = obj;
                        list = (List) this.L$0;
                        ResultKt.throwOnFailure($result2);
                        $result4 = $result2;
                        list2 = list;
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, null);
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, this.$key);
                        ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, TuplesKt.to(Boxing.boxInt(0), Boxing.boxInt(this.$groups.size())));
                        ChatExportRenderer chatExportRenderer5 = this.$renderer;
                        List<List<ChatShareCell>> list8 = this.$groups;
                        List<ChatMessage> messages5 = this.$request.getMessages();
                        String title5 = this.$request.getTitle();
                        ChatExportOptions chatExportOptions5 = new ChatExportOptions(this.$key.getFormat(), this.$key.getWideLayout(), this.$key.getDark(), this.$key.getAdaptiveTables());
                        final RenderKey renderKey5 = this.$key;
                        final MutableState mutableState9 = this.$activeKey$delegate;
                        final MutableState mutableState10 = this.$progress$delegate;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 3;
                        objRender = chatExportRenderer5.render(list8, messages5, title5, list2, chatExportOptions5, new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj2, Object obj3) {
                                return ChatSharePreviewScreenKt.AnonymousClass3.invokeSuspend$lambda$4(renderKey5, mutableState9, mutableState10, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                            }
                        }, (Continuation) this);
                        if (objRender == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result5 = objRender;
                        ChatExportRenderer.Result result5 = (ChatExportRenderer.Result) $result5;
                        this.$rendered.put(this.$key, new Rendered(result5));
                        AppLogger.INSTANCE.info("ChatExport", "[ChatShare] rendered state=" + this.$state.getId() + " key=" + this.$key);
                        if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                        }
                        return Unit.INSTANCE;
                    case 3:
                        $result5 = obj;
                        try {
                            ResultKt.throwOnFailure($result5);
                            $result4 = $result5;
                            ChatExportRenderer.Result result6 = (ChatExportRenderer.Result) $result5;
                            this.$rendered.put(this.$key, new Rendered(result6));
                            AppLogger.INSTANCE.info("ChatExport", "[ChatShare] rendered state=" + this.$state.getId() + " key=" + this.$key);
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                        } catch (ChatExportError.ImageTooLarge e14) {
                            AppLogger.INSTANCE.info("ChatExport", "[ChatExport] image too tall at wide=" + this.$key.getWideLayout() + " - switching to PDF");
                            this.$imageFailedWidths.put(Boxing.boxBoolean(this.$key.getWideLayout()), Boxing.boxBoolean(true));
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                        } catch (ChatExportError e15) {
                            e3 = e15;
                            AppLogger.INSTANCE.info("ChatExport", "[ChatExport] failed: " + Reflection.getOrCreateKotlinClass(e3.getClass()).getSimpleName());
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, Boxing.boxInt(e3.getMessageRes()));
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                        } catch (CancellationException e16) {
                            e2 = e16;
                            AppLogger.INSTANCE.info("ChatExport", "[ChatExport] superseded or cancelled");
                            throw e2;
                        } catch (Exception e17) {
                            e = e17;
                            AppLogger.INSTANCE.error("ChatExport", "[ChatExport] failed: " + e.getMessage());
                            ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$31(this.$errorRes$delegate, Boxing.boxInt(R.string.chat_share_error_write_failed));
                            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33(this.$activeKey$delegate), this.$key)) {
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28(this.$progress$delegate, null);
                                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$34(this.$activeKey$delegate, null);
                            }
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                e = th2;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: ChatSharePreviewScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePreviewContent$3$1", f = "ChatSharePreviewScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$context, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ChatExportRenderer.INSTANCE.clearExports(this.$context);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4(RenderKey $key, MutableState $activeKey$delegate, MutableState $progress$delegate, int done, int total) {
            if (Intrinsics.areEqual(ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$33($activeKey$delegate), $key)) {
                ChatSharePreviewScreenKt.ChatSharePreviewContent$lambda$28($progress$delegate, TuplesKt.to(Integer.valueOf(done), Integer.valueOf(total)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePreviewContent$lambda$46$lambda$42$lambda$37$lambda$36(Context $context, MutableState $storedFormat$delegate, ChatExportOptions.Format it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $storedFormat$delegate.setValue(it);
        ChatSharePrefs.INSTANCE.setFormat($context, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePreviewContent$lambda$46$lambda$42$lambda$39$lambda$38(String $tooLong, MutableState $toast$delegate) {
        $toast$delegate.setValue(new ChatShareToastMessage($tooLong, true));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePreviewContent$lambda$46$lambda$42$lambda$41$lambda$40(MutableState $toast$delegate, ChatShareToastMessage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (ChatSharePreviewContent$lambda$24($toast$delegate) == it) {
            $toast$delegate.setValue(null);
        }
        return Unit.INSTANCE;
    }

    private static final void ChatSharePreviewContent$lambda$46$switched(String switchedTo, MutableState<ChatShareToastMessage> mutableState, String label) {
        String str = String.format(switchedTo, Arrays.copyOf(new Object[]{label}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mutableState.setValue(new ChatShareToastMessage(str, false, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePreviewContent$lambda$46$lambda$43(Context $context, String $tablet, String $phone, ChatSharePreviewState $wideLayout$delegate, String $switchedTo, MutableState $toast$delegate) {
        $wideLayout$delegate.setWideLayout(!$wideLayout$delegate.getWideLayout());
        String string = $context.getString(R.string.chat_share_width_label, $wideLayout$delegate.getWideLayout() ? $tablet : $phone);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ChatSharePreviewContent$lambda$46$switched($switchedTo, $toast$delegate, string);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePreviewContent$lambda$46$lambda$44(Context $context, String $adaptive, String $defaultWidth, ChatSharePreviewState $adaptiveTables$delegate, String $switchedTo, MutableState $toast$delegate) {
        $adaptiveTables$delegate.setAdaptiveTables(!$adaptiveTables$delegate.getAdaptiveTables());
        String string = $context.getString(R.string.chat_share_table_label, $adaptiveTables$delegate.getAdaptiveTables() ? $adaptive : $defaultWidth);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ChatSharePreviewContent$lambda$46$switched($switchedTo, $toast$delegate, string);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSharePreviewContent$lambda$46$lambda$45(boolean $dark, Context $context, String $darkLabel, String $lightLabel, ChatSharePreviewState $darkChoice$delegate, String $switchedTo, MutableState $toast$delegate) {
        boolean next = !$dark;
        $darkChoice$delegate.setDarkChoice(Boolean.valueOf(next));
        String string = $context.getString(R.string.chat_share_appearance_label, next ? $darkLabel : $lightLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ChatSharePreviewContent$lambda$46$switched($switchedTo, $toast$delegate, string);
        return Unit.INSTANCE;
    }

    private static final void ChatShareImagePreview(final ChatExportRenderer.Result result, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1895223235);
        ComposerKt.sourceInformation($composer2, "C(ChatShareImagePreview)344@16795L102,345@16927L32,345@16902L57,351@17137L14,346@16964L194:ChatSharePreviewScreen.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(result) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1895223235, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareImagePreview (ChatSharePreviewScreen.kt:343)");
            }
            File file = result.getFile();
            $composer2.startReplaceGroup(-1456787431);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(file);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new ChatShareImageStrips(result.getFile(), result.getWidth(), result.getHeight(), result.getScale());
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final ChatShareImageStrips strips = (ChatShareImageStrips) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1456783277);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(strips);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj) {
                        return ChatSharePreviewScreenKt.ChatShareImagePreview$lambda$51$lambda$50(strips, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(strips, (Function1) it$iv2, $composer2, 0);
            List<ChatShareViewerPage> pages = strips.getPages();
            $composer2.startReplaceGroup(-1456776575);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(strips);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (KFunction) new ChatSharePreviewScreenKt$ChatShareImagePreview$2$1(strips);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            ChatShareZoomViewerKt.ChatShareZoomViewer(pages, 0.0f, 56.0f, true, (KFunction) it$iv3, null, $composer2, 3504, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSharePreviewScreenKt.ChatShareImagePreview$lambda$53(result, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatShareImagePreview$lambda$51$lambda$50(final ChatShareImageStrips $strips, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatShareImagePreview$lambda$51$lambda$50$$inlined$onDispose$1
            public void dispose() {
                $strips.close();
            }
        };
    }

    private static final void ChatSharePdfPreview(final ChatExportRenderer.Result result, Composer $composer, final int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(77752916);
        ComposerKt.sourceInformation($composer2, "C(ChatSharePdfPreview)358@17353L84,359@17474L196,359@17452L218,368@17846L11,363@17675L189:ChatSharePreviewScreen.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(result) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(77752916, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatSharePdfPreview (ChatSharePreviewScreen.kt:357)");
            }
            File file = result.getFile();
            $composer2.startReplaceGroup(-1648019056);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(file);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(new ChatSharePdfPages(result.getFile()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                Object value$iv = (ChatSharePdfPages) obj;
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final ChatSharePdfPages pdf = (ChatSharePdfPages) it$iv;
            $composer2.endReplaceGroup();
            if (pdf == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj2, Object obj3) {
                            return ChatSharePreviewScreenKt.ChatSharePdfPreview$lambda$56(result, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-1648015072);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(pdf);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj2) {
                        return ChatSharePreviewScreenKt.ChatSharePdfPreview$lambda$59$lambda$58(pdf, (DisposableEffectScope) obj2);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(pdf, (Function1) it$iv2, $composer2, 0);
            List<ChatShareViewerPage> pages = pdf.getPages();
            $composer2.startReplaceGroup(-1648003353);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(pdf);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (KFunction) new ChatSharePreviewScreenKt$ChatSharePdfPreview$2$1(pdf);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            ChatShareZoomViewerKt.ChatShareZoomViewer(pages, 8.0f, 56.0f, false, (KFunction) it$iv3, null, $composer2, 3504, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatSharePreviewScreenKt.ChatSharePdfPreview$lambda$61(result, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatSharePdfPreview$lambda$59$lambda$58(final ChatSharePdfPages $pdf, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewScreenKt$ChatSharePdfPreview$lambda$59$lambda$58$$inlined$onDispose$1
            public void dispose() {
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new ChatSharePreviewScreenKt$ChatSharePdfPreview$1$1$1$1($pdf, null), 3, (Object) null);
            }
        };
    }

    public static final void shareExport(Context context, File file, ChatExportOptions.Format format) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            Result.Companion companion = Result.Companion;
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(format == ChatExportOptions.Format.PDF ? "application/pdf" : "image/png");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.putExtra("android.intent.extra.SUBJECT", FilesKt.getNameWithoutExtension(file));
            intent.addFlags(1);
            context.startActivity(Intent.createChooser(intent, null).addFlags(1));
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(obj);
        if (it != null) {
            AppLogger.INSTANCE.error("ChatExport", "[ChatExport] share failed: " + it.getMessage());
        }
    }
}
