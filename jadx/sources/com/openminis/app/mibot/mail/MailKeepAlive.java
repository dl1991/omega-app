package com.openminis.app.mibot.mail;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import com.openminis.app.mibot.settings.Capabilities;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MailSend.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nJ\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/mibot/mail/MailKeepAlive;", "", "<init>", "()V", "WORK", "", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "enabled", "", "hours", "", "lastRun", "", "configure", "", "on", "Worker", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailKeepAlive {
    public static final int $stable = 0;
    public static final MailKeepAlive INSTANCE = new MailKeepAlive();
    private static final String WORK = "mibot_mail_keepalive";

    private MailKeepAlive() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences(MailRoutes.LEDGER, 0);
    }

    public final boolean enabled(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return prefs(ctx).getBoolean("keepalive", true);
    }

    public final int hours(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return prefs(ctx).getInt("keepalive_hours", 6);
    }

    public final long lastRun(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return prefs(ctx).getLong("keepalive_last", 0L);
    }

    public static /* synthetic */ void configure$default(MailKeepAlive mailKeepAlive, Context context, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = mailKeepAlive.enabled(context);
        }
        if ((i2 & 4) != 0) {
            i = mailKeepAlive.hours(context);
        }
        mailKeepAlive.configure(context, z, i);
    }

    public final void configure(Context ctx, boolean on, int hours) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        prefs(ctx).edit().putBoolean("keepalive", on).putInt("keepalive_hours", RangesKt.coerceIn(hours, 1, 48)).apply();
        WorkManager wm = WorkManager.getInstance(ctx.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(wm, "getInstance(...)");
        if (!on) {
            wm.cancelUniqueWork(WORK);
            return;
        }
        boolean exempt = Capabilities.INSTANCE.batteryExempt(ctx);
        long repeatInterval$iv = RangesKt.coerceIn(hours, 1, 48);
        TimeUnit repeatIntervalTimeUnit$iv = TimeUnit.HOURS;
        PeriodicWorkRequest req = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) Worker.class, repeatInterval$iv, repeatIntervalTimeUnit$iv).setConstraints(new Constraints.Builder().setRequiresBatteryNotLow(!exempt).build()).build();
        wm.enqueueUniquePeriodicWork(WORK, ExistingPeriodicWorkPolicy.UPDATE, req);
    }

    /* JADX INFO: compiled from: MailSend.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/mibot/mail/MailKeepAlive$Worker;", "Landroidx/work/CoroutineWorker;", "ctx", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Worker extends CoroutineWorker {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Worker(Context ctx, WorkerParameters params) {
            super(ctx, params);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(params, "params");
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [int] */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v2, types: [com.openminis.app.mibot.mail.MailKeepAlive$Worker] */
        @Override // androidx.work.CoroutineWorker
        public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
            MailKeepAlive$Worker$doWork$1 mailKeepAlive$Worker$doWork$1;
            Object objM13175constructorimpl;
            ?? r5;
            Object objKeepAlive;
            if (continuation instanceof MailKeepAlive$Worker$doWork$1) {
                mailKeepAlive$Worker$doWork$1 = (MailKeepAlive$Worker$doWork$1) continuation;
                if ((mailKeepAlive$Worker$doWork$1.label & Integer.MIN_VALUE) != 0) {
                    mailKeepAlive$Worker$doWork$1.label -= Integer.MIN_VALUE;
                } else {
                    mailKeepAlive$Worker$doWork$1 = new MailKeepAlive$Worker$doWork$1(this, continuation);
                }
            } else {
                mailKeepAlive$Worker$doWork$1 = new MailKeepAlive$Worker$doWork$1(this, continuation);
            }
            MailKeepAlive$Worker$doWork$1 mailKeepAlive$Worker$doWork$2 = mailKeepAlive$Worker$doWork$1;
            Object obj = mailKeepAlive$Worker$doWork$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r6 = mailKeepAlive$Worker$doWork$2.label;
            try {
                switch (r6) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Worker worker = this;
                        Result.Companion companion = Result.INSTANCE;
                        MailCore mailCore = MailCore.INSTANCE;
                        Context applicationContext = worker.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        mailKeepAlive$Worker$doWork$2.L$0 = worker;
                        mailKeepAlive$Worker$doWork$2.label = 1;
                        objKeepAlive = mailCore.keepAlive(applicationContext, mailKeepAlive$Worker$doWork$2);
                        if (objKeepAlive == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r6 = worker;
                        break;
                    case 1:
                        Worker worker2 = (Worker) mailKeepAlive$Worker$doWork$2.L$0;
                        ResultKt.throwOnFailure(obj);
                        objKeepAlive = obj;
                        r6 = worker2;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objM13175constructorimpl = Result.m13175constructorimpl((MailCore.KeepAliveReport) objKeepAlive);
                r5 = r6;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                r5 = r6;
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            MailCore.KeepAliveReport keepAliveReport = (MailCore.KeepAliveReport) objM13175constructorimpl;
            if (keepAliveReport == null) {
                ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
                Intrinsics.checkNotNullExpressionValue(resultRetry, "retry(...)");
                return resultRetry;
            }
            MailKeepAlive mailKeepAlive = MailKeepAlive.INSTANCE;
            Context applicationContext2 = r5.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            mailKeepAlive.prefs(applicationContext2).edit().putLong("keepalive_last", System.currentTimeMillis()).apply();
            if (!keepAliveReport.getFailed().isEmpty()) {
                MailNotify mailNotify = MailNotify.INSTANCE;
                Context applicationContext3 = r5.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                MailNotify.post$default(mailNotify, applicationContext3, "邮箱保活：" + keepAliveReport.getFailed().size() + " 个异常", CollectionsKt.joinToString$default(keepAliveReport.getFailed(), StringUtils.LF, null, null, 0, null, null, 62, null), 0, 8, null);
            }
            if (!keepAliveReport.getExpiring().isEmpty()) {
                MailNotify mailNotify2 = MailNotify.INSTANCE;
                Context applicationContext4 = r5.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                MailNotify.post$default(mailNotify2, applicationContext4, "邮箱即将过期", CollectionsKt.joinToString$default(keepAliveReport.getExpiring(), StringUtils.LF, null, null, 0, null, null, 62, null) + "\n平台会回收这些临时邮箱，相关账号请换绑", 0, 8, null);
            }
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return resultSuccess;
        }
    }
}
