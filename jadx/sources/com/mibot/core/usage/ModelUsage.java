package com.mibot.core.usage;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/mibot/core/usage/ModelUsage;", "", "model", "", "totals", "Lcom/mibot/core/usage/UsageTotals;", "share", "", "purposes", "", "Lcom/mibot/core/usage/PurposeUsage;", "<init>", "(Ljava/lang/String;Lcom/mibot/core/usage/UsageTotals;DLjava/util/List;)V", "getModel", "()Ljava/lang/String;", "getTotals", "()Lcom/mibot/core/usage/UsageTotals;", "getShare", "()D", "getPurposes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelUsage {
    private final String model;
    private final List<PurposeUsage> purposes;
    private final double share;
    private final UsageTotals totals;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelUsage copy$default(ModelUsage modelUsage, String str, UsageTotals usageTotals, double d, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modelUsage.model;
        }
        if ((i & 2) != 0) {
            usageTotals = modelUsage.totals;
        }
        UsageTotals usageTotals2 = usageTotals;
        if ((i & 4) != 0) {
            d = modelUsage.share;
        }
        double d2 = d;
        if ((i & 8) != 0) {
            list = modelUsage.purposes;
        }
        return modelUsage.copy(str, usageTotals2, d2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UsageTotals getTotals() {
        return this.totals;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getShare() {
        return this.share;
    }

    public final List<PurposeUsage> component4() {
        return this.purposes;
    }

    public final ModelUsage copy(String model, UsageTotals totals, double share, List<PurposeUsage> purposes) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(totals, "totals");
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        return new ModelUsage(model, totals, share, purposes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelUsage)) {
            return false;
        }
        ModelUsage modelUsage = (ModelUsage) other;
        return Intrinsics.areEqual(this.model, modelUsage.model) && Intrinsics.areEqual(this.totals, modelUsage.totals) && Double.compare(this.share, modelUsage.share) == 0 && Intrinsics.areEqual(this.purposes, modelUsage.purposes);
    }

    public int hashCode() {
        return (((((this.model.hashCode() * 31) + this.totals.hashCode()) * 31) + Double.hashCode(this.share)) * 31) + this.purposes.hashCode();
    }

    public String toString() {
        return "ModelUsage(model=" + this.model + ", totals=" + this.totals + ", share=" + this.share + ", purposes=" + this.purposes + ")";
    }

    public ModelUsage(String model, UsageTotals totals, double share, List<PurposeUsage> purposes) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(totals, "totals");
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        this.model = model;
        this.totals = totals;
        this.share = share;
        this.purposes = purposes;
    }

    public final String getModel() {
        return this.model;
    }

    public final List<PurposeUsage> getPurposes() {
        return this.purposes;
    }

    public final double getShare() {
        return this.share;
    }

    public final UsageTotals getTotals() {
        return this.totals;
    }
}
