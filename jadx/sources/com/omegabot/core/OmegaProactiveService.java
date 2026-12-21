package com.omegabot.core;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.IBinder;
import com.google.common.primitives.Ints;
import com.mibot.cap.phone.setup.RootControl;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaProactiveService.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000f"}, d2 = {"Lcom/omegabot/core/OmegaProactiveService;", "Landroid/app/Service;", "<init>", "()V", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "onDestroy", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaProactiveService extends Service {
    public static final int $stable = 0;
    private static final String ACTION_STOP = "omega.stop";
    private static final String CH = "omega_engine";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int NID = 3690;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        PendingIntent open;
        Object objM13175constructorimpl;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_STOP)) {
            stopSelf();
            return 2;
        }
        NotificationManager nm = (NotificationManager) getSystemService(NotificationManager.class);
        nm.createNotificationChannel(new NotificationChannel(CH, "Omega 主动引擎", 1));
        Intent it = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (it == null) {
            open = null;
        } else {
            open = PendingIntent.getActivity(this, 1, it, 67108864);
        }
        PendingIntent stop = PendingIntent.getService(this, 2, new Intent(this, (Class<?>) OmegaProactiveService.class).setAction(ACTION_STOP), 67108864);
        Notification n = new Notification.Builder(this, CH).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_omega).setContentTitle("Omega 在感知").setContentText("主动引擎运行中 · 有值得做的事会告诉你").setContentIntent(open).addAction(new Notification.Action.Builder((Icon) null, "暂停", stop).build()).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaProactiveService $this$onStartCommand_u24lambda_u241 = this;
            if (Build.VERSION.SDK_INT >= 34) {
                $this$onStartCommand_u24lambda_u241.startForeground(NID, n, Ints.MAX_POWER_OF_TWO);
            } else {
                $this$onStartCommand_u24lambda_u241.startForeground(NID, n);
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            stopSelf();
            return 2;
        }
        ProactiveEngine.INSTANCE.runLoop(this);
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OmegaProactiveService $this$onStartCommand_u24lambda_u243 = this;
            OmegaEngine.INSTANCE.init($this$onStartCommand_u24lambda_u243);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        ProactiveEngine.INSTANCE.stopLoop();
        super.onDestroy();
    }

    /* JADX INFO: compiled from: OmegaProactiveService.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u000f\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\f0\n2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/omegabot/core/OmegaProactiveService$Companion;", "", "<init>", "()V", "CH", "", "NID", "", "ACTION_STOP", RootControl.KEY_START, "Lkotlin/Result;", "Landroid/content/ComponentName;", "Lkotlin/jvm/internal/EnhancedNullability;", "ctx", "Landroid/content/Context;", "start-IoAF18A", "(Landroid/content/Context;)Ljava/lang/Object;", "stop", "", "stop-IoAF18A", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: start-IoAF18A, reason: not valid java name */
        public final Object m9035startIoAF18A(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Context app = ctx.getApplicationContext();
                return Result.m13175constructorimpl(app.startForegroundService(new Intent(app, (Class<?>) OmegaProactiveService.class)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }

        /* JADX INFO: renamed from: stop-IoAF18A, reason: not valid java name */
        public final Object m9036stopIoAF18A(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                return Result.m13175constructorimpl(Boolean.valueOf(ctx.getApplicationContext().stopService(new Intent(ctx.getApplicationContext(), (Class<?>) OmegaProactiveService.class))));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
