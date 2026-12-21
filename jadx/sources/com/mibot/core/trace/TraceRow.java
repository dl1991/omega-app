package com.mibot.core.trace;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TraceFiles.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u00100\u001a\u00020\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0010HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J \u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001d\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u0013\u0010&\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b'\u0010\u0018¨\u0006<"}, d2 = {"Lcom/mibot/core/trace/TraceRow;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "step", "", "attempt", NotificationCompat.CATEGORY_STATUS, "input", "cached", "output", "durationMs", "difference", "contextChange", "captured", "", "toolCallId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getStep", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAttempt", "getStatus", "getInput", "getCached", "getOutput", "getDurationMs", "()J", "getDifference", "getContextChange", "getCaptured", "()Z", "getToolCallId", "uncached", "getUncached", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/mibot/core/trace/TraceRow;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TraceRow {
    private final Long attempt;
    private final Long cached;
    private final boolean captured;
    private final String contextChange;
    private final String difference;
    private final long durationMs;
    private final String id;
    private final Long input;
    private final String name;
    private final Long output;
    private final String status;
    private final Long step;
    private final String toolCallId;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDifference() {
        return this.difference;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getContextChange() {
        return this.contextChange;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getCaptured() {
        return this.captured;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getToolCallId() {
        return this.toolCallId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getAttempt() {
        return this.attempt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getCached() {
        return this.cached;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    public final TraceRow copy(String id, String name, Long step, Long attempt, String status, Long input, Long cached, Long output, long durationMs, String difference, String contextChange, boolean captured, String toolCallId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        return new TraceRow(id, name, step, attempt, status, input, cached, output, durationMs, difference, contextChange, captured, toolCallId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TraceRow)) {
            return false;
        }
        TraceRow traceRow = (TraceRow) other;
        return Intrinsics.areEqual(this.id, traceRow.id) && Intrinsics.areEqual(this.name, traceRow.name) && Intrinsics.areEqual(this.step, traceRow.step) && Intrinsics.areEqual(this.attempt, traceRow.attempt) && Intrinsics.areEqual(this.status, traceRow.status) && Intrinsics.areEqual(this.input, traceRow.input) && Intrinsics.areEqual(this.cached, traceRow.cached) && Intrinsics.areEqual(this.output, traceRow.output) && this.durationMs == traceRow.durationMs && Intrinsics.areEqual(this.difference, traceRow.difference) && Intrinsics.areEqual(this.contextChange, traceRow.contextChange) && this.captured == traceRow.captured && Intrinsics.areEqual(this.toolCallId, traceRow.toolCallId);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + (this.step == null ? 0 : this.step.hashCode())) * 31) + (this.attempt == null ? 0 : this.attempt.hashCode())) * 31) + this.status.hashCode()) * 31) + (this.input == null ? 0 : this.input.hashCode())) * 31) + (this.cached == null ? 0 : this.cached.hashCode())) * 31) + (this.output == null ? 0 : this.output.hashCode())) * 31) + Long.hashCode(this.durationMs)) * 31) + (this.difference == null ? 0 : this.difference.hashCode())) * 31) + (this.contextChange == null ? 0 : this.contextChange.hashCode())) * 31) + Boolean.hashCode(this.captured)) * 31) + (this.toolCallId != null ? this.toolCallId.hashCode() : 0);
    }

    public String toString() {
        return "TraceRow(id=" + this.id + ", name=" + this.name + ", step=" + this.step + ", attempt=" + this.attempt + ", status=" + this.status + ", input=" + this.input + ", cached=" + this.cached + ", output=" + this.output + ", durationMs=" + this.durationMs + ", difference=" + this.difference + ", contextChange=" + this.contextChange + ", captured=" + this.captured + ", toolCallId=" + this.toolCallId + ")";
    }

    public TraceRow(String id, String name, Long step, Long attempt, String status, Long input, Long cached, Long output, long durationMs, String difference, String contextChange, boolean captured, String toolCallId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.name = name;
        this.step = step;
        this.attempt = attempt;
        this.status = status;
        this.input = input;
        this.cached = cached;
        this.output = output;
        this.durationMs = durationMs;
        this.difference = difference;
        this.contextChange = contextChange;
        this.captured = captured;
        this.toolCallId = toolCallId;
    }

    public final Long getAttempt() {
        return this.attempt;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Long getStep() {
        return this.step;
    }

    public final Long getCached() {
        return this.cached;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final Long getInput() {
        return this.input;
    }

    public final Long getOutput() {
        return this.output;
    }

    public final boolean getCaptured() {
        return this.captured;
    }

    public final String getContextChange() {
        return this.contextChange;
    }

    public final String getDifference() {
        return this.difference;
    }

    public final String getToolCallId() {
        return this.toolCallId;
    }

    public final Long getUncached() {
        if (this.input == null || this.cached == null) {
            return null;
        }
        return Long.valueOf(this.input.longValue() - this.cached.longValue());
    }
}
