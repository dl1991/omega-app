package com.mibot.core.replay;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteMatcher.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/replay/RouteChoice;", "", "route", "Lcom/mibot/core/replay/Route;", "slots", "", "", "<init>", "(Lcom/mibot/core/replay/Route;Ljava/util/List;)V", "getRoute", "()Lcom/mibot/core/replay/Route;", "getSlots", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RouteChoice {
    private final Route route;
    private final List<String> slots;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteChoice copy$default(RouteChoice routeChoice, Route route, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            route = routeChoice.route;
        }
        if ((i & 2) != 0) {
            list = routeChoice.slots;
        }
        return routeChoice.copy(route, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Route getRoute() {
        return this.route;
    }

    public final List<String> component2() {
        return this.slots;
    }

    public final RouteChoice copy(Route route, List<String> slots) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(slots, "slots");
        return new RouteChoice(route, slots);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteChoice)) {
            return false;
        }
        RouteChoice routeChoice = (RouteChoice) other;
        return Intrinsics.areEqual(this.route, routeChoice.route) && Intrinsics.areEqual(this.slots, routeChoice.slots);
    }

    public int hashCode() {
        return (this.route.hashCode() * 31) + this.slots.hashCode();
    }

    public String toString() {
        return "RouteChoice(route=" + this.route + ", slots=" + this.slots + ")";
    }

    public RouteChoice(Route route, List<String> slots) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(slots, "slots");
        this.route = route;
        this.slots = slots;
    }

    public final Route getRoute() {
        return this.route;
    }

    public final List<String> getSlots() {
        return this.slots;
    }
}
