package com.omega.ext.voice;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaRecorder;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.Locale;

/**
 * 语音双工（P07）：播报时麦克风也在听，用户一开口就停播（目标 120ms 内：连续 3 帧 × 20ms 判定 + 停播）。
 *  - 采集：AudioRecord VOICE_COMMUNICATION 16kHz 单声道 + 系统回声消除/降噪（避免把自己的播报当成用户说话）
 *  - 断句：能量 VAD，自适应底噪；说完 700ms 静音算一句
 *  - 识别：OpenAI 兼容 /audio/transcriptions（主人自己的 Magpie 或其他兼容服务；不调系统识别，不碰小布）
 *  - 回复：OpenAI 兼容 /chat/completions
 *  - 播报：本机 TextToSpeech 引擎
 * 状态回调给 UI：idle / listen / think / speak；level 0..1 给波形和头像。
 */
public final class DuplexVoice {
    public interface Listener {
        void onState(String state);
        void onLevel(float level);
        void onTranscript(String who, String text);
        void onError(String msg);
    }

    private static final int SR = 16000, FRAME = 320; // 20ms
    private final Context c;
    private final Listener l;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final VoiceConfig cfg;
    private volatile boolean running;
    private volatile String state = "idle";
    private TextToSpeech tts;
    private boolean ttsReady;
    private Thread loop;
    private final JSONArray history = new JSONArray();

    public DuplexVoice(Context c, Listener l) {
        this.c = c.getApplicationContext();
        this.l = l;
        this.cfg = VoiceConfig.load(c);
        tts = new TextToSpeech(this.c, s -> {
            ttsReady = s == TextToSpeech.SUCCESS;
            if (ttsReady) tts.setLanguage(Locale.CHINA);
        });
        tts.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            @Override public void onStart(String id) { setState("speak"); }
            @Override public void onDone(String id) { if ("speak".equals(state)) setState("listen"); }
            @Override public void onError(String id) { setState("listen"); }
            @Override public void onRangeStart(String id, int s, int e, int f) { post(() -> l.onLevel(0.4f + (float) Math.random() * 0.6f)); }
        });
    }

    public void start() {
        if (running) return;
        running = true;
        setState("listen");
        loop = new Thread(this::run, "omega-duplex");
        loop.start();
    }

    public void stop() {
        running = false;
        stopSpeaking();
        setState("idle");
    }

    public void release() {
        stop();
        tts.shutdown();
    }

    public void stopSpeaking() {
        if (tts != null) tts.stop();
    }

    private void run() {
        int min = AudioRecord.getMinBufferSize(SR, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT);
        AudioRecord rec;
        try {
            rec = new AudioRecord(MediaRecorder.AudioSource.VOICE_COMMUNICATION, SR, AudioFormat.CHANNEL_IN_MONO,
                    AudioFormat.ENCODING_PCM_16BIT, Math.max(min, FRAME * 2 * 10));
        } catch (SecurityException e) {
            err("没有麦克风权限");
            return;
        }
        if (rec.getState() != AudioRecord.STATE_INITIALIZED) { err("麦克风被占用，稍后自动重试"); retryLater(); return; }
        AcousticEchoCanceler aec = AcousticEchoCanceler.isAvailable() ? AcousticEchoCanceler.create(rec.getAudioSessionId()) : null;
        if (aec != null) aec.setEnabled(true);
        NoiseSuppressor ns = NoiseSuppressor.isAvailable() ? NoiseSuppressor.create(rec.getAudioSessionId()) : null;
        if (ns != null) ns.setEnabled(true);
        rec.startRecording();
        short[] buf = new short[FRAME];
        double noise = 300;
        int voiced = 0, silent = 0;
        boolean inSpeech = false;
        ByteArrayOutputStream utt = new ByteArrayOutputStream();
        ByteArrayOutputStream pre = new ByteArrayOutputStream(); // 保留开口前 200ms
        while (running) {
            int n = rec.read(buf, 0, FRAME);
            if (n <= 0) continue;
            double sum = 0;
            for (int i = 0; i < n; i++) sum += buf[i] * (double) buf[i];
            double rms = Math.sqrt(sum / n);
            boolean speaking = "speak".equals(state);
            double thr = Math.max(noise * (speaking ? 3.2 : 2.4), 500);
            final float lvl = (float) Math.min(1, rms / 4000);
            if (!speaking) post(() -> l.onLevel(lvl));
            byte[] bytes = toBytes(buf, n);
            if (rms > thr) { voiced++; silent = 0; } else { silent++; voiced = 0; if (!inSpeech) noise = noise * 0.95 + rms * 0.05; }
            if (!inSpeech) {
                pre.write(bytes, 0, bytes.length);
                if (pre.size() > SR * 2 / 5) { byte[] p = pre.toByteArray(); pre.reset(); pre.write(p, p.length - SR * 2 / 5, SR * 2 / 5); }
                if (voiced >= 3) { // 60ms 连续有声 = 开口
                    inSpeech = true;
                    if (speaking) { stopSpeaking(); } // 打断播报
                    setState("listen");
                    utt.reset();
                    byte[] p = pre.toByteArray();
                    utt.write(p, 0, p.length);
                }
            } else {
                utt.write(bytes, 0, bytes.length);
                if (silent >= 35 || utt.size() > SR * 2 * 30) { // 700ms 静音或 30s 上限
                    inSpeech = false;
                    final byte[] pcm = utt.toByteArray();
                    utt.reset();
                    pre.reset();
                    if (pcm.length > SR * 2 / 3) handleUtterance(pcm);
                }
            }
        }
        rec.stop();
        rec.release();
        if (aec != null) aec.release();
        if (ns != null) ns.release();
    }

    private void handleUtterance(byte[] pcm) {
        setState("think");
        new Thread(() -> {
            try {
                String text = VoiceApi.transcribe(c, cfg, pcm, SR);
                if (text == null || text.trim().isEmpty()) { setState("listen"); return; }
                post(() -> l.onTranscript("你", text));
                history.put(new JSONObject().put("role", "user").put("content", text));
                String reply = VoiceApi.chat(c, cfg, history);
                history.put(new JSONObject().put("role", "assistant").put("content", reply));
                post(() -> l.onTranscript("Omega", reply));
                speak(reply);
            } catch (Exception e) {
                err(e.getMessage() == null ? "语音服务出错" : e.getMessage());
                setState("listen");
            }
        }, "omega-asr").start();
    }

    public void speak(String text) {
        if (!ttsReady) { setState("listen"); return; }
        Bundle b = new Bundle();
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, b, "u" + System.nanoTime());
    }

    private void retryLater() {
        main.postDelayed(() -> { if (running) { loop = new Thread(this::run, "omega-duplex"); loop.start(); } }, 3000);
    }

    private static byte[] toBytes(short[] s, int n) {
        byte[] b = new byte[n * 2];
        for (int i = 0; i < n; i++) { b[i * 2] = (byte) (s[i] & 0xff); b[i * 2 + 1] = (byte) (s[i] >> 8); }
        return b;
    }

    private void setState(String s) {
        state = s;
        post(() -> l.onState(s));
    }

    private void err(String m) { post(() -> l.onError(m)); }

    private void post(Runnable r) { main.post(r); }
}
