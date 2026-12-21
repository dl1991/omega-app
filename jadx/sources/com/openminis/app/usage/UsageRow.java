package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003Je\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006'"}, d2 = {"Lcom/openminis/app/usage/UsageRow;", "", "atMs", "", "sessionId", "", "modelId", "sessionModelId", "modelDisplayName", "providerType", "providerInstanceId", "usageJson", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAtMs", "()J", "getSessionId", "()Ljava/lang/String;", "getModelId", "getSessionModelId", "getModelDisplayName", "getProviderType", "getProviderInstanceId", "getUsageJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageRow {
    public static final int $stable = 0;
    private final long atMs;
    private final String modelDisplayName;
    private final String modelId;
    private final String providerInstanceId;
    private final String providerType;
    private final String sessionId;
    private final String sessionModelId;
    private final String usageJson;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSessionModelId() {
        return this.sessionModelId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModelDisplayName() {
        return this.modelDisplayName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProviderType() {
        return this.providerType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUsageJson() {
        return this.usageJson;
    }

    public final UsageRow copy(long atMs, String sessionId, String modelId, String sessionModelId, String modelDisplayName, String providerType, String providerInstanceId, String usageJson) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new UsageRow(atMs, sessionId, modelId, sessionModelId, modelDisplayName, providerType, providerInstanceId, usageJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageRow)) {
            return false;
        }
        UsageRow usageRow = (UsageRow) other;
        return this.atMs == usageRow.atMs && Intrinsics.areEqual(this.sessionId, usageRow.sessionId) && Intrinsics.areEqual(this.modelId, usageRow.modelId) && Intrinsics.areEqual(this.sessionModelId, usageRow.sessionModelId) && Intrinsics.areEqual(this.modelDisplayName, usageRow.modelDisplayName) && Intrinsics.areEqual(this.providerType, usageRow.providerType) && Intrinsics.areEqual(this.providerInstanceId, usageRow.providerInstanceId) && Intrinsics.areEqual(this.usageJson, usageRow.usageJson);
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.atMs) * 31) + this.sessionId.hashCode()) * 31) + (this.modelId == null ? 0 : this.modelId.hashCode())) * 31) + (this.sessionModelId == null ? 0 : this.sessionModelId.hashCode())) * 31) + (this.modelDisplayName == null ? 0 : this.modelDisplayName.hashCode())) * 31) + (this.providerType == null ? 0 : this.providerType.hashCode())) * 31) + (this.providerInstanceId == null ? 0 : this.providerInstanceId.hashCode())) * 31) + (this.usageJson != null ? this.usageJson.hashCode() : 0);
    }

    public String toString() {
        return "UsageRow(atMs=" + this.atMs + ", sessionId=" + this.sessionId + ", modelId=" + this.modelId + ", sessionModelId=" + this.sessionModelId + ", modelDisplayName=" + this.modelDisplayName + ", providerType=" + this.providerType + ", providerInstanceId=" + this.providerInstanceId + ", usageJson=" + this.usageJson + ")";
    }

    public UsageRow(long atMs, String sessionId, String modelId, String sessionModelId, String modelDisplayName, String providerType, String providerInstanceId, String usageJson) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.atMs = atMs;
        this.sessionId = sessionId;
        this.modelId = modelId;
        this.sessionModelId = sessionModelId;
        this.modelDisplayName = modelDisplayName;
        this.providerType = providerType;
        this.providerInstanceId = providerInstanceId;
        this.usageJson = usageJson;
    }

    public /* synthetic */ UsageRow(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, str7);
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getSessionModelId() {
        return this.sessionModelId;
    }

    public final String getModelDisplayName() {
        return this.modelDisplayName;
    }

    public final String getProviderType() {
        return this.providerType;
    }

    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    public final String getUsageJson() {
        return this.usageJson;
    }
}
