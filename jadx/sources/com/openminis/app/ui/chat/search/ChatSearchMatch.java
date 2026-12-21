package com.openminis.app.ui.chat.search;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearchEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchMatch;", "", "key", "Lcom/openminis/app/ui/chat/search/ChatSearchUnitKey;", "ordinal", "", "<init>", "(Lcom/openminis/app/ui/chat/search/ChatSearchUnitKey;I)V", "getKey", "()Lcom/openminis/app/ui/chat/search/ChatSearchUnitKey;", "getOrdinal", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatSearchMatch {
    public static final int $stable = 0;
    private final ChatSearchUnitKey key;
    private final int ordinal;

    public static /* synthetic */ ChatSearchMatch copy$default(ChatSearchMatch chatSearchMatch, ChatSearchUnitKey chatSearchUnitKey, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            chatSearchUnitKey = chatSearchMatch.key;
        }
        if ((i2 & 2) != 0) {
            i = chatSearchMatch.ordinal;
        }
        return chatSearchMatch.copy(chatSearchUnitKey, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChatSearchUnitKey getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOrdinal() {
        return this.ordinal;
    }

    public final ChatSearchMatch copy(ChatSearchUnitKey key, int ordinal) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new ChatSearchMatch(key, ordinal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatSearchMatch)) {
            return false;
        }
        ChatSearchMatch chatSearchMatch = (ChatSearchMatch) other;
        return Intrinsics.areEqual(this.key, chatSearchMatch.key) && this.ordinal == chatSearchMatch.ordinal;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + Integer.hashCode(this.ordinal);
    }

    public String toString() {
        return "ChatSearchMatch(key=" + this.key + ", ordinal=" + this.ordinal + ")";
    }

    public ChatSearchMatch(ChatSearchUnitKey key, int ordinal) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.ordinal = ordinal;
    }

    public final ChatSearchUnitKey getKey() {
        return this.key;
    }

    public final int getOrdinal() {
        return this.ordinal;
    }
}
