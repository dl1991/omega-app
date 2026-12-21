package com.mibot.core.usage;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageLedger.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/usage/UsageRow;", "", "hour", "", "key", "Lcom/mibot/core/usage/UsageKey;", "counts", "Lcom/mibot/core/usage/UsageCounts;", "<init>", "(JLcom/mibot/core/usage/UsageKey;Lcom/mibot/core/usage/UsageCounts;)V", "getHour", "()J", "getKey", "()Lcom/mibot/core/usage/UsageKey;", "getCounts", "()Lcom/mibot/core/usage/UsageCounts;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageRow {
    private final UsageCounts counts;
    private final long hour;
    private final UsageKey key;

    public static /* synthetic */ UsageRow copy$default(UsageRow usageRow, long j, UsageKey usageKey, UsageCounts usageCounts, int i, Object obj) {
        if ((i & 1) != 0) {
            j = usageRow.hour;
        }
        if ((i & 2) != 0) {
            usageKey = usageRow.key;
        }
        if ((i & 4) != 0) {
            usageCounts = usageRow.counts;
        }
        return usageRow.copy(j, usageKey, usageCounts);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getHour() {
        return this.hour;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UsageKey getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UsageCounts getCounts() {
        return this.counts;
    }

    public final UsageRow copy(long hour, UsageKey key, UsageCounts counts) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(counts, "counts");
        return new UsageRow(hour, key, counts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageRow)) {
            return false;
        }
        UsageRow usageRow = (UsageRow) other;
        return this.hour == usageRow.hour && Intrinsics.areEqual(this.key, usageRow.key) && Intrinsics.areEqual(this.counts, usageRow.counts);
    }

    public int hashCode() {
        return (((Long.hashCode(this.hour) * 31) + this.key.hashCode()) * 31) + this.counts.hashCode();
    }

    public String toString() {
        return "UsageRow(hour=" + this.hour + ", key=" + this.key + ", counts=" + this.counts + ")";
    }

    public UsageRow(long hour, UsageKey key, UsageCounts counts) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(counts, "counts");
        this.hour = hour;
        this.key = key;
        this.counts = counts;
    }

    public final UsageCounts getCounts() {
        return this.counts;
    }

    public final long getHour() {
        return this.hour;
    }

    public final UsageKey getKey() {
        return this.key;
    }
}
