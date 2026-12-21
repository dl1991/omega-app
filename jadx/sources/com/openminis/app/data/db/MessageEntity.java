package com.openminis.app.data.db;

import com.mibot.core.uistate.InterfacesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J´\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u000bHÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0016\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017¨\u0006@"}, d2 = {"Lcom/openminis/app/data/db/MessageEntity;", "", "id", "", "sessionId", InterfacesKt.DESCRIBED_ROLE, "partsJson", "createdAt", "", "tokenUsage", "sortOrder", "", "reasoningContent", "streamInterruptCount", "updatedAt", "errorInfo", "modelId", "modelDisplayName", "providerType", "providerInstanceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILjava/lang/String;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSessionId", "getRole", "getPartsJson", "getCreatedAt", "()J", "getTokenUsage", "getSortOrder", "()I", "getReasoningContent", "getStreamInterruptCount", "getUpdatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getErrorInfo", "getModelId", "getModelDisplayName", "getProviderType", "getProviderInstanceId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILjava/lang/String;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/openminis/app/data/db/MessageEntity;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MessageEntity {
    public static final int $stable = 0;
    private final long createdAt;
    private final String errorInfo;
    private final String id;
    private final String modelDisplayName;
    private final String modelId;
    private final String partsJson;
    private final String providerInstanceId;
    private final String providerType;
    private final String reasoningContent;
    private final String role;
    private final String sessionId;
    private final int sortOrder;
    private final int streamInterruptCount;
    private final String tokenUsage;
    private final Long updatedAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getErrorInfo() {
        return this.errorInfo;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getModelDisplayName() {
        return this.modelDisplayName;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getProviderType() {
        return this.providerType;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPartsJson() {
        return this.partsJson;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTokenUsage() {
        return this.tokenUsage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSortOrder() {
        return this.sortOrder;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReasoningContent() {
        return this.reasoningContent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getStreamInterruptCount() {
        return this.streamInterruptCount;
    }

    public final MessageEntity copy(String id, String sessionId, String role, String partsJson, long createdAt, String tokenUsage, int sortOrder, String reasoningContent, int streamInterruptCount, Long updatedAt, String errorInfo, String modelId, String modelDisplayName, String providerType, String providerInstanceId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        return new MessageEntity(id, sessionId, role, partsJson, createdAt, tokenUsage, sortOrder, reasoningContent, streamInterruptCount, updatedAt, errorInfo, modelId, modelDisplayName, providerType, providerInstanceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageEntity)) {
            return false;
        }
        MessageEntity messageEntity = (MessageEntity) other;
        return Intrinsics.areEqual(this.id, messageEntity.id) && Intrinsics.areEqual(this.sessionId, messageEntity.sessionId) && Intrinsics.areEqual(this.role, messageEntity.role) && Intrinsics.areEqual(this.partsJson, messageEntity.partsJson) && this.createdAt == messageEntity.createdAt && Intrinsics.areEqual(this.tokenUsage, messageEntity.tokenUsage) && this.sortOrder == messageEntity.sortOrder && Intrinsics.areEqual(this.reasoningContent, messageEntity.reasoningContent) && this.streamInterruptCount == messageEntity.streamInterruptCount && Intrinsics.areEqual(this.updatedAt, messageEntity.updatedAt) && Intrinsics.areEqual(this.errorInfo, messageEntity.errorInfo) && Intrinsics.areEqual(this.modelId, messageEntity.modelId) && Intrinsics.areEqual(this.modelDisplayName, messageEntity.modelDisplayName) && Intrinsics.areEqual(this.providerType, messageEntity.providerType) && Intrinsics.areEqual(this.providerInstanceId, messageEntity.providerInstanceId);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.id.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.role.hashCode()) * 31) + this.partsJson.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + (this.tokenUsage == null ? 0 : this.tokenUsage.hashCode())) * 31) + Integer.hashCode(this.sortOrder)) * 31) + (this.reasoningContent == null ? 0 : this.reasoningContent.hashCode())) * 31) + Integer.hashCode(this.streamInterruptCount)) * 31) + (this.updatedAt == null ? 0 : this.updatedAt.hashCode())) * 31) + (this.errorInfo == null ? 0 : this.errorInfo.hashCode())) * 31) + (this.modelId == null ? 0 : this.modelId.hashCode())) * 31) + (this.modelDisplayName == null ? 0 : this.modelDisplayName.hashCode())) * 31) + (this.providerType == null ? 0 : this.providerType.hashCode())) * 31) + (this.providerInstanceId != null ? this.providerInstanceId.hashCode() : 0);
    }

    public String toString() {
        return "MessageEntity(id=" + this.id + ", sessionId=" + this.sessionId + ", role=" + this.role + ", partsJson=" + this.partsJson + ", createdAt=" + this.createdAt + ", tokenUsage=" + this.tokenUsage + ", sortOrder=" + this.sortOrder + ", reasoningContent=" + this.reasoningContent + ", streamInterruptCount=" + this.streamInterruptCount + ", updatedAt=" + this.updatedAt + ", errorInfo=" + this.errorInfo + ", modelId=" + this.modelId + ", modelDisplayName=" + this.modelDisplayName + ", providerType=" + this.providerType + ", providerInstanceId=" + this.providerInstanceId + ")";
    }

    public MessageEntity(String id, String sessionId, String role, String partsJson, long createdAt, String tokenUsage, int sortOrder, String reasoningContent, int streamInterruptCount, Long updatedAt, String errorInfo, String modelId, String modelDisplayName, String providerType, String providerInstanceId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        this.id = id;
        this.sessionId = sessionId;
        this.role = role;
        this.partsJson = partsJson;
        this.createdAt = createdAt;
        this.tokenUsage = tokenUsage;
        this.sortOrder = sortOrder;
        this.reasoningContent = reasoningContent;
        this.streamInterruptCount = streamInterruptCount;
        this.updatedAt = updatedAt;
        this.errorInfo = errorInfo;
        this.modelId = modelId;
        this.modelDisplayName = modelDisplayName;
        this.providerType = providerType;
        this.providerInstanceId = providerInstanceId;
    }

    public /* synthetic */ MessageEntity(String str, String str2, String str3, String str4, long j, String str5, int i, String str6, int i2, Long l, String str7, String str8, String str9, String str10, String str11, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j, (i3 & 32) != 0 ? null : str5, i, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? null : l, (i3 & 1024) != 0 ? null : str7, (i3 & 2048) != 0 ? null : str8, (i3 & 4096) != 0 ? null : str9, (i3 & 8192) != 0 ? null : str10, (i3 & 16384) != 0 ? null : str11);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getPartsJson() {
        return this.partsJson;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getTokenUsage() {
        return this.tokenUsage;
    }

    public final int getSortOrder() {
        return this.sortOrder;
    }

    public final String getReasoningContent() {
        return this.reasoningContent;
    }

    public final int getStreamInterruptCount() {
        return this.streamInterruptCount;
    }

    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getErrorInfo() {
        return this.errorInfo;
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

    public final String getProviderInstanceId() {
        return this.providerInstanceId;
    }
}
