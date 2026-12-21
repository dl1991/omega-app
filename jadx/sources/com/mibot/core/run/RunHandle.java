package com.mibot.core.run;

import com.mibot.core.agent.TaskState;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RunHandle.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B=\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\u001dJ\u000e\u0010\"\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010#J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/mibot/core/run/RunHandle;", "", "spec", "Lcom/mibot/core/run/RunSpec;", "inbox", "Lcom/mibot/core/run/RunInbox;", "events", "Lcom/mibot/core/run/RunEventBus;", "phaseState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/core/run/RunPhase;", "completion", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/mibot/core/agent/TaskState;", "<init>", "(Lcom/mibot/core/run/RunSpec;Lcom/mibot/core/run/RunInbox;Lcom/mibot/core/run/RunEventBus;Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/CompletableDeferred;)V", "getSpec", "()Lcom/mibot/core/run/RunSpec;", "getEvents", "()Lcom/mibot/core/run/RunEventBus;", "id", "Lcom/mibot/core/run/RunId;", "getId-EeC5-jE", "()Ljava/lang/String;", "phase", "Lkotlinx/coroutines/flow/StateFlow;", "getPhase", "()Lkotlinx/coroutines/flow/StateFlow;", "send", "Lcom/mibot/core/run/InputReceipt;", "input", "Lcom/mibot/core/run/RunInput;", "(Lcom/mibot/core/run/RunInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextTaskMessages", "", "Lcom/mibot/core/run/RunInbox$UserSteer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunHandle {
    private final CompletableDeferred<TaskState> completion;
    private final RunEventBus events;
    private final RunInbox inbox;
    private final MutableStateFlow<RunPhase> phaseState;
    private final RunSpec spec;

    public RunHandle(RunSpec spec, RunInbox inbox, RunEventBus events, MutableStateFlow<RunPhase> phaseState, CompletableDeferred<TaskState> completion) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(inbox, "inbox");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(phaseState, "phaseState");
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.spec = spec;
        this.inbox = inbox;
        this.events = events;
        this.phaseState = phaseState;
        this.completion = completion;
    }

    public final RunSpec getSpec() {
        return this.spec;
    }

    public final RunEventBus getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: getId-EeC5-jE, reason: not valid java name */
    public final String m8823getIdEeC5jE() {
        return this.spec.m8835getIdEeC5jE();
    }

    public final StateFlow<RunPhase> getPhase() {
        return this.phaseState;
    }

    public final Object send(RunInput input, Continuation<? super InputReceipt> continuation) {
        return this.inbox.send(input, continuation);
    }

    public final InputReceipt cancel() {
        return this.inbox.cancel();
    }

    public final Object await(Continuation<? super TaskState> continuation) {
        return this.completion.await(continuation);
    }

    public final List<RunInbox.UserSteer> nextTaskMessages() {
        return this.inbox.nextTaskMessages();
    }
}
