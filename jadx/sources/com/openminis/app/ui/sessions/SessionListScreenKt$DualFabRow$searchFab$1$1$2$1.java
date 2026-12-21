package com.openminis.app.ui.sessions;

import android.content.SharedPreferences;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.openminis.app.sandbox.ContainerDns;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$DualFabRow$searchFab$1$1$2$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Boolean> $isSwapped$delegate;
    final /* synthetic */ SharedPreferences $prefs;
    final /* synthetic */ MutableFloatState $searchDragX$delegate;
    final /* synthetic */ float $swapThreshold;

    SessionListScreenKt$DualFabRow$searchFab$1$1$2$1(float f, SharedPreferences sharedPreferences, MutableFloatState mutableFloatState, MutableState<Boolean> mutableState) {
        this.$swapThreshold = f;
        this.$prefs = sharedPreferences;
        this.$searchDragX$delegate = mutableFloatState;
        this.$isSwapped$delegate = mutableState;
    }

    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final float f = this.$swapThreshold;
        final SharedPreferences sharedPreferences = this.$prefs;
        final MutableFloatState mutableFloatState = this.$searchDragX$delegate;
        final MutableState<Boolean> mutableState = this.$isSwapped$delegate;
        Function0 function0 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$searchFab$1$1$2$1$$ExternalSyntheticLambda0
            public final Object invoke() {
                return SessionListScreenKt$DualFabRow$searchFab$1$1$2$1.invoke$lambda$0(f, sharedPreferences, mutableFloatState, mutableState);
            }
        };
        final MutableFloatState mutableFloatState2 = this.$searchDragX$delegate;
        Function0 function1 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$searchFab$1$1$2$1$$ExternalSyntheticLambda1
            public final Object invoke() {
                return SessionListScreenKt$DualFabRow$searchFab$1$1$2$1.invoke$lambda$1(mutableFloatState2);
            }
        };
        final MutableFloatState mutableFloatState3 = this.$searchDragX$delegate;
        Object objDetectHorizontalDragGestures$default = DragGestureDetectorKt.detectHorizontalDragGestures$default($this$pointerInput, (Function1) null, function0, function1, new Function2() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$searchFab$1$1$2$1$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2) {
                return SessionListScreenKt$DualFabRow$searchFab$1$1$2$1.invoke$lambda$2(mutableFloatState3, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation, 1, (Object) null);
        return objDetectHorizontalDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(float $swapThreshold, SharedPreferences $prefs, MutableFloatState $searchDragX$delegate, MutableState $isSwapped$delegate) {
        if (Math.abs(SessionListScreenKt.DualFabRow$lambda$208($searchDragX$delegate)) > $swapThreshold) {
            SessionListScreenKt.DualFabRow$lambda$201($isSwapped$delegate, !SessionListScreenKt.DualFabRow$lambda$200($isSwapped$delegate));
            $prefs.edit().putBoolean("fab_swapped", SessionListScreenKt.DualFabRow$lambda$200($isSwapped$delegate)).apply();
        }
        $searchDragX$delegate.setFloatValue(0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(MutableFloatState $searchDragX$delegate) {
        $searchDragX$delegate.setFloatValue(0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(MutableFloatState $searchDragX$delegate, PointerInputChange pointerInputChange, float dragAmount) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<unused var>");
        $searchDragX$delegate.setFloatValue(SessionListScreenKt.DualFabRow$lambda$208($searchDragX$delegate) + dragAmount);
        return Unit.INSTANCE;
    }
}
