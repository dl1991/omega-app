package com.openminis.app.ui.quota;

import android.content.Context;
import android.icu.text.DisplayContext;
import android.icu.text.RelativeDateTimeFormatter;
import android.icu.util.ULocale;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.R;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.quota.QuotaConfidence;
import com.openminis.app.quota.QuotaError;
import com.openminis.app.quota.QuotaPool;
import com.openminis.app.quota.QuotaPoolBinding;
import com.openminis.app.quota.QuotaProvenance;
import com.openminis.app.quota.QuotaRefreshDecision;
import com.openminis.app.quota.QuotaRefreshResult;
import com.openminis.app.quota.QuotaStatus;
import com.openminis.app.quota.QuotaSubject;
import com.openminis.app.quota.QuotaUnit;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaUi.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$J\u0018\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'J\u001c\u0010(\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050*¨\u0006+"}, d2 = {"Lcom/openminis/app/ui/quota/QuotaText;", "", "<init>", "()V", "relative", "", "context", "Landroid/content/Context;", MainScreenWatch.KEY_AT, "", MainScreenWatch.KEY_NOW, "stamp", "time", "unsupported", HelperHandoff.KEY_REASON, "Lcom/openminis/app/quota/QuotaSubject$UnsupportedReason;", "error", NotificationCompat.CATEGORY_ERROR, "Lcom/openminis/app/quota/QuotaError;", "poolName", "pool", "Lcom/openminis/app/quota/QuotaPool;", "kindName", "kind", "Lcom/openminis/app/quota/QuotaPool$Kind;", "statusName", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/QuotaStatus;", "confidence", "c", "Lcom/openminis/app/quota/QuotaConfidence;", "sourceText", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/quota/QuotaProvenance;", "scope", "t", "Lcom/openminis/app/quota/QuotaPoolBinding$Target;", "blocked", "result", "Lcom/openminis/app/quota/QuotaRefreshResult;", "sharing", "labels", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaText {
    public static final int $stable = 0;
    public static final QuotaText INSTANCE = new QuotaText();

    /* JADX INFO: compiled from: QuotaUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[QuotaSubject.UnsupportedReason.values().length];
            try {
                iArr[QuotaSubject.UnsupportedReason.vendorHasNoQuotaAPI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaSubject.UnsupportedReason.unknownVendor.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaSubject.UnsupportedReason.providerTypeUnsupported.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaSubject.UnsupportedReason.passiveNotImplemented.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaSubject.UnsupportedReason.capabilityProbeFailed.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[QuotaError.Kind.values().length];
            try {
                iArr2[QuotaError.Kind.unauthorized.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[QuotaError.Kind.forbidden.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[QuotaError.Kind.notFound.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[QuotaError.Kind.rateLimited.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[QuotaError.Kind.server.ordinal()] = 5;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[QuotaError.Kind.network.ordinal()] = 6;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr2[QuotaError.Kind.badResponse.ordinal()] = 7;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr2[QuotaError.Kind.unsupportedResponse.ordinal()] = 8;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr2[QuotaError.Kind.missingCredential.ordinal()] = 9;
            } catch (NoSuchFieldError e14) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[QuotaPool.Kind.values().length];
            try {
                iArr3[QuotaPool.Kind.prepaidBalance.ordinal()] = 1;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr3[QuotaPool.Kind.spendCap.ordinal()] = 2;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr3[QuotaPool.Kind.allowance.ordinal()] = 3;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr3[QuotaPool.Kind.usageWindow.ordinal()] = 4;
            } catch (NoSuchFieldError e18) {
            }
            try {
                iArr3[QuotaPool.Kind.rateLimit.ordinal()] = 5;
            } catch (NoSuchFieldError e19) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[QuotaStatus.values().length];
            try {
                iArr4[QuotaStatus.available.ordinal()] = 1;
            } catch (NoSuchFieldError e20) {
            }
            try {
                iArr4[QuotaStatus.low.ordinal()] = 2;
            } catch (NoSuchFieldError e21) {
            }
            try {
                iArr4[QuotaStatus.rateLimited.ordinal()] = 3;
            } catch (NoSuchFieldError e22) {
            }
            try {
                iArr4[QuotaStatus.exhausted.ordinal()] = 4;
            } catch (NoSuchFieldError e23) {
            }
            try {
                iArr4[QuotaStatus.unknown.ordinal()] = 5;
            } catch (NoSuchFieldError e24) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[QuotaConfidence.values().length];
            try {
                iArr5[QuotaConfidence.documented.ordinal()] = 1;
            } catch (NoSuchFieldError e25) {
            }
            try {
                iArr5[QuotaConfidence.observedClient.ordinal()] = 2;
            } catch (NoSuchFieldError e26) {
            }
            try {
                iArr5[QuotaConfidence.unverified.ordinal()] = 3;
            } catch (NoSuchFieldError e27) {
            }
            try {
                iArr5[QuotaConfidence.thirdParty.ordinal()] = 4;
            } catch (NoSuchFieldError e28) {
            }
            try {
                iArr5[QuotaConfidence.userDeclared.ordinal()] = 5;
            } catch (NoSuchFieldError e29) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    private QuotaText() {
    }

    public static /* synthetic */ String relative$default(QuotaText quotaText, Context context, long j, long j2, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = System.currentTimeMillis();
        }
        return quotaText.relative(context, j, j2);
    }

    public final String relative(Context context, long at, long now) {
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        RelativeDateTimeFormatter f = RelativeDateTimeFormatter.getInstance(ULocale.forLocale(locale), null, RelativeDateTimeFormatter.Style.SHORT, DisplayContext.CAPITALIZATION_NONE);
        long diff = at - now;
        long abs = Math.abs(diff);
        if (abs < 60000) {
            String str = f.format(RelativeDateTimeFormatter.Direction.PLAIN, RelativeDateTimeFormatter.AbsoluteUnit.NOW);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        RelativeDateTimeFormatter.Direction direction = diff < 0 ? RelativeDateTimeFormatter.Direction.LAST : RelativeDateTimeFormatter.Direction.NEXT;
        if (abs < 3600000) {
            pair = TuplesKt.to(Long.valueOf(abs / 60000), RelativeDateTimeFormatter.RelativeUnit.MINUTES);
        } else if (abs < 86400000) {
            pair = TuplesKt.to(Long.valueOf(abs / 3600000), RelativeDateTimeFormatter.RelativeUnit.HOURS);
        } else if (abs < 604800000) {
            pair = TuplesKt.to(Long.valueOf(abs / 86400000), RelativeDateTimeFormatter.RelativeUnit.DAYS);
        } else if (abs < BackupHistory.RETENTION_MS) {
            pair = TuplesKt.to(Long.valueOf(abs / 604800000), RelativeDateTimeFormatter.RelativeUnit.WEEKS);
        } else {
            pair = TuplesKt.to(Long.valueOf(abs / BackupHistory.RETENTION_MS), RelativeDateTimeFormatter.RelativeUnit.MONTHS);
        }
        long value = ((Number) pair.component1()).longValue();
        RelativeDateTimeFormatter.RelativeUnit unit = (RelativeDateTimeFormatter.RelativeUnit) pair.component2();
        String str2 = f.format(value, direction, unit);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final String stamp(Context context, long at) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String abs = DateFormat.getDateTimeInstance(2, 3, locale).format(new Date(at));
        return abs + ScheduledTaskDetailModel.CARD_SEPARATOR + relative$default(this, context, at, 0L, 4, null);
    }

    public final String time(Context context, long at) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String str = DateFormat.getTimeInstance(3, locale).format(new Date(at));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String unsupported(Context context, QuotaSubject.UnsupportedReason reason) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (WhenMappings.$EnumSwitchMapping$0[reason.ordinal()]) {
            case 1:
                i = R.string.quota_unsupported_no_api;
                break;
            case 2:
                i = R.string.quota_unsupported_unknown_endpoint;
                break;
            case 3:
                i = R.string.quota_unsupported_type;
                break;
            case 4:
                i = R.string.quota_unsupported_passive;
                break;
            case 5:
                i = R.string.quota_unsupported_probe_failed;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String error(Context context, QuotaError err) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(err, "err");
        switch (WhenMappings.$EnumSwitchMapping$1[err.getKind().ordinal()]) {
            case 1:
                i = R.string.quota_error_unauthorized;
                break;
            case 2:
                i = R.string.quota_error_forbidden;
                break;
            case 3:
                i = R.string.quota_error_not_found;
                break;
            case 4:
                i = R.string.quota_error_rate_limited;
                break;
            case 5:
                i = R.string.quota_error_server;
                break;
            case 6:
                i = R.string.quota_error_network;
                break;
            case 7:
            case 8:
                i = R.string.quota_error_bad_response;
                break;
            case 9:
                i = R.string.quota_error_missing_credential;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String poolName(Context context, QuotaPool pool) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pool, "pool");
        switch (WhenMappings.$EnumSwitchMapping$2[pool.getKind().ordinal()]) {
            case 1:
                QuotaUnit unit = pool.getUnit();
                if (unit instanceof QuotaUnit.Currency) {
                    String string = context.getString(R.string.quota_pool_balance_currency, ((QuotaUnit.Currency) unit).getCode());
                    Intrinsics.checkNotNull(string);
                    return string;
                }
                String vendorLabel = pool.getVendorLabel();
                if (vendorLabel != null) {
                    return vendorLabel;
                }
                String string2 = context.getString(R.string.quota_pool_balance);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 2:
                String vendorLabel2 = pool.getVendorLabel();
                if (vendorLabel2 == null) {
                    String string3 = context.getString(R.string.quota_pool_spend_limit);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    return string3;
                }
                return vendorLabel2;
            case 3:
                String vendorLabel3 = pool.getVendorLabel();
                if (vendorLabel3 == null) {
                    String string4 = context.getString(R.string.quota_pool_allowance);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    return string4;
                }
                return vendorLabel3;
            case 4:
                String vendorLabel4 = pool.getVendorLabel();
                if (vendorLabel4 == null) {
                    String string5 = context.getString(R.string.quota_pool_usage_limit);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    return string5;
                }
                return vendorLabel4;
            case 5:
                String vendorLabel5 = pool.getVendorLabel();
                if (vendorLabel5 == null) {
                    String string6 = context.getString(R.string.quota_pool_rate_limit);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    return string6;
                }
                return vendorLabel5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String kindName(Context context, QuotaPool.Kind kind) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$2[kind.ordinal()]) {
            case 1:
                i = R.string.quota_pool_prepaid_balance;
                break;
            case 2:
                i = R.string.quota_pool_spend_limit;
                break;
            case 3:
                i = R.string.quota_pool_allowance;
                break;
            case 4:
                i = R.string.quota_pool_usage_limit;
                break;
            case 5:
                i = R.string.quota_pool_rate_limit;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String statusName(Context context, QuotaStatus status) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        switch (WhenMappings.$EnumSwitchMapping$3[status.ordinal()]) {
            case 1:
                i = R.string.quota_status_available;
                break;
            case 2:
                i = R.string.quota_status_low;
                break;
            case 3:
                i = R.string.quota_status_rate_limited;
                break;
            case 4:
                i = R.string.quota_status_used_up;
                break;
            case 5:
                i = R.string.quota_status_unknown;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String confidence(Context context, QuotaConfidence c) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c, "c");
        switch (WhenMappings.$EnumSwitchMapping$4[c.ordinal()]) {
            case 1:
                i = R.string.quota_confidence_documented;
                break;
            case 2:
                i = R.string.quota_confidence_observed;
                break;
            case 3:
                i = R.string.quota_confidence_unverified;
                break;
            case 4:
                i = R.string.quota_confidence_third_party;
                break;
            case 5:
                i = R.string.quota_confidence_user;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String sourceText(Context context, QuotaProvenance p) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(p, "p");
        return new QuotaResourceStrings(context).source(p.getSource()) + ScheduledTaskDetailModel.CARD_SEPARATOR + confidence(context, p.getConfidence());
    }

    public final String scope(Context context, QuotaPoolBinding.Target t) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t, "t");
        if (!Intrinsics.areEqual(t, QuotaPoolBinding.Target.Subject.INSTANCE)) {
            if (!(t instanceof QuotaPoolBinding.Target.Model)) {
                if (!(t instanceof QuotaPoolBinding.Target.ModelFamily)) {
                    if (!(t instanceof QuotaPoolBinding.Target.Product)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String string = context.getString(R.string.quota_scope_product, ((QuotaPoolBinding.Target.Product) t).getName());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                String string2 = context.getString(R.string.quota_scope_family, ((QuotaPoolBinding.Target.ModelFamily) t).getPattern());
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            String string3 = context.getString(R.string.quota_scope_model, ((QuotaPoolBinding.Target.Model) t).getKey());
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        String string4 = context.getString(R.string.quota_shared_by_all);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    public final String blocked(Context context, QuotaRefreshResult result) {
        QuotaRefreshDecision decision;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        QuotaRefreshResult.Blocked blocked = result instanceof QuotaRefreshResult.Blocked ? (QuotaRefreshResult.Blocked) result : null;
        if (blocked == null || (decision = blocked.getDecision()) == null) {
            return null;
        }
        if (decision instanceof QuotaRefreshDecision.ServerCooldown) {
            return context.getString(R.string.quota_wait_until, time(context, ((QuotaRefreshDecision.ServerCooldown) decision).getUntil()));
        }
        if (decision instanceof QuotaRefreshDecision.ForcedDebounce) {
            return context.getString(R.string.quota_just_refreshed);
        }
        return null;
    }

    public final String sharing(Context context, List<String> labels) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(labels, "labels");
        String string = context.getString(R.string.quota_same_account, CollectionsKt.joinToString$default(labels, "”, “", null, null, 0, null, null, 62, null));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
