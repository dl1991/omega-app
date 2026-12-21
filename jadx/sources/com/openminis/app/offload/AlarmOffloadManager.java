package com.openminis.app.offload;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.logging.AppLogger;
import java.util.Arrays;
import java.util.Calendar;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AlarmOffloadManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0002J&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0014J\u0006\u0010\u001a\u001a\u00020\u0011J\u0006\u0010\u001b\u001a\u00020\u0014J\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0011J\u000e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011J\u0006\u0010\u001f\u001a\u00020\u0014J \u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006-"}, d2 = {"Lcom/openminis/app/offload/AlarmOffloadManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "alarmManager", "Landroid/app/AlarmManager;", "notificationManager", "Landroid/app/NotificationManager;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "createNotificationChannel", "", "scheduleAlarm", "", "label", "hour", "", "minute", "repeatMode", "Lcom/openminis/app/offload/RepeatMode;", "scheduleTimer", "durationSec", "listAlarms", "sweepExpiredOnce", "onAlarmFired", "alarmId", "cancelAlarm", "cancelAllAlarms", "buildPendingIntent", "Landroid/app/PendingIntent;", "id", "requestCode", "skipToNextWeekday", "cal", "Ljava/util/Calendar;", "loadAlarms", "Lorg/json/JSONArray;", "persistAlarm", "entry", "Lorg/json/JSONObject;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlarmOffloadManager {
    public static final String CHANNEL_ID = "minis_alarms";
    private static final String CHANNEL_NAME = "Omega Alarms & Timers";
    public static final String EXTRA_ALARM_ID = "alarm_id";
    public static final String EXTRA_ALARM_LABEL = "alarm_label";
    private static final String KEY_ALARMS = "alarms_json";
    private static final String PREFS_NAME = "minis_alarms_prefs";
    private static final String TAG = "AlarmOffloadManager";
    private final AlarmManager alarmManager;
    private final Context context;
    private final NotificationManager notificationManager;
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AlarmOffloadManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RepeatMode.values().length];
            try {
                iArr[RepeatMode.ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RepeatMode.DAILY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RepeatMode.WEEKDAYS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AlarmOffloadManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Object systemService = this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        this.alarmManager = (AlarmManager) systemService;
        Object systemService2 = this.context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
        this.notificationManager = (NotificationManager) systemService2;
        this.prefs = this.context.getSharedPreferences(PREFS_NAME, 0);
        createNotificationChannel();
    }

    private final void createNotificationChannel() {
        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 4);
        channel.setDescription("Alarms and timers scheduled by the Omega agent");
        channel.enableVibration(true);
        this.notificationManager.createNotificationChannel(channel);
    }

    public final String scheduleAlarm(String label, int hour, int minute, RepeatMode repeatMode) throws JSONException {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        int requestCode = id.hashCode() & Integer.MAX_VALUE;
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, hour);
        calendar.set(12, minute);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.before(Calendar.getInstance())) {
            calendar.add(6, 1);
        }
        PendingIntent pendingIntent = buildPendingIntent(id, requestCode, label);
        try {
            switch (WhenMappings.$EnumSwitchMapping$0[repeatMode.ordinal()]) {
                case 1:
                    this.alarmManager.setExactAndAllowWhileIdle(0, calendar.getTimeInMillis(), pendingIntent);
                    break;
                case 2:
                    this.alarmManager.setRepeating(0, calendar.getTimeInMillis(), 86400000L, pendingIntent);
                    break;
                case 3:
                    Intrinsics.checkNotNull(calendar);
                    skipToNextWeekday(calendar);
                    this.alarmManager.setExactAndAllowWhileIdle(0, calendar.getTimeInMillis(), pendingIntent);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            JSONObject $this$scheduleAlarm_u24lambda_u242 = new JSONObject();
            $this$scheduleAlarm_u24lambda_u242.put("id", id);
            $this$scheduleAlarm_u24lambda_u242.put("requestCode", requestCode);
            $this$scheduleAlarm_u24lambda_u242.put("label", label);
            $this$scheduleAlarm_u24lambda_u242.put("hour", hour);
            $this$scheduleAlarm_u24lambda_u242.put("minute", minute);
            $this$scheduleAlarm_u24lambda_u242.put("repeatMode", repeatMode.name());
            $this$scheduleAlarm_u24lambda_u242.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, NotificationCompat.CATEGORY_ALARM);
            $this$scheduleAlarm_u24lambda_u242.put("triggerAtMs", calendar.getTimeInMillis());
            persistAlarm($this$scheduleAlarm_u24lambda_u242);
            String timeStr = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hour), Integer.valueOf(minute)}, 2));
            Intrinsics.checkNotNullExpressionValue(timeStr, "format(...)");
            return "Alarm scheduled: \"" + label + "\" at " + timeStr + " (" + repeatMode + ") [id=" + id + "]";
        } catch (SecurityException e) {
            AppLogger.INSTANCE.error(TAG, "Cannot schedule exact alarm – missing SCHEDULE_EXACT_ALARM permission: " + e.getMessage());
            return "Error: exact alarm permission not granted. Please allow exact alarms in system settings.";
        }
    }

    public final String scheduleTimer(String label, int durationSec) throws JSONException {
        Intrinsics.checkNotNullParameter(label, "label");
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        int requestCode = id.hashCode() & Integer.MAX_VALUE;
        long triggerAt = System.currentTimeMillis() + (((long) durationSec) * 1000);
        PendingIntent pendingIntent = buildPendingIntent(id, requestCode, label);
        try {
            this.alarmManager.setExactAndAllowWhileIdle(0, triggerAt, pendingIntent);
            JSONObject $this$scheduleTimer_u24lambda_u243 = new JSONObject();
            $this$scheduleTimer_u24lambda_u243.put("id", id);
            $this$scheduleTimer_u24lambda_u243.put("requestCode", requestCode);
            $this$scheduleTimer_u24lambda_u243.put("label", label);
            $this$scheduleTimer_u24lambda_u243.put("durationSec", durationSec);
            $this$scheduleTimer_u24lambda_u243.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "timer");
            $this$scheduleTimer_u24lambda_u243.put("triggerAtMs", triggerAt);
            persistAlarm($this$scheduleTimer_u24lambda_u243);
            return "Timer scheduled: \"" + label + "\" in " + durationSec + "s [id=" + id + "]";
        } catch (SecurityException e) {
            AppLogger.INSTANCE.error(TAG, "Cannot schedule exact alarm: " + e.getMessage());
            return "Error: exact alarm permission not granted.";
        }
    }

    public final String listAlarms() throws JSONException {
        sweepExpiredOnce();
        JSONArray alarms = loadAlarms();
        if (alarms.length() == 0) {
            return "No active alarms or timers.";
        }
        long now = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("Active alarms/timers (" + alarms.length() + "):\n");
        int length = alarms.length();
        for (int i = 0; i < length; i++) {
            JSONObject a = alarms.getJSONObject(i);
            sb.append("  - [" + a.getString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY) + "] \"" + a.getString("label") + "\" id=" + a.getString("id"));
            if (a.has("hour")) {
                String str = String.format(" at %02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(a.getInt("hour")), Integer.valueOf(a.getInt("minute"))}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append(" (" + a.optString("repeatMode", "ONCE") + ")");
            } else if (a.has("durationSec")) {
                sb.append(" duration=" + a.getInt("durationSec") + "s");
            }
            long triggerAt = a.optLong("triggerAtMs", 0L);
            String mode = a.optString("repeatMode", "ONCE");
            boolean z = false;
            boolean nonRepeating = Intrinsics.areEqual(a.getString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "timer") || Intrinsics.areEqual(mode, "ONCE");
            if (nonRepeating) {
                if (1 <= triggerAt && triggerAt <= now) {
                    z = true;
                }
                if (z) {
                    sb.append(" [expired]");
                }
            }
            sb.append(StringUtils.LF);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trimEnd((CharSequence) string).toString();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    public final int sweepExpiredOnce() throws JSONException {
        JSONArray alarms = loadAlarms();
        if (alarms.length() == 0) {
            return 0;
        }
        long now = System.currentTimeMillis();
        JSONArray kept = new JSONArray();
        int removed = 0;
        int length = alarms.length();
        for (int i = 0; i < length; i++) {
            JSONObject a = alarms.getJSONObject(i);
            String mode = a.optString("repeatMode", "ONCE");
            boolean nonRepeating = Intrinsics.areEqual(a.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "timer") || Intrinsics.areEqual(mode, "ONCE");
            long triggerAt = a.optLong("triggerAtMs", 0L);
            if (!nonRepeating) {
                kept.put(a);
            } else if (1 <= triggerAt && triggerAt <= now) {
                removed++;
            } else {
                kept.put(a);
            }
        }
        if (removed > 0) {
            this.prefs.edit().putString(KEY_ALARMS, kept.toString()).apply();
            AppLogger.INSTANCE.info(TAG, "swept " + removed + " expired ONCE alarm(s)/timer(s)");
        }
        return removed;
    }

    public final void onAlarmFired(String alarmId) throws JSONException {
        Intrinsics.checkNotNullParameter(alarmId, "alarmId");
        JSONArray alarms = loadAlarms();
        int length = alarms.length();
        for (int i = 0; i < length; i++) {
            JSONObject a = alarms.getJSONObject(i);
            if (Intrinsics.areEqual(a.optString("id"), alarmId)) {
                String mode = a.optString("repeatMode", "ONCE");
                boolean nonRepeating = Intrinsics.areEqual(a.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "timer") || Intrinsics.areEqual(mode, "ONCE");
                if (!nonRepeating) {
                    AppLogger.INSTANCE.info(TAG, "alarm id=" + alarmId + " mode=" + mode + " fired — keeping entry (repeats)");
                    return;
                }
                alarms.remove(i);
                this.prefs.edit().putString(KEY_ALARMS, alarms.toString()).apply();
                AppLogger.INSTANCE.info(TAG, "alarm id=" + alarmId + " mode=" + mode + " fired — removed from prefs");
                return;
            }
        }
        AppLogger.INSTANCE.warning(TAG, "alarm id=" + alarmId + " fired but no matching prefs entry");
    }

    public final String cancelAlarm(String alarmId) throws JSONException {
        Intrinsics.checkNotNullParameter(alarmId, "alarmId");
        JSONArray alarms = loadAlarms();
        boolean found = false;
        int length = alarms.length();
        for (int i = 0; i < length; i++) {
            JSONObject a = alarms.getJSONObject(i);
            if (Intrinsics.areEqual(a.getString("id"), alarmId)) {
                int requestCode = a.getInt("requestCode");
                String label = a.getString("label");
                Intrinsics.checkNotNull(label);
                PendingIntent pi = buildPendingIntent(alarmId, requestCode, label);
                this.alarmManager.cancel(pi);
                pi.cancel();
                alarms.remove(i);
                found = true;
                break;
            }
        }
        if (!found) {
            return "Error: no alarm found with id=" + alarmId;
        }
        this.prefs.edit().putString(KEY_ALARMS, alarms.toString()).apply();
        return "Alarm cancelled: id=" + alarmId;
    }

    public final int cancelAllAlarms() throws JSONException {
        JSONArray alarms = loadAlarms();
        int n = alarms.length();
        for (int i = 0; i < n; i++) {
            JSONObject a = alarms.getJSONObject(i);
            String id = a.optString("id");
            int requestCode = a.optInt("requestCode");
            String label = a.optString("label", "Alarm");
            Intrinsics.checkNotNull(id);
            if (!(id.length() == 0) && requestCode != 0) {
                Intrinsics.checkNotNull(label);
                PendingIntent pi = buildPendingIntent(id, requestCode, label);
                this.alarmManager.cancel(pi);
                pi.cancel();
            }
        }
        this.prefs.edit().remove(KEY_ALARMS).apply();
        return n;
    }

    private final PendingIntent buildPendingIntent(String id, int requestCode, String label) {
        Intent intent = new Intent(this.context, (Class<?>) AlarmReceiver.class);
        intent.putExtra(EXTRA_ALARM_ID, id);
        intent.putExtra(EXTRA_ALARM_LABEL, label);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.context, requestCode, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    private final void skipToNextWeekday(Calendar cal) {
        while (true) {
            int dow = cal.get(7);
            if (dow == 7 || dow == 1) {
                cal.add(6, 1);
            } else {
                return;
            }
        }
    }

    private final JSONArray loadAlarms() {
        String raw = this.prefs.getString(KEY_ALARMS, null);
        if (raw == null) {
            return new JSONArray();
        }
        try {
            return new JSONArray(raw);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    private final void persistAlarm(JSONObject entry) {
        JSONArray alarms = loadAlarms();
        alarms.put(entry);
        this.prefs.edit().putString(KEY_ALARMS, alarms.toString()).apply();
    }
}
