package com.omega.ext.vd;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.omega.ext.avatar.AvatarView;
import com.omega.ext.ui.Ui;

import java.util.List;

/**
 * 胶囊 / 流云体悬浮窗（TYPE_APPLICATION_OVERLAY，需要「显示在其他应用上层」授权）。
 *  - 收起：1 个任务 = 贴边小胶囊（头像 + 谁·在做什么 + 第几步），外圈琥珀光随呼吸；≥2 个 = 流云体（几只小怪团成一朵 + 数字角标）
 *  - 可拖，松手弹簧吸附到最近的左右边
 *  - 点一下展开：从胶囊位置弹簧放大（0.42s）；多开时各窗口从云里交错散开（每块晚 60ms）；点某块放大
 *  - 「我来接管 / 停止」发广播给执行方；「收起 / 收回流云」回到收起态
 *  - 没有任务时自己 stopSelf，完全不出现
 */
public class CapsuleService extends Service {
    static final Handler H = new Handler(Looper.getMainLooper());
    private WindowManager wm;
    private FrameLayout root;
    private WindowManager.LayoutParams lp;
    private boolean expanded;
    private String focus;

    /** 欠阻尼弹簧插值（刚度 380，阻尼比 0.7），和头像动效同一条曲线。 */
    static final TimeInterpolator SPRING = t -> {
        double k = 380, z = 0.7, w = Math.sqrt(k) / 6.0, wd = w * Math.sqrt(1 - z * z), tt = t * 4.2;
        return (float) (1 - Math.exp(-z * w * tt) * (Math.cos(wd * tt) + z * w / wd * Math.sin(wd * tt)));
    };

    @Override public void onCreate() {
        super.onCreate();
        wm = getSystemService(WindowManager.class);
    }

    @Override public int onStartCommand(Intent i, int f, int id) {
        render();
        return START_NOT_STICKY;
    }

