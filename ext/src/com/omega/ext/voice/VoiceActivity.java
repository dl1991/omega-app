package com.omega.ext.voice;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.omega.ext.avatar.AvatarView;
import com.omega.ext.core.Secrets;
import com.omega.ext.ui.Ui;

/** 语音页（P07）：大头像 + 波形 + 状态（待命灰 / 在听蓝 / 在想紫 / 在说紫 / 被打断立刻转蓝）。 */
public class VoiceActivity extends Activity implements DuplexVoice.Listener {
    private DuplexVoice dv;
    private AvatarView av;
    private Wave wave;
    private TextView status;
    private LinearLayout log;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        TextView gear = Ui.text(this, "⚙", 16, Ui.INK, false);
        gear.setGravity(Gravity.CENTER);
        gear.setBackground(Ui.round(Ui.CARD, Ui.dp(this, 12), Ui.LINE, 1));
        gear.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(this, 38), Ui.dp(this, 38)));
        gear.setOnClickListener(v -> settings());
        LinearLayout body = Ui.page(this, "语音", gear);
        av = new AvatarView(this).setAvatar("v3/1");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(Ui.dp(this, 200), Ui.dp(this, 200));
        lp.gravity = Gravity.CENTER_HORIZONTAL;
        lp.topMargin = Ui.dp(this, 24);
        body.addView(av, lp);
        wave = new Wave(this);
        body.addView(wave, new LinearLayout.LayoutParams(-1, Ui.dp(this, 64)));
        status = Ui.text(this, "待命", 14, Ui.INK2, false);
        status.setGravity(Gravity.CENTER);
        body.addView(status);
        log = Ui.card(this);
        body.addView(log);
        LinearLayout btns = Ui.hrow(this);
        btns.setGravity(Gravity.CENTER);
        TextView end = Ui.pill(this, "结束", Ui.BAD);
        end.setOnClickListener(v -> finish());
        btns.addView(end);
        body.addView(btns);
        dv = new DuplexVoice(this, this);
        if (!VoiceConfig.load(this).ready(this)) settings();
        else ensureMicAndStart();
    }

    private void ensureMicAndStart() {
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, 1);
        else dv.start();
    }

    @Override public void onRequestPermissionsResult(int r, String[] p, int[] g) {
        if (g.length > 0 && g[0] == PackageManager.PERMISSION_GRANTED) dv.start(); else onError("没有麦克风权限");
    }

    private void settings() {
        final VoiceConfig c = VoiceConfig.load(this);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        final EditText base = Ui.field(this, "服务地址（OpenAI 兼容，如 Magpie 的 …/v1）", c.baseUrl, false, false);
        final EditText key = Ui.field(this, Secrets.has(this, "voice_key") ? "密钥（已存，留空不改）" : "密钥", "", false, true);
        final EditText asr = Ui.field(this, "识别模型", c.asrModel, false, false);
        final EditText chat = Ui.field(this, "对话模型", c.chatModel, false, false);
        l.addView(base); l.addView(key); l.addView(asr); l.addView(chat);
        new AlertDialog.Builder(this).setTitle("语音服务（只存本机）").setView(l).setPositiveButton("保存", (d, w) -> {
            c.baseUrl = base.getText().toString().trim();
            c.asrModel = asr.getText().toString().trim();
            c.chatModel = chat.getText().toString().trim();
            String k = key.getText().toString().trim();
            c.save(this, k.isEmpty() ? null : k);
            dv.release();
            dv = new DuplexVoice(this, this);
            if (c.ready(this)) ensureMicAndStart();
        }).setNegativeButton("取消", null).show();
    }

    @Override public void onState(String s) {
        av.setState("idle".equals(s) ? "sleep" : s);
        int col = "listen".equals(s) ? Ui.LISTEN : "idle".equals(s) ? Ui.INK2 : Ui.ACCENT;
        status.setTextColor(col);
        status.setText("listen".equals(s) ? "在听" : "think".equals(s) ? "在想" : "speak".equals(s) ? "在说 · 直接说话就能打断" : "待命");
        wave.color = col;
    }

    @Override public void onLevel(float level) { wave.push(level); av.setLevel(level); }

    @Override public void onTranscript(String who, String text) {
        log.addView(Ui.row(this, null, text, who, null, null), 0);
        if (log.getChildCount() > 6) log.removeViewAt(log.getChildCount() - 1);
    }

    @Override public void onError(String msg) { Ui.toast(this, msg); }

    @Override protected void onDestroy() { dv.release(); super.onDestroy(); }

    static final class Wave extends View {
        final float[] lv = new float[24];
        int head, color = Ui.INK2;
        final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        Wave(Activity a) { super(a); }
        void push(float v) { lv[head] = v; head = (head + 1) % lv.length; invalidate(); }
        @Override protected void onDraw(Canvas c) {
            p.setColor(color);
            float w = getWidth(), h = getHeight(), bw = Ui.dp(getContext(), 4), gap = Ui.dp(getContext(), 3);
            float total = lv.length * (bw + gap), x = (w - total) / 2;
            for (int i = 0; i < lv.length; i++) {
                float v = lv[(head + i) % lv.length];
                float bh = Math.max(bw, v * h * 0.9f);
                c.drawRoundRect(x, (h - bh) / 2, x + bw, (h + bh) / 2, bw / 2, bw / 2, p);
                x += bw + gap;
            }
        }
    }
}
