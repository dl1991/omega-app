package com.mibot.core.remote;

import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunSummary;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunRecordExport.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/mibot/core/remote/RunExportRecord;", "", "taskId", "", "conversationId", "runId", ShellService.KEY_COPY_SUMMARY, "Lcom/mibot/core/record/RunSummary;", "events", "", "Lcom/mibot/core/record/RunEvent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/record/RunSummary;Ljava/util/List;)V", "getTaskId", "()Ljava/lang/String;", "getConversationId", "getRunId", "getSummary", "()Lcom/mibot/core/record/RunSummary;", "getEvents", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RunExportRecord {
    private final String conversationId;
    private final List<RunEvent> events;
    private final String runId;
    private final RunSummary summary;
    private final String taskId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RunExportRecord copy$default(RunExportRecord runExportRecord, String str, String str2, String str3, RunSummary runSummary, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = runExportRecord.taskId;
        }
        if ((i & 2) != 0) {
            str2 = runExportRecord.conversationId;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = runExportRecord.runId;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            runSummary = runExportRecord.summary;
        }
        RunSummary runSummary2 = runSummary;
        if ((i & 16) != 0) {
            list = runExportRecord.events;
        }
        return runExportRecord.copy(str, str4, str5, runSummary2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RunSummary getSummary() {
        return this.summary;
    }

    public final List<RunEvent> component5() {
        return this.events;
    }

    public final RunExportRecord copy(String taskId, String conversationId, String runId, RunSummary summary, List<? extends RunEvent> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        return new RunExportRecord(taskId, conversationId, runId, summary, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunExportRecord)) {
            return false;
        }
        RunExportRecord runExportRecord = (RunExportRecord) other;
        return Intrinsics.areEqual(this.taskId, runExportRecord.taskId) && Intrinsics.areEqual(this.conversationId, runExportRecord.conversationId) && Intrinsics.areEqual(this.runId, runExportRecord.runId) && Intrinsics.areEqual(this.summary, runExportRecord.summary) && Intrinsics.areEqual(this.events, runExportRecord.events);
    }

    public int hashCode() {
        return ((((((((this.taskId == null ? 0 : this.taskId.hashCode()) * 31) + (this.conversationId == null ? 0 : this.conversationId.hashCode())) * 31) + (this.runId == null ? 0 : this.runId.hashCode())) * 31) + (this.summary != null ? this.summary.hashCode() : 0)) * 31) + this.events.hashCode();
    }

    public String toString() {
        return "RunExportRecord(taskId=" + this.taskId + ", conversationId=" + this.conversationId + ", runId=" + this.runId + ", summary=" + this.summary + ", events=" + this.events + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunExportRecord(String taskId, String conversationId, String runId, RunSummary summary, List<? extends RunEvent> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.taskId = taskId;
        this.conversationId = conversationId;
        this.runId = runId;
        this.summary = summary;
        this.events = events;
        if ((this.runId == null) == (this.summary == null)) {
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final RunSummary getSummary() {
        return this.summary;
    }

    public final List<RunEvent> getEvents() {
        return this.events;
    }
}
