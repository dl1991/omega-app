package com.openminis.app.quota;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaPersistence.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\u0014\u001a\u00020\u00152\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00180\u0017J\"\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001a0\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/quota/QuotaLevelRules;", "", "<init>", "()V", "LOW_REMAINING_PERCENT", "Ljava/math/BigDecimal;", "getLOW_REMAINING_PERCENT", "()Ljava/math/BigDecimal;", "LOW_BALANCE_USD", "getLOW_BALANCE_USD", "UNITS_PER_USD", "", "", "getUNITS_PER_USD", "()Ljava/util/Map;", "usd", "amount", "currency", "remainingPercent", "usedPercent", "level", "Lcom/openminis/app/quota/QuotaLevel;", "items", "", "Lkotlin/Pair;", "Lcom/openminis/app/quota/PoolStatus;", "Lcom/openminis/app/quota/QuotaPool;", "v", "Lcom/openminis/app/quota/ModelQuotaView;", "pools", "Lcom/openminis/app/quota/QuotaPoolKey;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaLevelRules {
    public static final int $stable;
    private static final BigDecimal LOW_BALANCE_USD;
    private static final Map<String, BigDecimal> UNITS_PER_USD;
    public static final QuotaLevelRules INSTANCE = new QuotaLevelRules();
    private static final BigDecimal LOW_REMAINING_PERCENT = new BigDecimal(10);

    private QuotaLevelRules() {
    }

    static {
        BigDecimal ONE = BigDecimal.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        LOW_BALANCE_USD = ONE;
        UNITS_PER_USD = MapsKt.mapOf(TuplesKt.to("USD", BigDecimal.ONE), TuplesKt.to("CNY", new BigDecimal("7.2")), TuplesKt.to("CNH", new BigDecimal("7.2")));
        $stable = 8;
    }

    public final BigDecimal getLOW_REMAINING_PERCENT() {
        return LOW_REMAINING_PERCENT;
    }

    public final BigDecimal getLOW_BALANCE_USD() {
        return LOW_BALANCE_USD;
    }

    public final Map<String, BigDecimal> getUNITS_PER_USD() {
        return UNITS_PER_USD;
    }

    public final BigDecimal usd(BigDecimal amount, String currency) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Map<String, BigDecimal> map = UNITS_PER_USD;
        String upperCase = currency.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        BigDecimal it = map.get(upperCase);
        if (it != null) {
            return amount.divide(it, MathContext.DECIMAL128);
        }
        return null;
    }

    public final BigDecimal remainingPercent(BigDecimal usedPercent) {
        Intrinsics.checkNotNullParameter(usedPercent, "usedPercent");
        BigDecimal bigDecimalSubtract = new BigDecimal(100).subtract(usedPercent);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        return bigDecimalSubtract;
    }

    public final QuotaLevel level(List<Pair<PoolStatus, QuotaPool>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Object worst = QuotaLevel.normal;
        BigDecimal prepaidUSD = BigDecimal.ZERO;
        boolean hasPrepaid = false;
        for (Pair<PoolStatus, QuotaPool> pair : items) {
            PoolStatus status = pair.component1();
            QuotaPool p = pair.component2();
            if (status.getStatus() != QuotaStatus.unknown && status.getFreshness() != QuotaFreshness.expired && p.getKind() != QuotaPool.Kind.rateLimit && !p.getUnlimited()) {
                if (p.getVerdict() == QuotaPool.Verdict.rejected) {
                    return QuotaLevel.depleted;
                }
                QuotaUtilization u = status.getUtilization();
                if (u != null) {
                    BigDecimal left = INSTANCE.remainingPercent(u.getPercent());
                    if (left.signum() <= 0) {
                        return QuotaLevel.depleted;
                    }
                    if (left.compareTo(LOW_REMAINING_PERCENT) < 0) {
                        worst = ComparisonsKt.maxOf((QuotaLevel) worst, QuotaLevel.low);
                    }
                }
                QuotaAmounts amounts = p.getAmounts();
                BigDecimal inUSD = null;
                BigDecimal remaining = amounts != null ? amounts.getRemaining() : null;
                if (remaining == null) {
                    if (status.getStatus() == QuotaStatus.exhausted && p.getKind() != QuotaPool.Kind.prepaidBalance) {
                        return QuotaLevel.depleted;
                    }
                } else {
                    QuotaUnit unit = p.getUnit();
                    QuotaUnit.Currency currency = unit instanceof QuotaUnit.Currency ? (QuotaUnit.Currency) unit : null;
                    if (currency != null) {
                        QuotaUnit.Currency it = currency;
                        inUSD = INSTANCE.usd(remaining, it.getCode());
                    }
                    if (inUSD != null) {
                        if (p.getKind() == QuotaPool.Kind.prepaidBalance) {
                            prepaidUSD = prepaidUSD.add(inUSD);
                            hasPrepaid = true;
                        } else {
                            if (inUSD.signum() <= 0) {
                                return QuotaLevel.depleted;
                            }
                            if (inUSD.compareTo(LOW_BALANCE_USD) < 0) {
                                worst = ComparisonsKt.maxOf((QuotaLevel) worst, QuotaLevel.low);
                            }
                        }
                    } else if (remaining.signum() <= 0) {
                        return QuotaLevel.depleted;
                    }
                }
            }
        }
        if (hasPrepaid) {
            if (prepaidUSD.signum() <= 0) {
                return QuotaLevel.depleted;
            }
            if (prepaidUSD.compareTo(LOW_BALANCE_USD) < 0) {
                worst = ComparisonsKt.maxOf((QuotaLevel) worst, QuotaLevel.low);
            }
        }
        return (QuotaLevel) worst;
    }

    public final QuotaLevel level(ModelQuotaView v, Map<QuotaPoolKey, QuotaPool> pools) {
        Map<QuotaPoolKey, QuotaPool> pools2 = pools;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(pools2, "pools");
        Iterable $this$mapNotNull$iv = v.getBound();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ModelQuotaView.BoundPool b = (ModelQuotaView.BoundPool) element$iv$iv$iv;
            QuotaPool it = pools2.get(b.getPoolKey());
            Pair pair = it != null ? TuplesKt.to(b.getStatus(), it) : null;
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            pools2 = pools;
        }
        return level((List) destination$iv$iv);
    }
}
