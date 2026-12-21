package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperRestore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/shell/A11yLossRecord;", "", "loss", "Lcom/mibot/core/shell/A11yLoss;", "atMs", "", "<init>", "(Lcom/mibot/core/shell/A11yLoss;J)V", "getLoss", "()Lcom/mibot/core/shell/A11yLoss;", "getAtMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class A11yLossRecord {
    private final long atMs;
    private final A11yLoss loss;

    public static /* synthetic */ A11yLossRecord copy$default(A11yLossRecord a11yLossRecord, A11yLoss a11yLoss, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            a11yLoss = a11yLossRecord.loss;
        }
        if ((i & 2) != 0) {
            j = a11yLossRecord.atMs;
        }
        return a11yLossRecord.copy(a11yLoss, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final A11yLoss getLoss() {
        return this.loss;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    public final A11yLossRecord copy(A11yLoss loss, long atMs) {
        Intrinsics.checkNotNullParameter(loss, "loss");
        return new A11yLossRecord(loss, atMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof A11yLossRecord)) {
            return false;
        }
        A11yLossRecord a11yLossRecord = (A11yLossRecord) other;
        return this.loss == a11yLossRecord.loss && this.atMs == a11yLossRecord.atMs;
    }

    public int hashCode() {
        return (this.loss.hashCode() * 31) + Long.hashCode(this.atMs);
    }

    public String toString() {
        return "A11yLossRecord(loss=" + this.loss + ", atMs=" + this.atMs + ")";
    }

    public A11yLossRecord(A11yLoss loss, long atMs) {
        Intrinsics.checkNotNullParameter(loss, "loss");
        this.loss = loss;
        this.atMs = atMs;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final A11yLoss getLoss() {
        return this.loss;
    }
}
