package com.openminis.app.ui.chat;

import android.net.Uri;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.data.model.ThinkingLevel;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 J2\u00020\u0001:\u0001JBÓ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f0\nHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0007HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0007HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010/Jà\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00072\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020\u00072\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020HHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010!R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010!R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010!R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010!R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0011\u00101\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b1\u0010!¨\u0006K"}, d2 = {"Lcom/openminis/app/ui/chat/ChatMessage;", "", "id", "", InterfacesKt.DESCRIBED_ROLE, "content", "isStreaming", "", "isAwaitingModelResponse", "imageUris", "", "Landroid/net/Uri;", "attachmentNames", "attachmentUris", "toolBlocks", "Lcom/openminis/app/ui/chat/AssistantBlock;", "thinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "error", "isQueued", "queuedPromptId", "isCompactedHistory", "sourceDbIds", "tokenUsage", "Lcom/openminis/app/ui/chat/ChatTokenUsage;", "completedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Ljava/lang/String;ZLjava/lang/String;ZLjava/util/List;Lcom/openminis/app/ui/chat/ChatTokenUsage;Ljava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getRole", "getContent", "()Z", "getImageUris", "()Ljava/util/List;", "getAttachmentNames", "getAttachmentUris", "getToolBlocks", "getThinkingLevel", "()Lcom/openminis/app/data/model/ThinkingLevel;", "getError", "getQueuedPromptId", "getSourceDbIds", "getTokenUsage", "()Lcom/openminis/app/ui/chat/ChatTokenUsage;", "getCompletedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "isInternalBridge", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Ljava/lang/String;ZLjava/lang/String;ZLjava/util/List;Lcom/openminis/app/ui/chat/ChatTokenUsage;Ljava/lang/Long;)Lcom/openminis/app/ui/chat/ChatMessage;", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatMessage {
    public static final String QUEUED_INTERRUPT_REMINDER_TEXT = "<system-reminder>This note is from the system, not something the user wrote. The user sent the message above while you were in the middle of a task. Decide from that message and the conversation so far whether the earlier task should continue; do not forget or abandon it unless the user explicitly asks you to stop or the message makes clear it is no longer needed. Do not repeat or mention this note.</system-reminder>";
    public static final String SCHEDULED_RESUME_NUDGE_TEXT = "<system-reminder>The scheduled task above has been handled. If the task you were working on before it arrived is not finished yet, continue it now from where you left off; if it is already complete, reply briefly and stop.</system-reminder>";
    private final List<String> attachmentNames;
    private final List<Uri> attachmentUris;
    private final Long completedAt;
    private final String content;
    private final String error;
    private final String id;
    private final List<Uri> imageUris;
    private final boolean isAwaitingModelResponse;
    private final boolean isCompactedHistory;
    private final boolean isQueued;
    private final boolean isStreaming;
    private final String queuedPromptId;
    private final String role;
    private final List<String> sourceDbIds;
    private final ThinkingLevel thinkingLevel;
    private final ChatTokenUsage tokenUsage;
    private final List<AssistantBlock> toolBlocks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static final String INTERNAL_BRIDGE_TEXT = "(Interrupted mid-task by a new user message. Decide based on the new message and overall context whether the prior task should continue — do not forget or abandon it unless the user explicitly says to stop, or the new message makes clear it is no longer needed.)";
    public static final String SCHEDULED_INSERT_BRIDGE_TEXT = "(Pausing briefly between tool calls: a scheduled task has just fired and is delivered next. I will deal with it, then pick up the task I was working on where I left off.)";
    private static final List<String> INTERNAL_BRIDGE_TEXTS = CollectionsKt.listOf((Object[]) new String[]{INTERNAL_BRIDGE_TEXT, SCHEDULED_INSERT_BRIDGE_TEXT, "(Interrupted mid-task to handle your new message. Will return to the prior task after.)"});

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ThinkingLevel getThinkingLevel() {
        return this.thinkingLevel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsQueued() {
        return this.isQueued;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getQueuedPromptId() {
        return this.queuedPromptId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsCompactedHistory() {
        return this.isCompactedHistory;
    }

    public final List<String> component15() {
        return this.sourceDbIds;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ChatTokenUsage getTokenUsage() {
        return this.tokenUsage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getCompletedAt() {
        return this.completedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsStreaming() {
        return this.isStreaming;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAwaitingModelResponse() {
        return this.isAwaitingModelResponse;
    }

    public final List<Uri> component6() {
        return this.imageUris;
    }

    public final List<String> component7() {
        return this.attachmentNames;
    }

    public final List<Uri> component8() {
        return this.attachmentUris;
    }

    public final List<AssistantBlock> component9() {
        return this.toolBlocks;
    }

    public final ChatMessage copy(String id, String role, String content, boolean isStreaming, boolean isAwaitingModelResponse, List<? extends Uri> imageUris, List<String> attachmentNames, List<? extends Uri> attachmentUris, List<AssistantBlock> toolBlocks, ThinkingLevel thinkingLevel, String error, boolean isQueued, String queuedPromptId, boolean isCompactedHistory, List<String> sourceDbIds, ChatTokenUsage tokenUsage, Long completedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        Intrinsics.checkNotNullParameter(attachmentNames, "attachmentNames");
        Intrinsics.checkNotNullParameter(attachmentUris, "attachmentUris");
        Intrinsics.checkNotNullParameter(toolBlocks, "toolBlocks");
        Intrinsics.checkNotNullParameter(sourceDbIds, "sourceDbIds");
        return new ChatMessage(id, role, content, isStreaming, isAwaitingModelResponse, imageUris, attachmentNames, attachmentUris, toolBlocks, thinkingLevel, error, isQueued, queuedPromptId, isCompactedHistory, sourceDbIds, tokenUsage, completedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessage)) {
            return false;
        }
        ChatMessage chatMessage = (ChatMessage) other;
        return Intrinsics.areEqual(this.id, chatMessage.id) && Intrinsics.areEqual(this.role, chatMessage.role) && Intrinsics.areEqual(this.content, chatMessage.content) && this.isStreaming == chatMessage.isStreaming && this.isAwaitingModelResponse == chatMessage.isAwaitingModelResponse && Intrinsics.areEqual(this.imageUris, chatMessage.imageUris) && Intrinsics.areEqual(this.attachmentNames, chatMessage.attachmentNames) && Intrinsics.areEqual(this.attachmentUris, chatMessage.attachmentUris) && Intrinsics.areEqual(this.toolBlocks, chatMessage.toolBlocks) && this.thinkingLevel == chatMessage.thinkingLevel && Intrinsics.areEqual(this.error, chatMessage.error) && this.isQueued == chatMessage.isQueued && Intrinsics.areEqual(this.queuedPromptId, chatMessage.queuedPromptId) && this.isCompactedHistory == chatMessage.isCompactedHistory && Intrinsics.areEqual(this.sourceDbIds, chatMessage.sourceDbIds) && Intrinsics.areEqual(this.tokenUsage, chatMessage.tokenUsage) && Intrinsics.areEqual(this.completedAt, chatMessage.completedAt);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.role.hashCode()) * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.isStreaming)) * 31) + Boolean.hashCode(this.isAwaitingModelResponse)) * 31) + this.imageUris.hashCode()) * 31) + this.attachmentNames.hashCode()) * 31) + this.attachmentUris.hashCode()) * 31) + this.toolBlocks.hashCode()) * 31) + (this.thinkingLevel == null ? 0 : this.thinkingLevel.hashCode())) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + Boolean.hashCode(this.isQueued)) * 31) + (this.queuedPromptId == null ? 0 : this.queuedPromptId.hashCode())) * 31) + Boolean.hashCode(this.isCompactedHistory)) * 31) + this.sourceDbIds.hashCode()) * 31) + (this.tokenUsage == null ? 0 : this.tokenUsage.hashCode())) * 31) + (this.completedAt != null ? this.completedAt.hashCode() : 0);
    }

    public String toString() {
        return "ChatMessage(id=" + this.id + ", role=" + this.role + ", content=" + this.content + ", isStreaming=" + this.isStreaming + ", isAwaitingModelResponse=" + this.isAwaitingModelResponse + ", imageUris=" + this.imageUris + ", attachmentNames=" + this.attachmentNames + ", attachmentUris=" + this.attachmentUris + ", toolBlocks=" + this.toolBlocks + ", thinkingLevel=" + this.thinkingLevel + ", error=" + this.error + ", isQueued=" + this.isQueued + ", queuedPromptId=" + this.queuedPromptId + ", isCompactedHistory=" + this.isCompactedHistory + ", sourceDbIds=" + this.sourceDbIds + ", tokenUsage=" + this.tokenUsage + ", completedAt=" + this.completedAt + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatMessage(String id, String role, String content, boolean isStreaming, boolean isAwaitingModelResponse, List<? extends Uri> imageUris, List<String> attachmentNames, List<? extends Uri> attachmentUris, List<AssistantBlock> toolBlocks, ThinkingLevel thinkingLevel, String error, boolean isQueued, String queuedPromptId, boolean isCompactedHistory, List<String> sourceDbIds, ChatTokenUsage tokenUsage, Long completedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        Intrinsics.checkNotNullParameter(attachmentNames, "attachmentNames");
        Intrinsics.checkNotNullParameter(attachmentUris, "attachmentUris");
        Intrinsics.checkNotNullParameter(toolBlocks, "toolBlocks");
        Intrinsics.checkNotNullParameter(sourceDbIds, "sourceDbIds");
        this.id = id;
        this.role = role;
        this.content = content;
        this.isStreaming = isStreaming;
        this.isAwaitingModelResponse = isAwaitingModelResponse;
        this.imageUris = imageUris;
        this.attachmentNames = attachmentNames;
        this.attachmentUris = attachmentUris;
        this.toolBlocks = toolBlocks;
        this.thinkingLevel = thinkingLevel;
        this.error = error;
        this.isQueued = isQueued;
        this.queuedPromptId = queuedPromptId;
        this.isCompactedHistory = isCompactedHistory;
        this.sourceDbIds = sourceDbIds;
        this.tokenUsage = tokenUsage;
        this.completedAt = completedAt;
    }

    public /* synthetic */ ChatMessage(String str, String str2, String str3, boolean z, boolean z2, List list, List list2, List list3, List list4, ThinkingLevel thinkingLevel, String str4, boolean z3, String str5, boolean z4, List list5, ChatTokenUsage chatTokenUsage, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? CollectionsKt.emptyList() : list2, (i & 128) != 0 ? CollectionsKt.emptyList() : list3, (i & 256) != 0 ? CollectionsKt.emptyList() : list4, (i & 512) != 0 ? null : thinkingLevel, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? false : z3, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? false : z4, (i & 16384) != 0 ? CollectionsKt.emptyList() : list5, (32768 & i) != 0 ? null : chatTokenUsage, (i & 65536) != 0 ? null : l);
    }

    public final String getId() {
        return this.id;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean isStreaming() {
        return this.isStreaming;
    }

    public final boolean isAwaitingModelResponse() {
        return this.isAwaitingModelResponse;
    }

    public final List<Uri> getImageUris() {
        return this.imageUris;
    }

    public final List<String> getAttachmentNames() {
        return this.attachmentNames;
    }

    public final List<Uri> getAttachmentUris() {
        return this.attachmentUris;
    }

    public final List<AssistantBlock> getToolBlocks() {
        return this.toolBlocks;
    }

    public final ThinkingLevel getThinkingLevel() {
        return this.thinkingLevel;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean isQueued() {
        return this.isQueued;
    }

    public final String getQueuedPromptId() {
        return this.queuedPromptId;
    }

    public final boolean isCompactedHistory() {
        return this.isCompactedHistory;
    }

    public final List<String> getSourceDbIds() {
        return this.sourceDbIds;
    }

    public final ChatTokenUsage getTokenUsage() {
        return this.tokenUsage;
    }

    public final Long getCompletedAt() {
        return this.completedAt;
    }

    public final boolean isInternalBridge() {
        return Intrinsics.areEqual(this.role, "assistant") && INSTANCE.isInternalBridgeText(this.content);
    }

    /* JADX INFO: compiled from: ChatModels.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/ChatMessage$Companion;", "", "<init>", "()V", "INTERNAL_BRIDGE_TEXT", "", "SCHEDULED_RESUME_NUDGE_TEXT", "SCHEDULED_INSERT_BRIDGE_TEXT", "QUEUED_INTERRUPT_REMINDER_TEXT", "INTERNAL_BRIDGE_TEXTS", "", "isInternalBridgeText", "", "text", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isInternalBridgeText(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            String trimmed = StringsKt.trim((CharSequence) text).toString();
            Iterable $this$any$iv = ChatMessage.INTERNAL_BRIDGE_TEXTS;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (Intrinsics.areEqual(trimmed, it)) {
                    return true;
                }
            }
            return false;
        }
    }
}
