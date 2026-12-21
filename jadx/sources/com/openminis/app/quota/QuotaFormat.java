package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: QuotaPersistence.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\rJ,\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\f\u001a\u00020\rJ,\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006 "}, d2 = {"Lcom/openminis/app/quota/QuotaFormat;", "", "<init>", "()V", "amount", "", "value", "Ljava/math/BigDecimal;", "unit", "Lcom/openminis/app/quota/QuotaUnit;", "locale", "Ljava/util/Locale;", "strings", "Lcom/openminis/app/quota/QuotaStrings;", "currency", "code", "number", "compact", "percent", "percentUsedText", "usedPercent", "breakdown", "amounts", "Lcom/openminis/app/quota/QuotaAmounts;", "windowLabel", "w", "Lcom/openminis/app/quota/QuotaWindow;", "shortText", "pool", "Lcom/openminis/app/quota/QuotaPool;", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/PoolStatus;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaFormat {
    public static final int $stable = 0;
    public static final QuotaFormat INSTANCE = new QuotaFormat();

    /* JADX INFO: compiled from: QuotaPersistence.kt */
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

    private QuotaFormat() {
    }

    public static /* synthetic */ String amount$default(QuotaFormat quotaFormat, BigDecimal bigDecimal, QuotaUnit quotaUnit, Locale locale, QuotaStrings quotaStrings, int i, Object obj) {
        if ((i & 4) != 0) {
            locale = Locale.getDefault();
        }
        if ((i & 8) != 0) {
            quotaStrings = QuotaStrings.English.INSTANCE;
        }
        return quotaFormat.amount(bigDecimal, quotaUnit, locale, quotaStrings);
    }

    public final String amount(BigDecimal value, QuotaUnit unit, Locale locale, QuotaStrings strings) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(strings, "strings");
        if (unit instanceof QuotaUnit.Currency) {
            return currency(value, ((QuotaUnit.Currency) unit).getCode(), locale);
        }
        if (unit instanceof QuotaUnit.Credits) {
            String strNumber = number(value, locale);
            String name = ((QuotaUnit.Credits) unit).getName();
            if (name == null) {
                name = strings.credits();
            }
            return strNumber + StringUtils.SPACE + name;
        }
        if (Intrinsics.areEqual(unit, QuotaUnit.Requests.INSTANCE)) {
            return strings.requests(number(value, locale));
        }
        if (unit instanceof QuotaUnit.Tokens) {
            return strings.tokens(compact(value, locale));
        }
        if (Intrinsics.areEqual(unit, QuotaUnit.PercentOnly.INSTANCE)) {
            return percent(value);
        }
        if (unit instanceof QuotaUnit.RateLimit) {
            return number(value, locale);
        }
        if (!(unit instanceof QuotaUnit.Custom)) {
            throw new NoWhenBranchMatchedException();
        }
        return number(value, locale) + StringUtils.SPACE + ((QuotaUnit.Custom) unit).getName();
    }

    public static /* synthetic */ String currency$default(QuotaFormat quotaFormat, BigDecimal bigDecimal, String str, Locale locale, int i, Object obj) {
        if ((i & 4) != 0) {
            locale = Locale.getDefault();
        }
        return quotaFormat.currency(bigDecimal, str, locale);
    }

    public final String currency(BigDecimal value, String code, Locale locale) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(locale, "locale");
        try {
            Result.Companion companion = Result.INSTANCE;
            QuotaFormat quotaFormat = this;
            String upperCase = code.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(Currency.getInstance(upperCase));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Currency currency = (Currency) objM13175constructorimpl;
        if (currency == null) {
            String strNumber = number(value, locale);
            String upperCase2 = code.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            return strNumber + StringUtils.SPACE + upperCase2;
        }
        NumberFormat f = NumberFormat.getCurrencyInstance(locale);
        f.setCurrency(currency);
        f.setMinimumFractionDigits(RangesKt.coerceAtLeast(currency.getDefaultFractionDigits(), 0));
        f.setMaximumFractionDigits(RangesKt.coerceAtLeast(currency.getDefaultFractionDigits(), 0));
        String str = f.format(value);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String number$default(QuotaFormat quotaFormat, BigDecimal bigDecimal, Locale locale, int i, Object obj) {
        if ((i & 2) != 0) {
            locale = Locale.getDefault();
        }
        return quotaFormat.number(bigDecimal, locale);
    }

    public final String number(BigDecimal value, Locale locale) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(locale, "locale");
        NumberFormat f = NumberFormat.getNumberInstance(locale);
        f.setMaximumFractionDigits(6);
        String str = f.format(value);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String compact$default(QuotaFormat quotaFormat, BigDecimal bigDecimal, Locale locale, int i, Object obj) {
        if ((i & 2) != 0) {
            locale = Locale.getDefault();
        }
        return quotaFormat.compact(bigDecimal, locale);
    }

    public final String compact(BigDecimal value, Locale locale) {
        Pair pair;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(locale, "locale");
        BigDecimal abs = value.abs();
        if (abs.compareTo(new BigDecimal("1000000000")) >= 0) {
            pair = TuplesKt.to(new BigDecimal("1000000000"), "B");
        } else if (abs.compareTo(new BigDecimal("1000000")) >= 0) {
            pair = TuplesKt.to(new BigDecimal("1000000"), "M");
        } else {
            if (abs.compareTo(new BigDecimal("1000")) < 0) {
                String suffix = number(value, locale);
                return suffix;
            }
            pair = TuplesKt.to(new BigDecimal("1000"), "K");
        }
        BigDecimal div = (BigDecimal) pair.component1();
        String suffix2 = (String) pair.component2();
        NumberFormat f = NumberFormat.getNumberInstance(locale);
        f.setMaximumFractionDigits(1);
        return f.format(value.divide(div, MathContext.DECIMAL64)) + suffix2;
    }

    public final String percent(BigDecimal value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int scale = (value.signum() <= 0 || value.compareTo(BigDecimal.TEN) >= 0) ? 0 : 1;
        BigDecimal scale2 = value.setScale(scale, RoundingMode.HALF_UP);
        Intrinsics.checkNotNullExpressionValue(scale2, "setScale(...)");
        return QuotaModelsKt.getQuotaString(scale2) + "%";
    }

    public static /* synthetic */ String percentUsedText$default(QuotaFormat quotaFormat, BigDecimal bigDecimal, QuotaStrings quotaStrings, int i, Object obj) {
        if ((i & 2) != 0) {
            quotaStrings = QuotaStrings.English.INSTANCE;
        }
        return quotaFormat.percentUsedText(bigDecimal, quotaStrings);
    }

    public final String percentUsedText(BigDecimal usedPercent, QuotaStrings strings) {
        Intrinsics.checkNotNullParameter(usedPercent, "usedPercent");
        Intrinsics.checkNotNullParameter(strings, "strings");
        return strings.used(percent(usedPercent));
    }

    public static /* synthetic */ String breakdown$default(QuotaFormat quotaFormat, QuotaAmounts quotaAmounts, QuotaUnit quotaUnit, Locale locale, QuotaStrings quotaStrings, int i, Object obj) {
        if ((i & 4) != 0) {
            locale = Locale.getDefault();
        }
        if ((i & 8) != 0) {
            quotaStrings = QuotaStrings.English.INSTANCE;
        }
        return quotaFormat.breakdown(quotaAmounts, quotaUnit, locale, quotaStrings);
    }

    public final String breakdown(QuotaAmounts amounts, final QuotaUnit unit, final Locale locale, final QuotaStrings strings) {
        Intrinsics.checkNotNullParameter(amounts, "amounts");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(strings, "strings");
        if (amounts.getBreakdown().isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(amounts.getBreakdown(), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, new Function1() { // from class: com.openminis.app.quota.QuotaFormat$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuotaFormat.breakdown$lambda$1(strings, unit, locale, (QuotaAmounts.Part) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence breakdown$lambda$1(QuotaStrings $strings, QuotaUnit $unit, Locale $locale, QuotaAmounts.Part it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $strings.role(it.getRole()) + StringUtils.SPACE + INSTANCE.amount(it.getAmount(), $unit, $locale, $strings);
    }

    public static /* synthetic */ String windowLabel$default(QuotaFormat quotaFormat, QuotaWindow quotaWindow, QuotaStrings quotaStrings, int i, Object obj) {
        if ((i & 2) != 0) {
            quotaStrings = QuotaStrings.English.INSTANCE;
        }
        return quotaFormat.windowLabel(quotaWindow, quotaStrings);
    }

    public final String windowLabel(QuotaWindow w, QuotaStrings strings) {
        String strPeriod;
        Intrinsics.checkNotNullParameter(w, "w");
        Intrinsics.checkNotNullParameter(strings, "strings");
        QuotaWindow.CalendarPeriod it = w.getCalendarPeriod();
        return (it == null || (strPeriod = strings.period(it)) == null) ? w.getId() : strPeriod;
    }

    public static /* synthetic */ String shortText$default(QuotaFormat quotaFormat, QuotaPool quotaPool, PoolStatus poolStatus, Locale locale, QuotaStrings quotaStrings, int i, Object obj) {
        if ((i & 4) != 0) {
            locale = Locale.getDefault();
        }
        if ((i & 8) != 0) {
            quotaStrings = QuotaStrings.English.INSTANCE;
        }
        return quotaFormat.shortText(quotaPool, poolStatus, locale, quotaStrings);
    }

    public final String shortText(QuotaPool pool, PoolStatus status, Locale locale, QuotaStrings strings) {
        BigDecimal it;
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(strings, "strings");
        switch (WhenMappings.$EnumSwitchMapping$0[pool.getKind().ordinal()]) {
            case 1:
                QuotaAmounts amounts = pool.getAmounts();
                if (amounts == null || (it = amounts.getRemaining()) == null) {
                    return null;
                }
                return strings.balance(INSTANCE.amount(it, pool.getUnit(), locale, strings));
            case 2:
            case 3:
            case 4:
                QuotaUtilization u = status.getUtilization();
                QuotaAmounts amounts2 = pool.getAmounts();
                BigDecimal r = amounts2 != null ? amounts2.getRemaining() : null;
                if (u != null) {
                    String it2 = status.getDecidingWindowId();
                    String it3 = it2 != null ? it2 + StringUtils.SPACE : null;
                    if (it3 == null) {
                        it3 = "";
                    }
                    String window = strings.account(it3 + percentUsedText(u.getPercent(), strings));
                    return window;
                }
                if (r != null) {
                    return strings.left(amount(r, pool.getUnit(), locale, strings));
                }
                return null;
            case 5:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
