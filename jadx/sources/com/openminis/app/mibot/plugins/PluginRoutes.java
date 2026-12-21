package com.openminis.app.mibot.plugins;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginScreens.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginRoutes;", "", "<init>", "()V", "MARKET", "", "DETAIL", "detail", "fullName", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginRoutes {
    public static final int $stable = 0;
    public static final String DETAIL = "mibot_plugin/{name}";
    public static final PluginRoutes INSTANCE = new PluginRoutes();
    public static final String MARKET = "mibot_plugins";

    private PluginRoutes() {
    }

    public final String detail(String fullName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        return "mibot_plugin/" + Uri.encode(fullName);
    }
}
