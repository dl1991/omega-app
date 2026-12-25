package com.omega.ext.avatar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.Choreographer;
import android.view.View;

/**
 * 毛绒头像：圆角方块里放形象图。
 * 动效（和设计稿 P05/M1 一致）：
 *  - 呼吸：缩放 1.00↔1.02，3.2s 一次（思考 1.6s，休眠 5s）
 *  - 状态切换：180ms 交叉淡入 + 欠阻尼弹簧（刚度 380，阻尼比 0.7）弹一下
 *  - 柔光：状态色外发光，随呼吸明暗；待机/休眠不发光
 *  - 播报：随外部给的音量 0..1 轻颤
 * 只在可见时走 Choreographer，不可见不耗电。
 */
public class AvatarView extends View implements Choreographer.FrameCallback {
    private final Paint img = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Paint prevImg = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Paint glow = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint ring = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();
    private String key = AvatarLib.DEFAULT_STYLE + "/1";
    private String state = "idle";
    private Bitmap bmp, prevBmp;
    private long stateAt, t0 = System.nanoTime();
    private float cornerFrac = 0.30f, level;
    private boolean running, glowEnabled = true;

    public AvatarView(Context c) {
        super(c);
        setLayerType(LAYER_TYPE_SOFTWARE, null); // BlurMaskFilter 需要软件层
        ring.setStyle(Paint.Style.STROKE);
    }

    public AvatarView setAvatar(String key) {
        this.key = key;
        bmp = AvatarLib.load(getContext(), key, state);
        invalidate();
        return this;
    }

    public String avatarKey() { return key; }

    public AvatarView setCorner(float frac) { cornerFrac = frac; invalidate(); return this; }

    public AvatarView setGlowEnabled(boolean on) { glowEnabled = on; return this; }

    /** state: idle/listen/think/speak/done/fail/sleep/op(操作中，沿用待机图 + 琥珀光) */
    public void setState(String s) {
        if (s == null || s.equals(state)) return;
        prevBmp = bmp;
        state = s;
        bmp = AvatarLib.load(getContext(), key, "op".equals(s) ? "idle" : s);
        stateAt = System.nanoTime();
        invalidate();
    }

    public String state() { return state; }

    /** 播报音量 0..1（TTS 回调里喂）。 */
    public void setLevel(float l) { level = Math.max(0, Math.min(1, l)); }

    static float spring(float t) {
        if (t <= 0) return 0;
        double k = 380, z = 0.7, w = Math.sqrt(k) / 6.0, wd = w * Math.sqrt(1 - z * z);
        double tt = t * 10;
        return (float) (1 - Math.exp(-z * w * tt) * (Math.cos(wd * tt) + z * w / wd * Math.sin(wd * tt)));
    }

    @Override protected void onAttachedToWindow() { super.onAttachedToWindow(); start(); }
    @Override protected void onDetachedFromWindow() { stop(); super.onDetachedFromWindow(); }
    @Override protected void onVisibilityChanged(View v, int vis) {
        super.onVisibilityChanged(v, vis);
        if (vis == VISIBLE && isAttachedToWindow()) start(); else stop();
    }

    private void start() { if (!running) { running = true; Choreographer.getInstance().postFrameCallback(this); } }
    private void stop() { running = false; Choreographer.getInstance().removeFrameCallback(this); }

    @Override public void doFrame(long now) {
        if (!running) return;
        invalidate();
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override protected void onDraw(Canvas c) {
        if (bmp == null) bmp = AvatarLib.load(getContext(), key, state);
        float w = getWidth(), h = getHeight();
        float t = (System.nanoTime() - t0) / 1e9f;
        float per = "think".equals(state) ? 1.6f : "sleep".equals(state) ? 5f : 3.2f;
        float scale = 1 + 0.02f * (float) Math.sin(2 * Math.PI * t / per);
        float since = (System.nanoTime() - stateAt) / 1e9f;
        if (stateAt > 0 && since < 0.6f) scale *= 1 + 0.08f * (1 - spring(since));
        if ("speak".equals(state)) scale *= 1 + 0.02f * level * (float) Math.sin(t * 24);
        if ("fail".equals(state)) scale *= 0.98f;
        float pad = w * 0.12f;
        float side = Math.min(w, h) - pad * 2;
        float cx = w / 2, cy = h / 2, half = side * scale / 2;
        rect.set(cx - half, cy - half, cx + half, cy + half);
        float r = side * cornerFrac;
        int col = AvatarLib.stateColor(state);
        if (glowEnabled && col != 0) {
            float a = 0.55f + 0.25f * (float) Math.sin(2 * Math.PI * t / 1.6f);
            glow.setColor(col);
            glow.setAlpha((int) (150 * a));
            glow.setMaskFilter(new BlurMaskFilter(Math.max(2, pad * 0.9f), BlurMaskFilter.Blur.NORMAL));
            c.drawRoundRect(rect, r, r, glow);
            ring.setColor(col);
            ring.setAlpha(140);
            ring.setStrokeWidth(Math.max(1.5f, side * 0.012f));
        }
        float fade = stateAt > 0 ? Math.min(1, since / 0.18f) : 1;
        if (prevBmp != null && fade < 1) drawBmp(c, prevBmp, prevImg, r, (int) (255 * (1 - fade)));
        drawBmp(c, bmp, img, r, (int) (255 * fade));
        if (glowEnabled && col != 0) c.drawRoundRect(rect, r, r, ring);
    }

    private final Matrix m = new Matrix();

    private void drawBmp(Canvas c, Bitmap b, Paint p, float r, int alpha) {
        if (b == null) return;
        BitmapShader sh = new BitmapShader(b, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        // 放大 1.1 倍居中裁切，去掉原图四周背景
        float s = Math.max(rect.width() / b.getWidth(), rect.height() / b.getHeight()) * 1.1f;
        m.reset();
        m.setScale(s, s);
        m.postTranslate(rect.centerX() - b.getWidth() * s / 2, rect.centerY() - b.getHeight() * s / 2);
        sh.setLocalMatrix(m);
        p.setShader(sh);
        p.setAlpha(alpha);
        c.drawRoundRect(rect, r, r, p);
    }
}
