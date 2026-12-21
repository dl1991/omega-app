package com.openminis.app.mibot.queue;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TaskRunQueue.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bJ3\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u0004\u0018\u00010\tJ\u0017\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0012J\u001a\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0012J!\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0012J\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0016\u0010*\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0018\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006."}, d2 = {"Lcom/openminis/app/mibot/queue/TaskRunQueue;", "", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "_runs", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/mibot/queue/TaskRun;", "runs", "Lkotlinx/coroutines/flow/StateFlow;", "getRuns", "()Lkotlinx/coroutines/flow/StateFlow;", "current", "queue", "enqueue", "goal", "", "kind", "Lcom/openminis/app/mibot/queue/TaskKind;", "priority", "", "breakpoint", "(Ljava/lang/String;Lcom/openminis/app/mibot/queue/TaskKind;ILjava/lang/Integer;)Lcom/openminis/app/mibot/queue/TaskRun;", "startNext", "suspendCurrent", "(Ljava/lang/Integer;)Lcom/openminis/app/mibot/queue/TaskRun;", "resume", "runId", "complete", "failed", "", "cancel", "hold", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/openminis/app/mibot/queue/TaskRun;", "promote", "prune", "", "commit", "list", "load", "encode", "decode", "s", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskRunQueue {
    private static final String KEY = "task_run_queue";
    private final MutableStateFlow<List<TaskRun>> _runs;
    private final SharedPreferences prefs;
    private final StateFlow<List<TaskRun>> runs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public TaskRunQueue(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
        this._runs = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.runs = FlowKt.asStateFlow(this._runs);
        this._runs.setValue(load());
    }

    public final StateFlow<List<TaskRun>> getRuns() {
        return this.runs;
    }

    public final TaskRun current() {
        Object element$iv;
        Iterable $this$firstOrNull$iv = this._runs.getValue();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            TaskRun it2 = (TaskRun) element$iv;
            if (it2.getState() == TaskRunState.RUNNING) {
                return (TaskRun) element$iv;
            }
        }
        element$iv = null;
        return (TaskRun) element$iv;
    }

    public final List<TaskRun> queue() {
        Iterable $this$filter$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            TaskRun it = (TaskRun) element$iv$iv;
            if (SetsKt.setOf((Object[]) new TaskRunState[]{TaskRunState.QUEUED, TaskRunState.HELD}).contains(it.getState())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public static /* synthetic */ TaskRun enqueue$default(TaskRunQueue taskRunQueue, String str, TaskKind taskKind, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            taskKind = TaskKind.CHAT;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        return taskRunQueue.enqueue(str, taskKind, i, num);
    }

    public final synchronized TaskRun enqueue(String goal, TaskKind kind, int priority, Integer breakpoint) {
        TaskRun run;
        int it;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(kind, "kind");
        run = new TaskRun(null, goal, kind, priority, null, breakpoint, null, 0L, null, null, 977, null);
        List<TaskRun> mutableList = CollectionsKt.toMutableList((Collection) this._runs.getValue());
        if (priority <= 0) {
            it = mutableList.size();
        } else {
            int index$iv = 0;
            Iterator<TaskRun> it2 = mutableList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object item$iv = it2.next();
                    TaskRun it3 = (TaskRun) item$iv;
                    if ((it3.getState() == TaskRunState.DONE || it3.getState() == TaskRunState.FAILED || it3.getPriority() > priority) ? false : true) {
                        break;
                    }
                    index$iv++;
                } else {
                    index$iv = -1;
                    break;
                }
            }
            it = index$iv;
            if (it < 0) {
                it = mutableList.size();
            }
        }
        mutableList.add(it, run);
        commit(mutableList);
        return run;
    }

    public final synchronized TaskRun startNext() {
        Object element$iv;
        Iterable $this$firstOrNull$iv = this._runs.getValue();
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!(((TaskRun) element$iv).getState() == TaskRunState.QUEUED));
        TaskRun next = (TaskRun) element$iv;
        if (next == null) {
            return null;
        }
        Iterable $this$map$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            TaskRun it2 = (TaskRun) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it2.getId(), next.getId()) ? it2.copy((495 & 1) != 0 ? it2.id : null, (495 & 2) != 0 ? it2.goal : null, (495 & 4) != 0 ? it2.kind : null, (495 & 8) != 0 ? it2.priority : 0, (495 & 16) != 0 ? it2.state : TaskRunState.RUNNING, (495 & 32) != 0 ? it2.breakpoint : null, (495 & 64) != 0 ? it2.runId : null, (495 & 128) != 0 ? it2.createdAt : 0L, (495 & 256) != 0 ? it2.startedAt : Long.valueOf(System.currentTimeMillis()), (495 & 512) != 0 ? it2.doneAt : null) : it2);
        }
        List list = (List) destination$iv$iv;
        commit(list);
        return next.copy((495 & 1) != 0 ? next.id : null, (495 & 2) != 0 ? next.goal : null, (495 & 4) != 0 ? next.kind : null, (495 & 8) != 0 ? next.priority : 0, (495 & 16) != 0 ? next.state : TaskRunState.RUNNING, (495 & 32) != 0 ? next.breakpoint : null, (495 & 64) != 0 ? next.runId : null, (495 & 128) != 0 ? next.createdAt : 0L, (495 & 256) != 0 ? next.startedAt : null, (495 & 512) != 0 ? next.doneAt : null);
    }

    public final synchronized TaskRun suspendCurrent(Integer breakpoint) {
        TaskRun cur = current();
        if (cur == null) {
            return null;
        }
        Iterable $this$map$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            TaskRun it = (TaskRun) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it.getId(), cur.getId()) ? it.copy((495 & 1) != 0 ? it.id : null, (495 & 2) != 0 ? it.goal : null, (495 & 4) != 0 ? it.kind : null, (495 & 8) != 0 ? it.priority : 0, (495 & 16) != 0 ? it.state : TaskRunState.HELD, (495 & 32) != 0 ? it.breakpoint : breakpoint, (495 & 64) != 0 ? it.runId : null, (495 & 128) != 0 ? it.createdAt : 0L, (495 & 256) != 0 ? it.startedAt : null, (495 & 512) != 0 ? it.doneAt : null) : it);
        }
        List list = (List) destination$iv$iv;
        commit(list);
        return cur.copy((495 & 1) != 0 ? cur.id : null, (495 & 2) != 0 ? cur.goal : null, (495 & 4) != 0 ? cur.kind : null, (495 & 8) != 0 ? cur.priority : 0, (495 & 16) != 0 ? cur.state : TaskRunState.HELD, (495 & 32) != 0 ? cur.breakpoint : breakpoint, (495 & 64) != 0 ? cur.runId : null, (495 & 128) != 0 ? cur.createdAt : 0L, (495 & 256) != 0 ? cur.startedAt : null, (495 & 512) != 0 ? cur.doneAt : null);
    }

    public final synchronized TaskRun resume(String runId) {
        Object element$iv;
        TaskRun it;
        Intrinsics.checkNotNullParameter(runId, "runId");
        Iterable $this$firstOrNull$iv = this._runs.getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (TaskRun) element$iv;
        } while (!(Intrinsics.areEqual(it.getId(), runId) && it.getState() == TaskRunState.HELD));
        TaskRun run = (TaskRun) element$iv;
        if (run == null) {
            return null;
        }
        Iterable $this$map$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            TaskRun it3 = (TaskRun) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it3.getId(), runId) ? it3.copy((495 & 1) != 0 ? it3.id : null, (495 & 2) != 0 ? it3.goal : null, (495 & 4) != 0 ? it3.kind : null, (495 & 8) != 0 ? it3.priority : 0, (495 & 16) != 0 ? it3.state : TaskRunState.RUNNING, (495 & 32) != 0 ? it3.breakpoint : null, (495 & 64) != 0 ? it3.runId : null, (495 & 128) != 0 ? it3.createdAt : 0L, (495 & 256) != 0 ? it3.startedAt : Long.valueOf(System.currentTimeMillis()), (495 & 512) != 0 ? it3.doneAt : null) : it3);
        }
        List list = (List) destination$iv$iv;
        commit(list);
        return run.copy((495 & 1) != 0 ? run.id : null, (495 & 2) != 0 ? run.goal : null, (495 & 4) != 0 ? run.kind : null, (495 & 8) != 0 ? run.priority : 0, (495 & 16) != 0 ? run.state : TaskRunState.RUNNING, (495 & 32) != 0 ? run.breakpoint : null, (495 & 64) != 0 ? run.runId : null, (495 & 128) != 0 ? run.createdAt : 0L, (495 & 256) != 0 ? run.startedAt : null, (495 & 512) != 0 ? run.doneAt : null);
    }

    public static /* synthetic */ TaskRun complete$default(TaskRunQueue taskRunQueue, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return taskRunQueue.complete(str, z);
    }

    public final synchronized TaskRun complete(String runId, boolean failed) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        TaskRunState fin = failed ? TaskRunState.FAILED : TaskRunState.DONE;
        Iterable $this$map$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            TaskRun it = (TaskRun) item$iv$iv;
            TaskRun taskRunCopy = Intrinsics.areEqual(it.getId(), runId) ? it.copy((495 & 1) != 0 ? it.id : null, (495 & 2) != 0 ? it.goal : null, (495 & 4) != 0 ? it.kind : null, (495 & 8) != 0 ? it.priority : 0, (495 & 16) != 0 ? it.state : fin, (495 & 32) != 0 ? it.breakpoint : null, (495 & 64) != 0 ? it.runId : null, (495 & 128) != 0 ? it.createdAt : 0L, (495 & 256) != 0 ? it.startedAt : null, (495 & 512) != 0 ? it.doneAt : Long.valueOf(System.currentTimeMillis())) : it;
            Collection destination$iv$iv2 = destination$iv$iv;
            destination$iv$iv2.add(taskRunCopy);
            destination$iv$iv = destination$iv$iv2;
        }
        List list = (List) destination$iv$iv;
        commit(list);
        return startNext();
    }

    public final synchronized TaskRun cancel(String runId) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Iterable $this$map$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            TaskRun it = (TaskRun) item$iv$iv;
            destination$iv$iv.add((!Intrinsics.areEqual(it.getId(), runId) || it.getState() == TaskRunState.DONE || it.getState() == TaskRunState.FAILED) ? it : it.copy((495 & 1) != 0 ? it.id : null, (495 & 2) != 0 ? it.goal : null, (495 & 4) != 0 ? it.kind : null, (495 & 8) != 0 ? it.priority : 0, (495 & 16) != 0 ? it.state : TaskRunState.FAILED, (495 & 32) != 0 ? it.breakpoint : null, (495 & 64) != 0 ? it.runId : null, (495 & 128) != 0 ? it.createdAt : 0L, (495 & 256) != 0 ? it.startedAt : null, (495 & 512) != 0 ? it.doneAt : Long.valueOf(System.currentTimeMillis())));
        }
        List list = (List) destination$iv$iv;
        commit(list);
        return startNext();
    }

    public static /* synthetic */ TaskRun hold$default(TaskRunQueue taskRunQueue, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return taskRunQueue.hold(str, num);
    }

    public final synchronized TaskRun hold(String runId, Integer breakpoint) {
        Object element$iv;
        TaskRun it;
        Intrinsics.checkNotNullParameter(runId, "runId");
        Iterable $this$firstOrNull$iv = this._runs.getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (TaskRun) element$iv;
        } while (!((!Intrinsics.areEqual(it.getId(), runId) || it.getState() == TaskRunState.DONE || it.getState() == TaskRunState.FAILED) ? false : true));
        TaskRun run = (TaskRun) element$iv;
        if (run == null) {
            return null;
        }
        Iterable $this$map$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            TaskRun it3 = (TaskRun) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it3.getId(), runId) ? it3.copy((495 & 1) != 0 ? it3.id : null, (495 & 2) != 0 ? it3.goal : null, (495 & 4) != 0 ? it3.kind : null, (495 & 8) != 0 ? it3.priority : 0, (495 & 16) != 0 ? it3.state : TaskRunState.HELD, (495 & 32) != 0 ? it3.breakpoint : breakpoint, (495 & 64) != 0 ? it3.runId : null, (495 & 128) != 0 ? it3.createdAt : 0L, (495 & 256) != 0 ? it3.startedAt : null, (495 & 512) != 0 ? it3.doneAt : null) : it3);
        }
        List list = (List) destination$iv$iv;
        commit(list);
        return run.copy((495 & 1) != 0 ? run.id : null, (495 & 2) != 0 ? run.goal : null, (495 & 4) != 0 ? run.kind : null, (495 & 8) != 0 ? run.priority : 0, (495 & 16) != 0 ? run.state : TaskRunState.HELD, (495 & 32) != 0 ? run.breakpoint : breakpoint, (495 & 64) != 0 ? run.runId : null, (495 & 128) != 0 ? run.createdAt : 0L, (495 & 256) != 0 ? run.startedAt : null, (495 & 512) != 0 ? run.doneAt : null);
    }

    public final synchronized TaskRun promote(String runId) {
        Object element$iv;
        TaskRun it;
        Intrinsics.checkNotNullParameter(runId, "runId");
        Iterable $this$firstOrNull$iv = this._runs.getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (TaskRun) element$iv;
        } while (!((!Intrinsics.areEqual(it.getId(), runId) || it.getState() == TaskRunState.DONE || it.getState() == TaskRunState.FAILED) ? false : true));
        TaskRun run = (TaskRun) element$iv;
        if (run == null) {
            return null;
        }
        Iterable $this$filter$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (!Intrinsics.areEqual(((TaskRun) element$iv$iv).getId(), runId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List rest = (List) destination$iv$iv;
        commit(CollectionsKt.plus((Collection) CollectionsKt.listOf(run.copy((495 & 1) != 0 ? run.id : null, (495 & 2) != 0 ? run.goal : null, (495 & 4) != 0 ? run.kind : null, (495 & 8) != 0 ? run.priority : Integer.MAX_VALUE, (495 & 16) != 0 ? run.state : TaskRunState.QUEUED, (495 & 32) != 0 ? run.breakpoint : null, (495 & 64) != 0 ? run.runId : null, (495 & 128) != 0 ? run.createdAt : 0L, (495 & 256) != 0 ? run.startedAt : null, (495 & 512) != 0 ? run.doneAt : null)), (Iterable) rest));
        return startNext();
    }

    public final synchronized void prune() {
        Iterable $this$filter$iv = this._runs.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            TaskRun it = (TaskRun) element$iv$iv;
            if (it.getState() == TaskRunState.QUEUED || it.getState() == TaskRunState.RUNNING || it.getState() == TaskRunState.HELD) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List live = (List) destination$iv$iv;
        commit(live);
    }

    private final void commit(List<TaskRun> list) {
        this._runs.setValue(list);
        this.prefs.edit().putString(KEY, encode(list)).apply();
    }

    private final List<TaskRun> load() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            TaskRunQueue $this$load_u24lambda_u2416 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$load_u24lambda_u2416.decode($this$load_u24lambda_u2416.prefs.getString(KEY, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = CollectionsKt.emptyList();
        }
        return (List) objM13175constructorimpl;
    }

    private final String encode(List<TaskRun> list) throws JSONException {
        JSONArray arr = new JSONArray();
        List<TaskRun> $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            TaskRun r = (TaskRun) element$iv;
            JSONObject $this$encode_u24lambda_u2419_u24lambda_u2418 = new JSONObject();
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("id", r.getId());
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("goal", r.getGoal());
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("kind", r.getKind().name());
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("priority", r.getPriority());
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("state", r.getState().name());
            Object breakpoint = r.getBreakpoint();
            if (breakpoint == null) {
                breakpoint = JSONObject.NULL;
            }
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("breakpoint", breakpoint);
            Object runId = r.getRunId();
            if (runId == null) {
                runId = JSONObject.NULL;
            }
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("runId", runId);
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("createdAt", r.getCreatedAt());
            Object startedAt = r.getStartedAt();
            if (startedAt == null) {
                startedAt = JSONObject.NULL;
            }
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("startedAt", startedAt);
            Object doneAt = r.getDoneAt();
            if (doneAt == null) {
                doneAt = JSONObject.NULL;
            }
            $this$encode_u24lambda_u2419_u24lambda_u2418.put("doneAt", doneAt);
            arr.put($this$encode_u24lambda_u2419_u24lambda_u2418);
        }
        String string = arr.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x018c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0192  */
    /* JADX WARN: Code duplicated, block: B:97:0x0198 A[SYNTHETIC] */
    private final List<TaskRun> decode(String s) {
        String str;
        JSONArray arr;
        Iterable $this$mapNotNull$iv;
        String str2;
        Object objM13175constructorimpl;
        TaskRun taskRun;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        String str3 = "runId";
        String str4 = "breakpoint";
        String str5 = s;
        if (str5 == null || StringsKt.isBlank(str5)) {
            return CollectionsKt.emptyList();
        }
        JSONArray arr2 = new JSONArray(s);
        Iterable $this$mapNotNull$iv2 = RangesKt.until(0, arr2.length());
        Collection destination$iv$iv = new ArrayList();
        Iterator<Integer> it = $this$mapNotNull$iv2.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            try {
                Result.Companion companion = Result.INSTANCE;
                TaskRunQueue taskRunQueue = this;
                try {
                    JSONObject o = arr2.getJSONObject(element$iv$iv$iv);
                    String string = o.getString("id");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arr = arr2;
                    try {
                        String string2 = o.getString("goal");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            String string3 = o.getString("kind");
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            objM13175constructorimpl2 = Result.m13175constructorimpl(TaskKind.valueOf(string3));
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        TaskKind taskKind = TaskKind.CHAT;
                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            objM13175constructorimpl2 = taskKind;
                        }
                        TaskKind taskKind2 = (TaskKind) objM13175constructorimpl2;
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        try {
                            int iOptInt = o.optInt("priority", 0);
                            try {
                                Result.Companion companion4 = Result.INSTANCE;
                                String string4 = o.getString("state");
                                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                objM13175constructorimpl3 = Result.m13175constructorimpl(TaskRunState.valueOf(string4));
                            } catch (Throwable th2) {
                                Result.Companion companion5 = Result.INSTANCE;
                                objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                            }
                            TaskRunState taskRunState = TaskRunState.QUEUED;
                            if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                                objM13175constructorimpl3 = taskRunState;
                            }
                            str2 = str3;
                            str = str4;
                            try {
                                objM13175constructorimpl = Result.m13175constructorimpl(new TaskRun(string, string2, taskKind2, iOptInt, (TaskRunState) objM13175constructorimpl3, o.isNull(str4) ? null : Integer.valueOf(o.getInt(str4)), o.isNull(str3) ? null : o.getString(str3), o.optLong("createdAt", System.currentTimeMillis()), o.isNull("startedAt") ? null : Long.valueOf(o.getLong("startedAt")), o.isNull("doneAt") ? null : Long.valueOf(o.getLong("doneAt"))));
                            } catch (Throwable th3) {
                                th = th3;
                                Result.Companion companion6 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str2 = str3;
                            str = str4;
                            Result.Companion companion7 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            taskRun = (TaskRun) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                            if (taskRun != null) {
                                destination$iv$iv.add(taskRun);
                            }
                            str3 = str2;
                            str4 = str;
                            arr2 = arr;
                            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str = str4;
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        str2 = str3;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str = str4;
                    arr = arr2;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    str2 = str3;
                }
            } catch (Throwable th7) {
                th = th7;
                str = str4;
                arr = arr2;
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                str2 = str3;
            }
            taskRun = (TaskRun) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            if (taskRun != null) {
                destination$iv$iv.add(taskRun);
            }
            str3 = str2;
            str4 = str;
            arr2 = arr;
            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: TaskRunQueue.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/mibot/queue/TaskRunQueue$Companion;", "", "<init>", "()V", "KEY", "", "get", "Lcom/openminis/app/mibot/queue/TaskRunQueue;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TaskRunQueue get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("mibot_queue", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new TaskRunQueue(sharedPreferences);
        }
    }
}
