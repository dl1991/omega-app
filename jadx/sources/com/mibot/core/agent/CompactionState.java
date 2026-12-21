package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CompactionPolicy.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/agent/CompactionState;", "", "aggressive", "", "lastFolded", "", "lastAggressive", "<init>", "(ZIZ)V", "getAggressive", "()Z", "getLastFolded", "()I", "getLastAggressive", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompactionState {
    private final boolean aggressive;
    private final boolean lastAggressive;
    private final int lastFolded;

    public CompactionState() {
        this(false, 0, false, 7, null);
    }

    public static /* synthetic */ CompactionState copy$default(CompactionState compactionState, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = compactionState.aggressive;
        }
        if ((i2 & 2) != 0) {
            i = compactionState.lastFolded;
        }
        if ((i2 & 4) != 0) {
            z2 = compactionState.lastAggressive;
        }
        return compactionState.copy(z, i, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAggressive() {
        return this.aggressive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLastFolded() {
        return this.lastFolded;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLastAggressive() {
        return this.lastAggressive;
    }

    public final CompactionState copy(boolean aggressive, int lastFolded, boolean lastAggressive) {
        return new CompactionState(aggressive, lastFolded, lastAggressive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompactionState)) {
            return false;
        }
        CompactionState compactionState = (CompactionState) other;
        return this.aggressive == compactionState.aggressive && this.lastFolded == compactionState.lastFolded && this.lastAggressive == compactionState.lastAggressive;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.aggressive) * 31) + Integer.hashCode(this.lastFolded)) * 31) + Boolean.hashCode(this.lastAggressive);
    }

    public String toString() {
        return "CompactionState(aggressive=" + this.aggressive + ", lastFolded=" + this.lastFolded + ", lastAggressive=" + this.lastAggressive + ")";
    }

    public CompactionState(boolean aggressive, int lastFolded, boolean lastAggressive) {
        this.aggressive = aggressive;
        this.lastFolded = lastFolded;
        this.lastAggressive = lastAggressive;
    }

    public /* synthetic */ CompactionState(boolean z, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? false : z2);
    }

    public final boolean getAggressive() {
        return this.aggressive;
    }

    public final boolean getLastAggressive() {
        return this.lastAggressive;
    }

    public final int getLastFolded() {
        return this.lastFolded;
    }
}
