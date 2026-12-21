package com.openminis.app.config.readable;

import com.mibot.cap.phone.setup.RootControl;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.usage.UsageReportBuilder;
import java.net.URI;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ConfigReadable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003()*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0002J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0007J\u001e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002J$\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001aJ$\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001aJ\u0016\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005J\"\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050!2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/openminis/app/config/readable/ReadableCore;", "", "<init>", "()V", "MAX_LISTED_NAMES", "", "listSeparatorKey", "", "clauseSeparatorKey", "listDiff", "Lcom/openminis/app/config/readable/ReadableCore$ListDiff;", "old", "", "new", "ordered", "", "placeholders", "Lcom/openminis/app/config/readable/ReadableCore$Placeholder;", "format", "placeholderCount", "substitute", "args", "render", "line", "Lcom/openminis/app/config/readable/ReadableLine;", "localize", "Lkotlin/Function1;", "arg", "Lcom/openminis/app/config/readable/ReadableArg;", "quoted", "s", "preview", "lineDelta", "Lkotlin/Pair;", "safeURL", "compactCount", "n", "plainNumber", "d", "", "ListItem", "ListDiff", "Placeholder", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadableCore {
    public static final int $stable = 0;
    public static final ReadableCore INSTANCE = new ReadableCore();
    public static final int MAX_LISTED_NAMES = 5;
    public static final String clauseSeparatorKey = "; ";
    public static final String listSeparatorKey = ", ";

    private ReadableCore() {
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/config/readable/ReadableCore$ListItem;", "", "id", "", "count", "", "<init>", "(Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ListItem {
        public static final int $stable = 0;
        private final int count;
        private final String id;

        public static /* synthetic */ ListItem copy$default(ListItem listItem, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = listItem.id;
            }
            if ((i2 & 2) != 0) {
                i = listItem.count;
            }
            return listItem.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        public final ListItem copy(String id, int count) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new ListItem(id, count);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListItem)) {
                return false;
            }
            ListItem listItem = (ListItem) other;
            return Intrinsics.areEqual(this.id, listItem.id) && this.count == listItem.count;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + Integer.hashCode(this.count);
        }

        public String toString() {
            return "ListItem(id=" + this.id + ", count=" + this.count + ")";
        }

        public ListItem(String id, int count) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.count = count;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u000bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014¨\u0006\""}, d2 = {"Lcom/openminis/app/config/readable/ReadableCore$ListDiff;", "", "newFirst", "", "added", "", "Lcom/openminis/app/config/readable/ReadableCore$ListItem;", UsageReportBuilder.REMOVED_INSTANCE, "reordered", "", "keptCount", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZI)V", "getNewFirst", "()Ljava/lang/String;", "getAdded", "()Ljava/util/List;", "getRemoved", "getReordered", "()Z", "getKeptCount", "()I", "isEmpty", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ListDiff {
        public static final int $stable = 8;
        private final List<ListItem> added;
        private final int keptCount;
        private final String newFirst;
        private final List<ListItem> removed;
        private final boolean reordered;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ListDiff copy$default(ListDiff listDiff, String str, List list, List list2, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = listDiff.newFirst;
            }
            if ((i2 & 2) != 0) {
                list = listDiff.added;
            }
            List list3 = list;
            if ((i2 & 4) != 0) {
                list2 = listDiff.removed;
            }
            List list4 = list2;
            if ((i2 & 8) != 0) {
                z = listDiff.reordered;
            }
            boolean z2 = z;
            if ((i2 & 16) != 0) {
                i = listDiff.keptCount;
            }
            return listDiff.copy(str, list3, list4, z2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNewFirst() {
            return this.newFirst;
        }

        public final List<ListItem> component2() {
            return this.added;
        }

        public final List<ListItem> component3() {
            return this.removed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getReordered() {
            return this.reordered;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getKeptCount() {
            return this.keptCount;
        }

        public final ListDiff copy(String newFirst, List<ListItem> added, List<ListItem> removed, boolean reordered, int keptCount) {
            Intrinsics.checkNotNullParameter(added, "added");
            Intrinsics.checkNotNullParameter(removed, "removed");
            return new ListDiff(newFirst, added, removed, reordered, keptCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListDiff)) {
                return false;
            }
            ListDiff listDiff = (ListDiff) other;
            return Intrinsics.areEqual(this.newFirst, listDiff.newFirst) && Intrinsics.areEqual(this.added, listDiff.added) && Intrinsics.areEqual(this.removed, listDiff.removed) && this.reordered == listDiff.reordered && this.keptCount == listDiff.keptCount;
        }

        public int hashCode() {
            return ((((((((this.newFirst == null ? 0 : this.newFirst.hashCode()) * 31) + this.added.hashCode()) * 31) + this.removed.hashCode()) * 31) + Boolean.hashCode(this.reordered)) * 31) + Integer.hashCode(this.keptCount);
        }

        public String toString() {
            return "ListDiff(newFirst=" + this.newFirst + ", added=" + this.added + ", removed=" + this.removed + ", reordered=" + this.reordered + ", keptCount=" + this.keptCount + ")";
        }

        public ListDiff(String newFirst, List<ListItem> added, List<ListItem> removed, boolean reordered, int keptCount) {
            Intrinsics.checkNotNullParameter(added, "added");
            Intrinsics.checkNotNullParameter(removed, "removed");
            this.newFirst = newFirst;
            this.added = added;
            this.removed = removed;
            this.reordered = reordered;
            this.keptCount = keptCount;
        }

        public final String getNewFirst() {
            return this.newFirst;
        }

        public final List<ListItem> getAdded() {
            return this.added;
        }

        public final List<ListItem> getRemoved() {
            return this.removed;
        }

        public final boolean getReordered() {
            return this.reordered;
        }

        public final int getKeptCount() {
            return this.keptCount;
        }

        public final boolean isEmpty() {
            return this.newFirst == null && this.added.isEmpty() && this.removed.isEmpty() && !this.reordered;
        }
    }

    public final ListDiff listDiff(List<String> old, List<String> list, boolean ordered) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(list, "new");
        final List<String> $this$groupingBy$iv = old;
        Map oldCount = GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.openminis.app.config.readable.ReadableCore$listDiff$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                String it = element;
                return it;
            }
        });
        final List<String> $this$groupingBy$iv2 = list;
        Map newCount = GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.openminis.app.config.readable.ReadableCore$listDiff$$inlined$groupingBy$2
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return $this$groupingBy$iv2.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                String it = element;
                return it;
            }
        });
        Iterable $this$mapNotNull$iv = CollectionsKt.distinct(list);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String id = (String) element$iv$iv$iv;
            Integer num = (Integer) newCount.get(id);
            int iIntValue = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) oldCount.get(id);
            int d = iIntValue - (num2 != null ? num2.intValue() : 0);
            ListItem listItem = d > 0 ? new ListItem(id, d) : null;
            if (listItem != null) {
                destination$iv$iv.add(listItem);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        List added = (List) destination$iv$iv;
        Iterable $this$mapNotNull$iv2 = CollectionsKt.distinct(old);
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
            String id2 = (String) element$iv$iv$iv2;
            Integer num3 = (Integer) oldCount.get(id2);
            int iIntValue2 = num3 != null ? num3.intValue() : 0;
            Integer num4 = (Integer) newCount.get(id2);
            Iterable $this$mapNotNull$iv3 = $this$mapNotNull$iv2;
            int d2 = iIntValue2 - (num4 != null ? num4.intValue() : 0);
            ListItem listItem2 = d2 > 0 ? new ListItem(id2, d2) : null;
            if (listItem2 != null) {
                destination$iv$iv2.add(listItem2);
            }
            $i$f$mapNotNull = $i$f$mapNotNull;
            $this$mapNotNull$iv2 = $this$mapNotNull$iv3;
        }
        List removed = (List) destination$iv$iv2;
        List<String> listListDiff$kept = listDiff$kept(oldCount, newCount, old);
        List<String> listListDiff$kept2 = listDiff$kept(oldCount, newCount, list);
        String first = (String) CollectionsKt.firstOrNull((List) list);
        String newFirst = (!ordered || first == null || Intrinsics.areEqual(first, CollectionsKt.firstOrNull((List) old))) ? null : first;
        return new ListDiff(newFirst, added, removed, !Intrinsics.areEqual(listListDiff$kept, listListDiff$kept2), listListDiff$kept2.size());
    }

    private static final List<String> listDiff$kept(Map<String, Integer> map, Map<String, Integer> map2, List<String> list) {
        HashMap budget = new HashMap();
        Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Integer> next = it.next();
            String id = next.getKey();
            int n = next.getValue().intValue();
            HashMap map3 = budget;
            Integer num = map2.get(id);
            if (num != null) {
                iIntValue = num.intValue();
            }
            map3.put(id, Integer.valueOf(Math.min(n, iIntValue)));
        }
        ArrayList out = new ArrayList();
        for (String id2 : list) {
            Integer num2 = (Integer) budget.get(id2);
            int b = num2 != null ? num2.intValue() : 0;
            if (b > 0) {
                budget.put(id2, Integer.valueOf(b - 1));
                out.add(id2);
            }
        }
        return out;
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/config/readable/ReadableCore$Placeholder;", "", RootControl.KEY_START, "", "end", "position", "<init>", "(IILjava/lang/Integer;)V", "getStart", "()I", "getEnd", "getPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Placeholder {
        private final int end;
        private final Integer position;
        private final int start;

        public Placeholder(int start, int end, Integer position) {
            this.start = start;
            this.end = end;
            this.position = position;
        }

        public final int getEnd() {
            return this.end;
        }

        public final Integer getPosition() {
            return this.position;
        }

        public final int getStart() {
            return this.start;
        }
    }

    private final List<Placeholder> placeholders(String format) {
        int n;
        ArrayList out = new ArrayList();
        boolean sequential = false;
        boolean positional = false;
        int i = 0;
        while (i < format.length()) {
            if (format.charAt(i) != '%') {
                i++;
            } else {
                int start = i;
                int i2 = i + 1;
                if (i2 >= format.length()) {
                    return null;
                }
                if (format.charAt(i2) == '%') {
                    i = i2 + 1;
                } else if (format.charAt(i2) == '@' || format.charAt(i2) == 's') {
                    sequential = true;
                    out.add(new Placeholder(start, i2 + 1, null));
                    i = i2 + 1;
                } else {
                    while (i2 < format.length() && Character.isDigit(format.charAt(i2))) {
                        i2++;
                    }
                    if (i2 == i2 || i2 + 1 >= format.length() || format.charAt(i2) != '$' || !(format.charAt(i2 + 1) == '@' || format.charAt(i2 + 1) == 's')) {
                        return null;
                    }
                    String strSubstring = format.substring(i2, i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
                    if (intOrNull == null || (n = intOrNull.intValue()) < 1) {
                        return null;
                    }
                    positional = true;
                    out.add(new Placeholder(start, i2 + 2, Integer.valueOf(n)));
                    i = i2 + 2;
                }
            }
        }
        if (sequential && positional) {
            return null;
        }
        return out;
    }

    public final int placeholderCount(String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        List<Placeholder> listPlaceholders = placeholders(format);
        if (listPlaceholders == null) {
            return -1;
        }
        if (listPlaceholders.isEmpty()) {
            return 0;
        }
        if (((Placeholder) CollectionsKt.first((List) listPlaceholders)).getPosition() == null) {
            return listPlaceholders.size();
        }
        Iterator<T> it = listPlaceholders.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Placeholder it2 = (Placeholder) it.next();
        Integer position = it2.getPosition();
        Intrinsics.checkNotNull(position);
        int iIntValue = position.intValue();
        while (it.hasNext()) {
            Placeholder it3 = (Placeholder) it.next();
            Integer position2 = it3.getPosition();
            Intrinsics.checkNotNull(position2);
            int iIntValue2 = position2.intValue();
            if (iIntValue < iIntValue2) {
                iIntValue = iIntValue2;
            }
        }
        return iIntValue;
    }

    private final String substitute(String format, List<String> args) {
        boolean z;
        Object element$iv;
        int seq;
        Placeholder it;
        Iterable iterablePlaceholders = placeholders(format);
        if (iterablePlaceholders == null) {
            return format;
        }
        StringBuilder sb = new StringBuilder();
        int last = 0;
        int seq2 = 0;
        int i = 0;
        while (i < format.length()) {
            Iterable $this$firstOrNull$iv = iterablePlaceholders;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                z = false;
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (Placeholder) element$iv;
            } while (!(it.getStart() == i));
            Placeholder p = (Placeholder) element$iv;
            if (p == null) {
                if (format.charAt(i) == '%' && i + 1 < format.length() && format.charAt(i + 1) == '%') {
                    sb.append((CharSequence) format, last, i).append('%');
                    i += 2;
                    last = i;
                } else {
                    i++;
                }
            } else {
                sb.append((CharSequence) format, last, p.getStart());
                Integer position = p.getPosition();
                if (position != null) {
                    int iIntValue = position.intValue() - 1;
                    seq = seq2;
                    seq2 = iIntValue;
                } else {
                    seq = seq2 + 1;
                }
                if (seq2 >= 0 && seq2 < args.size()) {
                    z = true;
                }
                sb.append(z ? args.get(seq2) : "");
                i = p.getEnd();
                last = i;
                seq2 = seq;
            }
        }
        sb.append((CharSequence) format, last, format.length());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String render(ReadableLine line, Function1<? super String, String> localize) {
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(localize, "localize");
        Iterable $this$map$iv = line.getArgs();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ReadableArg it = (ReadableArg) item$iv$iv;
            destination$iv$iv.add(INSTANCE.render(it, localize));
        }
        List args = (List) destination$iv$iv;
        String format = localize.invoke(line.getKey());
        if (format == null) {
            format = line.getKey();
        }
        if (placeholderCount(format) != args.size()) {
            format = line.getKey();
        }
        if (placeholderCount(format) != args.size()) {
            return CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(line.getKey()), (Iterable) args), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        }
        return substitute(format, args);
    }

    public final String render(ReadableArg arg, final Function1<? super String, String> localize) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        Intrinsics.checkNotNullParameter(localize, "localize");
        if (arg instanceof ReadableArg.Text) {
            return ((ReadableArg.Text) arg).getValue();
        }
        if (arg instanceof ReadableArg.Key) {
            String strInvoke = localize.invoke(((ReadableArg.Key) arg).getKey());
            return strInvoke == null ? ((ReadableArg.Key) arg).getKey() : strInvoke;
        }
        if (arg instanceof ReadableArg.Line) {
            return render(((ReadableArg.Line) arg).getLine(), localize);
        }
        if (arg instanceof ReadableArg.Items) {
            List<ReadableArg> items = ((ReadableArg.Items) arg).getItems();
            String str = listSeparatorKey;
            String strInvoke2 = localize.invoke(listSeparatorKey);
            if (strInvoke2 != null) {
                str = strInvoke2;
            }
            return CollectionsKt.joinToString$default(items, str, null, null, 0, null, new Function1() { // from class: com.openminis.app.config.readable.ReadableCore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadableCore.render$lambda$8(localize, (ReadableArg) obj);
                }
            }, 30, null);
        }
        if (!(arg instanceof ReadableArg.Clauses)) {
            throw new NoWhenBranchMatchedException();
        }
        List<ReadableArg> items2 = ((ReadableArg.Clauses) arg).getItems();
        String str2 = clauseSeparatorKey;
        String strInvoke3 = localize.invoke(clauseSeparatorKey);
        if (strInvoke3 != null) {
            str2 = strInvoke3;
        }
        return CollectionsKt.joinToString$default(items2, str2, null, null, 0, null, new Function1() { // from class: com.openminis.app.config.readable.ReadableCore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadableCore.render$lambda$9(localize, (ReadableArg) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$8(Function1 $localize, ReadableArg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.render(it, (Function1<? super String, String>) $localize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$9(Function1 $localize, ReadableArg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.render(it, (Function1<? super String, String>) $localize);
    }

    public final String quoted(String s, int preview) {
        String str;
        Intrinsics.checkNotNullParameter(s, "s");
        String flat = StringsKt.replace$default(s, StringUtils.LF, StringUtils.SPACE, false, 4, (Object) null);
        if (flat.codePointCount(0, flat.length()) > preview) {
            String strSubstring = flat.substring(0, flat.offsetByCodePoints(0, preview));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            str = strSubstring + ToolTextTail.ELLIPSIS;
        } else {
            str = flat;
        }
        return "“" + str + "”";
    }

    public final Pair<Integer, Integer> lineDelta(String old, String str) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(str, "new");
        int count = 0;
        ListDiff d = listDiff(old.length() == 0 ? CollectionsKt.emptyList() : StringsKt.split$default((CharSequence) old, new String[]{StringUtils.LF}, false, 0, 6, (Object) null), str.length() == 0 ? CollectionsKt.emptyList() : StringsKt.split$default((CharSequence) str, new String[]{StringUtils.LF}, false, 0, 6, (Object) null), false);
        int count2 = 0;
        for (ListItem it : d.getAdded()) {
            count2 += it.getCount();
        }
        Integer numValueOf = Integer.valueOf(count2);
        for (ListItem it2 : d.getRemoved()) {
            count += it2.getCount();
        }
        return TuplesKt.to(numValueOf, Integer.valueOf(count));
    }

    public final String safeURL(String s) {
        URI uri;
        Intrinsics.checkNotNullParameter(s, "s");
        try {
            uri = new URI(s);
        } catch (Exception e) {
            uri = null;
        }
        if (uri == null || uri.getScheme() == null || uri.isOpaque()) {
            return StringsKt.substringBefore$default(StringsKt.substringBefore$default(s, '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null);
        }
        try {
            String string = new URI(uri.getScheme(), null, uri.getHost(), uri.getPort(), uri.getPath(), null, null).toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e2) {
            return StringsKt.substringBefore$default(StringsKt.substringBefore$default(s, '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null);
        }
    }

    public final String compactCount(int n) {
        if (n >= 1000000 && n % DurationKt.NANOS_IN_MILLIS == 0) {
            return (n / DurationKt.NANOS_IN_MILLIS) + "M";
        }
        if (n >= 1048576 && n % 1048576 == 0) {
            return (n / 1048576) + "M";
        }
        if (n >= 1000 && n % 1000 == 0) {
            return (n / 1000) + "K";
        }
        if (n >= 1024 && n % 1024 == 0) {
            return (n / 1024) + "K";
        }
        String str = NumberFormat.getIntegerInstance(Locale.US).format(Integer.valueOf(n));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String plainNumber(double d) {
        if ((d == Math.rint(d)) && Math.abs(d) < 1.0E15d) {
            return String.valueOf((long) d);
        }
        NumberFormat f = NumberFormat.getNumberInstance(Locale.US);
        f.setMinimumFractionDigits(0);
        f.setMaximumFractionDigits(2);
        f.setMinimumIntegerDigits(1);
        f.setGroupingUsed(false);
        String str = f.format(d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
