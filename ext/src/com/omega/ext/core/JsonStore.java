package com.omega.ext.core;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/** 本机 JSON 存储：filesDir/omega/&lt;name&gt;.json，原子写（先写 tmp 再改名）。只在本机，不上传。 */
public final class JsonStore {
    private JsonStore() {}

    public static File dir(Context c) {
        File d = new File(c.getFilesDir(), "omega");
        if (!d.exists()) d.mkdirs();
        return d;
    }

    public static synchronized String readText(File f) {
        if (!f.exists()) return null;
        try (InputStream in = new FileInputStream(f)) {
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            byte[] b = new byte[8192];
            int n;
            while ((n = in.read(b)) > 0) bo.write(b, 0, n);
            return new String(bo.toByteArray(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            return null;
        }
    }

    public static synchronized boolean writeText(File f, String s) {
        File tmp = new File(f.getPath() + ".tmp");
        try (FileOutputStream out = new FileOutputStream(tmp)) {
            out.write(s.getBytes(StandardCharsets.UTF_8));
            out.getFD().sync();
        } catch (Exception e) {
            return false;
        }
        return tmp.renameTo(f);
    }

    public static JSONObject readObj(Context c, String name) {
        try {
            String s = readText(new File(dir(c), name + ".json"));
            return s == null ? new JSONObject() : new JSONObject(s);
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    public static JSONArray readArr(Context c, String name) {
        try {
            String s = readText(new File(dir(c), name + ".json"));
            return s == null ? new JSONArray() : new JSONArray(s);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    public static boolean write(Context c, String name, Object json) {
        return writeText(new File(dir(c), name + ".json"), json.toString());
    }

    /** 只追加的 JSONL（台账、日志）。 */
    public static synchronized boolean append(Context c, String name, JSONObject line) {
        File f = new File(dir(c), name + ".jsonl");
        try (FileOutputStream out = new FileOutputStream(f, true)) {
            out.write((line.toString() + "\n").getBytes(StandardCharsets.UTF_8));
            out.getFD().sync();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static JSONArray readLines(Context c, String name) {
        JSONArray a = new JSONArray();
        String s = readText(new File(dir(c), name + ".jsonl"));
        if (s == null) return a;
        for (String l : s.split("\n")) {
            if (l.trim().isEmpty()) continue;
            try { a.put(new JSONObject(l)); } catch (Exception ignored) {}
        }
        return a;
    }
}
