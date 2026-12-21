package com.mibot.core.vision;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LocateRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011J$\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\tJ\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/vision/LocateRegistry;", "", "capacity", "", "<init>", "(I)V", HelperHandoff.KEY_NEXT, "entries", "Ljava/util/LinkedHashMap;", "", "Lcom/mibot/core/vision/LocateRegistry$Entry;", "Lkotlin/collections/LinkedHashMap;", "put", "Lkotlin/Pair;", "x", "y", "hash", "", "get", "Lcom/mibot/core/vision/Point;", "ref", "snapshotId", "clear", "", "has", "", "key", "Entry", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocateRegistry {
    private final int capacity;
    private final LinkedHashMap<String, Entry> entries;
    private int next;

    public LocateRegistry() {
        this(0, 1, null);
    }

    /* JADX INFO: compiled from: LocateRegistry.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/vision/LocateRegistry$Entry;", "", "point", "Lcom/mibot/core/vision/Point;", "hash", "", "<init>", "(Lcom/mibot/core/vision/Point;J)V", "getPoint", "()Lcom/mibot/core/vision/Point;", "getHash", "()J", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Entry {
        private final long hash;
        private final Point point;

        public Entry(Point point, long hash) {
            Intrinsics.checkNotNullParameter(point, "point");
            this.point = point;
            this.hash = hash;
        }

        public final long getHash() {
            return this.hash;
        }

        public final Point getPoint() {
            return this.point;
        }
    }

    public LocateRegistry(int capacity) {
        this.capacity = capacity;
        this.next = 1;
        this.entries = new LinkedHashMap<>();
    }

    public /* synthetic */ LocateRegistry(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 20 : i);
    }

    public final Pair<String, String> put(int x, int y, long hash) {
        int i = this.next;
        this.next = i + 1;
        String ref = "@v" + i;
        String snapshotId = "loc_" + UUID.randomUUID();
        this.entries.put(key(ref, snapshotId), new Entry(new Point(x, y), hash));
        while (this.entries.size() > this.capacity) {
            LinkedHashMap<String, Entry> linkedHashMap = this.entries;
            Set<String> setKeySet = this.entries.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap.remove(CollectionsKt.first(setKeySet));
        }
        return TuplesKt.to(ref, snapshotId);
    }

    public final Pair<Point, Long> get(String ref, String snapshotId) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Entry it = this.entries.get(key(ref, snapshotId));
        if (it != null) {
            return TuplesKt.to(it.getPoint(), Long.valueOf(it.getHash()));
        }
        return null;
    }

    public final void clear() {
        this.entries.clear();
    }

    public final boolean has(String snapshotId) {
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        Iterable iterableKeySet = this.entries.keySet();
        Intrinsics.checkNotNullExpressionValue(iterableKeySet, "<get-keys>(...)");
        Iterable $this$any$iv = iterableKeySet;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            Intrinsics.checkNotNull(it);
            if (StringsKt.startsWith$default(it, snapshotId + "|", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final String key(String ref, String snapshotId) {
        return snapshotId + "|" + ref;
    }
}
