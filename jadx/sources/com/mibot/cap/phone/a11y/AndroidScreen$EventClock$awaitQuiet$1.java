package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$EventClock", f = "AndroidScreen.kt", i = {0, 0, 0}, l = {2194}, m = "awaitQuiet", n = {"this", "quietMs", "deadline"}, s = {"L$0", "J$0", "J$1"})
final class AndroidScreen$EventClock$awaitQuiet$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidScreen.EventClock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$EventClock$awaitQuiet$1(AndroidScreen.EventClock eventClock, Continuation<? super AndroidScreen$EventClock$awaitQuiet$1> continuation) {
        super(continuation);
        this.this$0 = eventClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitQuiet(0L, 0L, this);
    }
}
