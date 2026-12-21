package com.openminis.app.scheduled;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: ScheduledTaskAlarmReceiver.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTaskAlarmReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    private static final long HANDOFF_TIMEOUT_MS = 8000;
    private static final String TAG = "ScheduledTaskRecv";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String taskId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), ScheduledTaskManager.ACTION_FIRE) && (taskId = intent.getStringExtra(ScheduledTaskManager.EXTRA_TASK_ID)) != null) {
            AppLogger.INSTANCE.info(TAG, "fire received: task=" + taskId);
            BroadcastReceiver.PendingResult pending = goAsync();
            Context appContext = context.getApplicationContext();
            CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
            long startedAt = SystemClock.elapsedRealtime();
            BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(taskId, pending, startedAt, appContext, intent, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledTaskAlarmReceiver$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskAlarmReceiver.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledTaskAlarmReceiver$onReceive$1", f = "ScheduledTaskAlarmReceiver.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ BroadcastReceiver.PendingResult $pending;
        final /* synthetic */ long $startedAt;
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, BroadcastReceiver.PendingResult pendingResult, long j, Context context, Intent intent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$taskId = str;
            this.$pending = pendingResult;
            this.$startedAt = j;
            this.$appContext = context;
            this.$intent = intent;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$taskId, this.$pending, this.$startedAt, this.$appContext, this.$intent, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            AppLogger appLogger;
            String str;
            long jElapsedRealtime;
            StringBuilder sb;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ScheduledSessionHold.INSTANCE.beginRun(this.$taskId);
                        this.label = 1;
                        if (TimeoutKt.withTimeout(ScheduledTaskAlarmReceiver.HANDOFF_TIMEOUT_MS, new C00051(this.$appContext, this.$taskId, this.$intent, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ScheduledSessionHold.INSTANCE.endRun(this.$taskId);
                this.$pending.finish();
                appLogger = AppLogger.INSTANCE;
                str = this.$taskId;
                jElapsedRealtime = SystemClock.elapsedRealtime() - this.$startedAt;
                sb = new StringBuilder();
            } catch (Throwable t) {
                try {
                    AppLogger.INSTANCE.error(ScheduledTaskAlarmReceiver.TAG, "task " + this.$taskId + " fire failed: " + t.getMessage());
                    ScheduledSessionHold.INSTANCE.endRun(this.$taskId);
                    this.$pending.finish();
                    appLogger = AppLogger.INSTANCE;
                    str = this.$taskId;
                    jElapsedRealtime = SystemClock.elapsedRealtime() - this.$startedAt;
                    sb = new StringBuilder();
                } catch (Throwable th) {
                    ScheduledSessionHold.INSTANCE.endRun(this.$taskId);
                    this.$pending.finish();
                    AppLogger.INSTANCE.info(ScheduledTaskAlarmReceiver.TAG, "task " + this.$taskId + " handoff done in " + (SystemClock.elapsedRealtime() - this.$startedAt) + "ms");
                    throw th;
                }
            }
            appLogger.info(ScheduledTaskAlarmReceiver.TAG, sb.append("task ").append(str).append(" handoff done in ").append(jElapsedRealtime).append("ms").toString());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledTaskAlarmReceiver$onReceive$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScheduledTaskAlarmReceiver.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledTaskAlarmReceiver$onReceive$1$1", f = "ScheduledTaskAlarmReceiver.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
        static final class C00051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $appContext;
            final /* synthetic */ Intent $intent;
            final /* synthetic */ String $taskId;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00051(Context context, String str, Intent intent, Continuation<? super C00051> continuation) {
                super(2, continuation);
                this.$appContext = context;
                this.$taskId = str;
                this.$intent = intent;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> c00051 = new C00051(this.$appContext, this.$taskId, this.$intent, continuation);
                c00051.L$0 = obj;
                return c00051;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Context context = this.$appContext;
                        Intrinsics.checkNotNull(context);
                        ScheduledTaskManager manager = new ScheduledTaskManager(context);
                        ScheduledTask task = manager.get(this.$taskId);
                        if (task == null) {
                            AppLogger.INSTANCE.warning(ScheduledTaskAlarmReceiver.TAG, "task " + this.$taskId + " not found in store — skipping");
                            return Unit.INSTANCE;
                        }
                        if (!task.getEnabled()) {
                            AppLogger.INSTANCE.info(ScheduledTaskAlarmReceiver.TAG, "task " + this.$taskId + " disabled — skipping fire");
                            return Unit.INSTANCE;
                        }
                        Long slot = Boxing.boxLong(this.$intent.getLongExtra(ScheduledTaskManager.EXTRA_TRIGGER_AT, -1L));
                        long it = slot.longValue();
                        if (!(it > 0)) {
                            slot = null;
                        }
                        if (!manager.rescheduleNext(this.$taskId, slot)) {
                            return Unit.INSTANCE;
                        }
                        ScheduledTask scheduledTask = manager.get(this.$taskId);
                        ScheduledTask current = scheduledTask == null ? task : scheduledTask;
                        ScheduledAgentRunner scheduledAgentRunner = ScheduledAgentRunner.INSTANCE;
                        Context context2 = this.$appContext;
                        Intrinsics.checkNotNull(context2);
                        this.label = 1;
                        if (scheduledAgentRunner.run(context2, current, false, true, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }
    }
}
