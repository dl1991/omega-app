package com.openminis.app.mibot.providers;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PresetUi.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PresetUiKt {
    public static final ComposableSingletons$PresetUiKt INSTANCE = new ComposableSingletons$PresetUiKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f178lambda1 = ComposableLambdaKt.composableLambdaInstance(213448052, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.providers.ComposableSingletons$PresetUiKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C59@2746L22,59@2735L49:PresetUi.kt#5c0k0n");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(213448052, $changed, -1, "com.openminis.app.mibot.providers.ComposableSingletons$PresetUiKt.lambda-1.<anonymous> (PresetUi.kt:59)");
            }
            MibotUiKt.StatusChip(LangKt.t("非官方", "Unofficial", $composer, 54), ChipKind.WARN, $composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9990getLambda1$app_githubDebug() {
        return f178lambda1;
    }
}
