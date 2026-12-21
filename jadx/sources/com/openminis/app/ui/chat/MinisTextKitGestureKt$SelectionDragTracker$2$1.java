package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.layout.LayoutCoordinates;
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
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$2$1", f = "MinisTextKitGesture.kt", i = {}, l = {556}, m = "invokeSuspend", n = {}, s = {})
final class MinisTextKitGestureKt$SelectionDragTracker$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SelectionController $controller;
    final /* synthetic */ Function0<LayoutCoordinates> $listRootCoordinates;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ boolean $reverseLayout;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MinisTextKitGestureKt$SelectionDragTracker$2$1(SelectionController selectionController, Function0<? extends LayoutCoordinates> function0, LazyListState lazyListState, boolean z, Continuation<? super MinisTextKitGestureKt$SelectionDragTracker$2$1> continuation) {
        super(2, continuation);
        this.$controller = selectionController;
        this.$listRootCoordinates = function0;
        this.$listState = lazyListState;
        this.$reverseLayout = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MinisTextKitGestureKt$SelectionDragTracker$2$1(this.$controller, this.$listRootCoordinates, this.$listState, this.$reverseLayout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MinisTextKitGestureKt$SelectionDragTracker$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final SelectionController selectionController = this.$controller;
                this.label = 1;
                if (SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(MinisTextKitGestureKt$SelectionDragTracker$2$1.invokeSuspend$lambda$0(selectionController));
                    }
                }).collect(new AnonymousClass2(this.$controller, this.$listRootCoordinates, this.$listState, this.$reverseLayout), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: MinisTextKitGesture.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2<T> implements FlowCollector {
        final /* synthetic */ SelectionController $controller;
        final /* synthetic */ Function0<LayoutCoordinates> $listRootCoordinates;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ boolean $reverseLayout;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(SelectionController selectionController, Function0<? extends LayoutCoordinates> function0, LazyListState lazyListState, boolean z) {
            this.$controller = selectionController;
            this.$listRootCoordinates = function0;
            this.$listState = lazyListState;
            this.$reverseLayout = z;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
            return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0053  */
        /* JADX WARN: Code duplicated, block: B:21:0x0069 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:25:0x00af  */
        /* JADX WARN: Code duplicated, block: B:28:0x00be A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00bf -> B:30:0x00c1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object emit(boolean r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$2$1.AnonymousClass2.emit(boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(SelectionController $controller) {
        return $controller.getDragIntent().getValue() != null;
    }
}
