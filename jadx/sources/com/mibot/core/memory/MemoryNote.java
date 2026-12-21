package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/memory/MemoryNote;", "", "kind", "Lcom/mibot/core/memory/NoteKind;", "memoryId", "", "undoToken", "pendingId", "<init>", "(Lcom/mibot/core/memory/NoteKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKind", "()Lcom/mibot/core/memory/NoteKind;", "getMemoryId", "()Ljava/lang/String;", "getUndoToken", "getPendingId", "text", "item", "Lcom/mibot/core/memory/MemoryItem;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemoryNote {
    public static final String DELETED = "一条已删除的记忆";
    private final NoteKind kind;
    private final String memoryId;
    private final String pendingId;
    private final String undoToken;

    /* JADX INFO: compiled from: MemoryExtractor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NoteKind.values().length];
            try {
                iArr[NoteKind.added.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[NoteKind.updated.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[NoteKind.forgot.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[NoteKind.pending.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ MemoryNote copy$default(MemoryNote memoryNote, NoteKind noteKind, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            noteKind = memoryNote.kind;
        }
        if ((i & 2) != 0) {
            str = memoryNote.memoryId;
        }
        if ((i & 4) != 0) {
            str2 = memoryNote.undoToken;
        }
        if ((i & 8) != 0) {
            str3 = memoryNote.pendingId;
        }
        return memoryNote.copy(noteKind, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NoteKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMemoryId() {
        return this.memoryId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUndoToken() {
        return this.undoToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPendingId() {
        return this.pendingId;
    }

    public final MemoryNote copy(NoteKind kind, String memoryId, String undoToken, String pendingId) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(memoryId, "memoryId");
        return new MemoryNote(kind, memoryId, undoToken, pendingId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryNote)) {
            return false;
        }
        MemoryNote memoryNote = (MemoryNote) other;
        return this.kind == memoryNote.kind && Intrinsics.areEqual(this.memoryId, memoryNote.memoryId) && Intrinsics.areEqual(this.undoToken, memoryNote.undoToken) && Intrinsics.areEqual(this.pendingId, memoryNote.pendingId);
    }

    public int hashCode() {
        return (((((this.kind.hashCode() * 31) + this.memoryId.hashCode()) * 31) + (this.undoToken == null ? 0 : this.undoToken.hashCode())) * 31) + (this.pendingId != null ? this.pendingId.hashCode() : 0);
    }

    public String toString() {
        return "MemoryNote(kind=" + this.kind + ", memoryId=" + this.memoryId + ", undoToken=" + this.undoToken + ", pendingId=" + this.pendingId + ")";
    }

    public MemoryNote(NoteKind kind, String memoryId, String undoToken, String pendingId) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(memoryId, "memoryId");
        this.kind = kind;
        this.memoryId = memoryId;
        this.undoToken = undoToken;
        this.pendingId = pendingId;
    }

    public final NoteKind getKind() {
        return this.kind;
    }

    public final String getMemoryId() {
        return this.memoryId;
    }

    public final String getPendingId() {
        return this.pendingId;
    }

    public final String getUndoToken() {
        return this.undoToken;
    }

    public final String text(MemoryItem item) {
        String content;
        String it;
        String it2;
        if (item == null || (content = item.getContent()) == null) {
            content = DELETED;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.kind.ordinal()]) {
            case 1:
                return "记住了:" + content;
            case 2:
                if (item == null || (it2 = item.getReplaces()) == null || (it = "(原来:" + it2 + ")") == null) {
                    it = "";
                }
                return "更新了:" + content + it;
            case 3:
                return item == null ? "忘掉了一条记忆" : "忘掉了:" + content;
            case 4:
                return "要我以后都这样做吗?" + content;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
