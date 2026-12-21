package com.mibot.core.run;

import androidx.core.view.MotionEventCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChannelGateway.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.run.ChannelGateway$start$1", f = "ChannelGateway.kt", i = {1, 1, 2, 2}, l = {22, 26, MotionEventCompat.AXIS_RELATIVE_Y, 29, 35}, m = "receive", n = {"this", "input", "this", "input"}, s = {"L$0", "L$1", "L$0", "L$1"})
final class ChannelGateway$start$1$receive$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChannelGateway.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelGateway$start$1$receive$1(ChannelGateway.AnonymousClass1 anonymousClass1, Continuation<? super ChannelGateway$start$1$receive$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.receive(null, this);
    }
}
