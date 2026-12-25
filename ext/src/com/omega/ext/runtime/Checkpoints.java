package com.omega.ext.runtime;

import android.content.Context;

import com.omega.ext.core.JsonStore;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 断点续跑（P19 左）：每个长任务每一步存档到 filesDir/omega/checkpoints.json。
 * 任务执行方：start → step(i, state) …… → finish；App 被杀/重启后 KeepAliveService 读 pending() 交回执行方续跑。
 * needsNet=true 的任务在离线时排队，网络回来由 KeepAliveService 触发续跑。
 */
public final class Checkpoints {
    private Checkpoints() {}

    public static synchronized void start(Context c, String taskId, String title, int totalSteps, boolean needsNet, String resumeAction) {
        put(c, taskId, obj(taskId, title, totalSteps, needsNet, resumeAction));
    }

    public static synchronized void step(Context c, String taskId, int done, JSONObject state) {
        JSONObject all = JsonStore.readObj(c, "checkpoints");
        JSONObject t = all.optJSONObject(taskId);
        if (t == null) return;
        try {
            t.put("done", done).put("state", state == null ? new JSONObject() : state).put("t", System.currentTimeMillis());
            all.put(taskId, t);
            JsonStore.write(c, "checkpoints", all);
        } catch (Exception ignored) {}
    }

    public static synchronized void finish(Context c, String taskId) {
        JSONObject all = JsonStore.readObj(c, "checkpoints");
        all.remove(taskId);
        JsonStore.write(c, "checkpoints", all);
    }

    public static JSONArray pending(Context c) {
        JSONObject all = JsonStore.readObj(c, "checkpoints");
        JSONArray a = new JSONArray();
        java.util.Iterator<String> it = all.keys();
        while (it.hasNext()) a.put(all.optJSONObject(it.next()));
        return a;
    }

    private static JSONObject obj(String id, String title, int total, boolean net, String action) {
        try {
            return new JSONObject().put("id", id).put("title", title).put("total", total).put("done", 0)
                    .put("net", net).put("action", action == null ? "" : action).put("t", System.currentTimeMillis());
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    private static void put(Context c, String id, JSONObject o) {
        JSONObject all = JsonStore.readObj(c, "checkpoints");
        try { all.put(id, o); } catch (Exception ignored) {}
        JsonStore.write(c, "checkpoints", all);
    }
}
