package com.openminis.app.accessibility;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NodeRegistry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/accessibility/NodeRegistry;", "", "<init>", "()V", "map", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/openminis/app/accessibility/NodeRegistry$Entry;", "seq", "Ljava/util/concurrent/atomic/AtomicLong;", "put", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "get", "id", "clear", "", "evictExpired", "nextId", "Entry", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NodeRegistry {
    public static final long TTL_MS = 60000;
    private final ConcurrentHashMap<String, Entry> map = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: NodeRegistry.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/accessibility/NodeRegistry$Entry;", "", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "createdAt", "", "<init>", "(Landroid/view/accessibility/AccessibilityNodeInfo;J)V", "getNode", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "getCreatedAt", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Entry {
        private final long createdAt;
        private final AccessibilityNodeInfo node;

        public static /* synthetic */ Entry copy$default(Entry entry, AccessibilityNodeInfo accessibilityNodeInfo, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                accessibilityNodeInfo = entry.node;
            }
            if ((i & 2) != 0) {
                j = entry.createdAt;
            }
            return entry.copy(accessibilityNodeInfo, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessibilityNodeInfo getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final Entry copy(AccessibilityNodeInfo node, long createdAt) {
            Intrinsics.checkNotNullParameter(node, "node");
            return new Entry(node, createdAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.node, entry.node) && this.createdAt == entry.createdAt;
        }

        public int hashCode() {
            return (this.node.hashCode() * 31) + Long.hashCode(this.createdAt);
        }

        public String toString() {
            return "Entry(node=" + this.node + ", createdAt=" + this.createdAt + ")";
        }

        public Entry(AccessibilityNodeInfo node, long createdAt) {
            Intrinsics.checkNotNullParameter(node, "node");
            this.node = node;
            this.createdAt = createdAt;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final AccessibilityNodeInfo getNode() {
            return this.node;
        }
    }

    public final String put(AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        evictExpired();
        String id = nextId();
        this.map.put(id, new Entry(node, System.currentTimeMillis()));
        return id;
    }

    public final AccessibilityNodeInfo get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Entry e = this.map.get(id);
        if (e == null) {
            return null;
        }
        if (System.currentTimeMillis() - e.getCreatedAt() > 60000) {
            this.map.remove(id);
            return null;
        }
        return e.getNode();
    }

    public final void clear() {
        this.map.clear();
    }

    private final void evictExpired() {
        long now = System.currentTimeMillis();
        Iterator<Map.Entry<String, Entry>> it = this.map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Entry> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (now - next.getValue().getCreatedAt() > 60000) {
                it.remove();
            }
        }
    }

    private final String nextId() {
        String string = Long.toString(this.seq.incrementAndGet() & 1048575, 36);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.padStart(string, 4, '0');
    }
}
