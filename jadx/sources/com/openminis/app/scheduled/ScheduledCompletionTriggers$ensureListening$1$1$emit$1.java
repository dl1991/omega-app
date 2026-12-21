package com.openminis.app.scheduled;

import androidx.core.view.MotionEventCompat;
import com.openminis.app.agent.jobs.AgentJobCompletion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScheduledCompletionTriggers.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.scheduled.ScheduledCompletionTriggers$ensureListening$1$1", f = "ScheduledCompletionTriggers.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "emit", n = {"c"}, s = {"L$0"})
final class ScheduledCompletionTriggers$ensureListening$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScheduledCompletionTriggers.AnonymousClass1.C02171<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ScheduledCompletionTriggers$ensureListening$1$1$emit$1(ScheduledCompletionTriggers.AnonymousClass1.C02171<? super T> c02171, Continuation<? super ScheduledCompletionTriggers$ensureListening$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c02171;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((AgentJobCompletion) null, (Continuation<? super Unit>) this);
    }
}
