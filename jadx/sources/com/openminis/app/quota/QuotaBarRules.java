package com.openminis.app.quota;

import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: QuotaPersistence.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001d\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/quota/QuotaBarRules;", "", "<init>", "()V", "fraction", "", "u", "Lcom/openminis/app/quota/QuotaUtilization;", "(Lcom/openminis/app/quota/QuotaUtilization;)Ljava/lang/Double;", "poolFraction", "pool", "Lcom/openminis/app/quota/QuotaPool;", "(Lcom/openminis/app/quota/QuotaPool;)Ljava/lang/Double;", "windowFraction", "w", "Lcom/openminis/app/quota/QuotaWindow;", "(Lcom/openminis/app/quota/QuotaWindow;Lcom/openminis/app/quota/QuotaPool;)Ljava/lang/Double;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaBarRules {
    public static final int $stable = 0;
    public static final QuotaBarRules INSTANCE = new QuotaBarRules();

    private QuotaBarRules() {
    }

    public final Double fraction(QuotaUtilization u) {
        BigDecimal percent;
        if (u == null || (percent = u.getPercent()) == null) {
            return null;
        }
        double d = percent.doubleValue() / ((double) 100);
        if (!(Math.abs(d) <= Double.MAX_VALUE)) {
            return null;
        }
        return Double.valueOf(RangesKt.coerceIn(d, 0.0d, 1.0d));
    }

    public final Double poolFraction(QuotaPool pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        QuotaAmounts it = pool.getAmounts();
        if (it != null) {
            return INSTANCE.fraction(QuotaRulesKt.computedUtilization(it, pool.getKind(), pool.getUnlimited()));
        }
        return null;
    }

    public final Double windowFraction(QuotaWindow w, QuotaPool pool) {
        Intrinsics.checkNotNullParameter(w, "w");
        Intrinsics.checkNotNullParameter(pool, "pool");
        return fraction(QuotaRulesKt.utilization(w, pool.getKind(), pool.getUnlimited()));
    }
}
