package com.omega.ext.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** 「OpenBot 夜」灰阶 UI 工具：和原版 1.0.8 配色一致，只有头像带颜色。 */
public final class Ui {
    public static final int BG = 0xFF121212, CARD = 0xFF1B1B1C, CARD2 = 0xFF242426, LINE = 0xFF303033,
            INK = 0xFFF5F5F6, INK2 = 0xFF9D9DA3, ACCENT = 0xFFC9A8F5, OK = 0xFF9FD6A6, WARN = 0xFFF0C27A,
            BAD = 0xFFF1A196, LISTEN = 0xFF7FB2FF;

    private Ui() {}

    public static int dp(Context c, float v) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, c.getResources().getDisplayMetrics());
    }

    public static GradientDrawable round(int color, float radiusPx, int strokeColor, int strokePx) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(radiusPx);
        if (strokePx > 0) g.setStroke(strokePx, strokeColor);
        return g;
    }

    public static void darkWindow(Activity a) {
        Window w = a.getWindow();
        w.setStatusBarColor(BG);
        w.setNavigationBarColor(BG);
        if (Build.VERSION.SDK_INT >= 23) w.getDecorView().setSystemUiVisibility(0);
    }

    public static TextView text(Context c, String s, float sp, int color, boolean bold) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(sp);
        t.setTextColor(color);
        t.setLineSpacing(0, 1.25f);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    /** 页面骨架：顶栏（返回 + 标题 + 右侧可选按钮）+ 可滚动内容。返回内容容器。 */
    public static LinearLayout page(final Activity a, String title, View right) {
        darkWindow(a);
        LinearLayout root = new LinearLayout(a);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        LinearLayout bar = new LinearLayout(a);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        int p = dp(a, 14);
        bar.setPadding(p, dp(a, 10), p, dp(a, 8));
        TextView back = text(a, "‹", 22, INK, false);
        back.setGravity(Gravity.CENTER);
        back.setBackground(round(CARD, dp(a, 12), LINE, 1));
        back.setOnClickListener(v -> a.finish());
        bar.addView(back, new LinearLayout.LayoutParams(dp(a, 38), dp(a, 38)));
        TextView t = text(a, title, 17, INK, true);
        t.setGravity(Gravity.CENTER);
        bar.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        if (right != null) bar.addView(right);
        else bar.addView(new View(a), new LinearLayout.LayoutParams(dp(a, 38), 1));
        root.addView(bar);
        ScrollView sv = new ScrollView(a);
        sv.setFillViewport(true);
        LinearLayout body = new LinearLayout(a);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(0, 0, 0, dp(a, 40));
        sv.addView(body);
        root.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1));
        a.setContentView(root);
        return body;
    }

    public static TextView section(Context c, String s) {
        TextView t = text(c, s, 13, INK2, false);
        t.setPadding(dp(c, 20), dp(c, 16), dp(c, 20), dp(c, 6));
        return t;
    }

    public static LinearLayout card(Context c) {
        LinearLayout l = new LinearLayout(c);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setBackground(round(CARD, dp(c, 20), 0xFF232325, 1));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(dp(c, 12), dp(c, 4), dp(c, 12), dp(c, 4));
        l.setLayoutParams(lp);
        return l;
    }

    public static TextView pill(Context c, String s, int tone) {
        TextView t = text(c, s, 12, toneInk(tone), tone == ACCENT);
        t.setPadding(dp(c, 11), dp(c, 5), dp(c, 11), dp(c, 5));
        t.setBackground(round(tone == ACCENT ? ACCENT : toneBg(tone), dp(c, 999), 0, 0));
        if (tone == ACCENT) t.setTextColor(0xFF1A1024);
        return t;
    }

    private static int toneInk(int tone) {
        if (tone == OK || tone == WARN || tone == BAD || tone == LISTEN) return tone;
        return 0xFFD2D2D6;
    }

    private static int toneBg(int tone) {
        if (tone == OK) return 0x2E6DB27A;
        if (tone == WARN) return 0x2EF0C27A;
        if (tone == BAD) return 0x2EF1A196;
        if (tone == LISTEN) return 0x2E7FB2FF;
        return CARD2;
    }

    /** 列表行：左侧可选 View，标题、副标题，右侧可选 View。 */
    public static LinearLayout row(Context c, View left, String title, String sub, View right, View.OnClickListener click) {
        LinearLayout r = new LinearLayout(c);
        r.setGravity(Gravity.CENTER_VERTICAL);
        r.setPadding(dp(c, 16), dp(c, 12), dp(c, 16), dp(c, 12));
        if (left != null) {
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
            lp.rightMargin = dp(c, 12);
            r.addView(left, lp);
        }
        LinearLayout mid = new LinearLayout(c);
        mid.setOrientation(LinearLayout.VERTICAL);
        mid.addView(text(c, title, 15.5f, INK, false));
        if (sub != null && !sub.isEmpty()) mid.addView(text(c, sub, 12.5f, INK2, false));
        r.addView(mid, new LinearLayout.LayoutParams(0, -2, 1));
        if (right != null) r.addView(right);
        if (click != null) {
            r.setOnClickListener(click);
            r.setBackground(new android.graphics.drawable.RippleDrawable(
                    android.content.res.ColorStateList.valueOf(0x22FFFFFF), null, round(Color.WHITE, dp(c, 20), 0, 0)));
        }
        return r;
    }

    public static View divider(Context c) {
        View v = new View(c);
        v.setBackgroundColor(0xFF242426);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, 1);
        lp.leftMargin = dp(c, 16);
        v.setLayoutParams(lp);
        return v;
    }

    public static EditText field(Context c, String hint, String value, boolean multiline, boolean secret) {
        EditText e = new EditText(c);
        e.setHint(hint);
        e.setText(value == null ? "" : value);
        e.setTextColor(INK);
        e.setHintTextColor(INK2);
        e.setTextSize(14.5f);
        e.setBackground(round(CARD, dp(c, 16), 0xFF2C2C2F, 1));
        e.setPadding(dp(c, 16), dp(c, 12), dp(c, 16), dp(c, 12));
        if (multiline) {
            e.setMinLines(4);
            e.setGravity(Gravity.TOP);
            e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        } else if (secret) {
            e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(dp(c, 14), dp(c, 4), dp(c, 14), dp(c, 6));
        e.setLayoutParams(lp);
        return e;
    }

    public static TextView button(Context c, String s, boolean primary, View.OnClickListener l) {
        TextView b = text(c, s, 15.5f, primary ? 0xFF1A1024 : INK, true);
        b.setGravity(Gravity.CENTER);
        b.setBackground(round(primary ? ACCENT : CARD2, dp(c, 18), 0, 0));
        b.setPadding(0, dp(c, 14), 0, dp(c, 14));
        b.setOnClickListener(l);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(dp(c, 14), dp(c, 10), dp(c, 14), dp(c, 4));
        b.setLayoutParams(lp);
        return b;
    }

    public static LinearLayout hrow(Context c) {
        LinearLayout l = new LinearLayout(c);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        l.setPadding(dp(c, 14), dp(c, 2), dp(c, 14), dp(c, 6));
        return l;
    }

    public static TextView note(Context c, String s) {
        TextView t = text(c, s, 12.5f, INK2, false);
        t.setPadding(dp(c, 20), dp(c, 8), dp(c, 20), dp(c, 4));
        return t;
    }

    public static FrameLayout.LayoutParams wrap() { return new FrameLayout.LayoutParams(-2, -2); }

    public static void toast(Context c, String s) {
        android.widget.Toast.makeText(c, s, android.widget.Toast.LENGTH_SHORT).show();
    }
}
