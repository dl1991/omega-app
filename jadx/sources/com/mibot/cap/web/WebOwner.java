package com.mibot.cap.web;

import android.content.Context;
import com.mibot.cap.web.cdp.WebDevtools;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebOwner.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/mibot/cap/web/WebOwner;", "", "webDevtools", "Lcom/mibot/cap/web/cdp/WebDevtools;", "getWebDevtools", "()Lcom/mibot/cap/web/cdp/WebDevtools;", "webSites", "Lcom/mibot/cap/web/SiteRegistry;", "getWebSites", "()Lcom/mibot/cap/web/SiteRegistry;", "tabBudget", "Lcom/mibot/cap/web/TabBudget;", "getTabBudget", "()Lcom/mibot/cap/web/TabBudget;", "pageKeeper", "Lcom/mibot/cap/web/PageKeeper;", "getPageKeeper", "()Lcom/mibot/cap/web/PageKeeper;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebOwner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    PageKeeper getPageKeeper();

    TabBudget getTabBudget();

    WebDevtools getWebDevtools();

    SiteRegistry getWebSites();

    /* JADX INFO: compiled from: WebOwner.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/WebOwner$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/cap/web/WebOwner;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final WebOwner of(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            WebOwner webOwner = applicationContext instanceof WebOwner ? (WebOwner) applicationContext : null;
            if (webOwner == null) {
                throw new IllegalStateException(("the Application (" + context.getApplicationContext().getClass().getName() + ") must implement WebOwner to give the browser's shared state").toString());
            }
            return webOwner;
        }
    }
}
