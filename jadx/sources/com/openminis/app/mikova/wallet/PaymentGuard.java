package com.openminis.app.mikova.wallet;

import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentRequestCard.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\"\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/mikova/wallet/PaymentGuard;", "", "<init>", "()V", "holdForPayment", "Lcom/openminis/app/mibot/queue/TaskRun;", "runId", "", "queue", "Lcom/openminis/app/mibot/queue/TaskRunQueue;", "settle", "approved", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentGuard {
    public static final int $stable = 0;
    public static final PaymentGuard INSTANCE = new PaymentGuard();

    private PaymentGuard() {
    }

    public final TaskRun holdForPayment(String runId, TaskRunQueue queue) {
        String id;
        Intrinsics.checkNotNullParameter(queue, "queue");
        if (runId == null) {
            TaskRun taskRunCurrent = queue.current();
            id = taskRunCurrent != null ? taskRunCurrent.getId() : null;
            if (id == null) {
                return null;
            }
        } else {
            id = runId;
        }
        return TaskRunQueue.hold$default(queue, id, null, 2, null);
    }

    public final TaskRun settle(String runId, TaskRunQueue queue, boolean approved) {
        String id;
        Intrinsics.checkNotNullParameter(queue, "queue");
        if (runId == null) {
            TaskRun taskRunCurrent = queue.current();
            id = taskRunCurrent != null ? taskRunCurrent.getId() : null;
            if (id == null) {
                return null;
            }
        } else {
            id = runId;
        }
        return approved ? queue.resume(id) : queue.cancel(id);
    }
}
