package com.mibot.core.replay;

import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteStore.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u001c\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¨\u0006\t"}, d2 = {"samePath", "", "a", "Lcom/mibot/core/replay/Route;", "b", "replacing", "r", "old", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RouteStoreKt {
    public static final boolean samePath(Route a, Route b) {
        boolean z;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.getSteps().size() != b.getSteps().size()) {
            return false;
        }
        Iterable $this$all$iv = CollectionsKt.zip(a.getSteps(), b.getSteps());
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$all$iv) {
                Pair pair = (Pair) element$iv;
                RouteStep x = (RouteStep) pair.component1();
                RouteStep y = (RouteStep) pair.component2();
                if (!(Intrinsics.areEqual(x.getTool(), y.getTool()) && Intrinsics.areEqual(x.getArgsJson(), y.getArgsJson()) && Intrinsics.areEqual(x.getTarget(), y.getTarget()))) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public static final Route replacing(Route r, List<Route> old) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(old, "old");
        int successes = r.getSuccesses();
        Iterator<T> it = old.iterator();
        Object obj = null;
        if (it.hasNext()) {
            Route it2 = (Route) it.next();
            numValueOf = Integer.valueOf(it2.getSuccesses());
            while (it.hasNext()) {
                Route it3 = (Route) it.next();
                Integer numValueOf2 = Integer.valueOf(it3.getSuccesses());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        Integer num = numValueOf;
        int successes2 = Math.max(successes, num != null ? num.intValue() : 0);
        List<Route> $this$firstOrNull$iv = old;
        for (Object element$iv : $this$firstOrNull$iv) {
            Route it4 = (Route) element$iv;
            if (samePath(it4, r)) {
                obj = element$iv;
                break;
            }
        }
        Route same = (Route) obj;
        return same == null ? r.copy((1983 & 1) != 0 ? r.id : null, (1983 & 2) != 0 ? r.template : null, (1983 & 4) != 0 ? r.slots : 0, (1983 & 8) != 0 ? r.packages : null, (1983 & 16) != 0 ? r.appVersions : null, (1983 & 32) != 0 ? r.steps : null, (1983 & 64) != 0 ? r.successes : successes2, (1983 & 128) != 0 ? r.consecutiveMisses : 0, (1983 & 256) != 0 ? r.missStep : null, (1983 & 512) != 0 ? r.disabled : false, (1983 & 1024) != 0 ? r.lastUsedMs : 0L) : r.copy((1983 & 1) != 0 ? r.id : null, (1983 & 2) != 0 ? r.template : null, (1983 & 4) != 0 ? r.slots : 0, (1983 & 8) != 0 ? r.packages : null, (1983 & 16) != 0 ? r.appVersions : null, (1983 & 32) != 0 ? r.steps : null, (1983 & 64) != 0 ? r.successes : successes2, (1983 & 128) != 0 ? r.consecutiveMisses : same.getConsecutiveMisses(), (1983 & 256) != 0 ? r.missStep : same.getMissStep(), (1983 & 512) != 0 ? r.disabled : same.getDisabled(), (1983 & 1024) != 0 ? r.lastUsedMs : 0L);
    }
}
