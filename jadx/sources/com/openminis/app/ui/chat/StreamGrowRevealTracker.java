package com.openminis.app.ui.chat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamGrowReveal.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\tR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/StreamGrowRevealTracker;", "", "<init>", "()V", "previousKeys", "", "", "previousNewestKey", "onRows", "", "rows", "", "Lcom/openminis/app/ui/chat/StreamGrowRevealTracker$Row;", "liveMessageId", "pinned", "Row", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamGrowRevealTracker {
    public static final int MAX_NEW_ROWS = 3;
    private Set<String> previousKeys;
    private String previousNewestKey;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: StreamGrowReveal.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/StreamGrowRevealTracker$Row;", "", "key", "", "ownerMessageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getOwnerMessageId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Row {
        public static final int $stable = 0;
        private final String key;
        private final String ownerMessageId;

        public static /* synthetic */ Row copy$default(Row row, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = row.key;
            }
            if ((i & 2) != 0) {
                str2 = row.ownerMessageId;
            }
            return row.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOwnerMessageId() {
            return this.ownerMessageId;
        }

        public final Row copy(String key, String ownerMessageId) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new Row(key, ownerMessageId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Row)) {
                return false;
            }
            Row row = (Row) other;
            return Intrinsics.areEqual(this.key, row.key) && Intrinsics.areEqual(this.ownerMessageId, row.ownerMessageId);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + (this.ownerMessageId == null ? 0 : this.ownerMessageId.hashCode());
        }

        public String toString() {
            return "Row(key=" + this.key + ", ownerMessageId=" + this.ownerMessageId + ")";
        }

        public Row(String key, String ownerMessageId) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.ownerMessageId = ownerMessageId;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getOwnerMessageId() {
            return this.ownerMessageId;
        }
    }

    public final boolean onRows(List<Row> rows, String liveMessageId, boolean pinned) {
        boolean z;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Set<String> set = this.previousKeys;
        String newestBefore = this.previousNewestKey;
        List<Row> $this$mapTo$iv = rows;
        Collection destination$iv = new HashSet(rows.size());
        for (Object item$iv : $this$mapTo$iv) {
            Row it = (Row) item$iv;
            destination$iv.add(it.getKey());
        }
        HashSet keys = (HashSet) destination$iv;
        this.previousKeys = keys;
        Row row = (Row) CollectionsKt.lastOrNull((List) rows);
        this.previousNewestKey = row != null ? row.getKey() : null;
        if (liveMessageId == null || set == null || !pinned) {
            return false;
        }
        List<Row> $this$filter$iv = rows;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Row it2 = (Row) element$iv$iv;
            if (!set.contains(it2.getKey())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List added = (List) destination$iv$iv;
        if (added.isEmpty() || added.size() > 3) {
            return false;
        }
        List $this$all$iv = added;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            Iterator it3 = $this$all$iv.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = true;
                    break;
                }
                Object element$iv = it3.next();
                Row it4 = (Row) element$iv;
                if (!Intrinsics.areEqual(it4.getOwnerMessageId(), liveMessageId)) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z && newestBefore != null && keys.contains(newestBefore)) {
            Iterable $this$map$iv = CollectionsKt.takeLast(rows, added.size());
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Row it5 = (Row) item$iv$iv;
                destination$iv$iv2.add(it5.getKey());
            }
            Collection destination$iv$iv3 = (List) destination$iv$iv2;
            List $this$map$iv2 = added;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                Row it6 = (Row) item$iv$iv2;
                destination$iv$iv4.add(it6.getKey());
            }
            if (Intrinsics.areEqual(destination$iv$iv3, (List) destination$iv$iv4)) {
                return true;
            }
        }
        return false;
    }
}
