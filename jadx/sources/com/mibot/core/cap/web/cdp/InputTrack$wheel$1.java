package com.mibot.core.cap.web.cdp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.InputTrack", f = "CdpInput.kt", i = {0, 0, 0}, l = {102}, m = "wheel$core", n = {"this", "x", "y"}, s = {"L$0", "D$0", "D$1"})
final class InputTrack$wheel$1 extends ContinuationImpl {
    double D$0;
    double D$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InputTrack this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InputTrack$wheel$1(InputTrack inputTrack, Continuation<? super InputTrack$wheel$1> continuation) {
        super(continuation);
        this.this$0 = inputTrack;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.wheel$core(0.0d, 0.0d, 0.0d, this);
    }
}
