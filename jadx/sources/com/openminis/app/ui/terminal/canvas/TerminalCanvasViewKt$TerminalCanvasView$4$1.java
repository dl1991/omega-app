package com.openminis.app.ui.terminal.canvas;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TerminalCanvasView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class TerminalCanvasViewKt$TerminalCanvasView$4$1 implements PointerInputEventHandler {
    final /* synthetic */ Function0<Unit> $onTap;

    TerminalCanvasViewKt$TerminalCanvasView$4$1(Function0<Unit> function0) {
        this.$onTap = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Function0 $onTap, Offset it) {
        $onTap.invoke();
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final Function0<Unit> function0 = this.$onTap;
        Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$pointerInput, (13 & 1) != 0 ? null : null, (13 & 2) != 0 ? null : null, (13 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (13 & 8) != 0 ? null : new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$4$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TerminalCanvasViewKt$TerminalCanvasView$4$1.invoke$lambda$0(function0, (Offset) obj);
            }
        }, continuation);
        return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
    }
}
