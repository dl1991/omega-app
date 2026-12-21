package com.openminis.app.usage;

import kotlin.Metadata;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"hitRate", "", "num", "", "den", "(JJ)Ljava/lang/Double;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UsageReportKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Double hitRate(long num, long den) {
        if (den > 0) {
            return Double.valueOf(num / den);
        }
        return null;
    }
}
