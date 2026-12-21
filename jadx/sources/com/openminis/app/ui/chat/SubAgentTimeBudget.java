package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SubAgentRunDetail.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eJ\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000e¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/SubAgentTimeBudget;", "", "<init>", "()V", "minutes", "", "recorded", "requested", "hasArgs", "", "defaultMinutes", "maxMinutes", "(Ljava/lang/Integer;Ljava/lang/Integer;ZII)Ljava/lang/Integer;", "remainingMs", "", "budgetMinutes", "startedAtMs", "nowMs", "remainingLabel", "Lkotlin/Pair;", "ms", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SubAgentTimeBudget {
    public static final int $stable = 0;
    public static final SubAgentTimeBudget INSTANCE = new SubAgentTimeBudget();

    private SubAgentTimeBudget() {
    }

    public final Integer minutes(Integer recorded, Integer requested, boolean hasArgs, int defaultMinutes, int maxMinutes) {
        if (recorded != null && recorded.intValue() > 0) {
            return recorded;
        }
        if (hasArgs) {
            return Integer.valueOf(RangesKt.coerceIn(requested != null ? requested.intValue() : defaultMinutes, 1, maxMinutes));
        }
        return null;
    }

    public final long remainingMs(int budgetMinutes, long startedAtMs, long nowMs) {
        return (((long) budgetMinutes) * 60000) - (nowMs - startedAtMs);
    }

    public final Pair<Integer, Integer> remainingLabel(long ms) {
        if (ms < 1000) {
            return null;
        }
        int s = (int) (ms / ((long) 1000));
        return TuplesKt.to(Integer.valueOf(s / 60), Integer.valueOf(s % 60));
    }
}
