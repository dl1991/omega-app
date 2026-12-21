package com.openminis.app.ui.chat;

import androidx.compose.runtime.SnapshotStateKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
@DebugMetadata(c = "com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$1$1", f = "MinisTextKitGesture.kt", i = {}, l = {542}, m = "invokeSuspend", n = {}, s = {})
final class MinisTextKitGestureKt$SelectionDragTracker$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SelectionController $controller;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MinisTextKitGestureKt$SelectionDragTracker$1$1(SelectionController selectionController, Continuation<? super MinisTextKitGestureKt$SelectionDragTracker$1$1> continuation) {
        super(2, continuation);
        this.$controller = selectionController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MinisTextKitGestureKt$SelectionDragTracker$1$1(this.$controller, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MinisTextKitGestureKt$SelectionDragTracker$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final SelectionController selectionController = this.$controller;
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MinisTextKitGestureKt$SelectionDragTracker$1$1.invokeSuspend$lambda$0(selectionController);
                    }
                });
                final SelectionController selectionController2 = this.$controller;
                this.label = 1;
                if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$1$1.2

                    /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$1$1$2$WhenMappings */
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

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((SelectionController.DragIntent) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(SelectionController.DragIntent intent, Continuation<? super Unit> continuation) {
                        TextPosition target;
                        if (intent != null && (target = selectionController2.m10810hitTestk4lQ0M(intent.m10816getPointF1C5BW0())) != null) {
                            switch (WhenMappings.$EnumSwitchMapping$0[intent.getHandle().ordinal()]) {
                                case 1:
                                    selectionController2.replaceStart(target);
                                    break;
                                case 2:
                                    selectionController2.replaceEnd(target);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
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
    public static final SelectionController.DragIntent invokeSuspend$lambda$0(SelectionController $controller) {
        return $controller.getDragIntent().getValue();
    }
}
