package com.openminis.app.mibot.design;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Lang.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0004\u001a\u001e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¨\u0006\b"}, d2 = {"t", "", "zh", "en", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "tc", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LangKt {
    public static final String t(String zh, String en, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(zh, "zh");
        Intrinsics.checkNotNullParameter(en, "en");
        ComposerKt.sourceInformationMarkerStart($composer, 1225663408, "C(t)P(1)15@564L7:Lang.kt#42qne1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1225663408, $changed, -1, "com.openminis.app.mibot.design.t (Lang.kt:14)");
        }
        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd($composer);
        LocaleList locales = ((Configuration) objConsume).getLocales();
        Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
        String lang = locales.isEmpty() ? "en" : locales.get(0).getLanguage();
        String str = Intrinsics.areEqual(lang, "zh") ? zh : en;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return str;
    }

    public static final String tc(Context context, String zh, String en) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(zh, "zh");
        Intrinsics.checkNotNullParameter(en, "en");
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
        String lang = locales.isEmpty() ? "en" : locales.get(0).getLanguage();
        return Intrinsics.areEqual(lang, "zh") ? zh : en;
    }
}
