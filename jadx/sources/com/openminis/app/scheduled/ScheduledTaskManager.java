package com.openminis.app.scheduled;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.feed.Feed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ScheduledTaskManager.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fJ\u0006\u0010\u001d\u001a\u00020\u0014J\u001f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u0010!J<\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010#\u001a\u00020 2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000fJ6\u0010'\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010)\u001a\u00020\u00162\b\b\u0002\u0010*\u001a\u00020 J\u0010\u0010+\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\fH\u0002J\u0010\u0010,\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J!\u0010-\u001a\u00020.2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0002\u00100J\b\u00101\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "alarmManager", "Landroid/app/AlarmManager;", "store", "Lcom/openminis/app/scheduled/ScheduledTaskStore;", "list", "", "Lcom/openminis/app/scheduled/ScheduledTask;", "get", "taskId", "", "create", MainScreenWatch.KEY_TASK, "update", "setEnabled", "", "enabled", "", "claimOneShotFire", "delete", "disableAllCreatedBy", "", "sessionId", HelperHandoff.KEY_REASON, "rescheduleAll", "rescheduleNext", "firedSlotMs", "", "(Ljava/lang/String;Ljava/lang/Long;)Z", "claimRunNow", MainScreenWatch.KEY_NOW, "isRunning", "Lkotlin/Function1;", "expectedRunKey", "markFired", "resultPreview", "ok", "firedAt", "registerAlarm", "cancelAlarm", "buildPendingIntent", "Landroid/app/PendingIntent;", "triggerAt", "(Ljava/lang/String;Ljava/lang/Long;)Landroid/app/PendingIntent;", "removeObsoleteNotificationChannel", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTaskManager {
    public static final String ACTION_FIRE = "com.openminis.app.scheduled.FIRE";
    private static final long ALARM_EARLY_SLACK_MS = 5000;
    public static final String EXTRA_TASK_ID = "task_id";
    public static final String EXTRA_TRIGGER_AT = "trigger_at";
    public static final String OBSOLETE_CHANNEL_ID = "minis_scheduled_tasks";
    private static final long RUN_NOW_LATE_WINDOW_MS = 1800000;
    private static final String TAG = "ScheduledTaskManager";
    private final AlarmManager alarmManager;
    private final Context context;
    private final ScheduledTaskStore store;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final AtomicBoolean obsoleteChannelChecked = new AtomicBoolean(false);

    public ScheduledTaskManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Object systemService = this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        this.alarmManager = (AlarmManager) systemService;
        this.store = new ScheduledTaskStore(this.context);
        removeObsoleteNotificationChannel();
    }

    /* JADX INFO: renamed from: store, reason: from getter */
    public final ScheduledTaskStore getStore() {
        return this.store;
    }

    public final List<ScheduledTask> list() {
        return this.store.all();
    }

    public final ScheduledTask get(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.store.get(taskId);
    }

    public final ScheduledTask create(ScheduledTask task) {
        ScheduledTask scheduledTaskCopy;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.getUsesAnchor() && task.getAnchorMs() == null) {
            scheduledTaskCopy = task.copy((872415231 & 1) != 0 ? task.id : null, (872415231 & 2) != 0 ? task.label : null, (872415231 & 4) != 0 ? task.timeOfDayHour : 0, (872415231 & 8) != 0 ? task.timeOfDayMinute : 0, (872415231 & 16) != 0 ? task.repeatMode : null, (872415231 & 32) != 0 ? task.customDays : null, (872415231 & 64) != 0 ? task.prompt : null, (872415231 & 128) != 0 ? task.targetMode : null, (872415231 & 256) != 0 ? task.modelId : null, (872415231 & 512) != 0 ? task.modelBinding : null, (872415231 & 1024) != 0 ? task.thinkingLevel : null, (872415231 & 2048) != 0 ? task.prefillToolCall : null, (872415231 & 4096) != 0 ? task.enabled : false, (872415231 & 8192) != 0 ? task.createdAt : 0L, (872415231 & 16384) != 0 ? task.startDateMs : null, (32768 & 872415231) != 0 ? task.endDateMs : null, (872415231 & 65536) != 0 ? task.lastFiredAt : null, (872415231 & 131072) != 0 ? task.lastResultPreview : null, (872415231 & 262144) != 0 ? task.lastResultSessionId : null, (872415231 & 524288) != 0 ? task.runHistory : null, (872415231 & 1048576) != 0 ? task.fireCount : null, (872415231 & 2097152) != 0 ? task.triggerKind : null, (872415231 & 4194304) != 0 ? task.delaySec : null, (872415231 & 8388608) != 0 ? task.intervalSec : null, (872415231 & 16777216) != 0 ? task.maxFires : null, (872415231 & 33554432) != 0 ? task.onCompletionOf : null, (872415231 & 67108864) != 0 ? task.anchorMs : Long.valueOf(System.currentTimeMillis()), (872415231 & 134217728) != 0 ? task.triggeredCount : null, (872415231 & 268435456) != 0 ? task.creatorSessionId : null, (872415231 & 536870912) != 0 ? task.runNowSlotMs : null);
        } else {
            scheduledTaskCopy = task;
        }
        ScheduledTask armed = scheduledTaskCopy;
        this.store.upsert(armed);
        if (armed.getEnabled()) {
            registerAlarm(armed);
        }
        if (armed.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION) {
            ScheduledCompletionTriggers.INSTANCE.ensureListening(this.context);
        }
        return armed;
    }

    public final ScheduledTask update(ScheduledTask task) {
        ScheduledTask prev;
        Intrinsics.checkNotNullParameter(task, "task");
        cancelAlarm(task.getId());
        ScheduledTask prev2 = this.store.get(task.getId());
        if (prev2 == null || (prev = INSTANCE.mergeBookkeeping$app_githubDebug(task, prev2)) == null) {
            prev = task;
        }
        this.store.upsert(prev);
        if (prev.getEnabled()) {
            registerAlarm(prev);
        }
        return prev;
    }

    public final void setEnabled(String taskId, boolean enabled) {
        ScheduledTask updated;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        ScheduledTask t = this.store.get(taskId);
        if (t == null) {
            return;
        }
        if (enabled && t.getUsesAnchor()) {
            updated = t.copy((872415231 & 1) != 0 ? t.id : null, (872415231 & 2) != 0 ? t.label : null, (872415231 & 4) != 0 ? t.timeOfDayHour : 0, (872415231 & 8) != 0 ? t.timeOfDayMinute : 0, (872415231 & 16) != 0 ? t.repeatMode : null, (872415231 & 32) != 0 ? t.customDays : null, (872415231 & 64) != 0 ? t.prompt : null, (872415231 & 128) != 0 ? t.targetMode : null, (872415231 & 256) != 0 ? t.modelId : null, (872415231 & 512) != 0 ? t.modelBinding : null, (872415231 & 1024) != 0 ? t.thinkingLevel : null, (872415231 & 2048) != 0 ? t.prefillToolCall : null, (872415231 & 4096) != 0 ? t.enabled : true, (872415231 & 8192) != 0 ? t.createdAt : 0L, (872415231 & 16384) != 0 ? t.startDateMs : null, (32768 & 872415231) != 0 ? t.endDateMs : null, (872415231 & 65536) != 0 ? t.lastFiredAt : null, (872415231 & 131072) != 0 ? t.lastResultPreview : null, (872415231 & 262144) != 0 ? t.lastResultSessionId : null, (872415231 & 524288) != 0 ? t.runHistory : null, (872415231 & 1048576) != 0 ? t.fireCount : null, (872415231 & 2097152) != 0 ? t.triggerKind : null, (872415231 & 4194304) != 0 ? t.delaySec : null, (872415231 & 8388608) != 0 ? t.intervalSec : null, (872415231 & 16777216) != 0 ? t.maxFires : null, (872415231 & 33554432) != 0 ? t.onCompletionOf : null, (872415231 & 67108864) != 0 ? t.anchorMs : Long.valueOf(System.currentTimeMillis()), (872415231 & 134217728) != 0 ? t.triggeredCount : 0, (872415231 & 268435456) != 0 ? t.creatorSessionId : null, (872415231 & 536870912) != 0 ? t.runNowSlotMs : null);
        } else if (enabled && t.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION) {
            updated = t.copy((872415231 & 1) != 0 ? t.id : null, (872415231 & 2) != 0 ? t.label : null, (872415231 & 4) != 0 ? t.timeOfDayHour : 0, (872415231 & 8) != 0 ? t.timeOfDayMinute : 0, (872415231 & 16) != 0 ? t.repeatMode : null, (872415231 & 32) != 0 ? t.customDays : null, (872415231 & 64) != 0 ? t.prompt : null, (872415231 & 128) != 0 ? t.targetMode : null, (872415231 & 256) != 0 ? t.modelId : null, (872415231 & 512) != 0 ? t.modelBinding : null, (872415231 & 1024) != 0 ? t.thinkingLevel : null, (872415231 & 2048) != 0 ? t.prefillToolCall : null, (872415231 & 4096) != 0 ? t.enabled : true, (872415231 & 8192) != 0 ? t.createdAt : 0L, (872415231 & 16384) != 0 ? t.startDateMs : null, (32768 & 872415231) != 0 ? t.endDateMs : null, (872415231 & 65536) != 0 ? t.lastFiredAt : null, (872415231 & 131072) != 0 ? t.lastResultPreview : null, (872415231 & 262144) != 0 ? t.lastResultSessionId : null, (872415231 & 524288) != 0 ? t.runHistory : null, (872415231 & 1048576) != 0 ? t.fireCount : null, (872415231 & 2097152) != 0 ? t.triggerKind : null, (872415231 & 4194304) != 0 ? t.delaySec : null, (872415231 & 8388608) != 0 ? t.intervalSec : null, (872415231 & 16777216) != 0 ? t.maxFires : null, (872415231 & 33554432) != 0 ? t.onCompletionOf : null, (872415231 & 67108864) != 0 ? t.anchorMs : null, (872415231 & 134217728) != 0 ? t.triggeredCount : 0, (872415231 & 268435456) != 0 ? t.creatorSessionId : null, (872415231 & 536870912) != 0 ? t.runNowSlotMs : null);
        } else {
            updated = t.copy((872415231 & 1) != 0 ? t.id : null, (872415231 & 2) != 0 ? t.label : null, (872415231 & 4) != 0 ? t.timeOfDayHour : 0, (872415231 & 8) != 0 ? t.timeOfDayMinute : 0, (872415231 & 16) != 0 ? t.repeatMode : null, (872415231 & 32) != 0 ? t.customDays : null, (872415231 & 64) != 0 ? t.prompt : null, (872415231 & 128) != 0 ? t.targetMode : null, (872415231 & 256) != 0 ? t.modelId : null, (872415231 & 512) != 0 ? t.modelBinding : null, (872415231 & 1024) != 0 ? t.thinkingLevel : null, (872415231 & 2048) != 0 ? t.prefillToolCall : null, (872415231 & 4096) != 0 ? t.enabled : enabled, (872415231 & 8192) != 0 ? t.createdAt : 0L, (872415231 & 16384) != 0 ? t.startDateMs : null, (32768 & 872415231) != 0 ? t.endDateMs : null, (872415231 & 65536) != 0 ? t.lastFiredAt : null, (872415231 & 131072) != 0 ? t.lastResultPreview : null, (872415231 & 262144) != 0 ? t.lastResultSessionId : null, (872415231 & 524288) != 0 ? t.runHistory : null, (872415231 & 1048576) != 0 ? t.fireCount : null, (872415231 & 2097152) != 0 ? t.triggerKind : null, (872415231 & 4194304) != 0 ? t.delaySec : null, (872415231 & 8388608) != 0 ? t.intervalSec : null, (872415231 & 16777216) != 0 ? t.maxFires : null, (872415231 & 33554432) != 0 ? t.onCompletionOf : null, (872415231 & 67108864) != 0 ? t.anchorMs : null, (872415231 & 134217728) != 0 ? t.triggeredCount : null, (872415231 & 268435456) != 0 ? t.creatorSessionId : null, (872415231 & 536870912) != 0 ? t.runNowSlotMs : null);
        }
        this.store.upsert(updated);
        if (enabled) {
            registerAlarm(updated);
        } else {
            cancelAlarm(taskId);
        }
    }

    public final boolean claimOneShotFire(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.store.update(taskId, new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskManager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledTaskManager.claimOneShotFire$lambda$1((ScheduledTask) obj);
            }
        }) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledTask claimOneShotFire$lambda$1(ScheduledTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (t.getEnabled()) {
            Integer triggeredCount = t.getTriggeredCount();
            if ((triggeredCount != null ? triggeredCount.intValue() : 0) < 1) {
                return t.copy((872415231 & 1) != 0 ? t.id : null, (872415231 & 2) != 0 ? t.label : null, (872415231 & 4) != 0 ? t.timeOfDayHour : 0, (872415231 & 8) != 0 ? t.timeOfDayMinute : 0, (872415231 & 16) != 0 ? t.repeatMode : null, (872415231 & 32) != 0 ? t.customDays : null, (872415231 & 64) != 0 ? t.prompt : null, (872415231 & 128) != 0 ? t.targetMode : null, (872415231 & 256) != 0 ? t.modelId : null, (872415231 & 512) != 0 ? t.modelBinding : null, (872415231 & 1024) != 0 ? t.thinkingLevel : null, (872415231 & 2048) != 0 ? t.prefillToolCall : null, (872415231 & 4096) != 0 ? t.enabled : false, (872415231 & 8192) != 0 ? t.createdAt : 0L, (872415231 & 16384) != 0 ? t.startDateMs : null, (32768 & 872415231) != 0 ? t.endDateMs : null, (872415231 & 65536) != 0 ? t.lastFiredAt : null, (872415231 & 131072) != 0 ? t.lastResultPreview : null, (872415231 & 262144) != 0 ? t.lastResultSessionId : null, (872415231 & 524288) != 0 ? t.runHistory : null, (872415231 & 1048576) != 0 ? t.fireCount : null, (872415231 & 2097152) != 0 ? t.triggerKind : null, (872415231 & 4194304) != 0 ? t.delaySec : null, (872415231 & 8388608) != 0 ? t.intervalSec : null, (872415231 & 16777216) != 0 ? t.maxFires : null, (872415231 & 33554432) != 0 ? t.onCompletionOf : null, (872415231 & 67108864) != 0 ? t.anchorMs : null, (872415231 & 134217728) != 0 ? t.triggeredCount : 1, (872415231 & 268435456) != 0 ? t.creatorSessionId : null, (872415231 & 536870912) != 0 ? t.runNowSlotMs : null);
            }
        }
        return null;
    }

    public final void delete(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        cancelAlarm(taskId);
        this.store.delete(taskId);
    }

    public final int disableAllCreatedBy(String sessionId, String reason) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        int n = 0;
        for (ScheduledTask t : INSTANCE.createdByEnabled$app_githubDebug(this.store.all(), sessionId)) {
            ScheduledTask off = this.store.update(t.getId(), new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskManager$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduledTaskManager.disableAllCreatedBy$lambda$2((ScheduledTask) obj);
                }
            });
            if (off != null) {
                cancelAlarm(t.getId());
                n++;
            }
        }
        if (n > 0) {
            AppLogger.INSTANCE.info(TAG, "disabled " + n + " scheduled task(s) created by " + StringsKt.take(sessionId, 8) + ": " + reason);
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledTask disableAllCreatedBy$lambda$2(ScheduledTask cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (cur.getEnabled()) {
            return cur.copy((872415231 & 1) != 0 ? cur.id : null, (872415231 & 2) != 0 ? cur.label : null, (872415231 & 4) != 0 ? cur.timeOfDayHour : 0, (872415231 & 8) != 0 ? cur.timeOfDayMinute : 0, (872415231 & 16) != 0 ? cur.repeatMode : null, (872415231 & 32) != 0 ? cur.customDays : null, (872415231 & 64) != 0 ? cur.prompt : null, (872415231 & 128) != 0 ? cur.targetMode : null, (872415231 & 256) != 0 ? cur.modelId : null, (872415231 & 512) != 0 ? cur.modelBinding : null, (872415231 & 1024) != 0 ? cur.thinkingLevel : null, (872415231 & 2048) != 0 ? cur.prefillToolCall : null, (872415231 & 4096) != 0 ? cur.enabled : false, (872415231 & 8192) != 0 ? cur.createdAt : 0L, (872415231 & 16384) != 0 ? cur.startDateMs : null, (32768 & 872415231) != 0 ? cur.endDateMs : null, (872415231 & 65536) != 0 ? cur.lastFiredAt : null, (872415231 & 131072) != 0 ? cur.lastResultPreview : null, (872415231 & 262144) != 0 ? cur.lastResultSessionId : null, (872415231 & 524288) != 0 ? cur.runHistory : null, (872415231 & 1048576) != 0 ? cur.fireCount : null, (872415231 & 2097152) != 0 ? cur.triggerKind : null, (872415231 & 4194304) != 0 ? cur.delaySec : null, (872415231 & 8388608) != 0 ? cur.intervalSec : null, (872415231 & 16777216) != 0 ? cur.maxFires : null, (872415231 & 33554432) != 0 ? cur.onCompletionOf : null, (872415231 & 67108864) != 0 ? cur.anchorMs : null, (872415231 & 134217728) != 0 ? cur.triggeredCount : null, (872415231 & 268435456) != 0 ? cur.creatorSessionId : null, (872415231 & 536870912) != 0 ? cur.runNowSlotMs : null);
        }
        return null;
    }

    public final void rescheduleAll() {
        List<ScheduledTask> listAll = this.store.all();
        if (listAll.isEmpty()) {
            AppLogger.INSTANCE.info(TAG, "rescheduleAll: no tasks");
            return;
        }
        int count = 0;
        List<ScheduledTask> $this$any$iv = listAll;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                ScheduledTask it = (ScheduledTask) element$iv;
                if (it.getEnabled() && it.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            ScheduledCompletionTriggers.INSTANCE.ensureListening(this.context);
        }
        for (ScheduledTask t : listAll) {
            if (t.getEnabled()) {
                registerAlarm(t);
                count++;
            }
        }
        AppLogger.INSTANCE.info(TAG, "rescheduleAll: re-registered " + count + " enabled task(s)");
    }

    public static /* synthetic */ boolean rescheduleNext$default(ScheduledTaskManager scheduledTaskManager, String str, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        return scheduledTaskManager.rescheduleNext(str, l);
    }

    public final boolean rescheduleNext(String taskId, final Long firedSlotMs) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        ScheduledTask t = this.store.get(taskId);
        if (t == null) {
            return false;
        }
        if (!t.isCalendar()) {
            final long now = System.currentTimeMillis();
            final Ref.BooleanRef arm = new Ref.BooleanRef();
            ScheduledTask stored = this.store.update(taskId, new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskManager$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduledTaskManager.rescheduleNext$lambda$4(now, arm, (ScheduledTask) obj);
                }
            });
            if (stored == null) {
                ScheduledTask cur = this.store.get(taskId);
                AppLogger.INSTANCE.info(TAG, "alarm for task=" + taskId + " is not a due fire (enabled=" + (cur != null ? Boolean.valueOf(cur.getEnabled()) : null) + ") — not running");
                if (cur != null && cur.getEnabled()) {
                    registerAlarm(cur);
                }
                return false;
            }
            if (arm.element) {
                registerAlarm(stored);
            }
            return true;
        }
        final long now2 = System.currentTimeMillis();
        ScheduledTask stored2 = this.store.update(taskId, new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskManager$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledTaskManager.rescheduleNext$lambda$6(now2, firedSlotMs, (ScheduledTask) obj);
            }
        });
        if (stored2 == null) {
            ScheduledTask cur2 = this.store.get(taskId);
            AppLogger.INSTANCE.info(TAG, "alarm for task=" + taskId + ": slot already run by Run now (enabled=" + (cur2 != null ? Boolean.valueOf(cur2.getEnabled()) : null) + ") — not running");
            if (cur2 != null && cur2.getEnabled()) {
                registerAlarm(cur2);
            }
            return false;
        }
        if (stored2.getEnabled()) {
            registerAlarm(stored2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledTask rescheduleNext$lambda$4(long $now, Ref.BooleanRef $arm, ScheduledTask cur) {
        Pair<ScheduledTask, Boolean> pairAfterAlarmFire$app_githubDebug;
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (!cur.getEnabled() || !INSTANCE.relativeAlarmDue$app_githubDebug(cur, $now) || (pairAfterAlarmFire$app_githubDebug = INSTANCE.afterAlarmFire$app_githubDebug(cur, $now)) == null) {
            return null;
        }
        ScheduledTask next = pairAfterAlarmFire$app_githubDebug.component1();
        boolean a = pairAfterAlarmFire$app_githubDebug.component2().booleanValue();
        $arm.element = a;
        return next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledTask rescheduleNext$lambda$6(long $now, Long $firedSlotMs, ScheduledTask cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (!cur.getEnabled() || INSTANCE.calendarSlotTakenByRunNow$app_githubDebug(cur, $now)) {
            return null;
        }
        if (cur.getRepeatMode() == ScheduledRepeatMode.ONCE) {
            return cur.copy((872415231 & 1) != 0 ? cur.id : null, (872415231 & 2) != 0 ? cur.label : null, (872415231 & 4) != 0 ? cur.timeOfDayHour : 0, (872415231 & 8) != 0 ? cur.timeOfDayMinute : 0, (872415231 & 16) != 0 ? cur.repeatMode : null, (872415231 & 32) != 0 ? cur.customDays : null, (872415231 & 64) != 0 ? cur.prompt : null, (872415231 & 128) != 0 ? cur.targetMode : null, (872415231 & 256) != 0 ? cur.modelId : null, (872415231 & 512) != 0 ? cur.modelBinding : null, (872415231 & 1024) != 0 ? cur.thinkingLevel : null, (872415231 & 2048) != 0 ? cur.prefillToolCall : null, (872415231 & 4096) != 0 ? cur.enabled : false, (872415231 & 8192) != 0 ? cur.createdAt : 0L, (872415231 & 16384) != 0 ? cur.startDateMs : null, (32768 & 872415231) != 0 ? cur.endDateMs : null, (872415231 & 65536) != 0 ? cur.lastFiredAt : null, (872415231 & 131072) != 0 ? cur.lastResultPreview : null, (872415231 & 262144) != 0 ? cur.lastResultSessionId : null, (872415231 & 524288) != 0 ? cur.runHistory : null, (872415231 & 1048576) != 0 ? cur.fireCount : null, (872415231 & 2097152) != 0 ? cur.triggerKind : null, (872415231 & 4194304) != 0 ? cur.delaySec : null, (872415231 & 8388608) != 0 ? cur.intervalSec : null, (872415231 & 16777216) != 0 ? cur.maxFires : null, (872415231 & 33554432) != 0 ? cur.onCompletionOf : null, (872415231 & 67108864) != 0 ? cur.anchorMs : null, (872415231 & 134217728) != 0 ? cur.triggeredCount : null, (872415231 & 268435456) != 0 ? cur.creatorSessionId : null, (872415231 & 536870912) != 0 ? cur.runNowSlotMs : null);
        }
        if ($firedSlotMs != null) {
            long it = $firedSlotMs.longValue();
            ScheduledTask scheduledTaskCopy = cur.copy((872415231 & 1) != 0 ? cur.id : null, (872415231 & 2) != 0 ? cur.label : null, (872415231 & 4) != 0 ? cur.timeOfDayHour : 0, (872415231 & 8) != 0 ? cur.timeOfDayMinute : 0, (872415231 & 16) != 0 ? cur.repeatMode : null, (872415231 & 32) != 0 ? cur.customDays : null, (872415231 & 64) != 0 ? cur.prompt : null, (872415231 & 128) != 0 ? cur.targetMode : null, (872415231 & 256) != 0 ? cur.modelId : null, (872415231 & 512) != 0 ? cur.modelBinding : null, (872415231 & 1024) != 0 ? cur.thinkingLevel : null, (872415231 & 2048) != 0 ? cur.prefillToolCall : null, (872415231 & 4096) != 0 ? cur.enabled : false, (872415231 & 8192) != 0 ? cur.createdAt : 0L, (872415231 & 16384) != 0 ? cur.startDateMs : null, (32768 & 872415231) != 0 ? cur.endDateMs : null, (872415231 & 65536) != 0 ? cur.lastFiredAt : null, (872415231 & 131072) != 0 ? cur.lastResultPreview : null, (872415231 & 262144) != 0 ? cur.lastResultSessionId : null, (872415231 & 524288) != 0 ? cur.runHistory : null, (872415231 & 1048576) != 0 ? cur.fireCount : null, (872415231 & 2097152) != 0 ? cur.triggerKind : null, (872415231 & 4194304) != 0 ? cur.delaySec : null, (872415231 & 8388608) != 0 ? cur.intervalSec : null, (872415231 & 16777216) != 0 ? cur.maxFires : null, (872415231 & 33554432) != 0 ? cur.onCompletionOf : null, (872415231 & 67108864) != 0 ? cur.anchorMs : null, (872415231 & 134217728) != 0 ? cur.triggeredCount : null, (872415231 & 268435456) != 0 ? cur.creatorSessionId : null, (872415231 & 536870912) != 0 ? cur.runNowSlotMs : Long.valueOf(it));
            if (scheduledTaskCopy != null) {
                return scheduledTaskCopy;
            }
        }
        return cur;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean claimRunNow$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public final ScheduledTask claimRunNow(String taskId, final long now, final Function1<? super String, Boolean> isRunning, final String expectedRunKey) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(isRunning, "isRunning");
        ScheduledTask stored = this.store.update(taskId, new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledTaskManager.claimRunNow$lambda$8(isRunning, expectedRunKey, now, (ScheduledTask) obj);
            }
        });
        if (stored == null) {
            return null;
        }
        if (!stored.getEnabled() || stored.nextTriggerMs(now) == null) {
            cancelAlarm(taskId);
        } else {
            registerAlarm(stored);
        }
        AppLogger.INSTANCE.info(TAG, "run now task=" + taskId + " kind=" + stored.getTriggerKind() + " count=" + stored.getTriggeredCount() + " slot=" + stored.getRunNowSlotMs() + " enabled=" + stored.getEnabled() + " next=" + stored.nextTriggerMs(now));
        return stored;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledTask claimRunNow$lambda$8(Function1 $isRunning, String $expectedRunKey, long $now, ScheduledTask cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (((Boolean) $isRunning.invoke(cur.getId())).booleanValue()) {
            return null;
        }
        if ($expectedRunKey == null || Intrinsics.areEqual(INSTANCE.pendingRunKey$app_githubDebug(cur, $now), $expectedRunKey)) {
            return INSTANCE.runNowTransition$app_githubDebug(cur, $now);
        }
        return null;
    }

    public static /* synthetic */ void markFired$default(ScheduledTaskManager scheduledTaskManager, String str, String str2, String str3, boolean z, long j, int i, Object obj) {
        boolean z2;
        long jCurrentTimeMillis;
        if ((i & 8) == 0) {
            z2 = z;
        } else {
            z2 = true;
        }
        if ((i & 16) == 0) {
            jCurrentTimeMillis = j;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        scheduledTaskManager.markFired(str, str2, str3, z2, jCurrentTimeMillis);
    }

    public final void markFired(String taskId, final String sessionId, final String resultPreview, boolean ok, final long firedAt) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        final ScheduledRun run = new ScheduledRun(firedAt, sessionId, resultPreview, ok);
        ScheduledTask updated = this.store.update(taskId, new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledTaskManager.markFired$lambda$9(firedAt, resultPreview, sessionId, run, (ScheduledTask) obj);
            }
        });
        if (updated != null) {
            Feed.INSTANCE.m9857taskFinishedyxL6bBk(this.context, updated.getLabel(), resultPreview, ok, sessionId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledTask markFired$lambda$9(long $now, String $resultPreview, String $sessionId, ScheduledRun $run, ScheduledTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        return t.copy((872415231 & 1) != 0 ? t.id : null, (872415231 & 2) != 0 ? t.label : null, (872415231 & 4) != 0 ? t.timeOfDayHour : 0, (872415231 & 8) != 0 ? t.timeOfDayMinute : 0, (872415231 & 16) != 0 ? t.repeatMode : null, (872415231 & 32) != 0 ? t.customDays : null, (872415231 & 64) != 0 ? t.prompt : null, (872415231 & 128) != 0 ? t.targetMode : null, (872415231 & 256) != 0 ? t.modelId : null, (872415231 & 512) != 0 ? t.modelBinding : null, (872415231 & 1024) != 0 ? t.thinkingLevel : null, (872415231 & 2048) != 0 ? t.prefillToolCall : null, (872415231 & 4096) != 0 ? t.enabled : false, (872415231 & 8192) != 0 ? t.createdAt : 0L, (872415231 & 16384) != 0 ? t.startDateMs : null, (32768 & 872415231) != 0 ? t.endDateMs : null, (872415231 & 65536) != 0 ? t.lastFiredAt : Long.valueOf($now), (872415231 & 131072) != 0 ? t.lastResultPreview : $resultPreview, (872415231 & 262144) != 0 ? t.lastResultSessionId : $sessionId, (872415231 & 524288) != 0 ? t.runHistory : CollectionsKt.take(CollectionsKt.plus((Collection) CollectionsKt.listOf($run), (Iterable) t.getRunHistory()), 50), (872415231 & 1048576) != 0 ? t.fireCount : Integer.valueOf(t.getFiresSoFar() + 1), (872415231 & 2097152) != 0 ? t.triggerKind : null, (872415231 & 4194304) != 0 ? t.delaySec : null, (872415231 & 8388608) != 0 ? t.intervalSec : null, (872415231 & 16777216) != 0 ? t.maxFires : null, (872415231 & 33554432) != 0 ? t.onCompletionOf : null, (872415231 & 67108864) != 0 ? t.anchorMs : null, (872415231 & 134217728) != 0 ? t.triggeredCount : null, (872415231 & 268435456) != 0 ? t.creatorSessionId : null, (872415231 & 536870912) != 0 ? t.runNowSlotMs : null);
    }

    private final void registerAlarm(ScheduledTask task) {
        Long lNextTriggerMs$default = ScheduledTask.nextTriggerMs$default(task, 0L, 1, null);
        if (lNextTriggerMs$default == null) {
            AppLogger.INSTANCE.warning(TAG, "task " + task.getId() + " has no next trigger — skipping register");
            return;
        }
        long triggerAt = lNextTriggerMs$default.longValue();
        PendingIntent pi = buildPendingIntent(task.getId(), Long.valueOf(triggerAt));
        try {
            this.alarmManager.setExactAndAllowWhileIdle(0, triggerAt, pi);
            AppLogger.INSTANCE.info(TAG, "registered task=" + task.getId() + " label=\"" + task.getLabel() + "\" triggerAt=" + triggerAt);
        } catch (SecurityException e) {
            AppLogger.INSTANCE.warning(TAG, "exact-alarm denied for task=" + task.getId() + " (" + e.getMessage() + "); falling back to inexact");
            try {
                this.alarmManager.setAndAllowWhileIdle(0, triggerAt, pi);
            } catch (Throwable t2) {
                AppLogger.INSTANCE.error(TAG, "inexact fallback failed for task=" + task.getId() + ": " + t2.getMessage());
            }
        }
    }

    private final void cancelAlarm(String taskId) {
        PendingIntent pi = buildPendingIntent$default(this, taskId, null, 2, null);
        this.alarmManager.cancel(pi);
        pi.cancel();
    }

    static /* synthetic */ PendingIntent buildPendingIntent$default(ScheduledTaskManager scheduledTaskManager, String str, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        return scheduledTaskManager.buildPendingIntent(str, l);
    }

    private final PendingIntent buildPendingIntent(String taskId, Long triggerAt) {
        Intent intent = new Intent(this.context, (Class<?>) ScheduledTaskAlarmReceiver.class);
        intent.setAction(ACTION_FIRE);
        intent.putExtra(EXTRA_TASK_ID, taskId);
        if (triggerAt != null) {
            intent.putExtra(EXTRA_TRIGGER_AT, triggerAt.longValue());
        }
        int requestCode = taskId.hashCode() & Integer.MAX_VALUE;
        PendingIntent broadcast = PendingIntent.getBroadcast(this.context, requestCode, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    private final void removeObsoleteNotificationChannel() {
        if (obsoleteChannelChecked.compareAndSet(false, true)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ScheduledTaskManager $this$removeObsoleteNotificationChannel_u24lambda_u2412 = this;
                Object systemService = $this$removeObsoleteNotificationChannel_u24lambda_u2412.context.getSystemService("notification");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationManager nm = (NotificationManager) systemService;
                if (nm.getNotificationChannel(OBSOLETE_CHANNEL_ID) != null) {
                    nm.deleteNotificationChannel(OBSOLETE_CHANNEL_ID);
                    AppLogger.INSTANCE.info(TAG, "deleted obsolete notification channel minis_scheduled_tasks");
                }
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: compiled from: ScheduledTaskManager.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\rJ+\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0012J\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0014J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0017J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00192\u0006\u0010\u001b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001cJ\u001d\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0000¢\u0006\u0002\b R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskManager$Companion;", "", "<init>", "()V", "TAG", "", "ALARM_EARLY_SLACK_MS", "", "relativeAlarmDue", "", "t", "Lcom/openminis/app/scheduled/ScheduledTask;", MainScreenWatch.KEY_NOW, "relativeAlarmDue$app_githubDebug", "afterAlarmFire", "Lkotlin/Pair;", "afterAlarmFire$app_githubDebug", "calendarSlotTakenByRunNow", "calendarSlotTakenByRunNow$app_githubDebug", "pendingRunKey", "pendingRunKey$app_githubDebug", "RUN_NOW_LATE_WINDOW_MS", "runNowTransition", "runNowTransition$app_githubDebug", "createdByEnabled", "", "tasks", "sessionId", "createdByEnabled$app_githubDebug", "mergeBookkeeping", "incoming", "prev", "mergeBookkeeping$app_githubDebug", "ACTION_FIRE", "EXTRA_TASK_ID", "EXTRA_TRIGGER_AT", "OBSOLETE_CHANNEL_ID", "obsoleteChannelChecked", "Ljava/util/concurrent/atomic/AtomicBoolean;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ScheduledTaskManager.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ScheduledTriggerKind.values().length];
                try {
                    iArr[ScheduledTriggerKind.AFTER.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ScheduledTriggerKind.INTERVAL.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ScheduledTriggerKind.ON_COMPLETION.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ScheduledTriggerKind.CALENDAR.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0056  */
        /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
        public final boolean relativeAlarmDue$app_githubDebug(ScheduledTask t, long now) {
            Intrinsics.checkNotNullParameter(t, "t");
            Long anchorMs = t.getAnchorMs();
            long anchor = anchorMs != null ? anchorMs.longValue() : t.getCreatedAt();
            switch (WhenMappings.$EnumSwitchMapping$0[t.getTriggerKind().ordinal()]) {
                case 1:
                    Integer triggeredCount = t.getTriggeredCount();
                    if ((triggeredCount != null ? triggeredCount.intValue() : 0) < 1) {
                        Long delaySec = t.getDelaySec();
                        if (((delaySec != null ? delaySec.longValue() : 0L) * ((long) 1000)) + anchor <= 5000 + now) {
                            return true;
                        }
                    }
                    return false;
                case 2:
                    Long intervalSec = t.getIntervalSec();
                    if (intervalSec == null) {
                        return false;
                    }
                    long iv = intervalSec.longValue();
                    if (t.getMaxFires() != null) {
                        Integer triggeredCount2 = t.getTriggeredCount();
                        if ((triggeredCount2 != null ? triggeredCount2.intValue() : 0) < t.getMaxFires().intValue()) {
                            if ((((long) 1000) * iv) + anchor <= 5000 + now) {
                                return true;
                            }
                        }
                    } else if ((((long) 1000) * iv) + anchor <= 5000 + now) {
                        return true;
                    }
                    return false;
                case 3:
                case 4:
                    return true;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final Pair<ScheduledTask, Boolean> afterAlarmFire$app_githubDebug(ScheduledTask t, long now) {
            Intrinsics.checkNotNullParameter(t, "t");
            switch (WhenMappings.$EnumSwitchMapping$0[t.getTriggerKind().ordinal()]) {
                case 1:
                    return TuplesKt.to(t.copy((872415231 & 1) != 0 ? t.id : null, (872415231 & 2) != 0 ? t.label : null, (872415231 & 4) != 0 ? t.timeOfDayHour : 0, (872415231 & 8) != 0 ? t.timeOfDayMinute : 0, (872415231 & 16) != 0 ? t.repeatMode : null, (872415231 & 32) != 0 ? t.customDays : null, (872415231 & 64) != 0 ? t.prompt : null, (872415231 & 128) != 0 ? t.targetMode : null, (872415231 & 256) != 0 ? t.modelId : null, (872415231 & 512) != 0 ? t.modelBinding : null, (872415231 & 1024) != 0 ? t.thinkingLevel : null, (872415231 & 2048) != 0 ? t.prefillToolCall : null, (872415231 & 4096) != 0 ? t.enabled : false, (872415231 & 8192) != 0 ? t.createdAt : 0L, (872415231 & 16384) != 0 ? t.startDateMs : null, (32768 & 872415231) != 0 ? t.endDateMs : null, (872415231 & 65536) != 0 ? t.lastFiredAt : null, (872415231 & 131072) != 0 ? t.lastResultPreview : null, (872415231 & 262144) != 0 ? t.lastResultSessionId : null, (872415231 & 524288) != 0 ? t.runHistory : null, (872415231 & 1048576) != 0 ? t.fireCount : null, (872415231 & 2097152) != 0 ? t.triggerKind : null, (872415231 & 4194304) != 0 ? t.delaySec : null, (872415231 & 8388608) != 0 ? t.intervalSec : null, (872415231 & 16777216) != 0 ? t.maxFires : null, (872415231 & 33554432) != 0 ? t.onCompletionOf : null, (872415231 & 67108864) != 0 ? t.anchorMs : null, (872415231 & 134217728) != 0 ? t.triggeredCount : 1, (872415231 & 268435456) != 0 ? t.creatorSessionId : null, (872415231 & 536870912) != 0 ? t.runNowSlotMs : null), false);
                case 2:
                    Integer triggeredCount = t.getTriggeredCount();
                    int n = (triggeredCount != null ? triggeredCount.intValue() : 0) + 1;
                    ScheduledTask next = t.copy((872415231 & 1) != 0 ? t.id : null, (872415231 & 2) != 0 ? t.label : null, (872415231 & 4) != 0 ? t.timeOfDayHour : 0, (872415231 & 8) != 0 ? t.timeOfDayMinute : 0, (872415231 & 16) != 0 ? t.repeatMode : null, (872415231 & 32) != 0 ? t.customDays : null, (872415231 & 64) != 0 ? t.prompt : null, (872415231 & 128) != 0 ? t.targetMode : null, (872415231 & 256) != 0 ? t.modelId : null, (872415231 & 512) != 0 ? t.modelBinding : null, (872415231 & 1024) != 0 ? t.thinkingLevel : null, (872415231 & 2048) != 0 ? t.prefillToolCall : null, (872415231 & 4096) != 0 ? t.enabled : false, (872415231 & 8192) != 0 ? t.createdAt : 0L, (872415231 & 16384) != 0 ? t.startDateMs : null, (32768 & 872415231) != 0 ? t.endDateMs : null, (872415231 & 65536) != 0 ? t.lastFiredAt : null, (872415231 & 131072) != 0 ? t.lastResultPreview : null, (872415231 & 262144) != 0 ? t.lastResultSessionId : null, (872415231 & 524288) != 0 ? t.runHistory : null, (872415231 & 1048576) != 0 ? t.fireCount : null, (872415231 & 2097152) != 0 ? t.triggerKind : null, (872415231 & 4194304) != 0 ? t.delaySec : null, (872415231 & 8388608) != 0 ? t.intervalSec : null, (872415231 & 16777216) != 0 ? t.maxFires : null, (872415231 & 33554432) != 0 ? t.onCompletionOf : null, (872415231 & 67108864) != 0 ? t.anchorMs : Long.valueOf(now), (872415231 & 134217728) != 0 ? t.triggeredCount : Integer.valueOf(n), (872415231 & 268435456) != 0 ? t.creatorSessionId : null, (872415231 & 536870912) != 0 ? t.runNowSlotMs : null);
                    if (t.getMaxFires() == null || n < t.getMaxFires().intValue()) {
                        return TuplesKt.to(next, true);
                    }
                    return TuplesKt.to(next.copy((872415231 & 1) != 0 ? next.id : null, (872415231 & 2) != 0 ? next.label : null, (872415231 & 4) != 0 ? next.timeOfDayHour : 0, (872415231 & 8) != 0 ? next.timeOfDayMinute : 0, (872415231 & 16) != 0 ? next.repeatMode : null, (872415231 & 32) != 0 ? next.customDays : null, (872415231 & 64) != 0 ? next.prompt : null, (872415231 & 128) != 0 ? next.targetMode : null, (872415231 & 256) != 0 ? next.modelId : null, (872415231 & 512) != 0 ? next.modelBinding : null, (872415231 & 1024) != 0 ? next.thinkingLevel : null, (872415231 & 2048) != 0 ? next.prefillToolCall : null, (872415231 & 4096) != 0 ? next.enabled : false, (872415231 & 8192) != 0 ? next.createdAt : 0L, (872415231 & 16384) != 0 ? next.startDateMs : null, (32768 & 872415231) != 0 ? next.endDateMs : null, (872415231 & 65536) != 0 ? next.lastFiredAt : null, (872415231 & 131072) != 0 ? next.lastResultPreview : null, (872415231 & 262144) != 0 ? next.lastResultSessionId : null, (872415231 & 524288) != 0 ? next.runHistory : null, (872415231 & 1048576) != 0 ? next.fireCount : null, (872415231 & 2097152) != 0 ? next.triggerKind : null, (872415231 & 4194304) != 0 ? next.delaySec : null, (872415231 & 8388608) != 0 ? next.intervalSec : null, (872415231 & 16777216) != 0 ? next.maxFires : null, (872415231 & 33554432) != 0 ? next.onCompletionOf : null, (872415231 & 67108864) != 0 ? next.anchorMs : null, (872415231 & 134217728) != 0 ? next.triggeredCount : null, (872415231 & 268435456) != 0 ? next.creatorSessionId : null, (872415231 & 536870912) != 0 ? next.runNowSlotMs : null), false);
                case 3:
                case 4:
                    return null;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final boolean calendarSlotTakenByRunNow$app_githubDebug(ScheduledTask t, long now) {
            Intrinsics.checkNotNullParameter(t, "t");
            Long runNowSlotMs = t.getRunNowSlotMs();
            if (runNowSlotMs == null) {
                return false;
            }
            long slot = runNowSlotMs.longValue();
            return now >= slot - 5000 && now <= 1800000 + slot;
        }

        public final String pendingRunKey$app_githubDebug(ScheduledTask t, long now) {
            Intrinsics.checkNotNullParameter(t, "t");
            if (!t.getEnabled()) {
                return null;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[t.getTriggerKind().ordinal()]) {
                case 1:
                case 2:
                    if (t.nextTriggerMs(now) == null) {
                        return null;
                    }
                    Integer triggeredCount = t.getTriggeredCount();
                    return "run:" + (triggeredCount != null ? triggeredCount.intValue() : 0);
                case 3:
                    return null;
                case 4:
                    Long lNextTriggerMs = t.nextTriggerMs(now);
                    if (lNextTriggerMs == null) {
                        return null;
                    }
                    long it = lNextTriggerMs.longValue();
                    return "slot:" + it;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final ScheduledTask runNowTransition$app_githubDebug(ScheduledTask t, long now) {
            Pair<ScheduledTask, Boolean> pairAfterAlarmFire$app_githubDebug;
            Intrinsics.checkNotNullParameter(t, "t");
            if (!t.getEnabled()) {
                return null;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[t.getTriggerKind().ordinal()]) {
                case 1:
                case 2:
                    if (t.nextTriggerMs(now) == null || (pairAfterAlarmFire$app_githubDebug = afterAlarmFire$app_githubDebug(t, now)) == null) {
                        return null;
                    }
                    return pairAfterAlarmFire$app_githubDebug.getFirst();
                case 3:
                    return null;
                case 4:
                    Long lNextTriggerMs = t.nextTriggerMs(now);
                    if (lNextTriggerMs == null) {
                        return null;
                    }
                    long slot = lNextTriggerMs.longValue();
                    return t.copy((872415231 & 1) != 0 ? t.id : null, (872415231 & 2) != 0 ? t.label : null, (872415231 & 4) != 0 ? t.timeOfDayHour : 0, (872415231 & 8) != 0 ? t.timeOfDayMinute : 0, (872415231 & 16) != 0 ? t.repeatMode : null, (872415231 & 32) != 0 ? t.customDays : null, (872415231 & 64) != 0 ? t.prompt : null, (872415231 & 128) != 0 ? t.targetMode : null, (872415231 & 256) != 0 ? t.modelId : null, (872415231 & 512) != 0 ? t.modelBinding : null, (872415231 & 1024) != 0 ? t.thinkingLevel : null, (872415231 & 2048) != 0 ? t.prefillToolCall : null, (872415231 & 4096) != 0 ? t.enabled : t.getRepeatMode() != ScheduledRepeatMode.ONCE, (872415231 & 8192) != 0 ? t.createdAt : 0L, (872415231 & 16384) != 0 ? t.startDateMs : null, (32768 & 872415231) != 0 ? t.endDateMs : null, (872415231 & 65536) != 0 ? t.lastFiredAt : null, (872415231 & 131072) != 0 ? t.lastResultPreview : null, (872415231 & 262144) != 0 ? t.lastResultSessionId : null, (872415231 & 524288) != 0 ? t.runHistory : null, (872415231 & 1048576) != 0 ? t.fireCount : null, (872415231 & 2097152) != 0 ? t.triggerKind : null, (872415231 & 4194304) != 0 ? t.delaySec : null, (872415231 & 8388608) != 0 ? t.intervalSec : null, (872415231 & 16777216) != 0 ? t.maxFires : null, (872415231 & 33554432) != 0 ? t.onCompletionOf : null, (872415231 & 67108864) != 0 ? t.anchorMs : null, (872415231 & 134217728) != 0 ? t.triggeredCount : null, (872415231 & 268435456) != 0 ? t.creatorSessionId : null, (872415231 & 536870912) != 0 ? t.runNowSlotMs : Long.valueOf(slot));
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final List<ScheduledTask> createdByEnabled$app_githubDebug(List<ScheduledTask> tasks, String sessionId) {
            Intrinsics.checkNotNullParameter(tasks, "tasks");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            List<ScheduledTask> $this$filter$iv = tasks;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ScheduledTask it = (ScheduledTask) element$iv$iv;
                if (it.getEnabled() && Intrinsics.areEqual(it.getCreatorSessionId(), sessionId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv;
        }

        public final ScheduledTask mergeBookkeeping$app_githubDebug(ScheduledTask incoming, ScheduledTask prev) {
            Intrinsics.checkNotNullParameter(incoming, "incoming");
            Intrinsics.checkNotNullParameter(prev, "prev");
            List<ScheduledRun> runHistory = incoming.getRunHistory();
            if (runHistory.isEmpty()) {
                runHistory = prev.getRunHistory();
            }
            List<ScheduledRun> list = runHistory;
            Integer fireCount = incoming.getFireCount();
            if (fireCount == null) {
                fireCount = prev.getFireCount();
            }
            Integer num = fireCount;
            Long anchorMs = incoming.getAnchorMs();
            if (anchorMs == null) {
                anchorMs = prev.getAnchorMs();
            }
            Long l = anchorMs;
            Integer triggeredCount = incoming.getTriggeredCount();
            if (triggeredCount == null) {
                triggeredCount = prev.getTriggeredCount();
            }
            Integer num2 = triggeredCount;
            String creatorSessionId = incoming.getCreatorSessionId();
            if (creatorSessionId == null) {
                creatorSessionId = prev.getCreatorSessionId();
            }
            return incoming.copy((872415231 & 1) != 0 ? incoming.id : null, (872415231 & 2) != 0 ? incoming.label : null, (872415231 & 4) != 0 ? incoming.timeOfDayHour : 0, (872415231 & 8) != 0 ? incoming.timeOfDayMinute : 0, (872415231 & 16) != 0 ? incoming.repeatMode : null, (872415231 & 32) != 0 ? incoming.customDays : null, (872415231 & 64) != 0 ? incoming.prompt : null, (872415231 & 128) != 0 ? incoming.targetMode : null, (872415231 & 256) != 0 ? incoming.modelId : null, (872415231 & 512) != 0 ? incoming.modelBinding : null, (872415231 & 1024) != 0 ? incoming.thinkingLevel : null, (872415231 & 2048) != 0 ? incoming.prefillToolCall : null, (872415231 & 4096) != 0 ? incoming.enabled : false, (872415231 & 8192) != 0 ? incoming.createdAt : 0L, (872415231 & 16384) != 0 ? incoming.startDateMs : null, (32768 & 872415231) != 0 ? incoming.endDateMs : null, (872415231 & 65536) != 0 ? incoming.lastFiredAt : null, (872415231 & 131072) != 0 ? incoming.lastResultPreview : null, (872415231 & 262144) != 0 ? incoming.lastResultSessionId : null, (872415231 & 524288) != 0 ? incoming.runHistory : list, (872415231 & 1048576) != 0 ? incoming.fireCount : num, (872415231 & 2097152) != 0 ? incoming.triggerKind : null, (872415231 & 4194304) != 0 ? incoming.delaySec : null, (872415231 & 8388608) != 0 ? incoming.intervalSec : null, (872415231 & 16777216) != 0 ? incoming.maxFires : null, (872415231 & 33554432) != 0 ? incoming.onCompletionOf : null, (872415231 & 67108864) != 0 ? incoming.anchorMs : l, (872415231 & 134217728) != 0 ? incoming.triggeredCount : num2, (872415231 & 268435456) != 0 ? incoming.creatorSessionId : creatorSessionId, (872415231 & 536870912) != 0 ? incoming.runNowSlotMs : null);
        }
    }
}
