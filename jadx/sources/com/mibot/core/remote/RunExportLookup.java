package com.mibot.core.remote;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunRecordExport.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/remote/RunExportLookup;", "", "Missing", "Gone", "Found", "Lcom/mibot/core/remote/RunExportLookup$Found;", "Lcom/mibot/core/remote/RunExportLookup$Gone;", "Lcom/mibot/core/remote/RunExportLookup$Missing;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunExportLookup {

    /* JADX INFO: compiled from: RunRecordExport.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/remote/RunExportLookup$Missing;", "Lcom/mibot/core/remote/RunExportLookup;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Missing implements RunExportLookup {
        public static final Missing INSTANCE = new Missing();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Missing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1542990152;
        }

        public String toString() {
            return "Missing";
        }

        private Missing() {
        }
    }

    /* JADX INFO: compiled from: RunRecordExport.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/remote/RunExportLookup$Gone;", "Lcom/mibot/core/remote/RunExportLookup;", "taskId", "", "runId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getRunId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Gone implements RunExportLookup {
        private final String runId;
        private final String taskId;

        public static /* synthetic */ Gone copy$default(Gone gone, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gone.taskId;
            }
            if ((i & 2) != 0) {
                str2 = gone.runId;
            }
            return gone.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRunId() {
            return this.runId;
        }

        public final Gone copy(String taskId, String runId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(runId, "runId");
            return new Gone(taskId, runId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Gone)) {
                return false;
            }
            Gone gone = (Gone) other;
            return Intrinsics.areEqual(this.taskId, gone.taskId) && Intrinsics.areEqual(this.runId, gone.runId);
        }

        public int hashCode() {
            return (this.taskId.hashCode() * 31) + this.runId.hashCode();
        }

        public String toString() {
            return "Gone(taskId=" + this.taskId + ", runId=" + this.runId + ")";
        }

        public Gone(String taskId, String runId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(runId, "runId");
            this.taskId = taskId;
            this.runId = runId;
        }

        public final String getRunId() {
            return this.runId;
        }

        public final String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: RunRecordExport.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/remote/RunExportLookup$Found;", "Lcom/mibot/core/remote/RunExportLookup;", "record", "Lcom/mibot/core/remote/RunExportRecord;", "<init>", "(Lcom/mibot/core/remote/RunExportRecord;)V", "getRecord", "()Lcom/mibot/core/remote/RunExportRecord;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Found implements RunExportLookup {
        private final RunExportRecord record;

        public static /* synthetic */ Found copy$default(Found found, RunExportRecord runExportRecord, int i, Object obj) {
            if ((i & 1) != 0) {
                runExportRecord = found.record;
            }
            return found.copy(runExportRecord);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RunExportRecord getRecord() {
            return this.record;
        }

        public final Found copy(RunExportRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            return new Found(record);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Found) && Intrinsics.areEqual(this.record, ((Found) other).record);
        }

        public int hashCode() {
            return this.record.hashCode();
        }

        public String toString() {
            return "Found(record=" + this.record + ")";
        }

        public Found(RunExportRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            this.record = record;
        }

        public final RunExportRecord getRecord() {
            return this.record;
        }
    }
}
