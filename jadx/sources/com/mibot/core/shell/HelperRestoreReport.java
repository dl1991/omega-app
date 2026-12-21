package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: HelperRestore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/shell/HelperRestoreReport;", "", "lastRestoredAtMs", "", "recent", "", "gaveUpAtMs", "<init>", "(JIJ)V", "getLastRestoredAtMs", "()J", "getRecent", "()I", "getGaveUpAtMs", "empty", "", "getEmpty", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HelperRestoreReport {
    private final long gaveUpAtMs;
    private final long lastRestoredAtMs;
    private final int recent;

    public static /* synthetic */ HelperRestoreReport copy$default(HelperRestoreReport helperRestoreReport, long j, int i, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = helperRestoreReport.lastRestoredAtMs;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            i = helperRestoreReport.recent;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            j2 = helperRestoreReport.gaveUpAtMs;
        }
        return helperRestoreReport.copy(j3, i3, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLastRestoredAtMs() {
        return this.lastRestoredAtMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRecent() {
        return this.recent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getGaveUpAtMs() {
        return this.gaveUpAtMs;
    }

    public final HelperRestoreReport copy(long lastRestoredAtMs, int recent, long gaveUpAtMs) {
        return new HelperRestoreReport(lastRestoredAtMs, recent, gaveUpAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelperRestoreReport)) {
            return false;
        }
        HelperRestoreReport helperRestoreReport = (HelperRestoreReport) other;
        return this.lastRestoredAtMs == helperRestoreReport.lastRestoredAtMs && this.recent == helperRestoreReport.recent && this.gaveUpAtMs == helperRestoreReport.gaveUpAtMs;
    }

    public int hashCode() {
        return (((Long.hashCode(this.lastRestoredAtMs) * 31) + Integer.hashCode(this.recent)) * 31) + Long.hashCode(this.gaveUpAtMs);
    }

    public String toString() {
        return "HelperRestoreReport(lastRestoredAtMs=" + this.lastRestoredAtMs + ", recent=" + this.recent + ", gaveUpAtMs=" + this.gaveUpAtMs + ")";
    }

    public HelperRestoreReport(long lastRestoredAtMs, int recent, long gaveUpAtMs) {
        this.lastRestoredAtMs = lastRestoredAtMs;
        this.recent = recent;
        this.gaveUpAtMs = gaveUpAtMs;
    }

    public final long getGaveUpAtMs() {
        return this.gaveUpAtMs;
    }

    public final long getLastRestoredAtMs() {
        return this.lastRestoredAtMs;
    }

    public final int getRecent() {
        return this.recent;
    }

    public final boolean getEmpty() {
        return this.lastRestoredAtMs == 0 && this.gaveUpAtMs == 0;
    }
}
