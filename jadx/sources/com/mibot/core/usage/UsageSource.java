package com.mibot.core.usage;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/usage/UsageSource;", "", "providerId", "", "providerName", "model", "purpose", "Lcom/mibot/core/usage/UsagePurpose;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/usage/UsagePurpose;)V", "getProviderId", "()Ljava/lang/String;", "getProviderName", "getModel", "getPurpose", "()Lcom/mibot/core/usage/UsagePurpose;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageSource {
    private final String model;
    private final String providerId;
    private final String providerName;
    private final UsagePurpose purpose;

    public static /* synthetic */ UsageSource copy$default(UsageSource usageSource, String str, String str2, String str3, UsagePurpose usagePurpose, int i, Object obj) {
        if ((i & 1) != 0) {
            str = usageSource.providerId;
        }
        if ((i & 2) != 0) {
            str2 = usageSource.providerName;
        }
        if ((i & 4) != 0) {
            str3 = usageSource.model;
        }
        if ((i & 8) != 0) {
            usagePurpose = usageSource.purpose;
        }
        return usageSource.copy(str, str2, str3, usagePurpose);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProviderName() {
        return this.providerName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UsagePurpose getPurpose() {
        return this.purpose;
    }

    public final UsageSource copy(String providerId, String providerName, String model, UsagePurpose purpose) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        return new UsageSource(providerId, providerName, model, purpose);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageSource)) {
            return false;
        }
        UsageSource usageSource = (UsageSource) other;
        return Intrinsics.areEqual(this.providerId, usageSource.providerId) && Intrinsics.areEqual(this.providerName, usageSource.providerName) && Intrinsics.areEqual(this.model, usageSource.model) && this.purpose == usageSource.purpose;
    }

    public int hashCode() {
        return (((((this.providerId.hashCode() * 31) + this.providerName.hashCode()) * 31) + this.model.hashCode()) * 31) + this.purpose.hashCode();
    }

    public String toString() {
        return "UsageSource(providerId=" + this.providerId + ", providerName=" + this.providerName + ", model=" + this.model + ", purpose=" + this.purpose + ")";
    }

    public UsageSource(String providerId, String providerName, String model, UsagePurpose purpose) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        this.providerId = providerId;
        this.providerName = providerName;
        this.model = model;
        this.purpose = purpose;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final UsagePurpose getPurpose() {
        return this.purpose;
    }
}
