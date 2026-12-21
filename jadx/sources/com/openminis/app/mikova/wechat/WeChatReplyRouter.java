package com.openminis.app.mikova.wechat;

import com.openminis.app.mibot.queue.TaskKind;
import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunQueue;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WeChatReplyRouter.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0005J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mikova/wechat/WeChatReplyRouter;", "", "<init>", "()V", "route", "", "sender", "text", "queue", "Lcom/openminis/app/mibot/queue/TaskRunQueue;", "isCommand", "", "taskGoal", "cmd", "TASK_COLON", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WeChatReplyRouter {
    public static final WeChatReplyRouter INSTANCE = new WeChatReplyRouter();
    private static final List<String> TASK_COLON = CollectionsKt.listOf((Object[]) new String[]{"任务:", "任务："});
    public static final int $stable = 8;

    private WeChatReplyRouter() {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0122  */
    public final String route(String sender, String text, TaskRunQueue queue) {
        String curLine;
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(queue, "queue");
        String cmd = StringsKt.trim((CharSequence) text).toString();
        if (cmd.length() == 0) {
            return null;
        }
        if (taskGoal(cmd) != null) {
            String goal = taskGoal(cmd);
            Intrinsics.checkNotNull(goal);
            if (goal.length() == 0) {
                return "任务指令缺目标，请写「任务: 要做的事」";
            }
            TaskRun run = TaskRunQueue.enqueue$default(queue, goal, TaskKind.CHAT, 0, null, 12, null);
            return "已排入任务队列：「" + goal + "」（#" + StringsKt.take(run.getId(), 8) + "，待办 " + queue.queue().size() + " 条）";
        }
        if (Intrinsics.areEqual(cmd, "状态") || Intrinsics.areEqual(cmd, "状态?")) {
            TaskRun cur = queue.current();
            if (cur != null) {
                curLine = "正在做「" + cur.getGoal() + "」（" + cur.getState() + "）";
                if (curLine == null) {
                    curLine = "空闲";
                }
            } else {
                curLine = "空闲";
            }
            return "当前：" + curLine + " · 待办：" + queue.queue().size() + " 条";
        }
        if (!Intrinsics.areEqual(cmd, "取消") && !Intrinsics.areEqual(cmd, "取消任务")) {
            return null;
        }
        TaskRun cur2 = queue.current();
        if (cur2 == null) {
            return "当前没有进行中的任务";
        }
        queue.cancel(cur2.getId());
        return "已取消「" + cur2.getGoal() + "」，自动接下一个";
    }

    public final boolean isCommand(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String cmd = StringsKt.trim((CharSequence) text).toString();
        return taskGoal(cmd) != null || Intrinsics.areEqual(cmd, "状态") || Intrinsics.areEqual(cmd, "状态?") || Intrinsics.areEqual(cmd, "取消") || Intrinsics.areEqual(cmd, "取消任务");
    }

    private final String taskGoal(String cmd) {
        Object element$iv;
        String it;
        Iterable $this$firstOrNull$iv = TASK_COLON;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (String) element$iv;
        } while (!StringsKt.startsWith$default(cmd, it, false, 2, (Object) null));
        String prefix = (String) element$iv;
        if (prefix == null) {
            return null;
        }
        return StringsKt.trim((CharSequence) StringsKt.removePrefix(cmd, (CharSequence) prefix)).toString();
    }
}
