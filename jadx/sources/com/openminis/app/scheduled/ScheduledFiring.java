package com.openminis.app.scheduled;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledWait.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledFiring;", "", "sessionId", "", "taskId", "runCounter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getTaskId", "getRunCounter", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScheduledFiring {
    public static final int $stable = 0;
    private final String runCounter;
    private final String sessionId;
    private final String taskId;

    public static /* synthetic */ ScheduledFiring copy$default(ScheduledFiring scheduledFiring, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scheduledFiring.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = scheduledFiring.taskId;
        }
        if ((i & 4) != 0) {
            str3 = scheduledFiring.runCounter;
        }
        return scheduledFiring.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRunCounter() {
        return this.runCounter;
    }

    public final ScheduledFiring copy(String sessionId, String taskId, String runCounter) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(runCounter, "runCounter");
        return new ScheduledFiring(sessionId, taskId, runCounter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduledFiring)) {
            return false;
        }
        ScheduledFiring scheduledFiring = (ScheduledFiring) other;
        return Intrinsics.areEqual(this.sessionId, scheduledFiring.sessionId) && Intrinsics.areEqual(this.taskId, scheduledFiring.taskId) && Intrinsics.areEqual(this.runCounter, scheduledFiring.runCounter);
    }

    public int hashCode() {
        return (((this.sessionId.hashCode() * 31) + this.taskId.hashCode()) * 31) + this.runCounter.hashCode();
    }

    public String toString() {
        return "ScheduledFiring(sessionId=" + this.sessionId + ", taskId=" + this.taskId + ", runCounter=" + this.runCounter + ")";
    }

    public ScheduledFiring(String sessionId, String taskId, String runCounter) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(runCounter, "runCounter");
        this.sessionId = sessionId;
        this.taskId = taskId;
        this.runCounter = runCounter;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getRunCounter() {
        return this.runCounter;
    }
}
