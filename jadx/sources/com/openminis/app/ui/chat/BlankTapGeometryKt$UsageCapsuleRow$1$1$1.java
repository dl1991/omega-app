package com.openminis.app.ui.chat;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: BlankTapGeometry.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BlankTapGeometryKt$UsageCapsuleRow$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ State<Function0<Unit>> $currentToggle$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    BlankTapGeometryKt$UsageCapsuleRow$1$1$1(State<? extends Function0<Unit>> state) {
        this.$currentToggle$delegate = state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(State $currentToggle$delegate, Offset it) {
        BlankTapGeometryKt.UsageCapsuleRow$lambda$1($currentToggle$delegate).invoke();
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final State<Function0<Unit>> state = this.$currentToggle$delegate;
        Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$pointerInput, (13 & 1) != 0 ? null : null, (13 & 2) != 0 ? null : null, (13 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (13 & 8) != 0 ? null : new Function1() { // from class: com.openminis.app.ui.chat.BlankTapGeometryKt$UsageCapsuleRow$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BlankTapGeometryKt$UsageCapsuleRow$1$1$1.invoke$lambda$0(state, (Offset) obj);
            }
        }, continuation);
        return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
    }
}
