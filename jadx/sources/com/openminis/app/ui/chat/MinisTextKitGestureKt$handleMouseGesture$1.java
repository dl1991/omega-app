package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MinisTextKitGesture.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.MinisTextKitGestureKt", f = "MinisTextKitGesture.kt", i = {2, 2, 2, 2, 2, 2, 2, 2}, l = {324, 338, 352}, m = "handleMouseGesture-zivDsmU", n = {"$this$handleMouseGesture_u2dzivDsmU", "controller", "down", "rootCoordinates", "downLocal", "downWindowPoint", "touchSlopPx", "dragging"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "F$0", "I$0"})
final class MinisTextKitGestureKt$handleMouseGesture$1 extends ContinuationImpl {
    float F$0;
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    MinisTextKitGestureKt$handleMouseGesture$1(Continuation<? super MinisTextKitGestureKt$handleMouseGesture$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MinisTextKitGestureKt.m10743handleMouseGesturezivDsmU(null, null, null, 0L, 0L, null, 0.0f, 0L, 0L, 0L, this);
    }
}
