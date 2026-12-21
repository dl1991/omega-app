package com.mibot.core.usage;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.navigation.Routes;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003JG\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0001J\u0013\u0010%\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/mibot/core/usage/UsageReport;", "", "range", "Lcom/mibot/core/usage/UsageRange;", "step", "Lcom/mibot/core/usage/UsageStep;", "totals", "Lcom/mibot/core/usage/UsageTotals;", "series", "", "Lcom/mibot/core/usage/UsageBucket;", Routes.PROVIDER_LIST, "Lcom/mibot/core/usage/ProviderUsage;", "<init>", "(Lcom/mibot/core/usage/UsageRange;Lcom/mibot/core/usage/UsageStep;Lcom/mibot/core/usage/UsageTotals;Ljava/util/List;Ljava/util/List;)V", "getRange", "()Lcom/mibot/core/usage/UsageRange;", "getStep", "()Lcom/mibot/core/usage/UsageStep;", "getTotals", "()Lcom/mibot/core/usage/UsageTotals;", "getSeries", "()Ljava/util/List;", "getProviders", "hourly", "", "getHourly", "()Z", "provider", "id", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageReport {
    private final List<ProviderUsage> providers;
    private final UsageRange range;
    private final List<UsageBucket> series;
    private final UsageStep step;
    private final UsageTotals totals;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UsageReport copy$default(UsageReport usageReport, UsageRange usageRange, UsageStep usageStep, UsageTotals usageTotals, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            usageRange = usageReport.range;
        }
        if ((i & 2) != 0) {
            usageStep = usageReport.step;
        }
        UsageStep usageStep2 = usageStep;
        if ((i & 4) != 0) {
            usageTotals = usageReport.totals;
        }
        UsageTotals usageTotals2 = usageTotals;
        if ((i & 8) != 0) {
            list = usageReport.series;
        }
        List list3 = list;
        if ((i & 16) != 0) {
            list2 = usageReport.providers;
        }
        return usageReport.copy(usageRange, usageStep2, usageTotals2, list3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UsageRange getRange() {
        return this.range;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UsageStep getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UsageTotals getTotals() {
        return this.totals;
    }

    public final List<UsageBucket> component4() {
        return this.series;
    }

    public final List<ProviderUsage> component5() {
        return this.providers;
    }

    public final UsageReport copy(UsageRange range, UsageStep step, UsageTotals totals, List<UsageBucket> series, List<ProviderUsage> providers) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(totals, "totals");
        Intrinsics.checkNotNullParameter(series, "series");
        Intrinsics.checkNotNullParameter(providers, "providers");
        return new UsageReport(range, step, totals, series, providers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageReport)) {
            return false;
        }
        UsageReport usageReport = (UsageReport) other;
        return Intrinsics.areEqual(this.range, usageReport.range) && this.step == usageReport.step && Intrinsics.areEqual(this.totals, usageReport.totals) && Intrinsics.areEqual(this.series, usageReport.series) && Intrinsics.areEqual(this.providers, usageReport.providers);
    }

    public int hashCode() {
        return (((((((this.range.hashCode() * 31) + this.step.hashCode()) * 31) + this.totals.hashCode()) * 31) + this.series.hashCode()) * 31) + this.providers.hashCode();
    }

    public String toString() {
        return "UsageReport(range=" + this.range + ", step=" + this.step + ", totals=" + this.totals + ", series=" + this.series + ", providers=" + this.providers + ")";
    }

    public UsageReport(UsageRange range, UsageStep step, UsageTotals totals, List<UsageBucket> series, List<ProviderUsage> providers) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(totals, "totals");
        Intrinsics.checkNotNullParameter(series, "series");
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.range = range;
        this.step = step;
        this.totals = totals;
        this.series = series;
        this.providers = providers;
    }

    public final UsageRange getRange() {
        return this.range;
    }

    public final UsageStep getStep() {
        return this.step;
    }

    public final UsageTotals getTotals() {
        return this.totals;
    }

    public final List<UsageBucket> getSeries() {
        return this.series;
    }

    public final List<ProviderUsage> getProviders() {
        return this.providers;
    }

    public final boolean getHourly() {
        return this.step == UsageStep.Hour;
    }

    public final ProviderUsage provider(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = this.providers;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ProviderUsage it2 = (ProviderUsage) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ProviderUsage) element$iv;
            }
        }
        element$iv = null;
        return (ProviderUsage) element$iv;
    }
}
