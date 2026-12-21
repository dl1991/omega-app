package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.userscreen.UserScreenMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearnGate.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ0\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/agent/LearnGate;", "", "<init>", "()V", "done", "", "end", "Lcom/mibot/core/agent/TaskState;", "outcome", "Lcom/mibot/core/agent/RunOutcome;", "shouldSaveRoute", "routesOn", "runId", "", "goal", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LearnGate {
    public static final LearnGate INSTANCE = new LearnGate();

    private LearnGate() {
    }

    public final boolean done(TaskState end, RunOutcome outcome) {
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        return (end instanceof TaskState.Succeeded) && outcome == RunOutcome.Done && ((TaskState.Succeeded) end).getUnconfirmed().isEmpty() && !((TaskState.Succeeded) end).getDoubtful();
    }

    public final boolean shouldSaveRoute(boolean routesOn, TaskState end, RunOutcome outcome, String runId, String goal) {
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(goal, "goal");
        return routesOn && done(end, outcome) && runId != null && !UserScreenMessage.INSTANCE.has(goal);
    }
}
