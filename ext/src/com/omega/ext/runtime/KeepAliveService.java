package com.omega.ext.runtime;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.os.IBinder;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 后台常驻（前台服务 + 常驻通知）。只在「后台常驻」打开时运行。
 * 网络恢复时把排队的联网任务广播出去（action = checkpoint 里登记的 resumeAction），由执行方接着跑。
 */
public class KeepAliveService extends Service {
    public static final String CH = "omega_keepalive";
    private ConnectivityManager.NetworkCallback cb;

    public static void setEnabled(Context c, boolean on) {
        c.getSharedPreferences("omega_ext", 0).edit().putBoolean("keepalive", on).apply();
        Intent i = new Intent(c, KeepAliveService.class);
        if (on) {
            if (Build.VERSION.SDK_INT >= 26) c.startForegroundService(i); else c.startService(i);
        } else c.stopService(i);
    }

    public static boolean enabled(Context c) { return c.getSharedPreferences("omega_ext", 0).getBoolean("keepalive", false); }

    @Override public void onCreate() {
        super.onCreate();
        NotificationManager nm = getSystemService(NotificationManager.class);
        if (Build.VERSION.SDK_INT >= 26) nm.createNotificationChannel(new NotificationChannel(CH, "omega 后台", NotificationManager.IMPORTANCE_MIN));
        Notification n = new Notification.Builder(this, CH).setSmallIcon(android.R.drawable.stat_notify_sync_noanim)
                .setContentTitle("omega 在后台").setContentText("断点续跑已开启").setOngoing(true).build();
        if (Build.VERSION.SDK_INT >= 34) startForeground(7101, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);
        else startForeground(7101, n);
        ConnectivityManager cm = getSystemService(ConnectivityManager.class);
        cb = new ConnectivityManager.NetworkCallback() {
            @Override public void onAvailable(Network network) { resumeQueued(); }
        };
        try { cm.registerDefaultNetworkCallback(cb); } catch (Exception ignored) {}
        resumeQueued();
    }

    private void resumeQueued() {
        JSONArray p = Checkpoints.pending(this);
        for (int i = 0; i < p.length(); i++) {
            JSONObject t = p.optJSONObject(i);
            String action = t.optString("action");
            if (action.isEmpty()) continue;
            sendBroadcast(new Intent(action).setPackage(getPackageName()).putExtra("taskId", t.optString("id"))
                    .putExtra("done", t.optInt("done")).putExtra("state", t.optJSONObject("state") == null ? "{}" : t.optJSONObject("state").toString()));
        }
    }

    @Override public int onStartCommand(Intent i, int f, int id) { return START_STICKY; }

    @Override public void onDestroy() {
        try { getSystemService(ConnectivityManager.class).unregisterNetworkCallback(cb); } catch (Exception ignored) {}
        super.onDestroy();
    }

    @Override public IBinder onBind(Intent i) { return null; }
}
