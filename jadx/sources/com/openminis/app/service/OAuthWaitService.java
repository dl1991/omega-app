package com.openminis.app.service;

import android.R;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.ServiceCompat;
import androidx.core.content.ContextCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.shell.HelperHandoff;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.logging.AppLogger;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: OAuthWaitService.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\"\u0010\u000e\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\tH\u0017J\b\u0010\u001f\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/openminis/app/service/OAuthWaitService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "observing", "", "lastStartId", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "flags", "startId", "observe", "", "goForeground", "stopNow", HelperHandoff.KEY_REASON, "", "notification", "Landroid/app/Notification;", "openAppIntent", "Landroid/app/PendingIntent;", "onTaskRemoved", "rootIntent", "onTimeout", "fgsType", "onDestroy", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthWaitService extends Service {
    public static final String CHANNEL_ID = "oauth_wait";
    private static final int NOTIFICATION_ID = 4301;
    private static final String TAG = "OAuthWait";
    private int lastStartId;
    private boolean observing;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        this.lastStartId = startId;
        if (!goForeground()) {
            stopSelf(startId);
            return 2;
        }
        int n = OAuthWaitKeepAlive.INSTANCE.prune$app_githubDebug();
        if (n == 0) {
            AppLogger.INSTANCE.info(TAG, "[OAuthWait] service started after the flows ended - stopping at once");
            stopNow("no-active-flows");
            return 2;
        }
        AppLogger.INSTANCE.info(TAG, "[OAuthWait] service foreground active=" + n + " startId=" + startId);
        if (!this.observing) {
            this.observing = true;
            observe();
        }
        return 2;
    }

    /* JADX INFO: renamed from: com.openminis.app.service.OAuthWaitService$observe$1, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthWaitService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.service.OAuthWaitService$observe$1", f = "OAuthWaitService.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OAuthWaitService.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.service.OAuthWaitService$observe$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OAuthWaitService.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "n", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.service.OAuthWaitService$observe$1$1", f = "OAuthWaitService.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
        static final class C02221 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ OAuthWaitService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02221(OAuthWaitService oAuthWaitService, Continuation<? super C02221> continuation) {
                super(2, continuation);
                this.this$0 = oAuthWaitService;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02221 c02221 = new C02221(this.this$0, continuation);
                c02221.I$0 = ((Number) obj).intValue();
                return c02221;
            }

            public final Object invoke(int i, Continuation<? super Unit> continuation) {
                return ((C02221) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
                return invoke(num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        int n = this.I$0;
                        if (n == 0) {
                            this.this$0.stopNow("all-flows-ended");
                            return Unit.INSTANCE;
                        }
                        Long lNextDeadline$app_githubDebug = OAuthWaitKeepAlive.INSTANCE.nextDeadline$app_githubDebug();
                        if (lNextDeadline$app_githubDebug == null) {
                            return Unit.INSTANCE;
                        }
                        long next = lNextDeadline$app_githubDebug.longValue();
                        this.label = 1;
                        if (DelayKt.delay(RangesKt.coerceAtLeast(next - OAuthWaitKeepAlive.INSTANCE.now$app_githubDebug(), 0L) + 1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                OAuthWaitKeepAlive.INSTANCE.prune$app_githubDebug();
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(OAuthWaitKeepAlive.INSTANCE.getActive(), new C02221(OAuthWaitService.this, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    private final void observe() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    private final boolean goForeground() {
        INSTANCE.ensureChannel(this);
        try {
            ServiceCompat.startForeground(this, NOTIFICATION_ID, notification(), 1);
            return true;
        } catch (Exception e) {
            AppLogger.INSTANCE.error(TAG, "[OAuthWait] startForeground refused: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopNow(String reason) {
        ServiceCompat.stopForeground(this, 1);
        boolean stopped = stopSelfResult(this.lastStartId);
        AppLogger.INSTANCE.info(TAG, "[OAuthWait] service stop reason=" + reason + " stopped=" + stopped);
    }

    private final Notification notification() {
        Notification notificationBuild = new NotificationCompat.Builder(this, CHANNEL_ID).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_lock_lock).setContentTitle(getString(com.openminis.app.R.string.oauth_wait_notif_title)).setContentText(getString(com.openminis.app.R.string.oauth_wait_notif_text)).setOngoing(true).setOnlyAlertOnce(true).setSilent(true).setPriority(-1).setContentIntent(openAppIntent()).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private final PendingIntent openAppIntent() {
        Intent launch = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launch == null) {
            return null;
        }
        return PendingIntent.getActivity(this, 0, launch, 67108864);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        OAuthWaitKeepAlive.INSTANCE.clear$app_githubDebug("task-removed");
        stopNow("task-removed");
        super.onTaskRemoved(rootIntent);
    }

    public void onTimeout(int startId, int fgsType) {
        AppLogger.INSTANCE.warning(TAG, "[OAuthWait] dataSync time limit reached - stopping");
        ServiceCompat.stopForeground(this, 1);
        stopSelf();
    }

    @Override // android.app.Service
    @Deprecated(message = "Replaced by onTimeout(Int, Int) on API 35")
    public void onTimeout(int startId) {
        onTimeout(startId, 0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.observing = false;
        super.onDestroy();
    }

    /* JADX INFO: compiled from: OAuthWaitService.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/service/OAuthWaitService$Companion;", "", "<init>", "()V", "TAG", "", "CHANNEL_ID", "NOTIFICATION_ID", "", RootControl.KEY_START, "", "context", "Landroid/content/Context;", "ensureChannel", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                ContextCompat.startForegroundService(context, new Intent(context, (Class<?>) OAuthWaitService.class));
            } catch (Exception e) {
                String kind = (Build.VERSION.SDK_INT < 31 || !(e instanceof ForegroundServiceStartNotAllowedException)) ? e.getClass().getSimpleName() : "ForegroundServiceStartNotAllowedException";
                AppLogger.INSTANCE.error(OAuthWaitService.TAG, "[OAuthWait] could not start service (" + kind + "): " + e.getMessage() + " - sign-in continues without it");
            }
        }

        public final void ensureChannel(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NotificationManager nm = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (nm != null && nm.getNotificationChannel(OAuthWaitService.CHANNEL_ID) == null) {
                nm.createNotificationChannel(new NotificationChannel(OAuthWaitService.CHANNEL_ID, context.getString(com.openminis.app.R.string.oauth_wait_notif_channel), 2));
            }
        }
    }
}
