package com.openminis.app.mibot.settings;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MibotSettingsScreen.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$MibotSettingsScreenKt {
    public static final ComposableSingletons$MibotSettingsScreenKt INSTANCE = new ComposableSingletons$MibotSettingsScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f180lambda1 = ComposableLambdaKt.composableLambdaInstance(1405730420, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.ComposableSingletons$MibotSettingsScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C125@5981L19,125@5966L35:MibotSettingsScreen.kt#3ndvb8");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1405730420, $changed, -1, "com.openminis.app.mibot.settings.ComposableSingletons$MibotSettingsScreenKt.lambda-1.<anonymous> (MibotSettingsScreen.kt:125)");
            }
            MibotUiKt.MibotPageTitle(LangKt.t("设置", "Settings", $composer, 54), null, $composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f181lambda2 = ComposableLambdaKt.composableLambdaInstance(-318648939, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.ComposableSingletons$MibotSettingsScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation($composer, "C232@14257L26:MibotSettingsScreen.kt#3ndvb8");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-318648939, $changed, -1, "com.openminis.app.mibot.settings.ComposableSingletons$MibotSettingsScreenKt.lambda-2.<anonymous> (MibotSettingsScreen.kt:232)");
            }
            BoxKt.Box(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m10008getLambda1$app_githubDebug() {
        return f180lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m10009getLambda2$app_githubDebug() {
        return f181lambda2;
    }
}
