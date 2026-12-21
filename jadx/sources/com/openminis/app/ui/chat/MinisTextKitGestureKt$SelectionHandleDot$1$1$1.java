package com.openminis.app.ui.chat;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class MinisTextKitGestureKt$SelectionHandleDot$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ long $anchorWindow;
    final /* synthetic */ SelectionController $controller;
    final /* synthetic */ SelectionController.Handle $handleKind;

    MinisTextKitGestureKt$SelectionHandleDot$1$1$1(long j, SelectionController selectionController, SelectionController.Handle handle) {
        this.$anchorWindow = j;
        this.$controller = selectionController;
        this.$handleKind = handle;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final Ref.LongRef dragTotal = new Ref.LongRef();
        dragTotal.element = Offset.INSTANCE.m4975getZeroF1C5BW0();
        final Ref.LongRef dragStartAnchor = new Ref.LongRef();
        dragStartAnchor.element = this.$anchorWindow;
        final SelectionController selectionController = this.$controller;
        final SelectionController.Handle handle = this.$handleKind;
        final long j = this.$anchorWindow;
        Function1 function1 = new Function1() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionHandleDot$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MinisTextKitGestureKt$SelectionHandleDot$1$1$1.invoke$lambda$0(dragStartAnchor, selectionController, handle, j, dragTotal, (Offset) obj);
            }
        };
        final SelectionController selectionController2 = this.$controller;
        Function0 function0 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionHandleDot$1$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MinisTextKitGestureKt$SelectionHandleDot$1$1$1.invoke$lambda$1(selectionController2);
            }
        };
        final SelectionController selectionController3 = this.$controller;
        Function0 function2 = new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionHandleDot$1$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MinisTextKitGestureKt$SelectionHandleDot$1$1$1.invoke$lambda$2(selectionController3);
            }
        };
        final SelectionController selectionController4 = this.$controller;
        final SelectionController.Handle handle2 = this.$handleKind;
        Object objDetectDragGestures = DragGestureDetectorKt.detectDragGestures($this$pointerInput, function1, function0, function2, new Function2() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionHandleDot$1$1$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MinisTextKitGestureKt$SelectionHandleDot$1$1$1.invoke$lambda$3(dragTotal, dragStartAnchor, selectionController4, handle2, (PointerInputChange) obj, (Offset) obj2);
            }
        }, continuation);
        return objDetectDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectDragGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Ref.LongRef $dragStartAnchor, SelectionController $controller, SelectionController.Handle $handleKind, long $anchorWindow, Ref.LongRef $dragTotal, Offset it) {
        Offset offsetM10809handleAnchorx9fifI = $controller.m10809handleAnchorx9fifI($handleKind);
        $dragStartAnchor.element = offsetM10809handleAnchorx9fifI != null ? offsetM10809handleAnchorx9fifI.m4969unboximpl() : $anchorWindow;
        $dragTotal.element = Offset.INSTANCE.m4975getZeroF1C5BW0();
        $controller.getDragIntent().setValue(new SelectionController.DragIntent($dragStartAnchor.element, $handleKind, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3(Ref.LongRef $dragTotal, Ref.LongRef $dragStartAnchor, SelectionController $controller, SelectionController.Handle $handleKind, PointerInputChange pointerInputChange, Offset delta) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<unused var>");
        $dragTotal.element = Offset.m4964plusMKHz9U($dragTotal.element, delta.m4969unboximpl());
        long windowPos = Offset.m4964plusMKHz9U($dragStartAnchor.element, $dragTotal.element);
        $controller.getDragIntent().setValue(new SelectionController.DragIntent(windowPos, $handleKind, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(SelectionController $controller) {
        $controller.getDragIntent().setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(SelectionController $controller) {
        $controller.getDragIntent().setValue(null);
        return Unit.INSTANCE;
    }
}
