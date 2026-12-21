package com.openminis.app.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import com.openminis.app.R;
import com.openminis.app.backup.BackupRunController;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.SendReturnMode;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: BackupForegroundService.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\"\u0010\u0014\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\u0012\u0010 \u001a\u00020!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0019H\u0002J\b\u0010&\u001a\u00020\u0019H\u0002J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015H\u0016J\u0010\u0010'\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0015H\u0017J\b\u0010)\u001a\u00020\u0019H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0007R\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0018\u00010\nR\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/openminis/app/service/BackupForegroundService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "wifiLock", "Landroid/net/wifi/WifiManager$WifiLock;", "Landroid/net/wifi/WifiManager;", "observing", "", "lastPostedAt", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "observeRun", "", "goForeground", "status", "", "updateProgress", "finish", "postOutcome", "progressNotification", "Landroid/app/Notification;", "openAppIntent", "Landroid/app/PendingIntent;", "acquireLocks", "releaseLocks", "stopForegroundCompat", "onTimeout", "fgsType", "onDestroy", "Outcome", "Companion", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class BackupForegroundService extends Service {
    private static final String ACTION_STOP = "com.openminis.app.backup.STOP";
    public static final String CHANNEL_ID = "backup";
    private static final int OUTCOME_ID = 4202;
    private static final int PROGRESS_ID = 4201;
    public static final long PROGRESS_THROTTLE_MS = 1000;
    private static final String TAG = "BackupForegroundService";
    public static final long WAKE_LOCK_CAP_MS = 21600000;
    private long lastPostedAt;
    private volatile boolean observing;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    private PowerManager.WakeLock wakeLock;
    private WifiManager.WifiLock wifiLock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BackupForegroundService.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Outcome.values().length];
            try {
                iArr[Outcome.LOCAL_PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Outcome.DELIVERED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Outcome.ISSUES.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Outcome.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Outcome.STOPPED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_STOP)) {
            AppLogger.INSTANCE.info(TAG, "[BackupFGS] stop requested from notification");
            BackupRunController.INSTANCE.stop();
            return 2;
        }
        goForeground((String) BackupRunController.INSTANCE.getStatusText().getValue());
        acquireLocks();
        if (!this.observing) {
            this.observing = true;
            observeRun();
        }
        return 2;
    }

    /* JADX INFO: renamed from: com.openminis.app.service.BackupForegroundService$observeRun$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupForegroundService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.service.BackupForegroundService$observeRun$1", f = "BackupForegroundService.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BackupForegroundService.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.service.BackupForegroundService$observeRun$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BackupForegroundService.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "running", "status"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.service.BackupForegroundService$observeRun$1$1", f = "BackupForegroundService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00011 extends SuspendLambda implements Function3<Boolean, String, Continuation<? super Pair<? extends Boolean, ? extends String>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            C00011(Continuation<? super C00011> continuation) {
                super(3, continuation);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke(((Boolean) obj).booleanValue(), (String) obj2, (Continuation<? super Pair<Boolean, String>>) obj3);
            }

            public final Object invoke(boolean z, String str, Continuation<? super Pair<Boolean, String>> continuation) {
                C00011 c00011 = new C00011(continuation);
                c00011.Z$0 = z;
                c00011.L$0 = str;
                return c00011.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        boolean running = this.Z$0;
                        String status = (String) this.L$0;
                        return TuplesKt.to(Boxing.boxBoolean(running), status);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(BackupRunController.INSTANCE.isRunning(), BackupRunController.INSTANCE.getStatusText(), new C00011(null)));
                    final BackupForegroundService backupForegroundService = BackupForegroundService.this;
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.openminis.app.service.BackupForegroundService.observeRun.1.2
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((Pair<Boolean, String>) value, (Continuation<? super Unit>) $completion);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final Object emit(Pair<Boolean, String> pair, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                            boolean running = ((Boolean) pair.component1()).booleanValue();
                            String status = (String) pair.component2();
                            if (running) {
                                backupForegroundService.updateProgress(status);
                            } else {
                                backupForegroundService.finish();
                            }
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case SendReturnMode.PREF_SEND /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final void observeRun() {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final void goForeground(String status) {
        Object obj;
        INSTANCE.ensureChannel(this);
        Notification n = progressNotification(status);
        try {
            Result.Companion companion = Result.Companion;
            BackupForegroundService $this$goForeground_u24lambda_u240 = this;
            if (Build.VERSION.SDK_INT >= 29) {
                $this$goForeground_u24lambda_u240.startForeground(PROGRESS_ID, n, 1);
            } else {
                $this$goForeground_u24lambda_u240.startForeground(PROGRESS_ID, n);
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable it = Result.exceptionOrNull-impl(obj);
        if (it != null) {
            AppLogger.INSTANCE.error(TAG, "[BackupFGS] startForeground refused: " + it.getMessage());
            stopSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProgress(String status) {
        long now = System.currentTimeMillis();
        if (now - this.lastPostedAt < 1000) {
            return;
        }
        this.lastPostedAt = now;
        try {
            Result.Companion companion = Result.Companion;
            BackupForegroundService $this$updateProgress_u24lambda_u242 = this;
            ((NotificationManager) $this$updateProgress_u24lambda_u242.getSystemService(NotificationManager.class)).notify(PROGRESS_ID, $this$updateProgress_u24lambda_u242.progressNotification(status));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void finish() throws NoWhenBranchMatchedException {
        postOutcome();
        releaseLocks();
        stopForegroundCompat();
        stopSelf();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void postOutcome() throws NoWhenBranchMatchedException {
        Pair pair;
        String error = (String) BackupRunController.INSTANCE.getErrorText().getValue();
        switch (WhenMappings.$EnumSwitchMapping$0[INSTANCE.outcomeOf$app_githubDebug((BackupRunController.RunResult) BackupRunController.INSTANCE.getLastResult().getValue(), error).ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                pair = TuplesKt.to(getString(R.string.backup_notif_done_title), getString(R.string.backup_notif_local_pending));
                break;
            case 2:
                pair = TuplesKt.to(getString(R.string.backup_notif_done_title), getString(R.string.backup_notif_done_text));
                break;
            case 3:
                pair = TuplesKt.to(getString(R.string.backup_notif_issues_title), error != null ? error : "");
                break;
            case 4:
                pair = TuplesKt.to(getString(R.string.backup_notif_failed_title), error != null ? error : "");
                break;
            case 5:
                pair = TuplesKt.to(getString(R.string.backup_notif_stopped_title), getString(R.string.backup_notif_stopped_text));
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String title = (String) pair.component1();
        String text = (String) pair.component2();
        Notification n = new NotificationCompat.Builder(this, "backup").setColor(-6587409).setSmallIcon(R.drawable.ic_notification_completed).setContentTitle(title).setContentText(text).setStyle(new NotificationCompat.BigTextStyle().bigText(text)).setContentIntent(openAppIntent()).setAutoCancel(true).build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        try {
            Result.Companion companion = Result.Companion;
            BackupForegroundService $this$postOutcome_u24lambda_u243 = this;
            ((NotificationManager) $this$postOutcome_u24lambda_u243.getSystemService(NotificationManager.class)).notify(OUTCOME_ID, n);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final Notification progressNotification(String status) {
        String string;
        PendingIntent stop = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) BackupForegroundService.class).setAction(ACTION_STOP), 201326592);
        NotificationCompat.Builder contentTitle = new NotificationCompat.Builder(this, "backup").setColor(-6587409).setSmallIcon(android.R.drawable.stat_sys_upload).setContentTitle(getString(R.string.backup_notif_running_title));
        if (status == null) {
            string = getString(R.string.backup_notif_running_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = status;
        }
        Notification notificationBuild = contentTitle.setContentText(string).setOngoing(true).setOnlyAlertOnce(true).setProgress(0, 0, true).setContentIntent(openAppIntent()).addAction(0, getString(R.string.backup_stop), stop).setForegroundServiceBehavior(1).build();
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

    private final void acquireLocks() {
        Object obj;
        Object obj2;
        if (this.wakeLock == null) {
            try {
                Result.Companion companion = Result.Companion;
                BackupForegroundService $this$acquireLocks_u24lambda_u245 = this;
                PowerManager.WakeLock $this$acquireLocks_u24lambda_u245_u24lambda_u244 = ((PowerManager) $this$acquireLocks_u24lambda_u245.getSystemService(PowerManager.class)).newWakeLock(1, "Omega:Backup");
                $this$acquireLocks_u24lambda_u245_u24lambda_u244.setReferenceCounted(false);
                $this$acquireLocks_u24lambda_u245_u24lambda_u244.acquire(WAKE_LOCK_CAP_MS);
                obj = Result.constructor-impl($this$acquireLocks_u24lambda_u245_u24lambda_u244);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable it = Result.exceptionOrNull-impl(obj);
            if (it != null) {
                AppLogger.INSTANCE.error(TAG, "[BackupFGS] wake lock failed: " + it.getMessage());
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            this.wakeLock = (PowerManager.WakeLock) obj;
        }
        if (this.wifiLock == null && Build.VERSION.SDK_INT < 34) {
            try {
                Result.Companion companion3 = Result.Companion;
                BackupForegroundService $this$acquireLocks_u24lambda_u248 = this;
                Object systemService = $this$acquireLocks_u24lambda_u248.getApplicationContext().getSystemService("wifi");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                WifiManager.WifiLock $this$acquireLocks_u24lambda_u248_u24lambda_u247 = ((WifiManager) systemService).createWifiLock(3, "Omega:Backup");
                $this$acquireLocks_u24lambda_u248_u24lambda_u247.setReferenceCounted(false);
                $this$acquireLocks_u24lambda_u248_u24lambda_u247.acquire();
                obj2 = Result.constructor-impl($this$acquireLocks_u24lambda_u248_u24lambda_u247);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            this.wifiLock = (WifiManager.WifiLock) (Result.isFailure-impl(obj2) ? null : obj2);
        }
    }

    private final void releaseLocks() {
        PowerManager.WakeLock it = this.wakeLock;
        if (it != null && it.isHeld()) {
            try {
                Result.Companion companion = Result.Companion;
                BackupForegroundService backupForegroundService = this;
                it.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        this.wakeLock = null;
        WifiManager.WifiLock it2 = this.wifiLock;
        if (it2 != null && it2.isHeld()) {
            try {
                Result.Companion companion3 = Result.Companion;
                BackupForegroundService backupForegroundService2 = this;
                it2.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        this.wifiLock = null;
    }

    private final void stopForegroundCompat() {
        stopForeground(1);
    }

    public void onTimeout(int startId, int fgsType) {
        AppLogger.INSTANCE.warning(TAG, "[BackupFGS] dataSync time limit reached — releasing keep-alive");
        releaseLocks();
        stopForegroundCompat();
        stopSelf();
    }

    @Override // android.app.Service
    @Deprecated(message = "Replaced by onTimeout(Int, Int) on API 35")
    public void onTimeout(int startId) {
        onTimeout(startId, 0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        releaseLocks();
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        this.observing = false;
        super.onDestroy();
    }

    /* JADX INFO: compiled from: BackupForegroundService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/service/BackupForegroundService$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "LOCAL_PENDING", "DELIVERED", "ISSUES", "FAILED", "STOPPED", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public enum Outcome {
        LOCAL_PENDING,
        DELIVERED,
        ISSUES,
        FAILED,
        STOPPED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Outcome> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BackupForegroundService.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u000bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/service/BackupForegroundService$Companion;", "", "<init>", "()V", "TAG", "", "outcomeOf", "Lcom/openminis/app/service/BackupForegroundService$Outcome;", "result", "Lcom/openminis/app/backup/BackupRunController$RunResult;", "error", "outcomeOf$app_githubDebug", "CHANNEL_ID", "PROGRESS_ID", "", "OUTCOME_ID", "ACTION_STOP", "PROGRESS_THROTTLE_MS", "", "WAKE_LOCK_CAP_MS", "start", "", "context", "Landroid/content/Context;", "ensureChannel", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Outcome outcomeOf$app_githubDebug(BackupRunController.RunResult result, String error) {
            if (result != null && result.getLocalOnly()) {
                return Outcome.LOCAL_PENDING;
            }
            if (result != null && error == null) {
                return Outcome.DELIVERED;
            }
            if (result != null) {
                return Outcome.ISSUES;
            }
            return error != null ? Outcome.FAILED : Outcome.STOPPED;
        }

        public final void start(Context context) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                Intent i = new Intent(context, (Class<?>) BackupForegroundService.class);
                obj = Result.constructor-impl(context.startForegroundService(i));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable it = Result.exceptionOrNull-impl(obj);
            if (it != null) {
                AppLogger.INSTANCE.error(BackupForegroundService.TAG, "[BackupFGS] could not start: " + it.getMessage());
            }
        }

        public final void ensureChannel(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NotificationManager nm = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (nm.getNotificationChannel("backup") != null) {
                return;
            }
            nm.createNotificationChannel(new NotificationChannel("backup", context.getString(R.string.backup_notif_channel), 2));
        }
    }
}
