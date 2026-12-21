package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: TurnPolicy.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/agent/TurnSnapshot;", "", "step", "", "maxSteps", "<init>", "(II)V", "getStep", "()I", "getMaxSteps", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TurnSnapshot {
    private final int maxSteps;
    private final int step;

    public static /* synthetic */ TurnSnapshot copy$default(TurnSnapshot turnSnapshot, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = turnSnapshot.step;
        }
        if ((i3 & 2) != 0) {
            i2 = turnSnapshot.maxSteps;
        }
        return turnSnapshot.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxSteps() {
        return this.maxSteps;
    }

    public final TurnSnapshot copy(int step, int maxSteps) {
        return new TurnSnapshot(step, maxSteps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TurnSnapshot)) {
            return false;
        }
        TurnSnapshot turnSnapshot = (TurnSnapshot) other;
        return this.step == turnSnapshot.step && this.maxSteps == turnSnapshot.maxSteps;
    }

    public int hashCode() {
        return (Integer.hashCode(this.step) * 31) + Integer.hashCode(this.maxSteps);
    }

    public String toString() {
        return "TurnSnapshot(step=" + this.step + ", maxSteps=" + this.maxSteps + ")";
    }

    public TurnSnapshot(int step, int maxSteps) {
        this.step = step;
        this.maxSteps = maxSteps;
    }

    public final int getMaxSteps() {
        return this.maxSteps;
    }

    public final int getStep() {
        return this.step;
    }
}
