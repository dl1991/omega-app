package com.openminis.app.ui.browser;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserWebView.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"BrowserWebView", "", "webView", "Landroid/webkit/WebView;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroid/webkit/WebView;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BrowserWebViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserWebView$lambda$7(WebView webView, Modifier modifier, int i, int i2, Composer composer, int i3) {
        BrowserWebView(webView, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void BrowserWebView(final WebView webView, final Modifier modifier, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Composer $composer2 = $composer.startRestartGroup(-1201268694);
        ComposerKt.sourceInformation($composer2, "C(BrowserWebView)P(1)36@1491L35,66@2894L210,37@1545L1327,35@1460L1680:BrowserWebView.kt#3hn1to");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(webView) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1201268694, $dirty2, -1, "com.openminis.app.ui.browser.BrowserWebView (BrowserWebView.kt:34)");
            }
            $composer2.startReplaceGroup(614973662);
            ComposerKt.sourceInformation($composer2, "CC(remember):BrowserWebView.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.browser.BrowserWebViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserWebViewKt.BrowserWebView$lambda$1$lambda$0((Context) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function1 function1 = (Function1) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(615018733);
            ComposerKt.sourceInformation($composer2, "CC(remember):BrowserWebView.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserWebViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserWebViewKt.BrowserWebView$lambda$3$lambda$2((FrameLayout) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            Function1 function2 = (Function1) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(614976682);
            ComposerKt.sourceInformation($composer2, "CC(remember):BrowserWebView.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(webView);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.browser.BrowserWebViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserWebViewKt.BrowserWebView$lambda$6$lambda$5(webView, (FrameLayout) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function1, modifier, null, function2, (Function1) it$iv3, $composer2, ($dirty2 & 112) | 3078, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.browser.BrowserWebViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserWebViewKt.BrowserWebView$lambda$7(webView, modifier, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrameLayout BrowserWebView$lambda$1$lambda$0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserWebView$lambda$6$lambda$5(WebView $webView, FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        View mounted = container.getChildAt(0);
        if (mounted != $webView) {
            container.removeAllViews();
            ViewParent parent = $webView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView($webView);
            }
            $webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.openminis.app.ui.browser.BrowserWebViewKt$$ExternalSyntheticLambda4
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return BrowserWebViewKt.BrowserWebView$lambda$6$lambda$5$lambda$4(view, motionEvent);
                }
            });
            container.addView($webView, new FrameLayout.LayoutParams(-1, -1));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final boolean BrowserWebView$lambda$6$lambda$5$lambda$4(View v, MotionEvent event) {
        switch (event.getActionMasked()) {
            case 0:
            case 2:
            case 5:
                ViewParent parent = v.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return false;
            case 1:
            case 3:
                ViewParent parent2 = v.getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
                return false;
            case 4:
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BrowserWebView$lambda$3$lambda$2(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        container.removeAllViews();
        return Unit.INSTANCE;
    }
}
