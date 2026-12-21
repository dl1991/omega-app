package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/quota/QuotaStatusRules;", "", "<init>", "()V", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/QuotaStatus;", "utilization", "Lcom/openminis/app/quota/QuotaUtilization;", "thresholds", "Lcom/openminis/app/quota/QuotaThresholds;", "poolStatus", "Lcom/openminis/app/quota/PoolStatus;", "pool", "Lcom/openminis/app/quota/QuotaPool;", MainScreenWatch.KEY_NOW, "", "policy", "Lcom/openminis/app/quota/QuotaFreshnessPolicy;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaStatusRules {
    public static final int $stable = 0;
    public static final QuotaStatusRules INSTANCE = new QuotaStatusRules();

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaPool.Kind.values().length];
            try {
                iArr[QuotaPool.Kind.prepaidBalance.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaPool.Kind.spendCap.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaPool.Kind.allowance.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaPool.Kind.usageWindow.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaPool.Kind.rateLimit.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private QuotaStatusRules() {
    }

    public final QuotaStatus status(QuotaUtilization utilization, QuotaThresholds thresholds) {
        Intrinsics.checkNotNullParameter(utilization, "utilization");
        Intrinsics.checkNotNullParameter(thresholds, "thresholds");
        if (utilization.getPercent().compareTo(thresholds.getExhaustedPercent()) >= 0) {
            return QuotaStatus.exhausted;
        }
        return utilization.getPercent().compareTo(thresholds.getLowPercent()) >= 0 ? QuotaStatus.low : QuotaStatus.available;
    }

    public static /* synthetic */ PoolStatus poolStatus$default(QuotaStatusRules quotaStatusRules, QuotaPool quotaPool, long j, QuotaFreshnessPolicy quotaFreshnessPolicy, QuotaThresholds quotaThresholds, int i, Object obj) {
        QuotaFreshnessPolicy quotaFreshnessPolicy2;
        QuotaThresholds quotaThresholds2;
        if ((i & 4) == 0) {
            quotaFreshnessPolicy2 = quotaFreshnessPolicy;
        } else {
            quotaFreshnessPolicy2 = new QuotaFreshnessPolicy(0L, 0L, 0L, 7, null);
        }
        if ((i & 8) == 0) {
            quotaThresholds2 = quotaThresholds;
        } else {
            quotaThresholds2 = new QuotaThresholds(null, null, null, 7, null);
        }
        return quotaStatusRules.poolStatus(quotaPool, j, quotaFreshnessPolicy2, quotaThresholds2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:83:0x013b  */
    public final PoolStatus poolStatus(QuotaPool pool, long now, QuotaFreshnessPolicy policy, QuotaThresholds thresholds) {
        BigDecimal low;
        Map<String, BigDecimal> map;
        QuotaStatus s;
        boolean tighter;
        BigDecimal percent;
        BigDecimal percent2;
        Object element$iv;
        boolean z;
        long j = now;
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(policy, "policy");
        Intrinsics.checkNotNullParameter(thresholds, "thresholds");
        QuotaFreshness freshness = policy.freshness(pool, j);
        BigDecimal bigDecimal = null;
        if (freshness == QuotaFreshness.expired) {
            return new PoolStatus(QuotaStatus.unknown, null, null, QuotaFreshness.expired);
        }
        if (pool.getVerdict() == QuotaPool.Verdict.rejected) {
            return new PoolStatus(QuotaStatus.exhausted, null, null, freshness);
        }
        if (pool.getKind() == QuotaPool.Kind.rateLimit) {
            Iterable $this$firstOrNull$iv = pool.getWindows();
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                QuotaWindow w = (QuotaWindow) element$iv;
                if (policy.freshness(w, j) == QuotaFreshness.expired) {
                    z = false;
                } else {
                    QuotaAmounts amounts = w.getAmounts();
                    BigDecimal rem = amounts != null ? amounts.getRemaining() : null;
                    if (rem == null || rem.signum() != 0) {
                        z = false;
                    } else {
                        Long resetsAt = w.getResetsAt();
                        if ((resetsAt != null ? resetsAt.longValue() > j ? 1 : 0 : 0) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                }
            } while (!z);
            QuotaWindow limited = (QuotaWindow) element$iv;
            return new PoolStatus(limited != null ? QuotaStatus.rateLimited : QuotaStatus.available, limited != null ? limited.getId() : null, null, freshness);
        }
        QuotaStatus bestStatus = null;
        QuotaWindow bestWindow = null;
        QuotaUtilization bestUtil = null;
        for (QuotaWindow w2 : pool.getWindows()) {
            if (policy.freshness(w2, j) != QuotaFreshness.expired) {
                QuotaUtilization u = QuotaRulesKt.utilization(w2, pool.getKind(), pool.getUnlimited());
                QuotaAmounts amounts2 = w2.getAmounts();
                BigDecimal remaining = amounts2 != null ? amounts2.getRemaining() : bigDecimal;
                if (u != null) {
                    s = status(u, thresholds);
                } else if (remaining != null) {
                    s = remaining.signum() <= 0 ? QuotaStatus.exhausted : QuotaStatus.available;
                } else {
                    s = QuotaStatus.unknown;
                }
                QuotaStatus current = bestStatus;
                if (current == null) {
                    bestStatus = s;
                    bestWindow = w2;
                    bestUtil = u;
                    bigDecimal = null;
                } else {
                    if (s.compareTo(current) <= 0) {
                        if (s == current) {
                            if (u == null || (percent = u.getPercent()) == null) {
                                percent = QuotaRulesKt.MINUS_ONE;
                            }
                            if (bestUtil == null || (percent2 = bestUtil.getPercent()) == null) {
                                percent2 = QuotaRulesKt.MINUS_ONE;
                            }
                            tighter = percent.compareTo(percent2) > 0;
                        }
                    }
                    if (tighter) {
                        bestStatus = s;
                        bestWindow = w2;
                        bestUtil = u;
                        j = now;
                        bigDecimal = null;
                    }
                }
            }
            j = now;
            bigDecimal = null;
        }
        QuotaStatus amountStatus = QuotaStatus.unknown;
        QuotaUtilization amountUtil = null;
        QuotaAmounts amounts3 = pool.getAmounts();
        if (amounts3 != null) {
            switch (WhenMappings.$EnumSwitchMapping$0[pool.getKind().ordinal()]) {
                case 1:
                    BigDecimal remaining2 = amounts3.getRemaining();
                    if (remaining2 != null) {
                        QuotaUnit unit = pool.getUnit();
                        QuotaUnit.Currency it2 = unit instanceof QuotaUnit.Currency ? (QuotaUnit.Currency) unit : null;
                        if (it2 == null || (map = thresholds.getLowBalance().get(pool.getSubjectId())) == null) {
                            low = null;
                        } else {
                            String upperCase = it2.getCode().toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            low = map.get(upperCase);
                        }
                        amountStatus = remaining2.signum() <= 0 ? QuotaStatus.exhausted : (low == null || remaining2.compareTo(low) >= 0) ? QuotaStatus.available : QuotaStatus.low;
                    }
                    break;
                case 2:
                case 3:
                case 4:
                    QuotaUtilization u2 = QuotaRulesKt.computedUtilization(amounts3, pool.getKind(), pool.getUnlimited());
                    BigDecimal remaining3 = amounts3.getRemaining();
                    if (pool.getUnlimited()) {
                        amountStatus = QuotaStatus.available;
                    } else if (u2 != null) {
                        amountUtil = u2;
                        amountStatus = status(u2, thresholds);
                    } else if (remaining3 != null) {
                        amountStatus = remaining3.signum() <= 0 ? QuotaStatus.exhausted : QuotaStatus.available;
                    }
                    break;
                case 5:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        PoolStatus result = new PoolStatus(amountStatus, null, amountUtil, freshness);
        QuotaStatus bs = bestStatus;
        if (bs != null && bs.compareTo(result.getStatus()) >= 0 && bs != QuotaStatus.unknown) {
            result = new PoolStatus(bs, bestWindow != null ? bestWindow.getId() : null, bestUtil, freshness);
        }
        return (pool.getVerdict() != QuotaPool.Verdict.warning || result.getStatus().compareTo(QuotaStatus.low) >= 0) ? result : PoolStatus.copy$default(result, QuotaStatus.low, null, null, null, 14, null);
    }
}
