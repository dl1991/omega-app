package com.omega.ext.hub;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.omega.ext.OmegaExt;
import com.omega.ext.agents.AgentActivity;
import com.omega.ext.agents.HostBots;
import com.omega.ext.agents.WorkModes;
import com.omega.ext.avatar.AvatarInstaller;
import com.omega.ext.avatar.AvatarView;
import com.omega.ext.earn.EarnActivity;
import com.omega.ext.earn.EarnLedger;
import com.omega.ext.lessons.LessonsActivity;
import com.omega.ext.lessons.Lessons;
import com.omega.ext.nav.NavBridge;
import com.omega.ext.runtime.RuntimeActivity;
import com.omega.ext.ui.Ui;
import com.omega.ext.vd.CloudDemoActivity;
import com.omega.ext.voice.VoiceActivity;

import java.util.List;

/**
 * 「我的」（P13）：底部任务栏去掉后，所有入口收在这里。
 * 原版已有的能力直接跳原版页面（不重复造）；新加的能力进 ext 页面。
 */
public class HubActivity extends Activity {
    private LinearLayout body;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
    }

    @Override protected void onResume() {
        super.onResume();
        build();
    }

    private void build() {
        body = Ui.page(this, "我的", null);
        LinearLayout me = Ui.card(this);
        TextView avatar = Ui.text(this, "主", 20, Ui.INK, true);
        avatar.setGravity(android.view.Gravity.CENTER);
        avatar.setBackground(Ui.round(0xFF2A2638, Ui.dp(this, 999), Ui.LINE, 1));
        avatar.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(this, 52), Ui.dp(this, 52)));
        List<HostBots.Bot> bots = HostBots.list(this);
        me.addView(Ui.row(this, avatar, "主人", bots.size() + " 个智能体 · 本机运行", null, null));
        body.addView(me);

        body.addView(Ui.section(this, "智能体 · 形象和工作模式"));
        LinearLayout agents = Ui.card(this);
        int i = 0;
        for (final HostBots.Bot bot : bots) {
            AvatarView av = new AvatarView(this).setAvatar(AvatarInstaller.keyFor(this, bot.id, i));
            av.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(this, 44), Ui.dp(this, 44)));
            WorkModes.Mode m = WorkModes.get(this).active(bot.id);
            String sub = m == null ? "没有工作模式 · 只用角色设定" : "工作模式：" + m.name;
            if (i > 0) agents.addView(Ui.divider(this));
            agents.addView(Ui.row(this, av, bot.name.isEmpty() ? bot.id : bot.name, sub, Ui.pill(this, "编辑", 0),
                    v -> startActivity(new Intent(this, AgentActivity.class).putExtra("id", bot.id).putExtra("name", bot.name))));
            i++;
        }
        if (bots.isEmpty()) agents.addView(Ui.row(this, null, "还没有智能体", "在原版「我的 · 智能体」里新建后，这里会出现", null, v -> toOmega(3)));
        body.addView(agents);

        body.addView(Ui.section(this, "原来在任务栏的"));
        LinearLayout old = Ui.card(this);
        old.addView(Ui.row(this, glyph("☰"), "任务", null, arrow(), v -> toOmega(1)));
        old.addView(Ui.divider(this));
        old.addView(Ui.row(this, glyph("▣"), "设备与虚拟屏", null, arrow(), v -> toOmega(2)));
        old.addView(Ui.divider(this));
        old.addView(Ui.row(this, glyph("◐"), "原版「我的」", "设置、账号、外观都在这里", arrow(), v -> toOmega(3)));
        body.addView(old);

        body.addView(Ui.section(this, "能力"));
        LinearLayout cap = Ui.card(this);
        cap.addView(Ui.row(this, glyph("◉"), "语音双工", "边说边听，开口就能打断", arrow(), v -> startActivity(new Intent(this, VoiceActivity.class))));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("☁"), "虚拟屏 · 流云体", "多开窗口收成一朵，可拖可展开", arrow(), v -> startActivity(new Intent(this, CloudDemoActivity.class))));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("◎"), "记忆", "原版记忆页", arrow(), v -> toRoute("omega_legacy_memory")));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("⏰"), "主动", "原版主动页 + 随机间隔巡检", arrow(), v -> toRoute("omega_proactive")));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("⚖"), "权限与审批", "原版权限中心", arrow(), v -> toRoute("omega_perms_hub")));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("✦"), "模型 · Magpie", "原版 Magpie 聚合", arrow(), v -> toRoute("omega_magpie")));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("◇"), "插件 · MCP", "原版 MCP 页", arrow(), v -> toRoute("omega_legacy_mcp")));
        cap.addView(Ui.divider(this));
        EarnLedger.Summary s = EarnLedger.summary(this);
        cap.addView(Ui.row(this, glyph("¥"), "赚钱台账", "到账 " + EarnLedger.yuan(s.arrivedCents) + (s.targetCents > 0 ? " / " + EarnLedger.yuan(s.targetCents) : ""), arrow(),
                v -> startActivity(new Intent(this, EarnActivity.class))));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("↻"), "后台与教训", Lessons.count(this) + " 条教训", arrow(), v -> startActivity(new Intent(this, LessonsActivity.class))));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("▶"), "后台常驻与断点续跑", null, arrow(), v -> startActivity(new Intent(this, RuntimeActivity.class))));
        cap.addView(Ui.divider(this));
        cap.addView(Ui.row(this, glyph("✓"), "依赖与自检", "原版自检页", arrow(), v -> toRoute("omega_self_check")));
        body.addView(cap);

        body.addView(Ui.section(this, "界面"));
        LinearLayout ui = Ui.card(this);
        final boolean hidden = OmegaExt.prefs(this).getBoolean("hide_tab_bar", true);
        ui.addView(Ui.row(this, null, "隐藏底部任务栏", "改完重开 App 生效", Ui.pill(this, hidden ? "开" : "关", hidden ? Ui.OK : 0), v -> {
            OmegaExt.prefs(this).edit().putBoolean("hide_tab_bar", !hidden).apply();
            Ui.toast(this, "重开 App 后生效");
            build();
        }));
        body.addView(ui);
        if (!NavBridge.ready()) body.addView(Ui.note(this, "原版导航还没就绪：先回到对话页再进来，原版入口才能跳转。"));
    }

    private void toOmega(int tab) {
        if (NavBridge.openOmegaTab(tab)) finish(); else Ui.toast(this, "先回到对话页再试");
    }

    private void toRoute(String r) {
        if (NavBridge.openRoute(r)) finish(); else Ui.toast(this, "这个页面在原版里打不开（路由不在）");
    }

    private View glyph(String s) {
        TextView t = Ui.text(this, s, 14, 0xFFD2D2D6, false);
        t.setGravity(android.view.Gravity.CENTER);
        t.setBackground(Ui.round(Ui.CARD2, Ui.dp(this, 10), 0, 0));
        t.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(this, 32), Ui.dp(this, 32)));
        return t;
    }

    private View arrow() { return Ui.text(this, "›", 18, Ui.INK2, false); }
}
