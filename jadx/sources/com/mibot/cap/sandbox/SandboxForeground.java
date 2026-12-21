package com.mibot.cap.sandbox;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.i18n.UiTextKt;
import com.mibot.sandbox.SandboxService;
import com.mibot.settings.FeatureFlags;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.R;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: SandboxForeground.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\"\u0010\u000e\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0017\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxForeground;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "watcher", "Lkotlinx/coroutines/Job;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "", "onStartCommand", "", "flags", "startId", "onDestroy", "notification", "Landroid/app/Notification;", "percent", "(Ljava/lang/Integer;)Landroid/app/Notification;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SandboxForeground extends Service {
    private static final String CHANNEL = "runtime_prepare";
    private static final int ID = 20;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    private Job watcher;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel(CHANNEL, UiTextKt.tr(R.string.notif_channel_prepare, new Object[0]), 1));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(20, notification(null), 1);
        if (FeatureFlags.INSTANCE.get(this).quitRequested()) {
            stopForeground(1);
            stopSelf();
            return 2;
        }
        Job job = this.watcher;
        if (job != null && job.isActive()) {
            return 2;
        }
        this.watcher = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
        return 2;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.SandboxForeground$onStartCommand$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxForeground.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.SandboxForeground$onStartCommand$1", f = "SandboxForeground.kt", i = {0}, l = {55}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_PROGRESS}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SandboxForeground.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Job progress;
            Job progress2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    NotificationManager nm = (NotificationManager) SandboxForeground.this.getSystemService(NotificationManager.class);
                    progress = BuildersKt__Builders_commonKt.launch$default($this$launch, null, null, new SandboxForeground$onStartCommand$1$progress$1(SandboxForeground.this, nm, null), 3, null);
                    Job current = RuntimePreparer.INSTANCE.getCurrent();
                    if (current != null) {
                        this.L$0 = progress;
                        this.label = 1;
                        if (current.join(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        progress2 = progress;
                        progress = progress2;
                    }
                    Job.DefaultImpls.cancel$default(progress, (CancellationException) null, 1, (Object) null);
                    SandboxForeground.this.stopForeground(1);
                    SandboxForeground.this.stopSelf();
                    return Unit.INSTANCE;
                case 1:
                    progress2 = (Job) this.L$0;
                    ResultKt.throwOnFailure($result);
                    progress = progress2;
                    Job.DefaultImpls.cancel$default(progress, (CancellationException) null, 1, (Object) null);
                    SandboxForeground.this.stopForeground(1);
                    SandboxForeground.this.stopSelf();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Notification notification(Integer percent) {
        Notification.Builder $this$notification_u24lambda_u240 = new Notification.Builder(this, CHANNEL).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_hourglass).setContentTitle(UiTextKt.tr(R.string.notif_preparing, new Object[0]));
        if (percent != null) {
            $this$notification_u24lambda_u240.setProgress(100, percent.intValue(), false);
        }
        Notification notificationBuild = $this$notification_u24lambda_u240.setOngoing(true).setOnlyAlertOnce(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    /* JADX INFO: compiled from: SandboxForeground.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxForeground$Companion;", "", "<init>", "()V", "CHANNEL", "", "ID", "", RootControl.KEY_START, "", "context", "Landroid/content/Context;", "start$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start$app_githubDebug(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startForegroundService(new Intent(context, (Class<?>) SandboxService.class));
        }
    }
}
