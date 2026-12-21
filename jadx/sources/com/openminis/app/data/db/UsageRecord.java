package com.openminis.app.data.db;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageRecord.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006%"}, d2 = {"Lcom/openminis/app/data/db/UsageRecord;", "", "modelId", "", "modelDisplayName", "providerType", "hasSnapshot", "", "tokenUsage", "createdAt", "", "sessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLjava/lang/String;)V", "getModelId", "()Ljava/lang/String;", "getModelDisplayName", "getProviderType", "getHasSnapshot", "()Z", "getTokenUsage", "getCreatedAt", "()J", "getSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageRecord {
    public static final int $stable = 0;
    private final long createdAt;
    private final boolean hasSnapshot;
    private final String modelDisplayName;
    private final String modelId;
    private final String providerType;
    private final String sessionId;
    private final String tokenUsage;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelDisplayName() {
        return this.modelDisplayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProviderType() {
        return this.providerType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasSnapshot() {
        return this.hasSnapshot;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTokenUsage() {
        return this.tokenUsage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final UsageRecord copy(String modelId, String modelDisplayName, String providerType, boolean hasSnapshot, String tokenUsage, long createdAt, String sessionId) {
        Intrinsics.checkNotNullParameter(tokenUsage, "tokenUsage");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new UsageRecord(modelId, modelDisplayName, providerType, hasSnapshot, tokenUsage, createdAt, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageRecord)) {
            return false;
        }
        UsageRecord usageRecord = (UsageRecord) other;
        return Intrinsics.areEqual(this.modelId, usageRecord.modelId) && Intrinsics.areEqual(this.modelDisplayName, usageRecord.modelDisplayName) && Intrinsics.areEqual(this.providerType, usageRecord.providerType) && this.hasSnapshot == usageRecord.hasSnapshot && Intrinsics.areEqual(this.tokenUsage, usageRecord.tokenUsage) && this.createdAt == usageRecord.createdAt && Intrinsics.areEqual(this.sessionId, usageRecord.sessionId);
    }

    public int hashCode() {
        return ((((((((((((this.modelId == null ? 0 : this.modelId.hashCode()) * 31) + (this.modelDisplayName == null ? 0 : this.modelDisplayName.hashCode())) * 31) + (this.providerType != null ? this.providerType.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasSnapshot)) * 31) + this.tokenUsage.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + this.sessionId.hashCode();
    }

    public String toString() {
        return "UsageRecord(modelId=" + this.modelId + ", modelDisplayName=" + this.modelDisplayName + ", providerType=" + this.providerType + ", hasSnapshot=" + this.hasSnapshot + ", tokenUsage=" + this.tokenUsage + ", createdAt=" + this.createdAt + ", sessionId=" + this.sessionId + ")";
    }

    public UsageRecord(String modelId, String modelDisplayName, String providerType, boolean hasSnapshot, String tokenUsage, long createdAt, String sessionId) {
        Intrinsics.checkNotNullParameter(tokenUsage, "tokenUsage");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.modelId = modelId;
        this.modelDisplayName = modelDisplayName;
        this.providerType = providerType;
        this.hasSnapshot = hasSnapshot;
        this.tokenUsage = tokenUsage;
        this.createdAt = createdAt;
        this.sessionId = sessionId;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getModelDisplayName() {
        return this.modelDisplayName;
    }

    public final String getProviderType() {
        return this.providerType;
    }

    public final boolean getHasSnapshot() {
        return this.hasSnapshot;
    }

    public final String getTokenUsage() {
        return this.tokenUsage;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getSessionId() {
        return this.sessionId;
    }
}
