package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/memory/Change;", "", "undoToken", "", "getUndoToken", "()Ljava/lang/String;", "Added", "Updated", "Forgot", "Lcom/mibot/core/memory/Change$Added;", "Lcom/mibot/core/memory/Change$Forgot;", "Lcom/mibot/core/memory/Change$Updated;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Change {
    String getUndoToken();

    /* JADX INFO: compiled from: MemoryStore.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/memory/Change$Added;", "Lcom/mibot/core/memory/Change;", "item", "Lcom/mibot/core/memory/MemoryItem;", "undoToken", "", "<init>", "(Lcom/mibot/core/memory/MemoryItem;Ljava/lang/String;)V", "getItem", "()Lcom/mibot/core/memory/MemoryItem;", "getUndoToken", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Added implements Change {
        private final MemoryItem item;
        private final String undoToken;

        public static /* synthetic */ Added copy$default(Added added, MemoryItem memoryItem, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                memoryItem = added.item;
            }
            if ((i & 2) != 0) {
                str = added.undoToken;
            }
            return added.copy(memoryItem, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MemoryItem getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUndoToken() {
            return this.undoToken;
        }

        public final Added copy(MemoryItem item, String undoToken) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(undoToken, "undoToken");
            return new Added(item, undoToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Added)) {
                return false;
            }
            Added added = (Added) other;
            return Intrinsics.areEqual(this.item, added.item) && Intrinsics.areEqual(this.undoToken, added.undoToken);
        }

        public int hashCode() {
            return (this.item.hashCode() * 31) + this.undoToken.hashCode();
        }

        public String toString() {
            return "Added(item=" + this.item + ", undoToken=" + this.undoToken + ")";
        }

        public Added(MemoryItem item, String undoToken) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(undoToken, "undoToken");
            this.item = item;
            this.undoToken = undoToken;
        }

        public final MemoryItem getItem() {
            return this.item;
        }

        @Override // com.mibot.core.memory.Change
        public String getUndoToken() {
            return this.undoToken;
        }
    }

    /* JADX INFO: compiled from: MemoryStore.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/memory/Change$Updated;", "Lcom/mibot/core/memory/Change;", "item", "Lcom/mibot/core/memory/MemoryItem;", "before", "undoToken", "", "<init>", "(Lcom/mibot/core/memory/MemoryItem;Lcom/mibot/core/memory/MemoryItem;Ljava/lang/String;)V", "getItem", "()Lcom/mibot/core/memory/MemoryItem;", "getBefore", "getUndoToken", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Updated implements Change {
        private final MemoryItem before;
        private final MemoryItem item;
        private final String undoToken;

        public static /* synthetic */ Updated copy$default(Updated updated, MemoryItem memoryItem, MemoryItem memoryItem2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                memoryItem = updated.item;
            }
            if ((i & 2) != 0) {
                memoryItem2 = updated.before;
            }
            if ((i & 4) != 0) {
                str = updated.undoToken;
            }
            return updated.copy(memoryItem, memoryItem2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MemoryItem getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MemoryItem getBefore() {
            return this.before;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUndoToken() {
            return this.undoToken;
        }

        public final Updated copy(MemoryItem item, MemoryItem before, String undoToken) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(undoToken, "undoToken");
            return new Updated(item, before, undoToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Updated)) {
                return false;
            }
            Updated updated = (Updated) other;
            return Intrinsics.areEqual(this.item, updated.item) && Intrinsics.areEqual(this.before, updated.before) && Intrinsics.areEqual(this.undoToken, updated.undoToken);
        }

        public int hashCode() {
            return (((this.item.hashCode() * 31) + this.before.hashCode()) * 31) + this.undoToken.hashCode();
        }

        public String toString() {
            return "Updated(item=" + this.item + ", before=" + this.before + ", undoToken=" + this.undoToken + ")";
        }

        public Updated(MemoryItem item, MemoryItem before, String undoToken) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(undoToken, "undoToken");
            this.item = item;
            this.before = before;
            this.undoToken = undoToken;
        }

        public final MemoryItem getBefore() {
            return this.before;
        }

        public final MemoryItem getItem() {
            return this.item;
        }

        @Override // com.mibot.core.memory.Change
        public String getUndoToken() {
            return this.undoToken;
        }
    }

    /* JADX INFO: compiled from: MemoryStore.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/memory/Change$Forgot;", "Lcom/mibot/core/memory/Change;", "before", "Lcom/mibot/core/memory/MemoryItem;", "undoToken", "", "<init>", "(Lcom/mibot/core/memory/MemoryItem;Ljava/lang/String;)V", "getBefore", "()Lcom/mibot/core/memory/MemoryItem;", "getUndoToken", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Forgot implements Change {
        private final MemoryItem before;
        private final String undoToken;

        public static /* synthetic */ Forgot copy$default(Forgot forgot, MemoryItem memoryItem, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                memoryItem = forgot.before;
            }
            if ((i & 2) != 0) {
                str = forgot.undoToken;
            }
            return forgot.copy(memoryItem, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MemoryItem getBefore() {
            return this.before;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUndoToken() {
            return this.undoToken;
        }

        public final Forgot copy(MemoryItem before, String undoToken) {
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(undoToken, "undoToken");
            return new Forgot(before, undoToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Forgot)) {
                return false;
            }
            Forgot forgot = (Forgot) other;
            return Intrinsics.areEqual(this.before, forgot.before) && Intrinsics.areEqual(this.undoToken, forgot.undoToken);
        }

        public int hashCode() {
            return (this.before.hashCode() * 31) + this.undoToken.hashCode();
        }

        public String toString() {
            return "Forgot(before=" + this.before + ", undoToken=" + this.undoToken + ")";
        }

        public Forgot(MemoryItem before, String undoToken) {
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(undoToken, "undoToken");
            this.before = before;
            this.undoToken = undoToken;
        }

        public final MemoryItem getBefore() {
            return this.before;
        }

        @Override // com.mibot.core.memory.Change
        public String getUndoToken() {
            return this.undoToken;
        }
    }
}
