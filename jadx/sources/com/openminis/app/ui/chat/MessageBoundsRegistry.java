package com.openminis.app.ui.chat;

import androidx.compose.ui.geometry.Rect;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBoundsRegistry.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u000eJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0007R&\u0010\u0004\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/MessageBoundsRegistry;", "", "<init>", "()V", "entries", "", "Lkotlin/Pair;", "", "Lcom/openminis/app/ui/chat/MessageBoundsRegistry$Entry;", "put", "", "messageId", "slotKey", "bounds", "Landroidx/compose/ui/geometry/Rect;", "markdown", "remove", "markdownAt", "rect", "markdownFor", "Entry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageBoundsRegistry {
    public static final int $stable = 8;
    private final Map<Pair<String, String>, Entry> entries = new LinkedHashMap();

    /* JADX INFO: compiled from: MessageBoundsRegistry.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/MessageBoundsRegistry$Entry;", "", "bounds", "Landroidx/compose/ui/geometry/Rect;", "markdown", "", "<init>", "(Landroidx/compose/ui/geometry/Rect;Ljava/lang/String;)V", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "getMarkdown", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Entry {
        private final Rect bounds;
        private final String markdown;

        public static /* synthetic */ Entry copy$default(Entry entry, Rect rect, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                rect = entry.bounds;
            }
            if ((i & 2) != 0) {
                str = entry.markdown;
            }
            return entry.copy(rect, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Rect getBounds() {
            return this.bounds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMarkdown() {
            return this.markdown;
        }

        public final Entry copy(Rect bounds, String markdown) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            return new Entry(bounds, markdown);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.bounds, entry.bounds) && Intrinsics.areEqual(this.markdown, entry.markdown);
        }

        public int hashCode() {
            return (this.bounds.hashCode() * 31) + this.markdown.hashCode();
        }

        public String toString() {
            return "Entry(bounds=" + this.bounds + ", markdown=" + this.markdown + ")";
        }

        public Entry(Rect bounds, String markdown) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            this.bounds = bounds;
            this.markdown = markdown;
        }

        public final Rect getBounds() {
            return this.bounds;
        }

        public final String getMarkdown() {
            return this.markdown;
        }
    }

    public final void put(String messageId, String slotKey, Rect bounds, String markdown) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        this.entries.put(TuplesKt.to(messageId, slotKey), new Entry(bounds, markdown));
    }

    public final void remove(String messageId, String slotKey) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        this.entries.remove(TuplesKt.to(messageId, slotKey));
    }

    public final String markdownAt(Rect rect) {
        Object element$iv;
        boolean z;
        Intrinsics.checkNotNullParameter(rect, "rect");
        float y = (rect.getTop() + rect.getBottom()) / 2.0f;
        Iterable $this$firstOrNull$iv = this.entries.values();
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (it.hasNext()) {
                element$iv = it.next();
                Entry it2 = (Entry) element$iv;
                float top = it2.getBounds().getTop();
                z = false;
                if (y <= it2.getBounds().getBottom() && top <= y) {
                    z = true;
                }
            } else {
                element$iv = null;
                break;
            }
        } while (!z);
        Entry entry = (Entry) element$iv;
        if (entry != null) {
            return entry.getMarkdown();
        }
        return null;
    }

    public final String markdownFor(String messageId) {
        Object element$iv;
        Entry entry;
        Map.Entry it;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Iterable $this$firstOrNull$iv = this.entries.entrySet();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Map.Entry) element$iv;
        } while (!Intrinsics.areEqual(((Pair) it.getKey()).getFirst(), messageId));
        Map.Entry entry2 = (Map.Entry) element$iv;
        if (entry2 == null || (entry = (Entry) entry2.getValue()) == null) {
            return null;
        }
        return entry.getMarkdown();
    }
}
