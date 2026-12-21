package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaAdapters.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/openminis/app/quota/QuotaCapabilityRules;", "", "<init>", "()V", "isSubscription", "", "v", "Lcom/openminis/app/quota/QuotaVendor;", "failureDisablesEndpoint", "kind", "Lcom/openminis/app/quota/QuotaError$Kind;", "vendor", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaCapabilityRules {
    public static final int $stable = 0;
    public static final QuotaCapabilityRules INSTANCE = new QuotaCapabilityRules();

    /* JADX INFO: compiled from: QuotaAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuotaError.Kind.values().length];
            try {
                iArr[QuotaError.Kind.notFound.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[QuotaError.Kind.unsupportedResponse.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[QuotaError.Kind.unauthorized.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[QuotaError.Kind.forbidden.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private QuotaCapabilityRules() {
    }

    public final boolean isSubscription(QuotaVendor v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return v == QuotaVendor.claudeSubscription || v == QuotaVendor.codexSubscription;
    }

    public final boolean failureDisablesEndpoint(QuotaError.Kind kind, QuotaVendor vendor) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
            case 2:
                return true;
            case 3:
            case 4:
                return isSubscription(vendor);
            default:
                return false;
        }
    }
}
