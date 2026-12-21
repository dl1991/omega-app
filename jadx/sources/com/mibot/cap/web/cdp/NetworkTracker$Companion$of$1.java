package com.mibot.cap.web.cdp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: NetworkTracker.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.cdp.NetworkTracker$Companion", f = "NetworkTracker.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {169, 151}, m = "of", n = {"tab", "clock", "session", "$this$withLock_u24default$iv", "tab", "$this$withLock_u24default$iv", "t"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
final class NetworkTracker$Companion$of$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NetworkTracker.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NetworkTracker$Companion$of$1(NetworkTracker.Companion companion, Continuation<? super NetworkTracker$Companion$of$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.of(null, null, this);
    }
}
