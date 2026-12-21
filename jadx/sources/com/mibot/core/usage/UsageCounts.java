package com.mibot.core.usage;

import com.mibot.core.model.Usage;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UsageLedger.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0086\u0002J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/mibot/core/usage/UsageCounts;", "", "input", "", "output", "cached", "calls", "callsWithoutUsage", "<init>", "(JJJJJ)V", "getInput", "()J", "getOutput", "getCached", "getCalls", "getCallsWithoutUsage", "plus", "o", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageCounts {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long cached;
    private final long calls;
    private final long callsWithoutUsage;
    private final long input;
    private final long output;

    public UsageCounts() {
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

    public final UsageCounts copy(long input, long output, long cached, long calls, long callsWithoutUsage) {
        return new UsageCounts(input, output, cached, calls, callsWithoutUsage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageCounts)) {
            return false;
        }
        UsageCounts usageCounts = (UsageCounts) other;
        return this.input == usageCounts.input && this.output == usageCounts.output && this.cached == usageCounts.cached && this.calls == usageCounts.calls && this.callsWithoutUsage == usageCounts.callsWithoutUsage;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.input) * 31) + Long.hashCode(this.output)) * 31) + Long.hashCode(this.cached)) * 31) + Long.hashCode(this.calls)) * 31) + Long.hashCode(this.callsWithoutUsage);
    }

    public String toString() {
        return "UsageCounts(input=" + this.input + ", output=" + this.output + ", cached=" + this.cached + ", calls=" + this.calls + ", callsWithoutUsage=" + this.callsWithoutUsage + ")";
    }

    public UsageCounts(long input, long output, long cached, long calls, long callsWithoutUsage) {
        this.input = input;
        this.output = output;
        this.cached = cached;
        this.calls = calls;
        this.callsWithoutUsage = callsWithoutUsage;
    }

    public /* synthetic */ UsageCounts(long j, long j2, long j3, long j4, long j5, int i, DefaultConstructorMarker defaultConstructorMarker) {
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

    public final UsageCounts plus(UsageCounts o) {
        Intrinsics.checkNotNullParameter(o, "o");
        return new UsageCounts(this.input + o.input, this.output + o.output, this.cached + o.cached, this.calls + o.calls, this.callsWithoutUsage + o.callsWithoutUsage);
    }

    /* JADX INFO: compiled from: UsageLedger.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/usage/UsageCounts$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/usage/UsageCounts;", "usage", "Lcom/mibot/core/model/Usage;", "httpAttempts", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ UsageCounts of$default(Companion companion, Usage usage, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 1;
            }
            return companion.of(usage, i);
        }

        public final UsageCounts of(Usage usage, int httpAttempts) {
            long calls = RangesKt.coerceAtLeast(httpAttempts, 0);
            long withoutUsage = RangesKt.coerceAtLeast(calls - ((long) (usage != null ? 1 : 0)), 0L);
            return new UsageCounts(usage != null ? usage.getInputTokens() : 0L, usage != null ? usage.getOutputTokens() : 0L, usage != null ? usage.getCachedInputTokens() : 0L, calls, withoutUsage);
        }
    }
}
