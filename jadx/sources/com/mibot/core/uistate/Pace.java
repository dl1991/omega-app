package com.mibot.core.uistate;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* JADX INFO: compiled from: Pace.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bJ&\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rJB\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\f\u001a\u00020\rJV\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\u0016\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/uistate/Pace;", "", "<init>", "()V", "pick", "", "random", "Lkotlin/random/Random;", "r", "Lkotlin/ranges/LongRange;", "", "Lkotlin/ranges/IntRange;", "bow", "", "dist", "fraction", "maxPx", "control", "Lkotlin/Pair;", MainScreenWatch.KEY_FROM, "to", "bezier", "t", "ease", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pace {
    public static final Pace INSTANCE = new Pace();

    private Pace() {
    }

    public final long pick(Random random, LongRange r) {
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(r, "r");
        return r.getFirst() >= r.getLast() ? r.getFirst() : random.nextLong(r.getFirst(), r.getLast() + 1);
    }

    public final int pick(Random random, IntRange r) {
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(r, "r");
        return r.getFirst() >= r.getLast() ? r.getFirst() : random.nextInt(r.getFirst(), r.getLast() + 1);
    }

    public final double bow(Random random, double dist, double fraction, double maxPx) {
        Intrinsics.checkNotNullParameter(random, "random");
        return Math.min(dist * fraction, maxPx) * random.nextDouble(-1.0d, 1.0d);
    }

    public final Pair<Double, Double> control(Pair<Double, Double> from, Pair<Double, Double> to, double bow) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        double x0 = from.component1().doubleValue();
        double y0 = from.component2().doubleValue();
        double x1 = to.component1().doubleValue();
        double y1 = to.component2().doubleValue();
        double dist = Math.hypot(x1 - x0, y1 - y0);
        if (dist == 0.0d) {
            double d = 2;
            return TuplesKt.to(Double.valueOf((x0 + x1) / d), Double.valueOf((y0 + y1) / d));
        }
        double d2 = 2;
        return TuplesKt.to(Double.valueOf(((x0 + x1) / d2) - (((y1 - y0) / dist) * bow)), Double.valueOf(((y0 + y1) / d2) + (((x1 - x0) / dist) * bow)));
    }

    public final Pair<Double, Double> bezier(Pair<Double, Double> from, Pair<Double, Double> control, Pair<Double, Double> to, double t) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(control, "control");
        Intrinsics.checkNotNullParameter(to, "to");
        double u = ((double) 1) - t;
        double d = 2;
        return TuplesKt.to(Double.valueOf((u * u * from.getFirst().doubleValue()) + (d * u * t * control.getFirst().doubleValue()) + (t * t * to.getFirst().doubleValue())), Double.valueOf((u * u * from.getSecond().doubleValue()) + (d * u * t * control.getSecond().doubleValue()) + (t * t * to.getSecond().doubleValue())));
    }

    public final double ease(double t) {
        return t * t * (((double) 3) - (((double) 2) * t));
    }
}
