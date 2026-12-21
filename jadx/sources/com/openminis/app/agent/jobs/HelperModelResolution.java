package com.openminis.app.agent.jobs;

import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelTierResolver.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008f\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00066"}, d2 = {"Lcom/openminis/app/agent/jobs/HelperModelResolution;", "", "bindingJson", "", "seedModelId", "modelLabel", "tierUsed", "Lcom/openminis/app/agent/jobs/HelperModelTier;", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/openminis/app/agent/jobs/HelperModelOrigin;", "modelGroupUnavailable", "", "modelGroupName", "resolvedEntryId", "resolvedProviderLabel", "resolvedProviderType", "resolvedModelId", "resolvedModelName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/HelperModelTier;Lcom/openminis/app/agent/jobs/HelperModelOrigin;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBindingJson", "()Ljava/lang/String;", "getSeedModelId", "getModelLabel", "getTierUsed", "()Lcom/openminis/app/agent/jobs/HelperModelTier;", "getOrigin", "()Lcom/openminis/app/agent/jobs/HelperModelOrigin;", "getModelGroupUnavailable", "()Z", "getModelGroupName", "getResolvedEntryId", "getResolvedProviderLabel", "getResolvedProviderType", "getResolvedModelId", "getResolvedModelName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HelperModelResolution {
    public static final int $stable = 0;
    private final String bindingJson;
    private final String modelGroupName;
    private final boolean modelGroupUnavailable;
    private final String modelLabel;
    private final HelperModelOrigin origin;
    private final String resolvedEntryId;
    private final String resolvedModelId;
    private final String resolvedModelName;
    private final String resolvedProviderLabel;
    private final String resolvedProviderType;
    private final String seedModelId;
    private final HelperModelTier tierUsed;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBindingJson() {
        return this.bindingJson;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getResolvedProviderType() {
        return this.resolvedProviderType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getResolvedModelId() {
        return this.resolvedModelId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getResolvedModelName() {
        return this.resolvedModelName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSeedModelId() {
        return this.seedModelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModelLabel() {
        return this.modelLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HelperModelTier getTierUsed() {
        return this.tierUsed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final HelperModelOrigin getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getModelGroupUnavailable() {
        return this.modelGroupUnavailable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getModelGroupName() {
        return this.modelGroupName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getResolvedEntryId() {
        return this.resolvedEntryId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getResolvedProviderLabel() {
        return this.resolvedProviderLabel;
    }

    public final HelperModelResolution copy(String bindingJson, String seedModelId, String modelLabel, HelperModelTier tierUsed, HelperModelOrigin origin, boolean modelGroupUnavailable, String modelGroupName, String resolvedEntryId, String resolvedProviderLabel, String resolvedProviderType, String resolvedModelId, String resolvedModelName) {
        Intrinsics.checkNotNullParameter(seedModelId, "seedModelId");
        Intrinsics.checkNotNullParameter(modelLabel, "modelLabel");
        Intrinsics.checkNotNullParameter(tierUsed, "tierUsed");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new HelperModelResolution(bindingJson, seedModelId, modelLabel, tierUsed, origin, modelGroupUnavailable, modelGroupName, resolvedEntryId, resolvedProviderLabel, resolvedProviderType, resolvedModelId, resolvedModelName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelperModelResolution)) {
            return false;
        }
        HelperModelResolution helperModelResolution = (HelperModelResolution) other;
        return Intrinsics.areEqual(this.bindingJson, helperModelResolution.bindingJson) && Intrinsics.areEqual(this.seedModelId, helperModelResolution.seedModelId) && Intrinsics.areEqual(this.modelLabel, helperModelResolution.modelLabel) && this.tierUsed == helperModelResolution.tierUsed && this.origin == helperModelResolution.origin && this.modelGroupUnavailable == helperModelResolution.modelGroupUnavailable && Intrinsics.areEqual(this.modelGroupName, helperModelResolution.modelGroupName) && Intrinsics.areEqual(this.resolvedEntryId, helperModelResolution.resolvedEntryId) && Intrinsics.areEqual(this.resolvedProviderLabel, helperModelResolution.resolvedProviderLabel) && Intrinsics.areEqual(this.resolvedProviderType, helperModelResolution.resolvedProviderType) && Intrinsics.areEqual(this.resolvedModelId, helperModelResolution.resolvedModelId) && Intrinsics.areEqual(this.resolvedModelName, helperModelResolution.resolvedModelName);
    }

    public int hashCode() {
        return ((((((((((((((((((((((this.bindingJson == null ? 0 : this.bindingJson.hashCode()) * 31) + this.seedModelId.hashCode()) * 31) + this.modelLabel.hashCode()) * 31) + this.tierUsed.hashCode()) * 31) + this.origin.hashCode()) * 31) + Boolean.hashCode(this.modelGroupUnavailable)) * 31) + (this.modelGroupName == null ? 0 : this.modelGroupName.hashCode())) * 31) + (this.resolvedEntryId == null ? 0 : this.resolvedEntryId.hashCode())) * 31) + (this.resolvedProviderLabel == null ? 0 : this.resolvedProviderLabel.hashCode())) * 31) + (this.resolvedProviderType == null ? 0 : this.resolvedProviderType.hashCode())) * 31) + (this.resolvedModelId == null ? 0 : this.resolvedModelId.hashCode())) * 31) + (this.resolvedModelName != null ? this.resolvedModelName.hashCode() : 0);
    }

    public String toString() {
        return "HelperModelResolution(bindingJson=" + this.bindingJson + ", seedModelId=" + this.seedModelId + ", modelLabel=" + this.modelLabel + ", tierUsed=" + this.tierUsed + ", origin=" + this.origin + ", modelGroupUnavailable=" + this.modelGroupUnavailable + ", modelGroupName=" + this.modelGroupName + ", resolvedEntryId=" + this.resolvedEntryId + ", resolvedProviderLabel=" + this.resolvedProviderLabel + ", resolvedProviderType=" + this.resolvedProviderType + ", resolvedModelId=" + this.resolvedModelId + ", resolvedModelName=" + this.resolvedModelName + ")";
    }

    public HelperModelResolution(String bindingJson, String seedModelId, String modelLabel, HelperModelTier tierUsed, HelperModelOrigin origin, boolean modelGroupUnavailable, String modelGroupName, String resolvedEntryId, String resolvedProviderLabel, String resolvedProviderType, String resolvedModelId, String resolvedModelName) {
        Intrinsics.checkNotNullParameter(seedModelId, "seedModelId");
        Intrinsics.checkNotNullParameter(modelLabel, "modelLabel");
        Intrinsics.checkNotNullParameter(tierUsed, "tierUsed");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.bindingJson = bindingJson;
        this.seedModelId = seedModelId;
        this.modelLabel = modelLabel;
        this.tierUsed = tierUsed;
        this.origin = origin;
        this.modelGroupUnavailable = modelGroupUnavailable;
        this.modelGroupName = modelGroupName;
        this.resolvedEntryId = resolvedEntryId;
        this.resolvedProviderLabel = resolvedProviderLabel;
        this.resolvedProviderType = resolvedProviderType;
        this.resolvedModelId = resolvedModelId;
        this.resolvedModelName = resolvedModelName;
    }

    public /* synthetic */ HelperModelResolution(String str, String str2, String str3, HelperModelTier helperModelTier, HelperModelOrigin helperModelOrigin, boolean z, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, helperModelTier, (i & 16) != 0 ? HelperModelOrigin.INHERITED : helperModelOrigin, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9);
    }

    public final String getBindingJson() {
        return this.bindingJson;
    }

    public final String getSeedModelId() {
        return this.seedModelId;
    }

    public final String getModelLabel() {
        return this.modelLabel;
    }

    public final HelperModelTier getTierUsed() {
        return this.tierUsed;
    }

    public final HelperModelOrigin getOrigin() {
        return this.origin;
    }

    public final boolean getModelGroupUnavailable() {
        return this.modelGroupUnavailable;
    }

    public final String getModelGroupName() {
        return this.modelGroupName;
    }

    public final String getResolvedEntryId() {
        return this.resolvedEntryId;
    }

    public final String getResolvedProviderLabel() {
        return this.resolvedProviderLabel;
    }

    public final String getResolvedProviderType() {
        return this.resolvedProviderType;
    }

    public final String getResolvedModelId() {
        return this.resolvedModelId;
    }

    public final String getResolvedModelName() {
        return this.resolvedModelName;
    }
}
