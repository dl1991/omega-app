package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.MinisTextKitGestureKt", f = "MinisTextKitGesture.kt", i = {0, 0}, l = {406}, m = "consumeUntilRelease-rnUCldI", n = {"$this$consumeUntilRelease_u2drnUCldI", "pointerId"}, s = {"L$0", "J$0"})
final class MinisTextKitGestureKt$consumeUntilRelease$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;

    MinisTextKitGestureKt$consumeUntilRelease$1(Continuation<? super MinisTextKitGestureKt$consumeUntilRelease$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MinisTextKitGestureKt.m10741consumeUntilReleasernUCldI(null, 0L, this);
    }
}
