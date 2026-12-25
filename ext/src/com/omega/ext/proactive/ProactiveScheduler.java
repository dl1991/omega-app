package com.omega.ext.proactive;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;

import com.omega.ext.core.JsonStore;
import com.omega.ext.runtime.Checkpoints;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Calendar;
import java.util.Random;

/**
 * 主动巡检节奏（P16）：下次巡检 = 现在 + 2~4 小时随机（不扎堆在整点）；安静时段 23:00–8:00 只记不打扰。
 * 每次巡检：
 *  1. 发应用内广播 com.omega.ext.PATROL（执行方可挂：找机会、看进度、跟进没做完的）
 *  2. 有中断的任务 → 一条通知「N 个任务没做完」，点开进「后台与续跑」
 *  3. 记巡检日志 omega/patrol.jsonl（「今天巡检 N 次」从这里数）
 * 开机后由 Receiver 重新排期（BOOT_COMPLETED）。
 */
public final class ProactiveScheduler extends BroadcastReceiver {
    public static final String ACTION = "com.omega.ext.PATROL_TICK";
    public static final String PATROL = "com.omega.ext.PATROL";
    private static final String CH = "omega_proactive";

    public static boolean enabled(Context c) { return c.getSharedPreferences("omega_ext", 0).getBoolean("patrol", true); }

    public static void setEnabled(Context c, boolean on) {
        c.getSharedPreferences("omega_ext", 0).edit().putBoolean("patrol", on).apply();
        if (on) scheduleNext(c); else cancel(c);
    }

    public static void ensureScheduled(Context c) {
        if (!enabled(c)) return;
        long next = c.getSharedPreferences("omega_ext", 0).getLong("patrol_next", 0);
        if (next < System.currentTimeMillis()) scheduleNext(c);
    }

    private static PendingIntent pi(Context c) {
        return PendingIntent.getBroadcast(c, 7201, new Intent(c, ProactiveScheduler.class).setAction(ACTION),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    static void scheduleNext(Context c) {
        long delay = (2 * 60 + new Random().nextInt(121)) * 60_000L; // 120~240 分钟
        AlarmManager am = c.getSystemService(AlarmManager.class);
        am.set(AlarmManager.ELAPSED_REALTIME_WAKEUP, SystemClock.elapsedRealtime() + delay, pi(c)); // 非精确闹钟，不需要精确闹钟权限
        c.getSharedPreferences("omega_ext", 0).edit().putLong("patrol_next", System.currentTimeMillis() + delay).apply();
    }

    static void cancel(Context c) {
        c.getSystemService(AlarmManager.class).cancel(pi(c));
    }

    static boolean quiet() {
        int h = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        return h >= 23 || h < 8;
    }

    @Override public void onReceive(Context c, Intent i) {
        String a = i.getAction();
        if (Intent.ACTION_BOOT_COMPLETED.equals(a) || Intent.ACTION_MY_PACKAGE_REPLACED.equals(a)) {
            ensureScheduled(c);
            return;
        }
        if (!ACTION.equals(a) || !enabled(c)) return;
        try {
            boolean q = quiet();
            JsonStore.append(c, "patrol", new JSONObject().put("t", System.currentTimeMillis()).put("quiet", q));
            c.sendBroadcast(new Intent(PATROL).setPackage(c.getPackageName()).putExtra("quiet", q));
            JSONArray p = Checkpoints.pending(c);
            if (!q && p.length() > 0) notifyPending(c, p.length());
        } catch (Exception ignored) {
        } finally {
            scheduleNext(c);
        }
    }

    public static int patrolsToday(Context c) {
        JSONArray a = JsonStore.readLines(c, "patrol");
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0);
        long start = cal.getTimeInMillis();
        int n = 0;
        for (int k = 0; k < a.length(); k++) if (a.optJSONObject(k).optLong("t") >= start) n++;
        return n;
    }

    private static void notifyPending(Context c, int n) {
        NotificationManager nm = c.getSystemService(NotificationManager.class);
        if (Build.VERSION.SDK_INT >= 26) nm.createNotificationChannel(new NotificationChannel(CH, "omega 主动提醒", NotificationManager.IMPORTANCE_DEFAULT));
        Intent open = new Intent(c, com.omega.ext.runtime.RuntimeActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        Notification no = new Notification.Builder(c, CH).setSmallIcon(android.R.drawable.ic_popup_reminder)
                .setContentTitle("omega").setContentText(n + " 个任务没做完，要接着做吗？").setAutoCancel(true)
                .setContentIntent(PendingIntent.getActivity(c, 7202, open, PendingIntent.FLAG_IMMUTABLE)).build();
        nm.notify(7202, no);
    }
}
