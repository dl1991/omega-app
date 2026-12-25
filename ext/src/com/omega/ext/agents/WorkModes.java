package com.omega.ext.agents;

import android.content.Context;

import com.omega.ext.core.JsonStore;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 工作模式（P14）：每个智能体 = 原版「角色设定」（instructions，一直带着）+ 多个工作模式，各有提示词。
 * 发给模型 = 角色设定 + 当前工作模式提示词（+ 变量替换）。数据：filesDir/omega/work_modes.json
 * {
 *   "&lt;agentId&gt;": {"active":"&lt;modeId&gt;", "modes":[{"id","name","prompt","tools":[...],"model":""}]},
 *   "_vars": {"收货地址":"..."}     // 变量值只在本机
 * }
 */
public final class WorkModes {
    public static final class Mode {
        public String id, name, prompt, model;
        public List<String> tools = new ArrayList<>();

        JSONObject json() throws Exception {
            JSONObject o = new JSONObject();
            o.put("id", id).put("name", name).put("prompt", prompt).put("model", model == null ? "" : model);
            JSONArray t = new JSONArray();
            for (String s : tools) t.put(s);
            o.put("tools", t);
            return o;
        }

        static Mode from(JSONObject o) {
            Mode m = new Mode();
            m.id = o.optString("id");
            m.name = o.optString("name");
            m.prompt = o.optString("prompt");
            m.model = o.optString("model");
            JSONArray t = o.optJSONArray("tools");
            if (t != null) for (int i = 0; i < t.length(); i++) m.tools.add(t.optString(i));
            return m;
        }
    }

    private static WorkModes inst;
    private final Context c;
    private JSONObject data;

    private WorkModes(Context c) {
        this.c = c.getApplicationContext();
        data = JsonStore.readObj(this.c, "work_modes");
    }

    public static synchronized WorkModes get(Context c) {
        if (inst == null) inst = new WorkModes(c);
        return inst;
    }

    private JSONObject agent(String id) throws Exception {
        JSONObject a = data.optJSONObject(id);
        if (a == null) {
            a = new JSONObject().put("active", "").put("modes", new JSONArray());
            data.put(id, a);
        }
        return a;
    }

    public synchronized List<Mode> modes(String agentId) {
        List<Mode> out = new ArrayList<>();
        JSONObject a = data.optJSONObject(agentId);
        if (a == null) return out;
        JSONArray arr = a.optJSONArray("modes");
        for (int i = 0; arr != null && i < arr.length(); i++) out.add(Mode.from(arr.optJSONObject(i)));
        return out;
    }

    public synchronized String activeId(String agentId) {
        JSONObject a = data.optJSONObject(agentId);
        return a == null ? "" : a.optString("active");
    }

    public synchronized Mode active(String agentId) {
        String id = activeId(agentId);
        for (Mode m : modes(agentId)) if (m.id.equals(id)) return m;
        return null;
    }

    public synchronized void setActive(String agentId, String modeId) {
        try { agent(agentId).put("active", modeId == null ? "" : modeId); save(); } catch (Exception ignored) {}
    }

    public synchronized Mode save(String agentId, Mode m) {
        try {
            if (m.id == null || m.id.isEmpty()) m.id = UUID.randomUUID().toString().substring(0, 8);
            JSONObject a = agent(agentId);
            JSONArray arr = a.optJSONArray("modes");
            JSONArray out = new JSONArray();
            boolean found = false;
            for (int i = 0; arr != null && i < arr.length(); i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o != null && m.id.equals(o.optString("id"))) { out.put(m.json()); found = true; }
                else if (o != null) out.put(o);
            }
            if (!found) out.put(m.json());
            a.put("modes", out);
            if (a.optString("active").isEmpty()) a.put("active", m.id);
            save();
        } catch (Exception ignored) {}
        return m;
    }

    public synchronized void delete(String agentId, String modeId) {
        try {
            JSONObject a = agent(agentId);
            JSONArray arr = a.optJSONArray("modes");
            JSONArray out = new JSONArray();
            for (int i = 0; arr != null && i < arr.length(); i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o != null && !modeId.equals(o.optString("id"))) out.put(o);
            }
            a.put("modes", out);
            if (modeId.equals(a.optString("active"))) a.put("active", out.length() > 0 ? out.optJSONObject(0).optString("id") : "");
            save();
        } catch (Exception ignored) {}
    }

    public synchronized JSONObject vars() {
        JSONObject v = data.optJSONObject("_vars");
        return v == null ? new JSONObject() : v;
    }

    public synchronized void setVar(String k, String v) {
        try {
            JSONObject o = vars();
            if (v == null || v.isEmpty()) o.remove(k); else o.put(k, v);
            data.put("_vars", o);
            save();
        } catch (Exception ignored) {}
    }

    /** 拼最终提示词：角色设定 + 当前模式（替换 {{变量}}）。没有模式就原样返回角色设定。 */
    public synchronized String compose(String agentId, String persona) {
        Mode m = active(agentId);
        if (m == null || m.prompt == null || m.prompt.trim().isEmpty()) return persona;
        String p = m.prompt;
        JSONObject v = vars();
        java.util.Iterator<String> it = v.keys();
        while (it.hasNext()) {
            String k = it.next();
            p = p.replace("{{" + k + "}}", v.optString(k));
        }
        StringBuilder sb = new StringBuilder();
        if (persona != null && !persona.trim().isEmpty()) sb.append(persona.trim()).append("\n\n");
        sb.append("【当前工作模式：").append(m.name).append("】\n").append(p.trim());
        return sb.toString();
    }

    /** 对话里说「X，用读论文模式」：按名字切换，返回是否切换成功。 */
    public synchronized boolean switchByName(String agentId, String name) {
        for (Mode m : modes(agentId)) {
            if (m.name.equals(name) || name.contains(m.name)) { setActive(agentId, m.id); return true; }
        }
        return false;
    }

    private void save() { JsonStore.write(c, "work_modes", data); }
}
