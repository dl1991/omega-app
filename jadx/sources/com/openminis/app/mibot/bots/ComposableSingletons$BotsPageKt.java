package com.openminis.app.mibot.bots;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BotsPage.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BotsPageKt {
    public static final ComposableSingletons$BotsPageKt INSTANCE = new ComposableSingletons$BotsPageKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f144lambda1 = ComposableLambdaKt.composableLambdaInstance(1240640744, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.bots.ComposableSingletons$BotsPageKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C120@5445L80,120@5422L104:BotsPage.kt#7b8u1x");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1240640744, $changed, -1, "com.openminis.app.mibot.bots.ComposableSingletons$BotsPageKt.lambda-1.<anonymous> (BotsPage.kt:120)");
            }
            MibotUiKt.MibotPageTitle("Bots", LangKt.t("保存的 AI 角色，主 AI 可以把任务交给它们", "Saved AI profiles the main AI can hand tasks to", $composer, 54), $composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9708getLambda1$app_githubDebug() {
        return f144lambda1;
    }
}
