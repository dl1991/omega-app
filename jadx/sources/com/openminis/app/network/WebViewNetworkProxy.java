package com.openminis.app.network;

import android.net.Uri;
import android.webkit.HttpAuthHandler;
import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import androidx.webkit.WebViewFeature;
import com.openminis.app.logging.AppLogger;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebViewNetworkProxy.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J,\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/network/WebViewNetworkProxy;", "", "<init>", "()V", "TAG", "", "REALM", "direct", "Ljava/util/concurrent/Executor;", "applied", "credentials", "Lkotlin/Pair;", "isSupported", "", "apply", "", "snapshot", "Lcom/openminis/app/network/NetworkRuntime$Snapshot;", "answerAuth", "handler", "Landroid/webkit/HttpAuthHandler;", "host", "realm", "pageUrl", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewNetworkProxy {
    private static final String REALM = "Minis";
    private static final String TAG = "Network";
    private static volatile String applied;
    private static volatile Pair<String, String> credentials;
    public static final WebViewNetworkProxy INSTANCE = new WebViewNetworkProxy();
    private static final Executor direct = new Executor() { // from class: com.openminis.app.network.WebViewNetworkProxy$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    public static final int $stable = 8;

    private WebViewNetworkProxy() {
    }

    public final boolean isSupported() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebViewNetworkProxy webViewNetworkProxy = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(WebViewFeature.isFeatureSupported(WebViewFeature.PROXY_OVERRIDE)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final void apply(NetworkRuntime.Snapshot snapshot) {
        String want;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        SocksEndpoint ep = snapshot.endpoint(NetworkScope.BROWSER.getTag());
        Pair<String, String> pair = null;
        Integer hp = ep != null ? ep.getHttpPort() : null;
        if (hp == null) {
            want = null;
        } else {
            int it = hp.intValue();
            want = "127.0.0.1:" + it;
        }
        if (Intrinsics.areEqual(want, applied)) {
            if (ep != null && hp != null) {
                pair = TuplesKt.to(ep.getTag(), ep.getPassword());
            }
            credentials = pair;
            return;
        }
        if (!isSupported()) {
            if (want != null) {
                AppLogger.INSTANCE.warning("Network", "[Net][Browser] this WebView has no PROXY_OVERRIDE: the browser stays direct");
                return;
            }
            return;
        }
        try {
            if (want == null) {
                credentials = null;
                ProxyController.getInstance().clearProxyOverride(direct, new Runnable() { // from class: com.openminis.app.network.WebViewNetworkProxy$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewNetworkProxy.apply$lambda$3();
                    }
                });
                AppLogger.INSTANCE.info("Network", "[Net][Browser] WebView -> direct (override cleared)");
            } else {
                Intrinsics.checkNotNull(ep);
                credentials = TuplesKt.to(ep.getTag(), ep.getPassword());
                ProxyConfig config = new ProxyConfig.Builder().addProxyRule("http://" + want).addBypassRule("localhost").addBypassRule("127.0.0.1").addBypassRule("[::1]").build();
                Intrinsics.checkNotNullExpressionValue(config, "build(...)");
                ProxyController.getInstance().setProxyOverride(config, direct, new Runnable() { // from class: com.openminis.app.network.WebViewNetworkProxy$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebViewNetworkProxy.apply$lambda$4();
                    }
                });
                AppLogger.INSTANCE.info("Network", "[Net][Browser] WebView -> local entry " + want + " (tag=" + ep.getTag() + ")");
            }
            applied = want;
        } catch (Throwable t) {
            AppLogger.INSTANCE.error("Network", "[Net][Browser] proxy override failed: " + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void apply$lambda$3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void apply$lambda$4() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r4.equals("127.0.0.1") != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
    
        if (r4.equals("::1") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
    
        if (r4.equals("localhost") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007d, code lost:
    
        return false;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean answerAuth(HttpAuthHandler handler, String host, String realm, String pageUrl) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(handler, "handler");
        Pair<String, String> pair = credentials;
        if (pair == null || !Intrinsics.areEqual(realm, REALM)) {
            return false;
        }
        String str = null;
        if (host != null && !Intrinsics.areEqual(host, "127.0.0.1") && !Intrinsics.areEqual(host, "localhost") && !StringsKt.startsWith$default(host, "127.0.0.1:", false, 2, (Object) null)) {
            return false;
        }
        if (pageUrl != null) {
            WebViewNetworkProxy webViewNetworkProxy = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Uri.parse(pageUrl).getHost());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            str = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1204607085:
                    break;
                case 57585:
                    break;
                case 1505998205:
                    break;
            }
        }
        handler.proceed(pair.getFirst(), pair.getSecond());
        return true;
    }
}
