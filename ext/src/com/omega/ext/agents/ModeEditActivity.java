package com.omega.ext.agents;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;

import com.omega.ext.ui.Ui;

/** 编辑一个工作模式（P14 右图）：名字 + 提示词（支持 {{变量}}）+ 能用的工具 + 指定模型。 */
public class ModeEditActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        final String agent = getIntent().getStringExtra("id");
        final String modeId = getIntent().getStringExtra("mode");
        final WorkModes wm = WorkModes.get(this);
        WorkModes.Mode found = null;
        if (modeId != null) for (WorkModes.Mode m : wm.modes(agent)) if (m.id.equals(modeId)) found = m;
        final WorkModes.Mode mode = found != null ? found : new WorkModes.Mode();

        LinearLayout body = Ui.page(this, found == null ? "新建工作模式" : "工作模式 · " + mode.name, null);
        body.addView(Ui.section(this, "名字"));
        final EditText name = Ui.field(this, "比价 / 读论文 / 找机会…", mode.name, false, false);
        body.addView(name);
        body.addView(Ui.section(this, "提示词"));
        final EditText prompt = Ui.field(this, "这个模式下怎么做事。可用 {{变量名}} 引用本机变量。", mode.prompt, true, false);
        prompt.setMinLines(8);
        body.addView(prompt);
        body.addView(Ui.section(this, "这个模式能用的工具（逗号分隔，留空 = 跟随智能体）"));
        final EditText tools = Ui.field(this, "browser, files, calendar, mail, phone_app, mcp:…", android.text.TextUtils.join(", ", mode.tools), false, false);
        body.addView(tools);
        body.addView(Ui.section(this, "指定模型（留空 = 跟随默认 / Magpie 设置）"));
        final EditText model = Ui.field(this, "模型名", mode.model, false, false);
        body.addView(model);
        body.addView(Ui.note(this, "工具和模型字段先记录，由原版工具门和模型组读取的接线见 docs/HOOKS.md「待接」；提示词立即生效。"));

        body.addView(Ui.button(this, "保存", true, v -> {
            String n = name.getText().toString().trim();
            if (n.isEmpty()) { Ui.toast(this, "先起个名字"); return; }
            mode.name = n;
            mode.prompt = prompt.getText().toString();
            mode.model = model.getText().toString().trim();
            mode.tools.clear();
            for (String t : tools.getText().toString().split("[,，]")) if (!t.trim().isEmpty()) mode.tools.add(t.trim());
            wm.save(agent, mode);
            finish();
        }));
        if (found != null) body.addView(Ui.button(this, "删除这个模式", false, v -> { wm.delete(agent, mode.id); finish(); }));
        LinearLayout preview = Ui.card(this);
        body.addView(Ui.section(this, "预览：发给模型的提示词"));
        String persona = "";
        for (HostBots.Bot bb : HostBots.list(this)) if (bb.id.equals(agent)) persona = bb.instructions;
        final String per = persona;
        final android.widget.TextView pv = Ui.text(this, "", 13, Ui.INK2, false);
        pv.setPadding(Ui.dp(this, 16), Ui.dp(this, 12), Ui.dp(this, 16), Ui.dp(this, 12));
        preview.addView(pv);
        body.addView(preview);
        Runnable upd = () -> {
            WorkModes.Mode tmp = new WorkModes.Mode();
            tmp.name = name.getText().toString();
            tmp.prompt = prompt.getText().toString();
            pv.setText(previewOf(per, tmp, wm));
        };
        upd.run();
        android.text.TextWatcher w = new android.text.TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b2, int c) {}
            public void onTextChanged(CharSequence s, int a, int b2, int c) {}
            public void afterTextChanged(android.text.Editable e) { upd.run(); }
        };
        name.addTextChangedListener(w);
        prompt.addTextChangedListener(w);
    }

    static String previewOf(String persona, WorkModes.Mode m, WorkModes wm) {
        String p = m.prompt == null ? "" : m.prompt;
        org.json.JSONObject v = wm.vars();
        java.util.Iterator<String> it = v.keys();
        while (it.hasNext()) { String k = it.next(); p = p.replace("{{" + k + "}}", v.optString(k)); }
        return (persona == null || persona.isEmpty() ? "" : persona.trim() + "\n\n") + "【当前工作模式：" + m.name + "】\n" + p.trim();
    }
}
