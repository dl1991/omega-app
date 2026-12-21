package com.mibot.cap.phone.a11y;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NodeIds.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/phone/a11y/NodeIds;", "", "keep", "", "<init>", "(I)V", "history", "Lkotlin/collections/ArrayDeque;", "Lcom/mibot/cap/phone/a11y/NodeSnapshot;", "put", "", "snapshot", "clear", "current", "lookup", "Lcom/mibot/cap/phone/a11y/NodeIds$Lookup;", "ref", "", "snapshotId", "Lookup", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NodeIds {
    public static final int $stable = 8;
    private final ArrayDeque<NodeSnapshot> history;
    private final int keep;

    public NodeIds() {
        this(0, 1, null);
    }

    /* JADX INFO: compiled from: NodeIds.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/NodeIds$Lookup;", "", "Current", "Old", "Unknown", "Lcom/mibot/cap/phone/a11y/NodeIds$Lookup$Current;", "Lcom/mibot/cap/phone/a11y/NodeIds$Lookup$Old;", "Lcom/mibot/cap/phone/a11y/NodeIds$Lookup$Unknown;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Lookup {

        /* JADX INFO: compiled from: NodeIds.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/NodeIds$Lookup$Current;", "Lcom/mibot/cap/phone/a11y/NodeIds$Lookup;", "entry", "Lcom/mibot/cap/phone/a11y/NodeEntry;", "snapshot", "Lcom/mibot/cap/phone/a11y/NodeSnapshot;", "<init>", "(Lcom/mibot/cap/phone/a11y/NodeEntry;Lcom/mibot/cap/phone/a11y/NodeSnapshot;)V", "getEntry", "()Lcom/mibot/cap/phone/a11y/NodeEntry;", "getSnapshot", "()Lcom/mibot/cap/phone/a11y/NodeSnapshot;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Current implements Lookup {
            public static final int $stable = 8;
            private final NodeEntry entry;
            private final NodeSnapshot snapshot;

            public Current(NodeEntry entry, NodeSnapshot snapshot) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                this.entry = entry;
                this.snapshot = snapshot;
            }

            public final NodeEntry getEntry() {
                return this.entry;
            }

            public final NodeSnapshot getSnapshot() {
                return this.snapshot;
            }
        }

        /* JADX INFO: compiled from: NodeIds.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/NodeIds$Lookup$Old;", "Lcom/mibot/cap/phone/a11y/NodeIds$Lookup;", "entry", "Lcom/mibot/cap/phone/a11y/NodeEntry;", "snapshot", "Lcom/mibot/cap/phone/a11y/NodeSnapshot;", "<init>", "(Lcom/mibot/cap/phone/a11y/NodeEntry;Lcom/mibot/cap/phone/a11y/NodeSnapshot;)V", "getEntry", "()Lcom/mibot/cap/phone/a11y/NodeEntry;", "getSnapshot", "()Lcom/mibot/cap/phone/a11y/NodeSnapshot;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Old implements Lookup {
            public static final int $stable = 8;
            private final NodeEntry entry;
            private final NodeSnapshot snapshot;

            public Old(NodeEntry entry, NodeSnapshot snapshot) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                this.entry = entry;
                this.snapshot = snapshot;
            }

            public final NodeEntry getEntry() {
                return this.entry;
            }

            public final NodeSnapshot getSnapshot() {
                return this.snapshot;
            }
        }

        /* JADX INFO: compiled from: NodeIds.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/NodeIds$Lookup$Unknown;", "Lcom/mibot/cap/phone/a11y/NodeIds$Lookup;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unknown implements Lookup {
            public static final int $stable = 0;
            public static final Unknown INSTANCE = new Unknown();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unknown)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -274540968;
            }

            public String toString() {
                return "Unknown";
            }

            private Unknown() {
            }
        }
    }

    public NodeIds(int keep) {
        this.keep = keep;
        this.history = new ArrayDeque<>();
    }

    public /* synthetic */ NodeIds(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 4 : i);
    }

    public final synchronized void put(NodeSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.history.addFirst(snapshot);
        while (this.history.size() > this.keep) {
            this.history.removeLast();
        }
    }

    public final synchronized void clear() {
        this.history.clear();
    }

    public final synchronized NodeSnapshot current() {
        return this.history.firstOrNull();
    }

    public final synchronized Lookup lookup(String ref, String snapshotId) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(ref, (CharSequence) "@e"));
        if (intOrNull == null) {
            return Lookup.Unknown.INSTANCE;
        }
        int index = intOrNull.intValue() - 1;
        List $this$indexOfFirst$iv = this.history;
        int index$iv = 0;
        Iterator<NodeSnapshot> it = $this$indexOfFirst$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                NodeSnapshot it2 = (NodeSnapshot) item$iv;
                if (Intrinsics.areEqual(it2.getId(), snapshotId)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int i = index$iv;
        if (i < 0) {
            return Lookup.Unknown.INSTANCE;
        }
        NodeSnapshot snap = this.history.get(i);
        NodeEntry entry = (NodeEntry) CollectionsKt.getOrNull(snap.getEntries(), index);
        if (entry == null) {
            return Lookup.Unknown.INSTANCE;
        }
        return i == 0 ? new Lookup.Current(entry, snap) : new Lookup.Old(entry, snap);
    }
}
