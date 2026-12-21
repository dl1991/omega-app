package com.openminis.app.data.db;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSessionEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B³\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010:\u001a\u00020\u000eHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÂ\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020-2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\u000eHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0016\u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0018R\u0011\u0010,\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b,\u0010.¨\u0006E"}, d2 = {"Lcom/openminis/app/data/db/ChatSessionEntity;", "", "id", "", ChatSearchUnits.TITLE, "modelId", "createdAt", "", "updatedAt", "category", "lastMessage", "modelBinding", "source", "memoryEnabled", "", "pinnedAt", "editCount", "thinkingOverride", "folderId", "parentSessionId", "parentToolUseId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getModelId", "getCreatedAt", "()J", "getUpdatedAt", "getCategory", "getLastMessage", "getModelBinding", "getSource", "getMemoryEnabled", "()I", "getPinnedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEditCount", "getThinkingOverride", "getFolderId", "getParentSessionId", "getParentToolUseId", "isChild", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/openminis/app/data/db/ChatSessionEntity;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatSessionEntity {
    public static final int $stable = 0;
    private final String category;
    private final long createdAt;
    private final int editCount;
    private final String folderId;
    private final String id;
    private final String lastMessage;
    private final int memoryEnabled;
    private final String modelBinding;
    private final String modelId;
    private final String parentSessionId;
    private final String parentToolUseId;
    private final Long pinnedAt;
    private final String source;
    private final String thinkingOverride;
    private final String title;
    private final long updatedAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getMemoryEnabled() {
        return this.memoryEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getPinnedAt() {
        return this.pinnedAt;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getEditCount() {
        return this.editCount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getThinkingOverride() {
        return this.thinkingOverride;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getFolderId() {
        return this.folderId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getParentSessionId() {
        return this.parentSessionId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getParentToolUseId() {
        return this.parentToolUseId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastMessage() {
        return this.lastMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getModelBinding() {
        return this.modelBinding;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final ChatSessionEntity copy(String id, String title, String modelId, long createdAt, long updatedAt, String category, String lastMessage, String modelBinding, String source, int memoryEnabled, Long pinnedAt, int editCount, String thinkingOverride, String folderId, String parentSessionId, String parentToolUseId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return new ChatSessionEntity(id, title, modelId, createdAt, updatedAt, category, lastMessage, modelBinding, source, memoryEnabled, pinnedAt, editCount, thinkingOverride, folderId, parentSessionId, parentToolUseId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatSessionEntity)) {
            return false;
        }
        ChatSessionEntity chatSessionEntity = (ChatSessionEntity) other;
        return Intrinsics.areEqual(this.id, chatSessionEntity.id) && Intrinsics.areEqual(this.title, chatSessionEntity.title) && Intrinsics.areEqual(this.modelId, chatSessionEntity.modelId) && this.createdAt == chatSessionEntity.createdAt && this.updatedAt == chatSessionEntity.updatedAt && Intrinsics.areEqual(this.category, chatSessionEntity.category) && Intrinsics.areEqual(this.lastMessage, chatSessionEntity.lastMessage) && Intrinsics.areEqual(this.modelBinding, chatSessionEntity.modelBinding) && Intrinsics.areEqual(this.source, chatSessionEntity.source) && this.memoryEnabled == chatSessionEntity.memoryEnabled && Intrinsics.areEqual(this.pinnedAt, chatSessionEntity.pinnedAt) && this.editCount == chatSessionEntity.editCount && Intrinsics.areEqual(this.thinkingOverride, chatSessionEntity.thinkingOverride) && Intrinsics.areEqual(this.folderId, chatSessionEntity.folderId) && Intrinsics.areEqual(this.parentSessionId, chatSessionEntity.parentSessionId) && Intrinsics.areEqual(this.parentToolUseId, chatSessionEntity.parentToolUseId);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.id.hashCode() * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + this.modelId.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt)) * 31) + (this.category == null ? 0 : this.category.hashCode())) * 31) + (this.lastMessage == null ? 0 : this.lastMessage.hashCode())) * 31) + (this.modelBinding == null ? 0 : this.modelBinding.hashCode())) * 31) + (this.source == null ? 0 : this.source.hashCode())) * 31) + Integer.hashCode(this.memoryEnabled)) * 31) + (this.pinnedAt == null ? 0 : this.pinnedAt.hashCode())) * 31) + Integer.hashCode(this.editCount)) * 31) + (this.thinkingOverride == null ? 0 : this.thinkingOverride.hashCode())) * 31) + (this.folderId == null ? 0 : this.folderId.hashCode())) * 31) + (this.parentSessionId == null ? 0 : this.parentSessionId.hashCode())) * 31) + (this.parentToolUseId != null ? this.parentToolUseId.hashCode() : 0);
    }

    public String toString() {
        return "ChatSessionEntity(id=" + this.id + ", title=" + this.title + ", modelId=" + this.modelId + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", category=" + this.category + ", lastMessage=" + this.lastMessage + ", modelBinding=" + this.modelBinding + ", source=" + this.source + ", memoryEnabled=" + this.memoryEnabled + ", pinnedAt=" + this.pinnedAt + ", editCount=" + this.editCount + ", thinkingOverride=" + this.thinkingOverride + ", folderId=" + this.folderId + ", parentSessionId=" + this.parentSessionId + ", parentToolUseId=" + this.parentToolUseId + ")";
    }

    public ChatSessionEntity(String id, String title, String modelId, long createdAt, long updatedAt, String category, String lastMessage, String modelBinding, String source, int memoryEnabled, Long pinnedAt, int editCount, String thinkingOverride, String folderId, String parentSessionId, String parentToolUseId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        this.id = id;
        this.title = title;
        this.modelId = modelId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.category = category;
        this.lastMessage = lastMessage;
        this.modelBinding = modelBinding;
        this.source = source;
        this.memoryEnabled = memoryEnabled;
        this.pinnedAt = pinnedAt;
        this.editCount = editCount;
        this.thinkingOverride = thinkingOverride;
        this.folderId = folderId;
        this.parentSessionId = parentSessionId;
        this.parentToolUseId = parentToolUseId;
    }

    public /* synthetic */ ChatSessionEntity(String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, String str7, int i, Long l, int i2, String str8, String str9, String str10, String str11, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, str3, j, j2, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? 1 : i, (i3 & 1024) != 0 ? null : l, (i3 & 2048) != 0 ? 0 : i2, (i3 & 4096) != 0 ? null : str8, (i3 & 8192) != 0 ? null : str9, (i3 & 16384) != 0 ? null : str10, (i3 & 32768) != 0 ? null : str11);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getLastMessage() {
        return this.lastMessage;
    }

    public final String getModelBinding() {
        return this.modelBinding;
    }

    public final String getSource() {
        return this.source;
    }

    public final int getMemoryEnabled() {
        return this.memoryEnabled;
    }

    public final Long getPinnedAt() {
        return this.pinnedAt;
    }

    public final int getEditCount() {
        return this.editCount;
    }

    public final String getThinkingOverride() {
        return this.thinkingOverride;
    }

    public final String getFolderId() {
        return this.folderId;
    }

    public final String getParentSessionId() {
        return this.parentSessionId;
    }

    public final String getParentToolUseId() {
        return this.parentToolUseId;
    }

    public final boolean isChild() {
        return this.parentSessionId != null;
    }
}
