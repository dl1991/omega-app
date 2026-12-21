package com.openminis.app.ui.chat.share;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareCell;", "", "kind", "Lcom/openminis/app/ui/chat/share/ChatShareCell$Kind;", "messageId", "", "blockId", "unitId", "<init>", "(Lcom/openminis/app/ui/chat/share/ChatShareCell$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/ui/chat/share/ChatShareCell$Kind;", "getMessageId", "()Ljava/lang/String;", "getBlockId", "getUnitId", "id", "getId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatShareCell {
    public static final int $stable = 0;
    private final String blockId;
    private final Kind kind;
    private final String messageId;
    private final String unitId;

    public static /* synthetic */ ChatShareCell copy$default(ChatShareCell chatShareCell, Kind kind, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            kind = chatShareCell.kind;
        }
        if ((i & 2) != 0) {
            str = chatShareCell.messageId;
        }
        if ((i & 4) != 0) {
            str2 = chatShareCell.blockId;
        }
        if ((i & 8) != 0) {
            str3 = chatShareCell.unitId;
        }
        return chatShareCell.copy(kind, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBlockId() {
        return this.blockId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUnitId() {
        return this.unitId;
    }

    public final ChatShareCell copy(Kind kind, String messageId, String blockId, String unitId) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        return new ChatShareCell(kind, messageId, blockId, unitId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatShareCell)) {
            return false;
        }
        ChatShareCell chatShareCell = (ChatShareCell) other;
        return this.kind == chatShareCell.kind && Intrinsics.areEqual(this.messageId, chatShareCell.messageId) && Intrinsics.areEqual(this.blockId, chatShareCell.blockId) && Intrinsics.areEqual(this.unitId, chatShareCell.unitId);
    }

    public int hashCode() {
        return (((((this.kind.hashCode() * 31) + this.messageId.hashCode()) * 31) + (this.blockId == null ? 0 : this.blockId.hashCode())) * 31) + this.unitId.hashCode();
    }

    public String toString() {
        return "ChatShareCell(kind=" + this.kind + ", messageId=" + this.messageId + ", blockId=" + this.blockId + ", unitId=" + this.unitId + ")";
    }

    public ChatShareCell(Kind kind, String messageId, String blockId, String unitId) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        this.kind = kind;
        this.messageId = messageId;
        this.blockId = blockId;
        this.unitId = unitId;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getBlockId() {
        return this.blockId;
    }

    public final String getUnitId() {
        return this.unitId;
    }

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareCell$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "USER", "CALLBACK", "TEXT", "TOOL", "THINKING", "NOTE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        USER,
        CALLBACK,
        TEXT,
        TOOL,
        THINKING,
        NOTE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public final String getId() {
        if (this.blockId != null) {
            return this.messageId + "/" + this.blockId;
        }
        if (this.kind != Kind.NOTE) {
            return this.messageId;
        }
        return this.messageId + "/error";
    }
}
