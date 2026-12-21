package com.openminis.app.ui.terminal.canvas;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TerminalCanvasView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class TerminalCanvasViewKt$TerminalCanvasView$3$1 implements PointerInputEventHandler {
    final /* synthetic */ Function1<Float, Boolean> $applyScroll;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<Float> $scrollAccumPx;

    /* JADX WARN: Multi-variable type inference failed */
    TerminalCanvasViewKt$TerminalCanvasView$3$1(MutableState<Float> mutableState, CoroutineScope coroutineScope, Function1<? super Float, Boolean> function1) {
        this.$scrollAccumPx = mutableState;
        this.$scope = coroutineScope;
        this.$applyScroll = function1;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final VelocityTracker tracker = new VelocityTracker();
        final MutableState<Float> mutableState = this.$scrollAccumPx;
        Function1 function1 = new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TerminalCanvasViewKt$TerminalCanvasView$3$1.invoke$lambda$0(tracker, mutableState, (Offset) obj);
            }
        };
        final CoroutineScope coroutineScope = this.$scope;
        final Function1<Float, Boolean> function2 = this.$applyScroll;
        Function0 function0 = new Function0() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$3$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TerminalCanvasViewKt$TerminalCanvasView$3$1.invoke$lambda$1(tracker, coroutineScope, function2);
            }
        };
        Function0 function3 = new Function0() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$3$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TerminalCanvasViewKt$TerminalCanvasView$3$1.invoke$lambda$2(tracker);
            }
        };
        final Function1<Float, Boolean> function4 = this.$applyScroll;
        Object objDetectVerticalDragGestures = DragGestureDetectorKt.detectVerticalDragGestures($this$pointerInput, function1, function0, function3, new Function2() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$3$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TerminalCanvasViewKt$TerminalCanvasView$3$1.invoke$lambda$3(tracker, function4, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation);
        return objDetectVerticalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectVerticalDragGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(VelocityTracker $tracker, MutableState $scrollAccumPx, Offset it) {
        $tracker.resetTracking();
        $scrollAccumPx.setValue(Float.valueOf(0.0f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(VelocityTracker $tracker, CoroutineScope $scope, Function1 $applyScroll) {
        float velocity = Velocity.m8185getYimpl($tracker.m6591calculateVelocity9UxMQ8M());
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1(velocity, $applyScroll, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(VelocityTracker $tracker) {
        $tracker.resetTracking();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3(VelocityTracker $tracker, Function1 $applyScroll, PointerInputChange change, float dragAmount) {
        Intrinsics.checkNotNullParameter(change, "change");
        $tracker.m6590addPositionUv8p0NA(change.getUptimeMillis(), change.getPosition());
        $applyScroll.invoke(Float.valueOf(dragAmount));
        return Unit.INSTANCE;
    }
}
