package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BuiltinShellEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0002\u0010\u0010J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/shell/Backoff;", "", "baseMs", "", "maxMs", "maxAttempts", "", "<init>", "(JJI)V", "getBaseMs", "()J", "getMaxMs", "getMaxAttempts", "()I", "delayAfter", "failures", "(I)Ljava/lang/Long;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Backoff {
    private final long baseMs;
    private final int maxAttempts;
    private final long maxMs;

    public Backoff() {
        this(0L, 0L, 0, 7, null);
    }

    public static /* synthetic */ Backoff copy$default(Backoff backoff, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = backoff.baseMs;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = backoff.maxMs;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = backoff.maxAttempts;
        }
        return backoff.copy(j3, j4, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getBaseMs() {
        return this.baseMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getMaxMs() {
        return this.maxMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final Backoff copy(long baseMs, long maxMs, int maxAttempts) {
        return new Backoff(baseMs, maxMs, maxAttempts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Backoff)) {
            return false;
        }
        Backoff backoff = (Backoff) other;
        return this.baseMs == backoff.baseMs && this.maxMs == backoff.maxMs && this.maxAttempts == backoff.maxAttempts;
    }

    public int hashCode() {
        return (((Long.hashCode(this.baseMs) * 31) + Long.hashCode(this.maxMs)) * 31) + Integer.hashCode(this.maxAttempts);
    }

    public String toString() {
        return "Backoff(baseMs=" + this.baseMs + ", maxMs=" + this.maxMs + ", maxAttempts=" + this.maxAttempts + ")";
    }

    public Backoff(long baseMs, long maxMs, int maxAttempts) {
        this.baseMs = baseMs;
        this.maxMs = maxMs;
        this.maxAttempts = maxAttempts;
    }

    public /* synthetic */ Backoff(long j, long j2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 2000L : j, (i2 & 2) != 0 ? 60000L : j2, (i2 & 4) != 0 ? 5 : i);
    }

    public final long getBaseMs() {
        return this.baseMs;
    }

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final long getMaxMs() {
        return this.maxMs;
    }

    public final Long delayAfter(int failures) {
        if (failures >= this.maxAttempts) {
            return null;
        }
        return Long.valueOf(RangesKt.coerceAtMost(this.baseMs << RangesKt.coerceIn(failures - 1, 0, 20), this.maxMs));
    }
}
