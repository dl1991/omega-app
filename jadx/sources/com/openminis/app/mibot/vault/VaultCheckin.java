package com.openminis.app.mibot.vault;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.mibot.design.LangKt;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VaultCheckin.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultCheckin;", "", "<init>", "()V", "WORK", "", "CHANNEL", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "enabled", "", "setEnabled", "", "on", "runAll", "Lcom/openminis/app/mibot/vault/VaultCheckin$Summary;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notify", "s", "Summary", "Worker", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultCheckin {
    public static final int $stable = 0;
    private static final String CHANNEL = "mibot_checkin";
    public static final VaultCheckin INSTANCE = new VaultCheckin();
    private static final String WORK = "mibot_daily_checkin";

    /* JADX INFO: renamed from: com.openminis.app.mibot.vault.VaultCheckin$runAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: VaultCheckin.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.vault.VaultCheckin", f = "VaultCheckin.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {58, 59}, m = "runAll", n = {"this", "ctx", "lines", "e", "ok", FolderEntity.ORIGIN_MANUAL, "failed", "this", "ctx", "lines", "e", "ok", FolderEntity.ORIGIN_MANUAL, "failed"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VaultCheckin.this.runAll(null, this);
        }
    }

    private VaultCheckin() {
    }

    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("mibot_vault_services", 0);
    }

    public final boolean enabled(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return prefs(ctx).getBoolean("daily_checkin", false);
    }

    public final void setEnabled(Context ctx, boolean on) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        prefs(ctx).edit().putBoolean("daily_checkin", on).apply();
        WorkManager wm = WorkManager.getInstance(ctx.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(wm, "getInstance(...)");
        if (!on) {
            wm.cancelUniqueWork(WORK);
            return;
        }
        Calendar now = Calendar.getInstance();
        Object objClone = now.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar next = (Calendar) objClone;
        next.set(11, 9);
        next.set(12, 0);
        next.set(13, 0);
        if (next.before(now)) {
            next.add(6, 1);
        }
        TimeUnit repeatIntervalTimeUnit$iv = TimeUnit.HOURS;
        PeriodicWorkRequest.Builder builder = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) Worker.class, 24L, repeatIntervalTimeUnit$iv);
        long repeatInterval$iv = next.getTimeInMillis();
        PeriodicWorkRequest req = builder.setInitialDelay(repeatInterval$iv - now.getTimeInMillis(), TimeUnit.MILLISECONDS).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build();
        wm.enqueueUniquePeriodicWork(WORK, ExistingPeriodicWorkPolicy.UPDATE, req);
    }

    /* JADX INFO: compiled from: VaultCheckin.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultCheckin$Summary;", "", "ok", "", FolderEntity.ORIGIN_MANUAL, "failed", "lines", "", "", "<init>", "(IIILjava/util/List;)V", "getOk", "()I", "getManual", "getFailed", "getLines", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Summary {
        public static final int $stable = 8;
        private final int failed;
        private final List<String> lines;
        private final int manual;
        private final int ok;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Summary copy$default(Summary summary, int i, int i2, int i3, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = summary.ok;
            }
            if ((i4 & 2) != 0) {
                i2 = summary.manual;
            }
            if ((i4 & 4) != 0) {
                i3 = summary.failed;
            }
            if ((i4 & 8) != 0) {
                list = summary.lines;
            }
            return summary.copy(i, i2, i3, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getManual() {
            return this.manual;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFailed() {
            return this.failed;
        }

        public final List<String> component4() {
            return this.lines;
        }

        public final Summary copy(int ok, int manual, int failed, List<String> lines) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            return new Summary(ok, manual, failed, lines);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return this.ok == summary.ok && this.manual == summary.manual && this.failed == summary.failed && Intrinsics.areEqual(this.lines, summary.lines);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.ok) * 31) + Integer.hashCode(this.manual)) * 31) + Integer.hashCode(this.failed)) * 31) + this.lines.hashCode();
        }

        public String toString() {
            return "Summary(ok=" + this.ok + ", manual=" + this.manual + ", failed=" + this.failed + ", lines=" + this.lines + ")";
        }

        public Summary(int ok, int manual, int failed, List<String> lines) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            this.ok = ok;
            this.manual = manual;
            this.failed = failed;
            this.lines = lines;
        }

        public final int getFailed() {
            return this.failed;
        }

        public final List<String> getLines() {
            return this.lines;
        }

        public final int getManual() {
            return this.manual;
        }

        public final int getOk() {
            return this.ok;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x011e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
    /* JADX WARN: Code duplicated, block: B:54:0x01af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x0207  */
    /* JADX WARN: Code duplicated, block: B:74:0x020d  */
    /* JADX WARN: Code duplicated, block: B:75:0x023b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0248  */
    /* JADX WARN: Code duplicated, block: B:79:0x027e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0298  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x01b0 -> B:86:0x01b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01c6 -> B:62:0x01d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object runAll(android.content.Context r23, kotlin.coroutines.Continuation<? super com.openminis.app.mibot.vault.VaultCheckin.Summary> r24) {
        /*
            Method dump skipped, instruction units count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.mibot.vault.VaultCheckin.runAll(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void notify(Context ctx, Summary s) {
        NotificationManager nm;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getOk() + s.getManual() + s.getFailed() == 0 || (nm = (NotificationManager) ctx.getSystemService(NotificationManager.class)) == null) {
            return;
        }
        nm.createNotificationChannel(new NotificationChannel(CHANNEL, LangKt.tc(ctx, "每日签到", "Daily check-in"), 2));
        Intent $this$notify_u24lambda_u244 = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
        if ($this$notify_u24lambda_u244 != null) {
            $this$notify_u24lambda_u244.setAction("android.intent.action.VIEW");
            $this$notify_u24lambda_u244.setData(Uri.parse("minis://settings/vault"));
        } else {
            $this$notify_u24lambda_u244 = null;
        }
        Intent open = $this$notify_u24lambda_u244;
        PendingIntent pi = open != null ? PendingIntent.getActivity(ctx, 20839, open, 201326592) : null;
        String title = LangKt.tc(ctx, "签到：成功 " + s.getOk() + " · 需手动 " + s.getManual() + " · 失败 " + s.getFailed(), "Check-in: " + s.getOk() + " ok · " + s.getManual() + " manual · " + s.getFailed() + " failed");
        NotificationCompat.Builder contentTitle = new NotificationCompat.Builder(ctx, CHANNEL).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_popup_reminder).setContentTitle(title);
        String str = (String) CollectionsKt.firstOrNull((List) s.getLines());
        if (str == null) {
            str = "";
        }
        NotificationCompat.Builder $this$notify_u24lambda_u247 = contentTitle.setContentText(str).setStyle(new NotificationCompat.BigTextStyle().bigText(CollectionsKt.joinToString$default(CollectionsKt.take(s.getLines(), 12), StringUtils.LF, null, null, 0, null, null, 62, null))).setAutoCancel(true);
        if (pi != null) {
            PendingIntent it = pi;
            $this$notify_u24lambda_u247.setContentIntent(it);
        }
        Notification n = $this$notify_u24lambda_u247.build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            VaultCheckin vaultCheckin = this;
            nm.notify(20839, n);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: VaultCheckin.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultCheckin$Worker;", "Landroidx/work/CoroutineWorker;", "ctx", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Worker extends CoroutineWorker {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Worker(Context ctx, WorkerParameters params) {
            super(ctx, params);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(params, "params");
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // androidx.work.CoroutineWorker
        public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
            VaultCheckin$Worker$doWork$1 vaultCheckin$Worker$doWork$1;
            Object objRunAll;
            Worker worker;
            if (continuation instanceof VaultCheckin$Worker$doWork$1) {
                vaultCheckin$Worker$doWork$1 = (VaultCheckin$Worker$doWork$1) continuation;
                if ((vaultCheckin$Worker$doWork$1.label & Integer.MIN_VALUE) != 0) {
                    vaultCheckin$Worker$doWork$1.label -= Integer.MIN_VALUE;
                } else {
                    vaultCheckin$Worker$doWork$1 = new VaultCheckin$Worker$doWork$1(this, continuation);
                }
            } else {
                vaultCheckin$Worker$doWork$1 = new VaultCheckin$Worker$doWork$1(this, continuation);
            }
            Object $result = vaultCheckin$Worker$doWork$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (vaultCheckin$Worker$doWork$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    VaultCheckin vaultCheckin = VaultCheckin.INSTANCE;
                    Context applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    vaultCheckin$Worker$doWork$1.L$0 = this;
                    vaultCheckin$Worker$doWork$1.label = 1;
                    objRunAll = vaultCheckin.runAll(applicationContext, vaultCheckin$Worker$doWork$1);
                    if (objRunAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    worker = this;
                    break;
                    break;
                case 1:
                    worker = (Worker) vaultCheckin$Worker$doWork$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objRunAll = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Summary s = (Summary) objRunAll;
            VaultCheckin vaultCheckin2 = VaultCheckin.INSTANCE;
            Context applicationContext2 = worker.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            vaultCheckin2.notify(applicationContext2, s);
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return resultSuccess;
        }
    }
}
