package com.openminis.app.ui.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.browser.GoogleAuthRouter;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.WebViewNetworkProxy;
import com.openminis.app.ui.browser.BrowserExternalSchemeHandler;
import com.openminis.app.ui.webview.WebViewRenderProcess;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebViewHolder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\"\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tH\u0016¨\u0006\u0017"}, d2 = {"com/openminis/app/ui/preview/WebViewHolder$webView$1$2", "Landroid/webkit/WebViewClient;", "onReceivedHttpAuthRequest", "", "view", "Landroid/webkit/WebView;", "handler", "Landroid/webkit/HttpAuthHandler;", "host", "", "realm", "onRenderProcessGone", "", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "shouldOverrideUrlLoading", "request", "Landroid/webkit/WebResourceRequest;", "onPageStarted", ImagesContract.URL, "favicon", "Landroid/graphics/Bitmap;", "onPageFinished", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewHolder$webView$1$2 extends WebViewClient {
    final /* synthetic */ WebView $this_apply;
    final /* synthetic */ WebViewHolder this$0;

    WebViewHolder$webView$1$2(WebViewHolder $receiver, WebView $receiver2) {
        this.this$0 = $receiver;
        this.$this_apply = $receiver2;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
        if (handler != null) {
            if (WebViewNetworkProxy.INSTANCE.answerAuth(handler, host, realm, view != null ? view.getUrl() : null)) {
                return;
            }
        }
        super.onReceivedHttpAuthRequest(view, handler, host, realm);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        WebView webView = this.$this_apply;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebViewHolder$webView$1$2 webViewHolder$webView$1$2 = this;
            webView.destroy();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        this.this$0.setDead(true);
        return WebViewRenderProcess.INSTANCE.handle("WebViewHolder", detail);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Uri url = request.getUrl();
        String urlStr = url != null ? url.toString() : null;
        if (GoogleAuthRouter.INSTANCE.shouldRouteExternally(urlStr)) {
            if (urlStr != null) {
                GoogleAuthRouter googleAuthRouter = GoogleAuthRouter.INSTANCE;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                googleAuthRouter.openInCustomTab(context, urlStr);
                return true;
            }
            return true;
        }
        BrowserExternalSchemeHandler browserExternalSchemeHandler = BrowserExternalSchemeHandler.INSTANCE;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return browserExternalSchemeHandler.handle(context2, request.getUrl(), BrowserExternalSchemeHandler.Origin.USER_INITIATED);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView view, String url, Bitmap favicon) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.this$0.setLoading(true);
        this.this$0.setCurrentUrl(url);
        AppLogger.INSTANCE.debug("WebViewHolder", "onPageStarted url=" + StringsKt.take(url, 160));
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(final WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.this$0.setLoading(false);
        WebViewHolder webViewHolder = this.this$0;
        String title = view.getTitle();
        if (title == null) {
            title = "";
        }
        webViewHolder.setPageTitle(title);
        AppLogger.INSTANCE.debug("WebViewHolder", "onPageFinished title=" + StringsKt.take(this.this$0.getPageTitle(), 60));
        view.postDelayed(new Runnable() { // from class: com.openminis.app.ui.preview.WebViewHolder$webView$1$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                view.evaluateJavascript("window.dispatchEvent(new Event('resize'));", null);
            }
        }, 100L);
    }
}
