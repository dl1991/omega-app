package com.omega.ext.lessons;

import android.content.Context;

import com.omega.ext.core.JsonStore;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.UUID;

/**
 * 自我进化 · 教训沉淀（P19）：filesDir/omega/lessons.json
 * 每条：id、text、source（出错/被纠正/新做法）、agent、tags、uses、state（active/off/replaced）、replacedBy、t。
 * 用法：任务开始前 Lessons.relevant(ctx, 关键词) 取相关教训拼进提示词；用到一次 markUsed。
 */
public final class Lessons {
    private Lessons() {}

    public static synchronized String add(Context c, String text, String source, String agent, String tags) {
        try {
            JSONArray a = JsonStore.readArr(c, "lessons");
            // 同样内容不重复记
            for (int i = 0; i < a.length(); i++) if (text.equals(a.optJSONObject(i).optString("text"))) return a.optJSONObject(i).optString("id");
            String id = UUID.randomUUID().toString().substring(0, 8);
            a.put(new JSONObject().put("id", id).put("text", text).put("source", source).put("agent", agent == null ? "" : agent)
                    .put("tags", tags == null ? "" : tags).put("uses", 0).put("state", "active").put("t", System.currentTimeMillis()));
            JsonStore.write(c, "lessons", a);
            return id;
        } catch (Exception e) {
            return null;
        }
    }

    public static JSONArray all(Context c) { return JsonStore.readArr(c, "lessons"); }

    public static int count(Context c) {
        int n = 0;
        JSONArray a = all(c);
        for (int i = 0; i < a.length(); i++) if ("active".equals(a.optJSONObject(i).optString("state"))) n++;
        return n;
    }

    public static synchronized void update(Context c, String id, String field, Object value) {
        try {
            JSONArray a = all(c);
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.optJSONObject(i);
                if (id.equals(o.optString("id"))) o.put(field, value);
            }
            JsonStore.write(c, "lessons", a);
        } catch (Exception ignored) {}
    }

    public static synchronized void delete(Context c, String id) {
        JSONArray a = all(c), out = new JSONArray();
        for (int i = 0; i < a.length(); i++) if (!id.equals(a.optJSONObject(i).optString("id"))) out.put(a.optJSONObject(i));
        JsonStore.write(c, "lessons", out);
    }

    public static synchronized void replace(Context c, String oldId, String newText, String source) {
        String nid = add(c, newText, source, null, null);
        update(c, oldId, "state", "replaced");
        update(c, oldId, "replacedBy", nid);
    }

    /** 关键词粗匹配（tags/正文），最多 n 条，按使用次数排序。 */
    public static String relevant(Context c, String query, int n) {
        JSONArray a = all(c);
        java.util.List<JSONObject> hits = new java.util.ArrayList<>();
        String q = query == null ? "" : query.toLowerCase();
        for (int i = 0; i < a.length(); i++) {
            JSONObject o = a.optJSONObject(i);
            if (!"active".equals(o.optString("state"))) continue;
            String tags = o.optString("tags").toLowerCase();
            boolean hit = q.isEmpty();
            for (String t : tags.split("[,，\\s]+")) if (!t.isEmpty() && q.contains(t)) hit = true;
            if (hit) hits.add(o);
        }
        java.util.Collections.sort(hits, (x, y) -> y.optInt("uses") - x.optInt("uses"));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < hits.size() && i < n; i++) sb.append("- ").append(hits.get(i).optString("text")).append('\n');
        return sb.toString();
    }

    public static void markUsed(Context c, String id) {
        JSONArray a = all(c);
        for (int i = 0; i < a.length(); i++) {
            JSONObject o = a.optJSONObject(i);
            if (id.equals(o.optString("id"))) update(c, id, "uses", o.optInt("uses") + 1);
        }
    }
}
