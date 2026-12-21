package com.mibot.core.trace;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RunTrace.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.trace.RunTrace", f = "RunTrace.kt", i = {1, 1, 1}, l = {152, 157}, m = "modelCall$core", n = {"scope", "reply", NotificationCompat.CATEGORY_STATUS}, s = {"L$0", "L$1", "L$2"})
final class RunTrace$modelCall$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RunTrace this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTrace$modelCall$1(RunTrace runTrace, Continuation<? super RunTrace$modelCall$1> continuation) {
        super(continuation);
        this.this$0 = runTrace;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.modelCall$core(0, null, null, null, null, null, this);
    }
}
