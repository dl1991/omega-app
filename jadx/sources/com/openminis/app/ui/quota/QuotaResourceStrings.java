package com.openminis.app.ui.quota;

import android.content.Context;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.R;
import com.openminis.app.quota.QuotaAmounts;
import com.openminis.app.quota.QuotaSource;
import com.openminis.app.quota.QuotaStrings;
import com.openminis.app.quota.QuotaWindow;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaUi.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\fH\u0002¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/quota/QuotaResourceStrings;", "Lcom/openminis/app/quota/QuotaStrings;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "s", "", "id", "", "args", "", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "credits", "requests", "n", "tokens", "used", "figure", "balance", "account", "left", "quota", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/quota/QuotaAmounts$Role;", "period", "Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;", "source", "Lcom/openminis/app/quota/QuotaSource;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaResourceStrings implements QuotaStrings {
    public static final int $stable = 8;
    private final Context context;

    /* JADX INFO: compiled from: QuotaUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QuotaWindow.CalendarPeriod.values().length];
            try {
                iArr[QuotaWindow.CalendarPeriod.day.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaWindow.CalendarPeriod.week.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaWindow.CalendarPeriod.month.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[QuotaSource.values().length];
            try {
                iArr2[QuotaSource.officialQuery.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[QuotaSource.officialHeaders.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[QuotaSource.officialStreamEvent.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[QuotaSource.officialErrorSignal.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[QuotaSource.providerDashboardAPI.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[QuotaSource.compatibleInterface.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[QuotaSource.relayAccountLedger.ordinal()] = 7;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[QuotaSource.derived.ordinal()] = 8;
            } catch (NoSuchFieldError e11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public QuotaResourceStrings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final String s(int id, Object... args) {
        String string = this.context.getString(id, Arrays.copyOf(args, args.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String credits() {
        return s(R.string.quota_credits, new Object[0]);
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String requests(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return s(R.string.quota_requests, n);
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String tokens(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return s(R.string.quota_tokens, n);
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String used(String figure) {
        Intrinsics.checkNotNullParameter(figure, "figure");
        return s(R.string.quota_used, figure);
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String balance(String figure) {
        Intrinsics.checkNotNullParameter(figure, "figure");
        return s(R.string.quota_balance_short, figure);
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String account(String figure) {
        Intrinsics.checkNotNullParameter(figure, "figure");
        return s(R.string.quota_account_short, figure);
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String left(String figure) {
        Intrinsics.checkNotNullParameter(figure, "figure");
        return s(R.string.quota_left, figure);
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String quota() {
        return s(R.string.quota_title, new Object[0]);
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String role(QuotaAmounts.Role role) {
        Intrinsics.checkNotNullParameter(role, "role");
        if (Intrinsics.areEqual(role, QuotaAmounts.Role.Granted.INSTANCE)) {
            return s(R.string.quota_role_granted, new Object[0]);
        }
        if (Intrinsics.areEqual(role, QuotaAmounts.Role.ToppedUp.INSTANCE)) {
            return s(R.string.quota_role_topped_up, new Object[0]);
        }
        if (Intrinsics.areEqual(role, QuotaAmounts.Role.Voucher.INSTANCE)) {
            return s(R.string.quota_role_voucher, new Object[0]);
        }
        if (Intrinsics.areEqual(role, QuotaAmounts.Role.Cash.INSTANCE)) {
            return s(R.string.quota_role_cash, new Object[0]);
        }
        if (role instanceof QuotaAmounts.Role.Other) {
            return ((QuotaAmounts.Role.Other) role).getName();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String period(QuotaWindow.CalendarPeriod period) {
        Intrinsics.checkNotNullParameter(period, "period");
        switch (WhenMappings.$EnumSwitchMapping$0[period.ordinal()]) {
            case 1:
                return s(R.string.quota_period_daily, new Object[0]);
            case 2:
                return s(R.string.quota_period_weekly, new Object[0]);
            case 3:
                return s(R.string.quota_period_monthly, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.openminis.app.quota.QuotaStrings
    public String source(QuotaSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        switch (WhenMappings.$EnumSwitchMapping$1[source.ordinal()]) {
            case 1:
                return s(R.string.quota_source_official_query, new Object[0]);
            case 2:
                return s(R.string.quota_source_official_headers, new Object[0]);
            case 3:
                return s(R.string.quota_source_official_stream, new Object[0]);
            case 4:
                return s(R.string.quota_source_official_error, new Object[0]);
            case 5:
                return s(R.string.quota_source_dashboard, new Object[0]);
            case 6:
                return s(R.string.quota_source_compatible, new Object[0]);
            case 7:
                return s(R.string.quota_source_relay, new Object[0]);
            case 8:
                return s(R.string.quota_source_derived, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
