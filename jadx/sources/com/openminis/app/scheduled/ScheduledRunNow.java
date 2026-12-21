package com.openminis.app.scheduled;

import android.content.Context;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.remote.RemoteStatus;
import com.openminis.app.logging.AppLogger;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: ScheduledRunNow.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J-\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0002J6\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledRunNow;", "", "<init>", "()V", "TAG", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "inFlight", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "isStarting", "", "taskId", "canOffer", "countdown", "nextFireAt", "", "running", RemoteStatus.STARTING, "(ZLjava/lang/Long;ZZ)Z", "isRunning", RootControl.KEY_START, "context", "Landroid/content/Context;", "manager", "Lcom/openminis/app/scheduled/ScheduledTaskManager;", "expectedRunKey", MainScreenWatch.KEY_NOW, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledRunNow {
    private static final String TAG = "SchedRunNow";
    public static final ScheduledRunNow INSTANCE = new ScheduledRunNow();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private static final HashSet<String> inFlight = new HashSet<>();
    public static final int $stable = 8;

    private ScheduledRunNow() {
    }

    public final boolean isStarting(String taskId) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        synchronized (inFlight) {
            zContains = inFlight.contains(taskId);
        }
        return zContains;
    }

    public final boolean canOffer(boolean countdown, Long nextFireAt, boolean running, boolean starting) {
        return (!countdown || nextFireAt == null || running || starting) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRunning(String taskId) {
        return ScheduledSessionHold.INSTANCE.getRunningTaskIds().getValue().keySet().contains(taskId);
    }

    public static /* synthetic */ boolean start$default(ScheduledRunNow scheduledRunNow, Context context, String str, ScheduledTaskManager scheduledTaskManager, String str2, long j, int i, Object obj) {
        ScheduledTaskManager scheduledTaskManager2;
        if ((i & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            scheduledTaskManager2 = new ScheduledTaskManager(applicationContext);
        } else {
            scheduledTaskManager2 = scheduledTaskManager;
        }
        return scheduledRunNow.start(context, str, scheduledTaskManager2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? System.currentTimeMillis() : j);
    }

    public final boolean start(Context context, String taskId, ScheduledTaskManager manager, String expectedRunKey, long now) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(manager, "manager");
        synchronized (inFlight) {
            try {
                if (INSTANCE.isRunning(taskId) || !inFlight.add(taskId)) {
                    try {
                        AppLogger.INSTANCE.info(TAG, "task=" + taskId + " not started: already running or starting");
                        return false;
                    } catch (Throwable th) {
                        th = th;
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    ScheduledTask claimed = manager.claimRunNow(taskId, now, new ScheduledRunNow$start$claimed$1(this), expectedRunKey);
                    if (claimed == null) {
                        synchronized (inFlight) {
                            inFlight.remove(taskId);
                        }
                        AppLogger.INSTANCE.info(TAG, "task=" + taskId + " not started: no pending run to take");
                        return false;
                    }
                    ScheduledSessionHold.INSTANCE.beginRun(taskId);
                    synchronized (inFlight) {
                        inFlight.remove(taskId);
                    }
                    Context app = context.getApplicationContext();
                    BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass4(app, claimed, taskId, null), 3, null);
                    AppLogger.INSTANCE.info(TAG, "task=" + taskId + " started now");
                    return true;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledRunNow$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledRunNow.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledRunNow$start$4", f = "ScheduledRunNow.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ ScheduledTask $claimed;
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Context context, ScheduledTask scheduledTask, String str, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$app = context;
            this.$claimed = scheduledTask;
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$app, this.$claimed, this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ScheduledAgentRunner scheduledAgentRunner = ScheduledAgentRunner.INSTANCE;
                        Context context = this.$app;
                        Intrinsics.checkNotNull(context);
                        this.label = 1;
                        if (scheduledAgentRunner.run(context, this.$claimed, false, true, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable t) {
                try {
                    AppLogger.INSTANCE.error(ScheduledRunNow.TAG, "task=" + this.$taskId + " run now failed: " + t.getMessage());
                } finally {
                    ScheduledSessionHold.INSTANCE.endRun(this.$taskId);
                }
            }
            return Unit.INSTANCE;
        }
    }
}
