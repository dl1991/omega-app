package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessibilityRepair.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/shell/RepairOutcome;", "", "restarted", "", "atMillis", "", "attempts", "", "<init>", "(ZJI)V", "getRestarted", "()Z", "getAtMillis", "()J", "getAttempts", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RepairOutcome {
    private final long atMillis;
    private final int attempts;
    private final boolean restarted;

    public static /* synthetic */ RepairOutcome copy$default(RepairOutcome repairOutcome, boolean z, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = repairOutcome.restarted;
        }
        if ((i2 & 2) != 0) {
            j = repairOutcome.atMillis;
        }
        if ((i2 & 4) != 0) {
            i = repairOutcome.attempts;
        }
        return repairOutcome.copy(z, j, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRestarted() {
        return this.restarted;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAtMillis() {
        return this.atMillis;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAttempts() {
        return this.attempts;
    }

    public final RepairOutcome copy(boolean restarted, long atMillis, int attempts) {
        return new RepairOutcome(restarted, atMillis, attempts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairOutcome)) {
            return false;
        }
        RepairOutcome repairOutcome = (RepairOutcome) other;
        return this.restarted == repairOutcome.restarted && this.atMillis == repairOutcome.atMillis && this.attempts == repairOutcome.attempts;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.restarted) * 31) + Long.hashCode(this.atMillis)) * 31) + Integer.hashCode(this.attempts);
    }

    public String toString() {
        return "RepairOutcome(restarted=" + this.restarted + ", atMillis=" + this.atMillis + ", attempts=" + this.attempts + ")";
    }

    public RepairOutcome(boolean restarted, long atMillis, int attempts) {
        this.restarted = restarted;
        this.atMillis = atMillis;
        this.attempts = attempts;
    }

    public final long getAtMillis() {
        return this.atMillis;
    }

    public final int getAttempts() {
        return this.attempts;
    }

    public final boolean getRestarted() {
        return this.restarted;
    }
}
