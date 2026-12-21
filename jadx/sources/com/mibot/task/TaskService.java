package com.mibot.task;

import android.content.Context;
import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskService.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ+\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\rJ+\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\rJ+\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/mibot/task/TaskService;", "", "<init>", "()V", "cancel", "", "context", "Landroid/content/Context;", "runKey", "", "handBack", "waitKey", "", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;)V", "finishedMyself", "putAside", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskService {
    public static final int $stable = 0;
    public static final TaskService INSTANCE = new TaskService();

    private TaskService() {
    }

    public static /* synthetic */ void cancel$default(TaskService taskService, Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        taskService.cancel(context, str);
    }

    public final void cancel(Context context, String runKey) {
        String id;
        Intrinsics.checkNotNullParameter(context, "context");
        TaskRunQueue q = TaskRunQueue.INSTANCE.get(context);
        if (runKey == null) {
            TaskRun taskRunCurrent = q.current();
            id = taskRunCurrent != null ? taskRunCurrent.getId() : null;
            if (id == null) {
                return;
            }
        } else {
            id = runKey;
        }
        q.cancel(id);
    }

    public static /* synthetic */ void handBack$default(TaskService taskService, Context context, Integer num, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        taskService.handBack(context, num, str);
    }

    public final void handBack(Context context, Integer waitKey, String runKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        TaskRunQueue q = TaskRunQueue.INSTANCE.get(context);
        if (runKey != null) {
            TaskRunQueue.hold$default(q, runKey, null, 2, null);
        } else {
            q.suspendCurrent(null);
        }
    }

    public static /* synthetic */ void finishedMyself$default(TaskService taskService, Context context, Integer num, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        taskService.finishedMyself(context, num, str);
    }

    public final void finishedMyself(Context context, Integer waitKey, String runKey) {
        String id;
        Intrinsics.checkNotNullParameter(context, "context");
        TaskRunQueue q = TaskRunQueue.INSTANCE.get(context);
        if (runKey == null) {
            TaskRun taskRunCurrent = q.current();
            id = taskRunCurrent != null ? taskRunCurrent.getId() : null;
            if (id == null) {
                return;
            }
        } else {
            id = runKey;
        }
        TaskRunQueue.complete$default(q, id, false, 2, null);
    }

    public static /* synthetic */ void putAside$default(TaskService taskService, Context context, Integer num, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        taskService.putAside(context, num, str);
    }

    public final void putAside(Context context, Integer waitKey, String runKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        TaskRunQueue q = TaskRunQueue.INSTANCE.get(context);
        if (runKey != null) {
            q.hold(runKey, waitKey);
        } else {
            q.suspendCurrent(waitKey);
        }
    }
}
