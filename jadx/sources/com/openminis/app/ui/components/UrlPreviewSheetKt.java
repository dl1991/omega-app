package com.openminis.app.ui.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.ui.preview.WebPreviewBottomSheetKt;
import com.openminis.app.ui.preview.WebViewHolder;
import com.openminis.app.ui.preview.WebViewHolderKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UrlPreviewSheet.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"UrlPreviewSheet", "", ImagesContract.URL, "", "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UrlPreviewSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UrlPreviewSheet$lambda$2(String str, Function0 function0, int i, Composer composer, int i2) {
        UrlPreviewSheet(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void UrlPreviewSheet(final String url, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1728818211);
        ComposerKt.sourceInformation($composer2, "C(UrlPreviewSheet)P(1)22@748L26,25@847L64,23@779L139:UrlPreviewSheet.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(url) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1728818211, $dirty2, -1, "com.openminis.app.ui.components.UrlPreviewSheet (UrlPreviewSheet.kt:21)");
            }
            final WebViewHolder holder = WebViewHolderKt.rememberWebViewHolder(url, $composer2, $dirty2 & 14);
            $composer2.startReplaceGroup(-1575120942);
            ComposerKt.sourceInformation($composer2, "CC(remember):UrlPreviewSheet.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(holder) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.components.UrlPreviewSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UrlPreviewSheetKt.UrlPreviewSheet$lambda$1$lambda$0(holder, onDismiss);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            WebPreviewBottomSheetKt.WebPreviewBottomSheet(holder, (Function0) it$iv, null, null, null, $composer2, 0, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.UrlPreviewSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UrlPreviewSheetKt.UrlPreviewSheet$lambda$2(url, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UrlPreviewSheet$lambda$1$lambda$0(WebViewHolder $holder, Function0 $onDismiss) {
        $holder.destroy();
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }
}
