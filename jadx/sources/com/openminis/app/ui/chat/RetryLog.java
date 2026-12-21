package com.openminis.app.ui.chat;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetryBadge.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\tJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/RetryLog;", "", "<init>", "()V", "append", "", "Lcom/openminis/app/ui/chat/RetryRecord;", "log", "attempt", "", "maxAttempts", "atMs", "", "error", "", "model", "endpoint", "delaySec", "badgeText", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RetryLog {
    public static final int $stable = 0;
    public static final RetryLog INSTANCE = new RetryLog();

    private RetryLog() {
    }

    public final List<RetryRecord> append(List<RetryRecord> log, int attempt, int maxAttempts, long atMs, String error, String model, String endpoint, int delaySec) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(model, "model");
        RetryRecord previous = (RetryRecord) CollectionsKt.lastOrNull((List) log);
        boolean switched = (previous == null || (Intrinsics.areEqual(previous.getModel(), model) && Intrinsics.areEqual(previous.getEndpoint(), endpoint))) ? false : true;
        return CollectionsKt.plus((Collection<? extends RetryRecord>) log, new RetryRecord(attempt, maxAttempts, atMs, error, model, endpoint, delaySec, switched));
    }

    public final String badgeText(int attempt, int maxAttempts) {
        if (attempt <= 0) {
            return null;
        }
        return attempt + "/" + maxAttempts;
    }
}
