package com.openminis.app.quota;

import com.mibot.core.uistate.InterfacesKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaPersistence.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0013J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/quota/QuotaStrings;", "", "credits", "", "requests", "n", "tokens", "used", "figure", "balance", "account", "left", "quota", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/quota/QuotaAmounts$Role;", "period", "Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;", "source", "Lcom/openminis/app/quota/QuotaSource;", "English", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface QuotaStrings {
    String account(String figure);

    String balance(String figure);

    String credits();

    String left(String figure);

    String period(QuotaWindow.CalendarPeriod period);

    String quota();

    String requests(String n);

    String role(QuotaAmounts.Role role);

    String source(QuotaSource source);

    String tokens(String n);

    String used(String figure);

    /* JADX INFO: compiled from: QuotaPersistence.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/quota/QuotaStrings$English;", "Lcom/openminis/app/quota/QuotaStrings;", "<init>", "()V", "credits", "", "requests", "n", "tokens", "used", "figure", "balance", "account", "left", "quota", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/quota/QuotaAmounts$Role;", "period", "Lcom/openminis/app/quota/QuotaWindow$CalendarPeriod;", "source", "Lcom/openminis/app/quota/QuotaSource;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class English implements QuotaStrings {
        public static final int $stable = 0;
        public static final English INSTANCE = new English();

        /* JADX INFO: compiled from: QuotaPersistence.kt */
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

        private English() {
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String credits() {
            return "credits";
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String requests(String n) {
            Intrinsics.checkNotNullParameter(n, "n");
            return n + " requests";
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String tokens(String n) {
            Intrinsics.checkNotNullParameter(n, "n");
            return n + " tokens";
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String used(String figure) {
            Intrinsics.checkNotNullParameter(figure, "figure");
            return figure + " used";
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String balance(String figure) {
            Intrinsics.checkNotNullParameter(figure, "figure");
            return "Balance " + figure;
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String account(String figure) {
            Intrinsics.checkNotNullParameter(figure, "figure");
            return "Account " + figure;
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String left(String figure) {
            Intrinsics.checkNotNullParameter(figure, "figure");
            return figure + " left";
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String quota() {
            return "Quota";
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String role(QuotaAmounts.Role role) {
            Intrinsics.checkNotNullParameter(role, "role");
            if (Intrinsics.areEqual(role, QuotaAmounts.Role.Granted.INSTANCE)) {
                return "Granted";
            }
            if (Intrinsics.areEqual(role, QuotaAmounts.Role.ToppedUp.INSTANCE)) {
                return "Topped up";
            }
            if (Intrinsics.areEqual(role, QuotaAmounts.Role.Voucher.INSTANCE)) {
                return "Voucher";
            }
            if (Intrinsics.areEqual(role, QuotaAmounts.Role.Cash.INSTANCE)) {
                return "Cash";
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
                    return "Daily";
                case 2:
                    return "Weekly";
                case 3:
                    return "Monthly";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @Override // com.openminis.app.quota.QuotaStrings
        public String source(QuotaSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            switch (WhenMappings.$EnumSwitchMapping$1[source.ordinal()]) {
                case 1:
                    return "Official API";
                case 2:
                    return "Official response headers";
                case 3:
                    return "Official stream event";
                case 4:
                    return "Official error response";
                case 5:
                    return "Provider dashboard API";
                case 6:
                    return "Compatible interface (unverified)";
                case 7:
                    return "Relay account quota (relay-reported)";
                case 8:
                    return "Estimated";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
