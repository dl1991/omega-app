package com.omegabot.ui;

import android.net.Uri;
import kotlin.Metadata;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/omegabot/ui/OmegaRoutes;", "", "<init>", "()V", "HOME", "", "APPEARANCE", "PROACTIVE", "CONTROL", "MAGPIE", "TASTE", "SETTINGS", "ONBOARDING", "APP_ACCESS", "VOICE_TEST", "SELF_CHECK", "A11Y_GUIDE", "PERMS_HUB", "PC_LINK", "LEGACY_SOUL", "LEGACY_SKILLS", "LEGACY_MEMORY", "LEGACY_MCP", "PLAN", "plan", "goal", "id", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaRoutes {
    public static final int $stable = 0;
    public static final String A11Y_GUIDE = "omega_a11y_guide";
    public static final String APPEARANCE = "omega_appearance";
    public static final String APP_ACCESS = "omega_app_access";
    public static final String CONTROL = "omega_control";
    public static final String HOME = "omega_home";
    public static final OmegaRoutes INSTANCE = new OmegaRoutes();
    public static final String LEGACY_MCP = "omega_legacy_mcp";
    public static final String LEGACY_MEMORY = "omega_legacy_memory";
    public static final String LEGACY_SKILLS = "omega_legacy_skills";
    public static final String LEGACY_SOUL = "omega_legacy_soul";
    public static final String MAGPIE = "omega_magpie";
    public static final String ONBOARDING = "omega_onboarding";
    public static final String PC_LINK = "omega_pc_link";
    public static final String PERMS_HUB = "omega_perms_hub";
    public static final String PLAN = "omega_plan?goal={goal}&id={id}";
    public static final String PROACTIVE = "omega_proactive";
    public static final String SELF_CHECK = "omega_self_check";
    public static final String SETTINGS = "omega_settings";
    public static final String TASTE = "omega_taste";
    public static final String VOICE_TEST = "omega_voice_test";

    private OmegaRoutes() {
    }

    public static /* synthetic */ String plan$default(OmegaRoutes omegaRoutes, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return omegaRoutes.plan(str, str2);
    }

    public final String plan(String goal, String id) {
        return "omega_plan?goal=" + Uri.encode(goal == null ? "" : goal) + "&id=" + (id != null ? id : "");
    }
}
