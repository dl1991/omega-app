package com.openminis.app.sandbox.offload;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.remote.RemoteStatus;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.MinisNotificationListenerService;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.offload.ScheduledNotificationReceiver;
import com.openminis.app.offload.ScheduledNotificationStore;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotificationOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J9\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0018H\u0002J\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010 \u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0002J\u0017\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/openminis/app/sandbox/offload/NotificationOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "nm", "Landroid/app/NotificationManager;", "store", "Lcom/openminis/app/offload/ScheduledNotificationStore;", "ensureChannel", "", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "handleSend", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "scheduleDeferred", ChatSearchUnits.TITLE, "", ChatSearchUnits.BODY, "afterSec", "", "atStr", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/openminis/app/sandbox/offload/OffloadArgs;)Lcom/openminis/app/sandbox/NativeOffloadResult;", "handleCancel", "cancelAlarmFor", "id", "requestCode", "handlePending", "handleSettings", "formatIso", "ms", "", "parseIso", "s", "(Ljava/lang/String;)Ljava/lang/Long;", "handleList", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationOffloadHandler implements NativeOffloadHandler {
    private static final String CHANNEL_ID = "minis_agent_notifications";
    private static final String CHANNEL_NAME = "Agent Notifications";
    private static final String HELP = "android-notification — send / schedule / list / cancel notifications\n                              (mirrors apple-notification)\n\nUsage:\n  android-notification schedule --title T --body B [--after SECS | --at ISO]\n                                       (alias: send — same flags)\n  android-notification                  Same as `list` (default subcommand)\n  android-notification list [--max N]   Active (already-delivered)\n  android-notification pending          Scheduled but not yet fired\n  android-notification cancel --id <id>\n  android-notification cancel --all\n  android-notification clear            Cancel all delivered (legacy)\n  android-notification settings         Authorization + channel state\n\nExamples:\n  android-notification schedule --title \"Reminder\" --body \"Standup\" --after 300\n  android-notification schedule --title \"Meeting\" --body \"...\" --at 2026-04-26T15:00:00\n  android-notification cancel --id <id-from-pending>\n\nNotes:\n  - schedule/send triggers a system permission prompt on Android 13+\n    if POST_NOTIFICATIONS has not been granted yet.\n  - --after / --at use AlarmManager.setExactAndAllowWhileIdle so they\n    fire reliably even in Doze. Requires SCHEDULE_EXACT_ALARM on\n    Android 14+ (settings reports schedule_exact_allowed).\n  - list needs Notification access (Settings → Apps → Special app\n    access → Notification access → Minis). First list call opens it.\n";
    private static final String TAG = "NotificationOffload";
    private static boolean channelCreated;
    private final Context context;
    private final NotificationManager nm;
    private final ScheduledNotificationStore store;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: NotificationOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OffloadPermissionManager.AndroidPermissionResult.values().length];
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NotificationOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Object systemService = this.context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.nm = (NotificationManager) systemService;
        this.store = new ScheduledNotificationStore(this.context);
        ensureChannel();
    }

    private final void ensureChannel() {
        if (channelCreated) {
            return;
        }
        this.nm.createNotificationChannel(new NotificationChannel("minis_agent_notifications", CHANNEL_NAME, 3));
        channelCreated = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), SetsKt.setOf("all"));
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        try {
            String sub = (String) CollectionsKt.firstOrNull((List) args.getPositional());
            if (sub == null) {
                sub = "list";
            }
            switch (sub.hashCode()) {
                case -1367724422:
                    return !sub.equals("cancel") ? new NativeOffloadResult(2, "android-notification: unknown subcommand '" + sub + "'\nandroid-notification — send / schedule / list / cancel notifications\n                              (mirrors apple-notification)\n\nUsage:\n  android-notification schedule --title T --body B [--after SECS | --at ISO]\n                                       (alias: send — same flags)\n  android-notification                  Same as `list` (default subcommand)\n  android-notification list [--max N]   Active (already-delivered)\n  android-notification pending          Scheduled but not yet fired\n  android-notification cancel --id <id>\n  android-notification cancel --all\n  android-notification clear            Cancel all delivered (legacy)\n  android-notification settings         Authorization + channel state\n\nExamples:\n  android-notification schedule --title \"Reminder\" --body \"Standup\" --after 300\n  android-notification schedule --title \"Meeting\" --body \"...\" --at 2026-04-26T15:00:00\n  android-notification cancel --id <id-from-pending>\n\nNotes:\n  - schedule/send triggers a system permission prompt on Android 13+\n    if POST_NOTIFICATIONS has not been granted yet.\n  - --after / --at use AlarmManager.setExactAndAllowWhileIdle so they\n    fire reliably even in Doze. Requires SCHEDULE_EXACT_ALARM on\n    Android 14+ (settings reports schedule_exact_allowed).\n  - list needs Notification access (Settings → Apps → Special app\n    access → Notification access → Minis). First list call opens it.\n") : handleCancel(args);
                case -697920873:
                    if (!sub.equals("schedule")) {
                    }
                    return handleSend(args);
                case -682587753:
                    if (sub.equals("pending")) {
                        return handlePending(args);
                    }
                case 3322014:
                    if (sub.equals("list")) {
                        return handleList(args);
                    }
                case 3526536:
                    if (sub.equals("send")) {
                        return handleSend(args);
                    }
                case 94746189:
                    if (sub.equals("clear")) {
                        this.nm.cancelAll();
                        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody("All notifications cleared.", args) + StringUtils.LF);
                    }
                case 1434631203:
                    if (sub.equals(Routes.SETTINGS)) {
                        return handleSettings(args);
                    }
                default:
            }
        } catch (SecurityException e) {
            String body = new JSONObject().put("error", "notification_denied").put("message", "Notification post denied: " + e.getMessage()).toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(77, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        } catch (Throwable e2) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + e2.getMessage());
            JSONObject jSONObjectPut = new JSONObject().put("error", "notification_failed");
            String message = e2.getMessage();
            if (message == null) {
                message = "unknown";
            }
            String body2 = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
        }
    }

    private final NativeOffloadResult handleSend(OffloadArgs args) throws JSONException {
        String title = args.get(ChatSearchUnits.TITLE);
        if (title == null) {
            return new NativeOffloadResult(2, "android-notification send: --title is required\n");
        }
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this.context, "android.permission.POST_NOTIFICATIONS") != 0) {
            OffloadPermissionManager.AndroidPermissionResult result = (OffloadPermissionManager.AndroidPermissionResult) BuildersKt__BuildersKt.runBlocking$default(null, new NotificationOffloadHandler$handleSend$result$1(this, null), 1, null);
            switch (WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
                case 1:
                    break;
                case 2:
                    OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                    String string = new JSONObject().put("error", "permission_denied").put("message", "The user declined the notification permission.").toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return new NativeOffloadResult(77, offloadOutput.formatBody(string, args) + StringUtils.LF);
                case 3:
                    OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                    String string2 = new JSONObject().put("error", "timeout").put("message", "Timed out waiting for the user to respond to the notification permission prompt.").toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    return new NativeOffloadResult(77, offloadOutput2.formatBody(string2, args) + StringUtils.LF);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        String str = args.get(ChatSearchUnits.BODY);
        if (str == null) {
            str = "";
        }
        String body = str;
        Integer afterSec = args.getInt("after");
        String atStr = args.get(MainScreenWatch.KEY_AT);
        if (afterSec != null || atStr != null) {
            return scheduleDeferred(title, body, afterSec, atStr, args);
        }
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        int notifId = id.hashCode() & Integer.MAX_VALUE;
        Notification n = new NotificationCompat.Builder(this.context, "minis_agent_notifications").setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_omega).setContentTitle(title).setContentText(body).setAutoCancel(true).setContentIntent(ScheduledNotificationReceiver.INSTANCE.contentIntentFor(this.context, notifId)).build();
        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
        this.nm.notify(notifId, n);
        if (MinisNotificationListenerService.INSTANCE.isEnabled(this.context) && MinisNotificationListenerService.INSTANCE.isConnected()) {
            MinisNotificationListenerService.Companion companion = MinisNotificationListenerService.INSTANCE;
            String packageName = this.context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            boolean seen = MinisNotificationListenerService.Companion.awaitPosted$default(companion, packageName, notifId, 0L, 4, null);
            if (!seen) {
                AppLogger.INSTANCE.warning(TAG, "listener did not observe posted id=" + notifId + " within timeout — list may not see it immediately");
            }
        }
        AppLogger.INSTANCE.info(TAG, "send (immediate): id=" + id + " title='" + title + "'");
        String oemHint = (OsCompat.INSTANCE.isHuawei() || OsCompat.INSTANCE.isXiaomi()) ? "On " + OsCompat.INSTANCE.oemLabel() + ", banner notifications may be disabled by default — the user can enable them in Settings → Notifications for Minis." : null;
        JSONObject data = new JSONObject().put("id", id).put(ChatSearchUnits.TITLE, title).put(ChatSearchUnits.BODY, body).put("scheduled", "immediate");
        if (oemHint != null) {
            data.put("oem_hint", oemHint);
        }
        OffloadOutput offloadOutput3 = OffloadOutput.INSTANCE;
        String string3 = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput3.formatBody(string3, args) + StringUtils.LF);
    }

    private final NativeOffloadResult scheduleDeferred(String title, String body, Integer afterSec, String atStr, OffloadArgs args) throws JSONException {
        long triggerAtMs;
        if (afterSec != null) {
            if (afterSec.intValue() <= 0) {
                return new NativeOffloadResult(2, "android-notification: --after must be positive\n");
            }
            triggerAtMs = System.currentTimeMillis() + (((long) afterSec.intValue()) * 1000);
        } else if (atStr != null) {
            Long iso = parseIso(atStr);
            if (iso == null) {
                return new NativeOffloadResult(2, "android-notification: invalid --at '" + atStr + "' (use ISO 8601)\n");
            }
            triggerAtMs = iso.longValue();
        } else {
            return new NativeOffloadResult(2, "android-notification: --after or --at is required\n");
        }
        if (triggerAtMs <= System.currentTimeMillis()) {
            return new NativeOffloadResult(2, "android-notification: trigger time is in the past\n");
        }
        String id = args.get("id");
        if (id == null) {
            id = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        }
        int requestCode = id.hashCode() & Integer.MAX_VALUE;
        Intent $this$scheduleDeferred_u24lambda_u240 = new Intent(this.context, (Class<?>) ScheduledNotificationReceiver.class);
        $this$scheduleDeferred_u24lambda_u240.putExtra(ScheduledNotificationReceiver.EXTRA_ID, id);
        $this$scheduleDeferred_u24lambda_u240.putExtra(ScheduledNotificationReceiver.EXTRA_TITLE, title);
        $this$scheduleDeferred_u24lambda_u240.putExtra(ScheduledNotificationReceiver.EXTRA_BODY, body);
        PendingIntent pi = PendingIntent.getBroadcast(this.context, requestCode, $this$scheduleDeferred_u24lambda_u240, 201326592);
        Object systemService = this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager am = (AlarmManager) systemService;
        try {
            am.setExactAndAllowWhileIdle(0, triggerAtMs, pi);
            JSONObject entry = new JSONObject().put("id", id).put(ChatSearchUnits.TITLE, title).put(ChatSearchUnits.BODY, body).put("trigger_at_ms", triggerAtMs).put(ScheduledTaskManager.EXTRA_TRIGGER_AT, formatIso(triggerAtMs)).put("request_code", requestCode);
            ScheduledNotificationStore scheduledNotificationStore = this.store;
            Intrinsics.checkNotNull(entry);
            scheduledNotificationStore.add(entry);
            AppLogger.INSTANCE.info(TAG, "schedule: id=" + id + " title='" + title + "' trigger=" + formatIso(triggerAtMs));
            JSONObject data = new JSONObject().put("id", id).put(ChatSearchUnits.TITLE, title).put(ChatSearchUnits.BODY, body).put("scheduled", formatIso(triggerAtMs));
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = data.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
        } catch (SecurityException e) {
            String errBody = new JSONObject().put("error", "exact_alarm_denied").put("message", "Exact alarms blocked. On Android 14+ grant 'Alarms & reminders' in Settings; on Xiaomi/Huawei/Oppo/OnePlus/Vivo also enable autostart and disable battery optimization. Underlying: " + e.getMessage()).toString();
            Intrinsics.checkNotNullExpressionValue(errBody, "toString(...)");
            return new NativeOffloadResult(77, OffloadOutput.INSTANCE.formatBody(errBody, args) + StringUtils.LF);
        }
    }

    private final NativeOffloadResult handleCancel(OffloadArgs args) throws JSONException {
        if (!args.hasFlag("all")) {
            String id = args.get("id");
            if (id == null) {
                return new NativeOffloadResult(2, "android-notification cancel: --id <id> or --all is required\n");
            }
            JSONObject entry = this.store.get(id);
            if (entry != null) {
                cancelAlarmFor(id, entry.optInt("request_code"));
                this.store.remove(id);
            }
            int notifId = id.hashCode() & Integer.MAX_VALUE;
            this.nm.cancel(notifId);
            AppLogger.INSTANCE.info(TAG, "cancel: id=" + id + " pending=" + (entry != null));
            JSONObject data = new JSONObject().put(RemoteStatus.CANCELLED, id).put("was_pending", entry != null);
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = data.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
        }
        JSONArray all = this.store.loadAll();
        int n = 0;
        int length = all.length();
        for (int i = 0; i < length; i++) {
            JSONObject o = all.getJSONObject(i);
            String strOptString = o.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            cancelAlarmFor(strOptString, o.optInt("request_code"));
            n++;
        }
        this.store.clear();
        this.nm.cancelAll();
        AppLogger.INSTANCE.info(TAG, "cancel --all: pending=" + n);
        JSONObject data2 = new JSONObject().put(RemoteStatus.CANCELLED, "all").put("pending_cleared", n);
        OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
        String string2 = data2.toString(2);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput2.formatBody(string2, args) + StringUtils.LF);
    }

    private final void cancelAlarmFor(String id, int requestCode) {
        Intent intent = new Intent(this.context, (Class<?>) ScheduledNotificationReceiver.class);
        intent.putExtra(ScheduledNotificationReceiver.EXTRA_ID, id);
        PendingIntent pi = PendingIntent.getBroadcast(this.context, requestCode, intent, 201326592);
        Object systemService = this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager am = (AlarmManager) systemService;
        am.cancel(pi);
        pi.cancel();
    }

    private final NativeOffloadResult handlePending(OffloadArgs args) throws JSONException {
        this.store.sweepExpired();
        JSONArray all = this.store.loadAll();
        JSONObject out = new JSONObject().put("notifications", all).put("count", all.length());
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = out.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    private final NativeOffloadResult handleSettings(OffloadArgs args) throws JSONException {
        boolean canPost = NotificationManagerCompat.from(this.context).areNotificationsEnabled();
        String authStatus = canPost ? "authorized" : "denied";
        JSONObject data = new JSONObject().put("authorization_status", authStatus).put("can_post", canPost).put("alert_enabled", canPost).put("sound_enabled", canPost).put("badge_enabled", canPost).put("lock_screen_enabled", canPost).put("notification_center_enabled", canPost).put("critical_alert_enabled", false);
        NotificationChannel channel = this.nm.getNotificationChannel("minis_agent_notifications");
        data.put("channel_id", "minis_agent_notifications");
        data.put("channel_importance", channel != null ? channel.getImportance() : -1);
        boolean canSchedule = true;
        data.put("channel_enabled", (channel == null || channel.getImportance() == 0) ? false : true);
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService = this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            AlarmManager am = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
            if (am != null) {
                try {
                    if (!am.canScheduleExactAlarms()) {
                        canSchedule = false;
                    }
                } catch (Throwable th) {
                    canSchedule = false;
                }
            } else {
                canSchedule = false;
            }
            data.put("schedule_exact_allowed", canSchedule);
        }
        data.put("listener_access", MinisNotificationListenerService.INSTANCE.isEnabled(this.context));
        AppLogger.INSTANCE.info(TAG, "settings: can_post=" + canPost + " listener=" + MinisNotificationListenerService.INSTANCE.isEnabled(this.context));
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    private final String formatIso(long ms) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US);
        String str = sdf.format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0060 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Long parseIso(String s) {
        List patterns = CollectionsKt.listOf((Object[]) new String[]{"yyyy-MM-dd'T'HH:mm:ssXXX", "yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd'T'HH:mm"});
        Iterator it = patterns.iterator();
        while (true) {
            Long lValueOf = null;
            if (!it.hasNext()) {
                return null;
            }
            String pat = (String) it.next();
            SimpleDateFormat sdf = new SimpleDateFormat(pat, Locale.US);
            sdf.setTimeZone(StringsKt.endsWith$default(pat, "'Z'", false, 2, (Object) null) ? TimeZone.getTimeZone("UTC") : TimeZone.getDefault());
            Date date = sdf.parse(s);
            if (date != null) {
                lValueOf = Long.valueOf(date.getTime());
            }
            return lValueOf;
        }
    }

    private final NativeOffloadResult handleList(OffloadArgs args) throws JSONException {
        String string;
        String string2;
        Object answer$iv;
        Integer intOrNull;
        String str = null;
        if (!MinisNotificationListenerService.INSTANCE.isEnabled(this.context)) {
            OffloadPermissionManager.AndroidPermissionResult result = (OffloadPermissionManager.AndroidPermissionResult) BuildersKt__BuildersKt.runBlocking$default(null, new NotificationOffloadHandler$handleList$result$1(this, null), 1, null);
            switch (WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
                case 1:
                    break;
                case 2:
                    OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                    String string3 = new JSONObject().put("error", "notification_access_not_granted").put("message", "The user declined to grant Notification access.").toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    return new NativeOffloadResult(77, offloadOutput.formatBody(string3, args) + StringUtils.LF);
                case 3:
                    OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                    String string4 = new JSONObject().put("error", "timeout").put("message", "Timed out waiting for the user to enable Notification access.").toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                    return new NativeOffloadResult(77, offloadOutput2.formatBody(string4, args) + StringUtils.LF);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        StatusBarNotification[] active = MinisNotificationListenerService.INSTANCE.getActiveNotifications();
        if (active == null) {
            OffloadOutput offloadOutput3 = OffloadOutput.INSTANCE;
            String string5 = new JSONObject().put("error", "listener_not_connected").put("message", "Notification listener is authorized but not yet connected. Please try again in a moment.").toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            return new NativeOffloadResult(77, offloadOutput3.formatBody(string5, args) + StringUtils.LF);
        }
        int i = 0;
        String str2 = args.get("max");
        int max = (str2 == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) ? 50 : RangesKt.coerceAtLeast(intOrNull.intValue(), 1);
        PackageManager pm = this.context.getPackageManager();
        Map appNameCache = new LinkedHashMap();
        JSONArray arr = new JSONArray();
        int i2 = 0;
        for (StatusBarNotification sbn : ArraysKt.sortedWith(active, new Comparator() { // from class: com.openminis.app.sandbox.offload.NotificationOffloadHandler$handleList$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                StatusBarNotification it = (StatusBarNotification) t2;
                StatusBarNotification it2 = (StatusBarNotification) t;
                return ComparisonsKt.compareValues(Long.valueOf(it.getPostTime()), Long.valueOf(it2.getPostTime()));
            }
        })) {
            if (i2 < max) {
                Bundle extras = sbn.getNotification().extras;
                CharSequence charSequence = extras.getCharSequence(NotificationCompat.EXTRA_TITLE);
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                String title = string;
                CharSequence charSequence2 = extras.getCharSequence(NotificationCompat.EXTRA_TEXT);
                if (charSequence2 == null || (string2 = charSequence2.toString()) == null) {
                    CharSequence charSequence3 = extras.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
                    string2 = charSequence3 != null ? charSequence3.toString() : "";
                }
                String text = string2;
                CharSequence charSequence4 = extras.getCharSequence(NotificationCompat.EXTRA_SUB_TEXT);
                String subText = charSequence4 != null ? charSequence4.toString() : str;
                String packageName = sbn.getPackageName();
                String pkg = packageName != null ? packageName : "";
                Object value$iv = appNameCache.get(pkg);
                if (value$iv == null) {
                    try {
                        answer$iv = pm.getApplicationLabel(pm.getApplicationInfo(pkg, i)).toString();
                    } catch (Throwable th) {
                        answer$iv = pkg;
                    }
                    appNameCache.put(pkg, answer$iv);
                } else {
                    answer$iv = value$iv;
                }
                String appName = (String) answer$iv;
                JSONObject obj = new JSONObject().put(MainScreenWatch.KEY_PACKAGE, pkg).put(KnowledgeIndex.APP, appName).put(ChatSearchUnits.TITLE, title).put(ChatSearchUnits.BODY, text).put("post_time", sbn.getPostTime());
                String str3 = subText;
                if (!(str3 == null || str3.length() == 0)) {
                    obj.put("subtitle", subText);
                }
                if (sbn.isOngoing()) {
                    obj.put("ongoing", true);
                }
                arr.put(obj);
                i2++;
                i = 0;
                str = null;
            } else {
                String out = new JSONObject().put("count", arr.length()).put("total_active", active.length).put("notifications", arr).toString(2);
                OffloadOutput offloadOutput4 = OffloadOutput.INSTANCE;
                Intrinsics.checkNotNull(out);
                return new NativeOffloadResult(0, offloadOutput4.formatBody(out, args) + StringUtils.LF);
            }
        }
        String out2 = new JSONObject().put("count", arr.length()).put("total_active", active.length).put("notifications", arr).toString(2);
        OffloadOutput offloadOutput5 = OffloadOutput.INSTANCE;
        Intrinsics.checkNotNull(out2);
        return new NativeOffloadResult(0, offloadOutput5.formatBody(out2, args) + StringUtils.LF);
    }
}
