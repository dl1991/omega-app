package com.openminis.app.ui.markdown;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.compose.runtime.MutableState;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KaTeXView.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"com/openminis/app/ui/markdown/KaTeXViewKt$KaTeXRenderView$2$1$1$1", "", "onRendered", "", "width", "", "height", "error", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KaTeXViewKt$KaTeXRenderView$2$1$1$1 {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ String $latex;
    final /* synthetic */ MutableState<String> $renderError$delegate;
    final /* synthetic */ MutableState<Bitmap> $renderedBitmap$delegate;
    final /* synthetic */ MutableState<Integer> $renderedCssHeight$delegate;
    final /* synthetic */ MutableState<Integer> $renderedCssWidth$delegate;
    final /* synthetic */ WebView $this_apply;

    KaTeXViewKt$KaTeXRenderView$2$1$1$1(String $latex, Context $ctx, WebView $receiver, MutableState<String> mutableState, String $cacheKey, MutableState<Integer> mutableState2, MutableState<Integer> mutableState3, MutableState<Bitmap> mutableState4) {
        this.$latex = $latex;
        this.$ctx = $ctx;
        this.$this_apply = $receiver;
        this.$renderError$delegate = mutableState;
        this.$cacheKey = $cacheKey;
        this.$renderedCssWidth$delegate = mutableState2;
        this.$renderedCssHeight$delegate = mutableState3;
        this.$renderedBitmap$delegate = mutableState4;
    }

    @JavascriptInterface
    public final void onRendered(final int width, final int height, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.length() > 0) {
            AppLogger.INSTANCE.warning("KaTeXView", "KaTeX render failed: " + error + " · latex=" + StringsKt.take(this.$latex, 80));
            this.$renderError$delegate.setValue(error);
            return;
        }
        if (width <= 0 || height <= 0) {
            AppLogger.INSTANCE.warning("KaTeXView", "KaTeX render produced zero dimensions · latex=" + StringsKt.take(this.$latex, 80));
            this.$renderError$delegate.setValue("zero dimensions");
            return;
        }
        float scale = this.$ctx.getResources().getDisplayMetrics().density;
        final int bitmapW = (int) (width * scale);
        final int bitmapH = (int) (height * scale);
        WebView webView = this.$this_apply;
        final WebView webView2 = this.$this_apply;
        final String str = this.$cacheKey;
        final MutableState<Integer> mutableState = this.$renderedCssWidth$delegate;
        final MutableState<Integer> mutableState2 = this.$renderedCssHeight$delegate;
        final MutableState<Bitmap> mutableState3 = this.$renderedBitmap$delegate;
        webView.post(new Runnable() { // from class: com.openminis.app.ui.markdown.KaTeXViewKt$KaTeXRenderView$2$1$1$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                KaTeXViewKt$KaTeXRenderView$2$1$1$1.onRendered$lambda$1(webView2, bitmapW, bitmapH, str, width, height, mutableState, mutableState2, mutableState3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRendered$lambda$1(final WebView $this_apply, final int $bitmapW, final int $bitmapH, final String $cacheKey, final int $width, final int $height, final MutableState $renderedCssWidth$delegate, final MutableState $renderedCssHeight$delegate, final MutableState $renderedBitmap$delegate) {
        $this_apply.setLayoutParams(new ViewGroup.LayoutParams($bitmapW, $bitmapH));
        $this_apply.requestLayout();
        $this_apply.postDelayed(new Runnable() { // from class: com.openminis.app.ui.markdown.KaTeXViewKt$KaTeXRenderView$2$1$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                KaTeXViewKt$KaTeXRenderView$2$1$1$1.onRendered$lambda$1$lambda$0($this_apply, $bitmapW, $bitmapH, $cacheKey, $width, $height, $renderedCssWidth$delegate, $renderedCssHeight$delegate, $renderedBitmap$delegate);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRendered$lambda$1$lambda$0(WebView $this_apply, int $bitmapW, int $bitmapH, String $cacheKey, int $width, int $height, MutableState $renderedCssWidth$delegate, MutableState $renderedCssHeight$delegate, MutableState $renderedBitmap$delegate) {
        float pixelScale;
        if (Intrinsics.areEqual($this_apply.getTag(), "katex-webview-released")) {
            return;
        }
        float edgeScale = Math.min(1.0f, Math.min(2048.0f / $bitmapW, 2048.0f / $bitmapH));
        if (((long) $bitmapW) * ((long) $bitmapH) > 4000000) {
            pixelScale = (float) Math.sqrt(4000000.0d / (((double) $bitmapW) * ((double) $bitmapH)));
        } else {
            pixelScale = 1.0f;
        }
        float capScale = Math.min(edgeScale, pixelScale);
        int capW = RangesKt.coerceAtLeast((int) ($bitmapW * capScale), 1);
        int capH = RangesKt.coerceAtLeast((int) ($bitmapH * capScale), 1);
        if (capScale < 1.0f) {
            AppLogger.INSTANCE.info("KaTeXView", "bitmap clamped " + $bitmapW + "x" + $bitmapH + " -> " + capW + "x" + capH + " (scale=" + capScale + ")");
        }
        Bitmap bitmap = Bitmap.createBitmap(capW, capH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmap);
        if (capScale < 1.0f) {
            canvas.scale(capScale, capScale);
        }
        $this_apply.draw(canvas);
        KaTeXRendererCache.INSTANCE.getCache().put($cacheKey, new KaTeXRendererCache.CacheEntry(bitmap, capW, capH, $width, $height));
        KaTeXViewKt.KaTeXRenderView$lambda$10($renderedCssWidth$delegate, $width);
        KaTeXViewKt.KaTeXRenderView$lambda$13($renderedCssHeight$delegate, $height);
        $renderedBitmap$delegate.setValue(bitmap);
    }
}
