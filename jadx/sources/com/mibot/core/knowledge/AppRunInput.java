package com.mibot.core.knowledge;

import com.mibot.core.agent.RunOutcome;
import com.mibot.core.agent.TaskState;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.ToolIndex;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppKnowledgeLearning.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/mibot/core/knowledge/AppRunInput;", "", "runId", "", "goal", "end", "Lcom/mibot/core/agent/TaskState;", "outcome", "Lcom/mibot/core/agent/RunOutcome;", "events", "", "Lcom/mibot/core/record/RunEvent;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/agent/TaskState;Lcom/mibot/core/agent/RunOutcome;Ljava/util/List;Lcom/mibot/core/tool/ToolIndex;)V", "getRunId", "()Ljava/lang/String;", "getGoal", "getEnd", "()Lcom/mibot/core/agent/TaskState;", "getOutcome", "()Lcom/mibot/core/agent/RunOutcome;", "getEvents", "()Ljava/util/List;", "getTools", "()Lcom/mibot/core/tool/ToolIndex;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppRunInput {
    private final TaskState end;
    private final List<RunEvent> events;
    private final String goal;
    private final RunOutcome outcome;
    private final String runId;
    private final ToolIndex tools;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppRunInput copy$default(AppRunInput appRunInput, String str, String str2, TaskState taskState, RunOutcome runOutcome, List list, ToolIndex toolIndex, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appRunInput.runId;
        }
        if ((i & 2) != 0) {
            str2 = appRunInput.goal;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            taskState = appRunInput.end;
        }
        TaskState taskState2 = taskState;
        if ((i & 8) != 0) {
            runOutcome = appRunInput.outcome;
        }
        RunOutcome runOutcome2 = runOutcome;
        if ((i & 16) != 0) {
            list = appRunInput.events;
        }
        List list2 = list;
        if ((i & 32) != 0) {
            toolIndex = appRunInput.tools;
        }
        return appRunInput.copy(str, str3, taskState2, runOutcome2, list2, toolIndex);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TaskState getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RunOutcome getOutcome() {
        return this.outcome;
    }

    public final List<RunEvent> component5() {
        return this.events;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ToolIndex getTools() {
        return this.tools;
    }

    public final AppRunInput copy(String runId, String goal, TaskState end, RunOutcome outcome, List<? extends RunEvent> events, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        return new AppRunInput(runId, goal, end, outcome, events, tools);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppRunInput)) {
            return false;
        }
        AppRunInput appRunInput = (AppRunInput) other;
        return Intrinsics.areEqual(this.runId, appRunInput.runId) && Intrinsics.areEqual(this.goal, appRunInput.goal) && Intrinsics.areEqual(this.end, appRunInput.end) && this.outcome == appRunInput.outcome && Intrinsics.areEqual(this.events, appRunInput.events) && Intrinsics.areEqual(this.tools, appRunInput.tools);
    }

    public int hashCode() {
        return (((((((((this.runId.hashCode() * 31) + this.goal.hashCode()) * 31) + this.end.hashCode()) * 31) + this.outcome.hashCode()) * 31) + this.events.hashCode()) * 31) + this.tools.hashCode();
    }

    public String toString() {
        return "AppRunInput(runId=" + this.runId + ", goal=" + this.goal + ", end=" + this.end + ", outcome=" + this.outcome + ", events=" + this.events + ", tools=" + this.tools + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppRunInput(String runId, String goal, TaskState end, RunOutcome outcome, List<? extends RunEvent> events, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.runId = runId;
        this.goal = goal;
        this.end = end;
        this.outcome = outcome;
        this.events = events;
        this.tools = tools;
    }

    public final TaskState getEnd() {
        return this.end;
    }

    public final List<RunEvent> getEvents() {
        return this.events;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final RunOutcome getOutcome() {
        return this.outcome;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final ToolIndex getTools() {
        return this.tools;
    }
}
