package com.openminis.app.usage;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/usage/UsageRange;", "", "<init>", "(Ljava/lang/String;I)V", "TODAY", "LAST_7_DAYS", "LAST_30_DAYS", Rule.ALL, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UsageRange {
    TODAY,
    LAST_7_DAYS,
    LAST_30_DAYS,
    ALL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<UsageRange> getEntries() {
        return $ENTRIES;
    }
}
