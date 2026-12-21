package com.openminis.app.i18n;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocaleAwareCase.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"uppercaseForDisplay", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LocaleAwareCaseKt {
    public static final String uppercaseForDisplay(String $this$uppercaseForDisplay, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$uppercaseForDisplay, "<this>");
        $composer.startReplaceGroup(149132123);
        ComposerKt.sourceInformation($composer, "C(uppercaseForDisplay)33@1592L7,34@1617L148,38@1777L44:LocaleAwareCase.kt#ejuu38");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(149132123, $changed, -1, "com.openminis.app.i18n.uppercaseForDisplay (LocaleAwareCase.kt:32)");
        }
        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Configuration configuration = (Configuration) objConsume;
        $composer.startReplaceGroup(-693449595);
        ComposerKt.sourceInformation($composer, "CC(remember):LocaleAwareCase.kt#9igjgp");
        boolean invalid$iv = $composer.changed(configuration);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            LocaleList it = configuration.getLocales();
            if (it.isEmpty()) {
                it = null;
            }
            if (it == null || (obj = it.get(0)) == null) {
                obj = Locale.getDefault();
            }
            Object value$iv = obj;
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Locale locale = (Locale) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-693444579);
        ComposerKt.sourceInformation($composer, "CC(remember):LocaleAwareCase.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(locale) | (((($changed & 14) ^ 6) > 4 && $composer.changed($this$uppercaseForDisplay)) || ($changed & 6) == 4);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Intrinsics.checkNotNull(locale);
            Object value$iv2 = $this$uppercaseForDisplay.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(value$iv2, "toUpperCase(...)");
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        String str = (String) it$iv2;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str;
    }
}
