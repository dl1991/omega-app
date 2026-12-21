package com.openminis.app.data.repository;

import com.mibot.core.uistate.InterfacesKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J[\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006)"}, d2 = {"Lcom/openminis/app/data/repository/MessagePageItem;", "", "messageId", "", InterfacesKt.DESCRIBED_ROLE, "createdAt", "", "text", "truncated", "", "toolUses", "", "Lcom/openminis/app/data/repository/OffloadToolUse;", "toolResults", "Lcom/openminis/app/data/repository/OffloadToolResult;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "getMessageId", "()Ljava/lang/String;", "getRole", "getCreatedAt", "()J", "getText", "getTruncated", "()Z", "getToolUses", "()Ljava/util/List;", "getToolResults", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MessagePageItem {
    public static final int $stable = 8;
    private final long createdAt;
    private final String messageId;
    private final String role;
    private final String text;
    private final List<OffloadToolResult> toolResults;
    private final List<OffloadToolUse> toolUses;
    private final boolean truncated;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    public final List<OffloadToolUse> component6() {
        return this.toolUses;
    }

    public final List<OffloadToolResult> component7() {
        return this.toolResults;
    }

    public final MessagePageItem copy(String messageId, String role, long createdAt, String text, boolean truncated, List<OffloadToolUse> toolUses, List<OffloadToolResult> toolResults) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(toolUses, "toolUses");
        Intrinsics.checkNotNullParameter(toolResults, "toolResults");
        return new MessagePageItem(messageId, role, createdAt, text, truncated, toolUses, toolResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagePageItem)) {
            return false;
        }
        MessagePageItem messagePageItem = (MessagePageItem) other;
        return Intrinsics.areEqual(this.messageId, messagePageItem.messageId) && Intrinsics.areEqual(this.role, messagePageItem.role) && this.createdAt == messagePageItem.createdAt && Intrinsics.areEqual(this.text, messagePageItem.text) && this.truncated == messagePageItem.truncated && Intrinsics.areEqual(this.toolUses, messagePageItem.toolUses) && Intrinsics.areEqual(this.toolResults, messagePageItem.toolResults);
    }

    public int hashCode() {
        return (((((((((((this.messageId.hashCode() * 31) + this.role.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.truncated)) * 31) + this.toolUses.hashCode()) * 31) + this.toolResults.hashCode();
    }

    public String toString() {
        return "MessagePageItem(messageId=" + this.messageId + ", role=" + this.role + ", createdAt=" + this.createdAt + ", text=" + this.text + ", truncated=" + this.truncated + ", toolUses=" + this.toolUses + ", toolResults=" + this.toolResults + ")";
    }

    public MessagePageItem(String messageId, String role, long createdAt, String text, boolean truncated, List<OffloadToolUse> toolUses, List<OffloadToolResult> toolResults) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(toolUses, "toolUses");
        Intrinsics.checkNotNullParameter(toolResults, "toolResults");
        this.messageId = messageId;
        this.role = role;
        this.createdAt = createdAt;
        this.text = text;
        this.truncated = truncated;
        this.toolUses = toolUses;
        this.toolResults = toolResults;
    }

    public /* synthetic */ MessagePageItem(String str, String str2, long j, String str3, boolean z, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, str3, (i & 16) != 0 ? false : z, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getRole() {
        return this.role;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }

    public final List<OffloadToolUse> getToolUses() {
        return this.toolUses;
    }

    public final List<OffloadToolResult> getToolResults() {
        return this.toolResults;
    }
}
