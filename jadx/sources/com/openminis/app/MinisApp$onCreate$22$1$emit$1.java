package com.openminis.app;

import com.openminis.app.scheduled.ScheduledWait;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MinisApp.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.MinisApp$onCreate$22$1", f = "MinisApp.kt", i = {0}, l = {937}, m = "emit", n = {"wait"}, s = {"L$0"})
final class MinisApp$onCreate$22$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MinisApp.AnonymousClass22.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MinisApp$onCreate$22$1$emit$1(MinisApp.AnonymousClass22.AnonymousClass1<? super T> anonymousClass1, Continuation<? super MinisApp$onCreate$22$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((ScheduledWait) null, (Continuation<? super Unit>) this);
    }
}
