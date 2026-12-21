package com.openminis.app.offload;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.scheduled.ScheduledTaskManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlarmReceiver.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/offload/AlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlarmReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    private static final String NOTIFICATION_GROUP = "minis_alarm_group";
    private static final String TAG = "AlarmReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        PendingIntent contentPi;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED") || Intrinsics.areEqual(intent.getAction(), "android.intent.action.MY_PACKAGE_REPLACED")) {
            AppLogger.INSTANCE.info(TAG, intent.getAction() + " — re-registering scheduled task alarms");
            try {
                new ScheduledTaskManager(context).rescheduleAll();
                return;
            } catch (Throwable t) {
                AppLogger.INSTANCE.warning(TAG, "scheduled-task rescheduleAll failed: " + t.getMessage());
                return;
            }
        }
        String alarmId = intent.getStringExtra(AlarmOffloadManager.EXTRA_ALARM_ID);
        if (alarmId == null) {
            alarmId = "unknown";
        }
        String label = intent.getStringExtra(AlarmOffloadManager.EXTRA_ALARM_LABEL);
        if (label == null) {
            label = "Alarm";
        }
        AppLogger.INSTANCE.debug(TAG, "Alarm triggered: id=" + alarmId + " label=" + label);
        if (!Intrinsics.areEqual(alarmId, "unknown")) {
            try {
                new AlarmOffloadManager(context).onAlarmFired(alarmId);
            } catch (Throwable e) {
                AppLogger.INSTANCE.warning(TAG, "onAlarmFired(" + alarmId + ") failed: " + e.getMessage());
            }
        }
        int notificationId = alarmId.hashCode() & Integer.MAX_VALUE;
        Intent launchIntent = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntent != null) {
            contentPi = PendingIntent.getActivity(context, notificationId, launchIntent, 201326592);
        } else {
            contentPi = null;
        }
        NotificationCompat.Builder $this$onReceive_u24lambda_u240 = new NotificationCompat.Builder(context, AlarmOffloadManager.CHANNEL_ID).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_lock_idle_alarm).setContentTitle("Omega Alarm").setContentText(label).setPriority(1).setCategory(NotificationCompat.CATEGORY_ALARM).setAutoCancel(true).setGroup(NOTIFICATION_GROUP).setDefaults(-1);
        if (contentPi != null) {
            $this$onReceive_u24lambda_u240.setContentIntent(contentPi);
        }
        Notification notification = $this$onReceive_u24lambda_u240.build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        try {
            Object systemService = context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager nm = (NotificationManager) systemService;
            nm.notify(notificationId, notification);
        } catch (SecurityException e2) {
            AppLogger.INSTANCE.error(TAG, "Cannot post notification – missing POST_NOTIFICATIONS permission: " + e2.getMessage());
        }
    }
}
