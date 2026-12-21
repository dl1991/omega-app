package com.openminis.app.tools;

import android.content.Context;
import android.content.SharedPreferences;
import com.openminis.app.agent.jobs.AgentSettings;
import com.openminis.app.agent.userask.UserAskPromptText;
import com.openminis.app.agent.userask.UserAskSettingsSpec;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentToolSwitch.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/tools/AgentToolSwitch;", "", "key", "", "defaultValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getKey", "()Ljava/lang/String;", "getDefaultValue", "()Z", "BROWSER", "AGENTS", "USER_ASK", "isEnabled", "context", "Landroid/content/Context;", "setEnabled", "", "enabled", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AgentToolSwitch {
    BROWSER("agent.tools.browser.enabled", true),
    AGENTS("agent.tools.agents.enabled", true),
    USER_ASK(UserAskSettingsSpec.ENABLED_KEY, true);

    private static final String MIGRATION_KEY = "agent.tools.granular.v1.migrated";
    public static final String PREFS = "agent_settings";
    private final boolean defaultValue;
    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    AgentToolSwitch(String key, boolean defaultValue) {
        this.key = key;
        this.defaultValue = defaultValue;
    }

    public final boolean getDefaultValue() {
        return this.defaultValue;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean isEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.prefs$app_githubDebug(context).getBoolean(this.key, this.defaultValue);
    }

    public final void setEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        INSTANCE.prefs$app_githubDebug(context).edit().putBoolean(this.key, enabled).apply();
    }

    /* JADX INFO: compiled from: AgentToolSwitch.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/tools/AgentToolSwitch$Companion;", "", "<init>", "()V", "PREFS", "", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "prefs$app_githubDebug", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "governing", "Lcom/openminis/app/tools/AgentToolSwitch;", "toolName", "isToolEnabled", "", "MIGRATION_KEY", "migrateLegacyIfNeeded", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SharedPreferences prefs$app_githubDebug(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getApplicationContext().getSharedPreferences("agent_settings", 0);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        
            if (r2.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_TOOL_NAME) == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
        
            return com.openminis.app.tools.AgentToolSwitch.AGENTS;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
        
            if (r2.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_STATUS_TOOL_NAME) == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        
            if (r2.equals("subagent_task") == false) goto L23;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final AgentToolSwitch governing(String toolName) {
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            switch (toolName.hashCode()) {
                case -774747152:
                    if (toolName.equals(BrowserUseTool.NAME)) {
                        return AgentToolSwitch.BROWSER;
                    }
                    return null;
                case -266160123:
                    if (toolName.equals(UserAskPromptText.TOOL_NAME)) {
                        return AgentToolSwitch.USER_ASK;
                    }
                    return null;
                case 330415103:
                    break;
                case 1646048447:
                    break;
                case 1727728236:
                    break;
                default:
                    return null;
            }
        }

        public final boolean isToolEnabled(Context context, String toolName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            AgentToolSwitch agentToolSwitchGoverning = governing(toolName);
            if (agentToolSwitchGoverning != null) {
                return agentToolSwitchGoverning.isEnabled(context);
            }
            return true;
        }

        public final void migrateLegacyIfNeeded(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences p = prefs$app_githubDebug(context);
            if (p.getBoolean(AgentToolSwitch.MIGRATION_KEY, false)) {
                return;
            }
            p.edit().putBoolean(AgentToolSwitch.MIGRATION_KEY, true).apply();
            if (!p.contains(AgentToolSwitch.AGENTS.getKey()) && p.contains(AgentSettings.KEY_ENABLED)) {
                boolean legacy = p.getBoolean(AgentSettings.KEY_ENABLED, true);
                p.edit().putBoolean(AgentToolSwitch.AGENTS.getKey(), legacy).apply();
            }
        }
    }

    public static EnumEntries<AgentToolSwitch> getEntries() {
        return $ENTRIES;
    }
}
