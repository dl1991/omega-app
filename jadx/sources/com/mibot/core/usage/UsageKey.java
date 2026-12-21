package com.mibot.core.usage;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageLedger.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/usage/UsageKey;", "", "providerId", "", "model", "purpose", "Lcom/mibot/core/usage/UsagePurpose;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/usage/UsagePurpose;)V", "getProviderId", "()Ljava/lang/String;", "getModel", "getPurpose", "()Lcom/mibot/core/usage/UsagePurpose;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageKey {
    private final String model;
    private final String providerId;
    private final UsagePurpose purpose;

    public static /* synthetic */ UsageKey copy$default(UsageKey usageKey, String str, String str2, UsagePurpose usagePurpose, int i, Object obj) {
        if ((i & 1) != 0) {
            str = usageKey.providerId;
        }
        if ((i & 2) != 0) {
            str2 = usageKey.model;
        }
        if ((i & 4) != 0) {
            usagePurpose = usageKey.purpose;
        }
        return usageKey.copy(str, str2, usagePurpose);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UsagePurpose getPurpose() {
        return this.purpose;
    }

    public final UsageKey copy(String providerId, String model, UsagePurpose purpose) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        return new UsageKey(providerId, model, purpose);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageKey)) {
            return false;
        }
        UsageKey usageKey = (UsageKey) other;
        return Intrinsics.areEqual(this.providerId, usageKey.providerId) && Intrinsics.areEqual(this.model, usageKey.model) && this.purpose == usageKey.purpose;
    }

    public int hashCode() {
        return (((this.providerId.hashCode() * 31) + this.model.hashCode()) * 31) + this.purpose.hashCode();
    }

    public String toString() {
        return "UsageKey(providerId=" + this.providerId + ", model=" + this.model + ", purpose=" + this.purpose + ")";
    }

    public UsageKey(String providerId, String model, UsagePurpose purpose) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        this.providerId = providerId;
        this.model = model;
        this.purpose = purpose;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final UsagePurpose getPurpose() {
        return this.purpose;
    }
}
