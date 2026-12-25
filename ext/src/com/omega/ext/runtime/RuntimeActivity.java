package com.omega.ext.runtime;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;

import com.omega.ext.proactive.ProactiveScheduler;
import com.omega.ext.ui.Ui;

import org.json.JSONArray;
import org.json.JSONObject;

/** 后台常驻、断点续跑、主动巡检节奏（P16 / P19）。 */
public class RuntimeActivity extends Activity {
    @Override protected void onResume() { super.onResume(); build(); }

    private void build() {
        LinearLayout body = Ui.page(this, "后台与续跑", null);
        JSONArray p = Checkpoints.pending(this);
        body.addView(Ui.section(this, "进行中的任务（每步存档）"));
        LinearLayout tc = Ui.card(this);
        for (int i = 0; i < p.length(); i++) {
            JSONObject t = p.optJSONObject(i);
            tc.addView(Ui.row(this, null, t.optString("title"), "第 " + t.optInt("done") + "/" + t.optInt("total") + " 步" + (t.optBoolean("net") ? " · 要联网" : ""),
                    Ui.pill(this, "续跑", Ui.ACCENT), null));
        }
        if (p.length() == 0) tc.addView(Ui.row(this, null, "没有中断的任务", null, null, null));
        body.addView(tc);

        body.addView(Ui.section(this, "运行"));
        LinearLayout rc = Ui.card(this);
        final boolean on = KeepAliveService.enabled(this);
        rc.addView(Ui.row(this, null, "后台常驻", "前台服务 + 常驻通知；断网恢复后自动续跑", Ui.pill(this, on ? "开" : "关", on ? Ui.OK : 0), v -> {
            KeepAliveService.setEnabled(this, !on);
            build();
        }));
        rc.addView(Ui.divider(this));
        final boolean pro = ProactiveScheduler.enabled(this);
        rc.addView(Ui.row(this, null, "主动巡检", "约每 2–4 小时一次（间隔随机，不在整点扎堆）· 23:00–8:00 只记不打扰",
                Ui.pill(this, pro ? "开" : "关", pro ? Ui.OK : 0), v -> {
                    ProactiveScheduler.setEnabled(this, !pro);
                    build();
                }));
        body.addView(rc);
        body.addView(Ui.note(this, "主动提醒的内容（承诺、日程、跟进）沿用原版主动页；这里管节奏和后台。"));
    }
}
