package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetryBadge.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/openminis/app/ui/chat/RetryRecord;", "", "attempt", "", "maxAttempts", "atMs", "", "error", "", "model", "endpoint", "delaySec", "switchedModel", "", "<init>", "(IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getAttempt", "()I", "getMaxAttempts", "getAtMs", "()J", "getError", "()Ljava/lang/String;", "getModel", "getEndpoint", "getDelaySec", "getSwitchedModel", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RetryRecord {
    public static final int $stable = 0;
    private final long atMs;
    private final int attempt;
    private final int delaySec;
    private final String endpoint;
    private final String error;
    private final int maxAttempts;
    private final String model;
    private final boolean switchedModel;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAttempt() {
        return this.attempt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDelaySec() {
        return this.delaySec;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSwitchedModel() {
        return this.switchedModel;
    }

    public final RetryRecord copy(int attempt, int maxAttempts, long atMs, String error, String model, String endpoint, int delaySec, boolean switchedModel) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(model, "model");
        return new RetryRecord(attempt, maxAttempts, atMs, error, model, endpoint, delaySec, switchedModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetryRecord)) {
            return false;
        }
        RetryRecord retryRecord = (RetryRecord) other;
        return this.attempt == retryRecord.attempt && this.maxAttempts == retryRecord.maxAttempts && this.atMs == retryRecord.atMs && Intrinsics.areEqual(this.error, retryRecord.error) && Intrinsics.areEqual(this.model, retryRecord.model) && Intrinsics.areEqual(this.endpoint, retryRecord.endpoint) && this.delaySec == retryRecord.delaySec && this.switchedModel == retryRecord.switchedModel;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.attempt) * 31) + Integer.hashCode(this.maxAttempts)) * 31) + Long.hashCode(this.atMs)) * 31) + this.error.hashCode()) * 31) + this.model.hashCode()) * 31) + (this.endpoint == null ? 0 : this.endpoint.hashCode())) * 31) + Integer.hashCode(this.delaySec)) * 31) + Boolean.hashCode(this.switchedModel);
    }

    public String toString() {
        return "RetryRecord(attempt=" + this.attempt + ", maxAttempts=" + this.maxAttempts + ", atMs=" + this.atMs + ", error=" + this.error + ", model=" + this.model + ", endpoint=" + this.endpoint + ", delaySec=" + this.delaySec + ", switchedModel=" + this.switchedModel + ")";
    }

    public RetryRecord(int attempt, int maxAttempts, long atMs, String error, String model, String endpoint, int delaySec, boolean switchedModel) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(model, "model");
        this.attempt = attempt;
        this.maxAttempts = maxAttempts;
        this.atMs = atMs;
        this.error = error;
        this.model = model;
        this.endpoint = endpoint;
        this.delaySec = delaySec;
        this.switchedModel = switchedModel;
    }

    public final int getAttempt() {
        return this.attempt;
    }

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getError() {
        return this.error;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final int getDelaySec() {
        return this.delaySec;
    }

    public final boolean getSwitchedModel() {
        return this.switchedModel;
    }
}
