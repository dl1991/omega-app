package com.openminis.app.ui.chat.share;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.VerticalAlignBottomKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.material.icons.outlined.VisibilityKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.RenderEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWindowProvider;
import androidx.compose.ui.window.SecureFlagPolicy;
import androidx.core.view.WindowInsetsControllerCompat;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.ChatMessage;
import com.openminis.app.ui.chat.MinisTextKitSelectionKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.components.ModelSearch;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ChatPalette;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a^\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001aQ\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u001dH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a[\u0010 \u001a\u00020\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\"2\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0&0\u00052\u0018\u0010'\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0&\u0012\u0004\u0012\u00020\u00010\u001d2\b\b\u0002\u0010(\u001a\u00020)H\u0003¢\u0006\u0002\u0010*\u001ag\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010(\u001a\u00020)H\u0003¢\u0006\u0002\u00103\u001a+\u00104\u001a\u00020)*\u00020)2\u0006\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u001aH\u0000¢\u0006\u0004\b8\u00109\u001a5\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020\u00182\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010@\u001a/\u0010A\u001a\u00020\u00012\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020DH\u0003¢\u0006\u0004\bE\u0010F\u001a\r\u0010K\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010L\u001a\u0012\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010O\u001a\u00020PH\u0002\"\u0010\u0010G\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010H\"\u0010\u0010I\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010H\"\u0010\u0010J\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010H¨\u0006Q²\u0006\n\u0010-\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\u0010\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0&X\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020TX\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\u0018X\u008a\u008e\u0002"}, d2 = {"ChatShareSelectionDialog", "", "request", "Lcom/openminis/app/ui/chat/share/ChatShareRequest;", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/chat/share/ChatShareRequest;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ChatShareSelectionContent", "ChatShareTopBar", ChatSearchUnits.TITLE, "", "leading", "onLeading", "trailing", "onTrailing", "trailingContent", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ChatShareRow", "cell", "Lcom/openminis/app/ui/chat/share/ChatShareCell;", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "selected", "", "accent", "Landroidx/compose/ui/graphics/Color;", "onToggle", "onBelow", "Lkotlin/Function1;", "ChatShareRow-uDo3WH8", "(Lcom/openminis/app/ui/chat/share/ChatShareCell;Lcom/openminis/app/ui/chat/ChatMessage;ZJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ChatShareDragStrip", "cells", "", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "selection", "", "onSelection", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ChatShareFloatingActions", "hasSelection", "hideTools", "hideThinking", "onSelectBelow", "onToggleTools", "onToggleThinking", "onClear", "(ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "chatShareFloatingSurface", "dark", "surface", "onSurface", "chatShareFloatingSurface-0YGnOg8", "(Landroidx/compose/ui/Modifier;ZJJ)Landroidx/compose/ui/Modifier;", "ChatShareFloatingChip", "label", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "struck", "onClick", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "StruckIcon", "tint", "size", "Landroidx/compose/ui/unit/Dp;", "StruckIcon-K6bRomo", "(Landroidx/compose/ui/graphics/vector/ImageVector;ZJFLandroidx/compose/runtime/Composer;I)V", "FLOATING_BAR_CLEARANCE", "F", "CHAT_READING_MAX_WIDTH", "DRAG_STRIP_WIDTH", "ChatShareDialogSystemBars", "(Landroidx/compose/runtime/Composer;I)V", "chatShareDialogWindow", "Landroid/view/Window;", "view", "Landroid/view/View;", "app_githubDebug", "showPreview", "previewState", "Lcom/openminis/app/ui/chat/share/ChatSharePreviewState;", "menu"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ChatShareSelectionScreenKt {
    private static final float FLOATING_BAR_CLEARANCE = Dp.constructor-impl(56);
    private static final float CHAT_READING_MAX_WIDTH = Dp.constructor-impl(ModelSearch.PREFIX);
    private static final float DRAG_STRIP_WIDTH = Dp.constructor-impl(36);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareDialogSystemBars$lambda$93(int i, Composer composer, int i2) {
        ChatShareDialogSystemBars(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareDragStrip$lambda$80(List list, LazyListState lazyListState, Function0 function0, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChatShareDragStrip(list, lazyListState, function0, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareFloatingActions$lambda$81(boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChatShareFloatingActions(z, z2, z3, function0, function1, function2, function3, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareFloatingChip$lambda$83(String str, ImageVector imageVector, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        ChatShareFloatingChip(str, imageVector, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareRow_uDo3WH8$lambda$77(ChatShareCell chatShareCell, ChatMessage chatMessage, boolean z, long j, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        m102ChatShareRowuDo3WH8(chatShareCell, chatMessage, z, j, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$61(ChatShareRequest chatShareRequest, Function0 function0, int i, Composer composer, int i2) {
        ChatShareSelectionContent(chatShareRequest, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionDialog$lambda$0(ChatShareRequest chatShareRequest, Function0 function0, int i, Composer composer, int i2) {
        ChatShareSelectionDialog(chatShareRequest, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareTopBar$lambda$66(String str, String str2, Function0 function0, String str3, Function0 function1, Function2 function2, int i, int i2, Composer composer, int i3) {
        ChatShareTopBar(str, str2, function0, str3, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StruckIcon_K6bRomo$lambda$87(ImageVector imageVector, boolean z, long j, float f, int i, Composer composer, int i2) {
        m103StruckIconK6bRomo(imageVector, z, j, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ChatShareSelectionDialog(final ChatShareRequest request, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1732138949);
        ComposerKt.sourceInformation($composer2, "C(ChatShareSelectionDialog)P(1)148@7621L384,145@7465L540:ChatShareSelectionScreen.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(request) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1732138949, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareSelectionDialog (ChatShareSelectionScreen.kt:144)");
            }
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, (SecureFlagPolicy) null, false, false, (String) null, 39, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(46799698, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt.ChatShareSelectionDialog.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C149@7631L27,150@7732L11,150@7756L243,150@7667L332:ChatShareSelectionScreen.kt#nvadn7");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(46799698, $changed2, -1, "com.openminis.app.ui.chat.share.ChatShareSelectionDialog.<anonymous> (ChatShareSelectionScreen.kt:149)");
                        }
                        ChatShareSelectionScreenKt.ChatShareDialogSystemBars($composer3, 0);
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        long j = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground-0d7_KjU();
                        final ChatShareRequest chatShareRequest = request;
                        final Function0<Unit> function1 = function0;
                        SurfaceKt.Surface-T9BRK9s(modifierFillMaxSize$default, (Shape) null, j, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1765013101, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt.ChatShareSelectionDialog.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C152@7912L77,152@7842L147:ChatShareSelectionScreen.kt#nvadn7");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1765013101, $changed3, -1, "com.openminis.app.ui.chat.share.ChatShareSelectionDialog.<anonymous>.<anonymous> (ChatShareSelectionScreen.kt:152)");
                                    }
                                    ProvidedValue providedValueProvides = MinisTextKitSelectionKt.getLocalMinisSelectionController().provides((Object) null);
                                    final ChatShareRequest chatShareRequest2 = chatShareRequest;
                                    final Function0<Unit> function2 = function1;
                                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-2021533267, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt.ChatShareSelectionDialog.1.1.1
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            invoke((Composer) p1, ((Number) p2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer5, int $changed4) {
                                            ComposerKt.sourceInformation($composer5, "C153@7930L45:ChatShareSelectionScreen.kt#nvadn7");
                                            if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-2021533267, $changed4, -1, "com.openminis.app.ui.chat.share.ChatShareSelectionDialog.<anonymous>.<anonymous>.<anonymous> (ChatShareSelectionScreen.kt:153)");
                                                }
                                                ChatShareSelectionScreenKt.ChatShareSelectionContent(chatShareRequest2, function2, $composer5, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer5.skipToGroupEnd();
                                        }
                                    }, $composer4, 54), $composer4, ProvidedValue.$stable | 48);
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
            }, $composer2, 54), $composer2, (($dirty2 >> 3) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.ChatShareSelectionDialog$lambda$0(request, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x0544  */
    /* JADX WARN: Code duplicated, block: B:113:0x056b A[LOOP:2: B:111:0x0565->B:113:0x056b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x058e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0590  */
    /* JADX WARN: Code duplicated, block: B:121:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:122:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:125:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:126:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:129:0x0615  */
    /* JADX WARN: Code duplicated, block: B:133:0x0625 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0702  */
    /* JADX WARN: Code duplicated, block: B:140:0x070e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0712  */
    /* JADX WARN: Code duplicated, block: B:144:0x0741  */
    /* JADX WARN: Code duplicated, block: B:147:0x0754  */
    /* JADX WARN: Code duplicated, block: B:148:0x0757  */
    /* JADX WARN: Code duplicated, block: B:152:0x082e  */
    /* JADX WARN: Code duplicated, block: B:155:0x083a  */
    /* JADX WARN: Code duplicated, block: B:156:0x083e  */
    /* JADX WARN: Code duplicated, block: B:159:0x086d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0883 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x091f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0949  */
    /* JADX WARN: Code duplicated, block: B:174:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:175:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:178:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:182:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:186:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:192:0x0ac1  */
    /* JADX WARN: Code duplicated, block: B:193:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:197:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:204:0x0ba4  */
    /* JADX WARN: Code duplicated, block: B:205:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:208:0x0cbb  */
    /* JADX WARN: Code duplicated, block: B:211:0x0cc7  */
    /* JADX WARN: Code duplicated, block: B:212:0x0ccd  */
    /* JADX WARN: Code duplicated, block: B:215:0x0d00  */
    /* JADX WARN: Code duplicated, block: B:219:0x0d16 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:223:0x0db1  */
    /* JADX WARN: Code duplicated, block: B:224:0x0db4  */
    /* JADX WARN: Code duplicated, block: B:227:0x0df1  */
    /* JADX WARN: Code duplicated, block: B:228:0x0e08  */
    /* JADX WARN: Code duplicated, block: B:231:0x0e86  */
    /* JADX WARN: Code duplicated, block: B:234:0x0e92  */
    /* JADX WARN: Code duplicated, block: B:235:0x0e98  */
    /* JADX WARN: Code duplicated, block: B:238:0x0ec9  */
    /* JADX WARN: Code duplicated, block: B:242:0x0edf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:246:0x1013  */
    /* JADX WARN: Code duplicated, block: B:248:0x1032  */
    /* JADX WARN: Code duplicated, block: B:252:0x103c  */
    /* JADX WARN: Code duplicated, block: B:255:0x107e  */
    /* JADX WARN: Code duplicated, block: B:258:0x10a4  */
    /* JADX WARN: Code duplicated, block: B:261:0x10ae  */
    public static final void ChatShareSelectionContent(final ChatShareRequest request, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Arrangement.Vertical verticalArrangement$iv;
        LazyListState listState;
        Composer $composer$iv;
        Modifier materialized$iv$iv;
        final boolean allSelected;
        int i;
        String str;
        int i2;
        boolean invalid$iv;
        Object it$iv;
        final LazyListState listState2;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        MeasurePolicy measurePolicy$iv2;
        BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean invalid$iv2;
        Object value$iv;
        BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453;
        byte b;
        Object it$iv2;
        final MutableState selection$delegate;
        Object it$iv3;
        boolean invalid$iv3;
        Object it$iv4;
        Composer $composer2;
        final ChatShareRequest chatShareRequest;
        boolean invalid$iv4;
        Object it$iv5;
        String str2;
        String str3;
        Object value$iv2;
        int i3;
        final MutableState hideThinking$delegate;
        boolean invalid$iv5;
        Object value$iv3;
        Object it$iv6;
        final MutableState selection$delegate2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        boolean enabled;
        long j;
        Object it$iv7;
        Object it$iv8;
        final MutableState previewState$delegate;
        final MutableState showPreview$delegate;
        MutableState previewState$delegate2;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        boolean invalid$iv6;
        Object it$iv9;
        Object it$iv10;
        Collection destination$iv$iv;
        Iterable $this$mapTo$iv$iv;
        Composer $composer3 = $composer.startRestartGroup(-500965520);
        ComposerKt.sourceInformation($composer3, "C(ChatShareSelectionContent)P(1)162@8183L7,163@8222L7,164@8261L11,165@8302L62,166@8389L65,171@8697L90,172@8803L138,175@8963L132,181@9249L34,183@9388L52,184@9461L23,185@9501L24,189@9660L625,189@9639L646,202@10291L5439,314@15776L86,320@16049L23,315@15871L212:ChatShareSelectionScreen.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(request) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            function0 = function0;
            chatShareRequest = request;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-500965520, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareSelectionContent (ChatShareSelectionScreen.kt:161)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density = (Density) objConsume2;
            final long accent = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU();
            $composer3.startReplaceGroup(-31289679);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ChatSharePrefs.INSTANCE.hideTools(context)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv11 = value$iv4;
            }
            final MutableState hideTools$delegate = (MutableState) it$iv11;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-31286892);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object it$iv12 = $composer3.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(ChatSharePrefs.INSTANCE.hideThinking(context)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv12 = value$iv5;
            }
            MutableState hideThinking$delegate2 = (MutableState) it$iv12;
            $composer3.endReplaceGroup();
            boolean zChatShareSelectionContent$lambda$2 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
            boolean zChatShareSelectionContent$lambda$5 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
            $composer3.startReplaceGroup(-31277011);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            boolean invalid$iv7 = $composer3.changed(zChatShareSelectionContent$lambda$2) | $composer3.changed(request) | $composer3.changed(zChatShareSelectionContent$lambda$5);
            int $i$f$cache = 0;
            Object it$iv13 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv13 == Composer.Companion.getEmpty()) {
                Iterable $this$filter$iv = request.getCells();
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    int $i$f$cache2 = $i$f$cache;
                    if (!ChatShareSelectionContent$isHidden(hideTools$delegate, hideThinking$delegate2, ((ChatShareCell) element$iv$iv).getKind())) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                    $i$f$cache = $i$f$cache2;
                }
                Object value$iv6 = (List) destination$iv$iv2;
                $composer3.updateRememberedValue(value$iv6);
                it$iv13 = value$iv6;
            }
            final List cells = (List) it$iv13;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-31273571);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            boolean invalid$iv8 = $composer3.changed(request);
            int $i$f$cache3 = 0;
            Object it$iv14 = $composer3.rememberedValue();
            if (invalid$iv8 || it$iv14 == Composer.Companion.getEmpty()) {
                LinkedHashMap m = new LinkedHashMap();
                Iterable $this$forEach$iv = request.getMessages();
                for (Object element$iv : $this$forEach$iv) {
                    boolean invalid$iv9 = invalid$iv8;
                    ChatMessage it = (ChatMessage) element$iv;
                    m.putIfAbsent(it.getId(), it);
                    invalid$iv8 = invalid$iv9;
                    $i$f$cache3 = $i$f$cache3;
                    it$iv14 = it$iv14;
                }
                $composer3.updateRememberedValue(m);
                it$iv14 = m;
            }
            final LinkedHashMap byId = (LinkedHashMap) it$iv14;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-31268457);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object element$iv$iv2 = $composer3.rememberedValue();
            int i4 = 0;
            if (element$iv$iv2 == Composer.Companion.getEmpty()) {
                Set<String> initialSelection = request.getInitialSelection();
                Iterable $this$filter$iv2 = request.getCells();
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv2) {
                    Object it$iv15 = element$iv$iv2;
                    int i5 = i4;
                    if (ChatShareSelectionContent$isHidden(hideTools$delegate, hideThinking$delegate2, ((ChatShareCell) element$iv$iv3).getKind())) {
                        destination$iv$iv3.add(element$iv$iv3);
                    }
                    element$iv$iv2 = it$iv15;
                    i4 = i5;
                }
                Iterable $this$map$iv = (List) destination$iv$iv3;
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    destination$iv$iv4.add(((ChatShareCell) item$iv$iv).getId());
                    $this$map$iv = $this$map$iv;
                }
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(SetsKt.minus(initialSelection, CollectionsKt.toSet((List) destination$iv$iv4)), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv7);
                element$iv$iv2 = value$iv7;
            }
            final MutableState selection$delegate3 = (MutableState) element$iv$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-31259403);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object it$iv16 = $composer3.rememberedValue();
            if (it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv16 = value$iv8;
            }
            MutableState showPreview$delegate2 = (MutableState) it$iv16;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-31254937);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object it$iv17 = $composer3.rememberedValue();
            if (it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default(new ChatSharePreviewState(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv17 = value$iv9;
            }
            MutableState previewState$delegate3 = (MutableState) it$iv17;
            $composer3.endReplaceGroup();
            LazyListState listState3 = LazyListStateKt.rememberLazyListState(0, 0, $composer3, 0, 3);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.Companion.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final float clearancePx = density.toPx-0680j_4(FLOATING_BAR_CLEARANCE);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-31245660);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            boolean invalid$iv10 = $composer3.changedInstance(cells) | $composer3.changed(listState3) | $composer3.changed(clearancePx);
            Object it$iv18 = $composer3.rememberedValue();
            if (invalid$iv10 || it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (Function2) new ChatShareSelectionScreenKt$ChatShareSelectionContent$1$1(cells, listState3, clearancePx, selection$delegate3, null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv18 = value$iv10;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv18, $composer3, 6);
            Modifier modifier$iv = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv8;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv8;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                verticalArrangement$iv = verticalArrangement$iv2;
                listState = listState3;
            } else {
                verticalArrangement$iv = verticalArrangement$iv2;
                listState = listState3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i7 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$ChatShareSelectionContent_u24lambda_u2457 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1922834976, "C207@10671L38,209@10769L101,210@10897L76,204@10454L530,212@10993L3240,279@14285L7,279@14242L81,283@14443L11,280@14332L1392:ChatShareSelectionScreen.kt#nvadn7");
                if (cells.isEmpty()) {
                    $composer$iv = $composer3;
                    materialized$iv$iv = materialized$iv$iv2;
                } else {
                    Set<String> setChatShareSelectionContent$lambda$15 = ChatShareSelectionContent$lambda$15(selection$delegate3);
                    List $this$map$iv2 = cells;
                    $composer$iv = $composer3;
                    materialized$iv$iv = materialized$iv$iv2;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    $this$mapTo$iv$iv = $this$map$iv2;
                    for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                        destination$iv$iv.add(((ChatShareCell) item$iv$iv2).getId());
                        $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                    }
                    boolean z = setChatShareSelectionContent$lambda$15.containsAll((List) destination$iv$iv);
                    allSelected = z;
                    if (ChatShareSelectionContent$lambda$15(selection$delegate3).isEmpty()) {
                        $composer3.startReplaceGroup(1877635301);
                        ComposerKt.sourceInformation($composer3, "205@10516L51");
                        String strStringResource = StringResources_androidKt.stringResource(R.string.chat_share_select_messages, $composer3, 0);
                        $composer3.endReplaceGroup();
                        str = strStringResource;
                        i = 0;
                    } else {
                        $composer3.startReplaceGroup(1877637520);
                        ComposerKt.sourceInformation($composer3, "206@10585L62");
                        i = 0;
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.chat_share_n_selected, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate3).size())}, $composer3, 0);
                        $composer3.endReplaceGroup();
                        str = strStringResource2;
                    }
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.common_cancel, $composer3, i);
                    if (allSelected) {
                        i2 = R.string.chat_share_deselect_all;
                    } else {
                        i2 = R.string.chat_share_select_all;
                    }
                    int $changed$iv$iv$iv2 = i2;
                    String strStringResource4 = StringResources_androidKt.stringResource($changed$iv$iv$iv2, $composer3, i);
                    $composer3.startReplaceGroup(1877647518);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    invalid$iv = $composer3.changed(allSelected) | $composer3.changedInstance(cells);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda21
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$30$lambda$29(allSelected, cells, selection$delegate3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11);
                        it$iv = value$iv11;
                    }
                    $composer3.endReplaceGroup();
                    listState2 = listState;
                    ChatShareTopBar(str, strStringResource3, function0, strStringResource4, (Function0) it$iv, null, $composer3, ($dirty2 << 3) & 896, 32);
                    Modifier modifier$iv2 = ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatShareSelectionContent_u24lambda_u2457, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                    measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        localMap$iv$iv2 = localMap$iv$iv;
                        measurePolicy$iv2 = measurePolicy$iv;
                    } else {
                        localMap$iv$iv2 = localMap$iv$iv;
                        measurePolicy$iv2 = measurePolicy$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        int i9 = ((0 >> 6) & 112) | 6;
                        $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1424301402, "C215@11223L1359,251@12792L881,265@13707L167,270@13911L179,275@14118L26,247@12595L1628:ChatShareSelectionScreen.kt#nvadn7");
                        Modifier modifier$iv3 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, CHAT_READING_MAX_WIDTH, 1, (Object) null), 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter());
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(factory$iv$iv$iv3);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        int i11 = ((0 >> 6) & 112) | 6;
                        BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2441 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1078059518, "C226@11666L629,222@11461L834,242@12426L13,243@12471L18,239@12308L262:ChatShareSelectionScreen.kt#nvadn7");
                        PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, FLOATING_BAR_CLEARANCE, 0.0f, Dp.constructor-impl(8), 5, (Object) null);
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer3.startReplaceGroup(-380859803);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                        invalid$iv2 = $composer3.changedInstance(cells) | $composer3.changedInstance(byId) | $composer3.changed(accent);
                        value$iv = $composer3.rememberedValue();
                        if (!invalid$iv2 || value$iv == Composer.Companion.getEmpty()) {
                            $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                            b = -553112988;
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                                public final Object invoke(Object obj) {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                            b = -553112988;
                        }
                        $composer3.endReplaceGroup();
                        LazyDslKt.LazyColumn(modifierFillMaxSize$default, listState2, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer3, 390, 504);
                        $composer3.startReplaceGroup(-380836099);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            selection$delegate = selection$delegate3;
                            Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda24
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(selection$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv12);
                            it$iv2 = value$iv12;
                        } else {
                            selection$delegate = selection$delegate3;
                        }
                        Function0 function1 = (Function0) it$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-380834654);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                        it$iv3 = $composer3.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv13 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj) {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(selection$delegate, (Set) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv13);
                            it$iv3 = value$iv13;
                        }
                        $composer3.endReplaceGroup();
                        ChatShareDragStrip(cells, listState2, function1, (Function1) it$iv3, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2441.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer3, 3456, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        boolean z2 = !ChatShareSelectionContent$lambda$15(selection$delegate).isEmpty();
                        boolean zChatShareSelectionContent$lambda$3 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
                        boolean zChatShareSelectionContent$lambda$6 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
                        $composer3.startReplaceGroup(-1478027358);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                        invalid$iv3 = $composer3.changed(listState2) | $composer3.changed(clearancePx) | $composer3.changedInstance(cells);
                        it$iv4 = $composer3.rememberedValue();
                        if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv14);
                            it$iv4 = value$iv14;
                        }
                        Function0 function2 = (Function0) it$iv4;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477998792);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                        $composer2 = $composer3;
                        chatShareRequest = request;
                        invalid$iv4 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                        it$iv5 = $composer3.rememberedValue();
                        if (invalid$iv4) {
                            str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                        } else {
                            str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                            if (it$iv5 == Composer.Companion.getEmpty()) {
                                value$iv2 = it$iv5;
                                str3 = str2;
                                hideThinking$delegate = hideThinking$delegate2;
                                i3 = 0;
                            }
                            Function0 function3 = (Function0) value$iv2;
                            $composer3.endReplaceGroup();
                            $composer3.startReplaceGroup(-1477992252);
                            ComposerKt.sourceInformation($composer3, str3);
                            invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                            value$iv3 = $composer3.rememberedValue();
                            if (invalid$iv5 || value$iv3 == Composer.Companion.getEmpty()) {
                                final MutableState mutableState = hideThinking$delegate;
                                final MutableState mutableState2 = selection$delegate;
                                value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                    public final Object invoke() {
                                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState, request, mutableState2, hideTools$delegate);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv3);
                            }
                            Function0 function4 = (Function0) value$iv3;
                            $composer3.endReplaceGroup();
                            $composer3.startReplaceGroup(-1477985781);
                            ComposerKt.sourceInformation($composer3, str3);
                            it$iv6 = $composer3.rememberedValue();
                            if (it$iv6 == Composer.Companion.getEmpty()) {
                                selection$delegate2 = selection$delegate;
                                Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                                    public final Object invoke() {
                                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv15);
                                it$iv6 = value$iv15;
                            } else {
                                selection$delegate2 = selection$delegate;
                            }
                            $composer3.endReplaceGroup();
                            ChatShareFloatingActions(z2, zChatShareSelectionContent$lambda$3, zChatShareSelectionContent$lambda$6, function2, function3, function4, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            r25.endNode();
                            ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                            CompositionLocal this_$iv3 = ChatColorsKt.getLocalChatPalette();
                            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume3 = $composer3.consume(this_$iv3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume3).getSeparator-0d7_KjU(), $composer3, 48, 1);
                            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                            int $changed$iv = i3;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
                            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                            int $changed$iv$iv4 = ($changed$iv << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                                $composer3.createNode(factory$iv$iv$iv5);
                            } else {
                                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                            int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            int i13 = (($changed$iv >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                            enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                            Arrangement.Horizontal center = Arrangement.INSTANCE.getCenter();
                            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                            Modifier modifierClip = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                            if (enabled) {
                                j = accent;
                            } else {
                                j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            Modifier modifier = BackgroundKt.background-bw27NRU$default(modifierClip, j, (Shape) null, 2, (Object) null);
                            $composer3.startReplaceGroup(-1477954158);
                            ComposerKt.sourceInformation($composer3, str3);
                            it$iv7 = $composer3.rememberedValue();
                            if (it$iv7 == Composer.Companion.getEmpty()) {
                                previewState$delegate = previewState$delegate3;
                                showPreview$delegate = showPreview$delegate2;
                                Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                                    public final Object invoke() {
                                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv16);
                                it$iv8 = value$iv16;
                            } else {
                                it$iv8 = it$iv7;
                                previewState$delegate = previewState$delegate3;
                                showPreview$delegate = showPreview$delegate2;
                            }
                            $composer3.endReplaceGroup();
                            Modifier modifier$iv$iv = ClickableKt.clickable-oSLSa3U$default(modifier, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                            previewState$delegate2 = previewState$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(center, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv5 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                                $composer3.createNode(factory$iv$iv$iv7);
                            } else {
                                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv5);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                            int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope = RowScopeInstance.INSTANCE;
                            int i15 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                                Set<String> setChatShareSelectionContent$lambda$16 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                                $composer2.startReplaceGroup(-31050487);
                                ComposerKt.sourceInformation($composer2, str3);
                                invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$16) | $composer2.changed(chatShareRequest);
                                it$iv9 = $composer2.rememberedValue();
                                if (invalid$iv6 || it$iv9 == Composer.Companion.getEmpty()) {
                                    Object value$iv17 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                    $composer2.updateRememberedValue(value$iv17);
                                    it$iv9 = value$iv17;
                                }
                                List groups = (List) it$iv9;
                                $composer2.endReplaceGroup();
                                int size = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                                ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$23 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                                $composer2.startReplaceGroup(-31041814);
                                ComposerKt.sourceInformation($composer2, str3);
                                it$iv10 = $composer2.rememberedValue();
                                if (it$iv10 == Composer.Companion.getEmpty()) {
                                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                        public final Object invoke() {
                                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv18);
                                    it$iv10 = value$iv18;
                                }
                                $composer2.endReplaceGroup();
                                ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups, size, request, chatSharePreviewStateChatShareSelectionContent$lambda$23, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        str3 = str2;
                        i3 = 0;
                        final MutableState mutableState3 = selection$delegate;
                        hideThinking$delegate = hideThinking$delegate2;
                        value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda3
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(context, hideTools$delegate, request, mutableState3, hideThinking$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                        Function0 function5 = (Function0) value$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477992252);
                        ComposerKt.sourceInformation($composer3, str3);
                        invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                        value$iv3 = $composer3.rememberedValue();
                        if (invalid$iv5) {
                            final MutableState mutableState4 = hideThinking$delegate;
                            final MutableState mutableState5 = selection$delegate;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState4, request, mutableState5, hideTools$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            final MutableState mutableState6 = hideThinking$delegate;
                            final MutableState mutableState7 = selection$delegate;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState6, request, mutableState7, hideTools$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        }
                        Function0 function6 = (Function0) value$iv3;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477985781);
                        ComposerKt.sourceInformation($composer3, str3);
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            selection$delegate2 = selection$delegate;
                            Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv19);
                            it$iv6 = value$iv19;
                        } else {
                            selection$delegate2 = selection$delegate;
                        }
                        $composer3.endReplaceGroup();
                        ChatShareFloatingActions(z2, zChatShareSelectionContent$lambda$3, zChatShareSelectionContent$lambda$6, function2, function5, function6, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r25.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        CompositionLocal this_$iv4 = ChatColorsKt.getLocalChatPalette();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume4 = $composer3.consume(this_$iv4);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume4).getSeparator-0d7_KjU(), $composer3, 48, 1);
                        Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                        int $changed$iv2 = i3;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv4 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv6 = ($changed$iv2 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                        CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer3.createNode(factory$iv$iv$iv5);
                        } else {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv6);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        int i16 = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        int i17 = (($changed$iv2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                        enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                        Arrangement.Horizontal center2 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                        Modifier modifierClip2 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (enabled) {
                            j = accent;
                        } else {
                            j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        Modifier modifier2 = BackgroundKt.background-bw27NRU$default(modifierClip2, j, (Shape) null, 2, (Object) null);
                        $composer3.startReplaceGroup(-1477954158);
                        ComposerKt.sourceInformation($composer3, str3);
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            previewState$delegate = previewState$delegate3;
                            showPreview$delegate = showPreview$delegate2;
                            Object value$iv110 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv110);
                            it$iv8 = value$iv110;
                        } else {
                            it$iv8 = it$iv7;
                            previewState$delegate = previewState$delegate3;
                            showPreview$delegate = showPreview$delegate2;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv$iv2 = ClickableKt.clickable-oSLSa3U$default(modifier2, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                        previewState$delegate2 = previewState$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(center2, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv7 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer3.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv7);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                        int i18 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        int i19 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                        IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                            Set<String> setChatShareSelectionContent$lambda$17 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                            $composer2.startReplaceGroup(-31050487);
                            ComposerKt.sourceInformation($composer2, str3);
                            invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$17) | $composer2.changed(chatShareRequest);
                            it$iv9 = $composer2.rememberedValue();
                            if (invalid$iv6) {
                                Object value$iv111 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                $composer2.updateRememberedValue(value$iv111);
                                it$iv9 = value$iv111;
                            } else {
                                Object value$iv112 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                $composer2.updateRememberedValue(value$iv112);
                                it$iv9 = value$iv112;
                            }
                            List groups2 = (List) it$iv9;
                            $composer2.endReplaceGroup();
                            int size2 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                            ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$24 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                            $composer2.startReplaceGroup(-31041814);
                            ComposerKt.sourceInformation($composer2, str3);
                            it$iv10 = $composer2.rememberedValue();
                            if (it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv113 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                    public final Object invoke() {
                                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv113);
                                it$iv10 = value$iv113;
                            }
                            $composer2.endReplaceGroup();
                            ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups2, size2, request, chatSharePreviewStateChatShareSelectionContent$lambda$24, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i20 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i21 = ((0 >> 6) & 112) | 6;
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1424301402, "C215@11223L1359,251@12792L881,265@13707L167,270@13911L179,275@14118L26,247@12595L1628:ChatShareSelectionScreen.kt#nvadn7");
                    Modifier modifier$iv6 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, CHAT_READING_MAX_WIDTH, 1, (Object) null), 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter());
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv5 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv8 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv8);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    int i110 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i111 = ((0 >> 6) & 112) | 6;
                    BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2442 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1078059518, "C226@11666L629,222@11461L834,242@12426L13,243@12471L18,239@12308L262:ChatShareSelectionScreen.kt#nvadn7");
                    PaddingValues paddingValues2 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, FLOATING_BAR_CLEARANCE, 0.0f, Dp.constructor-impl(8), 5, (Object) null);
                    Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    $composer3.startReplaceGroup(-380859803);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    invalid$iv2 = $composer3.changedInstance(cells) | $composer3.changedInstance(byId) | $composer3.changed(accent);
                    value$iv = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                        b = -553112988;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                        b = -553112988;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    }
                    $composer3.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierFillMaxSize$default2, listState2, paddingValues2, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer3, 390, 504);
                    $composer3.startReplaceGroup(-380836099);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        selection$delegate = selection$delegate3;
                        Object value$iv114 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda24
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv114);
                        it$iv2 = value$iv114;
                    } else {
                        selection$delegate = selection$delegate3;
                    }
                    Function0 function7 = (Function0) it$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-380834654);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv115 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(selection$delegate, (Set) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv115);
                        it$iv3 = value$iv115;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareDragStrip(cells, listState2, function7, (Function1) it$iv3, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2442.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer3, 3456, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    boolean z3 = !ChatShareSelectionContent$lambda$15(selection$delegate).isEmpty();
                    boolean zChatShareSelectionContent$lambda$4 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
                    boolean zChatShareSelectionContent$lambda$7 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
                    $composer3.startReplaceGroup(-1478027358);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    invalid$iv3 = $composer3.changed(listState2) | $composer3.changed(clearancePx) | $composer3.changedInstance(cells);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv116 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv116);
                        it$iv4 = value$iv116;
                    } else {
                        Object value$iv117 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv117);
                        it$iv4 = value$iv117;
                    }
                    Function0 function8 = (Function0) it$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477998792);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    $composer2 = $composer3;
                    chatShareRequest = request;
                    invalid$iv4 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    it$iv5 = $composer3.rememberedValue();
                    if (invalid$iv4) {
                        str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            value$iv2 = it$iv5;
                            str3 = str2;
                            hideThinking$delegate = hideThinking$delegate2;
                            i3 = 0;
                        }
                        Function0 function9 = (Function0) value$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477992252);
                        ComposerKt.sourceInformation($composer3, str3);
                        invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                        value$iv3 = $composer3.rememberedValue();
                        if (invalid$iv5) {
                            final MutableState mutableState8 = hideThinking$delegate;
                            final MutableState mutableState9 = selection$delegate;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState8, request, mutableState9, hideTools$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            final MutableState mutableState10 = hideThinking$delegate;
                            final MutableState mutableState11 = selection$delegate;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState10, request, mutableState11, hideTools$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        }
                        Function0 function10 = (Function0) value$iv3;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477985781);
                        ComposerKt.sourceInformation($composer3, str3);
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            selection$delegate2 = selection$delegate;
                            Object value$iv118 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv118);
                            it$iv6 = value$iv118;
                        } else {
                            selection$delegate2 = selection$delegate;
                        }
                        $composer3.endReplaceGroup();
                        ChatShareFloatingActions(z3, zChatShareSelectionContent$lambda$4, zChatShareSelectionContent$lambda$7, function8, function9, function10, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r25.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        CompositionLocal this_$iv5 = ChatColorsKt.getLocalChatPalette();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume5 = $composer3.consume(this_$iv5);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume5).getSeparator-0d7_KjU(), $composer3, 48, 1);
                        Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                        int $changed$iv3 = i3;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv6 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                        int $changed$iv$iv9 = ($changed$iv3 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                        CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer3.createNode(factory$iv$iv$iv5);
                        } else {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv9);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        int i112 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        int i113 = (($changed$iv3 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                        enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                        Arrangement.Horizontal center3 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                        Modifier modifierClip3 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (enabled) {
                            j = accent;
                        } else {
                            j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        Modifier modifier3 = BackgroundKt.background-bw27NRU$default(modifierClip3, j, (Shape) null, 2, (Object) null);
                        $composer3.startReplaceGroup(-1477954158);
                        ComposerKt.sourceInformation($composer3, str3);
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            previewState$delegate = previewState$delegate3;
                            showPreview$delegate = showPreview$delegate2;
                            Object value$iv119 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv119);
                            it$iv8 = value$iv119;
                        } else {
                            it$iv8 = it$iv7;
                            previewState$delegate = previewState$delegate3;
                            showPreview$delegate = showPreview$delegate2;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv$iv3 = ClickableKt.clickable-oSLSa3U$default(modifier3, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                        previewState$delegate2 = previewState$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(center3, centerVertically3, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv10 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv10 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer3.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv10);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        int i114 = ($changed$iv$iv$iv11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope3 = RowScopeInstance.INSTANCE;
                        int i115 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                        IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                            Set<String> setChatShareSelectionContent$lambda$18 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                            $composer2.startReplaceGroup(-31050487);
                            ComposerKt.sourceInformation($composer2, str3);
                            invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$18) | $composer2.changed(chatShareRequest);
                            it$iv9 = $composer2.rememberedValue();
                            if (invalid$iv6) {
                                Object value$iv1110 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                $composer2.updateRememberedValue(value$iv1110);
                                it$iv9 = value$iv1110;
                            } else {
                                Object value$iv1111 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                $composer2.updateRememberedValue(value$iv1111);
                                it$iv9 = value$iv1111;
                            }
                            List groups3 = (List) it$iv9;
                            $composer2.endReplaceGroup();
                            int size3 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                            ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$25 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                            $composer2.startReplaceGroup(-31041814);
                            ComposerKt.sourceInformation($composer2, str3);
                            it$iv10 = $composer2.rememberedValue();
                            if (it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv1112 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                    public final Object invoke() {
                                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv1112);
                                it$iv10 = value$iv1112;
                            }
                            $composer2.endReplaceGroup();
                            ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups3, size3, request, chatSharePreviewStateChatShareSelectionContent$lambda$25, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                    }
                    str3 = str2;
                    i3 = 0;
                    final MutableState mutableState12 = selection$delegate;
                    hideThinking$delegate = hideThinking$delegate2;
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(context, hideTools$delegate, request, mutableState12, hideThinking$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    Function0 function11 = (Function0) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477992252);
                    ComposerKt.sourceInformation($composer3, str3);
                    invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    value$iv3 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                        final MutableState mutableState13 = hideThinking$delegate;
                        final MutableState mutableState14 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState13, request, mutableState14, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        final MutableState mutableState15 = hideThinking$delegate;
                        final MutableState mutableState16 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState15, request, mutableState16, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    }
                    Function0 function12 = (Function0) value$iv3;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477985781);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv6 = $composer3.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        selection$delegate2 = selection$delegate;
                        Object value$iv1113 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1113);
                        it$iv6 = value$iv1113;
                    } else {
                        selection$delegate2 = selection$delegate;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareFloatingActions(z3, zChatShareSelectionContent$lambda$4, zChatShareSelectionContent$lambda$7, function8, function11, function12, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r25.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    CompositionLocal this_$iv6 = ChatColorsKt.getLocalChatPalette();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume6 = $composer3.consume(this_$iv6);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume6).getSeparator-0d7_KjU(), $composer3, 48, 1);
                    Modifier modifier$iv8 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                    int $changed$iv4 = i3;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv7 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                    int $changed$iv$iv11 = ($changed$iv4 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                    CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    int i116 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    int i117 = (($changed$iv4 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                    enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                    Arrangement.Horizontal center4 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
                    Modifier modifierClip4 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (enabled) {
                        j = accent;
                    } else {
                        j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    Modifier modifier4 = BackgroundKt.background-bw27NRU$default(modifierClip4, j, (Shape) null, 2, (Object) null);
                    $composer3.startReplaceGroup(-1477954158);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                        Object value$iv1114 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1114);
                        it$iv8 = value$iv1114;
                    } else {
                        it$iv8 = it$iv7;
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv4 = ClickableKt.clickable-oSLSa3U$default(modifier4, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                    previewState$delegate2 = previewState$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(center4, centerVertically4, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv12 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv4);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv13 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv12);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                    int i118 = ($changed$iv$iv$iv13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    int i119 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                    IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                        Set<String> setChatShareSelectionContent$lambda$19 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                        $composer2.startReplaceGroup(-31050487);
                        ComposerKt.sourceInformation($composer2, str3);
                        invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$19) | $composer2.changed(chatShareRequest);
                        it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv6) {
                            Object value$iv1115 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv1115);
                            it$iv9 = value$iv1115;
                        } else {
                            Object value$iv1116 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv1116);
                            it$iv9 = value$iv1116;
                        }
                        List groups4 = (List) it$iv9;
                        $composer2.endReplaceGroup();
                        int size4 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                        ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$26 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                        $composer2.startReplaceGroup(-31041814);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv1117 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1117);
                            it$iv10 = value$iv1117;
                        }
                        $composer2.endReplaceGroup();
                        ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups4, size4, request, chatSharePreviewStateChatShareSelectionContent$lambda$26, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                allSelected = z;
                if (ChatShareSelectionContent$lambda$15(selection$delegate3).isEmpty()) {
                    $composer3.startReplaceGroup(1877635301);
                    ComposerKt.sourceInformation($composer3, "205@10516L51");
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.chat_share_select_messages, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str = strStringResource5;
                    i = 0;
                } else {
                    $composer3.startReplaceGroup(1877637520);
                    ComposerKt.sourceInformation($composer3, "206@10585L62");
                    i = 0;
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.chat_share_n_selected, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate3).size())}, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str = strStringResource6;
                }
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.common_cancel, $composer3, i);
                if (allSelected) {
                    i2 = R.string.chat_share_deselect_all;
                } else {
                    i2 = R.string.chat_share_select_all;
                }
                int $changed$iv$iv$iv14 = i2;
                String strStringResource8 = StringResources_androidKt.stringResource($changed$iv$iv$iv14, $composer3, i);
                $composer3.startReplaceGroup(1877647518);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                invalid$iv = $composer3.changed(allSelected) | $composer3.changedInstance(cells);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv120 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$30$lambda$29(allSelected, cells, selection$delegate3);
                    }
                };
                $composer3.updateRememberedValue(value$iv120);
                it$iv = value$iv120;
                $composer3.endReplaceGroup();
                listState2 = listState;
                ChatShareTopBar(str, strStringResource7, function0, strStringResource8, (Function0) it$iv, null, $composer3, ($dirty2 << 3) & 896, 32);
                Modifier modifier$iv9 = ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatShareSelectionContent_u24lambda_u2457, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv8 = Alignment.Companion.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                int $changed$iv$iv13 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv13 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                    int i22 = ($changed$iv$iv$iv15 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i23 = ((0 >> 6) & 112) | 6;
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1424301402, "C215@11223L1359,251@12792L881,265@13707L167,270@13911L179,275@14118L26,247@12595L1628:ChatShareSelectionScreen.kt#nvadn7");
                    Modifier modifier$iv10 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, CHAT_READING_MAX_WIDTH, 1, (Object) null), 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter());
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv9 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv14 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv16 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv14);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                    int i1110 = ($changed$iv$iv$iv16 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i1111 = ((0 >> 6) & 112) | 6;
                    BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2443 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1078059518, "C226@11666L629,222@11461L834,242@12426L13,243@12471L18,239@12308L262:ChatShareSelectionScreen.kt#nvadn7");
                    PaddingValues paddingValues3 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, FLOATING_BAR_CLEARANCE, 0.0f, Dp.constructor-impl(8), 5, (Object) null);
                    Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    $composer3.startReplaceGroup(-380859803);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    invalid$iv2 = $composer3.changedInstance(cells) | $composer3.changedInstance(byId) | $composer3.changed(accent);
                    value$iv = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                        b = -553112988;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                        b = -553112988;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    }
                    $composer3.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierFillMaxSize$default3, listState2, paddingValues3, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer3, 390, 504);
                    $composer3.startReplaceGroup(-380836099);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        selection$delegate = selection$delegate3;
                        Object value$iv1118 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda24
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1118);
                        it$iv2 = value$iv1118;
                    } else {
                        selection$delegate = selection$delegate3;
                    }
                    Function0 function13 = (Function0) it$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-380834654);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1119 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(selection$delegate, (Set) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1119);
                        it$iv3 = value$iv1119;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareDragStrip(cells, listState2, function13, (Function1) it$iv3, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2443.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer3, 3456, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    boolean z4 = !ChatShareSelectionContent$lambda$15(selection$delegate).isEmpty();
                    boolean zChatShareSelectionContent$lambda$8 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
                    boolean zChatShareSelectionContent$lambda$9 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
                    $composer3.startReplaceGroup(-1478027358);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    invalid$iv3 = $composer3.changed(listState2) | $composer3.changed(clearancePx) | $composer3.changedInstance(cells);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv1120 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1120);
                        it$iv4 = value$iv1120;
                    } else {
                        Object value$iv1121 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1121);
                        it$iv4 = value$iv1121;
                    }
                    Function0 function14 = (Function0) it$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477998792);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    $composer2 = $composer3;
                    chatShareRequest = request;
                    invalid$iv4 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    it$iv5 = $composer3.rememberedValue();
                    if (invalid$iv4) {
                        str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            value$iv2 = it$iv5;
                            str3 = str2;
                            hideThinking$delegate = hideThinking$delegate2;
                            i3 = 0;
                        }
                        Function0 function15 = (Function0) value$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477992252);
                        ComposerKt.sourceInformation($composer3, str3);
                        invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                        value$iv3 = $composer3.rememberedValue();
                        if (invalid$iv5) {
                            final MutableState mutableState17 = hideThinking$delegate;
                            final MutableState mutableState18 = selection$delegate;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState17, request, mutableState18, hideTools$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            final MutableState mutableState19 = hideThinking$delegate;
                            final MutableState mutableState110 = selection$delegate;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState19, request, mutableState110, hideTools$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        }
                        Function0 function16 = (Function0) value$iv3;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477985781);
                        ComposerKt.sourceInformation($composer3, str3);
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            selection$delegate2 = selection$delegate;
                            Object value$iv11110 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11110);
                            it$iv6 = value$iv11110;
                        } else {
                            selection$delegate2 = selection$delegate;
                        }
                        $composer3.endReplaceGroup();
                        ChatShareFloatingActions(z4, zChatShareSelectionContent$lambda$8, zChatShareSelectionContent$lambda$9, function14, function15, function16, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r25.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        CompositionLocal this_$iv7 = ChatColorsKt.getLocalChatPalette();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume7 = $composer3.consume(this_$iv7);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume7).getSeparator-0d7_KjU(), $composer3, 48, 1);
                        Modifier modifier$iv11 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                        int $changed$iv5 = i3;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv10 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                        int $changed$iv$iv15 = ($changed$iv5 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                        CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv17 = (($changed$iv$iv15 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer3.createNode(factory$iv$iv$iv5);
                        } else {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv15);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                        int i1112 = ($changed$iv$iv$iv17 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        int i1113 = (($changed$iv5 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                        enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                        Arrangement.Horizontal center5 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical centerVertically5 = Alignment.Companion.getCenterVertically();
                        Modifier modifierClip5 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (enabled) {
                            j = accent;
                        } else {
                            j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        Modifier modifier5 = BackgroundKt.background-bw27NRU$default(modifierClip5, j, (Shape) null, 2, (Object) null);
                        $composer3.startReplaceGroup(-1477954158);
                        ComposerKt.sourceInformation($composer3, str3);
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            previewState$delegate = previewState$delegate3;
                            showPreview$delegate = showPreview$delegate2;
                            Object value$iv11111 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11111);
                            it$iv8 = value$iv11111;
                        } else {
                            it$iv8 = it$iv7;
                            previewState$delegate = previewState$delegate3;
                            showPreview$delegate = showPreview$delegate2;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv$iv5 = ClickableKt.clickable-oSLSa3U$default(modifier5, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                        previewState$delegate2 = previewState$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(center5, centerVertically5, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv16 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv16 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv5);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv18 = (($changed$iv$iv16 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer3.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv16);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                        int i1114 = ($changed$iv$iv$iv18 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope5 = RowScopeInstance.INSTANCE;
                        int i1115 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                        IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                            Set<String> setChatShareSelectionContent$lambda$110 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                            $composer2.startReplaceGroup(-31050487);
                            ComposerKt.sourceInformation($composer2, str3);
                            invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$110) | $composer2.changed(chatShareRequest);
                            it$iv9 = $composer2.rememberedValue();
                            if (invalid$iv6) {
                                Object value$iv11112 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                $composer2.updateRememberedValue(value$iv11112);
                                it$iv9 = value$iv11112;
                            } else {
                                Object value$iv11113 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                $composer2.updateRememberedValue(value$iv11113);
                                it$iv9 = value$iv11113;
                            }
                            List groups5 = (List) it$iv9;
                            $composer2.endReplaceGroup();
                            int size5 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                            ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$27 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                            $composer2.startReplaceGroup(-31041814);
                            ComposerKt.sourceInformation($composer2, str3);
                            it$iv10 = $composer2.rememberedValue();
                            if (it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv11114 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                    public final Object invoke() {
                                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv11114);
                                it$iv10 = value$iv11114;
                            }
                            $composer2.endReplaceGroup();
                            ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups5, size5, request, chatSharePreviewStateChatShareSelectionContent$lambda$27, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                    }
                    str3 = str2;
                    i3 = 0;
                    final MutableState mutableState111 = selection$delegate;
                    hideThinking$delegate = hideThinking$delegate2;
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(context, hideTools$delegate, request, mutableState111, hideThinking$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    Function0 function17 = (Function0) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477992252);
                    ComposerKt.sourceInformation($composer3, str3);
                    invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    value$iv3 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                        final MutableState mutableState112 = hideThinking$delegate;
                        final MutableState mutableState113 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState112, request, mutableState113, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        final MutableState mutableState114 = hideThinking$delegate;
                        final MutableState mutableState115 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState114, request, mutableState115, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    }
                    Function0 function18 = (Function0) value$iv3;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477985781);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv6 = $composer3.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        selection$delegate2 = selection$delegate;
                        Object value$iv11115 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11115);
                        it$iv6 = value$iv11115;
                    } else {
                        selection$delegate2 = selection$delegate;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareFloatingActions(z4, zChatShareSelectionContent$lambda$8, zChatShareSelectionContent$lambda$9, function14, function17, function18, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r25.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    CompositionLocal this_$iv8 = ChatColorsKt.getLocalChatPalette();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume8 = $composer3.consume(this_$iv8);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume8).getSeparator-0d7_KjU(), $composer3, 48, 1);
                    Modifier modifier$iv12 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                    int $changed$iv6 = i3;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv11 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv17 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                    int $changed$iv$iv17 = ($changed$iv6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                    CompositionLocalMap localMap$iv$iv17 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv19 = (($changed$iv$iv17 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv17);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                    int i1116 = ($changed$iv$iv$iv19 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    int i1117 = (($changed$iv6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                    enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                    Arrangement.Horizontal center6 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically6 = Alignment.Companion.getCenterVertically();
                    Modifier modifierClip6 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (enabled) {
                        j = accent;
                    } else {
                        j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    Modifier modifier6 = BackgroundKt.background-bw27NRU$default(modifierClip6, j, (Shape) null, 2, (Object) null);
                    $composer3.startReplaceGroup(-1477954158);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                        Object value$iv11116 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11116);
                        it$iv8 = value$iv11116;
                    } else {
                        it$iv8 = it$iv7;
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv6 = ClickableKt.clickable-oSLSa3U$default(modifier6, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                    previewState$delegate2 = previewState$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(center6, centerVertically6, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv18 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv18 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv6);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv110 = (($changed$iv$iv18 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv18);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                    int i1118 = ($changed$iv$iv$iv110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                    int i1119 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                    IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                        Set<String> setChatShareSelectionContent$lambda$111 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                        $composer2.startReplaceGroup(-31050487);
                        ComposerKt.sourceInformation($composer2, str3);
                        invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$111) | $composer2.changed(chatShareRequest);
                        it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv6) {
                            Object value$iv11117 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv11117);
                            it$iv9 = value$iv11117;
                        } else {
                            Object value$iv11118 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv11118);
                            it$iv9 = value$iv11118;
                        }
                        List groups6 = (List) it$iv9;
                        $composer2.endReplaceGroup();
                        int size6 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                        ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$28 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                        $composer2.startReplaceGroup(-31041814);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv11119 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11119);
                            it$iv10 = value$iv11119;
                        }
                        $composer2.endReplaceGroup();
                        ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups6, size6, request, chatSharePreviewStateChatShareSelectionContent$lambda$28, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv2 = measurePolicy$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv13);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                int i24 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i25 = ((0 >> 6) & 112) | 6;
                $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1424301402, "C215@11223L1359,251@12792L881,265@13707L167,270@13911L179,275@14118L26,247@12595L1628:ChatShareSelectionScreen.kt#nvadn7");
                Modifier modifier$iv13 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, CHAT_READING_MAX_WIDTH, 1, (Object) null), 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter());
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv12 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv19 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
                int $changed$iv$iv19 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv19 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv111 = (($changed$iv$iv19 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv19 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv19);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                int i11110 = ($changed$iv$iv$iv111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i11111 = ((0 >> 6) & 112) | 6;
                BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2444 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1078059518, "C226@11666L629,222@11461L834,242@12426L13,243@12471L18,239@12308L262:ChatShareSelectionScreen.kt#nvadn7");
                PaddingValues paddingValues4 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, FLOATING_BAR_CLEARANCE, 0.0f, Dp.constructor-impl(8), 5, (Object) null);
                Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer3.startReplaceGroup(-380859803);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                invalid$iv2 = $composer3.changedInstance(cells) | $composer3.changedInstance(byId) | $composer3.changed(accent);
                value$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                    b = -553112988;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                    b = -553112988;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default4, listState2, paddingValues4, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer3, 390, 504);
                $composer3.startReplaceGroup(-380836099);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    selection$delegate = selection$delegate3;
                    Object value$iv11120 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11120);
                    it$iv2 = value$iv11120;
                } else {
                    selection$delegate = selection$delegate3;
                }
                Function0 function19 = (Function0) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-380834654);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv11121 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(selection$delegate, (Set) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11121);
                    it$iv3 = value$iv11121;
                }
                $composer3.endReplaceGroup();
                ChatShareDragStrip(cells, listState2, function19, (Function1) it$iv3, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2444.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer3, 3456, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean z5 = !ChatShareSelectionContent$lambda$15(selection$delegate).isEmpty();
                boolean zChatShareSelectionContent$lambda$10 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
                boolean zChatShareSelectionContent$lambda$11 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
                $composer3.startReplaceGroup(-1478027358);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                invalid$iv3 = $composer3.changed(listState2) | $composer3.changed(clearancePx) | $composer3.changedInstance(cells);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv1122 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1122);
                    it$iv4 = value$iv1122;
                } else {
                    Object value$iv1123 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1123);
                    it$iv4 = value$iv1123;
                }
                Function0 function110 = (Function0) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477998792);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                $composer2 = $composer3;
                chatShareRequest = request;
                invalid$iv4 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                it$iv5 = $composer3.rememberedValue();
                if (invalid$iv4) {
                    str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        value$iv2 = it$iv5;
                        str3 = str2;
                        hideThinking$delegate = hideThinking$delegate2;
                        i3 = 0;
                    }
                    Function0 function111 = (Function0) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477992252);
                    ComposerKt.sourceInformation($composer3, str3);
                    invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    value$iv3 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                        final MutableState mutableState116 = hideThinking$delegate;
                        final MutableState mutableState117 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState116, request, mutableState117, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        final MutableState mutableState118 = hideThinking$delegate;
                        final MutableState mutableState119 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState118, request, mutableState119, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    }
                    Function0 function112 = (Function0) value$iv3;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477985781);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv6 = $composer3.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        selection$delegate2 = selection$delegate;
                        Object value$iv111110 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111110);
                        it$iv6 = value$iv111110;
                    } else {
                        selection$delegate2 = selection$delegate;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareFloatingActions(z5, zChatShareSelectionContent$lambda$10, zChatShareSelectionContent$lambda$11, function110, function111, function112, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r25.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    CompositionLocal this_$iv9 = ChatColorsKt.getLocalChatPalette();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume9 = $composer3.consume(this_$iv9);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume9).getSeparator-0d7_KjU(), $composer3, 48, 1);
                    Modifier modifier$iv14 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                    int $changed$iv7 = i3;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv13 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv13, false);
                    int $changed$iv$iv110 = ($changed$iv7 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                    CompositionLocalMap localMap$iv$iv110 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv112 = (($changed$iv$iv110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv110);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                    int i11112 = ($changed$iv$iv$iv112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                    int i11113 = (($changed$iv7 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                    enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                    Arrangement.Horizontal center7 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically7 = Alignment.Companion.getCenterVertically();
                    Modifier modifierClip7 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (enabled) {
                        j = accent;
                    } else {
                        j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    Modifier modifier7 = BackgroundKt.background-bw27NRU$default(modifierClip7, j, (Shape) null, 2, (Object) null);
                    $composer3.startReplaceGroup(-1477954158);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                        Object value$iv111111 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111);
                        it$iv8 = value$iv111111;
                    } else {
                        it$iv8 = it$iv7;
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv7 = ClickableKt.clickable-oSLSa3U$default(modifier7, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                    previewState$delegate2 = previewState$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv111 = RowKt.rowMeasurePolicy(center7, centerVertically7, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv111 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv7);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv113 = (($changed$iv$iv111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv111);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                    int i11114 = ($changed$iv$iv$iv113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope7 = RowScopeInstance.INSTANCE;
                    int i11115 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                    IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                        Set<String> setChatShareSelectionContent$lambda$112 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                        $composer2.startReplaceGroup(-31050487);
                        ComposerKt.sourceInformation($composer2, str3);
                        invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$112) | $composer2.changed(chatShareRequest);
                        it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv6) {
                            Object value$iv111112 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv111112);
                            it$iv9 = value$iv111112;
                        } else {
                            Object value$iv111113 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv111113);
                            it$iv9 = value$iv111113;
                        }
                        List groups7 = (List) it$iv9;
                        $composer2.endReplaceGroup();
                        int size7 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                        ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$29 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                        $composer2.startReplaceGroup(-31041814);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv111114 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111114);
                            it$iv10 = value$iv111114;
                        }
                        $composer2.endReplaceGroup();
                        ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups7, size7, request, chatSharePreviewStateChatShareSelectionContent$lambda$29, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                }
                str3 = str2;
                i3 = 0;
                final MutableState mutableState1110 = selection$delegate;
                hideThinking$delegate = hideThinking$delegate2;
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(context, hideTools$delegate, request, mutableState1110, hideThinking$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                Function0 function113 = (Function0) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477992252);
                ComposerKt.sourceInformation($composer3, str3);
                invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                value$iv3 = $composer3.rememberedValue();
                if (invalid$iv5) {
                    final MutableState mutableState1111 = hideThinking$delegate;
                    final MutableState mutableState1112 = selection$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1111, request, mutableState1112, hideTools$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    final MutableState mutableState1113 = hideThinking$delegate;
                    final MutableState mutableState1114 = selection$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1113, request, mutableState1114, hideTools$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                }
                Function0 function114 = (Function0) value$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477985781);
                ComposerKt.sourceInformation($composer3, str3);
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    selection$delegate2 = selection$delegate;
                    Object value$iv111115 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111115);
                    it$iv6 = value$iv111115;
                } else {
                    selection$delegate2 = selection$delegate;
                }
                $composer3.endReplaceGroup();
                ChatShareFloatingActions(z5, zChatShareSelectionContent$lambda$10, zChatShareSelectionContent$lambda$11, function110, function113, function114, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r25.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                CompositionLocal this_$iv10 = ChatColorsKt.getLocalChatPalette();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume10 = $composer3.consume(this_$iv10);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume10).getSeparator-0d7_KjU(), $composer3, 48, 1);
                Modifier modifier$iv15 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                int $changed$iv8 = i3;
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv14 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv14, false);
                int $changed$iv$iv112 = ($changed$iv8 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                CompositionLocalMap localMap$iv$iv112 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv114 = (($changed$iv$iv112 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv112);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                int i11116 = ($changed$iv$iv$iv114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                int i11117 = (($changed$iv8 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                Arrangement.Horizontal center8 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical centerVertically8 = Alignment.Companion.getCenterVertically();
                Modifier modifierClip8 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                if (enabled) {
                    j = accent;
                } else {
                    j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                Modifier modifier8 = BackgroundKt.background-bw27NRU$default(modifierClip8, j, (Shape) null, 2, (Object) null);
                $composer3.startReplaceGroup(-1477954158);
                ComposerKt.sourceInformation($composer3, str3);
                it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    previewState$delegate = previewState$delegate3;
                    showPreview$delegate = showPreview$delegate2;
                    Object value$iv111116 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111116);
                    it$iv8 = value$iv111116;
                } else {
                    it$iv8 = it$iv7;
                    previewState$delegate = previewState$delegate3;
                    showPreview$delegate = showPreview$delegate2;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv8 = ClickableKt.clickable-oSLSa3U$default(modifier8, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                previewState$delegate2 = previewState$delegate;
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(center8, centerVertically8, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv113 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv113 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv8);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv115 = (($changed$iv$iv113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv113);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                int i11118 = ($changed$iv$iv$iv115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                int i11119 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                    Set<String> setChatShareSelectionContent$lambda$113 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                    $composer2.startReplaceGroup(-31050487);
                    ComposerKt.sourceInformation($composer2, str3);
                    invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$113) | $composer2.changed(chatShareRequest);
                    it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv6) {
                        Object value$iv111117 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                        $composer2.updateRememberedValue(value$iv111117);
                        it$iv9 = value$iv111117;
                    } else {
                        Object value$iv111118 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                        $composer2.updateRememberedValue(value$iv111118);
                        it$iv9 = value$iv111118;
                    }
                    List groups8 = (List) it$iv9;
                    $composer2.endReplaceGroup();
                    int size8 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                    ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$210 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                    $composer2.startReplaceGroup(-31041814);
                    ComposerKt.sourceInformation($composer2, str3);
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv111119 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv111119);
                        it$iv10 = value$iv111119;
                    }
                    $composer2.endReplaceGroup();
                    ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups8, size8, request, chatSharePreviewStateChatShareSelectionContent$lambda$210, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i26 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i27 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$ChatShareSelectionContent_u24lambda_u2458 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1922834976, "C207@10671L38,209@10769L101,210@10897L76,204@10454L530,212@10993L3240,279@14285L7,279@14242L81,283@14443L11,280@14332L1392:ChatShareSelectionScreen.kt#nvadn7");
            if (cells.isEmpty()) {
                Set<String> setChatShareSelectionContent$lambda$114 = ChatShareSelectionContent$lambda$15(selection$delegate3);
                List $this$map$iv3 = cells;
                $composer$iv = $composer3;
                materialized$iv$iv = materialized$iv$iv2;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                $this$mapTo$iv$iv = $this$map$iv3;
                while (r30.hasNext()) {
                    destination$iv$iv.add(((ChatShareCell) item$iv$iv2).getId());
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                }
                if (setChatShareSelectionContent$lambda$114.containsAll((List) destination$iv$iv)) {
                }
                allSelected = z;
                if (ChatShareSelectionContent$lambda$15(selection$delegate3).isEmpty()) {
                    $composer3.startReplaceGroup(1877635301);
                    ComposerKt.sourceInformation($composer3, "205@10516L51");
                    String strStringResource9 = StringResources_androidKt.stringResource(R.string.chat_share_select_messages, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str = strStringResource9;
                    i = 0;
                } else {
                    $composer3.startReplaceGroup(1877637520);
                    ComposerKt.sourceInformation($composer3, "206@10585L62");
                    i = 0;
                    String strStringResource10 = StringResources_androidKt.stringResource(R.string.chat_share_n_selected, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate3).size())}, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str = strStringResource10;
                }
                String strStringResource11 = StringResources_androidKt.stringResource(R.string.common_cancel, $composer3, i);
                if (allSelected) {
                    i2 = R.string.chat_share_deselect_all;
                } else {
                    i2 = R.string.chat_share_select_all;
                }
                int $changed$iv$iv$iv116 = i2;
                String strStringResource12 = StringResources_androidKt.stringResource($changed$iv$iv$iv116, $composer3, i);
                $composer3.startReplaceGroup(1877647518);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                invalid$iv = $composer3.changed(allSelected) | $composer3.changedInstance(cells);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv121 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$30$lambda$29(allSelected, cells, selection$delegate3);
                    }
                };
                $composer3.updateRememberedValue(value$iv121);
                it$iv = value$iv121;
                $composer3.endReplaceGroup();
                listState2 = listState;
                ChatShareTopBar(str, strStringResource11, function0, strStringResource12, (Function0) it$iv, null, $composer3, ($dirty2 << 3) & 896, 32);
                Modifier modifier$iv16 = ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatShareSelectionContent_u24lambda_u2458, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv15 = Alignment.Companion.getTopStart();
                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv15, false);
                int $changed$iv$iv114 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv16);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv117 = (($changed$iv$iv114 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                    int i28 = ($changed$iv$iv$iv117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i29 = ((0 >> 6) & 112) | 6;
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1424301402, "C215@11223L1359,251@12792L881,265@13707L167,270@13911L179,275@14118L26,247@12595L1628:ChatShareSelectionScreen.kt#nvadn7");
                    Modifier modifier$iv17 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, CHAT_READING_MAX_WIDTH, 1, (Object) null), 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter());
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv16 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv16, false);
                    int $changed$iv$iv115 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv114 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv17);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv118 = (($changed$iv$iv115 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv115);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                    int i111110 = ($changed$iv$iv$iv118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i111111 = ((0 >> 6) & 112) | 6;
                    BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2445 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1078059518, "C226@11666L629,222@11461L834,242@12426L13,243@12471L18,239@12308L262:ChatShareSelectionScreen.kt#nvadn7");
                    PaddingValues paddingValues5 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, FLOATING_BAR_CLEARANCE, 0.0f, Dp.constructor-impl(8), 5, (Object) null);
                    Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    $composer3.startReplaceGroup(-380859803);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    invalid$iv2 = $composer3.changedInstance(cells) | $composer3.changedInstance(byId) | $composer3.changed(accent);
                    value$iv = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                        b = -553112988;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                        b = -553112988;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    }
                    $composer3.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierFillMaxSize$default5, listState2, paddingValues5, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer3, 390, 504);
                    $composer3.startReplaceGroup(-380836099);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        selection$delegate = selection$delegate3;
                        Object value$iv11122 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda24
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11122);
                        it$iv2 = value$iv11122;
                    } else {
                        selection$delegate = selection$delegate3;
                    }
                    Function0 function115 = (Function0) it$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-380834654);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    it$iv3 = $composer3.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv11123 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(selection$delegate, (Set) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11123);
                        it$iv3 = value$iv11123;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareDragStrip(cells, listState2, function115, (Function1) it$iv3, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2445.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer3, 3456, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    boolean z6 = !ChatShareSelectionContent$lambda$15(selection$delegate).isEmpty();
                    boolean zChatShareSelectionContent$lambda$12 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
                    boolean zChatShareSelectionContent$lambda$13 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
                    $composer3.startReplaceGroup(-1478027358);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    invalid$iv3 = $composer3.changed(listState2) | $composer3.changed(clearancePx) | $composer3.changedInstance(cells);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv1124 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1124);
                        it$iv4 = value$iv1124;
                    } else {
                        Object value$iv1125 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1125);
                        it$iv4 = value$iv1125;
                    }
                    Function0 function116 = (Function0) it$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477998792);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                    $composer2 = $composer3;
                    chatShareRequest = request;
                    invalid$iv4 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    it$iv5 = $composer3.rememberedValue();
                    if (invalid$iv4) {
                        str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            value$iv2 = it$iv5;
                            str3 = str2;
                            hideThinking$delegate = hideThinking$delegate2;
                            i3 = 0;
                        }
                        Function0 function117 = (Function0) value$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477992252);
                        ComposerKt.sourceInformation($composer3, str3);
                        invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                        value$iv3 = $composer3.rememberedValue();
                        if (invalid$iv5) {
                            final MutableState mutableState1115 = hideThinking$delegate;
                            final MutableState mutableState1116 = selection$delegate;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1115, request, mutableState1116, hideTools$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            final MutableState mutableState1117 = hideThinking$delegate;
                            final MutableState mutableState1118 = selection$delegate;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1117, request, mutableState1118, hideTools$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        }
                        Function0 function118 = (Function0) value$iv3;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1477985781);
                        ComposerKt.sourceInformation($composer3, str3);
                        it$iv6 = $composer3.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            selection$delegate2 = selection$delegate;
                            Object value$iv1111110 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1111110);
                            it$iv6 = value$iv1111110;
                        } else {
                            selection$delegate2 = selection$delegate;
                        }
                        $composer3.endReplaceGroup();
                        ChatShareFloatingActions(z6, zChatShareSelectionContent$lambda$12, zChatShareSelectionContent$lambda$13, function116, function117, function118, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r25.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                        CompositionLocal this_$iv11 = ChatColorsKt.getLocalChatPalette();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume11 = $composer3.consume(this_$iv11);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume11).getSeparator-0d7_KjU(), $composer3, 48, 1);
                        Modifier modifier$iv18 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                        int $changed$iv9 = i3;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv17 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv115 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv17, false);
                        int $changed$iv$iv116 = ($changed$iv9 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                        CompositionLocalMap localMap$iv$iv115 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv18);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv119 = (($changed$iv$iv116 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer3.createNode(factory$iv$iv$iv5);
                        } else {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv116);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                        int i111112 = ($changed$iv$iv$iv119 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                        int i111113 = (($changed$iv9 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                        enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                        Arrangement.Horizontal center9 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical centerVertically9 = Alignment.Companion.getCenterVertically();
                        Modifier modifierClip9 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                        if (enabled) {
                            j = accent;
                        } else {
                            j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        Modifier modifier9 = BackgroundKt.background-bw27NRU$default(modifierClip9, j, (Shape) null, 2, (Object) null);
                        $composer3.startReplaceGroup(-1477954158);
                        ComposerKt.sourceInformation($composer3, str3);
                        it$iv7 = $composer3.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            previewState$delegate = previewState$delegate3;
                            showPreview$delegate = showPreview$delegate2;
                            Object value$iv1111111 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1111111);
                            it$iv8 = value$iv1111111;
                        } else {
                            it$iv8 = it$iv7;
                            previewState$delegate = previewState$delegate3;
                            showPreview$delegate = showPreview$delegate2;
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv$iv9 = ClickableKt.clickable-oSLSa3U$default(modifier9, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                        previewState$delegate2 = previewState$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv116 = RowKt.rowMeasurePolicy(center9, centerVertically9, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv117 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv116 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv9);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv1110 = (($changed$iv$iv117 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer3.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv117);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                        int i111114 = ($changed$iv$iv$iv1110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope9 = RowScopeInstance.INSTANCE;
                        int i111115 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                        IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                            Set<String> setChatShareSelectionContent$lambda$115 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                            $composer2.startReplaceGroup(-31050487);
                            ComposerKt.sourceInformation($composer2, str3);
                            invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$115) | $composer2.changed(chatShareRequest);
                            it$iv9 = $composer2.rememberedValue();
                            if (invalid$iv6) {
                                Object value$iv1111112 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                $composer2.updateRememberedValue(value$iv1111112);
                                it$iv9 = value$iv1111112;
                            } else {
                                Object value$iv1111113 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                                $composer2.updateRememberedValue(value$iv1111113);
                                it$iv9 = value$iv1111113;
                            }
                            List groups9 = (List) it$iv9;
                            $composer2.endReplaceGroup();
                            int size9 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                            ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$211 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                            $composer2.startReplaceGroup(-31041814);
                            ComposerKt.sourceInformation($composer2, str3);
                            it$iv10 = $composer2.rememberedValue();
                            if (it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv1111114 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                    public final Object invoke() {
                                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv1111114);
                                it$iv10 = value$iv1111114;
                            }
                            $composer2.endReplaceGroup();
                            ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups9, size9, request, chatSharePreviewStateChatShareSelectionContent$lambda$211, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                    }
                    str3 = str2;
                    i3 = 0;
                    final MutableState mutableState1119 = selection$delegate;
                    hideThinking$delegate = hideThinking$delegate2;
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(context, hideTools$delegate, request, mutableState1119, hideThinking$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    Function0 function119 = (Function0) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477992252);
                    ComposerKt.sourceInformation($composer3, str3);
                    invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    value$iv3 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                        final MutableState mutableState11110 = hideThinking$delegate;
                        final MutableState mutableState11111 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState11110, request, mutableState11111, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        final MutableState mutableState11112 = hideThinking$delegate;
                        final MutableState mutableState11113 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState11112, request, mutableState11113, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    }
                    Function0 function1110 = (Function0) value$iv3;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477985781);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv6 = $composer3.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        selection$delegate2 = selection$delegate;
                        Object value$iv1111115 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1111115);
                        it$iv6 = value$iv1111115;
                    } else {
                        selection$delegate2 = selection$delegate;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareFloatingActions(z6, zChatShareSelectionContent$lambda$12, zChatShareSelectionContent$lambda$13, function116, function119, function1110, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r25.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    CompositionLocal this_$iv12 = ChatColorsKt.getLocalChatPalette();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume12 = $composer3.consume(this_$iv12);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume12).getSeparator-0d7_KjU(), $composer3, 48, 1);
                    Modifier modifier$iv19 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                    int $changed$iv10 = i3;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv18 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv117 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv18, false);
                    int $changed$iv$iv118 = ($changed$iv10 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                    CompositionLocalMap localMap$iv$iv117 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv19);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv1111 = (($changed$iv$iv118 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv118);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                    int i111116 = ($changed$iv$iv$iv1111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                    int i111117 = (($changed$iv10 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                    enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                    Arrangement.Horizontal center10 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically10 = Alignment.Companion.getCenterVertically();
                    Modifier modifierClip10 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (enabled) {
                        j = accent;
                    } else {
                        j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    Modifier modifier10 = BackgroundKt.background-bw27NRU$default(modifierClip10, j, (Shape) null, 2, (Object) null);
                    $composer3.startReplaceGroup(-1477954158);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                        Object value$iv1111116 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1111116);
                        it$iv8 = value$iv1111116;
                    } else {
                        it$iv8 = it$iv7;
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv10 = ClickableKt.clickable-oSLSa3U$default(modifier10, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                    previewState$delegate2 = previewState$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv118 = RowKt.rowMeasurePolicy(center10, centerVertically10, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv119 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv118 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv10);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv1112 = (($changed$iv$iv119 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv119);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                    int i111118 = ($changed$iv$iv$iv1112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope10 = RowScopeInstance.INSTANCE;
                    int i111119 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                    IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                        Set<String> setChatShareSelectionContent$lambda$116 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                        $composer2.startReplaceGroup(-31050487);
                        ComposerKt.sourceInformation($composer2, str3);
                        invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$116) | $composer2.changed(chatShareRequest);
                        it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv6) {
                            Object value$iv1111117 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv1111117);
                            it$iv9 = value$iv1111117;
                        } else {
                            Object value$iv1111118 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv1111118);
                            it$iv9 = value$iv1111118;
                        }
                        List groups10 = (List) it$iv9;
                        $composer2.endReplaceGroup();
                        int size10 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                        ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$212 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                        $composer2.startReplaceGroup(-31041814);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv1111119 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv1111119);
                            it$iv10 = value$iv1111119;
                        }
                        $composer2.endReplaceGroup();
                        ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups10, size10, request, chatSharePreviewStateChatShareSelectionContent$lambda$212, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv2 = measurePolicy$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv114);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                int i210 = ($changed$iv$iv$iv117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i211 = ((0 >> 6) & 112) | 6;
                $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1424301402, "C215@11223L1359,251@12792L881,265@13707L167,270@13911L179,275@14118L26,247@12595L1628:ChatShareSelectionScreen.kt#nvadn7");
                Modifier modifier$iv110 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, CHAT_READING_MAX_WIDTH, 1, (Object) null), 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter());
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv19 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv119 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv19, false);
                int $changed$iv$iv1110 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv119 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv110);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1113 = (($changed$iv$iv1110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv1110);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                int i1111110 = ($changed$iv$iv$iv1113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i1111111 = ((0 >> 6) & 112) | 6;
                BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2446 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1078059518, "C226@11666L629,222@11461L834,242@12426L13,243@12471L18,239@12308L262:ChatShareSelectionScreen.kt#nvadn7");
                PaddingValues paddingValues6 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, FLOATING_BAR_CLEARANCE, 0.0f, Dp.constructor-impl(8), 5, (Object) null);
                Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer3.startReplaceGroup(-380859803);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                invalid$iv2 = $composer3.changedInstance(cells) | $composer3.changedInstance(byId) | $composer3.changed(accent);
                value$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                    b = -553112988;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                    b = -553112988;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default6, listState2, paddingValues6, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer3, 390, 504);
                $composer3.startReplaceGroup(-380836099);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    selection$delegate = selection$delegate3;
                    Object value$iv11124 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11124);
                    it$iv2 = value$iv11124;
                } else {
                    selection$delegate = selection$delegate3;
                }
                Function0 function1111 = (Function0) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-380834654);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv11125 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(selection$delegate, (Set) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11125);
                    it$iv3 = value$iv11125;
                }
                $composer3.endReplaceGroup();
                ChatShareDragStrip(cells, listState2, function1111, (Function1) it$iv3, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2446.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer3, 3456, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean z7 = !ChatShareSelectionContent$lambda$15(selection$delegate).isEmpty();
                boolean zChatShareSelectionContent$lambda$14 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
                boolean zChatShareSelectionContent$lambda$15 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
                $composer3.startReplaceGroup(-1478027358);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                invalid$iv3 = $composer3.changed(listState2) | $composer3.changed(clearancePx) | $composer3.changedInstance(cells);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv1126 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1126);
                    it$iv4 = value$iv1126;
                } else {
                    Object value$iv1127 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1127);
                    it$iv4 = value$iv1127;
                }
                Function0 function1112 = (Function0) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477998792);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                $composer2 = $composer3;
                chatShareRequest = request;
                invalid$iv4 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                it$iv5 = $composer3.rememberedValue();
                if (invalid$iv4) {
                    str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        value$iv2 = it$iv5;
                        str3 = str2;
                        hideThinking$delegate = hideThinking$delegate2;
                        i3 = 0;
                    }
                    Function0 function1113 = (Function0) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477992252);
                    ComposerKt.sourceInformation($composer3, str3);
                    invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    value$iv3 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                        final MutableState mutableState11114 = hideThinking$delegate;
                        final MutableState mutableState11115 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState11114, request, mutableState11115, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        final MutableState mutableState11116 = hideThinking$delegate;
                        final MutableState mutableState11117 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState11116, request, mutableState11117, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    }
                    Function0 function1114 = (Function0) value$iv3;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477985781);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv6 = $composer3.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        selection$delegate2 = selection$delegate;
                        Object value$iv11111110 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11111110);
                        it$iv6 = value$iv11111110;
                    } else {
                        selection$delegate2 = selection$delegate;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareFloatingActions(z7, zChatShareSelectionContent$lambda$14, zChatShareSelectionContent$lambda$15, function1112, function1113, function1114, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r25.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    CompositionLocal this_$iv13 = ChatColorsKt.getLocalChatPalette();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume13 = $composer3.consume(this_$iv13);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume13).getSeparator-0d7_KjU(), $composer3, 48, 1);
                    Modifier modifier$iv111 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                    int $changed$iv11 = i3;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv110 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv1110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv110, false);
                    int $changed$iv$iv1111 = ($changed$iv11 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                    CompositionLocalMap localMap$iv$iv1110 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv111);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv1114 = (($changed$iv$iv1111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv1111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1111);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
                    int i1111112 = ($changed$iv$iv$iv1114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope11 = BoxScopeInstance.INSTANCE;
                    int i1111113 = (($changed$iv11 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                    enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                    Arrangement.Horizontal center11 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically11 = Alignment.Companion.getCenterVertically();
                    Modifier modifierClip11 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (enabled) {
                        j = accent;
                    } else {
                        j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    Modifier modifier11 = BackgroundKt.background-bw27NRU$default(modifierClip11, j, (Shape) null, 2, (Object) null);
                    $composer3.startReplaceGroup(-1477954158);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                        Object value$iv11111111 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11111111);
                        it$iv8 = value$iv11111111;
                    } else {
                        it$iv8 = it$iv7;
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv11 = ClickableKt.clickable-oSLSa3U$default(modifier11, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                    previewState$delegate2 = previewState$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1111 = RowKt.rowMeasurePolicy(center11, centerVertically11, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv1112 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1111 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv11);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv1115 = (($changed$iv$iv1112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv1112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1112);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1113, ComposeUiNode.Companion.getSetModifier());
                    int i1111114 = ($changed$iv$iv$iv1115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope11 = RowScopeInstance.INSTANCE;
                    int i1111115 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                    IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                        Set<String> setChatShareSelectionContent$lambda$117 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                        $composer2.startReplaceGroup(-31050487);
                        ComposerKt.sourceInformation($composer2, str3);
                        invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$117) | $composer2.changed(chatShareRequest);
                        it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv6) {
                            Object value$iv11111112 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv11111112);
                            it$iv9 = value$iv11111112;
                        } else {
                            Object value$iv11111113 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv11111113);
                            it$iv9 = value$iv11111113;
                        }
                        List groups11 = (List) it$iv9;
                        $composer2.endReplaceGroup();
                        int size11 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                        ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$213 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                        $composer2.startReplaceGroup(-31041814);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv11111114 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11111114);
                            it$iv10 = value$iv11111114;
                        }
                        $composer2.endReplaceGroup();
                        ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups11, size11, request, chatSharePreviewStateChatShareSelectionContent$lambda$213, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                }
                str3 = str2;
                i3 = 0;
                final MutableState mutableState11118 = selection$delegate;
                hideThinking$delegate = hideThinking$delegate2;
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(context, hideTools$delegate, request, mutableState11118, hideThinking$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                Function0 function1115 = (Function0) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477992252);
                ComposerKt.sourceInformation($composer3, str3);
                invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                value$iv3 = $composer3.rememberedValue();
                if (invalid$iv5) {
                    final MutableState mutableState11119 = hideThinking$delegate;
                    final MutableState mutableState111110 = selection$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState11119, request, mutableState111110, hideTools$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    final MutableState mutableState111111 = hideThinking$delegate;
                    final MutableState mutableState111112 = selection$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState111111, request, mutableState111112, hideTools$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                }
                Function0 function1116 = (Function0) value$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477985781);
                ComposerKt.sourceInformation($composer3, str3);
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    selection$delegate2 = selection$delegate;
                    Object value$iv11111115 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11111115);
                    it$iv6 = value$iv11111115;
                } else {
                    selection$delegate2 = selection$delegate;
                }
                $composer3.endReplaceGroup();
                ChatShareFloatingActions(z7, zChatShareSelectionContent$lambda$14, zChatShareSelectionContent$lambda$15, function1112, function1115, function1116, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r25.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                CompositionLocal this_$iv14 = ChatColorsKt.getLocalChatPalette();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume14 = $composer3.consume(this_$iv14);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume14).getSeparator-0d7_KjU(), $composer3, 48, 1);
                Modifier modifier$iv112 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                int $changed$iv12 = i3;
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv111 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv1112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv111, false);
                int $changed$iv$iv1113 = ($changed$iv12 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                CompositionLocalMap localMap$iv$iv1112 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv112);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1116 = (($changed$iv$iv1113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1113);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1114, ComposeUiNode.Companion.getSetModifier());
                int i1111116 = ($changed$iv$iv$iv1116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope12 = BoxScopeInstance.INSTANCE;
                int i1111117 = (($changed$iv12 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                Arrangement.Horizontal center12 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical centerVertically12 = Alignment.Companion.getCenterVertically();
                Modifier modifierClip12 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                if (enabled) {
                    j = accent;
                } else {
                    j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                Modifier modifier12 = BackgroundKt.background-bw27NRU$default(modifierClip12, j, (Shape) null, 2, (Object) null);
                $composer3.startReplaceGroup(-1477954158);
                ComposerKt.sourceInformation($composer3, str3);
                it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    previewState$delegate = previewState$delegate3;
                    showPreview$delegate = showPreview$delegate2;
                    Object value$iv11111116 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11111116);
                    it$iv8 = value$iv11111116;
                } else {
                    it$iv8 = it$iv7;
                    previewState$delegate = previewState$delegate3;
                    showPreview$delegate = showPreview$delegate2;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv12 = ClickableKt.clickable-oSLSa3U$default(modifier12, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                previewState$delegate2 = previewState$delegate;
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv1113 = RowKt.rowMeasurePolicy(center12, centerVertically12, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv1114 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv1113 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv12);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1117 = (($changed$iv$iv1114 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1113, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1114);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                int i1111118 = ($changed$iv$iv$iv1117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope12 = RowScopeInstance.INSTANCE;
                int i1111119 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                    Set<String> setChatShareSelectionContent$lambda$118 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                    $composer2.startReplaceGroup(-31050487);
                    ComposerKt.sourceInformation($composer2, str3);
                    invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$118) | $composer2.changed(chatShareRequest);
                    it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv6) {
                        Object value$iv11111117 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                        $composer2.updateRememberedValue(value$iv11111117);
                        it$iv9 = value$iv11111117;
                    } else {
                        Object value$iv11111118 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                        $composer2.updateRememberedValue(value$iv11111118);
                        it$iv9 = value$iv11111118;
                    }
                    List groups12 = (List) it$iv9;
                    $composer2.endReplaceGroup();
                    int size12 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                    ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$214 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                    $composer2.startReplaceGroup(-31041814);
                    ComposerKt.sourceInformation($composer2, str3);
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv11111119 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11111119);
                        it$iv10 = value$iv11111119;
                    }
                    $composer2.endReplaceGroup();
                    ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups12, size12, request, chatSharePreviewStateChatShareSelectionContent$lambda$214, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer$iv = $composer3;
                materialized$iv$iv = materialized$iv$iv2;
            }
            allSelected = z;
            if (ChatShareSelectionContent$lambda$15(selection$delegate3).isEmpty()) {
                $composer3.startReplaceGroup(1877635301);
                ComposerKt.sourceInformation($composer3, "205@10516L51");
                String strStringResource13 = StringResources_androidKt.stringResource(R.string.chat_share_select_messages, $composer3, 0);
                $composer3.endReplaceGroup();
                str = strStringResource13;
                i = 0;
            } else {
                $composer3.startReplaceGroup(1877637520);
                ComposerKt.sourceInformation($composer3, "206@10585L62");
                i = 0;
                String strStringResource14 = StringResources_androidKt.stringResource(R.string.chat_share_n_selected, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate3).size())}, $composer3, 0);
                $composer3.endReplaceGroup();
                str = strStringResource14;
            }
            String strStringResource15 = StringResources_androidKt.stringResource(R.string.common_cancel, $composer3, i);
            if (allSelected) {
                i2 = R.string.chat_share_deselect_all;
            } else {
                i2 = R.string.chat_share_select_all;
            }
            int $changed$iv$iv$iv1118 = i2;
            String strStringResource16 = StringResources_androidKt.stringResource($changed$iv$iv$iv1118, $composer3, i);
            $composer3.startReplaceGroup(1877647518);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            invalid$iv = $composer3.changed(allSelected) | $composer3.changedInstance(cells);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv122 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda21
                public final Object invoke() {
                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$30$lambda$29(allSelected, cells, selection$delegate3);
                }
            };
            $composer3.updateRememberedValue(value$iv122);
            it$iv = value$iv122;
            $composer3.endReplaceGroup();
            listState2 = listState;
            ChatShareTopBar(str, strStringResource15, function0, strStringResource16, (Function0) it$iv, null, $composer3, ($dirty2 << 3) & 896, 32);
            Modifier modifier$iv113 = ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatShareSelectionContent_u24lambda_u2458, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv112 = Alignment.Companion.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv112, false);
            int $changed$iv$iv1115 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv113);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv1119 = (($changed$iv$iv1115 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv1115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1116, ComposeUiNode.Companion.getSetModifier());
                int i212 = ($changed$iv$iv$iv1119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i213 = ((0 >> 6) & 112) | 6;
                $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1424301402, "C215@11223L1359,251@12792L881,265@13707L167,270@13911L179,275@14118L26,247@12595L1628:ChatShareSelectionScreen.kt#nvadn7");
                Modifier modifier$iv114 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, CHAT_READING_MAX_WIDTH, 1, (Object) null), 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter());
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv113 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv1114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv113, false);
                int $changed$iv$iv1116 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv1114 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer3, modifier$iv114);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11110 = (($changed$iv$iv1116 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv1116);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1117, ComposeUiNode.Companion.getSetModifier());
                int i11111110 = ($changed$iv$iv$iv11110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i11111111 = ((0 >> 6) & 112) | 6;
                BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2447 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1078059518, "C226@11666L629,222@11461L834,242@12426L13,243@12471L18,239@12308L262:ChatShareSelectionScreen.kt#nvadn7");
                PaddingValues paddingValues7 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, FLOATING_BAR_CLEARANCE, 0.0f, Dp.constructor-impl(8), 5, (Object) null);
                Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer3.startReplaceGroup(-380859803);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                invalid$iv2 = $composer3.changedInstance(cells) | $composer3.changedInstance(byId) | $composer3.changed(accent);
                value$iv = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                    b = -553112988;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                    b = -553112988;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierFillMaxSize$default7, listState2, paddingValues7, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer3, 390, 504);
                $composer3.startReplaceGroup(-380836099);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    selection$delegate = selection$delegate3;
                    Object value$iv11126 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11126);
                    it$iv2 = value$iv11126;
                } else {
                    selection$delegate = selection$delegate3;
                }
                Function0 function1117 = (Function0) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-380834654);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv11127 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(selection$delegate, (Set) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11127);
                    it$iv3 = value$iv11127;
                }
                $composer3.endReplaceGroup();
                ChatShareDragStrip(cells, listState2, function1117, (Function1) it$iv3, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2447.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer3, 3456, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean z8 = !ChatShareSelectionContent$lambda$15(selection$delegate).isEmpty();
                boolean zChatShareSelectionContent$lambda$16 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
                boolean zChatShareSelectionContent$lambda$17 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
                $composer3.startReplaceGroup(-1478027358);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                invalid$iv3 = $composer3.changed(listState2) | $composer3.changed(clearancePx) | $composer3.changedInstance(cells);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv1128 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1128);
                    it$iv4 = value$iv1128;
                } else {
                    Object value$iv1129 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1129);
                    it$iv4 = value$iv1129;
                }
                Function0 function1118 = (Function0) it$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477998792);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                $composer2 = $composer3;
                chatShareRequest = request;
                invalid$iv4 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                it$iv5 = $composer3.rememberedValue();
                if (invalid$iv4) {
                    str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        value$iv2 = it$iv5;
                        str3 = str2;
                        hideThinking$delegate = hideThinking$delegate2;
                        i3 = 0;
                    }
                    Function0 function1119 = (Function0) value$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477992252);
                    ComposerKt.sourceInformation($composer3, str3);
                    invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                    value$iv3 = $composer3.rememberedValue();
                    if (invalid$iv5) {
                        final MutableState mutableState111113 = hideThinking$delegate;
                        final MutableState mutableState111114 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState111113, request, mutableState111114, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        final MutableState mutableState111115 = hideThinking$delegate;
                        final MutableState mutableState111116 = selection$delegate;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState111115, request, mutableState111116, hideTools$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    }
                    Function0 function11110 = (Function0) value$iv3;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-1477985781);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv6 = $composer3.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        selection$delegate2 = selection$delegate;
                        Object value$iv111111110 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111110);
                        it$iv6 = value$iv111111110;
                    } else {
                        selection$delegate2 = selection$delegate;
                    }
                    $composer3.endReplaceGroup();
                    ChatShareFloatingActions(z8, zChatShareSelectionContent$lambda$16, zChatShareSelectionContent$lambda$17, function1118, function1119, function11110, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r25.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                    CompositionLocal this_$iv15 = ChatColorsKt.getLocalChatPalette();
                    ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume15 = $composer3.consume(this_$iv15);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume15).getSeparator-0d7_KjU(), $composer3, 48, 1);
                    Modifier modifier$iv115 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                    int $changed$iv13 = i3;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv114 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv1115 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv114, false);
                    int $changed$iv$iv1117 = ($changed$iv13 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                    CompositionLocalMap localMap$iv$iv1115 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer3, modifier$iv115);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv11111 = (($changed$iv$iv1117 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1115, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv1117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1117);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1118, ComposeUiNode.Companion.getSetModifier());
                    int i11111112 = ($changed$iv$iv$iv11111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope13 = BoxScopeInstance.INSTANCE;
                    int i11111113 = (($changed$iv13 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                    enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                    Arrangement.Horizontal center13 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically13 = Alignment.Companion.getCenterVertically();
                    Modifier modifierClip13 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                    if (enabled) {
                        j = accent;
                    } else {
                        j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    Modifier modifier13 = BackgroundKt.background-bw27NRU$default(modifierClip13, j, (Shape) null, 2, (Object) null);
                    $composer3.startReplaceGroup(-1477954158);
                    ComposerKt.sourceInformation($composer3, str3);
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                        Object value$iv111111111 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111111);
                        it$iv8 = value$iv111111111;
                    } else {
                        it$iv8 = it$iv7;
                        previewState$delegate = previewState$delegate3;
                        showPreview$delegate = showPreview$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv13 = ClickableKt.clickable-oSLSa3U$default(modifier13, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                    previewState$delegate2 = previewState$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1116 = RowKt.rowMeasurePolicy(center13, centerVertically13, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv1118 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv1116 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv13);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv11112 = (($changed$iv$iv1118 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv1118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1118);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1119, ComposeUiNode.Companion.getSetModifier());
                    int i11111114 = ($changed$iv$iv$iv11112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope13 = RowScopeInstance.INSTANCE;
                    int i11111115 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                    IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                        Set<String> setChatShareSelectionContent$lambda$119 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                        $composer2.startReplaceGroup(-31050487);
                        ComposerKt.sourceInformation($composer2, str3);
                        invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$119) | $composer2.changed(chatShareRequest);
                        it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv6) {
                            Object value$iv111111112 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv111111112);
                            it$iv9 = value$iv111111112;
                        } else {
                            Object value$iv111111113 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                            $composer2.updateRememberedValue(value$iv111111113);
                            it$iv9 = value$iv111111113;
                        }
                        List groups13 = (List) it$iv9;
                        $composer2.endReplaceGroup();
                        int size13 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                        ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$215 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                        $composer2.startReplaceGroup(-31041814);
                        ComposerKt.sourceInformation($composer2, str3);
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv111111114 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                                public final Object invoke() {
                                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv111111114);
                            it$iv10 = value$iv111111114;
                        }
                        $composer2.endReplaceGroup();
                        ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups13, size13, request, chatSharePreviewStateChatShareSelectionContent$lambda$215, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                }
                str3 = str2;
                i3 = 0;
                final MutableState mutableState111117 = selection$delegate;
                hideThinking$delegate = hideThinking$delegate2;
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(context, hideTools$delegate, request, mutableState111117, hideThinking$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                Function0 function11111 = (Function0) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477992252);
                ComposerKt.sourceInformation($composer3, str3);
                invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                value$iv3 = $composer3.rememberedValue();
                if (invalid$iv5) {
                    final MutableState mutableState111118 = hideThinking$delegate;
                    final MutableState mutableState111119 = selection$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState111118, request, mutableState111119, hideTools$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    final MutableState mutableState1111110 = hideThinking$delegate;
                    final MutableState mutableState1111111 = selection$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1111110, request, mutableState1111111, hideTools$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                }
                Function0 function11112 = (Function0) value$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477985781);
                ComposerKt.sourceInformation($composer3, str3);
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    selection$delegate2 = selection$delegate;
                    Object value$iv111111115 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111111115);
                    it$iv6 = value$iv111111115;
                } else {
                    selection$delegate2 = selection$delegate;
                }
                $composer3.endReplaceGroup();
                ChatShareFloatingActions(z8, zChatShareSelectionContent$lambda$16, zChatShareSelectionContent$lambda$17, function1118, function11111, function11112, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r25.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                CompositionLocal this_$iv16 = ChatColorsKt.getLocalChatPalette();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume16 = $composer3.consume(this_$iv16);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume16).getSeparator-0d7_KjU(), $composer3, 48, 1);
                Modifier modifier$iv116 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                int $changed$iv14 = i3;
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv115 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv1117 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv115, false);
                int $changed$iv$iv1119 = ($changed$iv14 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                CompositionLocalMap localMap$iv$iv1117 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer3, modifier$iv116);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11113 = (($changed$iv$iv1119 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1119);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11110, ComposeUiNode.Companion.getSetModifier());
                int i11111116 = ($changed$iv$iv$iv11113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope14 = BoxScopeInstance.INSTANCE;
                int i11111117 = (($changed$iv14 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                Arrangement.Horizontal center14 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical centerVertically14 = Alignment.Companion.getCenterVertically();
                Modifier modifierClip14 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                if (enabled) {
                    j = accent;
                } else {
                    j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                Modifier modifier14 = BackgroundKt.background-bw27NRU$default(modifierClip14, j, (Shape) null, 2, (Object) null);
                $composer3.startReplaceGroup(-1477954158);
                ComposerKt.sourceInformation($composer3, str3);
                it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    previewState$delegate = previewState$delegate3;
                    showPreview$delegate = showPreview$delegate2;
                    Object value$iv111111116 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111111116);
                    it$iv8 = value$iv111111116;
                } else {
                    it$iv8 = it$iv7;
                    previewState$delegate = previewState$delegate3;
                    showPreview$delegate = showPreview$delegate2;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv14 = ClickableKt.clickable-oSLSa3U$default(modifier14, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                previewState$delegate2 = previewState$delegate;
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv1118 = RowKt.rowMeasurePolicy(center14, centerVertically14, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv11110 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv1118 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv14);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11114 = (($changed$iv$iv11110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11110);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11111, ComposeUiNode.Companion.getSetModifier());
                int i11111118 = ($changed$iv$iv$iv11114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope14 = RowScopeInstance.INSTANCE;
                int i11111119 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                    Set<String> setChatShareSelectionContent$lambda$1110 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                    $composer2.startReplaceGroup(-31050487);
                    ComposerKt.sourceInformation($composer2, str3);
                    invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$1110) | $composer2.changed(chatShareRequest);
                    it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv6) {
                        Object value$iv111111117 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                        $composer2.updateRememberedValue(value$iv111111117);
                        it$iv9 = value$iv111111117;
                    } else {
                        Object value$iv111111118 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                        $composer2.updateRememberedValue(value$iv111111118);
                        it$iv9 = value$iv111111118;
                    }
                    List groups14 = (List) it$iv9;
                    $composer2.endReplaceGroup();
                    int size14 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                    ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$216 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                    $composer2.startReplaceGroup(-31041814);
                    ComposerKt.sourceInformation($composer2, str3);
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv111111119 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv111111119);
                        it$iv10 = value$iv111111119;
                    }
                    $composer2.endReplaceGroup();
                    ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups14, size14, request, chatSharePreviewStateChatShareSelectionContent$lambda$216, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv2 = measurePolicy$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv1115);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv1116, ComposeUiNode.Companion.getSetModifier());
            int i214 = ($changed$iv$iv$iv1119 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i215 = ((0 >> 6) & 112) | 6;
            $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1424301402, "C215@11223L1359,251@12792L881,265@13707L167,270@13911L179,275@14118L26,247@12595L1628:ChatShareSelectionScreen.kt#nvadn7");
            Modifier modifier$iv117 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452.align(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, CHAT_READING_MAX_WIDTH, 1, (Object) null), 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter());
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv116 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv1119 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv116, false);
            int $changed$iv$iv11111 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv1119 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer3, modifier$iv117);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11115 = (($changed$iv$iv11111 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1119, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv11111);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11112, ComposeUiNode.Companion.getSetModifier());
            int i111111110 = ($changed$iv$iv$iv11115 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i111111111 = ((0 >> 6) & 112) | 6;
            BoxScope $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2448 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1078059518, "C226@11666L629,222@11461L834,242@12426L13,243@12471L18,239@12308L262:ChatShareSelectionScreen.kt#nvadn7");
            PaddingValues paddingValues8 = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, FLOATING_BAR_CLEARANCE, 0.0f, Dp.constructor-impl(8), 5, (Object) null);
            Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer3.startReplaceGroup(-380859803);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            invalid$iv2 = $composer3.changedInstance(cells) | $composer3.changedInstance(byId) | $composer3.changed(accent);
            value$iv = $composer3.rememberedValue();
            if (invalid$iv2) {
                $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                b = -553112988;
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                    public final Object invoke(Object obj) {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453 = $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452;
                b = -553112988;
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda23
                    public final Object invoke(Object obj) {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(cells, byId, accent, selection$delegate3, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default8, listState2, paddingValues8, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer3, 390, 504);
            $composer3.startReplaceGroup(-380836099);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                selection$delegate = selection$delegate3;
                Object value$iv11128 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(selection$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv11128);
                it$iv2 = value$iv11128;
            } else {
                selection$delegate = selection$delegate3;
            }
            Function0 function11113 = (Function0) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-380834654);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv11129 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(selection$delegate, (Set) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv11129);
                it$iv3 = value$iv11129;
            }
            $composer3.endReplaceGroup();
            ChatShareDragStrip(cells, listState2, function11113, (Function1) it$iv3, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2452_u24lambda_u2448.align(Modifier.Companion, Alignment.Companion.getCenterStart()), $composer3, 3456, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean z9 = !ChatShareSelectionContent$lambda$15(selection$delegate).isEmpty();
            boolean zChatShareSelectionContent$lambda$18 = ChatShareSelectionContent$lambda$2(hideTools$delegate);
            boolean zChatShareSelectionContent$lambda$19 = ChatShareSelectionContent$lambda$5(hideThinking$delegate2);
            $composer3.startReplaceGroup(-1478027358);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            invalid$iv3 = $composer3.changed(listState2) | $composer3.changed(clearancePx) | $composer3.changedInstance(cells);
            it$iv4 = $composer3.rememberedValue();
            if (invalid$iv3) {
                Object value$iv11210 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv11210);
                it$iv4 = value$iv11210;
            } else {
                Object value$iv11211 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(listState2, cells, clearancePx, selection$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv11211);
                it$iv4 = value$iv11211;
            }
            Function0 function11114 = (Function0) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1477998792);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            $composer2 = $composer3;
            chatShareRequest = request;
            invalid$iv4 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
            it$iv5 = $composer3.rememberedValue();
            if (invalid$iv4) {
                str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    value$iv2 = it$iv5;
                    str3 = str2;
                    hideThinking$delegate = hideThinking$delegate2;
                    i3 = 0;
                }
                Function0 function11115 = (Function0) value$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477992252);
                ComposerKt.sourceInformation($composer3, str3);
                invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
                value$iv3 = $composer3.rememberedValue();
                if (invalid$iv5) {
                    final MutableState mutableState1111112 = hideThinking$delegate;
                    final MutableState mutableState1111113 = selection$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1111112, request, mutableState1111113, hideTools$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    final MutableState mutableState1111114 = hideThinking$delegate;
                    final MutableState mutableState1111115 = selection$delegate;
                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1111114, request, mutableState1111115, hideTools$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                }
                Function0 function11116 = (Function0) value$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1477985781);
                ComposerKt.sourceInformation($composer3, str3);
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    selection$delegate2 = selection$delegate;
                    Object value$iv1111111110 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1111111110);
                    it$iv6 = value$iv1111111110;
                } else {
                    selection$delegate2 = selection$delegate;
                }
                $composer3.endReplaceGroup();
                ChatShareFloatingActions(z9, zChatShareSelectionContent$lambda$18, zChatShareSelectionContent$lambda$19, function11114, function11115, function11116, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r25.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                ComposerKt.sourceInformationMarkerEnd((Composer) r25);
                CompositionLocal this_$iv17 = ChatColorsKt.getLocalChatPalette();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume17 = $composer3.consume(this_$iv17);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume17).getSeparator-0d7_KjU(), $composer3, 48, 1);
                Modifier modifier$iv118 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
                int $changed$iv15 = i3;
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv117 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv11110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv117, false);
                int $changed$iv$iv11112 = ($changed$iv15 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
                CompositionLocalMap localMap$iv$iv11110 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer3, modifier$iv118);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11116 = (($changed$iv$iv11112 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11112);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11113, ComposeUiNode.Companion.getSetModifier());
                int i111111112 = ($changed$iv$iv$iv11116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope15 = BoxScopeInstance.INSTANCE;
                int i111111113 = (($changed$iv15 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
                enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
                Arrangement.Horizontal center15 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical centerVertically15 = Alignment.Companion.getCenterVertically();
                Modifier modifierClip15 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
                if (enabled) {
                    j = accent;
                } else {
                    j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                Modifier modifier15 = BackgroundKt.background-bw27NRU$default(modifierClip15, j, (Shape) null, 2, (Object) null);
                $composer3.startReplaceGroup(-1477954158);
                ComposerKt.sourceInformation($composer3, str3);
                it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    previewState$delegate = previewState$delegate3;
                    showPreview$delegate = showPreview$delegate2;
                    Object value$iv1111111111 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1111111111);
                    it$iv8 = value$iv1111111111;
                } else {
                    it$iv8 = it$iv7;
                    previewState$delegate = previewState$delegate3;
                    showPreview$delegate = showPreview$delegate2;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv15 = ClickableKt.clickable-oSLSa3U$default(modifier15, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
                previewState$delegate2 = previewState$delegate;
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11111 = RowKt.rowMeasurePolicy(center15, centerVertically15, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv11113 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11111 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv15);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11117 = (($changed$iv$iv11113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11113);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11114, ComposeUiNode.Companion.getSetModifier());
                int i111111114 = ($changed$iv$iv$iv11117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope15 = RowScopeInstance.INSTANCE;
                int i111111115 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
                IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                    Set<String> setChatShareSelectionContent$lambda$1111 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                    $composer2.startReplaceGroup(-31050487);
                    ComposerKt.sourceInformation($composer2, str3);
                    invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$1111) | $composer2.changed(chatShareRequest);
                    it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv6) {
                        Object value$iv1111111112 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                        $composer2.updateRememberedValue(value$iv1111111112);
                        it$iv9 = value$iv1111111112;
                    } else {
                        Object value$iv1111111113 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                        $composer2.updateRememberedValue(value$iv1111111113);
                        it$iv9 = value$iv1111111113;
                    }
                    List groups15 = (List) it$iv9;
                    $composer2.endReplaceGroup();
                    int size15 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                    ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$217 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                    $composer2.startReplaceGroup(-31041814);
                    ComposerKt.sourceInformation($composer2, str3);
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111114 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                            public final Object invoke() {
                                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv1111111114);
                        it$iv10 = value$iv1111111114;
                    }
                    $composer2.endReplaceGroup();
                    ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups15, size15, request, chatSharePreviewStateChatShareSelectionContent$lambda$217, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                str2 = "CC(remember):ChatShareSelectionScreen.kt#9igjgp";
            }
            str3 = str2;
            i3 = 0;
            final MutableState mutableState1111116 = selection$delegate;
            hideThinking$delegate = hideThinking$delegate2;
            value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(context, hideTools$delegate, request, mutableState1111116, hideThinking$delegate);
                }
            };
            $composer3.updateRememberedValue(value$iv2);
            Function0 function11117 = (Function0) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1477992252);
            ComposerKt.sourceInformation($composer3, str3);
            invalid$iv5 = $composer2.changedInstance(context) | $composer2.changedInstance(chatShareRequest);
            value$iv3 = $composer3.rememberedValue();
            if (invalid$iv5) {
                final MutableState mutableState1111117 = hideThinking$delegate;
                final MutableState mutableState1111118 = selection$delegate;
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1111117, request, mutableState1111118, hideTools$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            } else {
                final MutableState mutableState1111119 = hideThinking$delegate;
                final MutableState mutableState11111110 = selection$delegate;
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(context, mutableState1111119, request, mutableState11111110, hideTools$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            }
            Function0 function11118 = (Function0) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1477985781);
            ComposerKt.sourceInformation($composer3, str3);
            it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                selection$delegate2 = selection$delegate;
                Object value$iv1111111115 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(selection$delegate2);
                    }
                };
                $composer3.updateRememberedValue(value$iv1111111115);
                it$iv6 = value$iv1111111115;
            } else {
                selection$delegate2 = selection$delegate;
            }
            $composer3.endReplaceGroup();
            ChatShareFloatingActions(z9, zChatShareSelectionContent$lambda$18, zChatShareSelectionContent$lambda$19, function11114, function11117, function11118, (Function0) it$iv6, $this$ChatShareSelectionContent_u24lambda_u2457_u24lambda_u2453.align(Modifier.Companion, Alignment.Companion.getTopCenter()), $composer3, 1572864, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r25.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r25);
            ComposerKt.sourceInformationMarkerEnd((Composer) r25);
            ComposerKt.sourceInformationMarkerEnd((Composer) r25);
            CompositionLocal this_$iv18 = ChatColorsKt.getLocalChatPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume18 = $composer3.consume(this_$iv18);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), ((ChatPalette) objConsume18).getSeparator-0d7_KjU(), $composer3, 48, 1);
            Modifier modifier$iv119 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainer-0d7_KjU(), (Shape) null, 2, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(10));
            int $changed$iv16 = i3;
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv118 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv11112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv118, false);
            int $changed$iv$iv11114 = ($changed$iv16 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, (String) r22);
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i3));
            CompositionLocalMap localMap$iv$iv11112 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11115 = ComposedModifierKt.materializeModifier($composer3, modifier$iv119);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11118 = (($changed$iv$iv11114 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, (String) r95);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11114);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11115, ComposeUiNode.Companion.getSetModifier());
            int i111111116 = ($changed$iv$iv$iv11118 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope16 = BoxScopeInstance.INSTANCE;
            int i111111117 = (($changed$iv16 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1427594842, "C296@15103L129,288@14651L1063:ChatShareSelectionScreen.kt#nvadn7");
            enabled = !ChatShareSelectionContent$lambda$15(selection$delegate2).isEmpty();
            Arrangement.Horizontal center16 = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical centerVertically16 = Alignment.Companion.getCenterVertically();
            Modifier modifierClip16 = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(44)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM()));
            if (enabled) {
                j = accent;
            } else {
                j = Color.copy-wmQWz5c$default((long) r2, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            Modifier modifier16 = BackgroundKt.background-bw27NRU$default(modifierClip16, j, (Shape) null, 2, (Object) null);
            $composer3.startReplaceGroup(-1477954158);
            ComposerKt.sourceInformation($composer3, str3);
            it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                previewState$delegate = previewState$delegate3;
                showPreview$delegate = showPreview$delegate2;
                Object value$iv1111111116 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(previewState$delegate, showPreview$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv1111111116);
                it$iv8 = value$iv1111111116;
            } else {
                it$iv8 = it$iv7;
                previewState$delegate = previewState$delegate3;
                showPreview$delegate = showPreview$delegate2;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv$iv16 = ClickableKt.clickable-oSLSa3U$default(modifier16, enabled, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv8, 14, (Object) null);
            previewState$delegate2 = previewState$delegate;
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv11113 = RowKt.rowMeasurePolicy(center16, centerVertically16, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv11115 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv11113 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11116 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv16);
            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11119 = (($changed$iv$iv11115 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11113, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv11115);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11116, ComposeUiNode.Companion.getSetModifier());
            int i111111118 = ($changed$iv$iv$iv11119 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope16 = RowScopeInstance.INSTANCE;
            int i111111119 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1081813153, "C301@15266L106,303@15422L63,302@15389L311:ChatShareSelectionScreen.kt#nvadn7");
            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_share_share_count, new Object[]{Integer.valueOf(ChatShareSelectionContent$lambda$15(selection$delegate2).size())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 200112, 0, 131024);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ChatShareSelectionContent$lambda$20(showPreview$delegate)) {
                Set<String> setChatShareSelectionContent$lambda$1112 = ChatShareSelectionContent$lambda$15(selection$delegate2);
                $composer2.startReplaceGroup(-31050487);
                ComposerKt.sourceInformation($composer2, str3);
                invalid$iv6 = $composer2.changed(setChatShareSelectionContent$lambda$1112) | $composer2.changed(chatShareRequest);
                it$iv9 = $composer2.rememberedValue();
                if (invalid$iv6) {
                    Object value$iv1111111117 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                    $composer2.updateRememberedValue(value$iv1111111117);
                    it$iv9 = value$iv1111111117;
                } else {
                    Object value$iv1111111118 = ChatShareCells.INSTANCE.renderGroups(request.getCells(), ChatShareSelectionContent$lambda$15(selection$delegate2));
                    $composer2.updateRememberedValue(value$iv1111111118);
                    it$iv9 = value$iv1111111118;
                }
                List groups16 = (List) it$iv9;
                $composer2.endReplaceGroup();
                int size16 = ChatShareSelectionContent$lambda$15(selection$delegate2).size();
                ChatSharePreviewState chatSharePreviewStateChatShareSelectionContent$lambda$218 = ChatShareSelectionContent$lambda$23(previewState$delegate2);
                $composer2.startReplaceGroup(-31041814);
                ComposerKt.sourceInformation($composer2, str3);
                it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111119 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$60$lambda$59(showPreview$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv1111111119);
                    it$iv10 = value$iv1111111119;
                }
                $composer2.endReplaceGroup();
                ChatSharePreviewScreenKt.ChatSharePreviewDialog(groups16, size16, request, chatSharePreviewStateChatShareSelectionContent$lambda$218, (Function0) it$iv10, $composer2, (($dirty2 << 6) & 896) | 24576);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda22
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$61(chatShareRequest, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ChatShareSelectionContent$lambda$2(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ChatShareSelectionContent$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ChatShareSelectionContent$lambda$5(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ChatShareSelectionContent$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ChatShareSelectionContent$isHidden(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, ChatShareCell.Kind kind) {
        return (ChatShareSelectionContent$lambda$2(mutableState) && kind == ChatShareCell.Kind.TOOL) || (ChatShareSelectionContent$lambda$5(mutableState2) && kind == ChatShareCell.Kind.THINKING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ChatShareSelectionContent$lambda$15(MutableState<Set<String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Set) $this$getValue$iv.getValue();
    }

    private static final void ChatShareSelectionContent$deselectHidden(ChatShareRequest $request, MutableState<Set<String>> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
        Set<String> setChatShareSelectionContent$lambda$15 = ChatShareSelectionContent$lambda$15(mutableState);
        Iterable $this$filter$iv = $request.getCells();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ChatShareCell it = (ChatShareCell) element$iv$iv;
            if (ChatShareSelectionContent$isHidden(mutableState2, mutableState3, it.getKind())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ChatShareCell it2 = (ChatShareCell) item$iv$iv;
            destination$iv$iv2.add(it2.getId());
        }
        mutableState.setValue(SetsKt.minus(setChatShareSelectionContent$lambda$15, CollectionsKt.toSet((List) destination$iv$iv2)));
    }

    private static final boolean ChatShareSelectionContent$lambda$20(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ChatShareSelectionContent$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final ChatSharePreviewState ChatShareSelectionContent$lambda$23(MutableState<ChatSharePreviewState> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ChatSharePreviewState) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$57$lambda$30$lambda$29(boolean $allSelected, List $cells, MutableState $selection$delegate) {
        Set set;
        if ($allSelected) {
            set = SetsKt.emptySet();
        } else {
            List $this$map$iv = $cells;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ChatShareCell it = (ChatShareCell) item$iv$iv;
                destination$iv$iv.add(it.getId());
            }
            set = CollectionsKt.toSet((List) destination$iv$iv);
        }
        $selection$delegate.setValue(set);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35(final List $cells, final LinkedHashMap $byId, final long $accent, final MutableState $selection$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35$lambda$31((ChatShareCell) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m109invoke((ChatShareCell) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m109invoke(ChatShareCell chatShareCell) {
                return null;
            }
        };
        $this$LazyColumn.items($cells.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke($cells.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke($cells.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int $changed2 = $dirty & 14;
                    final ChatShareCell cell = (ChatShareCell) $cells.get(it);
                    $composer.startReplaceGroup(-131671985);
                    ComposerKt.sourceInformation($composer, "C*234@12042L86,235@12164L76,229@11815L448:ChatShareSelectionScreen.kt#nvadn7");
                    ChatMessage message = (ChatMessage) $byId.get(cell.getMessageId());
                    if (message == null) {
                        $composer.endReplaceGroup();
                    } else {
                        boolean zContains = ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15($selection$delegate).contains(cell.getId());
                        long j = $accent;
                        $composer.startReplaceGroup(-558427709);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                        boolean invalid$iv = ((($changed2 & 112) ^ 48) > 32 && $composer.changed(cell)) || ($changed2 & 48) == 32;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            final MutableState mutableState = $selection$delegate;
                            Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareSelectionContent$2$2$1$1$1$2$1$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m108invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m108invoke() {
                                    mutableState.setValue(ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(mutableState).contains(cell.getId()) ? SetsKt.minus(ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(mutableState), cell.getId()) : SetsKt.plus(ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(mutableState), cell.getId()));
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        Function0 function0 = (Function0) it$iv;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-558423815);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance($cells) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(cell)) || ($changed2 & 48) == 32);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            final List list = $cells;
                            final MutableState mutableState2 = $selection$delegate;
                            Object value$iv2 = (Function1) new Function1<Boolean, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareSelectionContent$2$2$1$1$1$2$2$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke(((Boolean) p1).booleanValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(boolean on) {
                                    mutableState2.setValue(ChatShareCells.INSTANCE.setBelow(cell.getId(), list, ChatShareSelectionScreenKt.ChatShareSelectionContent$lambda$15(mutableState2), on));
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        ChatShareSelectionScreenKt.m102ChatShareRowuDo3WH8(cell, message, zContains, j, function0, (Function1) it$iv2, $composer, ($changed2 >> 3) & 14);
                        $composer.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$36$lambda$35$lambda$31(ChatShareCell it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$57$lambda$52$lambda$41$lambda$40$lambda$39(MutableState $selection$delegate, Set it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $selection$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$57$lambda$52$lambda$45$lambda$44(LazyListState $listState, List $cells, float $clearancePx, MutableState $selection$delegate) {
        Integer numValueOf;
        LazyListLayoutInfo info = $listState.getLayoutInfo();
        Iterable $this$filter$iv = info.getVisibleItemsInfo();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            LazyListItemInfo it2 = (LazyListItemInfo) element$iv$iv;
            int top = it2.getOffset() - info.getViewportStartOffset();
            if (((float) (it2.getSize() + top)) > $clearancePx && top < info.getViewportEndOffset() - info.getViewportStartOffset()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List visible = (List) destination$iv$iv;
        Iterator it3 = visible.iterator();
        Integer num = null;
        if (it3.hasNext()) {
            LazyListItemInfo it4 = (LazyListItemInfo) it3.next();
            numValueOf = Integer.valueOf(it4.getIndex());
            while (it3.hasNext()) {
                LazyListItemInfo it5 = (LazyListItemInfo) it3.next();
                Integer numValueOf2 = Integer.valueOf(it5.getIndex());
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        Integer num2 = numValueOf;
        if (num2 != null) {
            num = num2;
        } else if (!$cells.isEmpty()) {
            num = 0;
        }
        Integer first = num;
        if (first != null && CollectionsKt.getIndices($cells).contains(first.intValue())) {
            $selection$delegate.setValue(ChatShareCells.INSTANCE.setBelow(((ChatShareCell) $cells.get(first.intValue())).getId(), $cells, ChatShareSelectionContent$lambda$15($selection$delegate), true));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$57$lambda$52$lambda$47$lambda$46(Context $context, MutableState $hideTools$delegate, ChatShareRequest $request, MutableState $selection$delegate, MutableState $hideThinking$delegate) {
        ChatShareSelectionContent$lambda$3($hideTools$delegate, !ChatShareSelectionContent$lambda$2($hideTools$delegate));
        ChatSharePrefs.INSTANCE.setHideTools($context, ChatShareSelectionContent$lambda$2($hideTools$delegate));
        ChatShareSelectionContent$deselectHidden($request, $selection$delegate, $hideTools$delegate, $hideThinking$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$57$lambda$52$lambda$49$lambda$48(Context $context, MutableState $hideThinking$delegate, ChatShareRequest $request, MutableState $selection$delegate, MutableState $hideTools$delegate) {
        ChatShareSelectionContent$lambda$6($hideThinking$delegate, !ChatShareSelectionContent$lambda$5($hideThinking$delegate));
        ChatSharePrefs.INSTANCE.setHideThinking($context, ChatShareSelectionContent$lambda$5($hideThinking$delegate));
        ChatShareSelectionContent$deselectHidden($request, $selection$delegate, $hideTools$delegate, $hideThinking$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$57$lambda$52$lambda$51$lambda$50(MutableState $selection$delegate) {
        $selection$delegate.setValue(SetsKt.emptySet());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$57$lambda$56$lambda$54$lambda$53(MutableState $previewState$delegate, MutableState $showPreview$delegate) {
        $previewState$delegate.setValue(new ChatSharePreviewState());
        ChatShareSelectionContent$lambda$21($showPreview$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareSelectionContent$lambda$60$lambda$59(MutableState $showPreview$delegate) {
        ChatShareSelectionContent$lambda$21($showPreview$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:106:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:107:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:118:0x0489  */
    /* JADX WARN: Code duplicated, block: B:119:0x04ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x04af  */
    /* JADX WARN: Code duplicated, block: B:121:0x053d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0583  */
    public static final void ChatShareTopBar(final String title, final String leading, final Function0<Unit> function0, String trailing, Function0<Unit> function1, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        String str;
        Function0<Unit> function3;
        Function2<? super Composer, ? super Integer, Unit> function4;
        String trailing2;
        Function0<Unit> function5;
        Modifier modifier$iv$iv;
        Composer $composer2;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Function2<? super Composer, ? super Integer, Unit> function6;
        Composer $composer3;
        Intrinsics.checkNotNullParameter(title, ChatSearchUnits.TITLE);
        Intrinsics.checkNotNullParameter(leading, "leading");
        Intrinsics.checkNotNullParameter(function0, "onLeading");
        Composer $composer4 = $composer.startRestartGroup(-207368165);
        ComposerKt.sourceInformation($composer4, "C(ChatShareTopBar)P(3!2,4)332@16335L2,335@16429L11,336@16453L1372:ChatShareSelectionScreen.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(leading) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer4.changedInstance(function0) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            str = trailing;
        } else if (($changed & 3072) == 0) {
            str = trailing;
            $dirty |= $composer4.changed(str) ? 2048 : ChatShareImageStrips.STRIP;
        } else {
            str = trailing;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            function3 = function1;
        } else if (($changed & 24576) == 0) {
            function3 = function1;
            $dirty |= $composer4.changedInstance(function3) ? 16384 : 8192;
        } else {
            function3 = function1;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= 196608;
            function4 = function2;
        } else if ((196608 & $changed) == 0) {
            function4 = function2;
            $dirty |= $composer4.changedInstance(function4) ? 131072 : ChatSharePngWriter.CHUNK;
        } else {
            function4 = function2;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            trailing2 = str;
            function5 = function3;
            $composer2 = $composer4;
            function6 = function4;
        } else {
            trailing2 = i2 != 0 ? null : str;
            if (i3 != 0) {
                $composer4.startReplaceGroup(76442374);
                ComposerKt.sourceInformation($composer4, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
                Object it$iv = $composer4.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer4.endReplaceGroup();
                function5 = (Function0) it$iv;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                function4 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-207368165, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareTopBar (ChatShareSelectionScreen.kt:334)");
            }
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary-0d7_KjU();
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(52)), Dp.constructor-impl(6), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(factory$iv$iv$iv2);
            } else {
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                modifier$iv$iv = modifier$iv;
            } else {
                modifier$iv$iv = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i6 = ((6 >> 6) & 112) | 6;
                BoxScope $this$ChatShareTopBar_u24lambda_u2465 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer4, 111381925, "C337@16544L338,351@17033L11,347@16891L367,357@17267L552:ChatShareSelectionScreen.kt#nvadn7");
                TextKt.Text--4IGK_g(leading, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip($this$ChatShareTopBar_u24lambda_u2465.align(Modifier.Companion, Alignment.Companion.getCenterStart()), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(8)), accent, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, (($dirty2 >> 3) & 14) | 3072, 0, 131056);
                Function2<? super Composer, ? super Integer, Unit> function7 = function4;
                $composer2 = $composer4;
                TextKt.Text--4IGK_g(title, SizeKt.widthIn-VpY3zN4$default($this$ChatShareTopBar_u24lambda_u2465.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(220), 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface-0d7_KjU(), TextUnitKt.getSp(17), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer4, ($dirty2 & 14) | 199680, 3120, 120272);
                Modifier modifier$iv2 = $this$ChatShareTopBar_u24lambda_u2465.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(factory$iv$iv$iv);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, 261367973, "C:ChatShareSelectionScreen.kt#nvadn7");
                function6 = function7;
                if (function6 != null) {
                    $composer4.startReplaceGroup(1255358355);
                    ComposerKt.sourceInformation($composer4, "359@17383L17");
                    function6.invoke($composer4, Integer.valueOf(($dirty2 >> 15) & 14));
                    $composer4.endReplaceGroup();
                    $composer3 = $composer4;
                } else if (trailing2 != null) {
                    $composer4.startReplaceGroup(261467482);
                    ComposerKt.sourceInformation($composer4, "360@17437L358");
                    $composer3 = $composer4;
                    TextKt.Text--4IGK_g(trailing2, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), false, (String) null, (Role) null, (MutableInteractionSource) null, function5, 15, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(8)), accent, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 9) & 14) | 3072, 0, 131056);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3 = $composer4;
                    $composer3.startReplaceGroup(261825408);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i10 = ((6 >> 6) & 112) | 6;
            BoxScope $this$ChatShareTopBar_u24lambda_u2466 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, 111381925, "C337@16544L338,351@17033L11,347@16891L367,357@17267L552:ChatShareSelectionScreen.kt#nvadn7");
            TextKt.Text--4IGK_g(leading, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip($this$ChatShareTopBar_u24lambda_u2466.align(Modifier.Companion, Alignment.Companion.getCenterStart()), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(8)), accent, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, (($dirty2 >> 3) & 14) | 3072, 0, 131056);
            Function2<? super Composer, ? super Integer, Unit> function8 = function4;
            $composer2 = $composer4;
            TextKt.Text--4IGK_g(title, SizeKt.widthIn-VpY3zN4$default($this$ChatShareTopBar_u24lambda_u2466.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(220), 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface-0d7_KjU(), TextUnitKt.getSp(17), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer4, ($dirty2 & 14) | 199680, 3120, 120272);
            Modifier modifier$iv3 = $this$ChatShareTopBar_u24lambda_u2466.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(factory$iv$iv$iv);
            } else {
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 261367973, "C:ChatShareSelectionScreen.kt#nvadn7");
            function6 = function8;
            if (function6 != null) {
                $composer4.startReplaceGroup(1255358355);
                ComposerKt.sourceInformation($composer4, "359@17383L17");
                function6.invoke($composer4, Integer.valueOf(($dirty2 >> 15) & 14));
                $composer4.endReplaceGroup();
                $composer3 = $composer4;
            } else if (trailing2 != null) {
                $composer4.startReplaceGroup(261467482);
                ComposerKt.sourceInformation($composer4, "360@17437L358");
                $composer3 = $composer4;
                TextKt.Text--4IGK_g(trailing2, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), false, (String) null, (Role) null, (MutableInteractionSource) null, function5, 15, (Object) null), Dp.constructor-impl(10), Dp.constructor-impl(8)), accent, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 9) & 14) | 3072, 0, 131056);
                $composer3.endReplaceGroup();
            } else {
                $composer3 = $composer4;
                $composer3.startReplaceGroup(261825408);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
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
            final String str2 = trailing2;
            final Function0<Unit> function9 = function5;
            final Function2<? super Composer, ? super Integer, Unit> function10 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda16
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.ChatShareTopBar$lambda$66(title, leading, function0, str2, function9, function10, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ChatShareRow-uDo3WH8, reason: not valid java name */
    public static final void m102ChatShareRowuDo3WH8(final ChatShareCell cell, final ChatMessage message, final boolean selected, final long accent, final Function0<Unit> function0, final Function1<? super Boolean, Unit> function1, Composer $composer, final int $changed) {
        int i;
        long j;
        Composer $composer2;
        Function0 factory$iv$iv$iv;
        Composer $composer3 = $composer.startRestartGroup(654316139);
        ComposerKt.sourceInformation($composer3, "C(ChatShareRow)P(1,2,5,0:c#ui.graphics.Color,4)384@18079L34,385@18118L2290:ChatShareSelectionScreen.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(cell) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(message) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(selected) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(accent) ? 2048 : ChatShareImageStrips.STRIP;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 131072 : ChatSharePngWriter.CHUNK;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty2 = $dirty2;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(654316139, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareRow (ChatShareSelectionScreen.kt:383)");
            }
            $composer3.startReplaceGroup(-364425482);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
            }
            final MutableState menu$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            if (selected) {
                i = 0;
                j = Color.copy-wmQWz5c$default(accent, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                i = 0;
                j = Color.Companion.getTransparent-0d7_KjU();
            }
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(modifierFillMaxWidth$default, j, (Shape) null, 2, (Object) null);
            int $changed$iv = i;
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i3 = (($changed$iv >> 6) & 112) | 6;
            BoxScope $this$ChatShareRow_uDo3WH8_u24lambda_u2476 = BoxScopeInstance.INSTANCE;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, 2085805566, "C392@18432L70,414@19466L39,417@19620L15,410@19318L347,420@19720L16,420@19738L664,420@19674L728:ChatShareSelectionScreen.kt#nvadn7");
            ChatShareContentKt.ChatShareCellContent(cell, message, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 1, (Object) null), null, false, $composer3, ($dirty2 & 14) | 384 | ($dirty2 & 112), 24);
            $composer3.startReplaceGroup(-1456735400);
            ComposerKt.sourceInformation($composer3, "396@18697L449");
            if (selected) {
                Alignment center = Alignment.Companion.getCenter();
                Modifier modifier$iv$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default($this$ChatShareRow_uDo3WH8_u24lambda_u2476.align(Modifier.Companion, Alignment.Companion.getCenterStart()), Dp.constructor-impl(1), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl(13)), RoundedCornerShapeKt.getCircleShape()), accent, (Shape) null, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    $composer3.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i5 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1384822870, "C405@19029L103:ChatShareSelectionScreen.kt#nvadn7");
                IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), Color.Companion.getWhite-0d7_KjU(), $composer3, 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            Modifier modifierMatchParentSize = $this$ChatShareRow_uDo3WH8_u24lambda_u2476.matchParentSize(Modifier.Companion);
            $composer3.startReplaceGroup(-1456705446);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1456700542);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareRow_uDo3WH8$lambda$76$lambda$73$lambda$72(menu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer3.endReplaceGroup();
            BoxKt.Box(ClickableKt.combinedClickable-auXiCPI$default(modifierMatchParentSize, mutableInteractionSource, (Indication) null, false, (String) null, (Role) null, (String) null, (Function0) it$iv2, (Function0) null, false, function0, 444, (Object) null), $composer3, 0);
            boolean zChatShareRow_uDo3WH8$lambda$68 = ChatShareRow_uDo3WH8$lambda$68(menu$delegate);
            $composer3.startReplaceGroup(-1456697341);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda17
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt.ChatShareRow_uDo3WH8$lambda$76$lambda$75$lambda$74(menu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            $composer3.endReplaceGroup();
            MinisMenuKt.m166MinisMenuPrWQFw(zChatShareRow_uDo3WH8$lambda$68, (Function0) it$iv3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-155428705, true, new ChatShareSelectionScreenKt$ChatShareRow$1$5(function1, menu$delegate), $composer3, 54), $composer3, 48, 3072, 8188);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.ChatShareRow_uDo3WH8$lambda$77(cell, message, selected, accent, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ChatShareRow_uDo3WH8$lambda$68(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatShareRow_uDo3WH8$lambda$69(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareRow_uDo3WH8$lambda$76$lambda$73$lambda$72(MutableState $menu$delegate) {
        ChatShareRow_uDo3WH8$lambda$69($menu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareRow_uDo3WH8$lambda$76$lambda$75$lambda$74(MutableState $menu$delegate) {
        ChatShareRow_uDo3WH8$lambda$69($menu$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void ChatShareDragStrip(final List<ChatShareCell> list, final LazyListState listState, final Function0<? extends Set<String>> function0, final Function1<? super Set<String>, Unit> function1, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        int i2;
        Composer $composer2 = $composer.startRestartGroup(2005395990);
        ComposerKt.sourceInformation($composer2, "C(ChatShareDragStrip)P(!2,4,3)448@20942L7,450@21012L24,455@21173L2397,451@21041L2536:ChatShareSelectionScreen.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(listState) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : ChatShareImageStrips.STRIP;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i3 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2005395990, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareDragStrip (ChatShareSelectionScreen.kt:447)");
            }
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume;
            float edge = density.toPx-0680j_4(Dp.constructor-impl(60));
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(modifier3, DRAG_STRIP_WIDTH), 0.0f, 1, (Object) null);
            $composer2.startReplaceGroup(-1600710309);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 112) == 32) | $composer2.changedInstance(list) | (($dirty2 & 896) == 256) | (($dirty2 & 7168) == 2048) | $composer2.changedInstance(scope) | $composer2.changed(edge);
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                i2 = 0;
                value$iv = new ChatShareSelectionScreenKt$ChatShareDragStrip$1$1(list, function0, scope, listState, function1, edge);
                $composer2.updateRememberedValue(value$iv);
            } else {
                i2 = 0;
            }
            $composer2.endReplaceGroup();
            BoxKt.Box(SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxHeight$default, list, (PointerInputEventHandler) value$iv), $composer2, i2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda20
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.ChatShareDragStrip$lambda$80(list, listState, function0, function1, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ChatShareFloatingActions(final boolean hasSelection, final boolean hideTools, final boolean hideThinking, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Composer $composer2 = $composer.startRestartGroup(1935138327);
        ComposerKt.sourceInformation($composer2, "C(ChatShareFloatingActions)P(!1,2!1,5,7,6,4)530@24492L1738,530@24403L1827:ChatShareSelectionScreen.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(hasSelection) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(hideTools) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(hideThinking) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : ChatShareImageStrips.STRIP;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 131072 : ChatSharePngWriter.CHUNK;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 1048576 : 524288;
        }
        int i2 = i & 128;
        if (i2 != 0) {
            $dirty |= 12582912;
            modifier2 = modifier;
        } else if ((12582912 & $changed) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 8388608 : 4194304;
        } else {
            modifier2 = modifier;
        }
        if ((4793491 & $dirty) == 4793490 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1935138327, $dirty, -1, "com.openminis.app.ui.chat.share.ChatShareFloatingActions (ChatShareSelectionScreen.kt:529)");
            }
            Modifier modifier4 = modifier3;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), Dp.constructor-impl(46)), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(14989549, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt.ChatShareFloatingActions.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((BoxWithConstraintsScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
                    ComposerKt.sourceInformation($composer3, "C532@24576L21,532@24535L1689:ChatShareSelectionScreen.kt#nvadn7");
                    int $dirty2 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty2 |= $composer3.changed($this$BoxWithConstraints) ? 4 : 2;
                    }
                    if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(14989549, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareFloatingActions.<anonymous> (ChatShareSelectionScreen.kt:531)");
                        }
                        float fullWidth = $this$BoxWithConstraints.getMaxWidth-D9Ej5fM();
                        Modifier modifier$iv$iv = ScrollKt.horizontalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                        Function0<Unit> function4 = function0;
                        boolean z = hideTools;
                        Function0<Unit> function5 = function1;
                        boolean z2 = hideThinking;
                        Function0<Unit> function6 = function2;
                        boolean z3 = hasSelection;
                        final Function0<Unit> function7 = function3;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv3;
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv3;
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
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        int i4 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -389196940, "C533@24614L1600:ChatShareSelectionScreen.kt#nvadn7");
                        Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(6), Alignment.Companion.getCenterHorizontally());
                        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                        Modifier modifier$iv$iv2 = PaddingKt.padding-VpY3zN4(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, fullWidth, 0.0f, 2, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv2 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                        Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv4;
                            $composer3.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv4;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int $changed3 = ((432 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u241_u24lambda_u240 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1037833786, "C540@25107L48,540@25085L130,542@25275L97,541@25232L251,546@25543L106,545@25500L266,553@26047L153,549@25783L417:ChatShareSelectionScreen.kt#nvadn7");
                        ChatShareSelectionScreenKt.ChatShareFloatingChip(StringResources_androidKt.stringResource(R.string.chat_share_select_below, $composer3, 0), VerticalAlignBottomKt.getVerticalAlignBottom(Icons.Filled.INSTANCE), false, function4, $composer3, 0, 4);
                        ChatShareSelectionScreenKt.ChatShareFloatingChip(StringResources_androidKt.stringResource(z ? R.string.chat_share_show_tools : R.string.chat_share_hide_tools, $composer3, 0), VisibilityKt.getVisibility(Icons.Outlined.INSTANCE), z, function5, $composer3, 0, 0);
                        ChatShareSelectionScreenKt.ChatShareFloatingChip(StringResources_androidKt.stringResource(z2 ? R.string.chat_share_show_thinking : R.string.chat_share_hide_thinking, $composer3, 0), PsychologyKt.getPsychology(Icons.Outlined.INSTANCE), z2, function6, $composer3, 0, 0);
                        AnimatedVisibilityKt.AnimatedVisibility($this$invoke_u24lambda_u241_u24lambda_u240, z3, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.9f, 0L, 4, (Object) null)), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), 0.9f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(741211021, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareFloatingActions$1$1$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((AnimatedVisibilityScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer4, int $changed4) {
                                Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
                                ComposerKt.sourceInformation($composer4, "C554@26091L51,554@26069L113:ChatShareSelectionScreen.kt#nvadn7");
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(741211021, $changed4, -1, "com.openminis.app.ui.chat.share.ChatShareFloatingActions.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatShareSelectionScreen.kt:554)");
                                }
                                ChatShareSelectionScreenKt.ChatShareFloatingChip(StringResources_androidKt.stringResource(R.string.chat_share_clear_selection, $composer4, 0), CloseKt.getClose(Icons.Filled.INSTANCE), false, function7, $composer4, 0, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, ($changed3 & 14) | 1600512, 18);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.ChatShareFloatingActions$lambda$81(hasSelection, hideTools, hideThinking, function0, function1, function2, function3, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: chatShareFloatingSurface-0YGnOg8, reason: not valid java name */
    public static final Modifier m105chatShareFloatingSurface0YGnOg8(Modifier $this$chatShareFloatingSurface_u2d0YGnOg8, boolean dark, long surface, long onSurface) {
        Intrinsics.checkNotNullParameter($this$chatShareFloatingSurface_u2d0YGnOg8, "$this$chatShareFloatingSurface");
        return BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default($this$chatShareFloatingSurface_u2d0YGnOg8, Dp.constructor-impl(6), RoundedCornerShapeKt.getCircleShape(), false, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), dark ? 0.35f : 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), dark ? 0.35f : 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 4, (Object) null), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(surface, 0.86f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(onSurface, 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatShareFloatingChip(final String label, final ImageVector icon, boolean struck, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean struck2;
        Composer $composer2 = $composer.startRestartGroup(-1279864926);
        ComposerKt.sourceInformation($composer2, "C(ChatShareFloatingChip)P(1!1,3)580@27151L7,585@27380L11,585@27415L11,581@27163L700:ChatShareSelectionScreen.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(icon) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = struck;
        } else if (($changed & 384) == 0) {
            z = struck;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = struck;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : ChatShareImageStrips.STRIP;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            boolean struck3 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1279864926, $dirty, -1, "com.openminis.app.ui.chat.share.ChatShareFloatingChip (ChatShareSelectionScreen.kt:579)");
            }
            CompositionLocal this_$iv = ChatColorsKt.getLocalChatPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ChatPalette palette = (ChatPalette) objConsume;
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(m105chatShareFloatingSurface0YGnOg8(Modifier.Companion, palette.isDark(), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU()), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(9), Dp.constructor-impl(7));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i4 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1137998147, "C589@27593L11,589@27554L66,594@27769L11,590@27629L228:ChatShareSelectionScreen.kt#nvadn7");
            int $this$dp$iv = $dirty >> 3;
            m103StruckIconK6bRomo(icon, struck3, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), Dp.constructor-impl(14), $composer2, ($this$dp$iv & 14) | 3072 | (($dirty >> 3) & 112));
            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, ($dirty & 14) | 199680, 3456, 118738);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            struck2 = struck3;
        } else {
            $composer2.skipToGroupEnd();
            struck2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = struck2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.ChatShareFloatingChip$lambda$83(label, icon, z2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: StruckIcon-K6bRomo, reason: not valid java name */
    private static final void m103StruckIconK6bRomo(final ImageVector icon, final boolean struck, final long tint, final float size, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(412968310);
        ComposerKt.sourceInformation($composer2, "C(StruckIcon)P(!1,2,3:c#ui.graphics.Color,1:c#ui.unit.Dp)615@28441L986,608@28190L1244:ChatShareSelectionScreen.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(struck) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tint) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(size) ? 2048 : ChatShareImageStrips.STRIP;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(412968310, $dirty, -1, "com.openminis.app.ui.chat.share.StruckIcon (ChatShareSelectionScreen.kt:607)");
            }
            Modifier modifier = GraphicsLayerModifierKt.graphicsLayer-_6ThJ44$default(SizeKt.size-3ABfNKs(Modifier.Companion, size), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (Shape) null, false, (RenderEffect) null, 0L, 0L, CompositingStrategy.Companion.getOffscreen--NrFUSI(), 0, (ColorFilter) null, 458751, (Object) null);
            $composer2.startReplaceGroup(1875963680);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            boolean invalid$iv = (($dirty & 112) == 32) | (($dirty & 896) == 256);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj) {
                        return ChatShareSelectionScreenKt.StruckIcon_K6bRomo$lambda$86$lambda$85(struck, tint, (ContentDrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            IconKt.Icon-ww6aTOc(icon, (String) null, DrawModifierKt.drawWithContent(modifier, (Function1) it$iv), tint, $composer2, ($dirty & 14) | 48 | (($dirty << 3) & 7168), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.StruckIcon_K6bRomo$lambda$87(icon, struck, tint, size, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StruckIcon_K6bRomo$lambda$86$lambda$85(boolean $struck, long $tint, ContentDrawScope $this$drawWithContent) throws Throwable {
        DrawContext $this$withTransform_u24lambda_u246$iv$iv;
        Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
        $this$drawWithContent.drawContent();
        if (!$struck) {
            return Unit.INSTANCE;
        }
        long arg0$iv = $this$drawWithContent.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float w = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = $this$drawWithContent.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float h = Float.intBitsToFloat(bits$iv$iv$iv2);
        float gap = w * 0.3f;
        float line = w * 0.11f;
        float length = w * 1.25f;
        DrawScope $this$rotate_u2dRg1IO4c_u24default$iv = (DrawScope) $this$drawWithContent;
        long pivot$iv = $this$rotate_u2dRg1IO4c_u24default$iv.getCenter-F1C5BW0();
        DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$rotate_u2dRg1IO4c_u24default$iv.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
        try {
            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
            $this$rotate_Rg1IO4c_u24lambda_u240$iv.rotate-Uv8p0NA(-45.0f, pivot$iv);
            try {
                long j = Color.Companion.getBlack-0d7_KjU();
                float y$iv = (h - length) / 2.0f;
                long v1$iv$iv = Float.floatToRawIntBits((w - gap) / 2.0f);
                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                try {
                    long v1$iv$iv2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                    int $i$f$Size = Float.floatToRawIntBits(gap);
                    long v1$iv$iv3 = $i$f$Size;
                    try {
                        long v2$iv$iv2 = Float.floatToRawIntBits(length);
                        try {
                            long j2 = Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv2 & 4294967295L));
                            float x$iv = gap / 2.0f;
                            long v1$iv$iv4 = Float.floatToRawIntBits(x$iv);
                            long v2$iv$iv3 = Float.floatToRawIntBits(x$iv);
                            DrawScope.drawRoundRect-u-Aw5IA$default($this$rotate_u2dRg1IO4c_u24default$iv, j, v1$iv$iv2, j2, CornerRadius.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv3 & 4294967295L)), (DrawStyle) null, 0.0f, (ColorFilter) null, BlendMode.Companion.getClear-0nO6VwU(), 112, (Object) null);
                            float y$iv2 = (h - (length * 0.8f)) / 2.0f;
                            long v1$iv$iv5 = Float.floatToRawIntBits((w - line) / 2.0f);
                            long v2$iv$iv4 = Float.floatToRawIntBits(y$iv2);
                            long j3 = Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv4 & 4294967295L));
                            float height$iv = length * 0.8f;
                            long v1$iv$iv6 = Float.floatToRawIntBits(line);
                            long v2$iv$iv5 = Float.floatToRawIntBits(height$iv);
                            long j4 = Size.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv5 & 4294967295L));
                            float x$iv2 = line / 2.0f;
                            long v1$iv$iv7 = Float.floatToRawIntBits(x$iv2);
                            long v2$iv$iv6 = Float.floatToRawIntBits(x$iv2);
                            DrawScope.drawRoundRect-u-Aw5IA$default($this$rotate_u2dRg1IO4c_u24default$iv, $tint, j3, j4, CornerRadius.constructor-impl((v1$iv$iv7 << 32) | (v2$iv$iv6 & 4294967295L)), (DrawStyle) null, 0.0f, (ColorFilter) null, 0, 240, (Object) null);
                            $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
                }
            } catch (Throwable th4) {
                th = th4;
                $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
            }
        } catch (Throwable th5) {
            th = th5;
            $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform_u24lambda_u246$iv$iv2;
        }
    }

    public static final void ChatShareDialogSystemBars(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1889425102);
        ComposerKt.sourceInformation($composer2, "C(ChatShareDialogSystemBars)663@30492L7,664@30561L7,665@30630L299,665@30598L331:ChatShareSelectionScreen.kt#nvadn7");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1889425102, $changed, -1, "com.openminis.app.ui.chat.share.ChatShareDialogSystemBars (ChatShareSelectionScreen.kt:662)");
            }
            CompositionLocal this_$iv = ChatColorsKt.getLocalChatPalette();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final boolean appDark = ((ChatPalette) objConsume).isDark();
            CompositionLocal this_$iv2 = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume2;
            Boolean boolValueOf = Boolean.valueOf(appDark);
            $composer2.startReplaceGroup(-1363506232);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(view) | $composer2.changed(appDark);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj) {
                        return ChatShareSelectionScreenKt.ChatShareDialogSystemBars$lambda$92$lambda$91(view, appDark, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(view, boolValueOf, (Function1) it$iv, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj, Object obj2) {
                    return ChatShareSelectionScreenKt.ChatShareDialogSystemBars$lambda$93($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ChatShareDialogSystemBars$lambda$92$lambda$91(View $view, boolean $appDark, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        Window w = chatShareDialogWindow($view);
        if (w != null) {
            WindowInsetsControllerCompat $this$ChatShareDialogSystemBars_u24lambda_u2492_u24lambda_u2491_u24lambda_u2489_u24lambda_u2488 = new WindowInsetsControllerCompat(w, w.getDecorView());
            $this$ChatShareDialogSystemBars_u24lambda_u2492_u24lambda_u2491_u24lambda_u2489_u24lambda_u2488.setAppearanceLightStatusBars(!$appDark);
            $this$ChatShareDialogSystemBars_u24lambda_u2492_u24lambda_u2491_u24lambda_u2489_u24lambda_u2488.setAppearanceLightNavigationBars(!$appDark);
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareDialogSystemBars$lambda$92$lambda$91$$inlined$onDispose$1
            public void dispose() {
            }
        };
    }

    private static final Window chatShareDialogWindow(View view) {
        for (ViewParent p = view.getParent(); p != null; p = p.getParent()) {
            if (p instanceof DialogWindowProvider) {
                return ((DialogWindowProvider) p).getWindow();
            }
        }
        return null;
    }
}
