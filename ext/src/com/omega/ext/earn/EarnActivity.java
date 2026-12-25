package com.omega.ext.earn;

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
import java.util.Map;

/** 赚钱台账页（P12）。发起提现等不可逆动作由原版权限中心先问主人；这里只记账、核账、算缺口。 */
public class EarnActivity extends Activity {
    @Override protected void onResume() { super.onResume(); build(); }

    private void build() {
        LinearLayout body = Ui.page(this, "赚钱", null);
        EarnLedger.Summary s = EarnLedger.summary(this);
        LinearLayout top = Ui.card(this);
        top.setPadding(Ui.dp(this, 16), Ui.dp(this, 14), Ui.dp(this, 16), Ui.dp(this, 14));
        top.addView(Ui.text(this, s.targetCents > 0 ? "大目标 " + EarnLedger.yuan(s.targetCents) + " · 剩 " + s.daysLeft + " 天 · 只算真到账" : "还没设大目标", 12, Ui.INK2, false));
        top.addView(Ui.text(this, EarnLedger.yuan(s.arrivedCents), 32, Ui.INK, true));
        top.addView(Ui.text(this, "已提现到账" + (s.bookedCents > 0 ? " · 账面另有 " + EarnLedger.yuan(s.bookedCents) + "（不算）" : ""), 12, Ui.INK2, false));
        if (s.targetCents > 0) top.addView(Ui.text(this, "还差 " + EarnLedger.yuan(s.gapCents) + " · 需日均 " + EarnLedger.yuan(s.needPerDayCents)
                + "\n自动接管：已跑通的路子近 7 天日均 " + EarnLedger.yuan(s.provenPerDayCents) + "，剩下每天 " + EarnLedger.yuan(s.newPerDayCents) + " 由新实验补", 12.5f, 0xFFD2D2D6, false));
        top.setOnClickListener(v -> setTarget());
        body.addView(top);

        body.addView(Ui.section(this, "按路子（只算到账）"));
        LinearLayout rc = Ui.card(this);
        for (Map.Entry<String, Long> e : s.byRoute.entrySet())
            rc.addView(Ui.row(this, null, e.getKey().isEmpty() ? "未命名" : e.getKey(), "累计到账 " + EarnLedger.yuan(e.getValue()), null, null));
        if (s.byRoute.isEmpty()) rc.addView(Ui.row(this, null, "还没有到账", "小队跑通一条路子、真提现到账后才会出现在这里", null, null));
        body.addView(rc);

        body.addView(Ui.section(this, "流水 · 只追加，可核"));
        LinearLayout lc = Ui.card(this);
        JSONArray a = EarnLedger.lines(this);
        SimpleDateFormat f = new SimpleDateFormat("MM-dd HH:mm", Locale.CHINA);
        for (int i = a.length() - 1; i >= 0 && i >= a.length() - 30; i--) {
            JSONObject o = a.optJSONObject(i);
            String type = o.optString("type");
            String title = (EarnLedger.ARRIVED.equals(type) ? "到账 +" : EarnLedger.WITHDRAW_REQ.equals(type) ? "申请提现 " : "账面 ") + EarnLedger.yuan(o.optLong("cents"));
            String sub = f.format(new Date(o.optLong("t"))) + " · " + o.optString("route") + (o.optString("withdraw").isEmpty() ? "" : " · 对上 #" + o.optString("withdraw"));
            lc.addView(Ui.row(this, null, title, sub, EarnLedger.ARRIVED.equals(type) ? Ui.pill(this, "已核", Ui.OK) : null, null));
        }
        if (a.length() == 0) lc.addView(Ui.row(this, null, "暂无流水", null, null, null));
        body.addView(lc);
        body.addView(Ui.button(this, "记一笔", false, v -> addLine()));
    }

    private void setTarget() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        final EditText amt = Ui.field(this, "目标金额（元）", "", false, false);
        final EditText days = Ui.field(this, "多少天内", "", false, false);
        l.addView(amt);
        l.addView(days);
        new AlertDialog.Builder(this).setTitle("大目标").setView(l).setPositiveButton("保存", (d, w) -> {
            try {
                long cents = Math.round(Double.parseDouble(amt.getText().toString()) * 100);
                long ms = System.currentTimeMillis() + Long.parseLong(days.getText().toString()) * 86400000L;
                EarnLedger.setTarget(this, cents, ms);
                build();
            } catch (Exception e) { Ui.toast(this, "数字不对"); }
        }).setNegativeButton("取消", null).show();
    }

    private void addLine() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        final EditText type = Ui.field(this, "类型：到账 / 申请提现 / 账面", "到账", false, false);
        final EditText route = Ui.field(this, "路子", "", false, false);
        final EditText amt = Ui.field(this, "金额（元）", "", false, false);
        final EditText wid = Ui.field(this, "提现申请编号（到账必填）", "", false, false);
        final EditText proof = Ui.field(this, "收款凭证（截图路径/流水号，到账必填）", "", false, false);
        l.addView(type); l.addView(route); l.addView(amt); l.addView(wid); l.addView(proof);
        new AlertDialog.Builder(this).setTitle("记一笔").setView(l).setPositiveButton("记下", (d, w) -> {
            try {
                String t = type.getText().toString().contains("到账") ? EarnLedger.ARRIVED : type.getText().toString().contains("提现") ? EarnLedger.WITHDRAW_REQ : EarnLedger.BOOKED;
                long cents = Math.round(Double.parseDouble(amt.getText().toString()) * 100);
                if (!EarnLedger.add(this, t, route.getText().toString(), cents, proof.getText().toString(), wid.getText().toString()))
                    Ui.toast(this, "到账要对上提现申请和凭证");
                build();
            } catch (Exception e) { Ui.toast(this, "数字不对"); }
        }).setNegativeButton("取消", null).show();
    }
}
