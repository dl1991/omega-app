package com.openminis.app.mibot.queue;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRunQueue.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000eHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010#Jz\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\bHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#¨\u00067"}, d2 = {"Lcom/openminis/app/mibot/queue/TaskRun;", "", "id", "", "goal", "kind", "Lcom/openminis/app/mibot/queue/TaskKind;", "priority", "", "state", "Lcom/openminis/app/mibot/queue/TaskRunState;", "breakpoint", "runId", "createdAt", "", "startedAt", "doneAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/queue/TaskKind;ILcom/openminis/app/mibot/queue/TaskRunState;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getGoal", "getKind", "()Lcom/openminis/app/mibot/queue/TaskKind;", "getPriority", "()I", "getState", "()Lcom/openminis/app/mibot/queue/TaskRunState;", "getBreakpoint", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRunId", "getCreatedAt", "()J", "getStartedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDoneAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/queue/TaskKind;ILcom/openminis/app/mibot/queue/TaskRunState;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;)Lcom/openminis/app/mibot/queue/TaskRun;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TaskRun {
    public static final int $stable = 0;
    private final Integer breakpoint;
    private final long createdAt;
    private final Long doneAt;
    private final String goal;
    private final String id;
    private final TaskKind kind;
    private final int priority;
    private final String runId;
    private final Long startedAt;
    private final TaskRunState state;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getDoneAt() {
        return this.doneAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TaskKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TaskRunState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getBreakpoint() {
        return this.breakpoint;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getStartedAt() {
        return this.startedAt;
    }

    public final TaskRun copy(String id, String goal, TaskKind kind, int priority, TaskRunState state, Integer breakpoint, String runId, long createdAt, Long startedAt, Long doneAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(state, "state");
        return new TaskRun(id, goal, kind, priority, state, breakpoint, runId, createdAt, startedAt, doneAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskRun)) {
            return false;
        }
        TaskRun taskRun = (TaskRun) other;
        return Intrinsics.areEqual(this.id, taskRun.id) && Intrinsics.areEqual(this.goal, taskRun.goal) && this.kind == taskRun.kind && this.priority == taskRun.priority && this.state == taskRun.state && Intrinsics.areEqual(this.breakpoint, taskRun.breakpoint) && Intrinsics.areEqual(this.runId, taskRun.runId) && this.createdAt == taskRun.createdAt && Intrinsics.areEqual(this.startedAt, taskRun.startedAt) && Intrinsics.areEqual(this.doneAt, taskRun.doneAt);
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + this.goal.hashCode()) * 31) + this.kind.hashCode()) * 31) + Integer.hashCode(this.priority)) * 31) + this.state.hashCode()) * 31) + (this.breakpoint == null ? 0 : this.breakpoint.hashCode())) * 31) + (this.runId == null ? 0 : this.runId.hashCode())) * 31) + Long.hashCode(this.createdAt)) * 31) + (this.startedAt == null ? 0 : this.startedAt.hashCode())) * 31) + (this.doneAt != null ? this.doneAt.hashCode() : 0);
    }

    public String toString() {
        return "TaskRun(id=" + this.id + ", goal=" + this.goal + ", kind=" + this.kind + ", priority=" + this.priority + ", state=" + this.state + ", breakpoint=" + this.breakpoint + ", runId=" + this.runId + ", createdAt=" + this.createdAt + ", startedAt=" + this.startedAt + ", doneAt=" + this.doneAt + ")";
    }

    public TaskRun(String id, String goal, TaskKind kind, int priority, TaskRunState state, Integer breakpoint, String runId, long createdAt, Long startedAt, Long doneAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = id;
        this.goal = goal;
        this.kind = kind;
        this.priority = priority;
        this.state = state;
        this.breakpoint = breakpoint;
        this.runId = runId;
        this.createdAt = createdAt;
        this.startedAt = startedAt;
        this.doneAt = doneAt;
    }

    public /* synthetic */ TaskRun(String str, String str2, TaskKind taskKind, int i, TaskRunState taskRunState, Integer num, String str3, long j, Long l, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i2 & 4) != 0 ? TaskKind.CHAT : taskKind, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? TaskRunState.QUEUED : taskRunState, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : str3, (i2 & 128) != 0 ? System.currentTimeMillis() : j, (i2 & 256) != 0 ? null : l, (i2 & 512) != 0 ? null : l2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final TaskKind getKind() {
        return this.kind;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final TaskRunState getState() {
        return this.state;
    }

    public final Integer getBreakpoint() {
        return this.breakpoint;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Long getStartedAt() {
        return this.startedAt;
    }

    public final Long getDoneAt() {
        return this.doneAt;
    }
}
