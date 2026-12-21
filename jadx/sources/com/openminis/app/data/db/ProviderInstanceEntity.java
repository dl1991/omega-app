package com.openminis.app.data.db;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderInstanceEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\u0012HÆ\u0003J\u009d\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\tHÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001cR\u0016\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00069"}, d2 = {"Lcom/openminis/app/data/db/ProviderInstanceEntity;", "", "id", "", "label", "providerType", "credentialType", "customBaseURL", "appendV1Suffix", "", "useResponsesAPI", "azureMode", "imageEndpointMode", "imageEndpointResolved", "customUserAgent", "isEnabled", "sortOrder", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJ)V", "getId", "()Ljava/lang/String;", "getLabel", "getProviderType", "getCredentialType", "getCustomBaseURL", "getAppendV1Suffix", "()I", "getUseResponsesAPI", "getAzureMode", "getImageEndpointMode", "getImageEndpointResolved", "getCustomUserAgent", "getSortOrder", "getCreatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderInstanceEntity {
    public static final int $stable = 0;
    private final int appendV1Suffix;
    private final int azureMode;
    private final long createdAt;
    private final String credentialType;
    private final String customBaseURL;
    private final String customUserAgent;
    private final String id;
    private final String imageEndpointMode;
    private final String imageEndpointResolved;
    private final int isEnabled;
    private final String label;
    private final String providerType;
    private final int sortOrder;
    private final int useResponsesAPI;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getImageEndpointResolved() {
        return this.imageEndpointResolved;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCustomUserAgent() {
        return this.customUserAgent;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProviderType() {
        return this.providerType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCredentialType() {
        return this.credentialType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCustomBaseURL() {
        return this.customBaseURL;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAppendV1Suffix() {
        return this.appendV1Suffix;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUseResponsesAPI() {
        return this.useResponsesAPI;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAzureMode() {
        return this.azureMode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getImageEndpointMode() {
        return this.imageEndpointMode;
    }

    public final ProviderInstanceEntity copy(String id, String label, String providerType, String credentialType, String customBaseURL, int appendV1Suffix, int useResponsesAPI, int azureMode, String imageEndpointMode, String imageEndpointResolved, String customUserAgent, int isEnabled, int sortOrder, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(credentialType, "credentialType");
        return new ProviderInstanceEntity(id, label, providerType, credentialType, customBaseURL, appendV1Suffix, useResponsesAPI, azureMode, imageEndpointMode, imageEndpointResolved, customUserAgent, isEnabled, sortOrder, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderInstanceEntity)) {
            return false;
        }
        ProviderInstanceEntity providerInstanceEntity = (ProviderInstanceEntity) other;
        return Intrinsics.areEqual(this.id, providerInstanceEntity.id) && Intrinsics.areEqual(this.label, providerInstanceEntity.label) && Intrinsics.areEqual(this.providerType, providerInstanceEntity.providerType) && Intrinsics.areEqual(this.credentialType, providerInstanceEntity.credentialType) && Intrinsics.areEqual(this.customBaseURL, providerInstanceEntity.customBaseURL) && this.appendV1Suffix == providerInstanceEntity.appendV1Suffix && this.useResponsesAPI == providerInstanceEntity.useResponsesAPI && this.azureMode == providerInstanceEntity.azureMode && Intrinsics.areEqual(this.imageEndpointMode, providerInstanceEntity.imageEndpointMode) && Intrinsics.areEqual(this.imageEndpointResolved, providerInstanceEntity.imageEndpointResolved) && Intrinsics.areEqual(this.customUserAgent, providerInstanceEntity.customUserAgent) && this.isEnabled == providerInstanceEntity.isEnabled && this.sortOrder == providerInstanceEntity.sortOrder && this.createdAt == providerInstanceEntity.createdAt;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.providerType.hashCode()) * 31) + this.credentialType.hashCode()) * 31) + (this.customBaseURL == null ? 0 : this.customBaseURL.hashCode())) * 31) + Integer.hashCode(this.appendV1Suffix)) * 31) + Integer.hashCode(this.useResponsesAPI)) * 31) + Integer.hashCode(this.azureMode)) * 31) + (this.imageEndpointMode == null ? 0 : this.imageEndpointMode.hashCode())) * 31) + (this.imageEndpointResolved == null ? 0 : this.imageEndpointResolved.hashCode())) * 31) + (this.customUserAgent != null ? this.customUserAgent.hashCode() : 0)) * 31) + Integer.hashCode(this.isEnabled)) * 31) + Integer.hashCode(this.sortOrder)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "ProviderInstanceEntity(id=" + this.id + ", label=" + this.label + ", providerType=" + this.providerType + ", credentialType=" + this.credentialType + ", customBaseURL=" + this.customBaseURL + ", appendV1Suffix=" + this.appendV1Suffix + ", useResponsesAPI=" + this.useResponsesAPI + ", azureMode=" + this.azureMode + ", imageEndpointMode=" + this.imageEndpointMode + ", imageEndpointResolved=" + this.imageEndpointResolved + ", customUserAgent=" + this.customUserAgent + ", isEnabled=" + this.isEnabled + ", sortOrder=" + this.sortOrder + ", createdAt=" + this.createdAt + ")";
    }

    public ProviderInstanceEntity(String id, String label, String providerType, String credentialType, String customBaseURL, int appendV1Suffix, int useResponsesAPI, int azureMode, String imageEndpointMode, String imageEndpointResolved, String customUserAgent, int isEnabled, int sortOrder, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(providerType, "providerType");
        Intrinsics.checkNotNullParameter(credentialType, "credentialType");
        this.id = id;
        this.label = label;
        this.providerType = providerType;
        this.credentialType = credentialType;
        this.customBaseURL = customBaseURL;
        this.appendV1Suffix = appendV1Suffix;
        this.useResponsesAPI = useResponsesAPI;
        this.azureMode = azureMode;
        this.imageEndpointMode = imageEndpointMode;
        this.imageEndpointResolved = imageEndpointResolved;
        this.customUserAgent = customUserAgent;
        this.isEnabled = isEnabled;
        this.sortOrder = sortOrder;
        this.createdAt = createdAt;
    }

    public /* synthetic */ ProviderInstanceEntity(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, String str6, String str7, String str8, int i4, int i5, long j, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i6 & 16) != 0 ? null : str5, (i6 & 32) != 0 ? 1 : i, (i6 & 64) != 0 ? 0 : i2, (i6 & 128) != 0 ? 0 : i3, (i6 & 256) != 0 ? null : str6, (i6 & 512) != 0 ? null : str7, (i6 & 1024) != 0 ? null : str8, (i6 & 2048) != 0 ? 1 : i4, (i6 & 4096) != 0 ? 0 : i5, j);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getProviderType() {
        return this.providerType;
    }

    public final String getCredentialType() {
        return this.credentialType;
    }

    public final String getCustomBaseURL() {
        return this.customBaseURL;
    }

    public final int getAppendV1Suffix() {
        return this.appendV1Suffix;
    }

    public final int getUseResponsesAPI() {
        return this.useResponsesAPI;
    }

    public final int getAzureMode() {
        return this.azureMode;
    }

    public final String getImageEndpointMode() {
        return this.imageEndpointMode;
    }

    public final String getImageEndpointResolved() {
        return this.imageEndpointResolved;
    }

    public final String getCustomUserAgent() {
        return this.customUserAgent;
    }

    public final int isEnabled() {
        return this.isEnabled;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }
}
