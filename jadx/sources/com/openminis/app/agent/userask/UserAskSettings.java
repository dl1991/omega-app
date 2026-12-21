package com.openminis.app.agent.userask;

import android.content.Context;
import com.openminis.app.tools.AgentToolSwitch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskSettings.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskSettings;", "", "<init>", "()V", "isEnabled", "", "context", "Landroid/content/Context;", "setEnabled", "", "enabled", "timeoutMinutes", "", "setTimeoutMinutes", "minutes", "notifyInBackground", "setNotifyInBackground", "on", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskSettings {
    public static final int $stable = 0;
    public static final UserAskSettings INSTANCE = new UserAskSettings();

    private UserAskSettings() {
    }

    public final boolean isEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AgentToolSwitch.USER_ASK.isEnabled(context);
    }

    public final void setEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        AgentToolSwitch.USER_ASK.setEnabled(context, enabled);
    }

    public final int timeoutMinutes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UserAskSettingsSpec.INSTANCE.clampTimeout(AgentToolSwitch.INSTANCE.prefs$app_githubDebug(context).getInt(UserAskSettingsSpec.TIMEOUT_MINUTES_KEY, 5));
    }

    public final void setTimeoutMinutes(Context context, int minutes) {
        Intrinsics.checkNotNullParameter(context, "context");
        AgentToolSwitch.INSTANCE.prefs$app_githubDebug(context).edit().putInt(UserAskSettingsSpec.TIMEOUT_MINUTES_KEY, UserAskSettingsSpec.INSTANCE.clampTimeout(minutes)).apply();
    }

    public final boolean notifyInBackground(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AgentToolSwitch.INSTANCE.prefs$app_githubDebug(context).getBoolean(UserAskSettingsSpec.NOTIFY_IN_BACKGROUND_KEY, true);
    }

    public final void setNotifyInBackground(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        AgentToolSwitch.INSTANCE.prefs$app_githubDebug(context).edit().putBoolean(UserAskSettingsSpec.NOTIFY_IN_BACKGROUND_KEY, on).apply();
    }
}
