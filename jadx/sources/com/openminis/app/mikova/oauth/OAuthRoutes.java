package com.openminis.app.mikova.oauth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthContainerScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/mikova/oauth/OAuthRoutes;", "", "<init>", "()V", "CONTAINER", "", "container", "serviceId", "mode", "Lcom/openminis/app/mikova/oauth/OAuthMode;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthRoutes {
    public static final int $stable = 0;
    public static final String CONTAINER = "mikova_oauth/{sid}/{mode}";
    public static final OAuthRoutes INSTANCE = new OAuthRoutes();

    private OAuthRoutes() {
    }

    public final String container(String serviceId, OAuthMode mode) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return "mikova_oauth/" + serviceId + "/" + mode.name();
    }
}
