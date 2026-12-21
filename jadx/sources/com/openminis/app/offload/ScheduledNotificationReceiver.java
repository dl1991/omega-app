package com.openminis.app.offload;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.mibot.core.oauth.OpenRouterAuth;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.MainActivity;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledNotificationReceiver.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/offload/ScheduledNotificationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledNotificationReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    public static final String CHANNEL_ID = "minis_agent_notifications";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_BODY = "scheduled_notification_body";
    public static final String EXTRA_ID = "scheduled_notification_id";
    public static final String EXTRA_TITLE = "scheduled_notification_title";
    private static final String TAG = "ScheduledNotifReceiver";

    /* JADX INFO: compiled from: ScheduledNotificationReceiver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/offload/ScheduledNotificationReceiver$Companion;", "", "<init>", "()V", "EXTRA_ID", "", "EXTRA_TITLE", "EXTRA_BODY", "CHANNEL_ID", "TAG", "contentIntentFor", "Landroid/app/PendingIntent;", "context", "Landroid/content/Context;", "notifId", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PendingIntent contentIntentFor(Context context, int notifId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent launchIntent = new Intent(context, (Class<?>) MainActivity.class);
            launchIntent.addFlags(335544320);
            PendingIntent activity = PendingIntent.getActivity(context, notifId, launchIntent, 201326592);
            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
            return activity;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String id = intent.getStringExtra(EXTRA_ID);
        if (id == null) {
            id = "unknown";
        }
        String title = intent.getStringExtra(EXTRA_TITLE);
        if (title == null) {
            title = OpenRouterAuth.KEY_LABEL;
        }
        String body = intent.getStringExtra(EXTRA_BODY);
        if (body == null) {
            body = "";
        }
        AppLogger.INSTANCE.debug(TAG, "scheduled notification fired: id=" + id + " title='" + title + "'");
        try {
            new ScheduledNotificationStore(context).remove(id);
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "remove(" + id + ") failed: " + e.getMessage());
        }
        int notifId = id.hashCode() & Integer.MAX_VALUE;
        Notification notification = new NotificationCompat.Builder(context, CHANNEL_ID).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_omega).setContentTitle(title).setContentText(body).setAutoCancel(true).setContentIntent(INSTANCE.contentIntentFor(context, notifId)).build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        try {
            Object systemService = context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager nm = (NotificationManager) systemService;
            nm.notify(notifId, notification);
        } catch (SecurityException e2) {
            AppLogger.INSTANCE.error(TAG, "post denied — POST_NOTIFICATIONS missing: " + e2.getMessage());
        }
    }
}
