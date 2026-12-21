package com.openminis.app.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.MainActivity;
import com.openminis.app.R;
import com.openminis.app.config.confirm.PendingConfigChange;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigConfirmNotifier.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/notification/ConfigConfirmNotifier;", "", "context", "Landroid/content/Context;", "backgroundSettings", "Lcom/openminis/app/data/repository/BackgroundSettingsRepository;", "isAppForeground", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lcom/openminis/app/data/repository/BackgroundSettingsRepository;Lkotlin/jvm/functions/Function0;)V", "notifyIfBackgrounded", "change", "Lcom/openminis/app/config/confirm/PendingConfigChange;", "cancel", "", "changeId", "", "ensureChannel", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigConfirmNotifier {
    public static final String CHANNEL_ID = "minis_config_confirm";
    private static final String NOTIFICATION_TAG = "config-confirm";
    private static final String TAG = "ConfigConfirmNotifier";
    private final BackgroundSettingsRepository backgroundSettings;
    private final Context context;
    private final Function0<Boolean> isAppForeground;
    public static final int $stable = 8;

    public ConfigConfirmNotifier(Context context, BackgroundSettingsRepository backgroundSettings, Function0<Boolean> isAppForeground) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundSettings, "backgroundSettings");
        Intrinsics.checkNotNullParameter(isAppForeground, "isAppForeground");
        this.context = context;
        this.backgroundSettings = backgroundSettings;
        this.isAppForeground = isAppForeground;
        ensureChannel();
    }

    public final boolean notifyIfBackgrounded(PendingConfigChange change) {
        String body;
        Intrinsics.checkNotNullParameter(change, "change");
        if (this.isAppForeground.invoke().booleanValue()) {
            return false;
        }
        if (!this.backgroundSettings.getTaskNotificationsEnabled().getValue().booleanValue()) {
            AppLogger.INSTANCE.info(TAG, "bg-notify skipped id=" + change.getId() + " — taskNotificationsEnabled=false");
            return false;
        }
        NotificationManagerCompat nm = NotificationManagerCompat.from(this.context);
        Intrinsics.checkNotNullExpressionValue(nm, "from(...)");
        if (Build.VERSION.SDK_INT >= 33 && !nm.areNotificationsEnabled()) {
            return false;
        }
        String caption = change.getCaption();
        String caption2 = caption != null ? StringsKt.trim((CharSequence) caption).toString() : null;
        if (caption2 == null) {
            caption2 = "";
        }
        if (caption2.length() > 0) {
            body = caption2;
        } else if (change.getItems().size() > 1) {
            body = this.context.getString(R.string.notif_config_confirm_body_multi, Integer.valueOf(change.getItems().size()));
            Intrinsics.checkNotNullExpressionValue(body, "getString(...)");
        } else {
            body = this.context.getString(R.string.notif_config_confirm_body_single);
            Intrinsics.checkNotNullExpressionValue(body, "getString(...)");
        }
        Intent launchIntent = new Intent(this.context, (Class<?>) MainActivity.class);
        launchIntent.addFlags(335544320);
        PendingIntent pendingIntent = PendingIntent.getActivity(this.context, change.getId().hashCode(), launchIntent, 201326592);
        Notification notification = new NotificationCompat.Builder(this.context, CHANNEL_ID).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_omega).setContentTitle(this.context.getString(R.string.notif_config_confirm_title)).setContentText(body).setStyle(new NotificationCompat.BigTextStyle().bigText(body)).setContentIntent(pendingIntent).setAutoCancel(true).setPriority(0).setCategory(NotificationCompat.CATEGORY_RECOMMENDATION).build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        try {
            nm.notify(NOTIFICATION_TAG, change.getId().hashCode(), notification);
            AppLogger.INSTANCE.info(TAG, "bg-notify post id=" + change.getId() + " bodyLen=" + body.length());
            return true;
        } catch (SecurityException e) {
            AppLogger.INSTANCE.info(TAG, "notify denied (POST_NOTIFICATIONS not granted)");
            return false;
        }
    }

    public final void cancel(String changeId) {
        Intrinsics.checkNotNullParameter(changeId, "changeId");
        NotificationManagerCompat.from(this.context).cancel(NOTIFICATION_TAG, changeId.hashCode());
    }

    private final void ensureChannel() {
        NotificationManager manager = (NotificationManager) ContextCompat.getSystemService(this.context, NotificationManager.class);
        if (manager != null && manager.getNotificationChannel(CHANNEL_ID) == null) {
            NotificationChannel $this$ensureChannel_u24lambda_u241 = new NotificationChannel(CHANNEL_ID, this.context.getString(R.string.notif_config_confirm_channel_name), 3);
            $this$ensureChannel_u24lambda_u241.setDescription(this.context.getString(R.string.notif_config_confirm_channel_description));
            $this$ensureChannel_u24lambda_u241.setShowBadge(true);
            manager.createNotificationChannel($this$ensureChannel_u24lambda_u241);
        }
    }
}
