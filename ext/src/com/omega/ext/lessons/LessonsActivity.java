package com.omega.ext.lessons;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;

import com.omega.ext.ui.Ui;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** 教训页（P19 右）：可查看、改、停用、删除；被替换的留痕。 */
public class LessonsActivity extends Activity {
    @Override protected void onResume() { super.onResume(); build(); }

    private void build() {
        LinearLayout body = Ui.page(this, "教训", null);
        body.addView(Ui.note(this, "每次出错或被你纠正，自动写一条教训；同类任务开始前先读。"));
        LinearLayout c = Ui.card(this);
        JSONArray a = Lessons.all(this);
        SimpleDateFormat f = new SimpleDateFormat("M月d日", Locale.CHINA);
        for (int i = a.length() - 1; i >= 0; i--) {
            final JSONObject o = a.optJSONObject(i);
            String st = o.optString("state");
            String tag = "replaced".equals(st) ? "已替换" : "off".equals(st) ? "已停用" : o.optInt("uses") == 0 ? "新" : "已用 " + o.optInt("uses") + " 次";
            int tone = "active".equals(st) ? (o.optInt("uses") == 0 ? Ui.ACCENT : Ui.OK) : 0;
            c.addView(Ui.row(this, null, o.optString("text"), f.format(new Date(o.optLong("t"))) + " · " + o.optString("source"), Ui.pill(this, tag, tone), v -> edit(o)));
        }
        if (a.length() == 0) c.addView(Ui.row(this, null, "还没有教训", null, null, null));
        body.addView(c);
        body.addView(Ui.button(this, "手动加一条", false, v -> edit(null)));
    }

    private void edit(final JSONObject o) {
        final EditText e = Ui.field(this, "教训内容", o == null ? "" : o.optString("text"), true, false);
        AlertDialog.Builder b = new AlertDialog.Builder(this).setTitle(o == null ? "新教训" : "教训").setView(e)
                .setPositiveButton("保存", (d, w) -> {
                    String t = e.getText().toString().trim();
                    if (t.isEmpty()) return;
                    if (o == null) Lessons.add(this, t, "你手动加的", null, null);
                    else if (!t.equals(o.optString("text"))) Lessons.replace(this, o.optString("id"), t, "你改的");
                    build();
                }).setNegativeButton("取消", null);
        if (o != null) {
            boolean on = "active".equals(o.optString("state"));
            b.setNeutralButton(on ? "停用" : "删除", (d, w) -> {
                if (on) Lessons.update(this, o.optString("id"), "state", "off"); else Lessons.delete(this, o.optString("id"));
                build();
            });
        }
        b.show();
    }
}
