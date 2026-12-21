package com.openminis.app.agent.userask;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskRecords;", "", "all", "", "", "Lcom/openminis/app/agent/userask/UserAskRecord;", "record", "requestId", "save", "", "r", "remove", "onAskChanged", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "purge", "nowMs", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UserAskRecords {
    Map<String, UserAskRecord> all();

    void onAskChanged(PendingAsk ask);

    void purge(long nowMs);

    UserAskRecord record(String requestId);

    void remove(String requestId);

    void save(UserAskRecord r);

    /* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static UserAskRecord record(UserAskRecords $this, String requestId) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            return $this.all().get(requestId);
        }

        public static void onAskChanged(UserAskRecords $this, PendingAsk ask) {
            Intrinsics.checkNotNullParameter(ask, "ask");
            if (ask.getConsumed()) {
                $this.remove(ask.getRequestId());
            } else {
                UserAskRecord userAskRecordRecord = $this.record(ask.getRequestId());
                $this.save(UserAskRecord.copy$default(userAskRecordRecord == null ? new UserAskRecord(ask, null, null, false, 14, null) : userAskRecordRecord, ask, null, null, false, 14, null));
            }
        }

        public static void purge(UserAskRecords $this, long nowMs) {
            Map<String, UserAskRecord> mapAll = $this.all();
            for (String k : SetsKt.minus((Set) mapAll.keySet(), (Iterable) UserAskRecovery.INSTANCE.purge(mapAll, nowMs).keySet())) {
                $this.remove(k);
            }
        }
    }
}
