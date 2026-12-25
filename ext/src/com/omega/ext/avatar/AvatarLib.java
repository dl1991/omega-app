package com.omega.ext.avatar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * 形象库：三套毛绒（assets/omega/avatars/v1|v2|v3/1..5.png）+ 生成/上传的（filesDir/omega/avatars/custom/*.png）。
 * 每个形象的表情状态图：assets/omega/avatars/states/&lt;key&gt;_&lt;state&gt;.png；没有某状态图时用待机图 + 动效表达。
 */
public final class AvatarLib {
    public static final String[] STYLES = {"v1", "v2", "v3"};
    public static final String[] STYLE_NAMES = {"毛毡几何", "长绒小怪", "毛毡小怪"};
    public static final String[] STATES = {"idle", "listen", "think", "speak", "done", "fail", "sleep"};
    public static final String[] STATE_NAMES = {"待机", "聆听", "思考", "播报", "完成", "失败", "休眠"};
    /** 默认给新智能体用 V3。 */
    public static final String DEFAULT_STYLE = "v3";

    private static final LruCache<String, Bitmap> CACHE = new LruCache<>(48);

    private AvatarLib() {}

    /** 形象 key，例如 "v3/1"、"custom/abc"。 */
    public static List<String> keys(Context c, String style) {
        List<String> out = new ArrayList<>();
        if ("custom".equals(style)) {
            java.io.File d = customDir(c);
            String[] fs = d.list();
            if (fs != null) for (String f : fs) if (f.endsWith(".png")) out.add("custom/" + f.substring(0, f.length() - 4));
            return out;
        }
        for (int i = 1; i <= 5; i++) out.add(style + "/" + i);
        return out;
    }

    public static java.io.File customDir(Context c) {
        java.io.File d = new java.io.File(c.getFilesDir(), "omega/avatars/custom");
        if (!d.exists()) d.mkdirs();
        return d;
    }

    public static Bitmap load(Context c, String key, String state) {
        String ck = key + "#" + state;
        Bitmap b = CACHE.get(ck);
        if (b != null) return b;
        if (!"idle".equals(state)) {
            b = asset(c, "omega/avatars/states/" + key.replace('/', '_') + "_" + state + ".png");
            if (b == null) return load(c, key, "idle");
        } else if (key.startsWith("custom/")) {
            b = BitmapFactory.decodeFile(new java.io.File(customDir(c), key.substring(7) + ".png").getPath());
        } else {
            b = asset(c, "omega/avatars/" + key + ".png");
        }
        if (b != null) CACHE.put(ck, b);
        return b;
    }

    public static boolean hasState(Context c, String key, String state) {
        try (InputStream in = c.getAssets().open("omega/avatars/states/" + key.replace('/', '_') + "_" + state + ".png")) {
            return in != null;
        } catch (Exception e) {
            return false;
        }
    }

    private static Bitmap asset(Context c, String path) {
        try (InputStream in = c.getAssets().open(path)) {
            return BitmapFactory.decodeStream(in);
        } catch (Exception e) {
            return null;
        }
    }

    public static int stateColor(String state) {
        switch (state) {
            case "listen": return 0xFF7FB2FF;
            case "think":
            case "speak": return 0xFFC9A8F5;
            case "op": return 0xFFF0C27A;
            case "done": return 0xFF9FD6A6;
            case "fail": return 0xFFF1A196;
            default: return 0;
        }
    }
}
