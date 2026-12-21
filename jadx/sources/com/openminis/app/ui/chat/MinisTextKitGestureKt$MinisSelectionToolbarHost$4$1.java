package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1", f = "MinisTextKitGesture.kt", i = {}, l = {951}, m = "invokeSuspend", n = {}, s = {})
final class MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SelectionController $controller;
    final /* synthetic */ MutableState<SelectionController.Handle> $lastDraggedHandle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1(SelectionController selectionController, MutableState<SelectionController.Handle> mutableState, Continuation<? super MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1> continuation) {
        super(2, continuation);
        this.$controller = selectionController;
        this.$lastDraggedHandle = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1(this.$controller, this.$lastDraggedHandle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final SelectionController selectionController = this.$controller;
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1.invokeSuspend$lambda$0(selectionController);
                    }
                });
                final MutableState<SelectionController.Handle> mutableState = this.$lastDraggedHandle;
                this.label = 1;
                if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$MinisSelectionToolbarHost$4$1.2
                    public final Object emit(SelectionController.Handle h, Continuation<? super Unit> continuation) {
                        if (h != null) {
                            mutableState.setValue(h);
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((SelectionController.Handle) value, (Continuation<? super Unit>) $completion);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectionController.Handle invokeSuspend$lambda$0(SelectionController $controller) {
        SelectionController.DragIntent value = $controller.getDragIntent().getValue();
        if (value != null) {
            return value.getHandle();
        }
        return null;
    }
}
