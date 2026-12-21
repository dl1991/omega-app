package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinisTextKitSelection.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/TextShardId;", "", "messageId", "", "shardId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getShardId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextShardId {
    public static final int $stable = 0;
    private final String messageId;
    private final String shardId;

    public static /* synthetic */ TextShardId copy$default(TextShardId textShardId, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = textShardId.messageId;
        }
        if ((i & 2) != 0) {
            str2 = textShardId.shardId;
        }
        return textShardId.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShardId() {
        return this.shardId;
    }

    public final TextShardId copy(String messageId, String shardId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(shardId, "shardId");
        return new TextShardId(messageId, shardId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextShardId)) {
            return false;
        }
        TextShardId textShardId = (TextShardId) other;
        return Intrinsics.areEqual(this.messageId, textShardId.messageId) && Intrinsics.areEqual(this.shardId, textShardId.shardId);
    }

    public int hashCode() {
        return (this.messageId.hashCode() * 31) + this.shardId.hashCode();
    }

    public String toString() {
        return "TextShardId(messageId=" + this.messageId + ", shardId=" + this.shardId + ")";
    }

    public TextShardId(String messageId, String shardId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(shardId, "shardId");
        this.messageId = messageId;
        this.shardId = shardId;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getShardId() {
        return this.shardId;
    }
}
