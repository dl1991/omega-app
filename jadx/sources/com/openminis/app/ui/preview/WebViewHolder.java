package com.openminis.app.ui.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebViewHolder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020/J\u0006\u00101\u001a\u00020/J\u0010\u00102\u001a\u00020/2\u0006\u00103\u001a\u000204H\u0002J\u0006\u00105\u001a\u00020/J\u0006\u00106\u001a\u00020/J\u0006\u00107\u001a\u00020/R+\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00148F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\u001a\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00148F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R+\u0010\u001d\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00148F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u000f\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R/\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\b\u001a\u0004\u0018\u00010!8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u000f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010)\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/openminis/app/ui/preview/WebViewHolder;", "", "appContext", "Landroid/content/Context;", "initialUrl", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "<set-?>", "pageTitle", "getPageTitle", "()Ljava/lang/String;", "setPageTitle", "(Ljava/lang/String;)V", "pageTitle$delegate", "Landroidx/compose/runtime/MutableState;", "currentUrl", "getCurrentUrl", "setCurrentUrl", "currentUrl$delegate", "", "isDead", "()Z", "setDead", "(Z)V", "isDead$delegate", "isLoading", "setLoading", "isLoading$delegate", "desktopMode", "getDesktopMode", "setDesktopMode", "desktopMode$delegate", "Landroid/graphics/Bitmap;", "pageFavicon", "getPageFavicon", "()Landroid/graphics/Bitmap;", "setPageFavicon", "(Landroid/graphics/Bitmap;)V", "pageFavicon$delegate", "mobileUserAgent", "webView", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "hasLoaded", "startIfNeeded", "", "reload", "toggleDesktopMode", "applyShrinkToFit", "cssWidth", "", "stopLoading", "detach", "destroy", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewHolder {
    private static final String DESKTOP_UA = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36";
    private static final int DESKTOP_VIEWPORT_CSS_WIDTH = 1280;
    private static final String TAG = "WebViewHolder";

    /* JADX INFO: renamed from: currentUrl$delegate, reason: from kotlin metadata */
    private final MutableState currentUrl;

    /* JADX INFO: renamed from: desktopMode$delegate, reason: from kotlin metadata */
    private final MutableState desktopMode;
    private boolean hasLoaded;

    /* JADX INFO: renamed from: isDead$delegate, reason: from kotlin metadata */
    private final MutableState isDead;

    /* JADX INFO: renamed from: isLoading$delegate, reason: from kotlin metadata */
    private final MutableState isLoading;
    private String mobileUserAgent;

    /* JADX INFO: renamed from: pageFavicon$delegate, reason: from kotlin metadata */
    private final MutableState pageFavicon;

    /* JADX INFO: renamed from: pageTitle$delegate, reason: from kotlin metadata */
    private final MutableState pageTitle;
    private final WebView webView;
    public static final int $stable = 8;

    public WebViewHolder(Context appContext, String initialUrl) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(initialUrl, "initialUrl");
        this.pageTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.currentUrl = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initialUrl, null, 2, null);
        this.isDead = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.isLoading = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
        this.desktopMode = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.pageFavicon = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.mobileUserAgent = "";
        WebView $this$webView_u24lambda_u242 = new WebView(appContext);
        $this$webView_u24lambda_u242.getSettings().setJavaScriptEnabled(true);
        $this$webView_u24lambda_u242.getSettings().setDomStorageEnabled(true);
        $this$webView_u24lambda_u242.getSettings().setAllowFileAccess(true);
        $this$webView_u24lambda_u242.getSettings().setAllowContentAccess(true);
        $this$webView_u24lambda_u242.getSettings().setAllowFileAccessFromFileURLs(true);
        $this$webView_u24lambda_u242.getSettings().setAllowUniversalAccessFromFileURLs(true);
        $this$webView_u24lambda_u242.getSettings().setUseWideViewPort(true);
        $this$webView_u24lambda_u242.getSettings().setLoadWithOverviewMode(true);
        this.mobileUserAgent = $this$webView_u24lambda_u242.getSettings().getUserAgentString();
        CookieManager $this$webView_u24lambda_u242_u24lambda_u240 = CookieManager.getInstance();
        $this$webView_u24lambda_u242_u24lambda_u240.setAcceptCookie(true);
        $this$webView_u24lambda_u242_u24lambda_u240.setAcceptThirdPartyCookies($this$webView_u24lambda_u242, true);
        $this$webView_u24lambda_u242.setWebViewClient(new WebViewHolder$webView$1$2(this, $this$webView_u24lambda_u242));
        $this$webView_u24lambda_u242.setWebChromeClient(new WebViewHolder$webView$1$3(this));
        $this$webView_u24lambda_u242.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                WebViewHolder.webView$lambda$2$lambda$1(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        this.webView = $this$webView_u24lambda_u242;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPageTitle(String str) {
        MutableState $this$setValue$iv = this.pageTitle;
        $this$setValue$iv.setValue(str);
    }

    public final String getPageTitle() {
        State $this$getValue$iv = this.pageTitle;
        return (String) $this$getValue$iv.getValue();
    }

    public final String getCurrentUrl() {
        State $this$getValue$iv = this.currentUrl;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setCurrentUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.currentUrl;
        $this$setValue$iv.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDead(boolean z) {
        MutableState $this$setValue$iv = this.isDead;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean isDead() {
        State $this$getValue$iv = this.isDead;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoading(boolean z) {
        MutableState $this$setValue$iv = this.isLoading;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean isLoading() {
        State $this$getValue$iv = this.isLoading;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private final void setDesktopMode(boolean z) {
        MutableState $this$setValue$iv = this.desktopMode;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getDesktopMode() {
        State $this$getValue$iv = this.desktopMode;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPageFavicon(Bitmap bitmap) {
        MutableState $this$setValue$iv = this.pageFavicon;
        $this$setValue$iv.setValue(bitmap);
    }

    public final Bitmap getPageFavicon() {
        State $this$getValue$iv = this.pageFavicon;
        return (Bitmap) $this$getValue$iv.getValue();
    }

    public final WebView getWebView() {
        return this.webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void webView$lambda$2$lambda$1(View v, int i, int top, int i2, int bottom, int i3, int oldTop, int i4, int oldBottom) {
        int oldH = oldBottom - oldTop;
        int newH = bottom - top;
        if (newH > 0 && newH != oldH) {
            Intrinsics.checkNotNull(v, "null cannot be cast to non-null type android.webkit.WebView");
            ((WebView) v).evaluateJavascript("window.dispatchEvent(new Event('resize'));", null);
        }
    }

    public final void startIfNeeded() {
        if (this.hasLoaded) {
            return;
        }
        this.hasLoaded = true;
        if (this.webView.isAttachedToWindow() && this.webView.getWidth() > 0 && this.webView.getHeight() > 0) {
            AppLogger.INSTANCE.info(TAG, "loadUrl (attached) " + StringsKt.take(getCurrentUrl(), 160));
            this.webView.loadUrl(getCurrentUrl());
            return;
        }
        this.webView.addOnAttachStateChangeListener(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.preview.WebViewHolder$startIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/openminis/app/ui/preview/WebViewHolder$startIfNeeded$1", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(final View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            v.removeOnAttachStateChangeListener(this);
            final WebViewHolder webViewHolder = WebViewHolder.this;
            v.post(new Runnable() { // from class: com.openminis.app.ui.preview.WebViewHolder$startIfNeeded$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WebViewHolder.AnonymousClass1.onViewAttachedToWindow$lambda$0(v, webViewHolder);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onViewAttachedToWindow$lambda$0(final View $v, final WebViewHolder this$0) {
            if ($v.getWidth() > 0 && $v.getHeight() > 0) {
                AppLogger.INSTANCE.info(WebViewHolder.TAG, "loadUrl (post-attach) " + StringsKt.take(this$0.getCurrentUrl(), 160));
                this$0.getWebView().loadUrl(this$0.getCurrentUrl());
                return;
            }
            $v.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.openminis.app.ui.preview.WebViewHolder$startIfNeeded$1$onViewAttachedToWindow$1$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if ($v.getWidth() > 0 && $v.getHeight() > 0) {
                        $v.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        AppLogger.INSTANCE.info("WebViewHolder", "loadUrl (post-layout) " + StringsKt.take(this$0.getCurrentUrl(), 160));
                        this$0.getWebView().loadUrl(this$0.getCurrentUrl());
                    }
                }
            });
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
        }
    }

    public final void reload() {
        AppLogger.INSTANCE.info(TAG, "reload");
        this.webView.reload();
    }

    public final void toggleDesktopMode() {
        setDesktopMode(!getDesktopMode());
        if (getDesktopMode()) {
            this.webView.getSettings().setUserAgentString(DESKTOP_UA);
            this.webView.getSettings().setUseWideViewPort(true);
            this.webView.getSettings().setLoadWithOverviewMode(true);
            this.webView.getSettings().setSupportZoom(true);
            this.webView.getSettings().setBuiltInZoomControls(true);
            this.webView.getSettings().setDisplayZoomControls(false);
            applyShrinkToFit(1280);
        } else {
            this.webView.getSettings().setUserAgentString(this.mobileUserAgent);
            this.webView.getSettings().setUseWideViewPort(false);
            this.webView.getSettings().setLoadWithOverviewMode(false);
            this.webView.setInitialScale(0);
        }
        AppLogger.INSTANCE.info(TAG, "toggleDesktopMode → " + getDesktopMode());
        this.webView.clearCache(false);
        this.webView.reload();
    }

    private final void applyShrinkToFit(int cssWidth) {
        Integer numValueOf = Integer.valueOf(this.webView.getWidth());
        int it = numValueOf.intValue();
        int it2 = it > 0 ? 1 : 0;
        if (it2 == 0) {
            numValueOf = null;
        }
        int containerPx = numValueOf != null ? numValueOf.intValue() : this.webView.getResources().getDisplayMetrics().widthPixels;
        float density = this.webView.getResources().getDisplayMetrics().density;
        int cssWidthPx = (int) (cssWidth * density);
        int scalePct = cssWidthPx > containerPx ? RangesKt.coerceAtLeast((int) ((((long) containerPx) * ((long) 100)) / ((long) cssWidthPx)), 1) : 0;
        this.webView.setInitialScale(scalePct);
    }

    public final void stopLoading() {
        AppLogger.INSTANCE.info(TAG, "stopLoading");
        this.webView.stopLoading();
        setLoading(false);
    }

    public final void detach() {
        ViewParent parent = this.webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.webView);
        }
    }

    public final void destroy() {
        try {
            detach();
            this.webView.stopLoading();
            this.webView.loadUrl("about:blank");
            this.webView.destroy();
            AppLogger.INSTANCE.info(TAG, "destroyed");
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "destroy failed: " + e.getMessage());
        }
    }
}
