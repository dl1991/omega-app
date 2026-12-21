package com.openminis.app.agent.jobs;

import android.content.Context;
import com.openminis.app.tools.AgentToolSwitch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentSettings.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentSettings;", "", "<init>", "()V", "PREFS", "", "KEY_ENABLED", "isEnabled", "", "context", "Landroid/content/Context;", "setEnabled", "", "enabled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentSettings {
    public static final int $stable = 0;
    public static final AgentSettings INSTANCE = new AgentSettings();
    public static final String KEY_ENABLED = "agent.helpers.enabled";
    public static final String PREFS = "agent_settings";

    private AgentSettings() {
    }

    public final boolean isEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AgentToolSwitch.AGENTS.isEnabled(context);
    }

    public final void setEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        AgentToolSwitch.AGENTS.setEnabled(context, enabled);
    }
}
