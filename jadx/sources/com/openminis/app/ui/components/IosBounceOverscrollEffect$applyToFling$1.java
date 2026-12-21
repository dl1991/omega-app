package com.openminis.app.ui.components;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: IosBounceOverscrollEffect.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.components.IosBounceOverscrollEffect", f = "IosBounceOverscrollEffect.kt", i = {0}, l = {96, 100}, m = "applyToFling-BMRW4eQ", n = {"this"}, s = {"L$0"})
final class IosBounceOverscrollEffect$applyToFling$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ IosBounceOverscrollEffect this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IosBounceOverscrollEffect$applyToFling$1(IosBounceOverscrollEffect iosBounceOverscrollEffect, Continuation<? super IosBounceOverscrollEffect$applyToFling$1> continuation) {
        super(continuation);
        this.this$0 = iosBounceOverscrollEffect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo238applyToFlingBMRW4eQ(0L, null, this);
    }
}
