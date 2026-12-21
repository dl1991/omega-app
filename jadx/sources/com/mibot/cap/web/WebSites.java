package com.mibot.cap.web;

import android.content.Context;
import android.webkit.WebViewDatabase;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebSites.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/WebSites;", "", "<init>", "()V", "registry", "Lcom/mibot/cap/web/SiteRegistry;", "context", "Landroid/content/Context;", "login", "Lcom/mibot/cap/web/WebLogin;", "logoutAll", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSites {
    public static final int $stable = 0;
    public static final WebSites INSTANCE = new WebSites();

    private WebSites() {
    }

    public final SiteRegistry registry(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return WebOwner.INSTANCE.of(context).getWebSites();
    }

    public final WebLogin login(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new WebLogin(WebTab.INSTANCE.cookieManager(), WebTab.INSTANCE.webStorage(), registry(context));
    }

    public final void logoutAll(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        WebTab tmp = new WebTab(applicationContext, "clear", Routes.SETTINGS, null, null, 24, null);
        try {
            login(context).logoutAll(CollectionsKt.listOf(tmp.getView()), WebViewDatabase.getInstance(context));
        } finally {
            tmp.destroy();
        }
    }
}