    private void ensureWindow() {
        if (root != null) return;
        root = new FrameLayout(this);
        lp = new WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
                Build.VERSION.SDK_INT >= 26 ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY : WindowManager.LayoutParams.TYPE_PHONE,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, PixelFormat.TRANSLUCENT);
        lp.gravity = Gravity.TOP | Gravity.START;
        lp.x = getResources().getDisplayMetrics().widthPixels - Ui.dp(this, 180);
        lp.y = Ui.dp(this, 170);
        wm.addView(root, lp);
    }

    private void render() {
        List<OmegaCapsule.Task> tasks = OmegaCapsule.snapshot();
        if (tasks.isEmpty()) { close(); return; }
        ensureWindow();
        root.removeAllViews();
        if (expanded) renderExpanded(tasks); else renderCollapsed(tasks);
    }

    private void renderCollapsed(List<OmegaCapsule.Task> tasks) {
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.flags |= WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL;
        View v = tasks.size() == 1 ? capsule(tasks.get(0)) : cloud(tasks);
        root.addView(v);
        drag(v);
        wm.updateViewLayout(root, lp);
        v.setScaleX(0.85f); v.setScaleY(0.85f);
        v.animate().scaleX(1).scaleY(1).setDuration(380).setInterpolator(SPRING).start();
    }

    private View capsule(OmegaCapsule.Task t) {
        LinearLayout l = new LinearLayout(this);
        l.setGravity(Gravity.CENTER_VERTICAL);
        l.setPadding(Ui.dp(this, 4), Ui.dp(this, 4), Ui.dp(this, 14), Ui.dp(this, 4));
        l.setBackground(Ui.round(0xF01B1B1C, Ui.dp(this, 24), Ui.LINE, 1));
        l.setElevation(Ui.dp(this, 8));
        AvatarView a = new AvatarView(this).setAvatar(t.avatarKey).setCorner(0.5f);
        a.setState(t.state);
        l.addView(a, new LinearLayout.LayoutParams(Ui.dp(this, 40), Ui.dp(this, 40)));
        LinearLayout tx = new LinearLayout(this);
        tx.setOrientation(LinearLayout.VERTICAL);
        tx.setPadding(Ui.dp(this, 6), 0, 0, 0);
        tx.addView(Ui.text(this, t.label, 12.5f, Ui.INK, false));
        String st = "done".equals(t.state) ? "完成" : "fail".equals(t.state) ? "出错了" : t.total > 0 ? "第 " + t.step + "/" + t.total + " 步" : "进行中";
        tx.addView(Ui.text(this, st, 10.5f, "done".equals(t.state) ? Ui.OK : "fail".equals(t.state) ? Ui.BAD : Ui.WARN, false));
        l.addView(tx);
        l.setOnClickListener(v -> expand(null));
        return l;
    }

    private View cloud(List<OmegaCapsule.Task> tasks) {
        FrameLayout f = new FrameLayout(this);
        int s = Ui.dp(this, 46);
        int w = Ui.dp(this, 132), h = Ui.dp(this, 100);
        View bg = new View(this);
        bg.setBackground(Ui.round(0xE628243A, Ui.dp(this, 60), 0x55C9A8F5, Ui.dp(this, 1)));
        f.addView(bg, new FrameLayout.LayoutParams(w, h));
        int[][] pos = {{Ui.dp(this, 8), Ui.dp(this, 30)}, {Ui.dp(this, 44), Ui.dp(this, 10)}, {Ui.dp(this, 78), Ui.dp(this, 32)}};
        for (int i = 0; i < Math.min(3, tasks.size()); i++) {
            AvatarView a = new AvatarView(this).setAvatar(tasks.get(i).avatarKey).setCorner(0.5f);
            a.setState(tasks.get(i).state);
            FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(s, s);
            p.leftMargin = pos[i][0]; p.topMargin = pos[i][1];
            f.addView(a, p);
        }
        TextView badge = Ui.text(this, String.valueOf(tasks.size()), 11, 0xFF1A1024, true);
        badge.setGravity(Gravity.CENTER);
        badge.setBackground(Ui.round(Ui.ACCENT, Ui.dp(this, 10), 0, 0));
        FrameLayout.LayoutParams bp = new FrameLayout.LayoutParams(Ui.dp(this, 22), Ui.dp(this, 18), Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        bp.bottomMargin = Ui.dp(this, 2);
        f.addView(badge, bp);
        f.setOnClickListener(v -> expand(null));
        return f;
    }

    private void expand(String focusId) {
        expanded = true;
        OmegaCapsule.expanded = true;
        focus = focusId;
        render();
    }

    private void collapse() {
        expanded = false;
        OmegaCapsule.expanded = false;
        focus = null;
        render();
    }

    private void renderExpanded(List<OmegaCapsule.Task> tasks) {
        int ox = lp.x, oy = lp.y;
        lp.width = WindowManager.LayoutParams.MATCH_PARENT;
        lp.height = WindowManager.LayoutParams.MATCH_PARENT;
        lp.flags &= ~WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL;
        lp.x = 0; lp.y = 0;
        wm.updateViewLayout(root, lp);
        root.setBackgroundColor(0x80000000);
        root.setOnClickListener(v -> { lp.x = ox; lp.y = oy; collapse(); });
        int W = getResources().getDisplayMetrics().widthPixels, Hh = getResources().getDisplayMetrics().heightPixels;
        boolean single = tasks.size() == 1 || focus != null;
        if (single) {
            OmegaCapsule.Task t = tasks.get(0);
            if (focus != null) for (OmegaCapsule.Task x : tasks) if (x.id.equals(focus)) t = x;
            View card = card(t, true);
            FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(W - Ui.dp(this, 24), (int) (Hh * 0.62f));
            p.leftMargin = Ui.dp(this, 12); p.topMargin = Ui.dp(this, 96);
            root.addView(card, p);
            springIn(card, ox, oy, p.leftMargin, p.topMargin, 0);
            TextView back = backChip(tasks.size() > 1 ? "看全部" : "收起", v -> { if (tasks.size() > 1) { focus = null; render(); } else { lp.x = ox; lp.y = oy; collapse(); } });
            FrameLayout.LayoutParams bp = new FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
            bp.bottomMargin = Ui.dp(this, 48);
            root.addView(back, bp);
            return;
        }
        int cw = (W - Ui.dp(this, 36)) / 2, ch = (int) (cw * 1.7f);
        for (int i = 0; i < tasks.size() && i < 6; i++) {
            final OmegaCapsule.Task t = tasks.get(i);
            View card = card(t, false);
            card.setOnClickListener(v -> expand(t.id));
            FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(cw, ch);
            p.leftMargin = Ui.dp(this, 12) + (i % 2) * (cw + Ui.dp(this, 12));
            p.topMargin = Ui.dp(this, 80) + (i / 2) * (ch + Ui.dp(this, 12));
            root.addView(card, p);
            springIn(card, ox, oy, p.leftMargin, p.topMargin, i * 60L);
        }
        TextView back = backChip("收回流云", v -> { lp.x = ox; lp.y = oy; collapse(); });
        FrameLayout.LayoutParams bp = new FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        bp.bottomMargin = Ui.dp(this, 48);
        root.addView(back, bp);
    }

    private void springIn(View v, int fromX, int fromY, int toX, int toY, long delay) {
        v.setPivotX(0); v.setPivotY(0);
        v.setTranslationX(fromX - toX); v.setTranslationY(fromY - toY);
        v.setScaleX(0.2f); v.setScaleY(0.2f); v.setAlpha(0f);
        v.animate().translationX(0).translationY(0).scaleX(1).scaleY(1).alpha(1)
                .setStartDelay(delay).setDuration(420).setInterpolator(SPRING).start();
    }

    private TextView backChip(String s, View.OnClickListener l) {
        TextView b = Ui.text(this, s, 14, Ui.INK, false);
        b.setPadding(Ui.dp(this, 18), Ui.dp(this, 10), Ui.dp(this, 18), Ui.dp(this, 10));
        b.setBackground(Ui.round(Ui.CARD, Ui.dp(this, 999), Ui.LINE, 1));
        b.setOnClickListener(l);
        return b;
    }

    private View card(final OmegaCapsule.Task t, boolean big) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(Ui.dp(this, 10), Ui.dp(this, 10), Ui.dp(this, 10), Ui.dp(this, 10));
        c.setBackground(Ui.round(0xF71B1B1C, Ui.dp(this, big ? 26 : 20), "op".equals(t.state) ? Ui.WARN : Ui.LINE, 1));
        c.setClickable(true);
        LinearLayout head = new LinearLayout(this);
        head.setGravity(Gravity.CENTER_VERTICAL);
        AvatarView a = new AvatarView(this).setAvatar(t.avatarKey).setCorner(0.5f);
        a.setState(t.state);
        head.addView(a, new LinearLayout.LayoutParams(Ui.dp(this, big ? 34 : 24), Ui.dp(this, big ? 34 : 24)));
        LinearLayout tx = new LinearLayout(this);
        tx.setOrientation(LinearLayout.VERTICAL);
        tx.setPadding(Ui.dp(this, 8), 0, 0, 0);
        tx.addView(Ui.text(this, t.label, big ? 14 : 11.5f, Ui.INK, big));
        if (big) tx.addView(Ui.text(this, (t.total > 0 ? "第 " + t.step + "/" + t.total + " 步 · " : "") + t.detail, 11, Ui.INK2, false));
        head.addView(tx, new LinearLayout.LayoutParams(0, -2, 1));
        if (big) head.addView(Ui.pill(this, "实时画面", Ui.ACCENT));
        c.addView(head);
        ImageView img = new ImageView(this);
        img.setScaleType(ImageView.ScaleType.FIT_CENTER);
        img.setBackground(Ui.round(0xFF0C0C0D, Ui.dp(this, 14), Ui.LINE, 1));
        img.setClipToOutline(true);
        if (t.frame != null) img.setImageBitmap(t.frame);
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(-1, 0, 1);
        ip.topMargin = Ui.dp(this, 8);
        c.addView(img, ip);
        if (big) {
            LinearLayout btns = new LinearLayout(this);
            btns.setPadding(0, Ui.dp(this, 10), 0, 0);
            btns.addView(btn("我来接管", Ui.CARD2, Ui.INK, v -> send(OmegaCapsule.ACTION_TAKEOVER, t.id)), new LinearLayout.LayoutParams(0, Ui.dp(this, 42), 1));
            btns.addView(btn("停止", Ui.CARD2, Ui.BAD, v -> send(OmegaCapsule.ACTION_STOP, t.id)), new LinearLayout.LayoutParams(0, Ui.dp(this, 42), 1));
            btns.addView(btn("收起", Ui.ACCENT, 0xFF1A1024, v -> collapse()), new LinearLayout.LayoutParams(0, Ui.dp(this, 42), 1));
            c.addView(btns);
        }
        return c;
    }

    private TextView btn(String s, int bg, int fg, View.OnClickListener l) {
        TextView b = Ui.text(this, s, 13.5f, fg, true);
        b.setGravity(Gravity.CENTER);
        b.setBackground(Ui.round(bg, Ui.dp(this, 14), 0, 0));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, Ui.dp(this, 42), 1);
        p.setMargins(Ui.dp(this, 3), 0, Ui.dp(this, 3), 0);
        b.setLayoutParams(p);
        b.setOnClickListener(l);
        return b;
    }

    private void send(String action, String id) {
        sendBroadcast(new Intent(action).setPackage(getPackageName()).putExtra("taskId", id));
        collapse();
    }

    private void drag(final View v) {
        v.setOnTouchListener(new View.OnTouchListener() {
            float dx, dy, sx, sy;
            boolean moved;
            @Override public boolean onTouch(View view, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        dx = lp.x - e.getRawX(); dy = lp.y - e.getRawY(); sx = e.getRawX(); sy = e.getRawY(); moved = false;
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        if (Math.abs(e.getRawX() - sx) + Math.abs(e.getRawY() - sy) > Ui.dp(CapsuleService.this, 6)) moved = true;
                        lp.x = (int) (e.getRawX() + dx); lp.y = (int) (e.getRawY() + dy);
                        wm.updateViewLayout(root, lp);
                        return true;
                    case MotionEvent.ACTION_UP:
                        if (!moved) { view.performClick(); return true; }
                        snap(view);
                        return true;
                }
                return false;
            }
        });
    }

    private void snap(View v) {
        int W = getResources().getDisplayMetrics().widthPixels;
        final int from = lp.x, to = lp.x + v.getWidth() / 2 < W / 2 ? Ui.dp(this, 6) : W - v.getWidth() - Ui.dp(this, 6);
        ValueAnimator va = ValueAnimator.ofFloat(0, 1).setDuration(380);
        va.setInterpolator(SPRING);
        va.addUpdateListener(a -> {
            if (root == null) return;
            lp.x = (int) (from + (to - from) * (float) a.getAnimatedValue());
            wm.updateViewLayout(root, lp);
        });
        va.start();
    }

    private void close() {
        if (root != null) { try { wm.removeView(root); } catch (Exception ignored) {} root = null; }
        expanded = false;
        OmegaCapsule.expanded = false;
        stopSelf();
    }

    @Override public void onDestroy() { close(); super.onDestroy(); }
    @Override public IBinder onBind(Intent i) { return null; }
}
