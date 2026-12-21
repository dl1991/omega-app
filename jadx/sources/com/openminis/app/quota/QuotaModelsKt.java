package com.openminis.app.quota;

import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"canonical", "Ljava/math/BigDecimal;", "quotaString", "", "getQuotaString", "(Ljava/math/BigDecimal;)Ljava/lang/String;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QuotaModelsKt {
    public static final BigDecimal canonical(BigDecimal $this$canonical) {
        BigDecimal bigDecimalM;
        String str;
        Intrinsics.checkNotNullParameter($this$canonical, "<this>");
        if ($this$canonical.signum() == 0) {
            bigDecimalM = BigDecimal.ZERO;
            str = "ZERO";
        } else {
            bigDecimalM = QuotaModelsKt$$ExternalSyntheticBackportWithForwarding0.m($this$canonical);
            str = "stripTrailingZeros(...)";
        }
        Intrinsics.checkNotNullExpressionValue(bigDecimalM, str);
        return bigDecimalM;
    }

    public static final String getQuotaString(BigDecimal $this$quotaString) {
        Intrinsics.checkNotNullParameter($this$quotaString, "<this>");
        if ($this$quotaString.signum() == 0) {
            return "0";
        }
        String plainString = QuotaModelsKt$$ExternalSyntheticBackportWithForwarding0.m($this$quotaString).toPlainString();
        Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
        return plainString;
    }
}
