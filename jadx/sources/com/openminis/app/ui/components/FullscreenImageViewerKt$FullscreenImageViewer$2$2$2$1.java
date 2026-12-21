package com.openminis.app.ui.components;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FullscreenImageViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FullscreenImageViewerKt$FullscreenImageViewer$2$2$2$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableFloatState $offsetX$delegate;
    final /* synthetic */ MutableFloatState $offsetY$delegate;
    final /* synthetic */ MutableFloatState $scale$delegate;
    final /* synthetic */ MutableState<Boolean> $showChrome$delegate;

    FullscreenImageViewerKt$FullscreenImageViewer$2$2$2$1(MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableFloatState mutableFloatState3, MutableState<Boolean> mutableState) {
        this.$scale$delegate = mutableFloatState;
        this.$offsetX$delegate = mutableFloatState2;
        this.$offsetY$delegate = mutableFloatState3;
        this.$showChrome$delegate = mutableState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final MutableFloatState mutableFloatState = this.$scale$delegate;
        final MutableFloatState mutableFloatState2 = this.$offsetX$delegate;
        final MutableFloatState mutableFloatState3 = this.$offsetY$delegate;
        Function1 function1 = new Function1() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$2$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FullscreenImageViewerKt$FullscreenImageViewer$2$2$2$1.invoke$lambda$0(mutableFloatState, mutableFloatState2, mutableFloatState3, (Offset) obj);
            }
        };
        final MutableState<Boolean> mutableState = this.$showChrome$delegate;
        Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$pointerInput, (13 & 1) != 0 ? null : function1, (13 & 2) != 0 ? null : null, (13 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (13 & 8) != 0 ? null : new Function1() { // from class: com.openminis.app.ui.components.FullscreenImageViewerKt$FullscreenImageViewer$2$2$2$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FullscreenImageViewerKt$FullscreenImageViewer$2$2$2$1.invoke$lambda$1(mutableState, (Offset) obj);
            }
        }, continuation);
        return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(MutableFloatState $scale$delegate, MutableFloatState $offsetX$delegate, MutableFloatState $offsetY$delegate, Offset it) {
        if (FullscreenImageViewerKt.AnonymousClass2.invoke$lambda$6($scale$delegate) > 1.0f) {
            $scale$delegate.setFloatValue(1.0f);
            $offsetX$delegate.setFloatValue(0.0f);
            $offsetY$delegate.setFloatValue(0.0f);
        } else {
            $scale$delegate.setFloatValue(2.5f);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(MutableState $showChrome$delegate, Offset it) {
        FullscreenImageViewerKt.AnonymousClass2.invoke$lambda$16($showChrome$delegate, !FullscreenImageViewerKt.AnonymousClass2.invoke$lambda$15($showChrome$delegate));
        return Unit.INSTANCE;
    }
}
