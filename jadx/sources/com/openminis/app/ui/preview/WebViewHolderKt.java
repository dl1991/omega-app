package com.openminis.app.ui.preview;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebViewHolder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"rememberWebViewHolder", "Lcom/openminis/app/ui/preview/WebViewHolder;", ImagesContract.URL, "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/preview/WebViewHolder;", "app_githubDebug", "holder"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebViewHolderKt {
    public static final WebViewHolder rememberWebViewHolder(String url, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(url, "url");
        $composer.startReplaceGroup(1913194909);
        ComposerKt.sourceInformation($composer, "C(rememberWebViewHolder)476@22911L7,477@22962L117:WebViewHolder.kt#b8y0yk");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1913194909, $changed, -1, "com.openminis.app.ui.preview.rememberWebViewHolder (WebViewHolder.kt:475)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(1461136643);
        ComposerKt.sourceInformation($composer, "CC(remember):WebViewHolder.kt#9igjgp");
        boolean invalid$iv = ((($changed & 14) ^ 6) > 4 && $composer.changed(url)) || ($changed & 6) == 4;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new WebViewHolder(applicationContext, url), null, 2, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        MutableState holder$delegate = (MutableState) it$iv;
        $composer.endReplaceGroup();
        if (rememberWebViewHolder$lambda$1(holder$delegate).isDead()) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            holder$delegate.setValue(new WebViewHolder(applicationContext2, url));
        }
        WebViewHolder webViewHolderRememberWebViewHolder$lambda$1 = rememberWebViewHolder$lambda$1(holder$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return webViewHolderRememberWebViewHolder$lambda$1;
    }

    private static final WebViewHolder rememberWebViewHolder$lambda$1(MutableState<WebViewHolder> mutableState) {
        MutableState<WebViewHolder> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }
}
