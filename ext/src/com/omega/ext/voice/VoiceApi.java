package com.omega.ext.voice;

import android.content.Context;

import com.omega.ext.core.Secrets;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/** OpenAI 兼容接口的最小客户端（识别 + 对话）。密钥只从 Keystore 解出来放进请求头，不落日志。 */
final class VoiceApi {
    private VoiceApi() {}

    static String transcribe(Context c, VoiceConfig cfg, byte[] pcm, int sr) throws Exception {
        String boundary = "omega" + System.nanoTime();
        HttpURLConnection h = open(c, cfg.baseUrl + "/audio/transcriptions");
        h.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);
        try (OutputStream o = h.getOutputStream()) {
            o.write(("--" + boundary + "\r\nContent-Disposition: form-data; name=\"model\"\r\n\r\n" + cfg.asrModel + "\r\n").getBytes(StandardCharsets.UTF_8));
            o.write(("--" + boundary + "\r\nContent-Disposition: form-data; name=\"language\"\r\n\r\nzh\r\n").getBytes(StandardCharsets.UTF_8));
            o.write(("--" + boundary + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"a.wav\"\r\nContent-Type: audio/wav\r\n\r\n").getBytes(StandardCharsets.UTF_8));
            o.write(wav(pcm, sr));
            o.write(("\r\n--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
        }
        JSONObject r = new JSONObject(read(h));
        return r.optString("text");
    }

    static String chat(Context c, VoiceConfig cfg, JSONArray history) throws Exception {
        JSONArray msgs = new JSONArray().put(new JSONObject().put("role", "system").put("content", cfg.systemPrompt));
        int from = Math.max(0, history.length() - 12);
        for (int i = from; i < history.length(); i++) msgs.put(history.get(i));
        JSONObject body = new JSONObject().put("model", cfg.chatModel).put("messages", msgs).put("temperature", 0.6);
        HttpURLConnection h = open(c, cfg.baseUrl + "/chat/completions");
        h.setRequestProperty("Content-Type", "application/json");
        try (OutputStream o = h.getOutputStream()) { o.write(body.toString().getBytes(StandardCharsets.UTF_8)); }
        JSONObject r = new JSONObject(read(h));
        return r.getJSONArray("choices").getJSONObject(0).getJSONObject("message").optString("content").trim();
    }

    private static HttpURLConnection open(Context c, String url) throws Exception {
        String key = Secrets.get(c, "voice_key");
        if (key == null) throw new IllegalStateException("语音服务还没配置密钥");
        HttpURLConnection h = (HttpURLConnection) new URL(url.replaceAll("/+$", "").replace("//audio", "/audio").replace("//chat", "/chat")).openConnection();
        h.setConnectTimeout(10000);
        h.setReadTimeout(60000);
        h.setDoOutput(true);
        h.setRequestMethod("POST");
        h.setRequestProperty("Authorization", "Bearer " + key);
        return h;
    }

    private static String read(HttpURLConnection h) throws Exception {
        int code = h.getResponseCode();
        InputStream in = code >= 400 ? h.getErrorStream() : h.getInputStream();
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        byte[] b = new byte[8192];
        int n;
        while (in != null && (n = in.read(b)) > 0) bo.write(b, 0, n);
        String s = new String(bo.toByteArray(), StandardCharsets.UTF_8);
        if (code >= 400) throw new IllegalStateException("语音服务返回 " + code);
        return s;
    }

    static byte[] wav(byte[] pcm, int sr) {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        int len = pcm.length;
        writeStr(o, "RIFF"); writeInt(o, 36 + len); writeStr(o, "WAVE"); writeStr(o, "fmt ");
        writeInt(o, 16); writeShort(o, 1); writeShort(o, 1); writeInt(o, sr); writeInt(o, sr * 2); writeShort(o, 2); writeShort(o, 16);
        writeStr(o, "data"); writeInt(o, len);
        o.write(pcm, 0, len);
        return o.toByteArray();
    }

    private static void writeStr(ByteArrayOutputStream o, String s) { byte[] b = s.getBytes(StandardCharsets.US_ASCII); o.write(b, 0, b.length); }
    private static void writeInt(ByteArrayOutputStream o, int v) { o.write(v); o.write(v >> 8); o.write(v >> 16); o.write(v >> 24); }
    private static void writeShort(ByteArrayOutputStream o, int v) { o.write(v); o.write(v >> 8); }
}
