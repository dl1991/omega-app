package com.openminis.app.scheduled;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledWait.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JP\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006#"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledWait;", "", "sessionId", "", "taskId", "label", "nextRunMs", "", "runCounter", "chatTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getTaskId", "getLabel", "getNextRunMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRunCounter", "getChatTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/openminis/app/scheduled/ScheduledWait;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScheduledWait {
    public static final int $stable = 0;
    private final String chatTitle;
    private final String label;
    private final Long nextRunMs;
    private final String runCounter;
    private final String sessionId;
    private final String taskId;

    public static /* synthetic */ ScheduledWait copy$default(ScheduledWait scheduledWait, String str, String str2, String str3, Long l, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scheduledWait.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = scheduledWait.taskId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = scheduledWait.label;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            l = scheduledWait.nextRunMs;
        }
        Long l2 = l;
        if ((i & 16) != 0) {
            str4 = scheduledWait.runCounter;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = scheduledWait.chatTitle;
        }
        return scheduledWait.copy(str, str6, str7, l2, str8, str5);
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
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getNextRunMs() {
        return this.nextRunMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRunCounter() {
        return this.runCounter;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChatTitle() {
        return this.chatTitle;
    }

    public final ScheduledWait copy(String sessionId, String taskId, String label, Long nextRunMs, String runCounter, String chatTitle) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(label, "label");
        return new ScheduledWait(sessionId, taskId, label, nextRunMs, runCounter, chatTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduledWait)) {
            return false;
        }
        ScheduledWait scheduledWait = (ScheduledWait) other;
        return Intrinsics.areEqual(this.sessionId, scheduledWait.sessionId) && Intrinsics.areEqual(this.taskId, scheduledWait.taskId) && Intrinsics.areEqual(this.label, scheduledWait.label) && Intrinsics.areEqual(this.nextRunMs, scheduledWait.nextRunMs) && Intrinsics.areEqual(this.runCounter, scheduledWait.runCounter) && Intrinsics.areEqual(this.chatTitle, scheduledWait.chatTitle);
    }

    public int hashCode() {
        return (((((((((this.sessionId.hashCode() * 31) + this.taskId.hashCode()) * 31) + this.label.hashCode()) * 31) + (this.nextRunMs == null ? 0 : this.nextRunMs.hashCode())) * 31) + (this.runCounter == null ? 0 : this.runCounter.hashCode())) * 31) + (this.chatTitle != null ? this.chatTitle.hashCode() : 0);
    }

    public String toString() {
        return "ScheduledWait(sessionId=" + this.sessionId + ", taskId=" + this.taskId + ", label=" + this.label + ", nextRunMs=" + this.nextRunMs + ", runCounter=" + this.runCounter + ", chatTitle=" + this.chatTitle + ")";
    }

    public ScheduledWait(String sessionId, String taskId, String label, Long nextRunMs, String runCounter, String chatTitle) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(label, "label");
        this.sessionId = sessionId;
        this.taskId = taskId;
        this.label = label;
        this.nextRunMs = nextRunMs;
        this.runCounter = runCounter;
        this.chatTitle = chatTitle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ScheduledWait(String str, String str2, String str3, Long l, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        if ((i & 32) == 0) {
            str6 = str5;
        } else {
            str6 = null;
        }
        this(str, str2, str3, l, str4, str6);
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Long getNextRunMs() {
        return this.nextRunMs;
    }

    public final String getRunCounter() {
        return this.runCounter;
    }

    public final String getChatTitle() {
        return this.chatTitle;
    }
}
