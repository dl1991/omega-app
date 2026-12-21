package com.openminis.app.ui.chat;

import android.content.Context;
import android.view.ViewConfiguration;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aD\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u001ad\u0010\u000f\u001a\u00020\u000e*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001c\u0010\u001e\u001a\u00020\f*\u00020\u00102\u0006\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0004\b!\u0010\"\u001a(\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002\u001aL\u0010*\u001a\u00020\f*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010+\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\t\u001a\u00020\nH\u0082@¢\u0006\u0004\b-\u0010.\u001a7\u0010/\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u00101\u001a'\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00142\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0004\b4\u00105\u001a'\u0010:\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010;\u001a7\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0003¢\u0006\u0004\b?\u0010@\u001a3\u0010A\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010B\u001a\u0004\u0018\u00010C2\u0010\b\u0002\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0\u0007H\u0007¢\u0006\u0002\u0010F\u001a.\u0010H\u001a\u00020)2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00170J2\u0006\u0010K\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\u00172\u0006\u0010M\u001a\u00020)H\u0000\u001a\r\u0010N\u001a\u00020\fH\u0003¢\u0006\u0002\u0010O\u001a-\u0010P\u001a\u00020\f2\u0006\u0010Q\u001a\u00020R2\b\b\u0002\u0010S\u001a\u00020\u00012\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H\u0003¢\u0006\u0002\u0010U\"\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0017X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0004\n\u0002\u00108\"\u0010\u00109\u001a\u000207X\u0082\u0004¢\u0006\u0004\n\u0002\u00108\"\u000e\u0010G\u001a\u00020)X\u0080T¢\u0006\u0002\n\u0000¨\u0006V²\u0006\f\u0010W\u001a\u0004\u0018\u00010XX\u008a\u0084\u0002²\u0006\n\u0010Y\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\f\u0010W\u001a\u0004\u0018\u00010XX\u008a\u0084\u0002²\u0006\n\u0010Z\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\\\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010]\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\f\u0010^\u001a\u0004\u0018\u00010RX\u008a\u008e\u0002"}, d2 = {"minisTextKitSelectionGesture", "Landroidx/compose/ui/Modifier;", "controller", "Lcom/openminis/app/ui/chat/SelectionController;", "listState", "Landroidx/compose/foundation/lazy/LazyListState;", "rootCoordinates", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "reverseLayout", "", "onLongPressEngaged", "", "MOUSE_NO_CLICK", "Lcom/openminis/app/ui/chat/MouseGestureOutcome;", "handleMouseGesture", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "down", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "downLocal", "Landroidx/compose/ui/geometry/Offset;", "downWindowPoint", "touchSlopPx", "", "doubleTapTimeoutMs", "", "lastClickUptimeMs", "lastClickPoint", "handleMouseGesture-zivDsmU", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lcom/openminis/app/ui/chat/SelectionController;Landroidx/compose/ui/input/pointer/PointerInputChange;JJLkotlin/jvm/functions/Function0;FJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeUntilRelease", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "consumeUntilRelease-rnUCldI", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "HANDLE_TOUCH_SLOP_PX", "EDGE_AUTO_SCROLL_ZONE_PX", "EDGE_AUTO_SCROLL_MAX_PX", "edgeAutoScrollNudge", "localY", "viewportH", "", "handleDragLoop", "grabbed", "Lcom/openminis/app/ui/chat/SelectionController$Handle;", "handleDragLoop-i0c3YgQ", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lcom/openminis/app/ui/chat/SelectionController;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function0;Lcom/openminis/app/ui/chat/SelectionController$Handle;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SelectionDragTracker", "listRootCoordinates", "(Lcom/openminis/app/ui/chat/SelectionController;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "localToWindow", ImagesContract.LOCAL, "localToWindow-3MmeM6k", "(JLkotlin/jvm/functions/Function0;)J", "HANDLE_HIT_SIZE_DP", "Landroidx/compose/ui/unit/Dp;", "F", "HANDLE_DOT_SIZE_DP", "MinisSelectionHandlesHost", "(Lcom/openminis/app/ui/chat/SelectionController;Landroidx/compose/foundation/lazy/LazyListState;ZLandroidx/compose/runtime/Composer;II)V", "SelectionHandleDot", "anchorWindow", "isStart", "SelectionHandleDot-7362WCg", "(JZLcom/openminis/app/ui/chat/SelectionController;Landroidx/compose/foundation/lazy/LazyListState;ZLandroidx/compose/runtime/Composer;I)V", "MinisSelectionToolbarHost", "actions", "Lcom/openminis/app/ui/chat/SelectionToolbarActions;", "contentViewportBounds", "Landroidx/compose/ui/geometry/Rect;", "(Lcom/openminis/app/ui/chat/SelectionController;Lcom/openminis/app/ui/chat/SelectionToolbarActions;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MAX_INLINE_SELECTION_ACTIONS", "inlineSelectionActionCount", "widths", "", "overflowWidth", "maxWidth", "cap", "MinisToolbarDivider", "(Landroidx/compose/runtime/Composer;I)V", "MinisToolbarButton", "label", "", "modifier", "onClick", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "sel", "Lcom/openminis/app/ui/chat/TextSelection;", "boxWindowOrigin", "childOpen", "childAnchor", "overflowOpen", "overflowAnchor", "expandedParent"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MinisTextKitGestureKt {
    private static final float EDGE_AUTO_SCROLL_MAX_PX = 14.0f;
    private static final float EDGE_AUTO_SCROLL_ZONE_PX = 80.0f;
    private static final float HANDLE_TOUCH_SLOP_PX = 96.0f;
    public static final int MAX_INLINE_SELECTION_ACTIONS = 4;
    private static final MouseGestureOutcome MOUSE_NO_CLICK = new MouseGestureOutcome(0, Offset.INSTANCE.m4975getZeroF1C5BW0(), null);
    private static final float HANDLE_HIT_SIZE_DP = Dp.m7946constructorimpl(56);
    private static final float HANDLE_DOT_SIZE_DP = Dp.m7946constructorimpl(14);

    /* JADX INFO: compiled from: MinisTextKitGesture.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelectionController.Handle.values().length];
            try {
                iArr[SelectionController.Handle.Start.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SelectionController.Handle.End.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSelectionHandlesHost$lambda$14(SelectionController selectionController, LazyListState lazyListState, boolean z, int i, int i2, Composer composer, int i3) {
        MinisSelectionHandlesHost(selectionController, lazyListState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSelectionHandlesHost$lambda$8(SelectionController selectionController, LazyListState lazyListState, boolean z, int i, int i2, Composer composer, int i3) {
        MinisSelectionHandlesHost(selectionController, lazyListState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSelectionHandlesHost$lambda$9(SelectionController selectionController, LazyListState lazyListState, boolean z, int i, int i2, Composer composer, int i3) {
        MinisSelectionHandlesHost(selectionController, lazyListState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSelectionToolbarHost$lambda$24(SelectionController selectionController, SelectionToolbarActions selectionToolbarActions, Function0 function0, int i, int i2, Composer composer, int i3) {
        MinisSelectionToolbarHost(selectionController, selectionToolbarActions, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSelectionToolbarHost$lambda$30(SelectionController selectionController, SelectionToolbarActions selectionToolbarActions, Function0 function0, int i, int i2, Composer composer, int i3) {
        MinisSelectionToolbarHost(selectionController, selectionToolbarActions, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisSelectionToolbarHost$lambda$35(SelectionController selectionController, SelectionToolbarActions selectionToolbarActions, Function0 function0, int i, int i2, Composer composer, int i3) {
        MinisSelectionToolbarHost(selectionController, selectionToolbarActions, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisToolbarButton$lambda$37(String str, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        MinisToolbarButton(str, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisToolbarDivider$lambda$36(int i, Composer composer, int i2) {
        MinisToolbarDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectionDragTracker$lambda$6(SelectionController selectionController, LazyListState lazyListState, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        SelectionDragTracker(selectionController, lazyListState, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectionHandleDot_7362WCg$lambda$21(long j, boolean z, SelectionController selectionController, LazyListState lazyListState, boolean z2, int i, Composer composer, int i2) {
        m10736SelectionHandleDot7362WCg(j, z, selectionController, lazyListState, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Modifier minisTextKitSelectionGesture$default(Modifier modifier, SelectionController selectionController, LazyListState lazyListState, Function0 function0, boolean z, Function0 function1, int i, Object obj) {
        boolean z2;
        Function0 function2;
        if ((i & 8) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        if ((i & 16) == 0) {
            function2 = function1;
        } else {
            function2 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return minisTextKitSelectionGesture(modifier, selectionController, lazyListState, function0, z2, function2);
    }

    public static final Modifier minisTextKitSelectionGesture(Modifier $this$minisTextKitSelectionGesture, final SelectionController controller, final LazyListState listState, final Function0<? extends LayoutCoordinates> rootCoordinates, final boolean reverseLayout, final Function0<Unit> onLongPressEngaged) {
        Intrinsics.checkNotNullParameter($this$minisTextKitSelectionGesture, "<this>");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(rootCoordinates, "rootCoordinates");
        Intrinsics.checkNotNullParameter(onLongPressEngaged, "onLongPressEngaged");
        return ComposedModifierKt.composed$default($this$minisTextKitSelectionGesture, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt.minisTextKitSelectionGesture.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
                return invoke(modifier, composer, num.intValue());
            }

            public final Modifier invoke(Modifier composed, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                $composer.startReplaceGroup(1896762295);
                ComposerKt.sourceInformation($composer, "C116@5894L7,117@5957L6900:MinisTextKitGesture.kt#6dln9g");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1896762295, $changed, -1, "com.openminis.app.ui.chat.minisTextKitSelectionGesture.<anonymous> (MinisTextKitGesture.kt:116)");
                }
                ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(localHapticFeedback);
                ComposerKt.sourceInformationMarkerEnd($composer);
                final HapticFeedback hapticFeedback = (HapticFeedback) objConsume;
                Object[] objArr = {controller, listState, Boolean.valueOf(reverseLayout)};
                $composer.startReplaceGroup(-1306810545);
                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                boolean invalid$iv = $composer.changed(rootCoordinates) | $composer.changedInstance(controller) | $composer.changedInstance(hapticFeedback) | $composer.changed(onLongPressEngaged);
                final Function0<LayoutCoordinates> function0 = rootCoordinates;
                final SelectionController selectionController = controller;
                final Function0<Unit> function1 = onLongPressEngaged;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$minisTextKitSelectionGesture$2$1$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
                            long longPressTimeoutMs = ViewConfiguration.getLongPressTimeout();
                            float touchSlopPx = $this$pointerInput.getViewConfiguration().getTouchSlop();
                            long doubleTapTimeoutMs = ViewConfiguration.getDoubleTapTimeout();
                            Ref.LongRef lastMouseClickUptimeMs = new Ref.LongRef();
                            Ref.LongRef lastMouseClickPoint = new Ref.LongRef();
                            lastMouseClickPoint.element = Offset.INSTANCE.m4975getZeroF1C5BW0();
                            Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$pointerInput, new AnonymousClass1(function0, selectionController, touchSlopPx, doubleTapTimeoutMs, lastMouseClickUptimeMs, lastMouseClickPoint, longPressTimeoutMs, hapticFeedback, function1, null), continuation);
                            return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisTextKitGestureKt$minisTextKitSelectionGesture$2$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: MinisTextKitGesture.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.openminis.app.ui.chat.MinisTextKitGestureKt$minisTextKitSelectionGesture$2$1$1$1", f = "MinisTextKitGesture.kt", i = {0, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {127, 133, 161, 219}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "lastWindowPoint", "downLocal", "$this$awaitEachGesture", "down", "lastWindowPoint", "downLocal", "dragStarted"}, s = {"L$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "I$0"})
                        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ SelectionController $controller;
                            final /* synthetic */ long $doubleTapTimeoutMs;
                            final /* synthetic */ HapticFeedback $hapticFeedback;
                            final /* synthetic */ Ref.LongRef $lastMouseClickPoint;
                            final /* synthetic */ Ref.LongRef $lastMouseClickUptimeMs;
                            final /* synthetic */ long $longPressTimeoutMs;
                            final /* synthetic */ Function0<Unit> $onLongPressEngaged;
                            final /* synthetic */ Function0<LayoutCoordinates> $rootCoordinates;
                            final /* synthetic */ float $touchSlopPx;
                            int I$0;
                            long J$0;
                            private /* synthetic */ Object L$0;
                            Object L$1;
                            Object L$2;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(Function0<? extends LayoutCoordinates> function0, SelectionController selectionController, float f, long j, Ref.LongRef longRef, Ref.LongRef longRef2, long j2, HapticFeedback hapticFeedback, Function0<Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$rootCoordinates = function0;
                                this.$controller = selectionController;
                                this.$touchSlopPx = f;
                                this.$doubleTapTimeoutMs = j;
                                this.$lastMouseClickUptimeMs = longRef;
                                this.$lastMouseClickPoint = longRef2;
                                this.$longPressTimeoutMs = j2;
                                this.$hapticFeedback = hapticFeedback;
                                this.$onLongPressEngaged = function1;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$rootCoordinates, this.$controller, this.$touchSlopPx, this.$doubleTapTimeoutMs, this.$lastMouseClickUptimeMs, this.$lastMouseClickPoint, this.$longPressTimeoutMs, this.$hapticFeedback, this.$onLongPressEngaged, continuation);
                                anonymousClass1.L$0 = obj;
                                return anonymousClass1;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Code duplicated, block: B:47:0x01ab A[Catch: all -> 0x024f, TRY_LEAVE, TryCatch #3 {all -> 0x024f, blocks: (B:44:0x0197, B:45:0x01a5, B:47:0x01ab), top: B:84:0x0197 }] */
                            /* JADX WARN: Code duplicated, block: B:52:0x01c7 A[LOOP:0: B:45:0x01a5->B:52:0x01c7, LOOP_END] */
                            /* JADX WARN: Code duplicated, block: B:86:0x01c6 A[SYNTHETIC] */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x018c -> B:84:0x0197). Please report as a decompilation issue!!! */
                            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final java.lang.Object invokeSuspend(java.lang.Object r25) {
                                /*
                                    Method dump skipped, instruction units count: 622
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt$minisTextKitSelectionGesture$2$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                            }
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(composed, objArr, (PointerInputEventHandler) it$iv);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return modifierPointerInput;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:57:0x0155  */
    /* JADX WARN: Code duplicated, block: B:60:0x0176 A[LOOP:0: B:55:0x014d->B:60:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:90:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0138 -> B:54:0x013f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: handleMouseGesture-zivDsmU, reason: not valid java name */
    public static final java.lang.Object m10743handleMouseGesturezivDsmU(androidx.compose.ui.input.pointer.AwaitPointerEventScope r23, com.openminis.app.ui.chat.SelectionController r24, androidx.compose.ui.input.pointer.PointerInputChange r25, long r26, long r28, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r30, float r31, long r32, long r34, long r36, kotlin.coroutines.Continuation<? super com.openminis.app.ui.chat.MouseGestureOutcome> r38) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt.m10743handleMouseGesturezivDsmU(androidx.compose.ui.input.pointer.AwaitPointerEventScope, com.openminis.app.ui.chat.SelectionController, androidx.compose.ui.input.pointer.PointerInputChange, long, long, kotlin.jvm.functions.Function0, float, long, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:18:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: consumeUntilRelease-rnUCldI, reason: not valid java name */
    public static final java.lang.Object m10741consumeUntilReleasernUCldI(androidx.compose.ui.input.pointer.AwaitPointerEventScope r12, long r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            boolean r0 = r15 instanceof com.openminis.app.ui.chat.MinisTextKitGestureKt$consumeUntilRelease$1
            if (r0 == 0) goto L14
            r0 = r15
            com.openminis.app.ui.chat.MinisTextKitGestureKt$consumeUntilRelease$1 r0 = (com.openminis.app.ui.chat.MinisTextKitGestureKt$consumeUntilRelease$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.openminis.app.ui.chat.MinisTextKitGestureKt$consumeUntilRelease$1 r0 = new com.openminis.app.ui.chat.MinisTextKitGestureKt$consumeUntilRelease$1
            r0.<init>(r15)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L38;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L2c:
            long r12 = r0.J$0
            java.lang.Object r14 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r14 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r14
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r2
            r2 = r1
            goto L53
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            r10 = r13
            r14 = r12
            r12 = r10
        L3e:
            androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r0.L$0 = r14
            r0.J$0 = r12
            r4 = 1
            r0.label = r4
            java.lang.Object r3 = r14.awaitPointerEvent(r3, r0)
            if (r3 != r2) goto L4f
            return r2
        L4f:
            r10 = r2
            r2 = r1
            r1 = r3
            r3 = r10
        L53:
            androidx.compose.ui.input.pointer.PointerEvent r1 = (androidx.compose.ui.input.pointer.PointerEvent) r1
            java.util.List r4 = r1.getChanges()
            r1 = r4
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r4 = 0
            java.util.Iterator r5 = r1.iterator()
        L61:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L7a
            java.lang.Object r1 = r5.next()
            r6 = r1
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            r7 = 0
            long r8 = r6.getId()
            boolean r6 = androidx.compose.ui.input.pointer.PointerId.m6475equalsimpl0(r8, r12)
            if (r6 == 0) goto L61
            goto L7b
        L7a:
            r1 = 0
        L7b:
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.ui.input.pointer.PointerInputChange) r1
            if (r1 != 0) goto L82
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L82:
            r1.consume()
            boolean r4 = r1.getPressed()
            if (r4 != 0) goto L8e
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L8e:
            r1 = r2
            r2 = r3
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt.m10741consumeUntilReleasernUCldI(androidx.compose.ui.input.pointer.AwaitPointerEventScope, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void edgeAutoScrollNudge(float localY, int viewportH, LazyListState listState, boolean reverseLayout) {
        float rawMagnitude;
        if (localY < 80.0f) {
            rawMagnitude = (-((80.0f - localY) / 80.0f)) * EDGE_AUTO_SCROLL_MAX_PX;
        } else {
            rawMagnitude = localY > ((float) viewportH) - 80.0f ? ((localY - (viewportH - 80.0f)) / 80.0f) * EDGE_AUTO_SCROLL_MAX_PX : 0.0f;
        }
        if (rawMagnitude == 0.0f) {
            return;
        }
        float signed = reverseLayout ? -rawMagnitude : rawMagnitude;
        listState.dispatchRawDelta(signed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0097 A[Catch: all -> 0x00f6, TryCatch #0 {all -> 0x00f6, blocks: (B:23:0x0083, B:24:0x0091, B:26:0x0097, B:31:0x00b2, B:33:0x00b6, B:36:0x00c1, B:38:0x00c7, B:41:0x00d2), top: B:48:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac A[LOOP:0: B:24:0x0091->B:29:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0079 -> B:48:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: handleDragLoop-i0c3YgQ, reason: not valid java name */
    public static final java.lang.Object m10742handleDragLoopi0c3YgQ(androidx.compose.ui.input.pointer.AwaitPointerEventScope r18, com.openminis.app.ui.chat.SelectionController r19, androidx.compose.foundation.lazy.LazyListState r20, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r21, com.openminis.app.ui.chat.SelectionController.Handle r22, long r23, boolean r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt.m10742handleDragLoopi0c3YgQ(androidx.compose.ui.input.pointer.AwaitPointerEventScope, com.openminis.app.ui.chat.SelectionController, androidx.compose.foundation.lazy.LazyListState, kotlin.jvm.functions.Function0, com.openminis.app.ui.chat.SelectionController$Handle, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void SelectionDragTracker(final SelectionController controller, final LazyListState listState, final Function0<? extends LayoutCoordinates> listRootCoordinates, boolean reverseLayout, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean reverseLayout2;
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(listRootCoordinates, "listRootCoordinates");
        Composer $composer2 = $composer.startRestartGroup(-1427254923);
        ComposerKt.sourceInformation($composer2, "C(SelectionDragTracker)P(!1,2)539@26239L492,539@26186L545,553@26926L1085,553@26873L1138:MinisTextKitGesture.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(controller) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(listState) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(listRootCoordinates) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            z = reverseLayout;
        } else if (($changed & 3072) == 0) {
            z = reverseLayout;
            $dirty |= $composer2.changed(z) ? 2048 : 1024;
        } else {
            z = reverseLayout;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            reverseLayout2 = z;
        } else {
            reverseLayout2 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1427254923, $dirty2, -1, "com.openminis.app.ui.chat.SelectionDragTracker (MinisTextKitGesture.kt:514)");
            }
            Boolean boolValueOf = Boolean.valueOf(reverseLayout2);
            $composer2.startReplaceGroup(-1761996202);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(controller);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new MinisTextKitGestureKt$SelectionDragTracker$1$1(controller, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(controller, listState, boolValueOf, (Function2) it$iv, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 >> 3) & 896));
            Boolean boolValueOf2 = Boolean.valueOf(reverseLayout2);
            $composer2.startReplaceGroup(-1761973625);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(controller) | (($dirty2 & 896) == 256) | (($dirty2 & 112) == 32) | (($dirty2 & 7168) == 2048);
            Object value$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new MinisTextKitGestureKt$SelectionDragTracker$2$1(controller, listRootCoordinates, listState, reverseLayout2, null);
                $composer2.updateRememberedValue(value$iv2);
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(controller, listState, boolValueOf2, (Function2) value$iv2, $composer2, ($dirty2 & 14) | ($dirty2 & 112) | (($dirty2 >> 3) & 896));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = reverseLayout2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisTextKitGestureKt.SelectionDragTracker$lambda$6(controller, listState, listRootCoordinates, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: localToWindow-3MmeM6k, reason: not valid java name */
    public static final long m10744localToWindow3MmeM6k(long local, Function0<? extends LayoutCoordinates> function0) {
        LayoutCoordinates coords = function0.invoke();
        if (coords == null || !coords.isAttached()) {
            return local;
        }
        long origin = LayoutCoordinatesKt.positionInWindow(coords);
        int bits$iv$iv$iv = (int) (local >> 32);
        int bits$iv$iv$iv2 = (int) (origin >> 32);
        float x$iv = Float.intBitsToFloat(bits$iv$iv$iv) + Float.intBitsToFloat(bits$iv$iv$iv2);
        int bits$iv$iv$iv3 = (int) (local & 4294967295L);
        int bits$iv$iv$iv4 = (int) (origin & 4294967295L);
        float y$iv = Float.intBitsToFloat(bits$iv$iv$iv3) + Float.intBitsToFloat(bits$iv$iv$iv4);
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        return Offset.m4951constructorimpl((v1$iv$iv << 32) | (4294967295L & v2$iv$iv));
    }

    public static final void MinisSelectionHandlesHost(final SelectionController controller, final LazyListState listState, boolean reverseLayout, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean reverseLayout2;
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Composer $composer2 = $composer.startRestartGroup(-1394305422);
        ComposerKt.sourceInformation($composer2, "C(MinisSelectionHandlesHost)620@29841L55,621@29928L148,621@29901L175,639@30927L67,640@31015L67,667@32251L211:MinisTextKitGesture.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(controller) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(listState) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = reverseLayout;
        } else if (($changed & 384) == 0) {
            z = reverseLayout;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = reverseLayout;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            reverseLayout2 = z;
        } else {
            reverseLayout2 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1394305422, $dirty2, -1, "com.openminis.app.ui.chat.MinisSelectionHandlesHost (MinisTextKitGesture.kt:610)");
            }
            if (MinisSelectionHandlesHost$lambda$7(controller.getSelection()) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final boolean z2 = reverseLayout2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MinisTextKitGestureKt.MinisSelectionHandlesHost$lambda$8(controller, listState, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (controller.getSelectionFromMouse().getValue().booleanValue()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final boolean z3 = reverseLayout2;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MinisTextKitGestureKt.MinisSelectionHandlesHost$lambda$9(controller, listState, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-2085722104);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState tick = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-2085719227);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new MinisTextKitGestureKt$MinisSelectionHandlesHost$3$1(tick, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(controller, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer2, $dirty2 & 14);
            ((Number) tick.getValue()).intValue();
            boolean dragging = controller.getDragIntent().getValue() != null;
            $composer2.startReplaceGroup(-2085687340);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            MutableState frozenStart = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-2085684524);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            MutableState frozenEnd = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            Offset liveStart = controller.m10809handleAnchorx9fifI(SelectionController.Handle.Start);
            Offset liveEnd = controller.m10809handleAnchorx9fifI(SelectionController.Handle.End);
            if (dragging) {
                if (frozenStart.getValue() == null && liveStart != null) {
                    frozenStart.setValue(liveStart);
                }
                if (frozenEnd.getValue() == null && liveEnd != null) {
                    frozenEnd.setValue(liveEnd);
                }
            } else {
                frozenStart.setValue(null);
                frozenEnd.setValue(null);
            }
            Offset offset = (Offset) frozenStart.getValue();
            if (offset == null) {
                offset = liveStart;
            }
            Offset startAnchor = offset;
            Offset offset2 = (Offset) frozenEnd.getValue();
            if (offset2 == null) {
                offset2 = liveEnd;
            }
            Offset endAnchor = offset2;
            $composer2.startReplaceGroup(-2085654098);
            ComposerKt.sourceInformation($composer2, "658@31995L212");
            if (startAnchor != null) {
                m10736SelectionHandleDot7362WCg(startAnchor.m4969unboximpl(), true, controller, listState, reverseLayout2, $composer2, (($dirty2 << 6) & 896) | 48 | (($dirty2 << 6) & 7168) | (($dirty2 << 6) & 57344));
            }
            $composer2.endReplaceGroup();
            if (endAnchor != null) {
                m10736SelectionHandleDot7362WCg(endAnchor.m4969unboximpl(), false, controller, listState, reverseLayout2, $composer2, (($dirty2 << 6) & 896) | 48 | (($dirty2 << 6) & 7168) | (($dirty2 << 6) & 57344));
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            final boolean z4 = reverseLayout2;
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisTextKitGestureKt.MinisSelectionHandlesHost$lambda$14(controller, listState, z4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TextSelection MinisSelectionHandlesHost$lambda$7(MutableState<TextSelection> mutableState) {
        MutableState<TextSelection> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: SelectionHandleDot-7362WCg, reason: not valid java name */
    private static final void m10736SelectionHandleDot7362WCg(final long anchorWindow, final boolean isStart, final SelectionController controller, final LazyListState listState, final boolean reverseLayout, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-635794665);
        ComposerKt.sourceInformation($composer2, "C(SelectionHandleDot)P(0:c#ui.geometry.Offset,2)685@32693L11,686@32773L7,689@32926L147,697@33453L65,701@33660L5914,698@33523L6051:MinisTextKitGesture.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(anchorWindow) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isStart) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(controller) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-635794665, $dirty2, -1, "com.openminis.app.ui.chat.SelectionHandleDot (MinisTextKitGesture.kt:684)");
            }
            long color = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume;
            float arg0$iv = HANDLE_DOT_SIZE_DP;
            float dotPx = density.mo422toPx0680j_4(Dp.m7946constructorimpl(arg0$iv / 2));
            float hitPx = density.mo422toPx0680j_4(HANDLE_HIT_SIZE_DP);
            int bits$iv$iv$iv = (int) (anchorWindow >> 32);
            float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
            int bits$iv$iv$iv2 = (int) (4294967295L & anchorWindow);
            float fIntBitsToFloat2 = Float.intBitsToFloat(bits$iv$iv$iv2);
            $composer2.startReplaceGroup(1575207354);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(fIntBitsToFloat) | $composer2.changed(fIntBitsToFloat2) | (($dirty2 & 112) == 32) | $composer2.changed(hitPx);
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new HandlePositionProvider(anchorWindow, isStart, hitPx, null);
                $composer2.updateRememberedValue(value$iv);
            }
            HandlePositionProvider provider = (HandlePositionProvider) value$iv;
            $composer2.endReplaceGroup();
            SelectionController.Handle handleKind = isStart ? SelectionController.Handle.Start : SelectionController.Handle.End;
            $composer2.startReplaceGroup(1575224136);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m4948boximpl(Offset.INSTANCE.m4975getZeroF1C5BW0()), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer2.endReplaceGroup();
            AndroidPopup_androidKt.Popup(provider, null, new PopupProperties(false, false, false, false, 6, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-331516743, true, new MinisTextKitGestureKt$SelectionHandleDot$1(controller, handleKind, anchorWindow, color, dotPx), $composer2, 54), $composer2, 3456, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MinisTextKitGestureKt.SelectionHandleDot_7362WCg$lambda$21(anchorWindow, isStart, controller, listState, reverseLayout, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long SelectionHandleDot_7362WCg$lambda$19(MutableState<Offset> mutableState) {
        MutableState<Offset> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().m4969unboximpl();
    }

    public static final void MinisSelectionToolbarHost(final SelectionController controller, SelectionToolbarActions actions, Function0<Rect> function0, Composer $composer, final int $changed, final int i) {
        SelectionToolbarActions selectionToolbarActions;
        Function0<Rect> function1;
        SelectionToolbarActions actions2;
        Function0<Rect> function2;
        int $dirty;
        String str;
        Rect rectDraggedHandleLineRect;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(controller, "controller");
        Composer $composer2 = $composer.startRestartGroup(594790915);
        ComposerKt.sourceInformation($composer2, "C(MinisSelectionToolbarHost)P(2)910@44849L8,927@45782L55,928@45869L148,928@45842L175,947@46835L87,948@46954L166,948@46927L193,956@47386L216,956@47359L243,984@48828L363,1005@49874L406,1015@50323L7,1016@50398L7,1017@50466L7,1020@50562L40,1026@50772L34277,1018@50478L34571:MinisTextKitGesture.kt#6dln9g");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(controller) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty2 |= 48;
            selectionToolbarActions = actions;
        } else if (($changed & 48) == 0) {
            selectionToolbarActions = actions;
            $dirty2 |= $composer2.changed(selectionToolbarActions) ? 32 : 16;
        } else {
            selectionToolbarActions = actions;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty2 |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty2 |= $composer2.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            actions2 = selectionToolbarActions;
            function2 = function1;
        } else {
            actions2 = i2 != 0 ? null : selectionToolbarActions;
            if (i3 != 0) {
                $composer2.startReplaceGroup(-1247146999);
                ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = (Function0) new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public final Void invoke() {
                            return null;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                function2 = (Function0) it$iv;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(594790915, $dirty3, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost (MinisTextKitGesture.kt:911)");
            }
            if (MinisSelectionToolbarHost$lambda$23(controller.getSelection()) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final SelectionToolbarActions selectionToolbarActions2 = actions2;
                    final Function0<Rect> function3 = function2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MinisTextKitGestureKt.MinisSelectionToolbarHost$lambda$24(controller, selectionToolbarActions2, function3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-1247117096);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState tick = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1247114219);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new MinisTextKitGestureKt$MinisSelectionToolbarHost$3$1(tick, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(controller, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer2, $dirty3 & 14);
            ((Number) tick.getValue()).intValue();
            SelectionController.DragIntent value = controller.getDragIntent().getValue();
            SelectionController.Handle activeDragHandle = value != null ? value.getHandle() : null;
            $composer2.startReplaceGroup(-1247083368);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState lastDraggedHandle = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1247079481);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(controller);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1(controller, lastDraggedHandle, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(controller, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer2, $dirty3 & 14);
            $composer2.startReplaceGroup(-1247065607);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisTextKitGesture.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(controller);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new MinisTextKitGestureKt$MinisSelectionToolbarHost$5$1(controller, lastDraggedHandle, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(controller, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv6, $composer2, $dirty3 & 14);
            SelectionController.Handle anchorHandle = activeDragHandle == null ? (SelectionController.Handle) lastDraggedHandle.getValue() : activeDragHandle;
            Offset menuPoint = controller.getContextMenuRequest().getValue();
            if (menuPoint != null) {
                long arg0$iv = menuPoint.m4969unboximpl();
                $dirty = $dirty3;
                int bits$iv$iv$iv = (int) (arg0$iv >> 32);
                float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
                long arg0$iv2 = menuPoint.m4969unboximpl();
                str = "CC(remember):MinisTextKitGesture.kt#9igjgp";
                int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
                float fIntBitsToFloat2 = Float.intBitsToFloat(bits$iv$iv$iv2);
                long arg0$iv3 = menuPoint.m4969unboximpl();
                int bits$iv$iv$iv3 = (int) (arg0$iv3 >> 32);
                float fIntBitsToFloat3 = Float.intBitsToFloat(bits$iv$iv$iv3);
                long arg0$iv4 = menuPoint.m4969unboximpl();
                int bits$iv$iv$iv4 = (int) (arg0$iv4 & 4294967295L);
                rectDraggedHandleLineRect = new Rect(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, Float.intBitsToFloat(bits$iv$iv$iv4));
            } else {
                $dirty = $dirty3;
                str = "CC(remember):MinisTextKitGesture.kt#9igjgp";
                switch (anchorHandle == null ? -1 : WhenMappings.$EnumSwitchMapping$0[anchorHandle.ordinal()]) {
                    case 1:
                        rectDraggedHandleLineRect = controller.draggedHandleLineRect(SelectionController.Handle.Start);
                        break;
                    case 2:
                        rectDraggedHandleLineRect = controller.draggedHandleLineRect(SelectionController.Handle.End);
                        break;
                    default:
                        rectDraggedHandleLineRect = null;
                        break;
                }
                if (rectDraggedHandleLineRect == null && (rectDraggedHandleLineRect = controller.visibleSelectionEndLineRect()) == null) {
                    rectDraggedHandleLineRect = controller.visibleSelectionWindowRect();
                }
            }
            Rect rect = rectDraggedHandleLineRect;
            if (menuPoint == null && rect != null && rect.getRight() - rect.getLeft() <= 0.0f && rect.getBottom() - rect.getTop() <= 0.0f) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final SelectionToolbarActions selectionToolbarActions3 = actions2;
                    final Function0<Rect> function4 = function2;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MinisTextKitGestureKt.MinisSelectionToolbarHost$lambda$30(controller, selectionToolbarActions3, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-1247019316);
            String str2 = str;
            ComposerKt.sourceInformation($composer2, str2);
            boolean invalid$iv3 = $composer2.changed(rect);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = rect != null ? new IntRect((int) rect.getLeft(), (int) rect.getTop(), (int) rect.getRight(), (int) rect.getBottom()) : new IntRect(0, 0, 0, 0);
                $composer2.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            IntRect anchor = (IntRect) it$iv7;
            $composer2.endReplaceGroup();
            Rect viewportBounds = function2.invoke();
            if (menuPoint != null) {
                long arg0$iv5 = menuPoint.m4969unboximpl();
                int bits$iv$iv$iv5 = (int) (arg0$iv5 >> 32);
                fValueOf = Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv5));
            } else {
                switch (anchorHandle == null ? -1 : WhenMappings.$EnumSwitchMapping$0[anchorHandle.ordinal()]) {
                    case 1:
                        Offset offsetM10809handleAnchorx9fifI = controller.m10809handleAnchorx9fifI(SelectionController.Handle.Start);
                        if (offsetM10809handleAnchorx9fifI == null) {
                            fValueOf = null;
                        } else {
                            long arg0$iv6 = offsetM10809handleAnchorx9fifI.m4969unboximpl();
                            int bits$iv$iv$iv6 = (int) (arg0$iv6 >> 32);
                            fValueOf = Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv6));
                        }
                        break;
                    case 2:
                        Offset offsetM10809handleAnchorx9fifI2 = controller.m10809handleAnchorx9fifI(SelectionController.Handle.End);
                        if (offsetM10809handleAnchorx9fifI2 == null) {
                            fValueOf = null;
                        } else {
                            long arg0$iv7 = offsetM10809handleAnchorx9fifI2.m4969unboximpl();
                            int bits$iv$iv$iv7 = (int) (arg0$iv7 >> 32);
                            fValueOf = Float.valueOf(Float.intBitsToFloat(bits$iv$iv$iv7));
                        }
                        break;
                    default:
                        fValueOf = null;
                        break;
                }
                if (fValueOf == null) {
                    fValueOf = controller.handlesCenterX();
                }
            }
            Float centerX = fValueOf;
            boolean z = menuPoint != null;
            $composer2.startReplaceGroup(-1246985801);
            ComposerKt.sourceInformation($composer2, str2);
            boolean invalid$iv4 = $composer2.changed(z) | $composer2.changed(anchor) | $composer2.changed(viewportBounds) | $composer2.changed(centerX);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new FloatingSelectionToolbarPositionProvider(anchor, viewportBounds, centerX, menuPoint != null);
                $composer2.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            FloatingSelectionToolbarPositionProvider positionProvider = (FloatingSelectionToolbarPositionProvider) it$iv8;
            $composer2.endReplaceGroup();
            ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localClipboardManager);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final ClipboardManager clipboard = (ClipboardManager) objConsume;
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final HapticFeedback haptics = (HapticFeedback) objConsume2;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume3;
            FloatingSelectionToolbarPositionProvider floatingSelectionToolbarPositionProvider = positionProvider;
            $composer2.startReplaceGroup(-1246964151);
            ComposerKt.sourceInformation($composer2, str2);
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer2.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            $composer2.endReplaceGroup();
            final SelectionToolbarActions selectionToolbarActions4 = actions2;
            AndroidPopup_androidKt.Popup(floatingSelectionToolbarPositionProvider, (Function0) it$iv9, new PopupProperties(false, true, false, false, 8, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(820318885, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt.MinisSelectionToolbarHost.8
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C1030@51039L11,1038@51674L7,1039@51746L7,1052@52316L11,1054@52388L32655,1043@51900L33143:MinisTextKitGesture.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(820318885, $changed2, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost.<anonymous> (MinisTextKitGesture.kt:1030)");
                        }
                        long barColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh();
                        ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume4 = $composer3.consume(localContext2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        Context ctxForWidth = (Context) objConsume4;
                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume5 = $composer3.consume(localDensity);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        Density density = (Density) objConsume5;
                        float arg0$iv8 = density.mo418toDpu2uoSUM(ctxForWidth.getResources().getDisplayMetrics().widthPixels);
                        float other$iv = Dp.m7946constructorimpl(16);
                        float arg0$iv9 = Dp.m7946constructorimpl(arg0$iv8 - other$iv);
                        Modifier modifierM894widthInVpY3zN4$default = SizeKt.m894widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, arg0$iv9, 1, null);
                        RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10));
                        float fM7946constructorimpl = Dp.m7946constructorimpl(3);
                        float fM7946constructorimpl2 = Dp.m7946constructorimpl(8);
                        float fM7946constructorimpl3 = Dp.m7946constructorimpl((float) 0.5d);
                        long jM2442getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                        SurfaceKt.m3075SurfaceT9BRK9s(modifierM894widthInVpY3zN4$default, roundedCornerShapeM1200RoundedCornerShape0680j_4, barColor, 0L, fM7946constructorimpl, fM7946constructorimpl2, BorderStrokeKt.m290BorderStrokecXLIe8U(fM7946constructorimpl3, Color.m5201copywmQWz5c(jM2442getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM2442getOutlineVariant0d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM2442getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM2442getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM2442getOutlineVariant0d7_KjU) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(2015582144, true, new AnonymousClass1(barColor, controller, density, clipboard, haptics, context, selectionToolbarActions4, arg0$iv9), $composer3, 54), $composer3, 12804096, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1, reason: invalid class name */
                /* JADX INFO: compiled from: MinisTextKitGesture.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ SelectionToolbarActions $actions;
                    final /* synthetic */ long $barColor;
                    final /* synthetic */ ClipboardManager $clipboard;
                    final /* synthetic */ Context $context;
                    final /* synthetic */ SelectionController $controller;
                    final /* synthetic */ Density $density;
                    final /* synthetic */ HapticFeedback $haptics;
                    final /* synthetic */ float $maxBarWidth;

                    AnonymousClass1(long j, SelectionController selectionController, Density density, ClipboardManager clipboardManager, HapticFeedback hapticFeedback, Context context, SelectionToolbarActions selectionToolbarActions, float f) {
                        this.$barColor = j;
                        this.$controller = selectionController;
                        this.$density = density;
                        this.$clipboard = clipboardManager;
                        this.$haptics = hapticFeedback;
                        this.$context = context;
                        this.$actions = selectionToolbarActions;
                        this.$maxBarWidth = f;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:102:0x052c  */
                    /* JADX WARN: Code duplicated, block: B:105:0x0541  */
                    /* JADX WARN: Code duplicated, block: B:106:0x055a  */
                    /* JADX WARN: Code duplicated, block: B:107:0x0566  */
                    /* JADX WARN: Code duplicated, block: B:110:0x057a  */
                    /* JADX WARN: Code duplicated, block: B:116:0x05a3  */
                    /* JADX WARN: Code duplicated, block: B:123:0x05f1  */
                    /* JADX WARN: Code duplicated, block: B:125:0x0619  */
                    /* JADX WARN: Code duplicated, block: B:128:0x062f  */
                    /* JADX WARN: Code duplicated, block: B:129:0x0634  */
                    /* JADX WARN: Code duplicated, block: B:141:0x068f  */
                    /* JADX WARN: Code duplicated, block: B:144:0x06a1  */
                    /* JADX WARN: Code duplicated, block: B:145:0x06a6  */
                    /* JADX WARN: Code duplicated, block: B:154:0x06d7  */
                    /* JADX WARN: Code duplicated, block: B:158:0x070e  */
                    /* JADX WARN: Code duplicated, block: B:159:0x0713  */
                    /* JADX WARN: Code duplicated, block: B:161:0x0716  */
                    /* JADX WARN: Code duplicated, block: B:167:0x073d  */
                    /* JADX WARN: Code duplicated, block: B:172:0x07c8  */
                    /* JADX WARN: Code duplicated, block: B:174:0x07dc  */
                    /* JADX WARN: Code duplicated, block: B:175:0x07e5  */
                    /* JADX WARN: Code duplicated, block: B:180:0x0856  */
                    /* JADX WARN: Code duplicated, block: B:182:0x085e  */
                    /* JADX WARN: Code duplicated, block: B:185:0x0875  */
                    /* JADX WARN: Code duplicated, block: B:188:0x0886  */
                    /* JADX WARN: Code duplicated, block: B:189:0x08b3  */
                    /* JADX WARN: Code duplicated, block: B:199:0x0936  */
                    /* JADX WARN: Code duplicated, block: B:200:0x0953  */
                    /* JADX WARN: Code duplicated, block: B:203:0x0996  */
                    /* JADX WARN: Code duplicated, block: B:204:0x09a4  */
                    /* JADX WARN: Code duplicated, block: B:215:0x09fa  */
                    /* JADX WARN: Code duplicated, block: B:232:0x0ab4  */
                    /* JADX WARN: Code duplicated, block: B:237:0x0aed  */
                    /* JADX WARN: Code duplicated, block: B:243:0x0b15  */
                    /* JADX WARN: Code duplicated, block: B:246:0x0b46  */
                    /* JADX WARN: Code duplicated, block: B:250:0x0b83  */
                    /* JADX WARN: Code duplicated, block: B:258:0x0bba  */
                    /* JADX WARN: Code duplicated, block: B:261:0x0bde  */
                    /* JADX WARN: Code duplicated, block: B:267:0x0c04  */
                    /* JADX WARN: Code duplicated, block: B:274:0x0c42  */
                    /* JADX WARN: Code duplicated, block: B:276:0x0c88  */
                    /* JADX WARN: Code duplicated, block: B:277:0x0c8b  */
                    /* JADX WARN: Code duplicated, block: B:280:0x0cad  */
                    /* JADX WARN: Code duplicated, block: B:282:0x0810 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:285:0x0acc A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:289:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:36:0x029d  */
                    /* JADX WARN: Code duplicated, block: B:37:0x02a2  */
                    /* JADX WARN: Code duplicated, block: B:39:0x02a5  */
                    /* JADX WARN: Code duplicated, block: B:48:0x02f8  */
                    /* JADX WARN: Code duplicated, block: B:75:0x0457  */
                    /* JADX WARN: Code duplicated, block: B:76:0x045c  */
                    /* JADX WARN: Code duplicated, block: B:78:0x045f  */
                    /* JADX WARN: Code duplicated, block: B:87:0x04bd  */
                    /* JADX WARN: Code duplicated, block: B:90:0x04cf  */
                    /* JADX WARN: Code duplicated, block: B:91:0x04d4  */
                    /* JADX WARN: Code duplicated, block: B:93:0x04d7  */
                    public final void invoke(Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        String labelCopyAsPlainText;
                        Function1<String, Unit> onAddToInput;
                        boolean invalid$iv;
                        Object it$iv;
                        boolean invalid$iv2;
                        Object it$iv2;
                        boolean invalid$iv3;
                        Object it$iv3;
                        List $this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414;
                        Function1<String, Unit> onReadAloud;
                        Function1<String, Unit> onReadFromStart;
                        List readChildren;
                        final SelectionController.TableActions tableActions;
                        final String ownerId;
                        Function1<String, Unit> onRegenerate;
                        Function1<String, Unit> onDeleteMessage;
                        Function1<String, Unit> onShareChat;
                        List items;
                        TextMeasurer toolbarMeasurer;
                        TextStyle buttonStyle;
                        float buttonPadPx;
                        List $this$map$iv;
                        Collection destination$iv$iv;
                        Iterator it;
                        String labelCopyAsRichText;
                        String labelCopyAsRichText2;
                        int inlineCount;
                        List inlineItems;
                        final List overflowItems;
                        List $this$forEachIndexed$iv;
                        int index$iv;
                        Iterator it2;
                        Iterable $this$forEachIndexed$iv2;
                        boolean invalid$iv4;
                        Object it$iv4;
                        final MutableState overflowOpen$delegate;
                        Object it$iv5;
                        final MutableState overflowAnchor$delegate;
                        Object it$iv6;
                        boolean invalid$iv5;
                        Object it$iv7;
                        boolean invalid$iv6;
                        Object it$iv8;
                        boolean invalid$iv7;
                        Object it$iv9;
                        final SelectionAction item;
                        boolean invalid$iv8;
                        Object it$iv10;
                        final MutableState childOpen$delegate;
                        Object value$iv;
                        final MutableState childAnchor$delegate;
                        Object value$iv2;
                        boolean invalid$iv9;
                        Object it$iv11;
                        boolean invalid$iv10;
                        Object it$iv12;
                        boolean invalid$iv11;
                        Object it$iv13;
                        SelectionAction it3;
                        String label;
                        boolean invalid$iv12;
                        Object it$iv14;
                        boolean invalid$iv13;
                        Object it$iv15;
                        boolean invalid$iv14;
                        Object it$iv16;
                        boolean invalid$iv15;
                        Object it$iv17;
                        boolean invalid$iv16;
                        Object it$iv18;
                        boolean invalid$iv17;
                        Object value$iv3;
                        boolean invalid$iv18;
                        Object it$iv19;
                        ComposerKt.sourceInformation($composer, "C1060@52820L21,1061@52854L32179:MinisTextKitGesture.kt#6dln9g");
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2015582144, $changed, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost.<anonymous>.<anonymous> (MinisTextKitGesture.kt:1060)");
                        }
                        ScrollState toolbarScroll = ScrollKt.rememberScrollState(0, $composer, 0, 1);
                        Modifier modifier$iv = ScrollKt.horizontalScroll$default(SizeKt.m873height3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), this.$barColor, null, 2, null), Dp.m7946constructorimpl(40)), toolbarScroll, false, null, false, 14, null);
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        final SelectionController selectionController = this.$controller;
                        Density $this$invoke_u24lambda_u2457_u24lambda_u2427 = this.$density;
                        final ClipboardManager clipboardManager = this.$clipboard;
                        final HapticFeedback hapticFeedback = this.$haptics;
                        final Context context = this.$context;
                        final SelectionToolbarActions selectionToolbarActions = this.$actions;
                        float f = this.$maxBarWidth;
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i2 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1010660641, "C1075@53505L57,1076@53625L70,1077@53760L67,1078@53894L69,1079@54030L70,1080@54168L71,1081@54309L79,1086@54763L63,1087@54892L68,1088@55022L59,1089@55150L77,1090@55296L78,1102@56196L89,1104@56352L95,1106@56509L85,1305@68989L22,1306@69060L10:MinisTextKitGesture.kt#6dln9g");
                        String labelCopy = StringResources_androidKt.stringResource(R.string.selection_copy, $composer, 0);
                        String labelAddToInput = StringResources_androidKt.stringResource(R.string.selection_add_to_chat_input, $composer, 0);
                        String labelCopyFullText = StringResources_androidKt.stringResource(R.string.selection_copy_full_text, $composer, 0);
                        String labelCopyAsMarkdown = StringResources_androidKt.stringResource(R.string.selection_copy_as_markdown, $composer, 0);
                        String labelCopyAsRichText3 = StringResources_androidKt.stringResource(R.string.selection_copy_as_rich_text, $composer, 0);
                        String labelCopyAsPlainText2 = StringResources_androidKt.stringResource(R.string.selection_copy_as_plain_text, $composer, 0);
                        final String toastCopiedAsPlainText = StringResources_androidKt.stringResource(R.string.selection_copied_as_plain_text_toast, $composer, 0);
                        String labelReadSelection = StringResources_androidKt.stringResource(R.string.selection_read_aloud, $composer, 0);
                        String labelReadFromStart = StringResources_androidKt.stringResource(R.string.selection_read_from_start, $composer, 0);
                        String labelReadAloud = StringResources_androidKt.stringResource(R.string.read_aloud_group, $composer, 0);
                        final String toastCopiedAsMarkdown = StringResources_androidKt.stringResource(R.string.selection_copied_as_markdown_toast, $composer, 0);
                        final String toastCopiedAsRichText = StringResources_androidKt.stringResource(R.string.selection_copied_as_rich_text_toast, $composer, 0);
                        SelectionController.TableActions tableActions2 = selectionController.selectionTableActions();
                        String labelCopyTable = StringResources_androidKt.stringResource(R.string.markdown_table_copy_table, $composer, 0);
                        String labelCopyTableImage = StringResources_androidKt.stringResource(R.string.markdown_table_copy_table_image, $composer, 0);
                        String labelShareChat = StringResources_androidKt.stringResource(R.string.chat_share_share_chat, $composer, 0);
                        $composer.startReplaceGroup(2110913245);
                        ComposerKt.sourceInformation($composer, "*1115@57060L622,1165@60377L524,1174@60972L524,1190@62124L522");
                        List $this$invoke_u24lambda_u2457_u24lambda_u2426 = CollectionsKt.createListBuilder();
                        $composer.startReplaceGroup(1228554187);
                        ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                        boolean invalid$iv19 = $composer.changedInstance(selectionController) | $composer.changedInstance(clipboardManager) | $composer.changedInstance(hapticFeedback) | $composer.changedInstance(context);
                        Object value$iv4 = $composer.rememberedValue();
                        if (invalid$iv19) {
                            labelCopyAsPlainText = labelCopyAsPlainText2;
                        } else {
                            labelCopyAsPlainText = labelCopyAsPlainText2;
                            if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                            }
                            $composer.endReplaceGroup();
                            $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelCopy, null, (Function0) value$iv4, 2, null));
                            $composer.startReplaceGroup(2110942885);
                            ComposerKt.sourceInformation($composer, "1135@58349L238");
                            if (selectionToolbarActions != null) {
                                onAddToInput = selectionToolbarActions.getOnAddToInput();
                            } else {
                                onAddToInput = null;
                            }
                            if (onAddToInput != null) {
                                $composer.startReplaceGroup(1228595051);
                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                invalid$iv18 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions);
                                it$iv19 = $composer.rememberedValue();
                                if (!invalid$iv18 || it$iv19 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda17
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$3$lambda$2(selectionController, selectionToolbarActions);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv5);
                                    it$iv19 = value$iv5;
                                }
                                $composer.endReplaceGroup();
                                $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelAddToInput, null, (Function0) it$iv19, 2, null));
                            }
                            $composer.endReplaceGroup();
                            SelectionAction[] selectionActionArr = new SelectionAction[3];
                            $composer.startReplaceGroup(1228660233);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                            invalid$iv = $composer.changed(selectionToolbarActions) | $composer.changedInstance(selectionController) | $composer.changedInstance(context) | $composer.changed(toastCopiedAsMarkdown);
                            it$iv = $composer.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$5$lambda$4(selectionToolbarActions, selectionController, context, toastCopiedAsMarkdown);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv6);
                                it$iv = value$iv6;
                            }
                            $composer.endReplaceGroup();
                            selectionActionArr[0] = new SelectionAction(labelCopyAsMarkdown, null, (Function0) it$iv, 2, null);
                            $composer.startReplaceGroup(1228679273);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                            invalid$iv2 = $composer.changed(selectionToolbarActions) | $composer.changedInstance(selectionController) | $composer.changedInstance(context) | $composer.changed(toastCopiedAsRichText);
                            it$iv2 = $composer.rememberedValue();
                            if (!invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$7$lambda$6(selectionToolbarActions, selectionController, context, toastCopiedAsRichText);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv7);
                                it$iv2 = value$iv7;
                            }
                            $composer.endReplaceGroup();
                            selectionActionArr[1] = new SelectionAction(labelCopyAsRichText3, null, (Function0) it$iv2, 2, null);
                            $composer.startReplaceGroup(1228716135);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                            invalid$iv3 = $composer.changed(selectionToolbarActions) | $composer.changedInstance(selectionController) | $composer.changedInstance(context) | $composer.changed(toastCopiedAsPlainText);
                            it$iv3 = $composer.rememberedValue();
                            if (!invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$9$lambda$8(selectionToolbarActions, selectionController, context, toastCopiedAsPlainText);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv8);
                                it$iv3 = value$iv8;
                            }
                            $composer.endReplaceGroup();
                            selectionActionArr[2] = new SelectionAction(labelCopyAsPlainText, null, (Function0) it$iv3, 2, null);
                            $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelCopyFullText, CollectionsKt.listOf((Object[]) selectionActionArr), null, 4, null));
                            $composer.startReplaceGroup(2111126486);
                            ComposerKt.sourceInformation($composer, "");
                            $composer.startReplaceGroup(2111127647);
                            ComposerKt.sourceInformation($composer, "");
                            $this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414 = CollectionsKt.createListBuilder();
                            $composer.startReplaceGroup(2111127798);
                            ComposerKt.sourceInformation($composer, "1223@64136L269");
                            if (selectionToolbarActions != null) {
                                onReadAloud = selectionToolbarActions.getOnReadAloud();
                            } else {
                                onReadAloud = null;
                            }
                            if (onReadAloud != null) {
                                $composer.startReplaceGroup(-1723029144);
                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                invalid$iv17 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions);
                                Object it$iv20 = $composer.rememberedValue();
                                if (!invalid$iv17 || it$iv20 == Composer.INSTANCE.getEmpty()) {
                                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$15$lambda$14$lambda$11$lambda$10(selectionController, selectionToolbarActions);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv3);
                                } else {
                                    value$iv3 = it$iv20;
                                }
                                $composer.endReplaceGroup();
                                $this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414.add(new SelectionAction(labelReadSelection, null, (Function0) value$iv3, 2, null));
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(2111142408);
                            ComposerKt.sourceInformation($composer, "1230@64577L891");
                            if (selectionToolbarActions != null) {
                                onReadFromStart = selectionToolbarActions.getOnReadFromStart();
                            } else {
                                onReadFromStart = null;
                            }
                            if (onReadFromStart != null) {
                                $composer.startReplaceGroup(-1723014410);
                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                invalid$iv16 = $composer.changed(selectionToolbarActions) | $composer.changedInstance(selectionController);
                                it$iv18 = $composer.rememberedValue();
                                if (!invalid$iv16 || it$iv18 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$15$lambda$14$lambda$13$lambda$12(selectionToolbarActions, selectionController);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv9);
                                    it$iv18 = value$iv9;
                                }
                                $composer.endReplaceGroup();
                                $this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414.add(new SelectionAction(labelReadFromStart, null, (Function0) it$iv18, 2, null));
                            }
                            $composer.endReplaceGroup();
                            readChildren = CollectionsKt.build($this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414);
                            $composer.endReplaceGroup();
                            switch (readChildren.size()) {
                                case 0:
                                    Unit unit = Unit.INSTANCE;
                                    break;
                                case 1:
                                    Boolean.valueOf($this$invoke_u24lambda_u2457_u24lambda_u2426.add(CollectionsKt.single(readChildren)));
                                    break;
                                default:
                                    Boolean.valueOf($this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelReadAloud, readChildren, null, 4, null)));
                                    break;
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(2111187885);
                            ComposerKt.sourceInformation($composer, "1254@65992L144,1258@66203L141");
                            if (tableActions2 != null) {
                                $composer.startReplaceGroup(1228839533);
                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                invalid$iv14 = $composer.changed(tableActions) | $composer.changedInstance(selectionController);
                                it$iv16 = $composer.rememberedValue();
                                if (!invalid$iv14 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                                    tableActions = tableActions2;
                                    tableActions = tableActions2;
                                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$17$lambda$16(tableActions, selectionController);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv10);
                                    it$iv16 = value$iv10;
                                } else {
                                    tableActions = tableActions2;
                                }
                                $composer.endReplaceGroup();
                                $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelCopyTable, null, (Function0) it$iv16, 2, null));
                                $composer.startReplaceGroup(1228846282);
                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                invalid$iv15 = $composer.changed(tableActions) | $composer.changedInstance(selectionController);
                                it$iv17 = $composer.rememberedValue();
                                if (invalid$iv15 || it$iv17 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$19$lambda$18(tableActions, selectionController);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv11);
                                    it$iv17 = value$iv11;
                                }
                                $composer.endReplaceGroup();
                                $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelCopyTableImage, null, (Function0) it$iv17, 2, null));
                            } else {
                                tableActions = tableActions2;
                            }
                            $composer.endReplaceGroup();
                            ownerId = selectionController.singleMessageId();
                            $composer.startReplaceGroup(2111208085);
                            ComposerKt.sourceInformation($composer, "1266@66649L148");
                            if (selectionToolbarActions != null) {
                                onRegenerate = selectionToolbarActions.getOnRegenerate();
                            } else {
                                onRegenerate = null;
                            }
                            if (onRegenerate == null && ownerId != null) {
                                $composer.startReplaceGroup(1228860561);
                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                boolean invalid$iv20 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions) | $composer.changed(ownerId);
                                Object it$iv21 = $composer.rememberedValue();
                                if (invalid$iv20 || it$iv21 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$21$lambda$20(selectionController, selectionToolbarActions, ownerId);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv12);
                                    it$iv21 = value$iv12;
                                }
                                $composer.endReplaceGroup();
                                $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction("重新生成", null, (Function0) it$iv21, 2, null));
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(2111217689);
                            ComposerKt.sourceInformation($composer, "1272@66950L151");
                            if (selectionToolbarActions != null) {
                                onDeleteMessage = selectionToolbarActions.getOnDeleteMessage();
                            } else {
                                onDeleteMessage = null;
                            }
                            if (onDeleteMessage != null && ownerId != null) {
                                $composer.startReplaceGroup(1228870196);
                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                invalid$iv13 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions) | $composer.changed(ownerId);
                                it$iv15 = $composer.rememberedValue();
                                if (invalid$iv13 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda9
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$23$lambda$22(selectionController, selectionToolbarActions, ownerId);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv13);
                                    it$iv15 = value$iv13;
                                }
                                $composer.endReplaceGroup();
                                $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction("删除", null, (Function0) it$iv15, 2, null));
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(2111230419);
                            ComposerKt.sourceInformation($composer, "1279@67325L478");
                            if (selectionToolbarActions != null) {
                                onShareChat = selectionToolbarActions.getOnShareChat();
                            } else {
                                onShareChat = null;
                            }
                            if (onShareChat != null) {
                                $composer.startReplaceGroup(1228882523);
                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                invalid$iv12 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions);
                                it$iv14 = $composer.rememberedValue();
                                if (invalid$iv12 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda10
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$25$lambda$24(selectionController, selectionToolbarActions);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv14);
                                    it$iv14 = value$iv14;
                                }
                                $composer.endReplaceGroup();
                                $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelShareChat, null, (Function0) it$iv14, 2, null));
                            }
                            $composer.endReplaceGroup();
                            items = CollectionsKt.build($this$invoke_u24lambda_u2457_u24lambda_u2426);
                            $composer.endReplaceGroup();
                            toolbarMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, $composer, 0, 1);
                            buttonStyle = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge();
                            float arg0$iv = Dp.m7946constructorimpl(14);
                            float arg0$iv2 = Dp.m7946constructorimpl(2 * arg0$iv);
                            float other$iv = Dp.m7946constructorimpl(1);
                            buttonPadPx = $this$invoke_u24lambda_u2457_u24lambda_u2427.mo422toPx0680j_4(Dp.m7946constructorimpl(arg0$iv2 + other$iv));
                            $this$map$iv = items;
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            it = $this$map$iv.iterator();
                            while (true) {
                                labelCopyAsRichText = labelCopyAsRichText3;
                                labelCopyAsRichText2 = "  ›";
                                if (it.hasNext()) {
                                    Object item$iv$iv = it.next();
                                    it3 = (SelectionAction) item$iv$iv;
                                    if (it3.getChildren().isEmpty()) {
                                        label = it3.getLabel();
                                    } else {
                                        label = it3.getLabel() + "  ›";
                                    }
                                    destination$iv$iv.add(Float.valueOf(invoke$lambda$57$buttonWidth(toolbarMeasurer, buttonStyle, buttonPadPx, label)));
                                    $this$map$iv = $this$map$iv;
                                    labelCopyAsRichText3 = labelCopyAsRichText;
                                    toastCopiedAsMarkdown = toastCopiedAsMarkdown;
                                } else {
                                    inlineCount = MinisTextKitGestureKt.inlineSelectionActionCount((List) destination$iv$iv, invoke$lambda$57$buttonWidth(toolbarMeasurer, buttonStyle, buttonPadPx, "⋯"), $this$invoke_u24lambda_u2457_u24lambda_u2427.mo422toPx0680j_4(f), 4);
                                    inlineItems = CollectionsKt.take(items, inlineCount);
                                    overflowItems = CollectionsKt.drop(items, inlineCount);
                                    $composer.startReplaceGroup(2111356934);
                                    ComposerKt.sourceInformation($composer, "");
                                    $this$forEachIndexed$iv = inlineItems;
                                    index$iv = 0;
                                    it2 = $this$forEachIndexed$iv.iterator();
                                    while (true) {
                                        $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                        if (it2.hasNext()) {
                                            $composer.endReplaceGroup();
                                            $composer.startReplaceGroup(2111495488);
                                            ComposerKt.sourceInformation($composer, "1408@75279L21,1409@75341L46,1434@77127L40,1437@77310L308,1444@77642L23,1435@77188L477,1460@78764L145,1465@79058L24,1471@79370L5609,1463@78934L6045");
                                            if (!overflowItems.isEmpty()) {
                                                MinisTextKitGestureKt.MinisToolbarDivider($composer, 0);
                                                int size = items.size();
                                                $composer.startReplaceGroup(2111489452);
                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                invalid$iv4 = $composer.changed(size);
                                                it$iv4 = $composer.rememberedValue();
                                                if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                                    Object value$iv15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                                    $composer.updateRememberedValue(value$iv15);
                                                    it$iv4 = value$iv15;
                                                }
                                                overflowOpen$delegate = (MutableState) it$iv4;
                                                $composer.endReplaceGroup();
                                                $composer.startReplaceGroup(2111546598);
                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                it$iv5 = $composer.rememberedValue();
                                                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                                                    Object value$iv16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m4948boximpl(Offset.INSTANCE.m4975getZeroF1C5BW0()), null, 2, null);
                                                    $composer.updateRememberedValue(value$iv16);
                                                    it$iv5 = value$iv16;
                                                }
                                                overflowAnchor$delegate = (MutableState) it$iv5;
                                                $composer.endReplaceGroup();
                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                $composer.startReplaceGroup(2111552722);
                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                it$iv6 = $composer.rememberedValue();
                                                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                                                    Object value$iv17 = new Function1() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda14
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$51$lambda$50(overflowAnchor$delegate, (LayoutCoordinates) obj);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv17);
                                                    it$iv6 = value$iv17;
                                                }
                                                $composer.endReplaceGroup();
                                                Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) it$iv6);
                                                $composer.startReplaceGroup(2111563061);
                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                invalid$iv5 = $composer.changed(overflowOpen$delegate);
                                                it$iv7 = $composer.rememberedValue();
                                                if (invalid$iv5 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda15
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$53$lambda$52(overflowOpen$delegate);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv18);
                                                    it$iv7 = value$iv18;
                                                }
                                                $composer.endReplaceGroup();
                                                MinisTextKitGestureKt.MinisToolbarButton("⋯", modifierOnGloballyPositioned, (Function0) it$iv7, $composer, 54, 0);
                                                if (invoke$lambda$57$lambda$45(overflowOpen$delegate)) {
                                                    long jInvoke$lambda$57$lambda$48 = invoke$lambda$57$lambda$48(overflowAnchor$delegate);
                                                    $composer.startReplaceGroup(2111599087);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv6 = $composer.changed(jInvoke$lambda$57$lambda$48);
                                                    it$iv8 = $composer.rememberedValue();
                                                    if (invalid$iv6 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                                                        Object value$iv19 = new SelectionOverflowPositionProvider(invoke$lambda$57$lambda$48(overflowAnchor$delegate), null);
                                                        $composer.updateRememberedValue(value$iv19);
                                                        it$iv8 = value$iv19;
                                                    }
                                                    SelectionOverflowPositionProvider overflowProvider = (SelectionOverflowPositionProvider) it$iv8;
                                                    $composer.endReplaceGroup();
                                                    SelectionOverflowPositionProvider selectionOverflowPositionProvider = overflowProvider;
                                                    $composer.startReplaceGroup(2111608374);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv7 = $composer.changed(overflowOpen$delegate);
                                                    it$iv9 = $composer.rememberedValue();
                                                    if (invalid$iv7 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                                                        Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda16
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$56$lambda$55(overflowOpen$delegate);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv20);
                                                        it$iv9 = value$iv20;
                                                    }
                                                    $composer.endReplaceGroup();
                                                    AndroidPopup_androidKt.Popup(selectionOverflowPositionProvider, (Function0) it$iv9, new PopupProperties(true, true, true, false, 8, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-822792376, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5
                                                        @Override // kotlin.jvm.functions.Function2
                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                            invoke(composer, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(Composer $composer2, int $changed2) {
                                                            ComposerKt.sourceInformation($composer2, "C1474@79530L11,1479@79852L11,1481@79964L4989,1472@79400L5553:MinisTextKitGesture.kt#6dln9g");
                                                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(-822792376, $changed2, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisTextKitGesture.kt:1472)");
                                                                }
                                                                RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10));
                                                                long surfaceContainerHigh = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh();
                                                                float fM7946constructorimpl = Dp.m7946constructorimpl(3);
                                                                float fM7946constructorimpl2 = Dp.m7946constructorimpl(8);
                                                                float fM7946constructorimpl3 = Dp.m7946constructorimpl((float) 0.5d);
                                                                long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                                                SurfaceKt.m3075SurfaceT9BRK9s(null, roundedCornerShapeM1200RoundedCornerShape0680j_4, surfaceContainerHigh, 0L, fM7946constructorimpl, fM7946constructorimpl2, BorderStrokeKt.m290BorderStrokecXLIe8U(fM7946constructorimpl3, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(1269027747, true, new AnonymousClass1(overflowItems, overflowOpen$delegate), $composer2, 54), $composer2, 12804096, 9);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            $composer2.skipToGroupEnd();
                                                        }

                                                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5$1, reason: invalid class name */
                                                        /* JADX INFO: compiled from: MinisTextKitGesture.kt */
                                                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                                            final /* synthetic */ List<SelectionAction> $overflowItems;
                                                            final /* synthetic */ MutableState<Boolean> $overflowOpen$delegate;

                                                            AnonymousClass1(List<SelectionAction> list, MutableState<Boolean> mutableState) {
                                                                this.$overflowItems = list;
                                                                this.$overflowOpen$delegate = mutableState;
                                                            }

                                                            @Override // kotlin.jvm.functions.Function2
                                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                invoke(composer, num.intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            /* JADX WARN: Code duplicated, block: B:44:0x01d9  */
                                                            /* JADX WARN: Code duplicated, block: B:46:0x01df  */
                                                            /* JADX WARN: Code duplicated, block: B:47:0x01e2  */
                                                            /* JADX WARN: Code duplicated, block: B:49:0x01fc  */
                                                            /* JADX WARN: Code duplicated, block: B:60:0x02f2  */
                                                            /* JADX WARN: Code duplicated, block: B:63:0x0300  */
                                                            /* JADX WARN: Code duplicated, block: B:69:0x034f  */
                                                            /* JADX WARN: Code duplicated, block: B:80:0x03ce A[SYNTHETIC] */
                                                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                                                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                                             */
                                                            public final void invoke(Composer $composer, int $changed) {
                                                                Function0<ComposeUiNode> function0;
                                                                Object value$iv;
                                                                Function0<ComposeUiNode> function1;
                                                                Modifier materialized$iv$iv;
                                                                boolean isExpanded;
                                                                String label;
                                                                boolean invalid$iv;
                                                                Object it$iv;
                                                                Composer $composer2;
                                                                boolean invalid$iv2;
                                                                Object it$iv2;
                                                                String str;
                                                                ComposerKt.sourceInformation($composer, "C1482@79998L4925:MinisTextKitGesture.kt#6dln9g");
                                                                if (($changed & 3) == 2 && $composer.getSkipping()) {
                                                                    $composer.skipToGroupEnd();
                                                                    return;
                                                                }
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(1269027747, $changed, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisTextKitGesture.kt:1482)");
                                                                }
                                                                Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 1, null);
                                                                List<SelectionAction> list = this.$overflowItems;
                                                                final MutableState<Boolean> mutableState = this.$overflowOpen$delegate;
                                                                int $changed$iv = 6;
                                                                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                                                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                                                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                                                                int $changed$iv$iv = (6 << 3) & 112;
                                                                Modifier modifier$iv$iv = modifier$iv;
                                                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                                                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                                                int i2 = 0;
                                                                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                                int i3 = ((6 >> 6) & 112) | 6;
                                                                Composer $composer3 = $composer;
                                                                ComposerKt.sourceInformationMarkerStart($composer3, -1858038889, "C1487@80414L132:MinisTextKitGesture.kt#6dln9g");
                                                                boolean zInvoke$lambda$57$lambda$45 = MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$45(mutableState);
                                                                $composer3.startReplaceGroup(-1722508385);
                                                                ComposerKt.sourceInformation($composer3, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                boolean invalid$iv3 = $composer3.changed(zInvoke$lambda$57$lambda$45);
                                                                Object it$iv3 = $composer3.rememberedValue();
                                                                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                                                    value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                                                                    $composer3.updateRememberedValue(value$iv);
                                                                } else {
                                                                    value$iv = it$iv3;
                                                                }
                                                                MutableState expandedParent$delegate = (MutableState) value$iv;
                                                                $composer3.endReplaceGroup();
                                                                $composer3.startReplaceGroup(-1722498803);
                                                                ComposerKt.sourceInformation($composer3, "*1502@81458L10,1503@81547L11,1507@81813L708,1493@80833L1826");
                                                                Iterator<SelectionAction> it = list.iterator();
                                                                while (it.hasNext()) {
                                                                    final SelectionAction item = it.next();
                                                                    final boolean isParent = !item.getChildren().isEmpty();
                                                                    Iterator<SelectionAction> it2 = it;
                                                                    if (isParent) {
                                                                        function1 = function0;
                                                                        materialized$iv$iv = materialized$iv$iv2;
                                                                        isExpanded = Intrinsics.areEqual(invoke$lambda$7$lambda$1(expandedParent$delegate), item.getLabel());
                                                                        if (isParent) {
                                                                            String label2 = item.getLabel();
                                                                            if (isExpanded) {
                                                                                str = "  ⌄";
                                                                            } else {
                                                                                str = "  ›";
                                                                            }
                                                                            label = label2 + str;
                                                                        } else {
                                                                            label = item.getLabel();
                                                                        }
                                                                        TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
                                                                        long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                                                                        Modifier.Companion companion = Modifier.INSTANCE;
                                                                        $composer3.startReplaceGroup(-1722463041);
                                                                        ComposerKt.sourceInformation($composer3, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                        invalid$iv = $composer3.changed(isParent) | $composer3.changed(expandedParent$delegate) | $composer3.changed(isExpanded) | $composer3.changedInstance(item) | $composer3.changed(mutableState);
                                                                        Composer $this$cache$iv = $composer3;
                                                                        int $changed$iv2 = $changed$iv;
                                                                        it$iv = $this$cache$iv.rememberedValue();
                                                                        if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                                            final boolean z = isExpanded;
                                                                            final MutableState mutableState2 = expandedParent$delegate;
                                                                            Object value$iv2 = 
                                                                            /*  JADX ERROR: Method code generation error
                                                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0289: CONSTRUCTOR (r34v0 'value$iv2' java.lang.Object A[D('value$iv' java.lang.Object)]) = 
                                                                                  (r25v4 'isParent' boolean A[D('isParent' boolean), DONT_INLINE])
                                                                                  (r11v2 'z' boolean A[DONT_INLINE])
                                                                                  (r5v5 'item' com.openminis.app.ui.chat.SelectionAction A[D('item' com.openminis.app.ui.chat.SelectionAction), DONT_INLINE])
                                                                                  (r13v2 'mutableState2' androidx.compose.runtime.MutableState A[DONT_INLINE])
                                                                                  (r6v2 'mutableState' androidx.compose.runtime.MutableState<java.lang.Boolean> A[DONT_INLINE])
                                                                                 A[DECLARE_VAR, MD:(boolean, boolean, com.openminis.app.ui.chat.SelectionAction, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState):void (m)] (LINE:1508) call: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5$1$$ExternalSyntheticLambda0.<init>(boolean, boolean, com.openminis.app.ui.chat.SelectionAction, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes22.dex
                                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                                                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                                                	... 37 more
                                                                                */
                                                                            /*
                                                                                Method dump skipped, instruction units count: 1059
                                                                                To view this dump add '--comments-level debug' option
                                                                            */
                                                                            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                                                        }

                                                                        private static final String invoke$lambda$7$lambda$1(MutableState<String> mutableState) {
                                                                            MutableState<String> $this$getValue$iv = mutableState;
                                                                            return $this$getValue$iv.getValue();
                                                                        }

                                                                        /* JADX INFO: Access modifiers changed from: private */
                                                                        public static final Unit invoke$lambda$7$lambda$4$lambda$3(boolean $isParent, boolean $isExpanded, SelectionAction $item, MutableState $expandedParent$delegate, MutableState $overflowOpen$delegate) {
                                                                            if (!$isParent) {
                                                                                MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$46($overflowOpen$delegate, false);
                                                                                $item.getOnClick().invoke();
                                                                            } else {
                                                                                $expandedParent$delegate.setValue($isExpanded ? null : $item.getLabel());
                                                                            }
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        /* JADX INFO: Access modifiers changed from: private */
                                                                        public static final Unit invoke$lambda$7$lambda$6$lambda$5(SelectionAction $child, MutableState $overflowOpen$delegate) {
                                                                            MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$46($overflowOpen$delegate, false);
                                                                            $child.getOnClick().invoke();
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    }
                                                                }, $composer, 54), $composer, 3456, 0);
                                                            }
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
                                                    Object item$iv = it2.next();
                                                    int index$iv2 = index$iv + 1;
                                                    if (index$iv < 0) {
                                                        CollectionsKt.throwIndexOverflow();
                                                    }
                                                    item = (SelectionAction) item$iv;
                                                    TextStyle buttonStyle2 = buttonStyle;
                                                    $composer.startReplaceGroup(2111354498);
                                                    ComposerKt.sourceInformation($composer, "1338@71139L21");
                                                    if (index$iv > 0) {
                                                        MinisTextKitGestureKt.MinisToolbarDivider($composer, 0);
                                                    }
                                                    $composer.endReplaceGroup();
                                                    if (item.getChildren().isEmpty()) {
                                                        $composer.startReplaceGroup(-555504937);
                                                        ComposerKt.sourceInformation($composer, "1340@71236L62");
                                                        MinisTextKitGestureKt.MinisToolbarButton(item.getLabel(), null, item.getOnClick(), $composer, 0, 2);
                                                        $composer.endReplaceGroup();
                                                        inlineCount = inlineCount;
                                                        inlineItems = inlineItems;
                                                    } else {
                                                        $composer.startReplaceGroup(-555273491);
                                                        ComposerKt.sourceInformation($composer, "1348@71843L110,1351@71997L40,1354@72207L329,1361@72564L20,1352@72062L522,1363@72674L147,1368@72979L21,1370@73113L2029,1366@72850L2292");
                                                        int size2 = items.size();
                                                        Object label2 = item.getLabel();
                                                        $composer.startReplaceGroup(1229026731);
                                                        ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                        invalid$iv8 = $composer.changed(size2) | $composer.changed(label2);
                                                        it$iv10 = $composer.rememberedValue();
                                                        if (!invalid$iv8 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                                                            Object value$iv21 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                                            $composer.updateRememberedValue(value$iv21);
                                                            it$iv10 = value$iv21;
                                                        }
                                                        childOpen$delegate = (MutableState) it$iv10;
                                                        $composer.endReplaceGroup();
                                                        $composer.startReplaceGroup(1229031589);
                                                        ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                        value$iv = $composer.rememberedValue();
                                                        if (value$iv == Composer.INSTANCE.getEmpty()) {
                                                            value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m4948boximpl(Offset.INSTANCE.m4975getZeroF1C5BW0()), null, 2, null);
                                                            $composer.updateRememberedValue(value$iv);
                                                        }
                                                        childAnchor$delegate = (MutableState) value$iv;
                                                        $composer.endReplaceGroup();
                                                        String str = item.getLabel() + labelCopyAsRichText2;
                                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                                        $composer.startReplaceGroup(1229038598);
                                                        ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                        value$iv2 = $composer.rememberedValue();
                                                        if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                                            value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda11
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$43$lambda$37$lambda$36(childAnchor$delegate, (LayoutCoordinates) obj);
                                                                }
                                                            };
                                                            $composer.updateRememberedValue(value$iv2);
                                                        }
                                                        $composer.endReplaceGroup();
                                                        Modifier modifierOnGloballyPositioned2 = OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (Function1) value$iv2);
                                                        $composer.startReplaceGroup(1229049713);
                                                        ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                        invalid$iv9 = $composer.changed(childOpen$delegate);
                                                        it$iv11 = $composer.rememberedValue();
                                                        if (!invalid$iv9 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                                                            Object value$iv22 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda12
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$43$lambda$39$lambda$38(childOpen$delegate);
                                                                }
                                                            };
                                                            $composer.updateRememberedValue(value$iv22);
                                                            it$iv11 = value$iv22;
                                                        }
                                                        $composer.endReplaceGroup();
                                                        MinisTextKitGestureKt.MinisToolbarButton(str, modifierOnGloballyPositioned2, (Function0) it$iv11, $composer, 48, 0);
                                                        if (invoke$lambda$57$lambda$43$lambda$31(childOpen$delegate)) {
                                                            long jInvoke$lambda$57$lambda$43$lambda$34 = invoke$lambda$57$lambda$43$lambda$34(childAnchor$delegate);
                                                            $composer.startReplaceGroup(1229053360);
                                                            ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                            invalid$iv10 = $composer.changed(jInvoke$lambda$57$lambda$43$lambda$34);
                                                            it$iv12 = $composer.rememberedValue();
                                                            if (!invalid$iv10 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                                                                Object value$iv23 = new SelectionOverflowPositionProvider(invoke$lambda$57$lambda$43$lambda$34(childAnchor$delegate), null);
                                                                $composer.updateRememberedValue(value$iv23);
                                                                it$iv12 = value$iv23;
                                                            }
                                                            SelectionOverflowPositionProvider childProvider = (SelectionOverflowPositionProvider) it$iv12;
                                                            $composer.endReplaceGroup();
                                                            SelectionOverflowPositionProvider selectionOverflowPositionProvider2 = childProvider;
                                                            $composer.startReplaceGroup(1229062994);
                                                            ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                            invalid$iv11 = $composer.changed(childOpen$delegate);
                                                            it$iv13 = $composer.rememberedValue();
                                                            if (!invalid$iv11 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                                                                Object value$iv24 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda13
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$43$lambda$42$lambda$41(childOpen$delegate);
                                                                    }
                                                                };
                                                                $composer.updateRememberedValue(value$iv24);
                                                                it$iv13 = value$iv24;
                                                            }
                                                            $composer.endReplaceGroup();
                                                            AndroidPopup_androidKt.Popup(selectionOverflowPositionProvider2, (Function0) it$iv13, new PopupProperties(false, false, false, false, 14, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1221274923, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4
                                                                @Override // kotlin.jvm.functions.Function2
                                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                    invoke(composer, num.intValue());
                                                                    return Unit.INSTANCE;
                                                                }

                                                                public final void invoke(Composer $composer2, int $changed2) {
                                                                    ComposerKt.sourceInformation($composer2, "C1373@73285L11,1378@73599L11,1381@73764L1348,1371@73147L1965:MinisTextKitGesture.kt#6dln9g");
                                                                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventStart(1221274923, $changed2, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisTextKitGesture.kt:1371)");
                                                                        }
                                                                        RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10));
                                                                        long surfaceContainerHigh = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh();
                                                                        float fM7946constructorimpl = Dp.m7946constructorimpl(3);
                                                                        float fM7946constructorimpl2 = Dp.m7946constructorimpl(8);
                                                                        float fM7946constructorimpl3 = Dp.m7946constructorimpl((float) 0.5d);
                                                                        long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                                                        SurfaceKt.m3075SurfaceT9BRK9s(null, roundedCornerShapeM1200RoundedCornerShape0680j_4, surfaceContainerHigh, 0L, fM7946constructorimpl, fM7946constructorimpl2, BorderStrokeKt.m290BorderStrokecXLIe8U(fM7946constructorimpl3, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(-433930512, true, new AnonymousClass1(item, childOpen$delegate), $composer2, 54), $composer2, 12804096, 9);
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventEnd();
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    $composer2.skipToGroupEnd();
                                                                }

                                                                /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4$1, reason: invalid class name */
                                                                /* JADX INFO: compiled from: MinisTextKitGesture.kt */
                                                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                                                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                                                    final /* synthetic */ MutableState<Boolean> $childOpen$delegate;
                                                                    final /* synthetic */ SelectionAction $item;

                                                                    AnonymousClass1(SelectionAction selectionAction, MutableState<Boolean> mutableState) {
                                                                        this.$item = selectionAction;
                                                                        this.$childOpen$delegate = mutableState;
                                                                    }

                                                                    @Override // kotlin.jvm.functions.Function2
                                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                        invoke(composer, num.intValue());
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    public final void invoke(Composer $composer, int $changed) {
                                                                        Function0<ComposeUiNode> function0;
                                                                        ComposerKt.sourceInformation($composer, "C1382@73802L1276:MinisTextKitGesture.kt#6dln9g");
                                                                        if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventStart(-433930512, $changed, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisTextKitGesture.kt:1382)");
                                                                            }
                                                                            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 1, null);
                                                                            SelectionAction selectionAction = this.$item;
                                                                            final MutableState<Boolean> mutableState = this.$childOpen$delegate;
                                                                            int $changed$iv = 6;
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
                                                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                                            int i2 = ((6 >> 6) & 112) | 6;
                                                                            ComposerKt.sourceInformationMarkerStart($composer, 2095893426, "C:MinisTextKitGesture.kt#6dln9g");
                                                                            $composer.startReplaceGroup(-209485199);
                                                                            ComposerKt.sourceInformation($composer, "*1386@74109L10,1387@74202L11,1391@74484L201,1384@73972L1026");
                                                                            Iterator<SelectionAction> it = selectionAction.getChildren().iterator();
                                                                            while (it.hasNext()) {
                                                                                final SelectionAction child = it.next();
                                                                                String label = child.getLabel();
                                                                                Iterator<SelectionAction> it2 = it;
                                                                                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                                                                                long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
                                                                                Modifier.Companion companion = Modifier.INSTANCE;
                                                                                $composer.startReplaceGroup(-209467357);
                                                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                                boolean invalid$iv = $composer.changed(mutableState) | $composer.changedInstance(child);
                                                                                int $changed$iv2 = $changed$iv;
                                                                                Object it$iv = $composer.rememberedValue();
                                                                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                                                    Object value$iv = 
                                                                                    /*  JADX ERROR: Method code generation error
                                                                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01c7: CONSTRUCTOR (r0v24 'value$iv' java.lang.Object) = 
                                                                                          (r1v13 'child' com.openminis.app.ui.chat.SelectionAction A[D('child' com.openminis.app.ui.chat.SelectionAction), DONT_INLINE])
                                                                                          (r5v3 'mutableState' androidx.compose.runtime.MutableState<java.lang.Boolean> A[DONT_INLINE])
                                                                                         A[DECLARE_VAR, MD:(com.openminis.app.ui.chat.SelectionAction, androidx.compose.runtime.MutableState):void (m)] call: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4$1$$ExternalSyntheticLambda0.<init>(com.openminis.app.ui.chat.SelectionAction, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes22.dex
                                                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                        	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                                                                        	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                                                        	... 35 more
                                                                                        */
                                                                                    /*
                                                                                        Method dump skipped, instruction units count: 593
                                                                                        To view this dump add '--comments-level debug' option
                                                                                    */
                                                                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                                                                }

                                                                                /* JADX INFO: Access modifiers changed from: private */
                                                                                public static final Unit invoke$lambda$2$lambda$1$lambda$0(SelectionAction $child, MutableState $childOpen$delegate) {
                                                                                    MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$43$lambda$32($childOpen$delegate, false);
                                                                                    $child.getOnClick().invoke();
                                                                                    return Unit.INSTANCE;
                                                                                }
                                                                            }
                                                                        }, $composer, 54), $composer, 3456, 0);
                                                                    }
                                                                    $composer.endReplaceGroup();
                                                                }
                                                                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                                                index$iv = index$iv2;
                                                                buttonStyle = buttonStyle2;
                                                                buttonPadPx = buttonPadPx;
                                                                toolbarMeasurer = toolbarMeasurer;
                                                                inlineCount = inlineCount;
                                                                inlineItems = inlineItems;
                                                                labelCopyAsRichText2 = labelCopyAsRichText2;
                                                            }
                                                        }
                                                    }
                                                }
                                                value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda0
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$1$lambda$0(selectionController, clipboardManager, hapticFeedback, context);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv4);
                                                $composer.endReplaceGroup();
                                                $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelCopy, null, (Function0) value$iv4, 2, null));
                                                $composer.startReplaceGroup(2110942885);
                                                ComposerKt.sourceInformation($composer, "1135@58349L238");
                                                if (selectionToolbarActions != null) {
                                                    onAddToInput = selectionToolbarActions.getOnAddToInput();
                                                } else {
                                                    onAddToInput = null;
                                                }
                                                if (onAddToInput != null) {
                                                    $composer.startReplaceGroup(1228595051);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv18 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions);
                                                    it$iv19 = $composer.rememberedValue();
                                                    if (!invalid$iv18) {
                                                    }
                                                    Object value$iv25 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda17
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$3$lambda$2(selectionController, selectionToolbarActions);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv25);
                                                    it$iv19 = value$iv25;
                                                    $composer.endReplaceGroup();
                                                    $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelAddToInput, null, (Function0) it$iv19, 2, null));
                                                }
                                                $composer.endReplaceGroup();
                                                SelectionAction[] selectionActionArr2 = new SelectionAction[3];
                                                $composer.startReplaceGroup(1228660233);
                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                invalid$iv = $composer.changed(selectionToolbarActions) | $composer.changedInstance(selectionController) | $composer.changedInstance(context) | $composer.changed(toastCopiedAsMarkdown);
                                                it$iv = $composer.rememberedValue();
                                                if (!invalid$iv) {
                                                }
                                                Object value$iv26 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$5$lambda$4(selectionToolbarActions, selectionController, context, toastCopiedAsMarkdown);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv26);
                                                it$iv = value$iv26;
                                                $composer.endReplaceGroup();
                                                selectionActionArr2[0] = new SelectionAction(labelCopyAsMarkdown, null, (Function0) it$iv, 2, null);
                                                $composer.startReplaceGroup(1228679273);
                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                invalid$iv2 = $composer.changed(selectionToolbarActions) | $composer.changedInstance(selectionController) | $composer.changedInstance(context) | $composer.changed(toastCopiedAsRichText);
                                                it$iv2 = $composer.rememberedValue();
                                                if (!invalid$iv2) {
                                                }
                                                Object value$iv27 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda2
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$7$lambda$6(selectionToolbarActions, selectionController, context, toastCopiedAsRichText);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv27);
                                                it$iv2 = value$iv27;
                                                $composer.endReplaceGroup();
                                                selectionActionArr2[1] = new SelectionAction(labelCopyAsRichText3, null, (Function0) it$iv2, 2, null);
                                                $composer.startReplaceGroup(1228716135);
                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                invalid$iv3 = $composer.changed(selectionToolbarActions) | $composer.changedInstance(selectionController) | $composer.changedInstance(context) | $composer.changed(toastCopiedAsPlainText);
                                                it$iv3 = $composer.rememberedValue();
                                                if (!invalid$iv3) {
                                                }
                                                Object value$iv28 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda3
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$9$lambda$8(selectionToolbarActions, selectionController, context, toastCopiedAsPlainText);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv28);
                                                it$iv3 = value$iv28;
                                                $composer.endReplaceGroup();
                                                selectionActionArr2[2] = new SelectionAction(labelCopyAsPlainText, null, (Function0) it$iv3, 2, null);
                                                $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelCopyFullText, CollectionsKt.listOf((Object[]) selectionActionArr2), null, 4, null));
                                                $composer.startReplaceGroup(2111126486);
                                                ComposerKt.sourceInformation($composer, "");
                                                $composer.startReplaceGroup(2111127647);
                                                ComposerKt.sourceInformation($composer, "");
                                                $this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414 = CollectionsKt.createListBuilder();
                                                $composer.startReplaceGroup(2111127798);
                                                ComposerKt.sourceInformation($composer, "1223@64136L269");
                                                if (selectionToolbarActions != null) {
                                                    onReadAloud = selectionToolbarActions.getOnReadAloud();
                                                } else {
                                                    onReadAloud = null;
                                                }
                                                if (onReadAloud != null) {
                                                    $composer.startReplaceGroup(-1723029144);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv17 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions);
                                                    Object it$iv22 = $composer.rememberedValue();
                                                    if (invalid$iv17) {
                                                    }
                                                    value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda4
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$15$lambda$14$lambda$11$lambda$10(selectionController, selectionToolbarActions);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv3);
                                                    $composer.endReplaceGroup();
                                                    $this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414.add(new SelectionAction(labelReadSelection, null, (Function0) value$iv3, 2, null));
                                                }
                                                $composer.endReplaceGroup();
                                                $composer.startReplaceGroup(2111142408);
                                                ComposerKt.sourceInformation($composer, "1230@64577L891");
                                                if (selectionToolbarActions != null) {
                                                    onReadFromStart = selectionToolbarActions.getOnReadFromStart();
                                                } else {
                                                    onReadFromStart = null;
                                                }
                                                if (onReadFromStart != null) {
                                                    $composer.startReplaceGroup(-1723014410);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv16 = $composer.changed(selectionToolbarActions) | $composer.changedInstance(selectionController);
                                                    it$iv18 = $composer.rememberedValue();
                                                    if (!invalid$iv16) {
                                                    }
                                                    Object value$iv29 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda5
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$15$lambda$14$lambda$13$lambda$12(selectionToolbarActions, selectionController);
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv29);
                                                    it$iv18 = value$iv29;
                                                    $composer.endReplaceGroup();
                                                    $this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414.add(new SelectionAction(labelReadFromStart, null, (Function0) it$iv18, 2, null));
                                                }
                                                $composer.endReplaceGroup();
                                                readChildren = CollectionsKt.build($this$invoke_u24lambda_u2457_u24lambda_u2426_u24lambda_u2415_u24lambda_u2414);
                                                $composer.endReplaceGroup();
                                                switch (readChildren.size()) {
                                                    case 0:
                                                        Unit unit2 = Unit.INSTANCE;
                                                        break;
                                                    case 1:
                                                        Boolean.valueOf($this$invoke_u24lambda_u2457_u24lambda_u2426.add(CollectionsKt.single(readChildren)));
                                                        break;
                                                    default:
                                                        Boolean.valueOf($this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelReadAloud, readChildren, null, 4, null)));
                                                        break;
                                                }
                                                $composer.endReplaceGroup();
                                                $composer.startReplaceGroup(2111187885);
                                                ComposerKt.sourceInformation($composer, "1254@65992L144,1258@66203L141");
                                                if (tableActions2 != null) {
                                                    $composer.startReplaceGroup(1228839533);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv14 = $composer.changed(tableActions) | $composer.changedInstance(selectionController);
                                                    it$iv16 = $composer.rememberedValue();
                                                    if (invalid$iv14) {
                                                        tableActions = tableActions2;
                                                        tableActions = tableActions2;
                                                        Object value$iv110 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda6
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$17$lambda$16(tableActions, selectionController);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv110);
                                                        it$iv16 = value$iv110;
                                                    } else {
                                                        tableActions = tableActions2;
                                                        tableActions = tableActions2;
                                                        Object value$iv111 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda6
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$17$lambda$16(tableActions, selectionController);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv111);
                                                        it$iv16 = value$iv111;
                                                    }
                                                    $composer.endReplaceGroup();
                                                    $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelCopyTable, null, (Function0) it$iv16, 2, null));
                                                    $composer.startReplaceGroup(1228846282);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv15 = $composer.changed(tableActions) | $composer.changedInstance(selectionController);
                                                    it$iv17 = $composer.rememberedValue();
                                                    if (invalid$iv15) {
                                                        Object value$iv112 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda7
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$19$lambda$18(tableActions, selectionController);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv112);
                                                        it$iv17 = value$iv112;
                                                    } else {
                                                        Object value$iv113 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda7
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$19$lambda$18(tableActions, selectionController);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv113);
                                                        it$iv17 = value$iv113;
                                                    }
                                                    $composer.endReplaceGroup();
                                                    $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelCopyTableImage, null, (Function0) it$iv17, 2, null));
                                                } else {
                                                    tableActions = tableActions2;
                                                }
                                                $composer.endReplaceGroup();
                                                ownerId = selectionController.singleMessageId();
                                                $composer.startReplaceGroup(2111208085);
                                                ComposerKt.sourceInformation($composer, "1266@66649L148");
                                                if (selectionToolbarActions != null) {
                                                    onRegenerate = selectionToolbarActions.getOnRegenerate();
                                                } else {
                                                    onRegenerate = null;
                                                }
                                                if (onRegenerate == null) {
                                                }
                                                $composer.endReplaceGroup();
                                                $composer.startReplaceGroup(2111217689);
                                                ComposerKt.sourceInformation($composer, "1272@66950L151");
                                                if (selectionToolbarActions != null) {
                                                    onDeleteMessage = selectionToolbarActions.getOnDeleteMessage();
                                                } else {
                                                    onDeleteMessage = null;
                                                }
                                                if (onDeleteMessage != null) {
                                                    $composer.startReplaceGroup(1228870196);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv13 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions) | $composer.changed(ownerId);
                                                    it$iv15 = $composer.rememberedValue();
                                                    if (invalid$iv13) {
                                                        Object value$iv114 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda9
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$23$lambda$22(selectionController, selectionToolbarActions, ownerId);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv114);
                                                        it$iv15 = value$iv114;
                                                    } else {
                                                        Object value$iv115 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda9
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$23$lambda$22(selectionController, selectionToolbarActions, ownerId);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv115);
                                                        it$iv15 = value$iv115;
                                                    }
                                                    $composer.endReplaceGroup();
                                                    $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction("删除", null, (Function0) it$iv15, 2, null));
                                                }
                                                $composer.endReplaceGroup();
                                                $composer.startReplaceGroup(2111230419);
                                                ComposerKt.sourceInformation($composer, "1279@67325L478");
                                                if (selectionToolbarActions != null) {
                                                    onShareChat = selectionToolbarActions.getOnShareChat();
                                                } else {
                                                    onShareChat = null;
                                                }
                                                if (onShareChat != null) {
                                                    $composer.startReplaceGroup(1228882523);
                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                    invalid$iv12 = $composer.changedInstance(selectionController) | $composer.changed(selectionToolbarActions);
                                                    it$iv14 = $composer.rememberedValue();
                                                    if (invalid$iv12) {
                                                        Object value$iv116 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda10
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$25$lambda$24(selectionController, selectionToolbarActions);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv116);
                                                        it$iv14 = value$iv116;
                                                    } else {
                                                        Object value$iv117 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda10
                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final Object invoke() {
                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$26$lambda$25$lambda$24(selectionController, selectionToolbarActions);
                                                            }
                                                        };
                                                        $composer.updateRememberedValue(value$iv117);
                                                        it$iv14 = value$iv117;
                                                    }
                                                    $composer.endReplaceGroup();
                                                    $this$invoke_u24lambda_u2457_u24lambda_u2426.add(new SelectionAction(labelShareChat, null, (Function0) it$iv14, 2, null));
                                                }
                                                $composer.endReplaceGroup();
                                                items = CollectionsKt.build($this$invoke_u24lambda_u2457_u24lambda_u2426);
                                                $composer.endReplaceGroup();
                                                toolbarMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, $composer, 0, 1);
                                                buttonStyle = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge();
                                                float arg0$iv3 = Dp.m7946constructorimpl(14);
                                                float arg0$iv4 = Dp.m7946constructorimpl(2 * arg0$iv3);
                                                float other$iv2 = Dp.m7946constructorimpl(1);
                                                buttonPadPx = $this$invoke_u24lambda_u2457_u24lambda_u2427.mo422toPx0680j_4(Dp.m7946constructorimpl(arg0$iv4 + other$iv2));
                                                $this$map$iv = items;
                                                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                                it = $this$map$iv.iterator();
                                                while (true) {
                                                    labelCopyAsRichText = labelCopyAsRichText3;
                                                    labelCopyAsRichText2 = "  ›";
                                                    if (it.hasNext()) {
                                                        Object item$iv$iv2 = it.next();
                                                        it3 = (SelectionAction) item$iv$iv2;
                                                        if (it3.getChildren().isEmpty()) {
                                                            label = it3.getLabel();
                                                        } else {
                                                            label = it3.getLabel() + "  ›";
                                                        }
                                                        destination$iv$iv.add(Float.valueOf(invoke$lambda$57$buttonWidth(toolbarMeasurer, buttonStyle, buttonPadPx, label)));
                                                        $this$map$iv = $this$map$iv;
                                                        labelCopyAsRichText3 = labelCopyAsRichText;
                                                        toastCopiedAsMarkdown = toastCopiedAsMarkdown;
                                                    } else {
                                                        inlineCount = MinisTextKitGestureKt.inlineSelectionActionCount((List) destination$iv$iv, invoke$lambda$57$buttonWidth(toolbarMeasurer, buttonStyle, buttonPadPx, "⋯"), $this$invoke_u24lambda_u2457_u24lambda_u2427.mo422toPx0680j_4(f), 4);
                                                        inlineItems = CollectionsKt.take(items, inlineCount);
                                                        overflowItems = CollectionsKt.drop(items, inlineCount);
                                                        $composer.startReplaceGroup(2111356934);
                                                        ComposerKt.sourceInformation($composer, "");
                                                        $this$forEachIndexed$iv = inlineItems;
                                                        index$iv = 0;
                                                        it2 = $this$forEachIndexed$iv.iterator();
                                                        while (true) {
                                                            $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                                            if (it2.hasNext()) {
                                                                $composer.endReplaceGroup();
                                                                $composer.startReplaceGroup(2111495488);
                                                                ComposerKt.sourceInformation($composer, "1408@75279L21,1409@75341L46,1434@77127L40,1437@77310L308,1444@77642L23,1435@77188L477,1460@78764L145,1465@79058L24,1471@79370L5609,1463@78934L6045");
                                                                if (!overflowItems.isEmpty()) {
                                                                    MinisTextKitGestureKt.MinisToolbarDivider($composer, 0);
                                                                    int size3 = items.size();
                                                                    $composer.startReplaceGroup(2111489452);
                                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                    invalid$iv4 = $composer.changed(size3);
                                                                    it$iv4 = $composer.rememberedValue();
                                                                    if (invalid$iv4) {
                                                                        Object value$iv118 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                                                        $composer.updateRememberedValue(value$iv118);
                                                                        it$iv4 = value$iv118;
                                                                    } else {
                                                                        Object value$iv119 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                                                        $composer.updateRememberedValue(value$iv119);
                                                                        it$iv4 = value$iv119;
                                                                    }
                                                                    overflowOpen$delegate = (MutableState) it$iv4;
                                                                    $composer.endReplaceGroup();
                                                                    $composer.startReplaceGroup(2111546598);
                                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                    it$iv5 = $composer.rememberedValue();
                                                                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                                                                        Object value$iv120 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m4948boximpl(Offset.INSTANCE.m4975getZeroF1C5BW0()), null, 2, null);
                                                                        $composer.updateRememberedValue(value$iv120);
                                                                        it$iv5 = value$iv120;
                                                                    }
                                                                    overflowAnchor$delegate = (MutableState) it$iv5;
                                                                    $composer.endReplaceGroup();
                                                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                                                    $composer.startReplaceGroup(2111552722);
                                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                    it$iv6 = $composer.rememberedValue();
                                                                    if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                                                                        Object value$iv121 = new Function1() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda14
                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj) {
                                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$51$lambda$50(overflowAnchor$delegate, (LayoutCoordinates) obj);
                                                                            }
                                                                        };
                                                                        $composer.updateRememberedValue(value$iv121);
                                                                        it$iv6 = value$iv121;
                                                                    }
                                                                    $composer.endReplaceGroup();
                                                                    Modifier modifierOnGloballyPositioned3 = OnGloballyPositionedModifierKt.onGloballyPositioned(companion3, (Function1) it$iv6);
                                                                    $composer.startReplaceGroup(2111563061);
                                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                    invalid$iv5 = $composer.changed(overflowOpen$delegate);
                                                                    it$iv7 = $composer.rememberedValue();
                                                                    if (invalid$iv5) {
                                                                        Object value$iv122 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda15
                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            public final Object invoke() {
                                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$53$lambda$52(overflowOpen$delegate);
                                                                            }
                                                                        };
                                                                        $composer.updateRememberedValue(value$iv122);
                                                                        it$iv7 = value$iv122;
                                                                    } else {
                                                                        Object value$iv123 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda15
                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            public final Object invoke() {
                                                                                return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$53$lambda$52(overflowOpen$delegate);
                                                                            }
                                                                        };
                                                                        $composer.updateRememberedValue(value$iv123);
                                                                        it$iv7 = value$iv123;
                                                                    }
                                                                    $composer.endReplaceGroup();
                                                                    MinisTextKitGestureKt.MinisToolbarButton("⋯", modifierOnGloballyPositioned3, (Function0) it$iv7, $composer, 54, 0);
                                                                    if (invoke$lambda$57$lambda$45(overflowOpen$delegate)) {
                                                                        long jInvoke$lambda$57$lambda$49 = invoke$lambda$57$lambda$48(overflowAnchor$delegate);
                                                                        $composer.startReplaceGroup(2111599087);
                                                                        ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                        invalid$iv6 = $composer.changed(jInvoke$lambda$57$lambda$49);
                                                                        it$iv8 = $composer.rememberedValue();
                                                                        if (invalid$iv6) {
                                                                            Object value$iv124 = new SelectionOverflowPositionProvider(invoke$lambda$57$lambda$48(overflowAnchor$delegate), null);
                                                                            $composer.updateRememberedValue(value$iv124);
                                                                            it$iv8 = value$iv124;
                                                                        } else {
                                                                            Object value$iv125 = new SelectionOverflowPositionProvider(invoke$lambda$57$lambda$48(overflowAnchor$delegate), null);
                                                                            $composer.updateRememberedValue(value$iv125);
                                                                            it$iv8 = value$iv125;
                                                                        }
                                                                        SelectionOverflowPositionProvider overflowProvider2 = (SelectionOverflowPositionProvider) it$iv8;
                                                                        $composer.endReplaceGroup();
                                                                        SelectionOverflowPositionProvider selectionOverflowPositionProvider3 = overflowProvider2;
                                                                        $composer.startReplaceGroup(2111608374);
                                                                        ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                        invalid$iv7 = $composer.changed(overflowOpen$delegate);
                                                                        it$iv9 = $composer.rememberedValue();
                                                                        if (invalid$iv7) {
                                                                            Object value$iv210 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda16
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public final Object invoke() {
                                                                                    return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$56$lambda$55(overflowOpen$delegate);
                                                                                }
                                                                            };
                                                                            $composer.updateRememberedValue(value$iv210);
                                                                            it$iv9 = value$iv210;
                                                                        } else {
                                                                            Object value$iv211 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda16
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public final Object invoke() {
                                                                                    return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$56$lambda$55(overflowOpen$delegate);
                                                                                }
                                                                            };
                                                                            $composer.updateRememberedValue(value$iv211);
                                                                            it$iv9 = value$iv211;
                                                                        }
                                                                        $composer.endReplaceGroup();
                                                                        AndroidPopup_androidKt.Popup(selectionOverflowPositionProvider3, (Function0) it$iv9, new PopupProperties(true, true, true, false, 8, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-822792376, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5
                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                                invoke(composer, num.intValue());
                                                                                return Unit.INSTANCE;
                                                                            }

                                                                            public final void invoke(Composer $composer2, int $changed2) {
                                                                                ComposerKt.sourceInformation($composer2, "C1474@79530L11,1479@79852L11,1481@79964L4989,1472@79400L5553:MinisTextKitGesture.kt#6dln9g");
                                                                                if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                                        ComposerKt.traceEventStart(-822792376, $changed2, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisTextKitGesture.kt:1472)");
                                                                                    }
                                                                                    RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10));
                                                                                    long surfaceContainerHigh = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh();
                                                                                    float fM7946constructorimpl = Dp.m7946constructorimpl(3);
                                                                                    float fM7946constructorimpl2 = Dp.m7946constructorimpl(8);
                                                                                    float fM7946constructorimpl3 = Dp.m7946constructorimpl((float) 0.5d);
                                                                                    long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                                                                    SurfaceKt.m3075SurfaceT9BRK9s(null, roundedCornerShapeM1200RoundedCornerShape0680j_4, surfaceContainerHigh, 0L, fM7946constructorimpl, fM7946constructorimpl2, BorderStrokeKt.m290BorderStrokecXLIe8U(fM7946constructorimpl3, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(1269027747, true, new AnonymousClass1(overflowItems, overflowOpen$delegate), $composer2, 54), $composer2, 12804096, 9);
                                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                                        ComposerKt.traceEventEnd();
                                                                                        return;
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                $composer2.skipToGroupEnd();
                                                                            }

                                                                            /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5$1, reason: invalid class name */
                                                                            /* JADX INFO: compiled from: MinisTextKitGesture.kt */
                                                                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                                                            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                                                                final /* synthetic */ List<SelectionAction> $overflowItems;
                                                                                final /* synthetic */ MutableState<Boolean> $overflowOpen$delegate;

                                                                                AnonymousClass1(List<SelectionAction> list, MutableState<Boolean> mutableState) {
                                                                                    this.$overflowItems = list;
                                                                                    this.$overflowOpen$delegate = mutableState;
                                                                                }

                                                                                @Override // kotlin.jvm.functions.Function2
                                                                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                                    invoke(composer, num.intValue());
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                /* JADX WARN: Code duplicated, block: B:44:0x01d9  */
                                                                                /* JADX WARN: Code duplicated, block: B:46:0x01df  */
                                                                                /* JADX WARN: Code duplicated, block: B:47:0x01e2  */
                                                                                /* JADX WARN: Code duplicated, block: B:49:0x01fc  */
                                                                                /* JADX WARN: Code duplicated, block: B:60:0x02f2  */
                                                                                /* JADX WARN: Code duplicated, block: B:63:0x0300  */
                                                                                /* JADX WARN: Code duplicated, block: B:69:0x034f  */
                                                                                /* JADX WARN: Code duplicated, block: B:80:0x03ce A[SYNTHETIC] */
                                                                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                                                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                                                                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                                                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                                                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                                                                 */
                                                                                /*  JADX ERROR: Method code generation error
                                                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0289: CONSTRUCTOR (r34v0 'value$iv2' java.lang.Object A[D('value$iv' java.lang.Object)]) = 
                                                                                      (r25v4 'isParent' boolean A[D('isParent' boolean), DONT_INLINE])
                                                                                      (r11v2 'z' boolean A[DONT_INLINE])
                                                                                      (r5v5 'item' com.openminis.app.ui.chat.SelectionAction A[D('item' com.openminis.app.ui.chat.SelectionAction), DONT_INLINE])
                                                                                      (r13v2 'mutableState2' androidx.compose.runtime.MutableState A[DONT_INLINE])
                                                                                      (r6v2 'mutableState' androidx.compose.runtime.MutableState<java.lang.Boolean> A[DONT_INLINE])
                                                                                     A[DECLARE_VAR, MD:(boolean, boolean, com.openminis.app.ui.chat.SelectionAction, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState):void (m)] (LINE:1508) call: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5$1$$ExternalSyntheticLambda0.<init>(boolean, boolean, com.openminis.app.ui.chat.SelectionAction, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes22.dex
                                                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                                                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                                                    	... 32 more
                                                                                    */
                                                                                public final void invoke(androidx.compose.runtime.Composer r66, int r67) {
                                                                                    /*
                                                                                        Method dump skipped, instruction units count: 1059
                                                                                        To view this dump add '--comments-level debug' option
                                                                                    */
                                                                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$5.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                                                                }

                                                                                private static final String invoke$lambda$7$lambda$1(MutableState<String> mutableState) {
                                                                                    MutableState<String> $this$getValue$iv = mutableState;
                                                                                    return $this$getValue$iv.getValue();
                                                                                }

                                                                                /* JADX INFO: Access modifiers changed from: private */
                                                                                public static final Unit invoke$lambda$7$lambda$4$lambda$3(boolean $isParent, boolean $isExpanded, SelectionAction $item, MutableState $expandedParent$delegate, MutableState $overflowOpen$delegate) {
                                                                                    if (!$isParent) {
                                                                                        MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$46($overflowOpen$delegate, false);
                                                                                        $item.getOnClick().invoke();
                                                                                    } else {
                                                                                        $expandedParent$delegate.setValue($isExpanded ? null : $item.getLabel());
                                                                                    }
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                /* JADX INFO: Access modifiers changed from: private */
                                                                                public static final Unit invoke$lambda$7$lambda$6$lambda$5(SelectionAction $child, MutableState $overflowOpen$delegate) {
                                                                                    MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$46($overflowOpen$delegate, false);
                                                                                    $child.getOnClick().invoke();
                                                                                    return Unit.INSTANCE;
                                                                                }
                                                                            }
                                                                        }, $composer, 54), $composer, 3456, 0);
                                                                    }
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
                                                            Object item$iv2 = it2.next();
                                                            int index$iv3 = index$iv + 1;
                                                            if (index$iv < 0) {
                                                                CollectionsKt.throwIndexOverflow();
                                                            }
                                                            item = (SelectionAction) item$iv2;
                                                            TextStyle buttonStyle3 = buttonStyle;
                                                            $composer.startReplaceGroup(2111354498);
                                                            ComposerKt.sourceInformation($composer, "1338@71139L21");
                                                            if (index$iv > 0) {
                                                                MinisTextKitGestureKt.MinisToolbarDivider($composer, 0);
                                                            }
                                                            $composer.endReplaceGroup();
                                                            if (item.getChildren().isEmpty()) {
                                                                $composer.startReplaceGroup(-555504937);
                                                                ComposerKt.sourceInformation($composer, "1340@71236L62");
                                                                MinisTextKitGestureKt.MinisToolbarButton(item.getLabel(), null, item.getOnClick(), $composer, 0, 2);
                                                                $composer.endReplaceGroup();
                                                                inlineCount = inlineCount;
                                                                inlineItems = inlineItems;
                                                            } else {
                                                                $composer.startReplaceGroup(-555273491);
                                                                ComposerKt.sourceInformation($composer, "1348@71843L110,1351@71997L40,1354@72207L329,1361@72564L20,1352@72062L522,1363@72674L147,1368@72979L21,1370@73113L2029,1366@72850L2292");
                                                                int size4 = items.size();
                                                                Object label3 = item.getLabel();
                                                                $composer.startReplaceGroup(1229026731);
                                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                invalid$iv8 = $composer.changed(size4) | $composer.changed(label3);
                                                                it$iv10 = $composer.rememberedValue();
                                                                if (!invalid$iv8) {
                                                                }
                                                                Object value$iv212 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                                                $composer.updateRememberedValue(value$iv212);
                                                                it$iv10 = value$iv212;
                                                                childOpen$delegate = (MutableState) it$iv10;
                                                                $composer.endReplaceGroup();
                                                                $composer.startReplaceGroup(1229031589);
                                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                value$iv = $composer.rememberedValue();
                                                                if (value$iv == Composer.INSTANCE.getEmpty()) {
                                                                    value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m4948boximpl(Offset.INSTANCE.m4975getZeroF1C5BW0()), null, 2, null);
                                                                    $composer.updateRememberedValue(value$iv);
                                                                }
                                                                childAnchor$delegate = (MutableState) value$iv;
                                                                $composer.endReplaceGroup();
                                                                String str2 = item.getLabel() + labelCopyAsRichText2;
                                                                Modifier.Companion companion4 = Modifier.INSTANCE;
                                                                $composer.startReplaceGroup(1229038598);
                                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                value$iv2 = $composer.rememberedValue();
                                                                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                                                                    value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda11
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj) {
                                                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$43$lambda$37$lambda$36(childAnchor$delegate, (LayoutCoordinates) obj);
                                                                        }
                                                                    };
                                                                    $composer.updateRememberedValue(value$iv2);
                                                                }
                                                                $composer.endReplaceGroup();
                                                                Modifier modifierOnGloballyPositioned4 = OnGloballyPositionedModifierKt.onGloballyPositioned(companion4, (Function1) value$iv2);
                                                                $composer.startReplaceGroup(1229049713);
                                                                ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                invalid$iv9 = $composer.changed(childOpen$delegate);
                                                                it$iv11 = $composer.rememberedValue();
                                                                if (!invalid$iv9) {
                                                                }
                                                                Object value$iv213 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda12
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$43$lambda$39$lambda$38(childOpen$delegate);
                                                                    }
                                                                };
                                                                $composer.updateRememberedValue(value$iv213);
                                                                it$iv11 = value$iv213;
                                                                $composer.endReplaceGroup();
                                                                MinisTextKitGestureKt.MinisToolbarButton(str2, modifierOnGloballyPositioned4, (Function0) it$iv11, $composer, 48, 0);
                                                                if (invoke$lambda$57$lambda$43$lambda$31(childOpen$delegate)) {
                                                                    long jInvoke$lambda$57$lambda$43$lambda$35 = invoke$lambda$57$lambda$43$lambda$34(childAnchor$delegate);
                                                                    $composer.startReplaceGroup(1229053360);
                                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                    invalid$iv10 = $composer.changed(jInvoke$lambda$57$lambda$43$lambda$35);
                                                                    it$iv12 = $composer.rememberedValue();
                                                                    if (!invalid$iv10) {
                                                                    }
                                                                    Object value$iv214 = new SelectionOverflowPositionProvider(invoke$lambda$57$lambda$43$lambda$34(childAnchor$delegate), null);
                                                                    $composer.updateRememberedValue(value$iv214);
                                                                    it$iv12 = value$iv214;
                                                                    SelectionOverflowPositionProvider childProvider2 = (SelectionOverflowPositionProvider) it$iv12;
                                                                    $composer.endReplaceGroup();
                                                                    SelectionOverflowPositionProvider selectionOverflowPositionProvider4 = childProvider2;
                                                                    $composer.startReplaceGroup(1229062994);
                                                                    ComposerKt.sourceInformation($composer, "CC(remember):MinisTextKitGesture.kt#9igjgp");
                                                                    invalid$iv11 = $composer.changed(childOpen$delegate);
                                                                    it$iv13 = $composer.rememberedValue();
                                                                    if (!invalid$iv11) {
                                                                    }
                                                                    Object value$iv215 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$$ExternalSyntheticLambda13
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            return MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$43$lambda$42$lambda$41(childOpen$delegate);
                                                                        }
                                                                    };
                                                                    $composer.updateRememberedValue(value$iv215);
                                                                    it$iv13 = value$iv215;
                                                                    $composer.endReplaceGroup();
                                                                    AndroidPopup_androidKt.Popup(selectionOverflowPositionProvider4, (Function0) it$iv13, new PopupProperties(false, false, false, false, 14, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1221274923, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4
                                                                        @Override // kotlin.jvm.functions.Function2
                                                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                            invoke(composer, num.intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer $composer2, int $changed2) {
                                                                            ComposerKt.sourceInformation($composer2, "C1373@73285L11,1378@73599L11,1381@73764L1348,1371@73147L1965:MinisTextKitGesture.kt#6dln9g");
                                                                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventStart(1221274923, $changed2, -1, "com.openminis.app.ui.chat.MinisSelectionToolbarHost.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MinisTextKitGesture.kt:1371)");
                                                                                }
                                                                                RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10));
                                                                                long surfaceContainerHigh = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh();
                                                                                float fM7946constructorimpl = Dp.m7946constructorimpl(3);
                                                                                float fM7946constructorimpl2 = Dp.m7946constructorimpl(8);
                                                                                float fM7946constructorimpl3 = Dp.m7946constructorimpl((float) 0.5d);
                                                                                long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                                                                SurfaceKt.m3075SurfaceT9BRK9s(null, roundedCornerShapeM1200RoundedCornerShape0680j_4, surfaceContainerHigh, 0L, fM7946constructorimpl, fM7946constructorimpl2, BorderStrokeKt.m290BorderStrokecXLIe8U(fM7946constructorimpl3, Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(-433930512, true, new AnonymousClass1(item, childOpen$delegate), $composer2, 54), $composer2, 12804096, 9);
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventEnd();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                            $composer2.skipToGroupEnd();
                                                                        }

                                                                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4$1, reason: invalid class name */
                                                                        /* JADX INFO: compiled from: MinisTextKitGesture.kt */
                                                                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                                                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                                                            final /* synthetic */ MutableState<Boolean> $childOpen$delegate;
                                                                            final /* synthetic */ SelectionAction $item;

                                                                            AnonymousClass1(SelectionAction selectionAction, MutableState<Boolean> mutableState) {
                                                                                this.$item = selectionAction;
                                                                                this.$childOpen$delegate = mutableState;
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function2
                                                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                                                                invoke(composer, num.intValue());
                                                                                return Unit.INSTANCE;
                                                                            }

                                                                            /*  JADX ERROR: Method code generation error
                                                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01c7: CONSTRUCTOR (r0v24 'value$iv' java.lang.Object) = 
                                                                                  (r1v13 'child' com.openminis.app.ui.chat.SelectionAction A[D('child' com.openminis.app.ui.chat.SelectionAction), DONT_INLINE])
                                                                                  (r5v3 'mutableState' androidx.compose.runtime.MutableState<java.lang.Boolean> A[DONT_INLINE])
                                                                                 A[DECLARE_VAR, MD:(com.openminis.app.ui.chat.SelectionAction, androidx.compose.runtime.MutableState):void (m)] call: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4$1$$ExternalSyntheticLambda0.<init>(com.openminis.app.ui.chat.SelectionAction, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes22.dex
                                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                                                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                                                	... 30 more
                                                                                */
                                                                            public final void invoke(androidx.compose.runtime.Composer r56, int r57) {
                                                                                /*
                                                                                    Method dump skipped, instruction units count: 593
                                                                                    To view this dump add '--comments-level debug' option
                                                                                */
                                                                                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$8$1$1$1$4.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                                                            }

                                                                            /* JADX INFO: Access modifiers changed from: private */
                                                                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(SelectionAction $child, MutableState $childOpen$delegate) {
                                                                                MinisTextKitGestureKt.AnonymousClass8.AnonymousClass1.invoke$lambda$57$lambda$43$lambda$32($childOpen$delegate, false);
                                                                                $child.getOnClick().invoke();
                                                                                return Unit.INSTANCE;
                                                                            }
                                                                        }
                                                                    }, $composer, 54), $composer, 3456, 0);
                                                                }
                                                                $composer.endReplaceGroup();
                                                            }
                                                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                                            index$iv = index$iv3;
                                                            buttonStyle = buttonStyle3;
                                                            buttonPadPx = buttonPadPx;
                                                            toolbarMeasurer = toolbarMeasurer;
                                                            inlineCount = inlineCount;
                                                            inlineItems = inlineItems;
                                                            labelCopyAsRichText2 = labelCopyAsRichText2;
                                                        }
                                                    }
                                                }
                                            }

                                            private static final void invoke$lambda$57$toast(Context context, String msg) {
                                                Toast.makeText(context, msg, 0).show();
                                            }

                                            private static final String invoke$lambda$57$preview(String text) {
                                                if (text.length() <= 40) {
                                                    return text;
                                                }
                                                return StringsKt.take(text, 37) + ToolTextTail.ELLIPSIS;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$1$lambda$0(SelectionController selectionController, ClipboardManager clipboardManager, HapticFeedback hapticFeedback, Context context) {
                                                List list = null;
                                                Object[] objArr = 0;
                                                String strSelectedPlainText$default = SelectionController.selectedPlainText$default(selectionController, null, 1, null);
                                                if (strSelectedPlainText$default.length() > 0) {
                                                    clipboardManager.setText(new AnnotatedString(strSelectedPlainText$default, list, 2, objArr == true ? 1 : 0));
                                                    hapticFeedback.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5990getLongPress5zf0vsI());
                                                    String string = context.getString(R.string.selection_copied_toast, invoke$lambda$57$preview(strSelectedPlainText$default));
                                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                                    invoke$lambda$57$toast(context, string);
                                                }
                                                selectionController.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$3$lambda$2(SelectionController $controller, SelectionToolbarActions $actions) {
                                                String text = SelectionController.selectedPlainText$default($controller, null, 1, null);
                                                if (text.length() > 0) {
                                                    $actions.getOnAddToInput().invoke(text);
                                                }
                                                $controller.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$5$lambda$4(SelectionToolbarActions $actions, SelectionController $controller, Context $context, String $toastCopiedAsMarkdown) {
                                                String source;
                                                Function0<String> resolveSelectionMarkdown;
                                                if ($actions == null || (resolveSelectionMarkdown = $actions.getResolveSelectionMarkdown()) == null || (source = resolveSelectionMarkdown.invoke()) == null) {
                                                    source = SelectionController.selectedPlainText$default($controller, null, 1, null);
                                                }
                                                if (source.length() > 0) {
                                                    MarkdownClipboard.copyMarkdown$default(MarkdownClipboard.INSTANCE, $context, source, null, 4, null);
                                                    invoke$lambda$57$toast($context, $toastCopiedAsMarkdown);
                                                }
                                                $controller.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$7$lambda$6(SelectionToolbarActions $actions, SelectionController $controller, Context $context, String $toastCopiedAsRichText) {
                                                String source;
                                                Function0<String> resolveSelectionMarkdown;
                                                if ($actions == null || (resolveSelectionMarkdown = $actions.getResolveSelectionMarkdown()) == null || (source = resolveSelectionMarkdown.invoke()) == null) {
                                                    source = SelectionController.selectedPlainText$default($controller, null, 1, null);
                                                }
                                                if (source.length() > 0) {
                                                    MarkdownClipboard.copyRichText$default(MarkdownClipboard.INSTANCE, $context, source, null, 4, null);
                                                    invoke$lambda$57$toast($context, $toastCopiedAsRichText);
                                                }
                                                $controller.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$9$lambda$8(SelectionToolbarActions $actions, SelectionController $controller, Context $context, String $toastCopiedAsPlainText) {
                                                String source;
                                                Function0<String> resolveSelectionMarkdown;
                                                if ($actions == null || (resolveSelectionMarkdown = $actions.getResolveSelectionMarkdown()) == null || (source = resolveSelectionMarkdown.invoke()) == null) {
                                                    source = SelectionController.selectedPlainText$default($controller, null, 1, null);
                                                }
                                                if (source.length() > 0) {
                                                    MarkdownClipboard.copyPlain$default(MarkdownClipboard.INSTANCE, $context, source, null, 4, null);
                                                    invoke$lambda$57$toast($context, $toastCopiedAsPlainText);
                                                }
                                                $controller.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$15$lambda$14$lambda$11$lambda$10(SelectionController $controller, SelectionToolbarActions $actions) {
                                                String text = SelectionController.selectedPlainText$default($controller, null, 1, null);
                                                if (text.length() > 0) {
                                                    $actions.getOnReadAloud().invoke(text);
                                                }
                                                $controller.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$15$lambda$14$lambda$13$lambda$12(SelectionToolbarActions $actions, SelectionController $controller) {
                                                String source = $actions.getResolveSelectionMarkdown().invoke();
                                                if (source == null) {
                                                    source = SelectionController.selectedPlainText$default($controller, null, 1, null);
                                                }
                                                if (source.length() > 0) {
                                                    $actions.getOnReadFromStart().invoke(source);
                                                }
                                                $controller.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$17$lambda$16(SelectionController.TableActions $tableActions, SelectionController $controller) {
                                                $tableActions.getCopyTableMarkdown().invoke();
                                                $controller.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$19$lambda$18(SelectionController.TableActions $tableActions, SelectionController $controller) {
                                                $tableActions.getCopyTableImage().invoke();
                                                $controller.clearSelection();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$21$lambda$20(SelectionController $controller, SelectionToolbarActions $actions, String $ownerId) {
                                                $controller.clearSelection();
                                                $actions.getOnRegenerate().invoke($ownerId);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$23$lambda$22(SelectionController $controller, SelectionToolbarActions $actions, String $ownerId) {
                                                $controller.clearSelection();
                                                $actions.getOnDeleteMessage().invoke($ownerId);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$26$lambda$25$lambda$24(SelectionController $controller, SelectionToolbarActions $actions) {
                                                TextPosition start;
                                                TextShardId shard;
                                                String messageId = $controller.singleMessageId();
                                                if (messageId == null) {
                                                    TextSelection value = $controller.getSelection().getValue();
                                                    messageId = (value == null || (start = value.getStart()) == null || (shard = start.getShard()) == null) ? null : shard.getMessageId();
                                                }
                                                $controller.clearSelection();
                                                $actions.getOnShareChat().invoke(messageId);
                                                return Unit.INSTANCE;
                                            }

                                            private static final float invoke$lambda$57$buttonWidth(TextMeasurer toolbarMeasurer, TextStyle buttonStyle, float buttonPadPx, String label) {
                                                long arg0$iv = toolbarMeasurer.m7355measurewNUYSr0(label, (996 & 2) != 0 ? TextStyle.INSTANCE.getDefault() : buttonStyle, (996 & 4) != 0 ? TextOverflow.INSTANCE.m7853getClipgIe3tQ8() : 0, (996 & 8) != 0, (996 & 16) != 0 ? Integer.MAX_VALUE : 1, (996 & 32) != 0 ? ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null) : 0L, (996 & 64) != 0 ? toolbarMeasurer.defaultLayoutDirection : null, (996 & 128) != 0 ? toolbarMeasurer.defaultDensity : null, (996 & 256) != 0 ? toolbarMeasurer.defaultFontFamilyResolver : null, (996 & 512) != 0 ? false : false).getSize();
                                                return ((int) (arg0$iv >> 32)) + buttonPadPx;
                                            }

                                            private static final boolean invoke$lambda$57$lambda$43$lambda$31(MutableState<Boolean> mutableState) {
                                                MutableState<Boolean> $this$getValue$iv = mutableState;
                                                return $this$getValue$iv.getValue().booleanValue();
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final void invoke$lambda$57$lambda$43$lambda$32(MutableState<Boolean> mutableState, boolean z) {
                                                mutableState.setValue(Boolean.valueOf(z));
                                            }

                                            private static final long invoke$lambda$57$lambda$43$lambda$34(MutableState<Offset> mutableState) {
                                                MutableState<Offset> $this$getValue$iv = mutableState;
                                                return $this$getValue$iv.getValue().m4969unboximpl();
                                            }

                                            private static final void invoke$lambda$57$lambda$43$lambda$35(MutableState<Offset> mutableState, long j) {
                                                mutableState.setValue(Offset.m4948boximpl(j));
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$43$lambda$37$lambda$36(MutableState $childAnchor$delegate, LayoutCoordinates coords) {
                                                Intrinsics.checkNotNullParameter(coords, "coords");
                                                long pos = LayoutCoordinatesKt.positionOnScreen(coords);
                                                int bits$iv$iv$iv = (int) (pos >> 32);
                                                float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
                                                long arg0$iv = coords.mo6629getSizeYbymL2g();
                                                int $i$f$unpackInt1 = (int) (arg0$iv >> 32);
                                                float x$iv = fIntBitsToFloat + ($i$f$unpackInt1 / 2.0f);
                                                int bits$iv$iv$iv2 = (int) (pos & 4294967295L);
                                                float fIntBitsToFloat2 = Float.intBitsToFloat(bits$iv$iv$iv2);
                                                long arg0$iv2 = coords.mo6629getSizeYbymL2g();
                                                int $i$f$unpackInt2 = (int) (arg0$iv2 & 4294967295L);
                                                float y$iv = fIntBitsToFloat2 + $i$f$unpackInt2;
                                                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                                                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                                                invoke$lambda$57$lambda$43$lambda$35($childAnchor$delegate, Offset.m4951constructorimpl((v1$iv$iv << 32) | (4294967295L & v2$iv$iv)));
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$43$lambda$39$lambda$38(MutableState $childOpen$delegate) {
                                                invoke$lambda$57$lambda$43$lambda$32($childOpen$delegate, true);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$43$lambda$42$lambda$41(MutableState $childOpen$delegate) {
                                                invoke$lambda$57$lambda$43$lambda$32($childOpen$delegate, false);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final boolean invoke$lambda$57$lambda$45(MutableState<Boolean> mutableState) {
                                                MutableState<Boolean> $this$getValue$iv = mutableState;
                                                return $this$getValue$iv.getValue().booleanValue();
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final void invoke$lambda$57$lambda$46(MutableState<Boolean> mutableState, boolean z) {
                                                mutableState.setValue(Boolean.valueOf(z));
                                            }

                                            private static final long invoke$lambda$57$lambda$48(MutableState<Offset> mutableState) {
                                                MutableState<Offset> $this$getValue$iv = mutableState;
                                                return $this$getValue$iv.getValue().m4969unboximpl();
                                            }

                                            private static final void invoke$lambda$57$lambda$49(MutableState<Offset> mutableState, long j) {
                                                mutableState.setValue(Offset.m4948boximpl(j));
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$51$lambda$50(MutableState $overflowAnchor$delegate, LayoutCoordinates coords) {
                                                Intrinsics.checkNotNullParameter(coords, "coords");
                                                long pos = LayoutCoordinatesKt.positionOnScreen(coords);
                                                int bits$iv$iv$iv = (int) (pos >> 32);
                                                float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
                                                long arg0$iv = coords.mo6629getSizeYbymL2g();
                                                int $i$f$unpackInt1 = (int) (arg0$iv >> 32);
                                                float x$iv = fIntBitsToFloat + ($i$f$unpackInt1 / 2.0f);
                                                int bits$iv$iv$iv2 = (int) (pos & 4294967295L);
                                                float fIntBitsToFloat2 = Float.intBitsToFloat(bits$iv$iv$iv2);
                                                long arg0$iv2 = coords.mo6629getSizeYbymL2g();
                                                int $i$f$unpackInt2 = (int) (arg0$iv2 & 4294967295L);
                                                float y$iv = fIntBitsToFloat2 + $i$f$unpackInt2;
                                                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                                                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                                                invoke$lambda$57$lambda$49($overflowAnchor$delegate, Offset.m4951constructorimpl((v1$iv$iv << 32) | (4294967295L & v2$iv$iv)));
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$53$lambda$52(MutableState $overflowOpen$delegate) {
                                                invoke$lambda$57$lambda$46($overflowOpen$delegate, true);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$57$lambda$56$lambda$55(MutableState $overflowOpen$delegate) {
                                                invoke$lambda$57$lambda$46($overflowOpen$delegate, false);
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }, $composer2, 54), $composer2, 3504, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup3 != null) {
                                    final SelectionToolbarActions selectionToolbarActions5 = actions2;
                                    final Function0<Rect> function5 = function2;
                                    scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda10
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return MinisTextKitGestureKt.MinisSelectionToolbarHost$lambda$35(controller, selectionToolbarActions5, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            private static final TextSelection MinisSelectionToolbarHost$lambda$23(MutableState<TextSelection> mutableState) {
                                MutableState<TextSelection> $this$getValue$iv = mutableState;
                                return $this$getValue$iv.getValue();
                            }

                            public static final int inlineSelectionActionCount(List<Float> widths, float overflowWidth, float maxWidth, int cap) {
                                Intrinsics.checkNotNullParameter(widths, "widths");
                                int limit = Math.min(cap, widths.size());
                                int n = limit;
                                while (n > 0) {
                                    float needed = CollectionsKt.sumOfFloat(CollectionsKt.take(widths, n)) + (n < widths.size() ? overflowWidth : 0.0f);
                                    if (needed <= maxWidth) {
                                        return n;
                                    }
                                    n--;
                                }
                                return Math.min(1, widths.size());
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void MinisToolbarDivider(Composer $composer, final int $changed) {
                                Composer $composer2 = $composer.startRestartGroup(-311885574);
                                ComposerKt.sourceInformation($composer2, "C(MinisToolbarDivider)1613@86876L11,1608@86711L218:MinisTextKitGesture.kt#6dln9g");
                                if ($changed != 0 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-311885574, $changed, -1, "com.openminis.app.ui.chat.MinisToolbarDivider (MinisTextKitGesture.kt:1607)");
                                    }
                                    Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m892width3ABfNKs(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(8), 1, null), Dp.m7946constructorimpl((float) 0.5d)), 0.0f, 1, null);
                                    long jM2442getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
                                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxHeight$default, Color.m5201copywmQWz5c(jM2442getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM2442getOutlineVariant0d7_KjU) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM2442getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM2442getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM2442getOutlineVariant0d7_KjU) : 0.0f), null, 2, null), $composer2, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                } else {
                                    $composer2.skipToGroupEnd();
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return MinisTextKitGestureKt.MinisToolbarDivider$lambda$36($changed, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void MinisToolbarButton(final String label, Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
                                Modifier modifier2;
                                Modifier modifier3;
                                Composer $composer2 = $composer.startRestartGroup(1774334817);
                                ComposerKt.sourceInformation($composer2, "C(MinisToolbarButton)1625@87122L10,1626@87175L11,1623@87064L317:MinisTextKitGesture.kt#6dln9g");
                                int $dirty = $changed;
                                if ((i & 1) != 0) {
                                    $dirty |= 6;
                                } else if (($changed & 6) == 0) {
                                    $dirty |= $composer2.changed(label) ? 4 : 2;
                                }
                                int i2 = i & 2;
                                if (i2 != 0) {
                                    $dirty |= 48;
                                    modifier2 = modifier;
                                } else if (($changed & 48) == 0) {
                                    modifier2 = modifier;
                                    $dirty |= $composer2.changed(modifier2) ? 32 : 16;
                                } else {
                                    modifier2 = modifier;
                                }
                                if ((i & 4) != 0) {
                                    $dirty |= 384;
                                } else if (($changed & 384) == 0) {
                                    $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
                                }
                                if (($dirty & 147) == 146 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    modifier3 = modifier2;
                                } else {
                                    Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1774334817, $dirty, -1, "com.openminis.app.ui.chat.MinisToolbarButton (MinisTextKitGesture.kt:1622)");
                                    }
                                    TextKt.m3225Text4IGK_g(label, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifier4, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelLarge(), $composer2, $dirty & 14, 3456, 53240);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    modifier3 = modifier4;
                                }
                                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup != null) {
                                    final Modifier modifier5 = modifier3;
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return MinisTextKitGestureKt.MinisToolbarButton$lambda$37(label, modifier5, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                        }
