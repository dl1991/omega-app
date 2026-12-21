package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006JJ\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00140\t\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\t2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u0002H\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u00020\u00180\u0016¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/quota/QuotaHeadline;", "", "<init>", "()V", "pick", "Lkotlin/Pair;", "Lcom/openminis/app/quota/QuotaPool;", "Lcom/openminis/app/quota/PoolStatus;", "pools", "", MainScreenWatch.KEY_NOW, "", "freshness", "Lcom/openminis/app/quota/QuotaFreshnessPolicy;", "thresholds", "Lcom/openminis/app/quota/QuotaThresholds;", "isCurrencyBalance", "", "pool", "withoutSpentCurrencyBalances", ExifInterface.GPS_DIRECTION_TRUE, "items", "Lkotlin/Function1;", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/QuotaStatus;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaHeadline {
    public static final int $stable = 0;
    public static final QuotaHeadline INSTANCE = new QuotaHeadline();

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaPool.Kind.values().length];
            try {
                iArr[QuotaPool.Kind.usageWindow.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaPool.Kind.prepaidBalance.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaPool.Kind.spendCap.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaPool.Kind.allowance.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaPool.Kind.rateLimit.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private QuotaHeadline() {
    }

    public static /* synthetic */ Pair pick$default(QuotaHeadline quotaHeadline, List list, long j, QuotaFreshnessPolicy quotaFreshnessPolicy, QuotaThresholds quotaThresholds, int i, Object obj) {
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
        return quotaHeadline.pick(list, j, quotaFreshnessPolicy2, quotaThresholds2);
    }

    public final Pair<QuotaPool, PoolStatus> pick(List<QuotaPool> pools, long now, QuotaFreshnessPolicy freshness, QuotaThresholds thresholds) {
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(freshness, "freshness");
        Intrinsics.checkNotNullParameter(thresholds, "thresholds");
        List<QuotaPool> $this$filter$iv = pools;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((QuotaPool) element$iv$iv).getKind() != QuotaPool.Kind.rateLimit) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            QuotaPool it = (QuotaPool) item$iv$iv;
            destination$iv$iv2.add(TuplesKt.to(it, QuotaStatusRules.INSTANCE.poolStatus(it, now, freshness, thresholds)));
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (((PoolStatus) ((Pair) element$iv$iv2).getSecond()).getStatus() != QuotaStatus.unknown) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        List rated = withoutSpentCurrencyBalances((List) destination$iv$iv3, new Function1() { // from class: com.openminis.app.quota.QuotaHeadline$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuotaHeadline.pick$lambda$3((Pair) obj);
            }
        }, new Function1() { // from class: com.openminis.app.quota.QuotaHeadline$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuotaHeadline.pick$lambda$4((Pair) obj);
            }
        });
        if (rated.isEmpty()) {
            return null;
        }
        final Function2 function2 = new Function2() { // from class: com.openminis.app.quota.QuotaHeadline$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(QuotaHeadline.pick$lambda$5((Pair) obj, (Pair) obj2));
            }
        };
        return (Pair) CollectionsKt.maxWithOrNull(rated, new Comparator() { // from class: com.openminis.app.quota.QuotaHeadline$$ExternalSyntheticLambda3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return QuotaHeadline.pick$lambda$6(function2, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuotaPool pick$lambda$3(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (QuotaPool) it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QuotaStatus pick$lambda$4(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((PoolStatus) it.getSecond()).getStatus();
    }

    private static final int pick$rank(QuotaPool p) {
        switch (WhenMappings.$EnumSwitchMapping$0[p.getKind().ordinal()]) {
            case 1:
                return 3;
            case 2:
                return 2;
            case 3:
            case 4:
                return 1;
            case 5:
                return 0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int pick$lambda$6(Function2 $tmp0, Object p0, Object p1) {
        return ((Number) $tmp0.invoke(p0, p1)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int pick$lambda$5(Pair a, Pair b) {
        BigDecimal percent;
        BigDecimal percent2;
        BigDecimal percent3;
        BigDecimal percent4;
        if (((PoolStatus) a.getSecond()).getStatus() != ((PoolStatus) b.getSecond()).getStatus()) {
            return ((PoolStatus) a.getSecond()).getStatus().compareTo(((PoolStatus) b.getSecond()).getStatus());
        }
        QuotaUtilization utilization = ((PoolStatus) a.getSecond()).getUtilization();
        if (utilization == null || (percent = utilization.getPercent()) == null) {
            percent = QuotaRulesKt.MINUS_ONE;
        }
        QuotaUtilization utilization2 = ((PoolStatus) b.getSecond()).getUtilization();
        if (utilization2 == null || (percent2 = utilization2.getPercent()) == null) {
            percent2 = QuotaRulesKt.MINUS_ONE;
        }
        if (percent.compareTo(percent2) == 0) {
            return pick$rank((QuotaPool) a.getFirst()) != pick$rank((QuotaPool) b.getFirst()) ? Intrinsics.compare(pick$rank((QuotaPool) a.getFirst()), pick$rank((QuotaPool) b.getFirst())) : ((QuotaPool) b.getFirst()).getId().getRawValue().compareTo(((QuotaPool) a.getFirst()).getId().getRawValue());
        }
        QuotaUtilization utilization3 = ((PoolStatus) a.getSecond()).getUtilization();
        if (utilization3 == null || (percent3 = utilization3.getPercent()) == null) {
            percent3 = QuotaRulesKt.MINUS_ONE;
        }
        QuotaUtilization utilization4 = ((PoolStatus) b.getSecond()).getUtilization();
        if (utilization4 == null || (percent4 = utilization4.getPercent()) == null) {
            percent4 = QuotaRulesKt.MINUS_ONE;
        }
        return percent3.compareTo(percent4);
    }

    public final boolean isCurrencyBalance(QuotaPool pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        return pool.getKind() == QuotaPool.Kind.prepaidBalance && (pool.getUnit() instanceof QuotaUnit.Currency);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> boolean withoutSpentCurrencyBalances$spent(Function1<? super T, QuotaPool> function1, Function1<? super T, ? extends QuotaStatus> function2, T t) {
        QuotaPool p = function1.invoke(t);
        return p != null && INSTANCE.isCurrencyBalance(p) && function2.invoke(t) == QuotaStatus.exhausted && p.getVerdict() != QuotaPool.Verdict.rejected;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> List<T> withoutSpentCurrencyBalances(List<? extends T> items, Function1<? super T, QuotaPool> pool, Function1<? super T, ? extends QuotaStatus> status) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(status, "status");
        List<? extends T> $this$any$iv = items;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                QuotaPool p = pool.invoke(element$iv);
                if (p != null && INSTANCE.isCurrencyBalance(p) && (status.invoke(element$iv) == QuotaStatus.available || status.invoke(element$iv) == QuotaStatus.low)) {
                    z = true;
                    break;
                }
            }
        }
        boolean funded = z;
        if (!funded) {
            return items;
        }
        List<? extends T> $this$filterNot$iv = items;
        Collection destination$iv$iv = new ArrayList();
        for (T t : $this$filterNot$iv) {
            if (!withoutSpentCurrencyBalances$spent(pool, status, t)) {
                destination$iv$iv.add(t);
            }
        }
        return (List) destination$iv$iv;
    }
}
