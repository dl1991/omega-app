package com.mibot.cap.phone.shell;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SettleBehind.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0012J0\u0010\u0013\u001a\u00020\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/phone/shell/SettleBehind;", "", "<init>", "()V", "TIMEOUT_MS", "", "REORDER_EVERY_MS", "POLL_MS", "plan", "Lcom/mibot/cap/phone/shell/SettleBehind$Plan;", "moved", "", "", "seen", "", "Lcom/mibot/cap/phone/shell/SettleBehind$Seen;", "elapsedMs", "sinceReorderMs", "(Ljava/util/Set;Ljava/util/List;JLjava/lang/Long;)Lcom/mibot/cap/phone/shell/SettleBehind$Plan;", "closeOut", "Lcom/mibot/cap/phone/shell/SettleBehind$Plan$Done;", "fallback", "Seen", "Plan", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettleBehind {
    public static final int $stable = 0;
    public static final SettleBehind INSTANCE = new SettleBehind();
    public static final long POLL_MS = 100;
    public static final long REORDER_EVERY_MS = 750;
    public static final long TIMEOUT_MS = 2000;

    private SettleBehind() {
    }

    /* JADX INFO: compiled from: SettleBehind.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/cap/phone/shell/SettleBehind$Seen;", "", "id", "", "onMain", "", "visible", "<init>", "(IZZ)V", "getId", "()I", "getOnMain", "()Z", "getVisible", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Seen {
        public static final int $stable = 0;
        private final int id;
        private final boolean onMain;
        private final boolean visible;

        public static /* synthetic */ Seen copy$default(Seen seen, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = seen.id;
            }
            if ((i2 & 2) != 0) {
                z = seen.onMain;
            }
            if ((i2 & 4) != 0) {
                z2 = seen.visible;
            }
            return seen.copy(i, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getOnMain() {
            return this.onMain;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getVisible() {
            return this.visible;
        }

        public final Seen copy(int id, boolean onMain, boolean visible) {
            return new Seen(id, onMain, visible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Seen)) {
                return false;
            }
            Seen seen = (Seen) other;
            return this.id == seen.id && this.onMain == seen.onMain && this.visible == seen.visible;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.onMain)) * 31) + Boolean.hashCode(this.visible);
        }

        public String toString() {
            return "Seen(id=" + this.id + ", onMain=" + this.onMain + ", visible=" + this.visible + ")";
        }

        public Seen(int id, boolean onMain, boolean visible) {
            this.id = id;
            this.onMain = onMain;
            this.visible = visible;
        }

        public final int getId() {
            return this.id;
        }

        public final boolean getOnMain() {
            return this.onMain;
        }

        public final boolean getVisible() {
            return this.visible;
        }
    }

    /* JADX INFO: compiled from: SettleBehind.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/phone/shell/SettleBehind$Plan;", "", "Wait", "Done", "Lcom/mibot/cap/phone/shell/SettleBehind$Plan$Done;", "Lcom/mibot/cap/phone/shell/SettleBehind$Plan$Wait;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Plan {

        /* JADX INFO: compiled from: SettleBehind.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/mibot/cap/phone/shell/SettleBehind$Plan$Wait;", "Lcom/mibot/cap/phone/shell/SettleBehind$Plan;", "reorder", "", "", "gone", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getReorder", "()Ljava/util/Set;", "getGone", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Wait implements Plan {
            public static final int $stable = 8;
            private final Set<Integer> gone;
            private final Set<Integer> reorder;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Wait copy$default(Wait wait, Set set, Set set2, int i, Object obj) {
                if ((i & 1) != 0) {
                    set = wait.reorder;
                }
                if ((i & 2) != 0) {
                    set2 = wait.gone;
                }
                return wait.copy(set, set2);
            }

            public final Set<Integer> component1() {
                return this.reorder;
            }

            public final Set<Integer> component2() {
                return this.gone;
            }

            public final Wait copy(Set<Integer> reorder, Set<Integer> gone) {
                Intrinsics.checkNotNullParameter(reorder, "reorder");
                Intrinsics.checkNotNullParameter(gone, "gone");
                return new Wait(reorder, gone);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Wait)) {
                    return false;
                }
                Wait wait = (Wait) other;
                return Intrinsics.areEqual(this.reorder, wait.reorder) && Intrinsics.areEqual(this.gone, wait.gone);
            }

            public int hashCode() {
                return (this.reorder.hashCode() * 31) + this.gone.hashCode();
            }

            public String toString() {
                return "Wait(reorder=" + this.reorder + ", gone=" + this.gone + ")";
            }

            public Wait(Set<Integer> reorder, Set<Integer> gone) {
                Intrinsics.checkNotNullParameter(reorder, "reorder");
                Intrinsics.checkNotNullParameter(gone, "gone");
                this.reorder = reorder;
                this.gone = gone;
            }

            public final Set<Integer> getGone() {
                return this.gone;
            }

            public final Set<Integer> getReorder() {
                return this.reorder;
            }
        }

        /* JADX INFO: compiled from: SettleBehind.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/phone/shell/SettleBehind$Plan$Done;", "Lcom/mibot/cap/phone/shell/SettleBehind$Plan;", AppsAfterTask.KEY_KEPT, "", "", "fallback", "gone", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "getKept", "()Ljava/util/Set;", "getFallback", "getGone", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done implements Plan {
            public static final int $stable = 8;
            private final Set<Integer> fallback;
            private final Set<Integer> gone;
            private final Set<Integer> kept;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Done copy$default(Done done, Set set, Set set2, Set set3, int i, Object obj) {
                if ((i & 1) != 0) {
                    set = done.kept;
                }
                if ((i & 2) != 0) {
                    set2 = done.fallback;
                }
                if ((i & 4) != 0) {
                    set3 = done.gone;
                }
                return done.copy(set, set2, set3);
            }

            public final Set<Integer> component1() {
                return this.kept;
            }

            public final Set<Integer> component2() {
                return this.fallback;
            }

            public final Set<Integer> component3() {
                return this.gone;
            }

            public final Done copy(Set<Integer> kept, Set<Integer> fallback, Set<Integer> gone) {
                Intrinsics.checkNotNullParameter(kept, "kept");
                Intrinsics.checkNotNullParameter(fallback, "fallback");
                Intrinsics.checkNotNullParameter(gone, "gone");
                return new Done(kept, fallback, gone);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Done)) {
                    return false;
                }
                Done done = (Done) other;
                return Intrinsics.areEqual(this.kept, done.kept) && Intrinsics.areEqual(this.fallback, done.fallback) && Intrinsics.areEqual(this.gone, done.gone);
            }

            public int hashCode() {
                return (((this.kept.hashCode() * 31) + this.fallback.hashCode()) * 31) + this.gone.hashCode();
            }

            public String toString() {
                return "Done(kept=" + this.kept + ", fallback=" + this.fallback + ", gone=" + this.gone + ")";
            }

            public Done(Set<Integer> kept, Set<Integer> fallback, Set<Integer> gone) {
                Intrinsics.checkNotNullParameter(kept, "kept");
                Intrinsics.checkNotNullParameter(fallback, "fallback");
                Intrinsics.checkNotNullParameter(gone, "gone");
                this.kept = kept;
                this.fallback = fallback;
                this.gone = gone;
            }

            public final Set<Integer> getFallback() {
                return this.fallback;
            }

            public final Set<Integer> getGone() {
                return this.gone;
            }

            public final Set<Integer> getKept() {
                return this.kept;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    public final Plan plan(Set<Integer> moved, List<Seen> seen, long elapsedMs, Long sinceReorderMs) {
        boolean z;
        int it;
        Intrinsics.checkNotNullParameter(moved, "moved");
        Intrinsics.checkNotNullParameter(seen, "seen");
        List<Seen> $this$associateBy$iv = seen;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            Seen it2 = (Seen) element$iv$iv;
            destination$iv$iv.put(Integer.valueOf(it2.getId()), element$iv$iv);
        }
        Set<Integer> $this$filterTo$iv = moved;
        Collection destination$iv = new LinkedHashSet();
        Iterator it3 = $this$filterTo$iv.iterator();
        while (true) {
            z = true;
            if (!it3.hasNext()) {
                break;
            }
            Object element$iv = it3.next();
            int it4 = ((Number) element$iv).intValue();
            Seen seen2 = (Seen) destination$iv$iv.get(Integer.valueOf(it4));
            if (!(seen2 != null && seen2.getOnMain())) {
                destination$iv.add(element$iv);
            }
        }
        LinkedHashSet gone = (LinkedHashSet) destination$iv;
        Set<Integer> $this$filterTo$iv2 = moved;
        Collection destination$iv2 = new LinkedHashSet();
        for (Object element$iv2 : $this$filterTo$iv2) {
            int it5 = ((Number) element$iv2).intValue();
            Seen s = (Seen) destination$iv$iv.get(Integer.valueOf(it5));
            if (s == null) {
                it = 0;
            } else if (s.getOnMain() && s.getVisible()) {
                it = 1;
            } else {
                it = 0;
            }
            if (it != 0) {
                destination$iv2.add(element$iv2);
            }
        }
        LinkedHashSet front = (LinkedHashSet) destination$iv2;
        Set behind = SetsKt.minus(SetsKt.minus((Set) moved, (Iterable) gone), (Iterable) front);
        if (front.isEmpty()) {
            return new Plan.Done(behind, SetsKt.emptySet(), gone);
        }
        if (elapsedMs >= 2000) {
            return new Plan.Done(behind, front, gone);
        }
        if (sinceReorderMs != null && sinceReorderMs.longValue() < 750) {
            z = false;
        }
        boolean due = z;
        return new Plan.Wait(due ? front : SetsKt.emptySet(), gone);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00de  */
    public final Plan.Done closeOut(Set<Integer> moved, Set<Integer> fallback, List<Seen> seen) {
        int it;
        Intrinsics.checkNotNullParameter(moved, "moved");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Intrinsics.checkNotNullParameter(seen, "seen");
        List<Seen> $this$associateBy$iv = seen;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            Seen it2 = (Seen) element$iv$iv;
            destination$iv$iv.put(Integer.valueOf(it2.getId()), element$iv$iv);
        }
        Set<Integer> $this$filterTo$iv = moved;
        Collection destination$iv = new LinkedHashSet();
        Iterator it3 = $this$filterTo$iv.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object element$iv = it3.next();
            int it4 = ((Number) element$iv).intValue();
            Seen seen2 = (Seen) destination$iv$iv.get(Integer.valueOf(it4));
            if (!(seen2 != null && seen2.getOnMain())) {
                destination$iv.add(element$iv);
            }
        }
        LinkedHashSet gone = (LinkedHashSet) destination$iv;
        Iterable $this$filterTo$iv2 = CollectionsKt.intersect(fallback, moved);
        Collection destination$iv2 = new LinkedHashSet();
        for (Object element$iv2 : $this$filterTo$iv2) {
            int it5 = ((Number) element$iv2).intValue();
            Seen s = (Seen) destination$iv$iv.get(Integer.valueOf(it5));
            if (s == null) {
                it = 0;
            } else if (s.getOnMain() && s.getVisible()) {
                it = 1;
            } else {
                it = 0;
            }
            if (it != 0) {
                destination$iv2.add(element$iv2);
            }
        }
        LinkedHashSet front = (LinkedHashSet) destination$iv2;
        return new Plan.Done(SetsKt.minus(SetsKt.minus((Set) moved, (Iterable) gone), (Iterable) front), front, gone);
    }
}
