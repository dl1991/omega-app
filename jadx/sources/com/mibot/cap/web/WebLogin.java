package com.mibot.cap.web;

import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import androidx.autofill.HintConstants;
import androidx.webkit.ProxyConfig;
import com.mibot.core.cap.web.WebUrlPolicy;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebLogin.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\"\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/web/WebLogin;", "", "cookies", "Landroid/webkit/CookieManager;", Routes.STORAGE, "Landroid/webkit/WebStorage;", "registry", "Lcom/mibot/cap/web/SiteRegistry;", "<init>", "(Landroid/webkit/CookieManager;Landroid/webkit/WebStorage;Lcom/mibot/cap/web/SiteRegistry;)V", "logout", "", "host", "", "logoutAll", "", "views", "", "Landroid/webkit/WebView;", "database", "Landroid/webkit/WebViewDatabase;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebLogin {
    private final CookieManager cookies;
    private final SiteRegistry registry;
    private final WebStorage storage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WebLogin(CookieManager cookies, WebStorage storage, SiteRegistry registry) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.cookies = cookies;
        this.storage = storage;
        this.registry = registry;
    }

    public final int logout(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String h = WebUrlPolicy.INSTANCE.host("https://" + StringsKt.trim((CharSequence) host).toString());
        char c = 0;
        if (h == null) {
            return 0;
        }
        int expired = 0;
        for (String d : INSTANCE.domainsFor(h)) {
            String[] strArr = new String[2];
            strArr[c] = ProxyConfig.MATCH_HTTPS;
            strArr[1] = ProxyConfig.MATCH_HTTP;
            for (String scheme : CollectionsKt.listOf((Object[]) strArr)) {
                String url = scheme + "://" + d + "/";
                List<String> listCookieNames = INSTANCE.cookieNames(this.cookies.getCookie(url));
                for (String name : listCookieNames) {
                    Iterable $this$forEach$iv = INSTANCE.expiryLines(name, d);
                    for (Object element$iv : $this$forEach$iv) {
                        String it = (String) element$iv;
                        this.cookies.setCookie(url, it);
                    }
                }
                if (Intrinsics.areEqual(scheme, ProxyConfig.MATCH_HTTPS)) {
                    expired += listCookieNames.size();
                }
                this.storage.deleteOrigin(scheme + "://" + d);
            }
            this.storage.deleteOrigin("https://www." + d);
            c = 0;
        }
        this.cookies.flush();
        SiteRegistry siteRegistry = this.registry;
        if (siteRegistry != null) {
            siteRegistry.remove(h);
        }
        return expired;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logoutAll$default(WebLogin webLogin, List list, WebViewDatabase webViewDatabase, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            webViewDatabase = null;
        }
        webLogin.logoutAll(list, webViewDatabase);
    }

    public final void logoutAll(List<? extends WebView> views, WebViewDatabase database) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(views, "views");
        this.cookies.removeSessionCookies(null);
        this.cookies.removeAllCookies(null);
        this.cookies.flush();
        this.storage.deleteAllData();
        List<? extends WebView> $this$forEach$iv = views;
        for (Object element$iv : $this$forEach$iv) {
            WebView it = (WebView) element$iv;
            try {
                Result.Companion companion = Result.INSTANCE;
                WebLogin webLogin = this;
                it.clearCache(true);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (database != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                WebLogin webLogin2 = this;
                database.clearHttpAuthUsernamePassword();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        SiteRegistry siteRegistry = this.registry;
        if (siteRegistry != null) {
            siteRegistry.clear();
        }
    }

    /* JADX INFO: compiled from: WebLogin.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0006J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¨\u0006\r"}, d2 = {"Lcom/mibot/cap/web/WebLogin$Companion;", "", "<init>", "()V", "domainsFor", "", "", "host", "cookieNames", "header", "expiryLines", HintConstants.AUTOFILL_HINT_NAME, "domain", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> domainsFor(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String top = WebUrlPolicy.INSTANCE.registrable(host);
            if (top == null) {
                return CollectionsKt.listOf(host);
            }
            List out = new ArrayList();
            String d = host;
            while (true) {
                out.add(d);
                if (Intrinsics.areEqual(d, top) || !StringsKt.contains$default((CharSequence) d, '.', false, 2, (Object) null)) {
                    break;
                }
                d = StringsKt.substringAfter$default(d, '.', (String) null, 2, (Object) null);
            }
            return out;
        }

        public final List<String> cookieNames(String header) {
            Iterable $this$map$iv = StringsKt.split$default((CharSequence) (header == null ? "" : header), new char[]{';'}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(it, '=', (String) null, 2, (Object) null)).toString());
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it2 = (String) element$iv$iv;
                if (it2.length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            return CollectionsKt.distinct((List) destination$iv$iv2);
        }

        public final List<String> expiryLines(String name, String domain) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(domain, "domain");
            return CollectionsKt.listOf((Object[]) new String[]{name + "=; Max-Age=0; Path=/", name + "=; Max-Age=0; Path=/; Domain=." + domain});
        }
    }
}
