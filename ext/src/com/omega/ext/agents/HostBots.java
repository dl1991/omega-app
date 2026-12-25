package com.omega.ext.agents;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * 只读原版智能体列表：provider.db 表 provider_config_meta，key = sub_agents_json（见 ProviderConfigMetaKeys）。
 * 只读打开，不写原版数据库；原版的名字、角色设定（instructions）仍由原版自己的编辑页维护。
 */
public final class HostBots {
    public static final class Bot {
        public String id, name, description, instructions;
        public boolean builtIn;
    }

    private HostBots() {}

    public static List<Bot> list(Context c) {
        List<Bot> out = new ArrayList<>();
        File db = c.getDatabasePath("provider.db");
        if (!db.exists()) return out;
        SQLiteDatabase d = null;
        Cursor cur = null;
        try {
            d = SQLiteDatabase.openDatabase(db.getPath(), null, SQLiteDatabase.OPEN_READONLY);
            cur = d.rawQuery("SELECT value FROM provider_config_meta WHERE `key`=?", new String[]{"sub_agents_json"});
            if (cur.moveToFirst()) {
                String raw = cur.getString(0);
                JSONArray arr = raw == null ? new JSONArray() : new JSONArray(raw);
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject o = arr.optJSONObject(i);
                    if (o == null) continue;
                    Bot b = new Bot();
                    b.id = o.optString("id");
                    b.name = o.optString("name");
                    b.description = o.optString("description");
                    b.instructions = o.optString("instructions");
                    b.builtIn = o.optBoolean("isBuiltIn", false);
                    if (!b.id.isEmpty()) out.add(b);
                }
            }
        } catch (Exception ignored) {
        } finally {
            if (cur != null) cur.close();
            if (d != null) d.close();
        }
        return out;
    }
}
