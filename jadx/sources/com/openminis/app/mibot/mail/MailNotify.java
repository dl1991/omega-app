package com.openminis.app.mibot.mail;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.mibot.core.agent.StopSummary;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MailSend.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/mibot/mail/MailNotify;", "", "<init>", "()V", "CH", "", "ensure", "Landroid/app/NotificationManager;", "ctx", "Landroid/content/Context;", "post", "", ChatSearchUnits.TITLE, "text", "id", "", "undo", "box", "r", "Lcom/openminis/app/mibot/mail/SendRecord;", "cancel", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailNotify {
    public static final int $stable = 0;
    private static final String CH = "mibot_mail";
    public static final MailNotify INSTANCE = new MailNotify();

    private MailNotify() {
    }

    private final NotificationManager ensure(Context ctx) {
        NotificationManager nm = (NotificationManager) ctx.getSystemService(NotificationManager.class);
        if (nm.getNotificationChannel("mibot_mail") == null) {
            nm.createNotificationChannel(new NotificationChannel("mibot_mail", "Omega 邮箱", 3));
        }
        Intrinsics.checkNotNull(nm);
        return nm;
    }

    public static /* synthetic */ void post$default(MailNotify mailNotify, Context context, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = (str + str2).hashCode();
        }
        mailNotify.post(context, str, str2, i);
    }

    public final void post(Context ctx, String title, String text, int id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = Result.INSTANCE;
            MailNotify $this$post_u24lambda_u240 = this;
            Notification n = new NotificationCompat.Builder(ctx, "mibot_mail").setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_dialog_email).setContentTitle(title).setContentText(text).setStyle(new NotificationCompat.BigTextStyle().bigText(text)).setAutoCancel(true).build();
            Intrinsics.checkNotNullExpressionValue(n, "build(...)");
            $this$post_u24lambda_u240.ensure(ctx).notify(id, n);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void undo(Context ctx, String box, SendRecord r) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(box, "box");
        Intrinsics.checkNotNullParameter(r, "r");
        try {
            Result.Companion companion = Result.INSTANCE;
            MailNotify $this$undo_u24lambda_u241 = this;
            PendingIntent pi = PendingIntent.getBroadcast(ctx, r.getId().hashCode(), new Intent(ctx, (Class<?>) MailUndoReceiver.class).putExtra("box", box).putExtra("rec", r.getId()), 201326592);
            Notification n = new NotificationCompat.Builder(ctx, "mibot_mail").setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_dialog_email).setContentTitle("10 秒后发送 · " + r.getTo()).setContentText(r.getSubject()).addAction(0, "撤销", pi).setTimeoutAfter(StopSummary.DEFAULT_TIMEOUT_MS).build();
            Intrinsics.checkNotNullExpressionValue(n, "build(...)");
            $this$undo_u24lambda_u241.ensure(ctx).notify(r.getId().hashCode(), n);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void cancel(Context ctx, int id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            MailNotify $this$cancel_u24lambda_u242 = this;
            $this$cancel_u24lambda_u242.ensure(ctx).cancel(id);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }
}
