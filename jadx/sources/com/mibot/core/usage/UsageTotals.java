package com.mibot.core.usage;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\""}, d2 = {"Lcom/mibot/core/usage/UsageTotals;", "", "input", "", "output", "cached", "calls", "callsWithoutUsage", "<init>", "(JJJJJ)V", "getInput", "()J", "getOutput", "getCached", "getCalls", "getCallsWithoutUsage", "tokens", "getTokens", "plus", "n", "Lcom/mibot/core/usage/UsageCounts;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageTotals {
    private final long cached;
    private final long calls;
    private final long callsWithoutUsage;
    private final long input;
    private final long output;

    public UsageTotals() {
        this(0L, 0L, 0L, 0L, 0L, 31, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCached() {
        return this.cached;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCalls() {
        return this.calls;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCallsWithoutUsage() {
        return this.callsWithoutUsage;
    }

    public final UsageTotals copy(long input, long output, long cached, long calls, long callsWithoutUsage) {
        return new UsageTotals(input, output, cached, calls, callsWithoutUsage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageTotals)) {
            return false;
        }
        UsageTotals usageTotals = (UsageTotals) other;
        return this.input == usageTotals.input && this.output == usageTotals.output && this.cached == usageTotals.cached && this.calls == usageTotals.calls && this.callsWithoutUsage == usageTotals.callsWithoutUsage;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.input) * 31) + Long.hashCode(this.output)) * 31) + Long.hashCode(this.cached)) * 31) + Long.hashCode(this.calls)) * 31) + Long.hashCode(this.callsWithoutUsage);
    }

    public String toString() {
        return "UsageTotals(input=" + this.input + ", output=" + this.output + ", cached=" + this.cached + ", calls=" + this.calls + ", callsWithoutUsage=" + this.callsWithoutUsage + ")";
    }

    public UsageTotals(long input, long output, long cached, long calls, long callsWithoutUsage) {
        this.input = input;
        this.output = output;
        this.cached = cached;
        this.calls = calls;
        this.callsWithoutUsage = callsWithoutUsage;
    }

    public /* synthetic */ UsageTotals(long j, long j2, long j3, long j4, long j5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 16) == 0 ? j5 : 0L);
    }

    public final long getInput() {
        return this.input;
    }

    public final long getOutput() {
        return this.output;
    }

    public final long getCached() {
        return this.cached;
    }

    public final long getCalls() {
        return this.calls;
    }

    public final long getCallsWithoutUsage() {
        return this.callsWithoutUsage;
    }

    public final long getTokens() {
        return this.input + this.output;
    }

    public final UsageTotals plus(UsageCounts n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return new UsageTotals(this.input + n.getInput(), this.output + n.getOutput(), this.cached + n.getCached(), this.calls + n.getCalls(), this.callsWithoutUsage + n.getCallsWithoutUsage());
    }
}
