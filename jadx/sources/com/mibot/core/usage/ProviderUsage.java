package com.mibot.core.usage;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageQuery.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010%\u001a\u00020\u000fHÆ\u0003JU\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000fHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lcom/mibot/core/usage/ProviderUsage;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "deleted", "", "totals", "Lcom/mibot/core/usage/UsageTotals;", "share", "", "models", "", "Lcom/mibot/core/usage/ModelUsage;", "order", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/mibot/core/usage/UsageTotals;DLjava/util/List;I)V", "getId", "()Ljava/lang/String;", "getName", "getDeleted", "()Z", "getTotals", "()Lcom/mibot/core/usage/UsageTotals;", "getShare", "()D", "getModels", "()Ljava/util/List;", "getOrder", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderUsage {
    private final boolean deleted;
    private final String id;
    private final List<ModelUsage> models;
    private final String name;
    private final int order;
    private final double share;
    private final UsageTotals totals;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDeleted() {
        return this.deleted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UsageTotals getTotals() {
        return this.totals;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getShare() {
        return this.share;
    }

    public final List<ModelUsage> component6() {
        return this.models;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    public final ProviderUsage copy(String id, String name, boolean deleted, UsageTotals totals, double share, List<ModelUsage> models, int order) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(totals, "totals");
        Intrinsics.checkNotNullParameter(models, "models");
        return new ProviderUsage(id, name, deleted, totals, share, models, order);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderUsage)) {
            return false;
        }
        ProviderUsage providerUsage = (ProviderUsage) other;
        return Intrinsics.areEqual(this.id, providerUsage.id) && Intrinsics.areEqual(this.name, providerUsage.name) && this.deleted == providerUsage.deleted && Intrinsics.areEqual(this.totals, providerUsage.totals) && Double.compare(this.share, providerUsage.share) == 0 && Intrinsics.areEqual(this.models, providerUsage.models) && this.order == providerUsage.order;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.deleted)) * 31) + this.totals.hashCode()) * 31) + Double.hashCode(this.share)) * 31) + this.models.hashCode()) * 31) + Integer.hashCode(this.order);
    }

    public String toString() {
        return "ProviderUsage(id=" + this.id + ", name=" + this.name + ", deleted=" + this.deleted + ", totals=" + this.totals + ", share=" + this.share + ", models=" + this.models + ", order=" + this.order + ")";
    }

    public ProviderUsage(String id, String name, boolean deleted, UsageTotals totals, double share, List<ModelUsage> models, int order) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(totals, "totals");
        Intrinsics.checkNotNullParameter(models, "models");
        this.id = id;
        this.name = name;
        this.deleted = deleted;
        this.totals = totals;
        this.share = share;
        this.models = models;
        this.order = order;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProviderUsage(String str, String str2, boolean z, UsageTotals usageTotals, double d, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3;
        if ((i2 & 64) == 0) {
            i3 = i;
        } else {
            i3 = 0;
        }
        this(str, str2, z, usageTotals, d, list, i3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final UsageTotals getTotals() {
        return this.totals;
    }

    public final double getShare() {
        return this.share;
    }

    public final List<ModelUsage> getModels() {
        return this.models;
    }

    public final int getOrder() {
        return this.order;
    }
}
