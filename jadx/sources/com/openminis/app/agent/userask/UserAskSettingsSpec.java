package com.openminis.app.agent.userask;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskSettingsSpec;", "", "<init>", "()V", "ENABLED_KEY", "", "TIMEOUT_MINUTES_KEY", "NOTIFY_IN_BACKGROUND_KEY", "DEFAULT_NOTIFY_IN_BACKGROUND", "", "DEFAULT_ENABLED", "DEFAULT_TIMEOUT_MINUTES", "", "MAX_TIMEOUT_MINUTES", "TIMEOUT_CHOICES", "", "getTIMEOUT_CHOICES", "()Ljava/util/List;", "clampTimeout", "m", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskSettingsSpec {
    public static final boolean DEFAULT_ENABLED = true;
    public static final boolean DEFAULT_NOTIFY_IN_BACKGROUND = true;
    public static final int DEFAULT_TIMEOUT_MINUTES = 5;
    public static final String ENABLED_KEY = "agent.tools.userAsk.enabled";
    public static final int MAX_TIMEOUT_MINUTES = 1440;
    public static final String NOTIFY_IN_BACKGROUND_KEY = "agent.tools.userAsk.notifyInBackground";
    public static final String TIMEOUT_MINUTES_KEY = "agent.tools.userAsk.timeoutMinutes";
    public static final UserAskSettingsSpec INSTANCE = new UserAskSettingsSpec();
    private static final List<Integer> TIMEOUT_CHOICES = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 5, 10, 30, 60, 0});
    public static final int $stable = 8;

    private UserAskSettingsSpec() {
    }

    public final List<Integer> getTIMEOUT_CHOICES() {
        return TIMEOUT_CHOICES;
    }

    public final int clampTimeout(int m) {
        return RangesKt.coerceIn(m, 0, MAX_TIMEOUT_MINUTES);
    }
}
