package com.omegabot.ui;

import kotlin.Metadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/omegabot/ui/OmegaShellDebug;", "", "<init>", "()V", "openDrawer", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getOpenDrawer", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "openEngine", "getOpenEngine", "menuForFirstRow", "getMenuForFirstRow", "route", "", "getRoute", "appearanceAnchor", "getAppearanceAnchor", "openChat", "getOpenChat", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaShellDebug {
    public static final OmegaShellDebug INSTANCE = new OmegaShellDebug();
    private static final MutableStateFlow<Boolean> openDrawer = StateFlowKt.MutableStateFlow(false);
    private static final MutableStateFlow<Boolean> openEngine = StateFlowKt.MutableStateFlow(false);
    private static final MutableStateFlow<Boolean> menuForFirstRow = StateFlowKt.MutableStateFlow(false);
    private static final MutableStateFlow<String> route = StateFlowKt.MutableStateFlow(null);
    private static final MutableStateFlow<String> appearanceAnchor = StateFlowKt.MutableStateFlow(null);
    private static final MutableStateFlow<Boolean> openChat = StateFlowKt.MutableStateFlow(false);
    public static final int $stable = 8;

    private OmegaShellDebug() {
    }

    public final MutableStateFlow<Boolean> getOpenDrawer() {
        return openDrawer;
    }

    public final MutableStateFlow<Boolean> getOpenEngine() {
        return openEngine;
    }

    public final MutableStateFlow<Boolean> getMenuForFirstRow() {
        return menuForFirstRow;
    }

    public final MutableStateFlow<String> getRoute() {
        return route;
    }

    public final MutableStateFlow<String> getAppearanceAnchor() {
        return appearanceAnchor;
    }

    public final MutableStateFlow<Boolean> getOpenChat() {
        return openChat;
    }
}
