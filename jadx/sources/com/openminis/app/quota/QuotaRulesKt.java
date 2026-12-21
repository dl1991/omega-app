package com.openminis.app.quota;

import java.math.BigDecimal;
import java.math.MathContext;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u001a\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006*\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"HUNDRED", "Ljava/math/BigDecimal;", "MINUS_ONE", "percentOf", "total", "computedUtilization", "Lcom/openminis/app/quota/QuotaUtilization;", "Lcom/openminis/app/quota/QuotaAmounts;", "kind", "Lcom/openminis/app/quota/QuotaPool$Kind;", "unlimited", "", "utilization", "Lcom/openminis/app/quota/QuotaWindow;", "poolKind", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QuotaRulesKt {
    private static final BigDecimal HUNDRED = new BigDecimal(100);
    private static final BigDecimal MINUS_ONE = new BigDecimal(-1);

    /* JADX INFO: compiled from: QuotaRules.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaPool.Kind.values().length];
            try {
                iArr[QuotaPool.Kind.spendCap.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaPool.Kind.allowance.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaPool.Kind.usageWindow.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaPool.Kind.prepaidBalance.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaPool.Kind.rateLimit.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final BigDecimal percentOf(BigDecimal $this$percentOf, BigDecimal total) {
        Intrinsics.checkNotNullParameter($this$percentOf, "<this>");
        Intrinsics.checkNotNullParameter(total, "total");
        BigDecimal bigDecimalMultiply = $this$percentOf.divide(total, MathContext.DECIMAL128).multiply(HUNDRED);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
        return bigDecimalMultiply;
    }

    public static final QuotaUtilization computedUtilization(QuotaAmounts $this$computedUtilization, QuotaPool.Kind kind, boolean unlimited) {
        Intrinsics.checkNotNullParameter($this$computedUtilization, "<this>");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (unlimited) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
            case 2:
            case 3:
                BigDecimal total = $this$computedUtilization.getTotal();
                if (total == null || total.signum() <= 0) {
                    return null;
                }
                BigDecimal it = $this$computedUtilization.getUsed();
                if (it == null) {
                    BigDecimal it2 = $this$computedUtilization.getRemaining();
                    if (it2 == null) {
                        it = null;
                    } else {
                        it = total.subtract(it2);
                    }
                    if (it == null) {
                        return null;
                    }
                }
                BigDecimal used = it;
                return new QuotaUtilization(percentOf(used, total), QuotaUtilization.Basis.computed);
            case 4:
            case 5:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final QuotaUtilization utilization(QuotaWindow $this$utilization, QuotaPool.Kind poolKind, boolean unlimited) {
        Intrinsics.checkNotNullParameter($this$utilization, "<this>");
        Intrinsics.checkNotNullParameter(poolKind, "poolKind");
        if (unlimited || poolKind == QuotaPool.Kind.prepaidBalance) {
            return null;
        }
        BigDecimal it = $this$utilization.getReportedUsedFraction();
        if (it != null) {
            BigDecimal bigDecimalMultiply = it.multiply(HUNDRED);
            Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
            return new QuotaUtilization(bigDecimalMultiply, QuotaUtilization.Basis.reported);
        }
        BigDecimal it2 = $this$utilization.getReportedRemainingFraction();
        if (it2 != null) {
            BigDecimal bigDecimalMultiply2 = BigDecimal.ONE.subtract(it2).multiply(HUNDRED);
            Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply2, "multiply(...)");
            return new QuotaUtilization(bigDecimalMultiply2, QuotaUtilization.Basis.reportedComplement);
        }
        QuotaAmounts amounts = $this$utilization.getAmounts();
        if (amounts != null) {
            return computedUtilization(amounts, poolKind, unlimited);
        }
        return null;
    }
}
