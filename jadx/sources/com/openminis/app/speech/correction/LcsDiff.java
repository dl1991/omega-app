package com.openminis.app.speech.correction;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCorrectionDiff.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/speech/correction/LcsDiff;", "", "<init>", "()V", "diff", "", "Lcom/openminis/app/speech/correction/LcsDiff$Op;", "a", "", "b", "Op", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LcsDiff {
    public static final int $stable = 0;
    public static final LcsDiff INSTANCE = new LcsDiff();

    private LcsDiff() {
    }

    /* JADX INFO: compiled from: VoiceCorrectionDiff.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/speech/correction/LcsDiff$Op;", "", "Equal", "Replace", "Insert", "Delete", "Lcom/openminis/app/speech/correction/LcsDiff$Op$Delete;", "Lcom/openminis/app/speech/correction/LcsDiff$Op$Equal;", "Lcom/openminis/app/speech/correction/LcsDiff$Op$Insert;", "Lcom/openminis/app/speech/correction/LcsDiff$Op$Replace;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Op {

        /* JADX INFO: compiled from: VoiceCorrectionDiff.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/correction/LcsDiff$Op$Equal;", "Lcom/openminis/app/speech/correction/LcsDiff$Op;", "items", "", "", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Equal implements Op {
            public static final int $stable = 8;
            private final List<String> items;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Equal copy$default(Equal equal, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = equal.items;
                }
                return equal.copy(list);
            }

            public final List<String> component1() {
                return this.items;
            }

            public final Equal copy(List<String> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new Equal(items);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Equal) && Intrinsics.areEqual(this.items, ((Equal) other).items);
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            public String toString() {
                return "Equal(items=" + this.items + ")";
            }

            public Equal(List<String> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                this.items = items;
            }

            public final List<String> getItems() {
                return this.items;
            }
        }

        /* JADX INFO: compiled from: VoiceCorrectionDiff.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/speech/correction/LcsDiff$Op$Replace;", "Lcom/openminis/app/speech/correction/LcsDiff$Op;", "old", "", "", "new", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getOld", "()Ljava/util/List;", "getNew", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Replace implements Op {
            public static final int $stable = 8;
            private final List<String> new;
            private final List<String> old;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Replace copy$default(Replace replace, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = replace.old;
                }
                if ((i & 2) != 0) {
                    list2 = replace.new;
                }
                return replace.copy(list, list2);
            }

            public final List<String> component1() {
                return this.old;
            }

            public final List<String> component2() {
                return this.new;
            }

            public final Replace copy(List<String> old, List<String> list) {
                Intrinsics.checkNotNullParameter(old, "old");
                Intrinsics.checkNotNullParameter(list, "new");
                return new Replace(old, list);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Replace)) {
                    return false;
                }
                Replace replace = (Replace) other;
                return Intrinsics.areEqual(this.old, replace.old) && Intrinsics.areEqual(this.new, replace.new);
            }

            public int hashCode() {
                return (this.old.hashCode() * 31) + this.new.hashCode();
            }

            public String toString() {
                return "Replace(old=" + this.old + ", new=" + this.new + ")";
            }

            public Replace(List<String> old, List<String> list) {
                Intrinsics.checkNotNullParameter(old, "old");
                Intrinsics.checkNotNullParameter(list, "new");
                this.old = old;
                this.new = list;
            }

            public final List<String> getNew() {
                return this.new;
            }

            public final List<String> getOld() {
                return this.old;
            }
        }

        /* JADX INFO: compiled from: VoiceCorrectionDiff.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/correction/LcsDiff$Op$Insert;", "Lcom/openminis/app/speech/correction/LcsDiff$Op;", "items", "", "", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Insert implements Op {
            public static final int $stable = 8;
            private final List<String> items;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Insert copy$default(Insert insert, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = insert.items;
                }
                return insert.copy(list);
            }

            public final List<String> component1() {
                return this.items;
            }

            public final Insert copy(List<String> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new Insert(items);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Insert) && Intrinsics.areEqual(this.items, ((Insert) other).items);
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            public String toString() {
                return "Insert(items=" + this.items + ")";
            }

            public Insert(List<String> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                this.items = items;
            }

            public final List<String> getItems() {
                return this.items;
            }
        }

        /* JADX INFO: compiled from: VoiceCorrectionDiff.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/correction/LcsDiff$Op$Delete;", "Lcom/openminis/app/speech/correction/LcsDiff$Op;", "items", "", "", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Delete implements Op {
            public static final int $stable = 8;
            private final List<String> items;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Delete copy$default(Delete delete, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = delete.items;
                }
                return delete.copy(list);
            }

            public final List<String> component1() {
                return this.items;
            }

            public final Delete copy(List<String> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new Delete(items);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Delete) && Intrinsics.areEqual(this.items, ((Delete) other).items);
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            public String toString() {
                return "Delete(items=" + this.items + ")";
            }

            public Delete(List<String> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                this.items = items;
            }

            public final List<String> getItems() {
                return this.items;
            }
        }
    }

    public final List<Op> diff(List<String> a, List<String> b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.isEmpty() && b.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (a.isEmpty()) {
            return CollectionsKt.listOf(new Op.Insert(b));
        }
        if (b.isEmpty()) {
            return CollectionsKt.listOf(new Op.Delete(a));
        }
        int size = a.size() + 1;
        int[][] lcs = new int[size][];
        for (int i = 0; i < size; i++) {
            lcs[i] = new int[b.size() + 1];
        }
        int i2 = a.size();
        while (true) {
            i2--;
            if (-1 >= i2) {
                break;
            }
            for (int j = b.size() - 1; -1 < j; j--) {
                lcs[i2][j] = Intrinsics.areEqual(a.get(i2), b.get(j)) ? lcs[i2 + 1][j + 1] + 1 : Math.max(lcs[i2 + 1][j], lcs[i2][j + 1]);
            }
        }
        List ops = new ArrayList();
        List pendingOld = new ArrayList();
        List pendingNew = new ArrayList();
        List pendingEqual = new ArrayList();
        int i3 = 0;
        int j2 = 0;
        while (i3 < a.size() && j2 < b.size()) {
            if (Intrinsics.areEqual(a.get(i3), b.get(j2))) {
                diff$flushChanges(pendingOld, pendingNew, ops);
                pendingEqual.add(a.get(i3));
                i3++;
                j2++;
            } else {
                diff$flushEqual(pendingEqual, ops);
                if (lcs[i3 + 1][j2] >= lcs[i3][j2 + 1]) {
                    pendingOld.add(a.get(i3));
                    i3++;
                } else {
                    pendingNew.add(b.get(j2));
                    j2++;
                }
            }
        }
        diff$flushEqual(pendingEqual, ops);
        while (i3 < a.size()) {
            pendingOld.add(a.get(i3));
            i3++;
        }
        while (j2 < b.size()) {
            pendingNew.add(b.get(j2));
            j2++;
        }
        diff$flushChanges(pendingOld, pendingNew, ops);
        return ops;
    }

    private static final void diff$flushChanges(List<String> list, List<String> list2, List<Op> list3) {
        if (list.isEmpty() && list2.isEmpty()) {
            return;
        }
        if (!list.isEmpty() && !list2.isEmpty()) {
            list3.add(new Op.Replace(CollectionsKt.toList(list), CollectionsKt.toList(list2)));
        } else if (list.isEmpty()) {
            list3.add(new Op.Insert(CollectionsKt.toList(list2)));
        } else {
            list3.add(new Op.Delete(CollectionsKt.toList(list)));
        }
        list.clear();
        list2.clear();
    }

    private static final void diff$flushEqual(List<String> list, List<Op> list2) {
        if (list.isEmpty()) {
            return;
        }
        list2.add(new Op.Equal(CollectionsKt.toList(list)));
        list.clear();
    }
}
