package com.openminis.app.mibot.vault;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.tool.UntilOutcome;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.auth.OAuthTabLauncher;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.network.WebViewNetworkProxy;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import java.io.ByteArrayInputStream;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ConnectUi.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000\u001a\u001a\u0010\b\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0000\u001a\u0018\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0003\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!\u001a#\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010&H\u0007¢\u0006\u0002\u0010'¨\u0006(²\u0006\n\u0010)\u001a\u00020*X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"openInBrowser", "", "ctx", "Landroid/content/Context;", ImagesContract.URL, "", "mobileUa", "default", "uaFor", "configureConnectWeb", "w", "Landroid/webkit/WebView;", "c", "connectChrome", "Landroid/webkit/WebChromeClient;", "connectClient", "Landroid/webkit/WebViewClient;", UntilOutcome.POPUP, "", "ConnectWebLayer", "(Landroidx/compose/runtime/Composer;I)V", "StepChecklist", "current", "", "done", "(IZLandroidx/compose/runtime/Composer;I)V", "scaledLive", "Landroidx/compose/ui/Modifier;", "fullW", "fullH", "maxH", "Landroidx/compose/ui/unit/Dp;", "scaledLive-eqLRuRQ", "(Landroidx/compose/ui/Modifier;IIF)Landroidx/compose/ui/Modifier;", "ConnectChoiceSheet", "s", "Lcom/openminis/app/mibot/vault/VaultService;", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/mibot/vault/VaultService;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "st", "Lcom/openminis/app/mibot/vault/AutoKey$Host;", "gen", "popupWeb", "resumes", "nowMs", "", "paste"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConnectUiKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectChoiceSheet$lambda$126(VaultService vaultService, Function0 function0, int i, Composer composer, int i2) {
        ConnectChoiceSheet(vaultService, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$7(int i, Composer composer, int i2) {
        ConnectWebLayer(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$97(int i, Composer composer, int i2) {
        ConnectWebLayer(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepChecklist$lambda$100(int i, boolean z, int i2, Composer composer, int i3) {
        StepChecklist(i, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void openInBrowser(Context ctx, String url) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            OAuthTabLauncher oAuthTabLauncher = OAuthTabLauncher.INSTANCE;
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            oAuthTabLauncher.launch(ctx, uri, true);
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    public static final String mobileUa(String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        return new Regex(" Version/\\d+\\.\\d+").replace(StringsKt.replace$default(str, "; wv)", ")", false, 4, (Object) null), "");
    }

    public static final String uaFor(Context ctx, String url) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(WebSettings.getDefaultUserAgent(ctx));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String str = "";
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "";
        }
        String def = (String) objM13175constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            if (url != null) {
                str = url;
            }
            objM13175constructorimpl2 = Result.m13175constructorimpl(Uri.parse(str).getHost());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        String host = (String) objM13175constructorimpl2;
        if (!IntentLinks.INSTANCE.isGoogleLogin(host)) {
            Intrinsics.checkNotNull(def);
            if (!StringsKt.isBlank(def)) {
                return mobileUa(def);
            }
        }
        Intrinsics.checkNotNull(def);
        return def;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureConnectWeb(WebView w, Context c) {
        w.getSettings().setJavaScriptEnabled(true);
        w.getSettings().setDomStorageEnabled(true);
        w.getSettings().setDatabaseEnabled(true);
        w.getSettings().setLoadWithOverviewMode(true);
        w.getSettings().setUseWideViewPort(true);
        w.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        w.getSettings().setSupportMultipleWindows(true);
        w.getSettings().setMixedContentMode(2);
        WebSettings settings = w.getSettings();
        String userAgentString = w.getSettings().getUserAgentString();
        Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
        settings.setUserAgentString(mobileUa(userAgentString));
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(w, true);
        w.setWebChromeClient(connectChrome(c));
        w.setWebViewClient(connectClient(c, false));
    }

    private static final WebChromeClient connectChrome(final Context c) {
        return new WebChromeClient() { // from class: com.openminis.app.mibot.vault.ConnectUiKt.connectChrome.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                if (view == AutoKey.INSTANCE.getWeb$app_githubDebug()) {
                    AutoKey.INSTANCE.onProgress(newProgress);
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                if (resultMsg == null) {
                    return false;
                }
                WebView child = new WebView(c);
                ConnectUiKt.configureConnectWeb(child, c);
                child.setWebViewClient(ConnectUiKt.connectClient(c, true));
                child.setWebChromeClient(new WebChromeClient() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$connectChrome$1$onCreateWindow$1
                    @Override // android.webkit.WebChromeClient
                    public void onCloseWindow(WebView window) {
                        AutoKey.INSTANCE.onPopupClosed(window);
                    }
                });
                Object obj = resultMsg.obj;
                WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
                if (webViewTransport == null) {
                    child.destroy();
                    return false;
                }
                WebView.WebViewTransport transport = webViewTransport;
                transport.setWebView(child);
                resultMsg.sendToTarget();
                AutoKey.INSTANCE.onPopup(child);
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onCloseWindow(WebView window) {
                AutoKey.INSTANCE.onPopupClosed(window);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewClient connectClient(final Context c, final boolean popup) {
        return new WebViewClient() { // from class: com.openminis.app.mibot.vault.ConnectUiKt.connectClient.1
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                Object objM13175constructorimpl;
                String str = "";
                if (!popup) {
                    AutoKey.INSTANCE.onUrl(url == null ? "" : url);
                    AutoKey.INSTANCE.onPageError(null);
                }
                IntentLinks intentLinks = IntentLinks.INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    C16371 c16371 = this;
                    if (url != null) {
                        str = url;
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(Uri.parse(str).getHost());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (intentLinks.isGoogleLogin((String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl))) {
                    AutoKey.INSTANCE.onGoogleLogin();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                if (!popup) {
                    AutoKey.INSTANCE.onUrl(url == null ? "" : url);
                }
                CookieManager.getInstance().flush();
            }

            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
                if (popup) {
                    return;
                }
                AutoKey.INSTANCE.onUrl(url == null ? "" : url);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                CharSequence description;
                if (popup) {
                    return;
                }
                boolean z = false;
                if (request != null && request.isForMainFrame()) {
                    z = true;
                }
                if (z) {
                    AutoKey autoKey = AutoKey.INSTANCE;
                    if (error == null || (description = error.getDescription()) == null) {
                    }
                    autoKey.onPageError(((Object) description) + "（" + request.getUrl().getHost() + "）");
                }
            }

            /* JADX WARN: Code duplicated, block: B:9:0x000f  */
            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                boolean z;
                if (popup) {
                    return;
                }
                if (request != null) {
                    z = request.isForMainFrame();
                }
                if (z) {
                    if ((errorResponse != null ? errorResponse.getStatusCode() : 0) >= 500) {
                        AutoKey.INSTANCE.onPageError("HTTP " + (errorResponse != null ? Integer.valueOf(errorResponse.getStatusCode()) : null) + "（" + request.getUrl().getHost() + "）");
                    }
                }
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
                AutoKey.INSTANCE.onRendererGone(view);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                Uri url;
                if (AutoKeyDemo.INSTANCE.getEnabled()) {
                    if (Intrinsics.areEqual((request == null || (url = request.getUrl()) == null) ? null : url.getHost(), AutoKeyDemo.HOST)) {
                        byte[] bytes = AutoKeyDemo.INSTANCE.html().getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(bytes));
                    }
                }
                return null;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
            
                if (r4.equals("javascript") == false) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
            
                if (r4.equals(androidx.webkit.ProxyConfig.MATCH_HTTPS) == false) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
            
                if (r4.equals(com.openminis.app.ui.navigation.Routes.ABOUT) == false) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
            
                if (r4.equals(androidx.webkit.ProxyConfig.MATCH_HTTP) == false) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
            
                if (r13 == null) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
            
                if (r14.isForMainFrame() == false) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
            
                r4 = com.openminis.app.mibot.vault.ConnectUiKt.uaFor(r2, r3);
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
            
                if (kotlin.text.StringsKt.isBlank(r4) != false) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r13.getSettings().getUserAgentString(), r4) != false) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
            
                r13.getSettings().setUserAgentString(r4);
                r13.loadUrl(r3);
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
            
                return true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
            
                return false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x0098, code lost:
            
                if (r4.equals("data") == false) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00a2, code lost:
            
                if (r4.equals("blob") == false) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
            
                return false;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // android.webkit.WebViewClient
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri u;
                String lowerCase;
                Object objM13175constructorimpl;
                String fb;
                Object objM13175constructorimpl2;
                boolean ok = false;
                if (request == null || (u = request.getUrl()) == null) {
                    return false;
                }
                String url = u.toString();
                Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
                String scheme = u.getScheme();
                if (scheme != null) {
                    lowerCase = scheme.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    switch (lowerCase.hashCode()) {
                        case -1183762788:
                            if (lowerCase.equals("intent")) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    C16371 c16371 = this;
                                    objM13175constructorimpl = Result.m13175constructorimpl(Intent.parseUri(url, 1));
                                    break;
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = null;
                                }
                                Intent it = (Intent) objM13175constructorimpl;
                                if (it != null) {
                                    Context context = c;
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        C16371 c16372 = this;
                                        it.addCategory("android.intent.category.BROWSABLE");
                                        it.setComponent(null);
                                        it.setSelector(null);
                                        it.addFlags(268435456);
                                        context.startActivity(it);
                                        objM13175constructorimpl2 = Result.m13175constructorimpl(true);
                                    } catch (Throwable th2) {
                                        Result.Companion companion4 = Result.INSTANCE;
                                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                        objM13175constructorimpl2 = false;
                                    }
                                    if (((Boolean) objM13175constructorimpl2).booleanValue()) {
                                        ok = true;
                                    }
                                    break;
                                }
                                if (!ok && (fb = IntentLinks.INSTANCE.fallback(url)) != null && view != null) {
                                    view.loadUrl(fb);
                                }
                                return true;
                            }
                            break;
                        case 3026845:
                            break;
                        case 3076010:
                            break;
                        case 3213448:
                            break;
                        case 92611469:
                            break;
                        case 99617003:
                            break;
                        case 188995949:
                            break;
                    }
                }
                Context context2 = c;
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    C16371 c16373 = this;
                    context2.startActivity(new Intent("android.intent.action.VIEW", u).addCategory("android.intent.category.BROWSABLE").addFlags(268435456));
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                return true;
            }
        };
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void ConnectWebLayer(Composer $composer, final int $changed) {
        String stepLine;
        Function0<ComposeUiNode> function0;
        Modifier modifierM272borderxT4_qwU;
        Composer $composer2;
        Function0<ComposeUiNode> function1;
        String str;
        Function0<ComposeUiNode> function2;
        Function0<ComposeUiNode> function3;
        Function0<ComposeUiNode> function4;
        String str2;
        String title;
        String str3;
        long j;
        Modifier.Companion companionM835padding3ABfNKs;
        String str4;
        String name;
        int $i$f$getDp;
        int fullH;
        Modifier modifier$iv;
        Function0<ComposeUiNode> function5;
        Function0<ComposeUiNode> function6;
        String str5;
        Function0<ComposeUiNode> function7;
        final boolean chip;
        final Context ctx;
        String str6;
        String str7;
        String str8;
        Composer $composer3;
        Function0<ComposeUiNode> function8;
        final MutableState paste$delegate;
        String str9;
        Function0<ComposeUiNode> function9;
        Function0<ComposeUiNode> function10;
        Function0<ComposeUiNode> function11;
        Function0<ComposeUiNode> function12;
        Function0<ComposeUiNode> function13;
        Function0<ComposeUiNode> function14;
        Function0<ComposeUiNode> function15;
        String str10;
        String name2;
        Composer $composer4 = $composer.startRestartGroup(-1629804798);
        ComposerKt.sourceInformation($composer4, "C(ConnectWebLayer)227@11890L16,228@11937L16,229@11988L16,231@12059L7,232@12107L7,233@12144L33,234@12210L186,234@12182L214,239@12505L100,239@12481L124,240@12623L59,241@12708L68,241@12687L89,247@12963L7,248@12999L7,253@13394L47,255@13447L10625:ConnectUi.kt#dw0oft");
        if ($changed == 0 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer2 = $composer4;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1629804798, $changed, -1, "com.openminis.app.mibot.vault.ConnectWebLayer (ConnectUi.kt:226)");
            }
            final State st$delegate = SnapshotStateKt.collectAsState(AutoKey.INSTANCE.getHost(), null, $composer4, 0, 1);
            State gen$delegate = SnapshotStateKt.collectAsState(AutoKey.INSTANCE.getWebGen(), null, $composer4, 0, 1);
            State popupWeb$delegate = SnapshotStateKt.collectAsState(AutoKey.INSTANCE.getPopup(), null, $composer4, 0, 1);
            if (!ConnectWebLayer$lambda$4(st$delegate).getActive()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ConnectUiKt.ConnectWebLayer$lambda$7($changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Context ctx2 = (Context) objConsume;
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer4.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final Lifecycle lifecycle = ((LifecycleOwner) objConsume2).getLifecycle();
            $composer4.startReplaceGroup(-698530125);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConnectUi.kt#9igjgp");
            Object it$iv = $composer4.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer4.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableIntState resumes$delegate = (MutableIntState) it$iv;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-698527860);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConnectUi.kt#9igjgp");
            boolean invalid$iv = $composer4.changedInstance(lifecycle);
            Object it$iv2 = $composer4.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ConnectUiKt.ConnectWebLayer$lambda$14$lambda$13(lifecycle, resumes$delegate, (DisposableEffectScope) obj);
                    }
                };
                $composer4.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer4.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycle, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv2, $composer4, 0);
            Integer numValueOf = Integer.valueOf(ConnectWebLayer$lambda$9(resumes$delegate));
            $composer4.startReplaceGroup(-698518506);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConnectUi.kt#9igjgp");
            boolean invalid$iv2 = $composer4.changedInstance(ctx2);
            Object it$iv3 = $composer4.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new ConnectUiKt$ConnectWebLayer$3$1(ctx2, resumes$delegate, null);
                $composer4.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer4, 0);
            $composer4.startReplaceGroup(-698514771);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConnectUi.kt#9igjgp");
            Object it$iv4 = $composer4.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer4.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableLongState nowMs$delegate = (MutableLongState) it$iv4;
            $composer4.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer4.startReplaceGroup(-698512042);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConnectUi.kt#9igjgp");
            Object it$iv5 = $composer4.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new ConnectUiKt$ConnectWebLayer$4$1(nowMs$delegate, null);
                $composer4.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer4, 6);
            boolean full = ConnectWebLayer$lambda$4(st$delegate).getView() != AutoKey.View.WORKING;
            boolean chip2 = !full && ConnectWebLayer$lambda$4(st$delegate).getCollapsed();
            boolean isKey = ConnectWebLayer$lambda$4(st$delegate).getMode() == AutoKey.Mode.KEY;
            VaultService s = ConnectWebLayer$lambda$4(st$delegate).getService();
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer4.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Configuration conf = (Configuration) objConsume3;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer4.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Density dens = (Density) objConsume4;
            int iMo416roundToPx0680j_4 = dens.mo416roundToPx0680j_4(Dp.m7946constructorimpl(conf.screenWidthDp));
            int $this$dp$iv = conf.screenHeightDp;
            float arg0$iv = Dp.m7946constructorimpl($this$dp$iv);
            int fullH2 = dens.mo416roundToPx0680j_4(Dp.m7946constructorimpl(arg0$iv * 0.5f));
            int left = (int) ((ConnectWebLayer$lambda$4(st$delegate).getStepEndsAt() - ConnectWebLayer$lambda$17(nowMs$delegate)) / ((long) 1000));
            if (StringsKt.isBlank(ConnectWebLayer$lambda$4(st$delegate).getStepLabel())) {
                gen$delegate = gen$delegate;
                stepLine = "";
            } else {
                stepLine = "第 " + (ConnectWebLayer$lambda$4(st$delegate).getStepIndex() + 1) + "/" + AkStep.INSTANCE.getCHECKLIST().size() + " 步 · " + ConnectWebLayer$lambda$4(st$delegate).getStepLabel() + ScheduledTaskDetailModel.CARD_SEPARATOR + (left > 0 ? "剩 " + left + " 秒" : "比预期慢，继续等待");
            }
            VaultService service = ConnectWebLayer$lambda$4(st$delegate).getService();
            String id = service != null ? service.getId() : null;
            $composer4.startReplaceGroup(-698490111);
            ComposerKt.sourceInformation($composer4, "CC(remember):ConnectUi.kt#9igjgp");
            boolean invalid$iv3 = $composer4.changed(id);
            Object it$iv6 = $composer4.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer4.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            MutableState paste$delegate2 = (MutableState) it$iv6;
            $composer4.endReplaceGroup();
            Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String stepLine2 = stepLine;
            boolean isKey2 = isKey;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function0 = constructor;
                $composer4.createNode(function0);
            } else {
                function0 = constructor;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i2 = ((6 >> 6) & 112) | 6;
            BoxScope $this$ConnectWebLayer_u24lambda_u2496 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -723205571, "C266@14676L9390:ConnectUi.kt#dw0oft");
            $composer4.startReplaceGroup(-2101549601);
            ComposerKt.sourceInformation($composer4, "256@13596L39,256@13656L2,256@13495L164");
            if (full) {
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.38f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), null, 2, null);
                $composer4.startReplaceGroup(-2101546184);
                ComposerKt.sourceInformation($composer4, "CC(remember):ConnectUi.kt#9igjgp");
                Object it$iv7 = $composer4.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = InteractionSourceKt.MutableInteractionSource();
                    $composer4.updateRememberedValue(value$iv7);
                    it$iv7 = value$iv7;
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv7;
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(-2101544301);
                ComposerKt.sourceInformation($composer4, "CC(remember):ConnectUi.kt#9igjgp");
                Object it$iv8 = $composer4.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer4.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                }
                $composer4.endReplaceGroup();
                BoxKt.Box(ClickableKt.m296clickableO2vRcR0(modifierM260backgroundbw27NRU$default, mutableInteractionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv8), $composer4, 0);
            }
            $composer4.endReplaceGroup();
            if (chip2) {
                $composer4.startReplaceGroup(-2101533987);
                ComposerKt.sourceInformation($composer4, "258@13776L14,259@13860L114,259@14000L8");
                Modifier modifierM11207frostedvM50KUM = FrostKt.m11207frostedvM50KUM(SizeKt.m892width3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPaddingKt.windowInsetsPadding($this$ConnectWebLayer_u24lambda_u2496.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer4, 6)), 0.0f, 0.0f, Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(84), 3, null), Dp.m7946constructorimpl(208)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()), FrostLevel.Sheet, false, Dp.m7946constructorimpl(6), null, 0L, $composer4, 28032, 48);
                float fM7946constructorimpl = Dp.m7946constructorimpl(1);
                long jM9795accentWaAFU9c = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer4, 6);
                modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(modifierM11207frostedvM50KUM, fM7946constructorimpl, Color.m5201copywmQWz5c(jM9795accentWaAFU9c, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9795accentWaAFU9c) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9795accentWaAFU9c) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9795accentWaAFU9c) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9795accentWaAFU9c) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
                $composer4.endReplaceGroup();
            } else if (full) {
                $composer4.startReplaceGroup(-2101525105);
                ComposerKt.sourceInformation($composer4, "261@14279L11");
                Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default($this$ConnectWebLayer_u24lambda_u2496.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), 0.9f), RoundedCornerShapeKt.m1202RoundedCornerShapea9UjIt4$default(Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(18), 0.0f, 0.0f, 12, null));
                long surface = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getSurface();
                modifierM272borderxT4_qwU = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(surface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(surface) : 1.0f, (14 & 2) != 0 ? Color.m5209getRedimpl(surface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(surface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(surface) : 0.0f), null, 2, null);
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-2101515061);
                ComposerKt.sourceInformation($composer4, "263@14512L11,264@14592L10");
                Modifier modifierClip2 = ClipKt.clip(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default($this$ConnectWebLayer_u24lambda_u2496.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), 0.5f), RoundedCornerShapeKt.m1202RoundedCornerShapea9UjIt4$default(Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(18), 0.0f, 0.0f, 12, null));
                long surface2 = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getSurface();
                modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(surface2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(surface2) : 1.0f, (14 & 2) != 0 ? Color.m5209getRedimpl(surface2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(surface2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(surface2) : 0.0f), null, 2, null), Dp.m7946constructorimpl(1), MibotTokens.INSTANCE.m9817hairlineWaAFU9c($composer4, 6), RoundedCornerShapeKt.m1202RoundedCornerShapea9UjIt4$default(Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(18), 0.0f, 0.0f, 12, null));
                $composer4.endReplaceGroup();
            }
            Modifier shell = modifierM272borderxT4_qwU;
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, $i$f$Column);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            $composer2 = $composer4;
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, shell);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function1 = constructor2;
                $composer4.createNode(function1);
            } else {
                function1 = constructor2;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
            boolean full2 = full;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i4 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495 = ColumnScopeInstance.INSTANCE;
            Composer $composer5 = $composer4;
            ComposerKt.sourceInformationMarkerStart($composer5, -855424917, "C307@18664L3027:ConnectUi.kt#dw0oft");
            if (chip2) {
                $composer5.startReplaceGroup(-855673693);
                ComposerKt.sourceInformation($composer5, "268@14770L31,268@14732L975");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer5.startReplaceGroup(249493103);
                ComposerKt.sourceInformation($composer5, "CC(remember):ConnectUi.kt#9igjgp");
                Object it$iv9 = $composer5.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$29$lambda$28();
                        }
                    };
                    $composer5.updateRememberedValue(value$iv9);
                    it$iv9 = value$iv9;
                }
                $composer5.endReplaceGroup();
                Modifier modifier$iv3 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv9), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(8));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer5, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function14 = constructor3;
                    $composer5.createNode(function14);
                } else {
                    function14 = constructor3;
                    $composer5.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2431 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer5, -742521743, "C269@14918L57,270@14996L28,271@15045L553,276@15680L8,276@15619L70:ConnectUi.kt#dw0oft");
                MibotControlsKt.m9764BrandLogojt2gSs(s != null ? s.getLogo() : null, (s == null || (name2 = s.getName()) == null) ? "" : name2, s != null ? s.getColor() : null, Dp.m7946constructorimpl(20), $composer5, 3072, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                Modifier modifier$iv4 = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2431, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                int $changed$iv = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer5, $changed$iv);
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer5, modifier$iv4);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function15 = constructor4;
                    $composer5.createNode(function15);
                } else {
                    function15 = constructor4;
                    $composer5.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, 2112711320, "C272@15222L11,272@15099L193,274@15499L11,273@15317L259:ConnectUi.kt#dw0oft");
                String name3 = s != null ? s.getName() : null;
                if (name3 == null) {
                    name3 = "";
                }
                TextKt.m3225Text4IGK_g("Omega 正在操作 · " + name3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 3120, 120786);
                if (StringsKt.isBlank(ConnectWebLayer$lambda$4(st$delegate).getStepLabel())) {
                    str10 = ToolTextTail.ELLIPSIS;
                } else {
                    str10 = ConnectWebLayer$lambda$4(st$delegate).getStepLabel() + ScheduledTaskDetailModel.CARD_SEPARATOR + (left > 0 ? left + "s" : "等待中");
                }
                TextKt.m3225Text4IGK_g(str10, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 3120, 120818);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                TextKt.m3225Text4IGK_g("展开", (Modifier) null, MibotTokens.INSTANCE.m9795accentWaAFU9c($composer5, 6), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3078, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endReplaceGroup();
                str3 = "CC(remember):ConnectUi.kt#9igjgp";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            } else {
                str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                $composer5.startReplaceGroup(-854613369);
                ComposerKt.sourceInformation($composer5, "279@15745L2535");
                Modifier modifier$iv5 = PaddingKt.m838paddingqDBjuR0(Modifier.INSTANCE, Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer5, modifier$iv5);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function2 = constructor5;
                    $composer5.createNode(function2);
                } else {
                    function2 = constructor5;
                    $composer5.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -741548250, "C280@15848L1271:ConnectUi.kt#dw0oft");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer5, 844473419, str);
                Modifier modifier$iv6 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                int $i$f$Layout = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer5, $i$f$Layout);
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer5, modifier$iv6);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function3 = constructor6;
                    $composer5.createNode(function3);
                } else {
                    function3 = constructor6;
                    $composer5.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i12 = ((384 >> 6) & 112) | 6;
                RowScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2437_u24lambda_u2436 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer5, 2113553218, "C281@15926L57,282@16008L29,283@16062L677:ConnectUi.kt#dw0oft");
                MibotControlsKt.m9764BrandLogojt2gSs(s != null ? s.getLogo() : null, (s == null || (name = s.getName()) == null) ? "" : name, s != null ? s.getColor() : null, Dp.m7946constructorimpl(26), $composer5, 3072, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer5, 6);
                Modifier modifier$iv7 = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2437_u24lambda_u2436, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv7 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer5, modifier$iv7);
                Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    function4 = constructor7;
                    $composer5.createNode(function4);
                } else {
                    function4 = constructor7;
                    $composer5.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer5);
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash7);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i14 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, 251473893, "C285@16302L11,284@16120L252,288@16636L11,287@16471L242:ConnectUi.kt#dw0oft");
                if (full2) {
                    title = ConnectWebLayer$lambda$4(st$delegate).getTitle();
                } else {
                    String name4 = s != null ? s.getName() : null;
                    if (name4 == null) {
                        name4 = "";
                    }
                    title = "Omega 正在操作 · " + name4;
                }
                TextKt.m3225Text4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9835getTitleSmallXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 3120, 120786);
                String url = ConnectWebLayer$lambda$4(st$delegate).getUrl();
                if (StringsKt.isBlank(url)) {
                    url = ConnectWebLayer$lambda$4(st$delegate).getLoadUrl();
                }
                String shown = url;
                String host = Uri.parse(shown).getHost();
                if (host == null) {
                    host = "";
                }
                String path = Uri.parse(shown).getPath();
                if (path == null) {
                    path = "";
                }
                TextKt.m3225Text4IGK_g(host + StringsKt.take(path, 40), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 3120, 120818);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                if (full2) {
                    $composer5.startReplaceGroup(1176583903);
                    ComposerKt.sourceInformation($composer5, "290@16774L145");
                    if (ConnectWebLayer$lambda$4(st$delegate).getMode() == AutoKey.Mode.LOGIN) {
                        str4 = "登录";
                    } else {
                        str4 = ConnectWebLayer$lambda$4(st$delegate).getTookOver() ? "你在操作" : "需要你";
                    }
                    MibotUiKt.StatusChip(str4, ConnectWebLayer$lambda$4(st$delegate).getHighlight() ? ChipKind.WARN : ChipKind.ACCENT, $composer5, 0);
                    $composer5.endReplaceGroup();
                    str3 = "CC(remember):ConnectUi.kt#9igjgp";
                } else {
                    $composer5.startReplaceGroup(2114536320);
                    ComposerKt.sourceInformation($composer5, "291@17012L8,291@17052L30,291@16949L148");
                    long jM9831getSecondaryXSAIIZE = MibotType.INSTANCE.m9831getSecondaryXSAIIZE();
                    long jM9795accentWaAFU9c2 = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer5, 6);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    $composer5.startReplaceGroup(1176592684);
                    str3 = "CC(remember):ConnectUi.kt#9igjgp";
                    ComposerKt.sourceInformation($composer5, str3);
                    Object it$iv10 = $composer5.rememberedValue();
                    if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv10 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$37$lambda$36$lambda$35$lambda$34();
                            }
                        };
                        $composer5.updateRememberedValue(value$iv10);
                        it$iv10 = value$iv10;
                    }
                    $composer5.endReplaceGroup();
                    TextKt.m3225Text4IGK_g("收起", PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv10), Dp.m7946constructorimpl(6)), jM9795accentWaAFU9c2, jM9831getSecondaryXSAIIZE, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3078, 0, 131056);
                    $composer5.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.startReplaceGroup(391760067);
                ComposerKt.sourceInformation($composer5, "293@17151L41");
                if (isKey2) {
                    StepChecklist(ConnectWebLayer$lambda$4(st$delegate).getStepIndex(), false, $composer5, 48);
                }
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(391762550);
                ComposerKt.sourceInformation($composer5, "294@17349L11,294@17249L163");
                if (!full2 && !StringsKt.isBlank(stepLine2)) {
                    TextKt.m3225Text4IGK_g(stepLine2, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199728, 0, 131024);
                }
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(391769573);
                ComposerKt.sourceInformation($composer5, "295@17538L11,295@17470L145");
                if (!full2 && !StringsKt.isBlank(ConnectWebLayer$lambda$4(st$delegate).getDetail())) {
                    TextKt.m3225Text4IGK_g(ConnectWebLayer$lambda$4(st$delegate).getDetail(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 3120, 120818);
                }
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(391776513);
                ComposerKt.sourceInformation($composer5, "297@17696L544");
                if (full2 && !StringsKt.isBlank(ConnectWebLayer$lambda$4(st$delegate).getHint())) {
                    String hint = ConnectWebLayer$lambda$4(st$delegate).getHint();
                    long jM9831getSecondaryXSAIIZE2 = MibotType.INSTANCE.m9831getSecondaryXSAIIZE();
                    long jM9832getSecondaryLineXSAIIZE = MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE();
                    if (ConnectWebLayer$lambda$4(st$delegate).getHighlight()) {
                        $composer5.startReplaceGroup(391782618);
                        ComposerKt.sourceInformation($composer5, "298@17846L11");
                        long jM9823warnColorWaAFU9c = MibotTokens.INSTANCE.m9823warnColorWaAFU9c($composer5, 6);
                        $composer5.endReplaceGroup();
                        j = jM9823warnColorWaAFU9c;
                    } else {
                        $composer5.startReplaceGroup(391783999);
                        ComposerKt.sourceInformation($composer5, "298@17877L11");
                        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant();
                        $composer5.endReplaceGroup();
                        j = onSurfaceVariant;
                    }
                    Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null);
                    $composer5.startReplaceGroup(391787153);
                    ComposerKt.sourceInformation($composer5, "299@18061L11,300@18152L11");
                    if (ConnectWebLayer$lambda$4(st$delegate).getHighlight()) {
                        Modifier modifierClip3 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                        long jM9823warnColorWaAFU9c2 = MibotTokens.INSTANCE.m9823warnColorWaAFU9c($composer5, 6);
                        Modifier modifierM260backgroundbw27NRU$default2 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip3, Color.m5201copywmQWz5c(jM9823warnColorWaAFU9c2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9823warnColorWaAFU9c2) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9823warnColorWaAFU9c2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9823warnColorWaAFU9c2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9823warnColorWaAFU9c2) : 0.0f), null, 2, null);
                        float fM7946constructorimpl2 = Dp.m7946constructorimpl(1);
                        long jM9823warnColorWaAFU9c3 = MibotTokens.INSTANCE.m9823warnColorWaAFU9c($composer5, 6);
                        companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default2, fM7946constructorimpl2, Color.m5201copywmQWz5c(jM9823warnColorWaAFU9c3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9823warnColorWaAFU9c3) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9823warnColorWaAFU9c3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9823warnColorWaAFU9c3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9823warnColorWaAFU9c3) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), Dp.m7946constructorimpl(8));
                    } else {
                        companionM835padding3ABfNKs = Modifier.INSTANCE;
                    }
                    $composer5.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(hint, modifierM839paddingqDBjuR0$default.then(companionM835padding3ABfNKs), j, jM9831getSecondaryXSAIIZE2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, jM9832getSecondaryLineXSAIIZE, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 6, 130032);
                }
                $composer5.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                int progress = ConnectWebLayer$lambda$4(st$delegate).getProgress();
                if (1 <= progress && progress < 100) {
                    $composer5.startReplaceGroup(249606905);
                    ComposerKt.sourceInformation($composer5, "303@18358L22,303@18451L8,303@18323L137");
                    $composer5.startReplaceGroup(249607910);
                    ComposerKt.sourceInformation($composer5, str3);
                    boolean invalid$iv4 = $composer5.changed(st$delegate);
                    Object it$iv11 = $composer5.rememberedValue();
                    if (invalid$iv4 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                        $composer5 = $composer5;
                        $composer5 = $composer5;
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$39$lambda$38(st$delegate));
                            }
                        };
                        $composer5.updateRememberedValue(value$iv11);
                        it$iv11 = value$iv11;
                    }
                    $composer5 = $composer5;
                    $composer5.endReplaceGroup();
                    ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) it$iv11, SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(2)), MibotTokens.INSTANCE.m9795accentWaAFU9c($composer5, 6), 0L, 0, 0.0f, null, $composer5, 48, 120);
                    $composer5.endReplaceGroup();
                } else {
                    $composer5 = $composer5;
                    $composer5.startReplaceGroup(249611882);
                    ComposerKt.sourceInformation($composer5, "304@18482L26");
                    MibotControlsKt.m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(0), $composer5, 6, 0);
                    $composer5.endReplaceGroup();
                }
                $composer5.endReplaceGroup();
            }
            if (chip2 != 0) {
                $i$f$getDp = iMo416roundToPx0680j_4;
                fullH = fullH2;
                modifier$iv = m10034scaledLiveeqLRuRQ(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), $i$f$getDp, fullH, Dp.m7946constructorimpl(120));
            } else {
                $i$f$getDp = iMo416roundToPx0680j_4;
                fullH = fullH2;
                modifier$iv = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            }
            ComposerKt.sourceInformationMarkerStart($composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv8 = (0 << 3) & 112;
            Modifier modifier$iv$iv = modifier$iv;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer5, modifier$iv$iv);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Box = $changed$iv$iv8 << 6;
            int $changed$iv$iv$iv8 = ($i$f$Box & 896) | 6;
            String str11 = str2;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, str11);
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function5 = constructor8;
                $composer5.createNode(function5);
            } else {
                function5 = constructor8;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash8);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv8 >> 6) & 14;
            Composer $composer$iv = $composer5;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int $changed2 = ((0 >> 6) & 112) | 6;
            final BoxScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -738494998, "C:ConnectUi.kt#dw0oft");
            $composer$iv.startMovableGroup(391817233, Integer.valueOf(ConnectWebLayer$lambda$5(gen$delegate)));
            ComposerKt.sourceInformation($composer$iv, "310@18968L201,315@19218L96,310@18946L369");
            $composer$iv.startReplaceGroup(391818712);
            ComposerKt.sourceInformation($composer$iv, str3);
            Object it$iv12 = $composer$iv.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$42$lambda$41((Context) obj);
                    }
                };
                $composer$iv.updateRememberedValue(value$iv12);
                it$iv12 = value$iv12;
            }
            Function1 function16 = (Function1) it$iv12;
            $composer$iv.endReplaceGroup();
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer$iv.startReplaceGroup(391826607);
            ComposerKt.sourceInformation($composer$iv, str3);
            boolean invalid$iv5 = ((($changed2 & 14) ^ 6) > 4 && $composer$iv.changed($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466)) || ($changed2 & 6) == 4;
            Object it$iv13 = $composer$iv.rememberedValue();
            if (invalid$iv5 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv13 = new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$45$lambda$44($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466, (WebView) obj);
                    }
                };
                $composer$iv.updateRememberedValue(value$iv13);
                it$iv13 = value$iv13;
            }
            $composer$iv.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function16, modifierFillMaxSize$default2, null, (Function1) it$iv13, null, $composer$iv, 54, 20);
            $composer$iv.endMovableGroup();
            final WebView pw = ConnectWebLayer$lambda$6(popupWeb$delegate);
            $composer$iv.startReplaceGroup(391832082);
            ComposerKt.sourceInformation($composer$iv, "");
            if (pw != null) {
                $composer$iv.startMovableGroup(1176668511, pw);
                ComposerKt.sourceInformation($composer$iv, "319@19481L11,319@19426L921");
                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                long surface3 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getSurface();
                Modifier modifier$iv8 = BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default3, Color.m5201copywmQWz5c(surface3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(surface3) : 1.0f, (14 & 2) != 0 ? Color.m5209getRedimpl(surface3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(surface3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(surface3) : 0.0f), null, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv9 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv8);
                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str11);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function6 = constructor9;
                    $composer$iv.createNode(function6);
                } else {
                    function6 = constructor9;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.m4522constructorimpl($composer$iv);
                str5 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                    $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                    $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), setCompositeKeyHash9);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i16 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int $changed3 = ((0 >> 6) & 112) | 6;
                final ColumnScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2455_u24lambda_u2454 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1996019180, "C320@19550L511,324@20112L62,325@20267L53,324@20090L231:ConnectUi.kt#dw0oft");
                Modifier modifier$iv9 = PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(6));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, str);
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                int $changed$iv$iv$iv10 = ((390 >> 3) & 14) | ((390 >> 3) & 112);
                MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer$iv, $changed$iv$iv$iv10);
                int $changed$iv$iv10 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv10 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv9);
                Function0<ComposeUiNode> constructor10 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv10 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str11);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function7 = constructor10;
                    $composer$iv.createNode(function7);
                } else {
                    function7 = constructor10;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.m4522constructorimpl($composer$iv);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv10.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                    $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
                    $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), setCompositeKeyHash10);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i18 = ((390 >> 6) & 112) | 6;
                RowScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2455_u24lambda_u2454_u24lambda_u2448 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1135132557, "C321@19802L11,321@19706L150,322@19952L8,322@19992L24,322@19889L142:ConnectUi.kt#dw0oft");
                TextKt.m3225Text4IGK_g("登录窗口", RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2455_u24lambda_u2454_u24lambda_u2448, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 199686, 0, 131024);
                long jM9831getSecondaryXSAIIZE3 = MibotType.INSTANCE.m9831getSecondaryXSAIIZE();
                long jM9795accentWaAFU9c3 = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer$iv, 6);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                $composer$iv.startReplaceGroup(-729344989);
                ComposerKt.sourceInformation($composer$iv, str3);
                Object it$iv14 = $composer$iv.rememberedValue();
                if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv14 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$55$lambda$54$lambda$48$lambda$47$lambda$46();
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv14);
                    it$iv14 = value$iv14;
                }
                $composer$iv.endReplaceGroup();
                TextKt.m3225Text4IGK_g("关闭", PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(companion2, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv14), Dp.m7946constructorimpl(6)), jM9795accentWaAFU9c3, jM9831getSecondaryXSAIIZE3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 3078, 0, 131056);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.startReplaceGroup(-1588391094);
                ComposerKt.sourceInformation($composer$iv, str3);
                boolean invalid$iv6 = $composer$iv.changedInstance(pw);
                Object it$iv15 = $composer$iv.rememberedValue();
                if (invalid$iv6 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv15 = new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$55$lambda$54$lambda$50$lambda$49(pw, (Context) obj);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv15);
                    it$iv15 = value$iv15;
                }
                Function1 function17 = (Function1) it$iv15;
                $composer$iv.endReplaceGroup();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2455_u24lambda_u2454, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                $composer$iv.startReplaceGroup(-1588386143);
                ComposerKt.sourceInformation($composer$iv, str3);
                boolean invalid$iv7 = ((($changed3 & 14) ^ 6) > 4 && $composer$iv.changed($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2455_u24lambda_u2454)) || ($changed3 & 6) == 4;
                Object it$iv16 = $composer$iv.rememberedValue();
                if (invalid$iv7 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv16 = new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$55$lambda$54$lambda$53$lambda$52($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2455_u24lambda_u2454, (WebView) obj);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv16);
                    it$iv16 = value$iv16;
                }
                $composer$iv.endReplaceGroup();
                AndroidView_androidKt.AndroidView(function17, modifierFillMaxWidth$default2, null, (Function1) it$iv16, null, $composer$iv, 0, 20);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endMovableGroup();
                Unit unit2 = Unit.INSTANCE;
                Unit unit3 = Unit.INSTANCE;
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(391868829);
            ComposerKt.sourceInformation($composer$iv, "330@20607L39,330@20667L41,330@20546L163");
            if (full2) {
                chip = chip2;
            } else {
                Modifier modifierMatchParentSize = $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466.matchParentSize(Modifier.INSTANCE);
                $composer$iv.startReplaceGroup(391870998);
                ComposerKt.sourceInformation($composer$iv, str3);
                Object it$iv17 = $composer$iv.rememberedValue();
                if (it$iv17 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv17 = InteractionSourceKt.MutableInteractionSource();
                    $composer$iv.updateRememberedValue(value$iv17);
                    it$iv17 = value$iv17;
                }
                MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) it$iv17;
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(391872920);
                ComposerKt.sourceInformation($composer$iv, str3);
                chip = chip2;
                boolean invalid$iv8 = $composer$iv.changed(chip);
                Object it$iv18 = $composer$iv.rememberedValue();
                if (invalid$iv8 || it$iv18 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$58$lambda$57(chip);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv18);
                    it$iv18 = value$iv18;
                }
                $composer$iv.endReplaceGroup();
                BoxKt.Box(ClickableKt.m296clickableO2vRcR0(modifierMatchParentSize, mutableInteractionSource2, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv18), $composer$iv, 0);
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(391875718);
            ComposerKt.sourceInformation($composer$iv, "332@20833L11,332@20778L881");
            if (!full2 || ConnectWebLayer$lambda$4(st$delegate).getError() == null) {
                ctx = ctx2;
                str6 = str5;
                str7 = str11;
            } else {
                Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                long surface4 = MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getSurface();
                Modifier modifier$iv10 = PaddingKt.m835padding3ABfNKs(BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default4, Color.m5201copywmQWz5c(surface4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(surface4) : 1.0f, (14 & 2) != 0 ? Color.m5209getRedimpl(surface4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(surface4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(surface4) : 0.0f), null, 2, null), Dp.m7946constructorimpl(24));
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getCenterHorizontally();
                str6 = str5;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, str6);
                MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv11 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv10);
                Function0<ComposeUiNode> constructor11 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv12 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str11);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function12 = constructor11;
                    $composer$iv.createNode(function12);
                } else {
                    function12 = constructor11;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.m4522constructorimpl($composer$iv);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv11.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv11.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv11))) {
                    $this$Layout_u24lambda_u240$iv$iv11.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv11));
                    $this$Layout_u24lambda_u240$iv$iv11.apply(Integer.valueOf(compositeKeyHash$iv$iv11), setCompositeKeyHash11);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = ($changed$iv$iv$iv12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i20 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2118576799, "C333@21101L11,333@21007L116,334@21223L11,334@21148L161,335@21334L303:ConnectUi.kt#dw0oft");
                TextKt.m3225Text4IGK_g("页面没有打开", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9834getTitleXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 199686, 0, 131026);
                String error = ConnectWebLayer$lambda$4(st$delegate).getError();
                TextKt.m3225Text4IGK_g(error == null ? "" : error, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, Dp.m7946constructorimpl(16), 5, null), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 3120, 0, 131056);
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, str);
                Modifier modifier$iv11 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getTop();
                int $i$f$Layout2 = ((48 >> 3) & 14) | ((48 >> 3) & 112);
                MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer$iv, $i$f$Layout2);
                int $changed$iv$iv12 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv11);
                Function0<ComposeUiNode> constructor12 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv13 = (($changed$iv$iv12 << 6) & 896) | 6;
                str8 = "C89@4557L9:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, str11);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    function13 = constructor12;
                    $composer$iv.createNode(function13);
                } else {
                    function13 = constructor12;
                    $composer$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.m4522constructorimpl($composer$iv);
                str7 = str11;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv12.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv12.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv12))) {
                    $this$Layout_u24lambda_u240$iv$iv12.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv12));
                    $this$Layout_u24lambda_u240$iv$iv12.apply(Integer.valueOf(compositeKeyHash$iv$iv12), setCompositeKeyHash12);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                int i21 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i22 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 256719992, "C336@21439L52,336@21421L71,337@21543L53,337@21521L90:ConnectUi.kt#dw0oft");
                $composer$iv.startReplaceGroup(1116660385);
                ComposerKt.sourceInformation($composer$iv, str3);
                Object it$iv19 = $composer$iv.rememberedValue();
                if (it$iv19 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv19 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$65$lambda$64$lambda$60$lambda$59();
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv19);
                    it$iv19 = value$iv19;
                }
                $composer$iv.endReplaceGroup();
                MibotUiKt.MibotButton("重试", (Function0) it$iv19, null, false, false, false, $composer$iv, 54, 60);
                $composer$iv.startReplaceGroup(1116663714);
                ComposerKt.sourceInformation($composer$iv, str3);
                ctx = ctx2;
                boolean invalid$iv9 = $composer$iv.changedInstance(ctx) | $composer$iv.changed(st$delegate);
                Object it$iv20 = $composer$iv.rememberedValue();
                if (invalid$iv9 || it$iv20 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv20 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$65$lambda$64$lambda$63$lambda$62(ctx, st$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv20);
                    it$iv20 = value$iv20;
                }
                $composer$iv.endReplaceGroup();
                MibotUiKt.MibotButton("用浏览器打开", (Function0) it$iv20, null, false, true, false, $composer$iv, 24582, 44);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
            }
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            Composer $composer6 = $composer5;
            $composer6.startReplaceGroup(249717312);
            ComposerKt.sourceInformation($composer6, "343@21782L14,343@21733L2309");
            if (chip) {
                $composer3 = $composer6;
            } else {
                Modifier modifier$iv12 = PaddingKt.m838paddingqDBjuR0(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer6, 6)), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(12));
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer6, 1341605231, str6);
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer6, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv13 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer6, modifier$iv12);
                Function0<ComposeUiNode> constructor13 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv13 << 6) & 896) | 6;
                String str12 = str7;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, str12);
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function8 = constructor13;
                    $composer6.createNode(function8);
                } else {
                    function8 = constructor13;
                    $composer6.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.m4522constructorimpl($composer6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv13.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv13.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv13))) {
                    $this$Layout_u24lambda_u240$iv$iv13.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv13));
                    $this$Layout_u24lambda_u240$iv$iv13.apply(Integer.valueOf(compositeKeyHash$iv$iv13), setCompositeKeyHash13);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                int i23 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 2093002350, str8);
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i24 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -735520021, "C356@23038L986:ConnectUi.kt#dw0oft");
                $composer6.startReplaceGroup(391914025);
                ComposerKt.sourceInformation($composer6, "345@21988L378,*349@22469L11,349@22410L71");
                if (isKey2 && ConnectWebLayer$lambda$4(st$delegate).getPasteOpen()) {
                    Alignment.Vertical bottom = Alignment.INSTANCE.getBottom();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                    str9 = str;
                    ComposerKt.sourceInformationMarkerStart($composer6, 844473419, str9);
                    Modifier modifier$iv13 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, bottom, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv14 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer6, modifier$iv13);
                    Function0<ComposeUiNode> constructor14 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv15 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, str12);
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function11 = constructor14;
                        $composer6.createNode(function11);
                    } else {
                        function11 = constructor14;
                        $composer6.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.m4522constructorimpl($composer6);
                    $composer3 = $composer6;
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv14.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv14.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv14))) {
                        $this$Layout_u24lambda_u240$iv$iv14.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv14));
                        $this$Layout_u24lambda_u240$iv$iv14.apply(Integer.valueOf(compositeKeyHash$iv$iv14), setCompositeKeyHash14);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                    int i25 = ($changed$iv$iv$iv15 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i26 = ((432 >> 6) & 112) | 6;
                    RowScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2471 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer6, 2119660497, "C346@22130L14,346@22112L122,347@22281L28,347@22263L77:ConnectUi.kt#dw0oft");
                    String strConnectWebLayer$lambda$23 = ConnectWebLayer$lambda$23(paste$delegate2);
                    $composer6.startReplaceGroup(1176755164);
                    ComposerKt.sourceInformation($composer6, str3);
                    paste$delegate = paste$delegate2;
                    boolean invalid$iv10 = $composer6.changed(paste$delegate);
                    Object value$iv21 = $composer6.rememberedValue();
                    if (invalid$iv10 || value$iv21 == Composer.INSTANCE.getEmpty()) {
                        value$iv21 = new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$71$lambda$68$lambda$67(paste$delegate, (String) obj);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv21);
                    }
                    $composer6.endReplaceGroup();
                    MibotControlsKt.m9766GlassFieldllUQ5bY(strConnectWebLayer$lambda$23, (Function1) value$iv21, "粘贴 Key", RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2471, Modifier.INSTANCE, 1.0f, false, 2, null), "把复制的 Key 粘贴到这里", true, false, 0, 0, null, $composer6, 221568, 960);
                    $composer6.startReplaceGroup(1176760010);
                    ComposerKt.sourceInformation($composer6, str3);
                    boolean invalid$iv11 = $composer6.changed(paste$delegate);
                    Object value$iv22 = $composer6.rememberedValue();
                    if (invalid$iv11 || value$iv22 == Composer.INSTANCE.getEmpty()) {
                        value$iv22 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$71$lambda$70$lambda$69(paste$delegate);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv22);
                    }
                    $composer6.endReplaceGroup();
                    MibotUiKt.MibotButton("保存", (Function0) value$iv22, null, !StringsKt.isBlank(ConnectWebLayer$lambda$23(paste$delegate)), false, false, $composer6, 6, 52);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    String it = ConnectWebLayer$lambda$4(st$delegate).getPasteMsg();
                    if (it != null) {
                        TextKt.m3225Text4IGK_g(it, (Modifier) null, MibotTokens.INSTANCE.m9823warnColorWaAFU9c($composer6, 6), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, 3072, 0, 131058);
                        Unit unit4 = Unit.INSTANCE;
                        Unit unit5 = Unit.INSTANCE;
                    }
                } else {
                    $composer3 = $composer6;
                    paste$delegate = paste$delegate2;
                    str9 = str;
                }
                $composer6.endReplaceGroup();
                $composer6.startReplaceGroup(391932858);
                ComposerKt.sourceInformation($composer6, "351@22537L480");
                if (isKey2) {
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                    ComposerKt.sourceInformationMarkerStart($composer6, 844473419, str9);
                    Modifier modifier$iv14 = Modifier.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer6, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv15 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                    CompositionLocalMap localMap$iv$iv15 = $composer6.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer6, modifier$iv14);
                    Function0<ComposeUiNode> constructor15 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv16 = (($changed$iv$iv15 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, str12);
                    if (!($composer6.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer6.startReusableNode();
                    if ($composer6.getInserting()) {
                        function10 = constructor15;
                        $composer6.createNode(function10);
                    } else {
                        function10 = constructor15;
                        $composer6.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.m4522constructorimpl($composer6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv15.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv15.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv15))) {
                        $this$Layout_u24lambda_u240$iv$iv15.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv15));
                        $this$Layout_u24lambda_u240$iv$iv15.apply(Integer.valueOf(compositeKeyHash$iv$iv15), setCompositeKeyHash15);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                    int i27 = ($changed$iv$iv$iv16 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i28 = ((48 >> 6) & 112) | 6;
                    RowScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2479 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer6, 2120168029, "C354@22917L30,354@22893L102:ConnectUi.kt#dw0oft");
                    if (ConnectWebLayer$lambda$4(st$delegate).getTookOver()) {
                        $composer6.startReplaceGroup(2120176057);
                        ComposerKt.sourceInformation($composer6, "352@22656L24,352@22636L91");
                        Modifier modifierWeight$default = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2479, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer6.startReplaceGroup(1176772006);
                        ComposerKt.sourceInformation($composer6, str3);
                        Object it$iv21 = $composer6.rememberedValue();
                        if (it$iv21 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv23 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$79$lambda$74$lambda$73();
                                }
                            };
                            $composer6.updateRememberedValue(value$iv23);
                            it$iv21 = value$iv23;
                        }
                        $composer6.endReplaceGroup();
                        MibotUiKt.MibotButton("继续自动", (Function0) it$iv21, modifierWeight$default, false, true, false, $composer6, 24630, 40);
                        $composer6.endReplaceGroup();
                    } else {
                        if (ConnectWebLayer$lambda$4(st$delegate).getHandedOff()) {
                            $composer6.startReplaceGroup(2120403380);
                        } else {
                            $composer6.startReplaceGroup(2120314968);
                            ComposerKt.sourceInformation($composer6, "353@22795L26,353@22776L92");
                            Modifier modifierWeight$default2 = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2479, Modifier.INSTANCE, 1.0f, false, 2, null);
                            $composer6.startReplaceGroup(1176776456);
                            ComposerKt.sourceInformation($composer6, str3);
                            Object it$iv22 = $composer6.rememberedValue();
                            if (it$iv22 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv24 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$79$lambda$76$lambda$75();
                                    }
                                };
                                $composer6.updateRememberedValue(value$iv24);
                                it$iv22 = value$iv24;
                            }
                            $composer6.endReplaceGroup();
                            MibotUiKt.MibotButton("我接手", (Function0) it$iv22, modifierWeight$default2, false, true, false, $composer6, 24630, 40);
                        }
                        $composer6.endReplaceGroup();
                    }
                    boolean z = !full2;
                    Modifier modifierWeight$default3 = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2479, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer6.startReplaceGroup(1176780364);
                    ComposerKt.sourceInformation($composer6, str3);
                    boolean invalid$iv12 = $composer6.changedInstance(ctx);
                    Object value$iv25 = $composer6.rememberedValue();
                    if (invalid$iv12 || value$iv25 == Composer.INSTANCE.getEmpty()) {
                        value$iv25 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$79$lambda$78$lambda$77(ctx);
                            }
                        };
                        $composer6.updateRememberedValue(value$iv25);
                    }
                    $composer6.endReplaceGroup();
                    MibotUiKt.MibotButton("我已复制 Key", (Function0) value$iv25, modifierWeight$default3, false, z, false, $composer6, 6, 40);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    $composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                    ComposerKt.sourceInformationMarkerEnd($composer6);
                }
                $composer6.endReplaceGroup();
                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, str9);
                Modifier modifier$iv15 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer6, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv16 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer6.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer6, modifier$iv15);
                Function0<ComposeUiNode> constructor16 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv17 = (($changed$iv$iv16 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, str12);
                if (!($composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer6.startReusableNode();
                if ($composer6.getInserting()) {
                    function9 = constructor16;
                    $composer6.createNode(function9);
                } else {
                    function9 = constructor16;
                    $composer6.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.m4522constructorimpl($composer6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv16.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv16.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv16))) {
                    $this$Layout_u24lambda_u240$iv$iv16.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv16));
                    $this$Layout_u24lambda_u240$iv$iv16.apply(Integer.valueOf(compositeKeyHash$iv$iv16), setCompositeKeyHash16);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                int i29 = ($changed$iv$iv$iv17 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i30 = ((48 >> 6) & 112) | 6;
                RowScope $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer6, 2120680707, "C357@23138L24,357@23120L89:ConnectUi.kt#dw0oft");
                Modifier modifierWeight$default4 = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer6.startReplaceGroup(1176787430);
                ComposerKt.sourceInformation($composer6, str3);
                Object it$iv23 = $composer6.rememberedValue();
                if (it$iv23 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv26 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$81$lambda$80();
                        }
                    };
                    $composer6.updateRememberedValue(value$iv26);
                    it$iv23 = value$iv26;
                }
                $composer6.endReplaceGroup();
                MibotUiKt.MibotButton("取消", (Function0) it$iv23, modifierWeight$default4, false, true, false, $composer6, 24630, 40);
                $composer6.startReplaceGroup(1176791246);
                ComposerKt.sourceInformation($composer6, r6);
                if (full2) {
                    if (ConnectWebLayer$lambda$4(st$delegate).getHandedOff()) {
                        $composer6.startReplaceGroup(2120832823);
                        ComposerKt.sourceInformation($composer6, "360@23346L23,360@23326L90,361@23472L28,361@23449L98");
                        Modifier modifierWeight$default5 = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer6.startReplaceGroup(1176794085);
                        ComposerKt.sourceInformation($composer6, str3);
                        Object it$iv24 = $composer6.rememberedValue();
                        if (it$iv24 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv27 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$83$lambda$82();
                                }
                            };
                            $composer6.updateRememberedValue(value$iv27);
                            it$iv24 = value$iv27;
                        }
                        $composer6.endReplaceGroup();
                        MibotUiKt.MibotButton("稍后再说", (Function0) it$iv24, modifierWeight$default5, false, true, false, $composer6, 24630, 40);
                        Modifier modifierWeight$default6 = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer6.startReplaceGroup(1176798122);
                        ComposerKt.sourceInformation($composer6, str3);
                        boolean invalid$iv13 = $composer6.changedInstance(ctx);
                        Object it$iv25 = $composer6.rememberedValue();
                        if (invalid$iv13 || it$iv25 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv28 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$85$lambda$84(ctx);
                                }
                            };
                            $composer6.updateRememberedValue(value$iv28);
                            it$iv25 = value$iv28;
                        }
                        $composer6.endReplaceGroup();
                        MibotUiKt.MibotButton("再次打开浏览器", (Function0) it$iv25, modifierWeight$default6, false, true, false, $composer6, 24582, 40);
                        $composer6.endReplaceGroup();
                    } else if (ConnectWebLayer$lambda$4(st$delegate).getHandoff()) {
                        $composer6.startReplaceGroup(1176802241);
                        ComposerKt.sourceInformation($composer6, "362@23621L28,362@23599L83");
                        $composer6.startReplaceGroup(1176802890);
                        ComposerKt.sourceInformation($composer6, str3);
                        boolean invalid$iv14 = $composer6.changedInstance(ctx);
                        Object it$iv26 = $composer6.rememberedValue();
                        if (invalid$iv14 || it$iv26 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv29 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$87$lambda$86(ctx);
                                }
                            };
                            $composer6.updateRememberedValue(value$iv29);
                            it$iv26 = value$iv29;
                        }
                        $composer6.endReplaceGroup();
                        MibotUiKt.MibotButton("用浏览器完成", (Function0) it$iv26, RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493, Modifier.INSTANCE, 1.0f, false, 2, null), false, false, false, $composer6, 6, 56);
                        $composer6.endReplaceGroup();
                    } else if (ConnectWebLayer$lambda$4(st$delegate).getCanSaveLogin()) {
                        $composer6.startReplaceGroup(1176806657);
                        ComposerKt.sourceInformation($composer6, "363@23760L27,363@23737L83");
                        $composer6.startReplaceGroup(1176807337);
                        ComposerKt.sourceInformation($composer6, str3);
                        Object it$iv27 = $composer6.rememberedValue();
                        if (it$iv27 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv30 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$89$lambda$88();
                                }
                            };
                            $composer6.updateRememberedValue(value$iv30);
                            it$iv27 = value$iv30;
                        }
                        $composer6.endReplaceGroup();
                        MibotUiKt.MibotButton("我已登录，保存", (Function0) it$iv27, RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493, Modifier.INSTANCE, 1.0f, false, 2, null), false, false, false, $composer6, 54, 56);
                        $composer6.endReplaceGroup();
                    } else {
                        $composer6.startReplaceGroup(2121385274);
                        ComposerKt.sourceInformation($composer6, "364@23876L53,364@23854L122");
                        Modifier modifierWeight$default7 = RowScope.weight$default($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer6.startReplaceGroup(1176811075);
                        ComposerKt.sourceInformation($composer6, str3);
                        boolean invalid$iv15 = $composer6.changedInstance(ctx) | $composer6.changed(st$delegate);
                        Object it$iv28 = $composer6.rememberedValue();
                        if (invalid$iv15 || it$iv28 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv31 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ConnectUiKt.ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91(ctx, st$delegate);
                                }
                            };
                            $composer6.updateRememberedValue(value$iv31);
                            it$iv28 = value$iv31;
                        }
                        $composer6.endReplaceGroup();
                        MibotUiKt.MibotButton("用浏览器打开", (Function0) it$iv28, modifierWeight$default7, false, true, false, $composer6, 24582, 40);
                        $composer6.endReplaceGroup();
                    }
                }
                $composer6.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                ComposerKt.sourceInformationMarkerEnd($composer6);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            r7.endNode();
            ComposerKt.sourceInformationMarkerEnd(r7);
            ComposerKt.sourceInformationMarkerEnd(r7);
            ComposerKt.sourceInformationMarkerEnd(r7);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConnectUiKt.ConnectWebLayer$lambda$97($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final AutoKey.Host ConnectWebLayer$lambda$4(State<AutoKey.Host> state) {
        Object thisObj$iv = state.getValue();
        return (AutoKey.Host) thisObj$iv;
    }

    private static final int ConnectWebLayer$lambda$5(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    private static final WebView ConnectWebLayer$lambda$6(State<? extends WebView> state) {
        Object thisObj$iv = state.getValue();
        return (WebView) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ConnectWebLayer$lambda$9(MutableIntState $resumes$delegate) {
        MutableIntState $this$getValue$iv = $resumes$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ConnectWebLayer$lambda$14$lambda$13(final Lifecycle $lifecycle, final MutableIntState $resumes$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver obs = new LifecycleEventObserver() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda36
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ConnectUiKt.ConnectWebLayer$lambda$14$lambda$13$lambda$11($resumes$delegate, lifecycleOwner, event);
            }
        };
        $lifecycle.addObserver(obs);
        return new DisposableEffectResult() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$ConnectWebLayer$lambda$14$lambda$13$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $lifecycle.removeObserver(obs);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConnectWebLayer$lambda$14$lambda$13$lambda$11(MutableIntState $resumes$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event e) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(e, "e");
        if (e == Lifecycle.Event.ON_RESUME) {
            $resumes$delegate.setIntValue(ConnectWebLayer$lambda$9($resumes$delegate) + 1);
        }
    }

    private static final long ConnectWebLayer$lambda$17(MutableLongState $nowMs$delegate) {
        MutableLongState $this$getValue$iv = $nowMs$delegate;
        return $this$getValue$iv.getLongValue();
    }

    private static final String ConnectWebLayer$lambda$23(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$29$lambda$28() {
        AutoKey.INSTANCE.userCollapse(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$37$lambda$36$lambda$35$lambda$34() {
        AutoKey.INSTANCE.userCollapse(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ConnectWebLayer$lambda$96$lambda$95$lambda$39$lambda$38(State $st$delegate) {
        return ConnectWebLayer$lambda$4($st$delegate).getProgress() / 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$42$lambda$41(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        WebView $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440 = new WebView(c);
        configureConnectWeb($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440, c);
        AutoKey.INSTANCE.setWeb$app_githubDebug($this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440);
        return $this$ConnectWebLayer_u24lambda_u2496_u24lambda_u2495_u24lambda_u2466_u24lambda_u2442_u24lambda_u2441_u24lambda_u2440;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$45$lambda$44(BoxScope $this_Box, WebView w) {
        Intrinsics.checkNotNullParameter(w, "w");
        if (AutoKey.INSTANCE.getWeb$app_githubDebug() == w) {
            AutoKey.INSTANCE.setWeb$app_githubDebug(null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            w.stopLoading();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        w.destroy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$55$lambda$54$lambda$48$lambda$47$lambda$46() {
        AutoKey.INSTANCE.closePopup();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$55$lambda$54$lambda$50$lambda$49(WebView $pw, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewParent parent = $pw.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView($pw);
        }
        return $pw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$55$lambda$54$lambda$53$lambda$52(ColumnScope $this_Column, WebView w) {
        Intrinsics.checkNotNullParameter(w, "w");
        try {
            Result.Companion companion = Result.INSTANCE;
            w.stopLoading();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        w.destroy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$58$lambda$57(boolean $chip) {
        if ($chip) {
            AutoKey.INSTANCE.userCollapse(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$65$lambda$64$lambda$60$lambda$59() {
        AutoKey.INSTANCE.onPageError(null);
        WebView web$app_githubDebug = AutoKey.INSTANCE.getWeb$app_githubDebug();
        if (web$app_githubDebug != null) {
            web$app_githubDebug.reload();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$66$lambda$65$lambda$64$lambda$63$lambda$62(Context $ctx, State $st$delegate) {
        String url = ConnectWebLayer$lambda$4($st$delegate).getUrl();
        if (StringsKt.isBlank(url)) {
            url = ConnectWebLayer$lambda$4($st$delegate).getLoadUrl();
        }
        openInBrowser($ctx, url);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$71$lambda$68$lambda$67(MutableState $paste$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $paste$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$71$lambda$70$lambda$69(MutableState $paste$delegate) {
        AutoKey.INSTANCE.userPaste(ConnectWebLayer$lambda$23($paste$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$79$lambda$74$lambda$73() {
        AutoKey.INSTANCE.userResume();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$79$lambda$76$lambda$75() {
        AutoKey.INSTANCE.userTakeOver();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$79$lambda$78$lambda$77(Context $ctx) {
        AutoKey.INSTANCE.userCopiedKey($ctx);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$81$lambda$80() {
        AutoKey.INSTANCE.userCancel();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$83$lambda$82() {
        AutoKey.INSTANCE.userLater();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$85$lambda$84(Context $ctx) {
        AutoKey.INSTANCE.userHandoff($ctx);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$87$lambda$86(Context $ctx) {
        AutoKey.INSTANCE.userHandoff($ctx);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$89$lambda$88() {
        AutoKey.INSTANCE.userSaveLogin();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectWebLayer$lambda$96$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91(Context $ctx, State $st$delegate) {
        String url = ConnectWebLayer$lambda$4($st$delegate).getUrl();
        if (StringsKt.isBlank(url)) {
            url = ConnectWebLayer$lambda$4($st$delegate).getLoadUrl();
        }
        openInBrowser($ctx, url);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01de  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:63:0x01eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:68:0x0214  */
    /* JADX WARN: Code duplicated, block: B:69:0x021d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0221  */
    /* JADX WARN: Code duplicated, block: B:73:0x023b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0240  */
    /* JADX WARN: Code duplicated, block: B:76:0x0258  */
    private static final void StepChecklist(final int current, final boolean done, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        int $i$f$forEachIndexed;
        int $i$f$forEachIndexed2;
        boolean z;
        boolean past;
        boolean z2;
        boolean now;
        String str;
        FontWeight semi;
        long jM5201copywmQWz5c;
        Composer $composer2 = $composer.startRestartGroup(1258940674);
        ComposerKt.sourceInformation($composer2, "C(StepChecklist)376@24230L695:ConnectUi.kt#dw0oft");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(current) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(done) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1258940674, $dirty, -1, "com.openminis.app.mibot.vault.StepChecklist (ConnectUi.kt:375)");
            }
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((54 >> 6) & 112) | 6;
            RowScope $this$StepChecklist_u24lambda_u2499 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 878298109, "C:ConnectUi.kt#dw0oft");
            $composer2.startReplaceGroup(1136711381);
            ComposerKt.sourceInformation($composer2, "*380@24486L423");
            Iterable $this$forEachIndexed$iv = AkStep.INSTANCE.getCHECKLIST();
            int $i$f$forEachIndexed3 = 0;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                String label = (String) item$iv;
                int i3 = index$iv;
                if (done) {
                    $i$f$forEachIndexed = $i$f$forEachIndexed3;
                    $i$f$forEachIndexed2 = i3;
                } else {
                    $i$f$forEachIndexed = $i$f$forEachIndexed3;
                    $i$f$forEachIndexed2 = i3;
                    if ($i$f$forEachIndexed2 >= current) {
                        z = false;
                    }
                    past = z;
                    if (done && $i$f$forEachIndexed2 == current) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    now = z2;
                    if (past) {
                        str = "✓ ";
                    } else if (now) {
                        str = "● ";
                    } else {
                        str = "○ ";
                    }
                    int compositeKeyHash$iv$iv2 = compositeKeyHash$iv$iv;
                    String str2 = str + label;
                    long jM9827getCaptionXSAIIZE = MibotType.INSTANCE.m9827getCaptionXSAIIZE();
                    int iM7853getClipgIe3tQ8 = TextOverflow.INSTANCE.m7853getClipgIe3tQ8();
                    if (now) {
                        semi = MibotType.INSTANCE.getSemi();
                    } else {
                        semi = null;
                    }
                    if (now) {
                        $composer2.startReplaceGroup(2070777771);
                        ComposerKt.sourceInformation($composer2, "382@24734L8");
                        jM5201copywmQWz5c = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6);
                    } else if (past) {
                        $composer2.startReplaceGroup(2070779180);
                        ComposerKt.sourceInformation($composer2, "382@24766L11");
                        jM5201copywmQWz5c = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface();
                    } else {
                        $composer2.startReplaceGroup(2070781173);
                        ComposerKt.sourceInformation($composer2, "382@24811L11");
                        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                        jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
                    }
                    $composer2.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(str2, RowScope.weight$default($this$StepChecklist_u24lambda_u2499, Modifier.INSTANCE, 1.0f, false, 2, null), jM5201copywmQWz5c, jM9827getCaptionXSAIIZE, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7853getClipgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120784);
                    index$iv = index$iv2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed3 = $i$f$forEachIndexed;
                    compositeKeyHash$iv$iv = compositeKeyHash$iv$iv2;
                }
                z = true;
                past = z;
                if (done) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                now = z2;
                if (past) {
                    str = "✓ ";
                } else if (now) {
                    str = "● ";
                } else {
                    str = "○ ";
                }
                int compositeKeyHash$iv$iv3 = compositeKeyHash$iv$iv;
                String str3 = str + label;
                long jM9827getCaptionXSAIIZE2 = MibotType.INSTANCE.m9827getCaptionXSAIIZE();
                int iM7853getClipgIe3tQ9 = TextOverflow.INSTANCE.m7853getClipgIe3tQ8();
                if (now) {
                    semi = MibotType.INSTANCE.getSemi();
                } else {
                    semi = null;
                }
                if (now) {
                    $composer2.startReplaceGroup(2070777771);
                    ComposerKt.sourceInformation($composer2, "382@24734L8");
                    jM5201copywmQWz5c = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6);
                } else if (past) {
                    $composer2.startReplaceGroup(2070779180);
                    ComposerKt.sourceInformation($composer2, "382@24766L11");
                    jM5201copywmQWz5c = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface();
                } else {
                    $composer2.startReplaceGroup(2070781173);
                    ComposerKt.sourceInformation($composer2, "382@24811L11");
                    long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                    jM5201copywmQWz5c = Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f);
                }
                $composer2.endReplaceGroup();
                TextKt.m3225Text4IGK_g(str3, RowScope.weight$default($this$StepChecklist_u24lambda_u2499, Modifier.INSTANCE, 1.0f, false, 2, null), jM5201copywmQWz5c, jM9827getCaptionXSAIIZE2, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7853getClipgIe3tQ9, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3120, 120784);
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed3 = $i$f$forEachIndexed;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConnectUiKt.StepChecklist$lambda$100(current, done, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: scaledLive-eqLRuRQ, reason: not valid java name */
    private static final Modifier m10034scaledLiveeqLRuRQ(Modifier $this$scaledLive_u2deqLRuRQ, final int fullW, final int fullH, final float maxH) {
        return LayoutModifierKt.layout($this$scaledLive_u2deqLRuRQ, new Function3() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ConnectUiKt.scaledLive_eqLRuRQ$lambda$103(fullW, fullH, maxH, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult scaledLive_eqLRuRQ$lambda$103(int $fullW, int $fullH, float $maxH, MeasureScope layout, Measurable m, Constraints c) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(m, "m");
        final Placeable p = m.mo6621measureBRTryo0(Constraints.INSTANCE.m7909fixedJhjzzOo(RangesKt.coerceAtLeast($fullW, 1), RangesKt.coerceAtLeast($fullH, 1)));
        int outW = Constraints.m7895getHasBoundedWidthimpl(c.getValue()) ? Constraints.m7899getMaxWidthimpl(c.getValue()) : $fullW;
        final float sc = outW / RangesKt.coerceAtLeast($fullW, 1);
        int outH = RangesKt.coerceAtMost((int) ($fullH * sc), layout.mo416roundToPx0680j_4($maxH));
        return MeasureScope.layout$default(layout, outW, outH, null, new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectUiKt.scaledLive_eqLRuRQ$lambda$103$lambda$102(p, sc, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scaledLive_eqLRuRQ$lambda$103$lambda$102(Placeable $p, final float $sc, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeWithLayer$default(layout, $p, 0, 0, 0.0f, new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectUiKt.scaledLive_eqLRuRQ$lambda$103$lambda$102$lambda$101($sc, (GraphicsLayerScope) obj);
            }
        }, 4, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scaledLive_eqLRuRQ$lambda$103$lambda$102$lambda$101(float $sc, GraphicsLayerScope placeWithLayer) {
        Intrinsics.checkNotNullParameter(placeWithLayer, "$this$placeWithLayer");
        placeWithLayer.setScaleX($sc);
        placeWithLayer.setScaleY($sc);
        placeWithLayer.mo5405setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.0f, 0.0f));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x065b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0667  */
    /* JADX WARN: Code duplicated, block: B:104:0x066d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0764  */
    /* JADX WARN: Code duplicated, block: B:116:0x0767  */
    /* JADX WARN: Code duplicated, block: B:119:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:122:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:124:0x0821  */
    /* JADX WARN: Code duplicated, block: B:125:0x0823  */
    /* JADX WARN: Code duplicated, block: B:132:0x083a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0867  */
    /* JADX WARN: Code duplicated, block: B:149:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:152:0x0908 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x090a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0934  */
    /* JADX WARN: Code duplicated, block: B:156:0x0937  */
    /* JADX WARN: Code duplicated, block: B:163:0x0985  */
    /* JADX WARN: Code duplicated, block: B:165:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:167:0x09e0  */
    /* JADX WARN: Code duplicated, block: B:168:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:175:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:177:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:183:0x0a4e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:189:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:193:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:197:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:201:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:66:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0505  */
    /* JADX WARN: Code duplicated, block: B:89:0x050b  */
    public static final void ConnectChoiceSheet(final VaultService s, Function0<Unit> function0, Composer $composer, final int $changed) {
        Alignment contentAlignment$iv;
        String str;
        Object it$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String str2;
        String appName;
        String appName2;
        String webHost;
        final String installed;
        boolean z;
        boolean z2;
        boolean invalid$iv;
        Object it$iv2;
        boolean z3;
        boolean invalid$iv2;
        Object it$iv3;
        String str3;
        boolean invalid$iv3;
        Object it$iv4;
        boolean z4;
        boolean invalid$iv4;
        Object it$iv5;
        final Function0<Unit> onDismiss = function0;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1556505404);
        ComposerKt.sourceInformation($composer2, "C(ConnectChoiceSheet)P(1)407@25905L7,408@25933L56,409@26007L48,410@26096L7,411@26146L210,411@26118L238,416@26416L3744:ConnectUi.kt#dw0oft");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(s) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1556505404, $dirty2, -1, "com.openminis.app.mibot.vault.ConnectChoiceSheet (ConnectUi.kt:406)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context ctx = (Context) objConsume;
            String id = s.getId();
            $composer2.startReplaceGroup(382705921);
            ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
            boolean invalid$iv5 = $composer2.changed(id);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = LoginTargets.INSTANCE.installedPackage(ctx, s);
                $composer2.updateRememberedValue(value$iv);
                it$iv6 = value$iv;
            }
            String installed2 = (String) it$iv6;
            $composer2.endReplaceGroup();
            String id2 = s.getId();
            $composer2.startReplaceGroup(382708281);
            ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
            boolean invalid$iv6 = $composer2.changed(id2);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = KeyRecipes.INSTANCE.forService(ctx, s);
                $composer2.updateRememberedValue(value$iv2);
                it$iv7 = value$iv2;
            }
            KeyRecipes.Recipe recipe = (KeyRecipes.Recipe) it$iv7;
            $composer2.endReplaceGroup();
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Lifecycle lifecycle = ((LifecycleOwner) objConsume2).getLifecycle();
            $composer2.startReplaceGroup(382712891);
            ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
            boolean invalid$iv7 = $composer2.changedInstance(ctx) | $composer2.changedInstance(lifecycle);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ConnectUiKt.ConnectChoiceSheet$lambda$109$lambda$108(lifecycle, ctx, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv8 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycle, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv8, $composer2, 0);
            String host = Uri.parse(s.getWebStart()).getHost();
            if (host == null) {
                host = "";
            }
            String webHost2 = host;
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                contentAlignment$iv = contentAlignment$iv2;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            } else {
                contentAlignment$iv = contentAlignment$iv2;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                BoxScope $this$ConnectChoiceSheet_u24lambda_u24125 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -144908633, "C417@26555L39,417@26454L182,419@26719L79,419@26832L14,418@26645L3509:ConnectUi.kt#dw0oft");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.38f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), null, 2, null);
                $composer2.startReplaceGroup(133872431);
                ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv4 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                }
                $composer2.endReplaceGroup();
                String str4 = str;
                BoxKt.Box(ClickableKt.m296clickableO2vRcR0(modifierM260backgroundbw27NRU$default, (MutableInteractionSource) it$iv, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), $composer2, 0);
                Modifier modifier$iv2 = PaddingKt.m835padding3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding(FrostKt.m11207frostedvM50KUM(SizeKt.fillMaxWidth$default($this$ConnectChoiceSheet_u24lambda_u24125.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), RoundedCornerShapeKt.m1202RoundedCornerShapea9UjIt4$default(Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(18), 0.0f, 0.0f, 12, null), FrostLevel.Sheet, false, 0.0f, null, 0L, $composer2, 384, 60), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer2, 6)), Dp.m7946constructorimpl(16));
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i4 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$ConnectChoiceSheet_u24lambda_u24125_u24lambda_u24124 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -2077569286, "C420@26878L550,428@27441L30,460@29993L11,460@29933L211:ConnectUi.kt#dw0oft");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor2;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$ConnectChoiceSheet_u24lambda_u24125_u24lambda_u24124_u24lambda_u24112 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1867348875, "C421@26948L48,422@27013L29,423@27059L355:ConnectUi.kt#dw0oft");
                MibotControlsKt.m9764BrandLogojt2gSs(s.getLogo(), s.getName(), s.getColor(), Dp.m7946constructorimpl(36), $composer2, 3072, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                Modifier modifier$iv$iv = RowScope.weight$default($this$ConnectChoiceSheet_u24lambda_u24125_u24lambda_u24124_u24lambda_u24112, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str4);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor3;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -315605857, "C424@27209L11,424@27109L122,425@27367L11,425@27252L144:ConnectUi.kt#dw0oft");
                TextKt.m3225Text4IGK_g("连接 " + s.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9834getTitleXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                if (s.getNeedsKey()) {
                    str2 = "需要 API Key 才能当模型用";
                } else {
                    str2 = "网页 / App 登录";
                }
                TextKt.m3225Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                appName = s.getAppName();
                if (appName == null) {
                    appName = s.getName();
                }
                appName2 = appName;
                if (Intrinsics.areEqual(s.getAuth(), "oauth_openrouter")) {
                    $composer2.startReplaceGroup(-2075988752);
                    ComposerKt.sourceInformation($composer2, "441@28671L85,441@28585L171");
                    $composer2.startReplaceGroup(1179961820);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                    boolean zChangedInstance = $composer2.changedInstance(ctx) | $composer2.changedInstance(s);
                    if (($dirty2 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv4 = zChangedInstance | z4;
                    it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        onDismiss = function0;
                        Object value$iv5 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$115$lambda$114(ctx, s, onDismiss);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv5);
                        it$iv5 = value$iv5;
                    } else {
                        onDismiss = function0;
                    }
                    $composer2.endReplaceGroup();
                    ConnectChoiceSheet$lambda$125$lambda$124$Option("授权登录（OAuth）", "在浏览器里点「授权」，OpenRouter 直接把 Key 交给 Omega · openrouter.ai", true, false, (Function0) it$iv5, $composer2, 438, 8);
                    $composer2.endReplaceGroup();
                    webHost = webHost2;
                } else {
                    onDismiss = function0;
                    if (s.getNeedsKey() || recipe == null) {
                        webHost = webHost2;
                        $composer2.startReplaceGroup(-2075484165);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-2075745557);
                        ComposerKt.sourceInformation($composer2, "443@28947L121,443@28828L240");
                        webHost = webHost2;
                        String str5 = "打开 " + webHost + " 并逐步显示进度（可收起成小窗），登录后自动新建「Omega」Key 并保存、探测；验证码 / 短信 / 扫码时请你来；随时可「我接手」或粘贴 Key";
                        $composer2.startReplaceGroup(1179970688);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                        boolean invalid$iv8 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s) | (($dirty2 & 112) == 32);
                        Object it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv8 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv6 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda22
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$117$lambda$116(ctx, s, onDismiss);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv6);
                            it$iv9 = value$iv6;
                        }
                        $composer2.endReplaceGroup();
                        ConnectChoiceSheet$lambda$125$lambda$124$Option("自动获取 API Key", str5, true, false, (Function0) it$iv9, $composer2, 390, 8);
                        $composer2.endReplaceGroup();
                    }
                }
                $composer2.startReplaceGroup(1179975836);
                ComposerKt.sourceInformation($composer2, "");
                if (s.getHasApp()) {
                    installed = installed2;
                } else if (installed2 != null) {
                    $composer2.startReplaceGroup(-2075407564);
                    ComposerKt.sourceInformation($composer2, "450@29383L44,449@29172L255");
                    String str6 = "打开 " + appName2 + " App 登录";
                    if (s.getNeedsKey()) {
                        str3 = "在 App 里登录不会把 API Key 交给 Omega（读不到其他 App 的凭据），要当模型用还需上面的网页方式";
                    } else {
                        str3 = "跳到 " + appName2 + " 登录；Omega 读不到 App 里的凭据，只记录「已在 App 登录」";
                    }
                    String str7 = str3;
                    boolean z5 = !s.getNeedsKey();
                    $composer2.startReplaceGroup(1179984563);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                    installed = installed2;
                    invalid$iv3 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s) | $composer2.changed(installed);
                    it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$119$lambda$118(ctx, s, installed);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                        it$iv4 = value$iv7;
                    }
                    $composer2.endReplaceGroup();
                    ConnectChoiceSheet$lambda$125$lambda$124$Option(str6, str7, z5, false, (Function0) it$iv4, $composer2, 0, 8);
                    $composer2.endReplaceGroup();
                } else {
                    installed = installed2;
                    $composer2.startReplaceGroup(-2075113064);
                    ComposerKt.sourceInformation($composer2, "452@29549L47,452@29473L123");
                    String str8 = "去应用商店安装 " + appName2;
                    $composer2.startReplaceGroup(1179989878);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                    boolean zChangedInstance2 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s);
                    if (($dirty2 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = zChangedInstance2 | z3;
                    it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv8 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$121$lambda$120(ctx, s, onDismiss);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                        it$iv3 = value$iv8;
                    }
                    $composer2.endReplaceGroup();
                    ConnectChoiceSheet$lambda$125$lambda$124$Option(str8, "未安装 · 装好后可在 App 里登录（Omega 读不到 App 内凭据）", false, false, (Function0) it$iv3, $composer2, 432, 8);
                    $composer2.endReplaceGroup();
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1179993054);
                ComposerKt.sourceInformation($composer2, "456@29786L120,456@29694L212");
                if (s.getNeedsKey() || recipe == null) {
                    String str9 = "网页登录 · " + webHost;
                    if (s.getHasApp() || installed == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    $composer2.startReplaceGroup(1179997535);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                    boolean zChangedInstance3 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s);
                    if (($dirty2 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = zChangedInstance3 | z2;
                    it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$123$lambda$122(ctx, s, onDismiss);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                        it$iv2 = value$iv9;
                    }
                    $composer2.endReplaceGroup();
                    ConnectChoiceSheet$lambda$125$lambda$124$Option(str9, "在内置浏览器里登录，登录状态加密存进台账", z, false, (Function0) it$iv2, $composer2, 48, 8);
                }
                $composer2.endReplaceGroup();
                TextKt.m3225Text4IGK_g("取消", PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(PaddingKt.m839paddingqDBjuR0$default($this$ConnectChoiceSheet_u24lambda_u24125_u24lambda_u24124.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(8)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131056);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i10 = ((6 >> 6) & 112) | 6;
            BoxScope $this$ConnectChoiceSheet_u24lambda_u24126 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -144908633, "C417@26555L39,417@26454L182,419@26719L79,419@26832L14,418@26645L3509:ConnectUi.kt#dw0oft");
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            long jM5229getBlack0d7_KjU2 = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifierM260backgroundbw27NRU$default2 = BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default2, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU2) : 0.38f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU2) : 0.0f), null, 2, null);
            $composer2.startReplaceGroup(133872431);
            ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv10);
                it$iv = value$iv10;
            }
            $composer2.endReplaceGroup();
            String str10 = str;
            BoxKt.Box(ClickableKt.m296clickableO2vRcR0(modifierM260backgroundbw27NRU$default2, (MutableInteractionSource) it$iv, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), $composer2, 0);
            Modifier modifier$iv4 = PaddingKt.m835padding3ABfNKs(WindowInsetsPaddingKt.windowInsetsPadding(FrostKt.m11207frostedvM50KUM(SizeKt.fillMaxWidth$default($this$ConnectChoiceSheet_u24lambda_u24126.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), RoundedCornerShapeKt.m1202RoundedCornerShapea9UjIt4$default(Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(18), 0.0f, 0.0f, 12, null), FrostLevel.Sheet, false, 0.0f, null, 0L, $composer2, 384, 60), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, $composer2, 6)), Dp.m7946constructorimpl(16));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str10);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i12 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$ConnectChoiceSheet_u24lambda_u24125_u24lambda_u24125 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -2077569286, "C420@26878L550,428@27441L30,460@29993L11,460@29933L211:ConnectUi.kt#dw0oft");
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv5 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv6 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str10);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor2;
                $composer2.createNode(function2);
            } else {
                function2 = constructor2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i14 = ((384 >> 6) & 112) | 6;
            RowScope $this$ConnectChoiceSheet_u24lambda_u24125_u24lambda_u24124_u24lambda_u24113 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1867348875, "C421@26948L48,422@27013L29,423@27059L355:ConnectUi.kt#dw0oft");
            MibotControlsKt.m9764BrandLogojt2gSs(s.getLogo(), s.getName(), s.getColor(), Dp.m7946constructorimpl(36), $composer2, 3072, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
            Modifier modifier$iv$iv2 = RowScope.weight$default($this$ConnectChoiceSheet_u24lambda_u24125_u24lambda_u24124_u24lambda_u24113, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv7 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str10);
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor3;
                $composer2.createNode(function3);
            } else {
                function3 = constructor3;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i16 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -315605857, "C424@27209L11,424@27109L122,425@27367L11,425@27252L144:ConnectUi.kt#dw0oft");
            TextKt.m3225Text4IGK_g("连接 " + s.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9834getTitleXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
            if (s.getNeedsKey()) {
                str2 = "需要 API Key 才能当模型用";
            } else {
                str2 = "网页 / App 登录";
            }
            TextKt.m3225Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
            appName = s.getAppName();
            if (appName == null) {
                appName = s.getName();
            }
            appName2 = appName;
            if (Intrinsics.areEqual(s.getAuth(), "oauth_openrouter")) {
                $composer2.startReplaceGroup(-2075988752);
                ComposerKt.sourceInformation($composer2, "441@28671L85,441@28585L171");
                $composer2.startReplaceGroup(1179961820);
                ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                boolean zChangedInstance4 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s);
                if (($dirty2 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv4 = zChangedInstance4 | z4;
                it$iv5 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    onDismiss = function0;
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$115$lambda$114(ctx, s, onDismiss);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv5 = value$iv11;
                } else {
                    onDismiss = function0;
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$115$lambda$114(ctx, s, onDismiss);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    it$iv5 = value$iv12;
                }
                $composer2.endReplaceGroup();
                ConnectChoiceSheet$lambda$125$lambda$124$Option("授权登录（OAuth）", "在浏览器里点「授权」，OpenRouter 直接把 Key 交给 Omega · openrouter.ai", true, false, (Function0) it$iv5, $composer2, 438, 8);
                $composer2.endReplaceGroup();
                webHost = webHost2;
            } else {
                onDismiss = function0;
                if (s.getNeedsKey()) {
                    webHost = webHost2;
                    $composer2.startReplaceGroup(-2075484165);
                    $composer2.endReplaceGroup();
                } else {
                    webHost = webHost2;
                    $composer2.startReplaceGroup(-2075484165);
                    $composer2.endReplaceGroup();
                }
            }
            $composer2.startReplaceGroup(1179975836);
            ComposerKt.sourceInformation($composer2, "");
            if (s.getHasApp()) {
                installed = installed2;
            } else if (installed2 != null) {
                $composer2.startReplaceGroup(-2075407564);
                ComposerKt.sourceInformation($composer2, "450@29383L44,449@29172L255");
                String str11 = "打开 " + appName2 + " App 登录";
                if (s.getNeedsKey()) {
                    str3 = "在 App 里登录不会把 API Key 交给 Omega（读不到其他 App 的凭据），要当模型用还需上面的网页方式";
                } else {
                    str3 = "跳到 " + appName2 + " 登录；Omega 读不到 App 里的凭据，只记录「已在 App 登录」";
                }
                String str12 = str3;
                boolean z6 = !s.getNeedsKey();
                $composer2.startReplaceGroup(1179984563);
                ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                installed = installed2;
                invalid$iv3 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s) | $composer2.changed(installed);
                it$iv4 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$119$lambda$118(ctx, s, installed);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                    it$iv4 = value$iv13;
                } else {
                    Object value$iv14 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$119$lambda$118(ctx, s, installed);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv14);
                    it$iv4 = value$iv14;
                }
                $composer2.endReplaceGroup();
                ConnectChoiceSheet$lambda$125$lambda$124$Option(str11, str12, z6, false, (Function0) it$iv4, $composer2, 0, 8);
                $composer2.endReplaceGroup();
            } else {
                installed = installed2;
                $composer2.startReplaceGroup(-2075113064);
                ComposerKt.sourceInformation($composer2, "452@29549L47,452@29473L123");
                String str13 = "去应用商店安装 " + appName2;
                $composer2.startReplaceGroup(1179989878);
                ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                boolean zChangedInstance5 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s);
                if (($dirty2 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv2 = zChangedInstance5 | z3;
                it$iv3 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv15 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$121$lambda$120(ctx, s, onDismiss);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv15);
                    it$iv3 = value$iv15;
                } else {
                    Object value$iv16 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$121$lambda$120(ctx, s, onDismiss);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv16);
                    it$iv3 = value$iv16;
                }
                $composer2.endReplaceGroup();
                ConnectChoiceSheet$lambda$125$lambda$124$Option(str13, "未安装 · 装好后可在 App 里登录（Omega 读不到 App 内凭据）", false, false, (Function0) it$iv3, $composer2, 432, 8);
                $composer2.endReplaceGroup();
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1179993054);
            ComposerKt.sourceInformation($composer2, "456@29786L120,456@29694L212");
            if (s.getNeedsKey()) {
                String str14 = "网页登录 · " + webHost;
                if (s.getHasApp()) {
                    z = true;
                } else {
                    z = true;
                }
                $composer2.startReplaceGroup(1179997535);
                ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                boolean zChangedInstance6 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s);
                if (($dirty2 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = zChangedInstance6 | z2;
                it$iv2 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv17 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$123$lambda$122(ctx, s, onDismiss);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv17);
                    it$iv2 = value$iv17;
                } else {
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$123$lambda$122(ctx, s, onDismiss);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv18);
                    it$iv2 = value$iv18;
                }
                $composer2.endReplaceGroup();
                ConnectChoiceSheet$lambda$125$lambda$124$Option(str14, "在内置浏览器里登录，登录状态加密存进台账", z, false, (Function0) it$iv2, $composer2, 48, 8);
            } else {
                String str15 = "网页登录 · " + webHost;
                if (s.getHasApp()) {
                    z = true;
                } else {
                    z = true;
                }
                $composer2.startReplaceGroup(1179997535);
                ComposerKt.sourceInformation($composer2, "CC(remember):ConnectUi.kt#9igjgp");
                boolean zChangedInstance7 = $composer2.changedInstance(ctx) | $composer2.changedInstance(s);
                if (($dirty2 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = zChangedInstance7 | z2;
                it$iv2 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv19 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$123$lambda$122(ctx, s, onDismiss);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv19);
                    it$iv2 = value$iv19;
                } else {
                    Object value$iv110 = new Function0() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ConnectUiKt.ConnectChoiceSheet$lambda$125$lambda$124$lambda$123$lambda$122(ctx, s, onDismiss);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv110);
                    it$iv2 = value$iv110;
                }
                $composer2.endReplaceGroup();
                ConnectChoiceSheet$lambda$125$lambda$124$Option(str15, "在内置浏览器里登录，登录状态加密存进台账", z, false, (Function0) it$iv2, $composer2, 48, 8);
            }
            $composer2.endReplaceGroup();
            TextKt.m3225Text4IGK_g("取消", PaddingKt.m835padding3ABfNKs(ClickableKt.m300clickableoSLSa3U(PaddingKt.m839paddingqDBjuR0$default($this$ConnectChoiceSheet_u24lambda_u24125_u24lambda_u24125.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 13, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(8)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 131056);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConnectUiKt.ConnectChoiceSheet$lambda$126(s, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ConnectChoiceSheet$lambda$109$lambda$108(final Lifecycle $lifecycle, final Context $ctx, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver obs = new LifecycleEventObserver() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$$ExternalSyntheticLambda28
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ConnectUiKt.ConnectChoiceSheet$lambda$109$lambda$108$lambda$106($ctx, lifecycleOwner, event);
            }
        };
        $lifecycle.addObserver(obs);
        return new DisposableEffectResult() { // from class: com.openminis.app.mibot.vault.ConnectUiKt$ConnectChoiceSheet$lambda$109$lambda$108$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $lifecycle.removeObserver(obs);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ConnectChoiceSheet$lambda$109$lambda$108$lambda$106(Context $ctx, LifecycleOwner lifecycleOwner, Lifecycle.Event e) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(e, "e");
        if (e == Lifecycle.Event.ON_RESUME) {
            VaultConnect.INSTANCE.returnedFromApp($ctx);
        }
    }

    private static final void ConnectChoiceSheet$lambda$125$lambda$124$Option(String title, String sub, boolean primary, boolean enabled, Function0<Unit> function0, Composer $composer, int $changed, int i) {
        long jM9821tileWaAFU9c;
        long jM9817hairlineWaAFU9c;
        Function0<ComposeUiNode> function1;
        long onSurface;
        $composer.startReplaceGroup(449300173);
        ComposerKt.sourceInformation($composer, "C(Option)P(4,3,2)431@27629L831:ConnectUi.kt#dw0oft");
        boolean enabled2 = (i & 8) != 0 ? true : enabled;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(449300173, $changed, -1, "com.openminis.app.mibot.vault.ConnectChoiceSheet.<anonymous>.<anonymous>.Option (ConnectUi.kt:430)");
        }
        Modifier modifierClip = ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
        if (primary) {
            $composer.startReplaceGroup(1922532678);
            ComposerKt.sourceInformation($composer, "432@27802L10");
            jM9821tileWaAFU9c = MibotTokens.INSTANCE.m9820selectedWaAFU9c($composer, 6);
        } else {
            $composer.startReplaceGroup(1922533570);
            ComposerKt.sourceInformation($composer, "432@27830L6");
            jM9821tileWaAFU9c = MibotTokens.INSTANCE.m9821tileWaAFU9c($composer, 6);
        }
        $composer.endReplaceGroup();
        Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jM9821tileWaAFU9c, null, 2, null);
        float fM7946constructorimpl = Dp.m7946constructorimpl(1);
        if (primary) {
            $composer.startReplaceGroup(1922536014);
            ComposerKt.sourceInformation($composer, "433@27897L8");
            long jM9795accentWaAFU9c = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6);
            jM9817hairlineWaAFU9c = Color.m5201copywmQWz5c(jM9795accentWaAFU9c, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9795accentWaAFU9c) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9795accentWaAFU9c) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9795accentWaAFU9c) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9795accentWaAFU9c) : 0.0f);
        } else {
            $composer.startReplaceGroup(1922537158);
            ComposerKt.sourceInformation($composer, "433@27942L10");
            jM9817hairlineWaAFU9c = MibotTokens.INSTANCE.m9817hairlineWaAFU9c($composer, 6);
        }
        $composer.endReplaceGroup();
        Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, jM9817hairlineWaAFU9c, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(modifierM272borderxT4_qwU.then(enabled2 ? ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0) : companion), Dp.m7946constructorimpl(12));
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
        int $changed$iv$iv = (0 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function1 = constructor;
            $composer.createNode(function1);
        } else {
            function1 = constructor;
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
        }
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
        int i2 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        int i3 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 773929145, "C435@28139L151,436@28413L11,436@28311L131:ConnectUi.kt#dw0oft");
        long jM9824getBodyXSAIIZE = MibotType.INSTANCE.m9824getBodyXSAIIZE();
        FontWeight semi = MibotType.INSTANCE.getSemi();
        if (primary) {
            $composer.startReplaceGroup(1964631043);
            ComposerKt.sourceInformation($composer, "435@28240L8");
            onSurface = MibotTokens.INSTANCE.m9795accentWaAFU9c($composer, 6);
        } else {
            $composer.startReplaceGroup(1964632324);
            ComposerKt.sourceInformation($composer, "435@28268L11");
            onSurface = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
        }
        $composer.endReplaceGroup();
        TextKt.m3225Text4IGK_g(title, (Modifier) null, onSurface, jM9824getBodyXSAIIZE, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, ($changed & 14) | 199680, 0, 131026);
        TextKt.m3225Text4IGK_g(sub, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, (($changed >> 3) & 14) | 3072, 6, 130034);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectChoiceSheet$lambda$125$lambda$124$lambda$115$lambda$114(Context $ctx, VaultService $s, Function0 $onDismiss) {
        VaultConnect.INSTANCE.enqueue($ctx, CollectionsKt.listOf(TuplesKt.to($s, null)), VaultConnect.Mode.AUTO);
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectChoiceSheet$lambda$125$lambda$124$lambda$117$lambda$116(Context $ctx, VaultService $s, Function0 $onDismiss) {
        VaultConnect.INSTANCE.enqueue($ctx, CollectionsKt.listOf(TuplesKt.to($s, null)), VaultConnect.Mode.AUTO);
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectChoiceSheet$lambda$125$lambda$124$lambda$119$lambda$118(Context $ctx, VaultService $s, String $installed) {
        VaultConnect.INSTANCE.openApp($ctx, $s, $installed);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectChoiceSheet$lambda$125$lambda$124$lambda$121$lambda$120(Context $ctx, VaultService $s, Function0 $onDismiss) {
        LoginTargets.INSTANCE.openStore($ctx, $s);
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectChoiceSheet$lambda$125$lambda$124$lambda$123$lambda$122(Context $ctx, VaultService $s, Function0 $onDismiss) {
        VaultConnect.INSTANCE.enqueue($ctx, CollectionsKt.listOf(TuplesKt.to($s, null)), VaultConnect.Mode.WEB);
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }
}
