package com.mibot.cap.web;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProfileStore;
import androidx.webkit.WebViewAssetLoader;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.web.cdp.WebDevtools;
import com.mibot.core.cap.web.DialogReply;
import com.mibot.core.cap.web.ExternalLink;
import com.mibot.core.cap.web.PageDialogs;
import com.mibot.core.cap.web.WebUrlPolicy;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.uistate.PageDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: WebTab.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 d2\u00020\u0001:\u0002cdB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ,\u0010S\u001a\u0002022\u0006\u0010T\u001a\u00020\u00052\b\u0010U\u001a\u0004\u0018\u00010\u00052\b\u0010V\u001a\u0004\u0018\u00010\u00052\u0006\u0010W\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u0002022\u0006\u0010Z\u001a\u00020\u0005H\u0002J\u0010\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u000202H\u0002J \u0010^\u001a\u0002022\u0006\u0010Z\u001a\u00020\u00052\b\b\u0002\u0010_\u001a\u00020`H\u0086@¢\u0006\u0002\u0010aJ\u0006\u0010b\u001a\u00020\\R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u0010\u001fR\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00105\u001a\u0002022\u0006\u0010\u0018\u001a\u000202@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001e\u00108\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u001cR\u001e\u0010:\u001a\u0002022\u0006\u0010\u0018\u001a\u000202@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u00107R$\u0010<\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019@BX\u0086\u000e¢\u0006\n\n\u0002\u0010?\u001a\u0004\b=\u0010>R\"\u0010@\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u000fR\u001e\u0010B\u001a\u0002022\u0006\u0010\u0018\u001a\u000202@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bC\u00107R\"\u0010E\u001a\u0004\u0018\u00010D2\b\u0010\u0018\u001a\u0004\u0018\u00010D@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u001e\u0010H\u001a\u0002022\u0006\u0010\u0018\u001a\u000202@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bI\u00107R\u001e\u0010J\u001a\u0002022\u0006\u0010\u0018\u001a\u000202@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bK\u00107R\u001e\u0010L\u001a\u0002022\u0006\u0010\u0018\u001a\u000202@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bM\u00107R\u0016\u0010N\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/mibot/cap/web/WebTab;", "", "context", "Landroid/content/Context;", "id", "", "ownerTaskId", "assetLoaders", "", "Landroidx/webkit/WebViewAssetLoader;", "devtools", "Lcom/mibot/cap/web/cdp/WebDevtools;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/cap/web/cdp/WebDevtools;)V", "getId", "()Ljava/lang/String;", "getDevtools", "()Lcom/mibot/cap/web/cdp/WebDevtools;", "pendingUpload", "Landroid/net/Uri;", "getPendingUpload", "()Ljava/util/List;", "setPendingUpload", "(Ljava/util/List;)V", "value", "", "choosersRefused", "getChoosersRefused", "()I", "getOwnerTaskId", "setOwnerTaskId$app_githubDebug", "(Ljava/lang/String;)V", "view", "Landroid/webkit/WebView;", "getView", "()Landroid/webkit/WebView;", "dialogs", "Lcom/mibot/core/cap/web/PageDialogs;", "getDialogs", "()Lcom/mibot/core/cap/web/PageDialogs;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mibot/cap/web/WebTab$Listener;", "getListener", "()Lcom/mibot/cap/web/WebTab$Listener;", "setListener", "(Lcom/mibot/cap/web/WebTab$Listener;)V", "popupOpener", "getPopupOpener", "setPopupOpener", "popupCommitted", "", "proxyAuth", "Lcom/mibot/cap/web/WebProxyAuth;", "loading", "getLoading", "()Z", NotificationCompat.CATEGORY_PROGRESS, "getProgress", "lastLoadFinished", "getLastLoadFinished", "httpErrorStatus", "getHttpErrorStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "mainFrameError", "getMainFrameError", "loadBecameDownload", "getLoadBecameDownload", "Lcom/mibot/core/cap/web/ExternalLink;", "lastExternalLink", "getLastExternalLink", "()Lcom/mibot/core/cap/web/ExternalLink;", "destroyed", "getDestroyed", "crashed", "getCrashed", "reclaimed", "getReclaimed", "pending", "Lkotlinx/coroutines/CompletableDeferred;", "armed", "mainFrameFailed", "mainUrl", "held", "kind", "message", "defaultText", "result", "Landroid/webkit/JsResult;", "refusePopup", ImagesContract.URL, RunFacts.LEGACY_FINISH, "", "ok", "load", "timeoutMs", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroy", "Listener", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebTab {
    private static final String PROFILE = "mika";
    private static final String TAG = "MikaWebTab";
    private boolean armed;
    private final List<WebViewAssetLoader> assetLoaders;
    private int choosersRefused;
    private volatile boolean crashed;
    private volatile boolean destroyed;
    private final WebDevtools devtools;
    private final PageDialogs dialogs;
    private Integer httpErrorStatus;
    private final String id;
    private ExternalLink lastExternalLink;
    private boolean lastLoadFinished;
    private Listener listener;
    private boolean loadBecameDownload;
    private boolean loading;
    private String mainFrameError;
    private boolean mainFrameFailed;
    private String mainUrl;
    private String ownerTaskId;
    private CompletableDeferred<Boolean> pending;
    private List<? extends Uri> pendingUpload;
    private boolean popupCommitted;
    private String popupOpener;
    private int progress;
    private final WebProxyAuth proxyAuth;
    private volatile boolean reclaimed;
    private final WebView view;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WebTab(Context context, String id, String ownerTaskId, List<WebViewAssetLoader> assetLoaders, WebDevtools devtools) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ownerTaskId, "ownerTaskId");
        Intrinsics.checkNotNullParameter(assetLoaders, "assetLoaders");
        Intrinsics.checkNotNullParameter(devtools, "devtools");
        this.id = id;
        this.assetLoaders = assetLoaders;
        this.devtools = devtools;
        this.ownerTaskId = ownerTaskId;
        this.view = new WebView(context);
        this.dialogs = new PageDialogs();
        this.proxyAuth = new WebProxyAuth();
        if (WebViewFeature.isFeatureSupported("MULTI_PROFILE")) {
            ProfileStore.getInstance().getOrCreateProfile(PROFILE);
            WebViewCompat.setProfile(this.view, PROFILE);
        }
        WebSettings $this$_init__u24lambda_u240 = this.view.getSettings();
        $this$_init__u24lambda_u240.setJavaScriptEnabled(true);
        $this$_init__u24lambda_u240.setDomStorageEnabled(true);
        $this$_init__u24lambda_u240.setAllowFileAccess(false);
        $this$_init__u24lambda_u240.setAllowContentAccess(false);
        $this$_init__u24lambda_u240.setAllowFileAccessFromFileURLs(false);
        $this$_init__u24lambda_u240.setAllowUniversalAccessFromFileURLs(false);
        $this$_init__u24lambda_u240.setMixedContentMode(1);
        $this$_init__u24lambda_u240.setSafeBrowsingEnabled(true);
        $this$_init__u24lambda_u240.setSaveFormData(false);
        $this$_init__u24lambda_u240.setGeolocationEnabled(false);
        $this$_init__u24lambda_u240.setSupportMultipleWindows(true);
        $this$_init__u24lambda_u240.setJavaScriptCanOpenWindowsAutomatically(false);
        this.devtools.prepare(this, context);
        INSTANCE.cookieManager().setAcceptThirdPartyCookies(this.view, false);
        this.view.setWebViewClient(new WebViewClient() { // from class: com.mibot.cap.web.WebTab.2
            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(request, "request");
                for (WebViewAssetLoader it : WebTab.this.assetLoaders) {
                    WebResourceResponse webResourceResponseShouldInterceptRequest = it.shouldInterceptRequest(request.getUrl());
                    if (webResourceResponseShouldInterceptRequest != null) {
                        return webResourceResponseShouldInterceptRequest;
                    }
                }
                return null;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(request, "request");
                String url = request.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
                if (request.isForMainFrame() && WebTab.this.refusePopup(url)) {
                    return true;
                }
                ExternalLink link = WebUrlPolicy.INSTANCE.external(url);
                if (link != null) {
                    WebTab webTab = WebTab.this;
                    if (request.isForMainFrame()) {
                        webTab.lastExternalLink = link;
                        Listener listener = webTab.getListener();
                        if (listener != null) {
                            listener.onExternalLink(webTab, link);
                        }
                    }
                    return true;
                }
                return false;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView v, String url, Bitmap favicon) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (url == null || !WebTab.this.refusePopup(url)) {
                    WebTab.this.proxyAuth.onPageStarted();
                    WebTab.this.loading = true;
                    WebTab.this.armed = true;
                    WebTab.this.mainFrameFailed = false;
                    WebTab.this.mainFrameError = null;
                    WebTab.this.httpErrorStatus = null;
                    WebTab.this.mainUrl = url;
                    WebTab.this.getDevtools().onPageStarted(WebTab.this, url);
                    Listener listener = WebTab.this.getListener();
                    if (listener != null) {
                        listener.onPageChanged(WebTab.this);
                        return;
                    }
                    return;
                }
                v.stopLoading();
            }

            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView v, String url, boolean isReload) {
                Intrinsics.checkNotNullParameter(v, "v");
                Listener listener = WebTab.this.getListener();
                if (listener != null) {
                    listener.onPageChanged(WebTab.this);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageCommitVisible(WebView v, String url) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (url == null || !WebTab.this.refusePopup(url)) {
                    return;
                }
                v.stopLoading();
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView v, String url) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (WebTab.this.armed) {
                    WebTab.this.loading = false;
                    WebTab.this.finish(!WebTab.this.mainFrameFailed);
                    Listener listener = WebTab.this.getListener();
                    if (listener != null) {
                        listener.onPageFinished(WebTab.this);
                    }
                }
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0038  */
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView v, WebResourceRequest request, WebResourceError error) {
                String it;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(error, "error");
                if (request.isForMainFrame()) {
                    WebTab.this.mainFrameFailed = true;
                    WebTab webTab = WebTab.this;
                    CharSequence description = error.getDescription();
                    if (description == null || (it = description.toString()) == null) {
                        it = "net::error " + error.getErrorCode();
                    } else {
                        if (StringsKt.isBlank(it)) {
                            it = null;
                        }
                        if (it == null) {
                            it = "net::error " + error.getErrorCode();
                        }
                    }
                    webTab.mainFrameError = it;
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView v, WebResourceRequest request, WebResourceResponse response) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (request.isForMainFrame()) {
                    WebTab.this.httpErrorStatus = Integer.valueOf(response.getStatusCode());
                    WebTab.this.mainFrameFailed = true;
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpAuthRequest(WebView v, HttpAuthHandler handler, String host, String realm) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Pair<String, String> pairCredentialsFor = WebTab.this.proxyAuth.credentialsFor(host);
                if (pairCredentialsFor == null) {
                    handler.cancel();
                } else {
                    handler.proceed(pairCredentialsFor.getFirst(), pairCredentialsFor.getSecond());
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView v, SslErrorHandler handler, SslError error) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(error, "error");
                handler.cancel();
                if (Intrinsics.areEqual(error.getUrl(), WebTab.this.mainUrl)) {
                    WebTab.this.mainFrameFailed = true;
                    WebTab.this.mainFrameError = "certificate_error " + error.getPrimaryError();
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView v, RenderProcessGoneDetail detail) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(detail, "detail");
                Log.w(WebTab.TAG, "renderer gone for tab " + WebTab.this.getId() + " crashed=" + detail.didCrash());
                WebTab.this.crashed = true;
                WebTab.this.reclaimed = !detail.didCrash();
                WebTab.this.loading = false;
                ViewParent parent = WebTab.this.getView().getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(WebTab.this.getView());
                }
                WebTab.this.finish(false);
                Listener listener = WebTab.this.getListener();
                if (listener != null) {
                    listener.onCrashed(WebTab.this);
                }
                return true;
            }
        });
        this.view.setWebChromeClient(new WebChromeClient() { // from class: com.mibot.cap.web.WebTab.3
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView v, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                Listener listener;
                Intrinsics.checkNotNullParameter(v, "v");
                if (resultMsg == null || (listener = WebTab.this.getListener()) == null) {
                    return false;
                }
                return listener.onCreateWindow(WebTab.this, isUserGesture, resultMsg);
            }

            @Override // android.webkit.WebChromeClient
            public void onCloseWindow(WebView window) {
                Intrinsics.checkNotNullParameter(window, "window");
                Listener listener = WebTab.this.getListener();
                if (listener != null) {
                    listener.onCloseWindow(WebTab.this);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView v, int newProgress) {
                Intrinsics.checkNotNullParameter(v, "v");
                WebTab.this.progress = newProgress;
                Listener listener = WebTab.this.getListener();
                if (listener != null) {
                    listener.onPageChanged(WebTab.this);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView v, String title) {
                Intrinsics.checkNotNullParameter(v, "v");
                Listener listener = WebTab.this.getListener();
                if (listener != null) {
                    listener.onPageChanged(WebTab.this);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedIcon(WebView v, Bitmap icon) {
                Listener listener;
                Intrinsics.checkNotNullParameter(v, "v");
                if (icon == null || (listener = WebTab.this.getListener()) == null) {
                    return;
                }
                listener.onIcon(WebTab.this, icon);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView v, String url, String message, JsResult result) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(result, "result");
                return WebTab.this.held(PageDialog.ALERT, message, null, result);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsConfirm(WebView v, String url, String message, JsResult result) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(result, "result");
                return WebTab.this.held(PageDialog.CONFIRM, message, null, result);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsPrompt(WebView v, String url, String message, String defaultValue, JsPromptResult result) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(result, "result");
                return WebTab.this.held(PageDialog.PROMPT, message, defaultValue, result);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsBeforeUnload(WebView v, String url, String message, JsResult result) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(result, "result");
                return WebTab.this.held(PageDialog.BEFORE_UNLOAD, message, null, result);
            }

            @Override // android.webkit.WebChromeClient
            public void onPermissionRequest(PermissionRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                Listener listener = WebTab.this.getListener();
                boolean z = false;
                if (listener != null && listener.onPermissionRequest(WebTab.this, request)) {
                    z = true;
                }
                if (z) {
                    return;
                }
                request.deny();
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0015  */
            @Override // android.webkit.WebChromeClient
            public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
                boolean z;
                if (callback != null) {
                    Listener listener = WebTab.this.getListener();
                    if (listener != null) {
                        z = listener.onGeolocationRequest(WebTab.this, origin, callback);
                    }
                    if (z) {
                        return;
                    }
                }
                if (callback != null) {
                    callback.invoke(origin, false, false);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Listener listener = WebTab.this.getListener();
                boolean z = false;
                if (listener != null && listener.onFullscreen(WebTab.this, view, callback)) {
                    z = true;
                }
                if (z) {
                    return;
                }
                callback.onCustomViewHidden();
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                Listener listener = WebTab.this.getListener();
                if (listener != null) {
                    listener.onExitFullscreen(WebTab.this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(params, "params");
                List pendingUpload = WebTab.this.getPendingUpload();
                WebTab.this.setPendingUpload(null);
                List list = pendingUpload;
                boolean z = false;
                if (!(list == null || list.isEmpty())) {
                    List picked = params.getMode() == 1 ? pendingUpload : CollectionsKt.take(pendingUpload, 1);
                    List $this$toTypedArray$iv = picked;
                    callback.onReceiveValue($this$toTypedArray$iv.toArray(new Uri[0]));
                    return true;
                }
                Listener listener = WebTab.this.getListener();
                if (listener != null && listener.onFileChooser(WebTab.this, callback, params)) {
                    z = true;
                }
                if (z) {
                    return true;
                }
                WebTab.this.choosersRefused = WebTab.this.getChoosersRefused() + 1;
                callback.onReceiveValue(null);
                return true;
            }
        });
        this.view.setDownloadListener(new DownloadListener() { // from class: com.mibot.cap.web.WebTab$$ExternalSyntheticLambda0
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebTab._init_$lambda$1(this.f$0, str, str2, str3, str4, j);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WebTab(Context context, String str, String str2, List list, WebDevtools webDevtools, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        WebDevtools webDevtoolsOf;
        if ((i & 8) == 0) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i & 16) == 0) {
            webDevtoolsOf = webDevtools;
        } else {
            webDevtoolsOf = WebDevtools.INSTANCE.of(context);
        }
        this(context, str, str2, listEmptyList, webDevtoolsOf);
    }

    public final String getId() {
        return this.id;
    }

    public final WebDevtools getDevtools() {
        return this.devtools;
    }

    /* JADX INFO: compiled from: WebTab.kt */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J4\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J,\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%H\u0016J\"\u0010&\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020(H\u0016J \u0010)\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006."}, d2 = {"Lcom/mibot/cap/web/WebTab$Listener;", "", "onPageFinished", "", "tab", "Lcom/mibot/cap/web/WebTab;", "onCrashed", "onExternalLink", "link", "Lcom/mibot/core/cap/web/ExternalLink;", "onCreateWindow", "", "isUserGesture", "resultMsg", "Landroid/os/Message;", "onPopupRefused", ImagesContract.URL, "", "onCloseWindow", "onDownload", "userAgent", "contentDisposition", "mime", "onPageChanged", "onDialog", "onIcon", "icon", "Landroid/graphics/Bitmap;", "onFileChooser", "callback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "onPermissionRequest", "request", "Landroid/webkit/PermissionRequest;", "onGeolocationRequest", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Landroid/webkit/GeolocationPermissions$Callback;", "onFullscreen", "view", "Landroid/view/View;", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "onExitFullscreen", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        void onCloseWindow(WebTab tab);

        void onCrashed(WebTab tab);

        boolean onCreateWindow(WebTab tab, boolean isUserGesture, Message resultMsg);

        void onDialog(WebTab tab);

        void onDownload(WebTab tab, String url, String userAgent, String contentDisposition, String mime);

        void onExitFullscreen(WebTab tab);

        void onExternalLink(WebTab tab, ExternalLink link);

        boolean onFileChooser(WebTab tab, ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params);

        boolean onFullscreen(WebTab tab, View view, WebChromeClient.CustomViewCallback callback);

        boolean onGeolocationRequest(WebTab tab, String origin, GeolocationPermissions.Callback callback);

        void onIcon(WebTab tab, Bitmap icon);

        void onPageChanged(WebTab tab);

        void onPageFinished(WebTab tab);

        boolean onPermissionRequest(WebTab tab, PermissionRequest request);

        void onPopupRefused(WebTab tab, String url);

        /* JADX INFO: compiled from: WebTab.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onPageFinished(Listener $this, WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            public static void onCrashed(Listener $this, WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            public static void onExternalLink(Listener $this, WebTab tab, ExternalLink link) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(link, "link");
            }

            public static boolean onCreateWindow(Listener $this, WebTab tab, boolean isUserGesture, Message resultMsg) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
                return false;
            }

            public static void onPopupRefused(Listener $this, WebTab tab, String url) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(url, "url");
            }

            public static void onCloseWindow(Listener $this, WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            public static void onDownload(Listener $this, WebTab tab, String url, String userAgent, String contentDisposition, String mime) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(userAgent, "userAgent");
            }

            public static void onPageChanged(Listener $this, WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            public static void onDialog(Listener $this, WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            public static void onIcon(Listener $this, WebTab tab, Bitmap icon) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(icon, "icon");
            }

            public static boolean onFileChooser(Listener $this, WebTab tab, ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(params, "params");
                return false;
            }

            public static boolean onPermissionRequest(Listener $this, WebTab tab, PermissionRequest request) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(request, "request");
                return false;
            }

            public static boolean onGeolocationRequest(Listener $this, WebTab tab, String origin, GeolocationPermissions.Callback callback) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(callback, "callback");
                return false;
            }

            public static boolean onFullscreen(Listener $this, WebTab tab, View view, WebChromeClient.CustomViewCallback callback) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(callback, "callback");
                return false;
            }

            public static void onExitFullscreen(Listener $this, WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }
        }
    }

    public final List<Uri> getPendingUpload() {
        return this.pendingUpload;
    }

    public final void setPendingUpload(List<? extends Uri> list) {
        this.pendingUpload = list;
    }

    public final int getChoosersRefused() {
        return this.choosersRefused;
    }

    public final String getOwnerTaskId() {
        return this.ownerTaskId;
    }

    public final void setOwnerTaskId$app_githubDebug(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ownerTaskId = str;
    }

    public final WebView getView() {
        return this.view;
    }

    public final PageDialogs getDialogs() {
        return this.dialogs;
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    public final String getPopupOpener() {
        return this.popupOpener;
    }

    public final void setPopupOpener(String str) {
        this.popupOpener = str;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final boolean getLastLoadFinished() {
        return this.lastLoadFinished;
    }

    public final Integer getHttpErrorStatus() {
        return this.httpErrorStatus;
    }

    public final String getMainFrameError() {
        return this.mainFrameError;
    }

    public final boolean getLoadBecameDownload() {
        return this.loadBecameDownload;
    }

    public final ExternalLink getLastExternalLink() {
        return this.lastExternalLink;
    }

    public final boolean getDestroyed() {
        return this.destroyed;
    }

    public final boolean getCrashed() {
        return this.crashed;
    }

    public final boolean getReclaimed() {
        return this.reclaimed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(WebTab this$0, String url, String userAgent, String contentDisposition, String mimetype, long j) {
        Listener l = this$0.listener;
        if (l == null) {
            String str = this$0.id;
            Intrinsics.checkNotNull(url);
            Log.i(TAG, "download ignored on tab " + str + ": " + StringsKt.take(url, 80));
        } else {
            Intrinsics.checkNotNull(url);
            l.onDownload(this$0, url, userAgent == null ? "" : userAgent, contentDisposition, mimetype);
        }
        if (this$0.pending != null) {
            this$0.loadBecameDownload = true;
            this$0.loading = false;
            this$0.finish(false);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebTab$held$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebTab.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/mibot/cap/web/WebTab$held$1", "Lcom/mibot/core/cap/web/DialogReply;", "accept", "", "text", "", "dismiss", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements DialogReply {
        final /* synthetic */ JsResult $result;

        AnonymousClass1(JsResult $result) {
            this.$result = $result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$0(JsResult $result, String $text) {
            if (!($result instanceof JsPromptResult) || $text == null) {
                $result.confirm();
            } else {
                ((JsPromptResult) $result).confirm($text);
            }
        }

        @Override // com.mibot.core.cap.web.DialogReply
        public void accept(final String text) {
            WebView view = WebTab.this.getView();
            final JsResult jsResult = this.$result;
            view.post(new Runnable() { // from class: com.mibot.cap.web.WebTab$held$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WebTab.AnonymousClass1.accept$lambda$0(jsResult, text);
                }
            });
        }

        @Override // com.mibot.core.cap.web.DialogReply
        public void dismiss() {
            WebView view = WebTab.this.getView();
            final JsResult jsResult = this.$result;
            view.post(new Runnable() { // from class: com.mibot.cap.web.WebTab$held$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    jsResult.cancel();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean held(String kind, String message, String defaultText, JsResult result) {
        String text = StringsKt.take(message == null ? "" : message, 500);
        this.dialogs.open(new PageDialog(kind, text, defaultText != null ? StringsKt.take(defaultText, 500) : null), new AnonymousClass1(result));
        Log.i(TAG, "page dialog " + kind + " held on tab " + this.id);
        Listener listener = this.listener;
        if (listener != null) {
            listener.onDialog(this);
        }
        if (this.pending != null) {
            finish(true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean refusePopup(String url) {
        String opener = this.popupOpener;
        if (opener == null) {
            return false;
        }
        if (Intrinsics.areEqual(url, "about:blank") || WebUrlPolicy.INSTANCE.sameSite(opener, url)) {
            if (!Intrinsics.areEqual(url, "about:blank")) {
                this.popupCommitted = true;
            }
            return false;
        }
        if (this.popupCommitted) {
            Log.i(TAG, "popup tab " + this.id + " kept on its site, refused " + StringsKt.take(url, 80));
        } else {
            Listener listener = this.listener;
            if (listener != null) {
                listener.onPopupRefused(this, url);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish(boolean ok) {
        CompletableDeferred<Boolean> completableDeferred = this.pending;
        if (completableDeferred != null) {
            completableDeferred.complete(Boolean.valueOf(ok));
        }
        this.pending = null;
        this.armed = false;
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebTab$load$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebTab.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebTab$load$2", f = "WebTab.kt", i = {1}, l = {427, 438}, m = "invokeSuspend", n = {"done"}, s = {"L$0"})
    static final class C10952 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10952(String str, long j, Continuation<? super C10952> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebTab.this.new C10952(this.$url, this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C10952) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:39:0x010c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            CompletableDeferred done;
            Boolean ok;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (WebTab.this.getCrashed()) {
                        return Boxing.boxBoolean(false);
                    }
                    String it = WebUrlPolicy.INSTANCE.checkNavigable(this.$url);
                    if (it != null) {
                        WebTab webTab = WebTab.this;
                        Log.w(WebTab.TAG, "refused to load a non-web address on tab " + webTab.getId() + ": " + it);
                        webTab.lastLoadFinished = false;
                        return Boxing.boxBoolean(false);
                    }
                    this.label = 1;
                    if (WebTab.this.getDevtools().beforeLoad(WebTab.this, this.$url, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!WebTab.this.getCrashed() || WebTab.this.getDestroyed()) {
                        return Boxing.boxBoolean(false);
                    }
                    WebTab.this.finish(false);
                    WebTab.this.lastExternalLink = null;
                    WebTab.this.lastLoadFinished = false;
                    WebTab.this.mainFrameError = null;
                    WebTab.this.loadBecameDownload = false;
                    done = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    WebTab.this.pending = done;
                    WebTab.this.loading = true;
                    WebTab.this.getView().loadUrl(this.$url);
                    this.L$0 = done;
                    this.label = 2;
                    Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new WebTab$load$2$ok$1(done, null), this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithTimeoutOrNull;
                    ok = (Boolean) $result;
                    WebTab.this.lastLoadFinished = ok != null;
                    if (ok == null) {
                        if (WebTab.this.pending == done) {
                            WebTab.this.finish(false);
                        }
                        WebTab.this.getView().stopLoading();
                        WebTab.this.loading = false;
                    }
                    return Boxing.boxBoolean(ok != null ? ok.booleanValue() : false);
                case 1:
                    ResultKt.throwOnFailure($result);
                    if (WebTab.this.getCrashed()) {
                        break;
                    }
                    return Boxing.boxBoolean(false);
                case 2:
                    CompletableDeferred done2 = (CompletableDeferred) this.L$0;
                    ResultKt.throwOnFailure($result);
                    done = done2;
                    ok = (Boolean) $result;
                    WebTab.this.lastLoadFinished = ok != null;
                    if (ok == null) {
                        if (WebTab.this.pending == done) {
                            WebTab.this.finish(false);
                        }
                        WebTab.this.getView().stopLoading();
                        WebTab.this.loading = false;
                    }
                    return Boxing.boxBoolean(ok != null ? ok.booleanValue() : false);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ Object load$default(WebTab webTab, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 20000;
        }
        return webTab.load(str, j, continuation);
    }

    public final Object load(String url, long timeoutMs, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C10952(url, timeoutMs, null), continuation);
    }

    public final void destroy() {
        if (this.destroyed) {
            return;
        }
        this.destroyed = true;
        this.dialogs.close();
        this.devtools.release(this);
        this.listener = null;
        finish(false);
        ViewParent parent = this.view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.view);
        }
        this.view.stopLoading();
        this.view.destroy();
    }

    /* JADX INFO: compiled from: WebTab.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mibot/cap/web/WebTab$Companion;", "", "<init>", "()V", "TAG", "", "PROFILE", "cookieManager", "Landroid/webkit/CookieManager;", "webStorage", "Landroid/webkit/WebStorage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CookieManager cookieManager() {
            if (WebViewFeature.isFeatureSupported("MULTI_PROFILE")) {
                CookieManager cookieManager = ProfileStore.getInstance().getOrCreateProfile(WebTab.PROFILE).getCookieManager();
                Intrinsics.checkNotNull(cookieManager);
                return cookieManager;
            }
            CookieManager cookieManager2 = CookieManager.getInstance();
            Intrinsics.checkNotNull(cookieManager2);
            return cookieManager2;
        }

        public final WebStorage webStorage() {
            if (WebViewFeature.isFeatureSupported("MULTI_PROFILE")) {
                WebStorage webStorage = ProfileStore.getInstance().getOrCreateProfile(WebTab.PROFILE).getWebStorage();
                Intrinsics.checkNotNull(webStorage);
                return webStorage;
            }
            WebStorage webStorage2 = WebStorage.getInstance();
            Intrinsics.checkNotNull(webStorage2);
            return webStorage2;
        }
    }
}
