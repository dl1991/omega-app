package com.omega.ext.vd;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.provider.Settings;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 虚拟屏胶囊 / 流云体 的对外 API（P08 / P09）。
 * 规则：只有任务真在虚拟屏上操控 App 时才 begin；结束 finish；没在操控就不出现。
 *   begin(taskId, agentAvatarKey, "行 · 12306")   → 1 个任务：贴边小胶囊；≥2 个：团成流云体
 *   step(taskId, 4, 7, "正在选 12月28日")
 *   frame(taskId, bitmap)                          → 展开时显示实时画面（只在展开时取帧，调用方用 wantsFrames() 判断）
 *   finish(taskId, ok)
 * 用户点「我来接管 / 停止」时发广播 ACTION_TAKEOVER / ACTION_STOP（extra taskId），由执行方处理。
 */
public final class OmegaCapsule {
    public static final String ACTION_TAKEOVER = "com.omega.ext.VD_TAKEOVER";
    public static final String ACTION_STOP = "com.omega.ext.VD_STOP";

    public static final class Task {
        public String id, avatarKey, label, detail = "";
        public int step, total;
        public Bitmap frame;
        public String state = "op";
    }

    static final Map<String, Task> TASKS = new LinkedHashMap<>();
    static volatile boolean expanded;
    private static Context app;

    private OmegaCapsule() {}

    public static boolean canShow(Context c) {
        return Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(c);
    }

    public static synchronized void begin(Context c, String taskId, String avatarKey, String label) {
        app = c.getApplicationContext();
        Task t = TASKS.get(taskId);
        if (t == null) { t = new Task(); t.id = taskId; TASKS.put(taskId, t); }
        t.avatarKey = avatarKey;
        t.label = label;
        t.state = "op";
        kick();
    }

    public static synchronized void step(String taskId, int step, int total, String detail) {
        Task t = TASKS.get(taskId);
        if (t == null) return;
        t.step = step; t.total = total; t.detail = detail == null ? "" : detail;
        kick();
    }

    public static synchronized void frame(String taskId, Bitmap b) {
        Task t = TASKS.get(taskId);
        if (t == null) return;
        t.frame = b;
        if (expanded) kick();
    }

    public static boolean wantsFrames() { return expanded; }

    public static synchronized void finish(String taskId, boolean ok) {
        Task t = TASKS.get(taskId);
        if (t == null) return;
        t.state = ok ? "done" : "fail";
        kick();
        CapsuleService.H.postDelayed(() -> {
            synchronized (OmegaCapsule.class) { TASKS.remove(taskId); }
            kick();
        }, 900);
    }

    static synchronized List<Task> snapshot() { return new ArrayList<>(TASKS.values()); }

    static void kick() {
        if (app == null || !canShow(app)) return;
        app.startService(new Intent(app, CapsuleService.class));
    }
}
