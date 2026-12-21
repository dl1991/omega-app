package com.openminis.app.share;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PendingShare.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/share/PendingShare;", "", "items", "", "Lcom/openminis/app/share/PendingShare$Item;", "timestampMs", "", "<init>", "(Ljava/util/List;J)V", "getItems", "()Ljava/util/List;", "getTimestampMs", "()J", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Item", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingShare {
    private final List<Item> items;
    private final long timestampMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingShare copy$default(PendingShare pendingShare, List list, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pendingShare.items;
        }
        if ((i & 2) != 0) {
            j = pendingShare.timestampMs;
        }
        return pendingShare.copy(list, j);
    }

    public final List<Item> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final PendingShare copy(List<Item> items, long timestampMs) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new PendingShare(items, timestampMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingShare)) {
            return false;
        }
        PendingShare pendingShare = (PendingShare) other;
        return Intrinsics.areEqual(this.items, pendingShare.items) && this.timestampMs == pendingShare.timestampMs;
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + Long.hashCode(this.timestampMs);
    }

    public String toString() {
        return "PendingShare(items=" + this.items + ", timestampMs=" + this.timestampMs + ")";
    }

    /* JADX INFO: compiled from: PendingShare.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/share/PendingShare$Item;", "", "kind", "Lcom/openminis/app/share/PendingShare$Item$Kind;", "value", "", "<init>", "(Lcom/openminis/app/share/PendingShare$Item$Kind;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/share/PendingShare$Item$Kind;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        public static final int $stable = 0;
        private final Kind kind;
        private final String value;

        public static /* synthetic */ Item copy$default(Item item, Kind kind, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                kind = item.kind;
            }
            if ((i & 2) != 0) {
                str = item.value;
            }
            return item.copy(kind, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final Item copy(Kind kind, String value) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(value, "value");
            return new Item(kind, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return this.kind == item.kind && Intrinsics.areEqual(this.value, item.value);
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + this.value.hashCode();
        }

        public String toString() {
            return "Item(kind=" + this.kind + ", value=" + this.value + ")";
        }

        /* JADX INFO: compiled from: PendingShare.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/share/PendingShare$Item$Kind;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "INLINE_TEXT", "ATTACHMENT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum Kind {
            INLINE_TEXT("inlineText"),
            ATTACHMENT("attachment");

            private final String wire;
            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

            Kind(String wire) {
                this.wire = wire;
            }

            public final String getWire() {
                return this.wire;
            }

            public static EnumEntries<Kind> getEntries() {
                return $ENTRIES;
            }
        }

        public Item(Kind kind, String value) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(value, "value");
            this.kind = kind;
            this.value = value;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public PendingShare(List<Item> items, long timestampMs) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.timestampMs = timestampMs;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final JSONObject toJson() throws JSONException {
        JSONArray arr = new JSONArray();
        for (Item item : this.items) {
            arr.put(new JSONObject().put("kind", item.getKind().getWire()).put("value", item.getValue()));
        }
        JSONObject jSONObjectPut = new JSONObject().put("items", arr).put("timestamp", this.timestampMs);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: compiled from: PendingShare.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/share/PendingShare$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/share/PendingShare;", "json", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PendingShare fromJson(JSONObject json) throws JSONException {
            Object element$iv;
            Item.Kind it;
            Intrinsics.checkNotNullParameter(json, "json");
            JSONArray arr = json.optJSONArray("items");
            if (arr == null) {
                return null;
            }
            List items = new ArrayList();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = arr.getJSONObject(i);
                String kindStr = o.optString("kind", "");
                Intrinsics.checkNotNull(kindStr);
                if (!(kindStr.length() == 0)) {
                    Iterable $this$firstOrNull$iv = Item.Kind.getEntries();
                    Iterator<Item.Kind> it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it2.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it2.next();
                        it = (Item.Kind) element$iv;
                    } while (!Intrinsics.areEqual(it.getWire(), kindStr));
                    Item.Kind kind = (Item.Kind) element$iv;
                    if (kind != null) {
                        String value = o.optString("value", "");
                        Intrinsics.checkNotNull(value);
                        if (!(value.length() == 0)) {
                            items.add(new Item(kind, value));
                        }
                    }
                }
            }
            if (items.isEmpty()) {
                return null;
            }
            return new PendingShare(items, json.optLong("timestamp", System.currentTimeMillis()));
        }
    }
}
