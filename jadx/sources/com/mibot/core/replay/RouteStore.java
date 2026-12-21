package com.mibot.core.replay;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteStore.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0006H&J\b\u0010\f\u001a\u00020\rH&J&\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/replay/RouteStore;", "", "all", "", "Lcom/mibot/core/replay/Route;", "put", "", "r", "remove", "id", "", "clear", "count", "", "update", "change", "Lkotlin/Function1;", "putReplacing", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RouteStore {
    List<Route> all();

    void clear();

    int count();

    void put(Route r);

    void putReplacing(Route r);

    void remove(String id);

    void update(String id, Function1<? super Route, Route> change);

    /* JADX INFO: compiled from: RouteStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void update(RouteStore $this, String id, Function1<? super Route, Route> change) {
            Object element$iv;
            Route p0;
            Route it;
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(change, "change");
            Iterable $this$firstOrNull$iv = $this.all();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (Route) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getId(), id));
            Route route = (Route) element$iv;
            if (route == null || (p0 = change.invoke(route)) == null) {
                return;
            }
            $this.put(p0);
        }

        public static void putReplacing(RouteStore $this, Route r) {
            Intrinsics.checkNotNullParameter(r, "r");
            Iterable $this$filter$iv = $this.all();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Route it = (Route) element$iv$iv;
                if (Intrinsics.areEqual(it.getTemplate(), r.getTemplate())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List old = (List) destination$iv$iv;
            $this.put(RouteStoreKt.replacing(r, old));
            List $this$filter$iv2 = old;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                Route it2 = (Route) element$iv$iv2;
                if (!Intrinsics.areEqual(it2.getId(), r.getId())) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            Iterable $this$forEach$iv = (List) destination$iv$iv2;
            for (Object element$iv : $this$forEach$iv) {
                Route it3 = (Route) element$iv;
                $this.remove(it3.getId());
            }
        }
    }
}
