package com.openminis.app.ui.chat.share;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareUnit;", "", "kind", "Lcom/openminis/app/ui/chat/share/ChatShareUnit$Kind;", "messageIds", "", "", "<init>", "(Lcom/openminis/app/ui/chat/share/ChatShareUnit$Kind;Ljava/util/List;)V", "getKind", "()Lcom/openminis/app/ui/chat/share/ChatShareUnit$Kind;", "getMessageIds", "()Ljava/util/List;", "id", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatShareUnit {
    public static final int $stable = 8;
    private final Kind kind;
    private final List<String> messageIds;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatShareUnit copy$default(ChatShareUnit chatShareUnit, Kind kind, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            kind = chatShareUnit.kind;
        }
        if ((i & 2) != 0) {
            list = chatShareUnit.messageIds;
        }
        return chatShareUnit.copy(kind, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    public final List<String> component2() {
        return this.messageIds;
    }

    public final ChatShareUnit copy(Kind kind, List<String> messageIds) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(messageIds, "messageIds");
        return new ChatShareUnit(kind, messageIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatShareUnit)) {
            return false;
        }
        ChatShareUnit chatShareUnit = (ChatShareUnit) other;
        return this.kind == chatShareUnit.kind && Intrinsics.areEqual(this.messageIds, chatShareUnit.messageIds);
    }

    public int hashCode() {
        return (this.kind.hashCode() * 31) + this.messageIds.hashCode();
    }

    public String toString() {
        return "ChatShareUnit(kind=" + this.kind + ", messageIds=" + this.messageIds + ")";
    }

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareUnit$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "USER", "CALLBACK", "REPLY", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        USER,
        CALLBACK,
        REPLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public ChatShareUnit(Kind kind, List<String> messageIds) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(messageIds, "messageIds");
        this.kind = kind;
        this.messageIds = messageIds;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final List<String> getMessageIds() {
        return this.messageIds;
    }

    public final String getId() {
        return this.messageIds.get(0);
    }
}
