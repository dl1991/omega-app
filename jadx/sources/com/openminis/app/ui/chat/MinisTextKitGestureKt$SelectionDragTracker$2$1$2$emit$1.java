package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.MinisTextKitGestureKt$SelectionDragTracker$2$1$2", f = "MinisTextKitGesture.kt", i = {0}, l = {571}, m = "emit", n = {"this"}, s = {"L$0"})
final class MinisTextKitGestureKt$SelectionDragTracker$2$1$2$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MinisTextKitGestureKt$SelectionDragTracker$2$1.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MinisTextKitGestureKt$SelectionDragTracker$2$1$2$emit$1(MinisTextKitGestureKt$SelectionDragTracker$2$1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super MinisTextKitGestureKt$SelectionDragTracker$2$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(false, (Continuation<? super Unit>) this);
    }
}
