package com.openminis.app.agent.jobs;

import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.backup.BackupHistory;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SubAgentTermination.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0003GHIB\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.J\u0006\u00101\u001a\u00020.J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\rHÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0013HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010*Jª\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010AJ\u0013\u0010B\u001a\u00020\r2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0011\u0010,\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b,\u0010\"¨\u0006J"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTermination;", "", "sessionId", "", "jobId", "parentSessionId", HelperHandoff.KEY_REASON, "Lcom/openminis/app/agent/jobs/SubAgentTermination$Reason;", "detail", "lastTool", "lastToolStatus", "lastToolSummary", "partialOutputAvailable", "", "closingAttempted", "delivery", "Lcom/openminis/app/agent/jobs/SubAgentTermination$Delivery;", "deliveryDetail", "startedAtMs", "", "endedAtMs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/SubAgentTermination$Reason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/openminis/app/agent/jobs/SubAgentTermination$Delivery;Ljava/lang/String;JLjava/lang/Long;)V", "getSessionId", "()Ljava/lang/String;", "getJobId", "getParentSessionId", "getReason", "()Lcom/openminis/app/agent/jobs/SubAgentTermination$Reason;", "getDetail", "getLastTool", "getLastToolStatus", "getLastToolSummary", "getPartialOutputAvailable", "()Z", "getClosingAttempted", "getDelivery", "()Lcom/openminis/app/agent/jobs/SubAgentTermination$Delivery;", "getDeliveryDetail", "getStartedAtMs", "()J", "getEndedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "isTerminal", "payload", "Lorg/json/JSONObject;", "putPayload", "into", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/SubAgentTermination$Reason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/openminis/app/agent/jobs/SubAgentTermination$Delivery;Ljava/lang/String;JLjava/lang/Long;)Lcom/openminis/app/agent/jobs/SubAgentTermination;", "equals", "other", "hashCode", "", "toString", "Reason", "Delivery", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubAgentTermination {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean closingAttempted;
    private final Delivery delivery;
    private final String deliveryDetail;
    private final String detail;
    private final Long endedAtMs;
    private final String jobId;
    private final String lastTool;
    private final String lastToolStatus;
    private final String lastToolSummary;
    private final String parentSessionId;
    private final boolean partialOutputAvailable;
    private final Reason reason;
    private final String sessionId;
    private final long startedAtMs;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getClosingAttempted() {
        return this.closingAttempted;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Delivery getDelivery() {
        return this.delivery;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDeliveryDetail() {
        return this.deliveryDetail;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long getEndedAtMs() {
        return this.endedAtMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJobId() {
        return this.jobId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParentSessionId() {
        return this.parentSessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLastTool() {
        return this.lastTool;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastToolStatus() {
        return this.lastToolStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLastToolSummary() {
        return this.lastToolSummary;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPartialOutputAvailable() {
        return this.partialOutputAvailable;
    }

    public final SubAgentTermination copy(String sessionId, String jobId, String parentSessionId, Reason reason, String detail, String lastTool, String lastToolStatus, String lastToolSummary, boolean partialOutputAvailable, boolean closingAttempted, Delivery delivery, String deliveryDetail, long startedAtMs, Long endedAtMs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new SubAgentTermination(sessionId, jobId, parentSessionId, reason, detail, lastTool, lastToolStatus, lastToolSummary, partialOutputAvailable, closingAttempted, delivery, deliveryDetail, startedAtMs, endedAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubAgentTermination)) {
            return false;
        }
        SubAgentTermination subAgentTermination = (SubAgentTermination) other;
        return Intrinsics.areEqual(this.sessionId, subAgentTermination.sessionId) && Intrinsics.areEqual(this.jobId, subAgentTermination.jobId) && Intrinsics.areEqual(this.parentSessionId, subAgentTermination.parentSessionId) && this.reason == subAgentTermination.reason && Intrinsics.areEqual(this.detail, subAgentTermination.detail) && Intrinsics.areEqual(this.lastTool, subAgentTermination.lastTool) && Intrinsics.areEqual(this.lastToolStatus, subAgentTermination.lastToolStatus) && Intrinsics.areEqual(this.lastToolSummary, subAgentTermination.lastToolSummary) && this.partialOutputAvailable == subAgentTermination.partialOutputAvailable && this.closingAttempted == subAgentTermination.closingAttempted && this.delivery == subAgentTermination.delivery && Intrinsics.areEqual(this.deliveryDetail, subAgentTermination.deliveryDetail) && this.startedAtMs == subAgentTermination.startedAtMs && Intrinsics.areEqual(this.endedAtMs, subAgentTermination.endedAtMs);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.sessionId.hashCode() * 31) + this.jobId.hashCode()) * 31) + (this.parentSessionId == null ? 0 : this.parentSessionId.hashCode())) * 31) + this.reason.hashCode()) * 31) + (this.detail == null ? 0 : this.detail.hashCode())) * 31) + (this.lastTool == null ? 0 : this.lastTool.hashCode())) * 31) + (this.lastToolStatus == null ? 0 : this.lastToolStatus.hashCode())) * 31) + (this.lastToolSummary == null ? 0 : this.lastToolSummary.hashCode())) * 31) + Boolean.hashCode(this.partialOutputAvailable)) * 31) + Boolean.hashCode(this.closingAttempted)) * 31) + (this.delivery == null ? 0 : this.delivery.hashCode())) * 31) + (this.deliveryDetail == null ? 0 : this.deliveryDetail.hashCode())) * 31) + Long.hashCode(this.startedAtMs)) * 31) + (this.endedAtMs != null ? this.endedAtMs.hashCode() : 0);
    }

    public String toString() {
        return "SubAgentTermination(sessionId=" + this.sessionId + ", jobId=" + this.jobId + ", parentSessionId=" + this.parentSessionId + ", reason=" + this.reason + ", detail=" + this.detail + ", lastTool=" + this.lastTool + ", lastToolStatus=" + this.lastToolStatus + ", lastToolSummary=" + this.lastToolSummary + ", partialOutputAvailable=" + this.partialOutputAvailable + ", closingAttempted=" + this.closingAttempted + ", delivery=" + this.delivery + ", deliveryDetail=" + this.deliveryDetail + ", startedAtMs=" + this.startedAtMs + ", endedAtMs=" + this.endedAtMs + ")";
    }

    public SubAgentTermination(String sessionId, String jobId, String parentSessionId, Reason reason, String detail, String lastTool, String lastToolStatus, String lastToolSummary, boolean partialOutputAvailable, boolean closingAttempted, Delivery delivery, String deliveryDetail, long startedAtMs, Long endedAtMs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.sessionId = sessionId;
        this.jobId = jobId;
        this.parentSessionId = parentSessionId;
        this.reason = reason;
        this.detail = detail;
        this.lastTool = lastTool;
        this.lastToolStatus = lastToolStatus;
        this.lastToolSummary = lastToolSummary;
        this.partialOutputAvailable = partialOutputAvailable;
        this.closingAttempted = closingAttempted;
        this.delivery = delivery;
        this.deliveryDetail = deliveryDetail;
        this.startedAtMs = startedAtMs;
        this.endedAtMs = endedAtMs;
    }

    public /* synthetic */ SubAgentTermination(String str, String str2, String str3, Reason reason, String str4, String str5, String str6, String str7, boolean z, boolean z2, Delivery delivery, String str8, long j, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, reason, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? false : z, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? null : delivery, (i & 2048) != 0 ? null : str8, j, (i & 8192) != 0 ? null : l);
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getJobId() {
        return this.jobId;
    }

    public final String getParentSessionId() {
        return this.parentSessionId;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getLastTool() {
        return this.lastTool;
    }

    public final String getLastToolStatus() {
        return this.lastToolStatus;
    }

    public final String getLastToolSummary() {
        return this.lastToolSummary;
    }

    public final boolean getPartialOutputAvailable() {
        return this.partialOutputAvailable;
    }

    public final boolean getClosingAttempted() {
        return this.closingAttempted;
    }

    public final Delivery getDelivery() {
        return this.delivery;
    }

    public final String getDeliveryDetail() {
        return this.deliveryDetail;
    }

    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final Long getEndedAtMs() {
        return this.endedAtMs;
    }

    /* JADX INFO: compiled from: SubAgentTermination.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTermination$Reason;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", DebugCoroutineInfoImplKt.RUNNING, "COMPLETED", "TIMEOUT", "TOOL_ERROR", "CANCELLED", "INTERRUPTED", "MODEL_ERROR", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Reason {
        RUNNING("running"),
        COMPLETED("completed"),
        TIMEOUT("timeout"),
        TOOL_ERROR("tool_error"),
        CANCELLED(RemoteStatus.CANCELLED),
        INTERRUPTED(BackupHistory.INTERRUPTED_MARKER),
        MODEL_ERROR("model_error");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        Reason(String wire) {
            this.wire = wire;
        }

        public final String getWire() {
            return this.wire;
        }

        /* JADX INFO: compiled from: SubAgentTermination.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTermination$Reason$Companion;", "", "<init>", "()V", "fromWire", "Lcom/openminis/app/agent/jobs/SubAgentTermination$Reason;", "v", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Reason fromWire(String v) {
                Object element$iv;
                Iterable $this$firstOrNull$iv = Reason.getEntries();
                Iterator<Reason> it = $this$firstOrNull$iv.iterator();
                while (it.hasNext()) {
                    element$iv = it.next();
                    Reason it2 = (Reason) element$iv;
                    if (Intrinsics.areEqual(it2.getWire(), v)) {
                        return (Reason) element$iv;
                    }
                }
                element$iv = null;
                return (Reason) element$iv;
            }
        }

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SubAgentTermination.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTermination$Delivery;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "INLINE", "PENDING", "DELIVERED", "QUEUED", "FAILED", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Delivery {
        INLINE("inline"),
        PENDING("pending"),
        DELIVERED("delivered"),
        QUEUED("queued"),
        FAILED("failed");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        Delivery(String wire) {
            this.wire = wire;
        }

        public final String getWire() {
            return this.wire;
        }

        /* JADX INFO: compiled from: SubAgentTermination.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTermination$Delivery$Companion;", "", "<init>", "()V", "fromWire", "Lcom/openminis/app/agent/jobs/SubAgentTermination$Delivery;", "v", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Delivery fromWire(String v) {
                Object element$iv;
                Iterable $this$firstOrNull$iv = Delivery.getEntries();
                Iterator<Delivery> it = $this$firstOrNull$iv.iterator();
                while (it.hasNext()) {
                    element$iv = it.next();
                    Delivery it2 = (Delivery) element$iv;
                    if (Intrinsics.areEqual(it2.getWire(), v)) {
                        return (Delivery) element$iv;
                    }
                }
                element$iv = null;
                return (Delivery) element$iv;
            }
        }

        public static EnumEntries<Delivery> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean isTerminal() {
        return this.reason != Reason.RUNNING;
    }

    public final JSONObject payload() {
        JSONObject o = new JSONObject();
        putPayload(o);
        return o;
    }

    public final JSONObject putPayload(JSONObject into) {
        Intrinsics.checkNotNullParameter(into, "into");
        into.put("termination_reason", this.reason.getWire());
        into.put("partial_output_available", this.partialOutputAvailable);
        into.put("closing_attempted", this.closingAttempted);
        String it = this.detail;
        if (it != null) {
            into.put("termination_detail", it);
        }
        String it2 = this.lastTool;
        if (it2 != null) {
            into.put("last_tool_name", it2);
        }
        String it3 = this.lastToolStatus;
        if (it3 != null) {
            into.put("last_tool_status", it3);
        }
        String it4 = this.lastToolSummary;
        if (it4 != null) {
            into.put("last_tool_result", it4);
        }
        Delivery it5 = this.delivery;
        if (it5 != null) {
            into.put("delivery_state", it5.getWire());
        }
        String it6 = this.deliveryDetail;
        if (it6 != null) {
            into.put("delivery_detail", it6);
        }
        Long l = this.endedAtMs;
        if (l != null) {
            into.put("ended_at", INSTANCE.iso8601(l.longValue()));
        }
        return into;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject o = new JSONObject().put("sessionId", this.sessionId).put("jobId", this.jobId).put(HelperHandoff.KEY_REASON, this.reason.getWire()).put("partialOutputAvailable", this.partialOutputAvailable).put("closingAttempted", this.closingAttempted).put("startedAt", this.startedAtMs);
        String it = this.parentSessionId;
        if (it != null) {
            o.put("parentSessionId", it);
        }
        String it2 = this.detail;
        if (it2 != null) {
            o.put("detail", it2);
        }
        String it3 = this.lastTool;
        if (it3 != null) {
            o.put("lastTool", it3);
        }
        String it4 = this.lastToolStatus;
        if (it4 != null) {
            o.put("lastToolStatus", it4);
        }
        String it5 = this.lastToolSummary;
        if (it5 != null) {
            o.put("lastToolSummary", it5);
        }
        Delivery it6 = this.delivery;
        if (it6 != null) {
            o.put("delivery", it6.getWire());
        }
        String it7 = this.deliveryDetail;
        if (it7 != null) {
            o.put("deliveryDetail", it7);
        }
        Long l = this.endedAtMs;
        if (l != null) {
            o.put("endedAt", l.longValue());
        }
        Intrinsics.checkNotNullExpressionValue(o, "also(...)");
        return o;
    }

    /* JADX INFO: compiled from: SubAgentTermination.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/agent/jobs/SubAgentTermination$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/agent/jobs/SubAgentTermination;", "o", "Lorg/json/JSONObject;", "iso8601", "", "ms", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubAgentTermination fromJson(JSONObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            String strOptString = o.optString("sessionId");
            if (strOptString.length() == 0) {
                return null;
            }
            String sid = strOptString;
            Reason reason = Reason.INSTANCE.fromWire(o.optString(HelperHandoff.KEY_REASON));
            if (reason == null) {
                return null;
            }
            Intrinsics.checkNotNull(sid);
            String strOptString2 = o.optString("jobId");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            return new SubAgentTermination(sid, strOptString2, fromJson$opt(o, "parentSessionId"), reason, fromJson$opt(o, "detail"), fromJson$opt(o, "lastTool"), fromJson$opt(o, "lastToolStatus"), fromJson$opt(o, "lastToolSummary"), o.optBoolean("partialOutputAvailable", false), o.optBoolean("closingAttempted", false), Delivery.INSTANCE.fromWire(fromJson$opt(o, "delivery")), fromJson$opt(o, "deliveryDetail"), o.optLong("startedAt", 0L), o.has("endedAt") ? Long.valueOf(o.optLong("endedAt")) : null);
        }

        private static final String fromJson$opt(JSONObject $o, String k) {
            if (!$o.has(k) || $o.isNull(k)) {
                return null;
            }
            return $o.optString(k);
        }

        public final String iso8601(long ms) {
            SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
            f.setTimeZone(TimeZone.getTimeZone("UTC"));
            String str = f.format(new Date(ms));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }
}
