package com.omega.ext.agents;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;

import com.omega.ext.avatar.AvatarInstaller;
import com.omega.ext.avatar.AvatarView;
import com.omega.ext.avatar.LibraryActivity;
import com.omega.ext.ui.Ui;

import java.util.List;

/**
 * 编辑智能体（P02 / P14）：形象（形象库三套毛绒任选）+ 工作模式（不同工作不同提示词）。
 * 名字和角色设定（系统提示词）沿用原版自己的编辑页（原版 SubAgent 已有 instructions），这里显示并说明叠加规则。
 */
public class AgentActivity extends Activity {
    private static final int PICK = 7;
    private String id, name;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        id = getIntent().getStringExtra("id");
        name = getIntent().getStringExtra("name");
    }

    @Override protected void onResume() { super.onResume(); build(); }

    private void build() {
        LinearLayout body = Ui.page(this, "编辑 · " + (name == null || name.isEmpty() ? id : name), null);
        AvatarView av = new AvatarView(this).setAvatar(AvatarInstaller.keyFor(this, id, 0));
        av.setState("think");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(Ui.dp(this, 150), Ui.dp(this, 150));
        lp.gravity = android.view.Gravity.CENTER_HORIZONTAL;
        av.setLayoutParams(lp);
        body.addView(av);
        LinearLayout row = Ui.hrow(this);
        row.setGravity(android.view.Gravity.CENTER);
        row.addView(Ui.pill(this, "从形象库换", Ui.ACCENT));
        row.setOnClickListener(v -> startActivityForResult(new Intent(this, LibraryActivity.class).putExtra("id", id), PICK));
        body.addView(row);

        String persona = "";
        for (HostBots.Bot bb : HostBots.list(this)) if (bb.id.equals(id)) persona = bb.instructions;
        body.addView(Ui.section(this, "角色设定（所有工作都带着 · 在原版智能体页修改）"));
        LinearLayout pc = Ui.card(this);
        pc.addView(Ui.row(this, null, persona.isEmpty() ? "（原版里还没写角色设定）" : clip(persona, 120), null, null, null));
        body.addView(pc);

        body.addView(Ui.section(this, "工作模式（不同工作用不同提示词）"));
        LinearLayout mc = Ui.card(this);
        final WorkModes wm = WorkModes.get(this);
        List<WorkModes.Mode> modes = wm.modes(id);
        String active = wm.activeId(id);
        int i = 0;
        for (final WorkModes.Mode m : modes) {
            if (i++ > 0) mc.addView(Ui.divider(this));
            boolean on = m.id.equals(active);
            mc.addView(Ui.row(this, null, m.name, clip(m.prompt, 40),
                    Ui.pill(this, on ? "当前" : "切换", on ? Ui.ACCENT : 0), v -> {
                        if (on) startActivity(new Intent(this, ModeEditActivity.class).putExtra("id", id).putExtra("mode", m.id));
                        else { wm.setActive(id, m.id); build(); }
                    }));
        }
        if (i > 0) mc.addView(Ui.divider(this));
        mc.addView(Ui.row(this, null, "＋ 新建工作模式", null, null,
                v -> startActivity(new Intent(this, ModeEditActivity.class).putExtra("id", id))));
        if (!active.isEmpty()) {
            mc.addView(Ui.divider(this));
            mc.addView(Ui.row(this, null, "不用工作模式（只用角色设定）", null, null, v -> { wm.setActive(id, ""); build(); }));
        }
        body.addView(mc);
        body.addView(Ui.note(this, "发给模型 = 角色设定 + 当前工作模式提示词 + 本次任务。点「当前」可编辑。"));

        body.addView(Ui.section(this, "提示词变量（只存本机）"));
        LinearLayout vc = Ui.card(this);
        org.json.JSONObject vars = wm.vars();
        java.util.Iterator<String> it = vars.keys();
        while (it.hasNext()) {
            final String k = it.next();
            vc.addView(Ui.row(this, null, "{{" + k + "}}", clip(vars.optString(k), 40), null, v -> editVar(k, vars.optString(k))));
        }
        vc.addView(Ui.row(this, null, "＋ 添加变量", null, null, v -> editVar("", "")));
        body.addView(vc);
    }

    private void editVar(String k, String v) {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        final EditText kk = Ui.field(this, "变量名，如 收货地址", k, false, false);
        final EditText vv = Ui.field(this, "值", v, false, false);
        l.addView(kk);
        l.addView(vv);
        new AlertDialog.Builder(this).setTitle("提示词变量").setView(l)
                .setPositiveButton("保存", (d, w) -> { WorkModes.get(this).setVar(kk.getText().toString().trim(), vv.getText().toString()); build(); })
                .setNeutralButton("删除", (d, w) -> { WorkModes.get(this).setVar(kk.getText().toString().trim(), null); build(); })
                .setNegativeButton("取消", null).show();
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        if (req == PICK && res == RESULT_OK && data != null) {
            String key = data.getStringExtra("key");
            if (key != null && AvatarInstaller.assign(this, id, key)) Ui.toast(this, "已换形象（原版列表下次刷新显示）");
        }
    }

    static String clip(String s, int n) {
        if (s == null) return "";
        s = s.replace('\n', ' ');
        return s.length() > n ? s.substring(0, n) + "…" : s;
    }
}
