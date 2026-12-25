package com.omega.ext.vd;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.LinearLayout;

import com.omega.ext.ui.Ui;

/**
 * 胶囊 / 流云体 设置与试用页：申请悬浮窗权限，用模拟任务试看收起、展开、多开团云。
 * 真任务接入：执行方调用 OmegaCapsule.begin/step/frame/finish（见 docs/HOOKS.md H6 待接）。
 */
public class CloudDemoActivity extends Activity {
    @Override protected void onResume() { super.onResume(); build(); }

    private void build() {
        LinearLayout body = Ui.page(this, "虚拟屏 · 流云体", null);
        boolean ok = OmegaCapsule.canShow(this);
        LinearLayout c = Ui.card(this);
        c.addView(Ui.row(this, null, "显示在其他应用上层", ok ? "已允许" : "胶囊和流云体需要这个权限", Ui.pill(this, ok ? "已开" : "去开", ok ? Ui.OK : Ui.ACCENT), v ->
                startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())))));
        body.addView(c);
        body.addView(Ui.section(this, "试一下"));
        LinearLayout t = Ui.card(this);
        t.addView(Ui.row(this, null, "单任务：贴边胶囊", "点胶囊展开实时画面", null, v -> demo(1)));
        t.addView(Ui.divider(this));
        t.addView(Ui.row(this, null, "多开 3 个：流云体", "点流云散开，点哪块放大", null, v -> demo(3)));
        t.addView(Ui.divider(this));
        t.addView(Ui.row(this, null, "全部结束", null, null, v -> { for (String id : new String[]{"d1", "d2", "d3"}) OmegaCapsule.finish(id, true); }));
        body.addView(t);
        body.addView(Ui.note(this, "规则：只有任务真的在虚拟屏上操控 App 时才出现；没在操控（聊天、思考、跑脚本）完全不出现。"));
    }

    private void demo(int n) {
        if (!OmegaCapsule.canShow(this)) { Ui.toast(this, "先开悬浮窗权限"); return; }
        String[][] d = {{"d1", "v3/3", "行 · 12306", "正在选 12月28日"}, {"d2", "v3/2", "寻 · 淘宝 号B", "对比 3 家"}, {"d3", "v3/4", "校 · 工作邮箱", "核对发票"}};
        for (int i = 0; i < n; i++) {
            OmegaCapsule.begin(this, d[i][0], d[i][1], d[i][2]);
            OmegaCapsule.step(d[i][0], 4, 7, d[i][3]);
            OmegaCapsule.frame(d[i][0], fake(i));
        }
        moveTaskToBack(true);
    }

    private Bitmap fake(int i) {
        Bitmap b = Bitmap.createBitmap(360, 640, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(b);
        c.drawColor(0xFFFFFFFF);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        int[] tint = {0xFFE8EEF8, 0xFFFDE8D8, 0xFFE3F2E6};
        p.setColor(0xFFF1F1F1);
        c.drawRect(0, 0, 360, 56, p);
        p.setColor(tint[i % 3]);
        for (int y = 76; y < 620; y += 44) c.drawRoundRect(16, y, 344, y + 30, 10, 10, p);
        return b;
    }
}
