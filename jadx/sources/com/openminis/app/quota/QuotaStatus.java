package com.openminis.app.quota;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/quota/QuotaStatus;", "", "<init>", "(Ljava/lang/String;I)V", "unknown", "available", "low", "rateLimited", "exhausted", "severity", "", "getSeverity", "()I", "isWarning", "", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum QuotaStatus {
    unknown,
    available,
    low,
    rateLimited,
    exhausted;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public final int getSeverity() {
        return ordinal();
    }

    public final boolean isWarning() {
        return this == low || this == rateLimited || this == exhausted;
    }

    public static EnumEntries<QuotaStatus> getEntries() {
        return $ENTRIES;
    }
}
