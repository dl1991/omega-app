package com.openminis.app.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelAttributionSnapshot.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/model/ModelAttributionSnapshot;", "", "modelId", "", "displayName", "providerTypeRaw", "providerInstanceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModelId", "()Ljava/lang/String;", "getDisplayName", "getProviderTypeRaw", "getProviderInstanceId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelAttributionSnapshot {
    public static final int $stable = 0;
    private final String displayName;
    private final String modelId;
    private final String providerInstanceId;
    private final String providerTypeRaw;

    public static /* synthetic */ ModelAttributionSnapshot copy$default(ModelAttributionSnapshot modelAttributionSnapshot, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modelAttributionSnapshot.modelId;
        }
        if ((i & 2) != 0) {
            str2 = modelAttributionSnapshot.displayName;
        }
        if ((i & 4) != 0) {
            str3 = modelAttributionSnapshot.providerTypeRaw;
        }
        if ((i & 8) != 0) {
            str4 = modelAttributionSnapshot.providerInstanceId;
        }
        return modelAttributionSnapshot.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProviderTypeRaw() {
        return this.providerTypeRaw;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    public final ModelAttributionSnapshot copy(String modelId, String displayName, String providerTypeRaw, String providerInstanceId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(providerTypeRaw, "providerTypeRaw");
        return new ModelAttributionSnapshot(modelId, displayName, providerTypeRaw, providerInstanceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelAttributionSnapshot)) {
            return false;
        }
        ModelAttributionSnapshot modelAttributionSnapshot = (ModelAttributionSnapshot) other;
        return Intrinsics.areEqual(this.modelId, modelAttributionSnapshot.modelId) && Intrinsics.areEqual(this.displayName, modelAttributionSnapshot.displayName) && Intrinsics.areEqual(this.providerTypeRaw, modelAttributionSnapshot.providerTypeRaw) && Intrinsics.areEqual(this.providerInstanceId, modelAttributionSnapshot.providerInstanceId);
    }

    public int hashCode() {
        return (((((this.modelId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.providerTypeRaw.hashCode()) * 31) + (this.providerInstanceId == null ? 0 : this.providerInstanceId.hashCode());
    }

    public String toString() {
        return "ModelAttributionSnapshot(modelId=" + this.modelId + ", displayName=" + this.displayName + ", providerTypeRaw=" + this.providerTypeRaw + ", providerInstanceId=" + this.providerInstanceId + ")";
    }

    public ModelAttributionSnapshot(String modelId, String displayName, String providerTypeRaw, String providerInstanceId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(providerTypeRaw, "providerTypeRaw");
        this.modelId = modelId;
        this.displayName = displayName;
        this.providerTypeRaw = providerTypeRaw;
        this.providerInstanceId = providerInstanceId;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getProviderTypeRaw() {
        return this.providerTypeRaw;
    }

    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }
}
