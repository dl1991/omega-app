package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaPersistence.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/quota/QuotaToneRules;", "", "<init>", "()V", "tone", "Lcom/openminis/app/quota/QuotaTone;", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/QuotaStatus;", "freshness", "Lcom/openminis/app/quota/QuotaFreshness;", "reliablePercent", "", "s", "Lcom/openminis/app/quota/PoolStatus;", "pillTone", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaToneRules {
    public static final int $stable = 0;
    public static final QuotaToneRules INSTANCE = new QuotaToneRules();

    /* JADX INFO: compiled from: QuotaPersistence.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaStatus.values().length];
            try {
                iArr[QuotaStatus.unknown.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaStatus.exhausted.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaStatus.low.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaStatus.rateLimited.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[QuotaStatus.available.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private QuotaToneRules() {
    }

    public final QuotaTone tone(QuotaStatus status, QuotaFreshness freshness, boolean reliablePercent) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(freshness, "freshness");
        if (freshness == QuotaFreshness.expired) {
            return QuotaTone.muted;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
            case 1:
                return QuotaTone.muted;
            case 2:
                return QuotaTone.critical;
            case 3:
            case 4:
                return QuotaTone.caution;
            case 5:
                return reliablePercent ? QuotaTone.healthy : QuotaTone.normal;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final QuotaTone tone(PoolStatus s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return tone(s.getStatus(), s.getFreshness(), s.getUtilization() != null);
    }

    public final QuotaTone pillTone(PoolStatus s) {
        Intrinsics.checkNotNullParameter(s, "s");
        QuotaTone it = tone(s);
        return it == QuotaTone.healthy ? QuotaTone.normal : it;
    }
}
