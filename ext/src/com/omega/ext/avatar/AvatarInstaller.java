package com.omega.ext.avatar;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;

import com.omega.ext.agents.HostBots;
import com.omega.ext.core.JsonStore;

import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/**
 * 把毛绒形象接进原版：原版 BotsPage 读 filesDir/mibot/avatars/&lt;botId&gt;.png 画头像（BotsPageKt.avatarFile）。
 * 这里只写这个文件，不改原版代码：
 *  - 原版没有头像文件的智能体：按顺序分配 V3 毛毡小怪；
 *  - 用户在形象页换了形象：覆盖写；
 *  - 用户在原版里自己导入过头像（文件存在且不是我们写的）：不动。
 */
public final class AvatarInstaller {
    private static final String MAP = "agent_avatars";

    private AvatarInstaller() {}

    public static void installAsync(final Context c) {
        new Thread(() -> {
            try { installMissing(c); } catch (Throwable t) { Log.w("OmegaExt", "avatar install", t); }
        }, "omega-avatars").start();
    }

    public static synchronized void installMissing(Context c) throws Exception {
        JSONObject map = JsonStore.readObj(c, MAP);
        List<HostBots.Bot> bots = HostBots.list(c);
        int i = 0;
        boolean changed = false;
        for (HostBots.Bot b : bots) {
            i++;
            File f = hostFile(c, b.id);
            if (f.exists() && !map.has(b.id)) continue; // 用户自己的头像，不动
            String key = map.optString(b.id, AvatarLib.DEFAULT_STYLE + "/" + (((i - 1) % 5) + 1));
            if (!f.exists()) {
                write(c, key, f);
                map.put(b.id, key);
                changed = true;
            }
        }
        if (changed) JsonStore.write(c, MAP, map);
    }

    public static String keyFor(Context c, String agentId, int fallbackIndex) {
        JSONObject map = JsonStore.readObj(c, MAP);
        return map.optString(agentId, AvatarLib.DEFAULT_STYLE + "/" + ((Math.abs(fallbackIndex) % 5) + 1));
    }

    /** 形象页保存时调用：记下选择并写进原版头像文件。 */
    public static synchronized boolean assign(Context c, String agentId, String key) {
        try {
            JSONObject map = JsonStore.readObj(c, MAP);
            map.put(agentId, key);
            JsonStore.write(c, MAP, map);
            return write(c, key, hostFile(c, agentId));
        } catch (Exception e) {
            return false;
        }
    }

    static File hostFile(Context c, String id) {
        return new File(c.getFilesDir(), "mibot/avatars/" + id + ".png");
    }

    private static boolean write(Context c, String key, File f) {
        Bitmap b = AvatarLib.load(c, key, "idle");
        if (b == null) return false;
        f.getParentFile().mkdirs();
        // 原版按 inSampleSize=4 解码并裁成圆形 36dp：写 512px 方图，原版 1/4 采样后约 128px，够 36dp 圆头像用
        int s = Math.min(b.getWidth(), b.getHeight());
        int inset = Math.round(s * 0.05f);
        Bitmap sq = Bitmap.createBitmap(b, (b.getWidth() - s) / 2 + inset, (b.getHeight() - s) / 2 + inset, s - inset * 2, s - inset * 2);
        Bitmap out = Bitmap.createScaledBitmap(sq, 512, 512, true);
        File tmp = new File(f.getPath() + ".tmp");
        try (FileOutputStream o = new FileOutputStream(tmp)) {
            out.compress(Bitmap.CompressFormat.PNG, 100, o);
        } catch (Exception e) {
            return false;
        }
        return tmp.renameTo(f);
    }
}
