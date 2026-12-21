package com.openminis.app.ui.chat.share;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareBlockSource;", "", "id", "", "kind", "Lcom/openminis/app/ui/chat/share/ChatShareBlockSource$Kind;", "isEmpty", "", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/share/ChatShareBlockSource$Kind;Z)V", "getId", "()Ljava/lang/String;", "getKind", "()Lcom/openminis/app/ui/chat/share/ChatShareBlockSource$Kind;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatShareBlockSource {
    public static final int $stable = 0;
    private final String id;
    private final boolean isEmpty;
    private final Kind kind;

    public static /* synthetic */ ChatShareBlockSource copy$default(ChatShareBlockSource chatShareBlockSource, String str, Kind kind, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatShareBlockSource.id;
        }
        if ((i & 2) != 0) {
            kind = chatShareBlockSource.kind;
        }
        if ((i & 4) != 0) {
            z = chatShareBlockSource.isEmpty;
        }
        return chatShareBlockSource.copy(str, kind, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    public final ChatShareBlockSource copy(String id, Kind kind, boolean isEmpty) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new ChatShareBlockSource(id, kind, isEmpty);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatShareBlockSource)) {
            return false;
        }
        ChatShareBlockSource chatShareBlockSource = (ChatShareBlockSource) other;
        return Intrinsics.areEqual(this.id, chatShareBlockSource.id) && this.kind == chatShareBlockSource.kind && this.isEmpty == chatShareBlockSource.isEmpty;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.kind.hashCode()) * 31) + Boolean.hashCode(this.isEmpty);
    }

    public String toString() {
        return "ChatShareBlockSource(id=" + this.id + ", kind=" + this.kind + ", isEmpty=" + this.isEmpty + ")";
    }

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareBlockSource$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT", "TOOL", "THINKING", "HIDDEN", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        TEXT,
        TOOL,
        THINKING,
        HIDDEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public ChatShareBlockSource(String id, Kind kind, boolean isEmpty) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.id = id;
        this.kind = kind;
        this.isEmpty = isEmpty;
    }

    public final String getId() {
        return this.id;
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final boolean isEmpty() {
        return this.isEmpty;
    }
}
