package com.mibot.core.usage;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/usage/PurposeUsage;", "", "purpose", "Lcom/mibot/core/usage/UsagePurpose;", "totals", "Lcom/mibot/core/usage/UsageTotals;", "share", "", "<init>", "(Lcom/mibot/core/usage/UsagePurpose;Lcom/mibot/core/usage/UsageTotals;D)V", "getPurpose", "()Lcom/mibot/core/usage/UsagePurpose;", "getTotals", "()Lcom/mibot/core/usage/UsageTotals;", "getShare", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PurposeUsage {
    private final UsagePurpose purpose;
    private final double share;
    private final UsageTotals totals;

    public static /* synthetic */ PurposeUsage copy$default(PurposeUsage purposeUsage, UsagePurpose usagePurpose, UsageTotals usageTotals, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            usagePurpose = purposeUsage.purpose;
        }
        if ((i & 2) != 0) {
            usageTotals = purposeUsage.totals;
        }
        if ((i & 4) != 0) {
            d = purposeUsage.share;
        }
        return purposeUsage.copy(usagePurpose, usageTotals, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UsagePurpose getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UsageTotals getTotals() {
        return this.totals;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getShare() {
        return this.share;
    }

    public final PurposeUsage copy(UsagePurpose purpose, UsageTotals totals, double share) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(totals, "totals");
        return new PurposeUsage(purpose, totals, share);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurposeUsage)) {
            return false;
        }
        PurposeUsage purposeUsage = (PurposeUsage) other;
        return this.purpose == purposeUsage.purpose && Intrinsics.areEqual(this.totals, purposeUsage.totals) && Double.compare(this.share, purposeUsage.share) == 0;
    }

    public int hashCode() {
        return (((this.purpose.hashCode() * 31) + this.totals.hashCode()) * 31) + Double.hashCode(this.share);
    }

    public String toString() {
        return "PurposeUsage(purpose=" + this.purpose + ", totals=" + this.totals + ", share=" + this.share + ")";
    }

    public PurposeUsage(UsagePurpose purpose, UsageTotals totals, double share) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(totals, "totals");
        this.purpose = purpose;
        this.totals = totals;
        this.share = share;
    }

    public final UsagePurpose getPurpose() {
        return this.purpose;
    }

    public final double getShare() {
        return this.share;
    }

    public final UsageTotals getTotals() {
        return this.totals;
    }
}
