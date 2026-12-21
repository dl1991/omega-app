package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: RecoveryPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/shell/RecoveryOutcome;", "", "recovered", "", "attempts", "", "stoppedBecause", "Lcom/mibot/core/shell/StopReason;", "<init>", "(ZILcom/mibot/core/shell/StopReason;)V", "getRecovered", "()Z", "getAttempts", "()I", "getStoppedBecause", "()Lcom/mibot/core/shell/StopReason;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecoveryOutcome {
    private final int attempts;
    private final boolean recovered;
    private final StopReason stoppedBecause;

    public static /* synthetic */ RecoveryOutcome copy$default(RecoveryOutcome recoveryOutcome, boolean z, int i, StopReason stopReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = recoveryOutcome.recovered;
        }
        if ((i2 & 2) != 0) {
            i = recoveryOutcome.attempts;
        }
        if ((i2 & 4) != 0) {
            stopReason = recoveryOutcome.stoppedBecause;
        }
        return recoveryOutcome.copy(z, i, stopReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRecovered() {
        return this.recovered;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAttempts() {
        return this.attempts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StopReason getStoppedBecause() {
        return this.stoppedBecause;
    }

    public final RecoveryOutcome copy(boolean recovered, int attempts, StopReason stoppedBecause) {
        return new RecoveryOutcome(recovered, attempts, stoppedBecause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecoveryOutcome)) {
            return false;
        }
        RecoveryOutcome recoveryOutcome = (RecoveryOutcome) other;
        return this.recovered == recoveryOutcome.recovered && this.attempts == recoveryOutcome.attempts && this.stoppedBecause == recoveryOutcome.stoppedBecause;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.recovered) * 31) + Integer.hashCode(this.attempts)) * 31) + (this.stoppedBecause == null ? 0 : this.stoppedBecause.hashCode());
    }

    public String toString() {
        return "RecoveryOutcome(recovered=" + this.recovered + ", attempts=" + this.attempts + ", stoppedBecause=" + this.stoppedBecause + ")";
    }

    public RecoveryOutcome(boolean recovered, int attempts, StopReason stoppedBecause) {
        this.recovered = recovered;
        this.attempts = attempts;
        this.stoppedBecause = stoppedBecause;
    }

    public final int getAttempts() {
        return this.attempts;
    }

    public final boolean getRecovered() {
        return this.recovered;
    }

    public final StopReason getStoppedBecause() {
        return this.stoppedBecause;
    }
}
