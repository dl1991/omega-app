package com.openminis.app.mibot.v7;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.omegabot.ui.OmegaNavKt;
import com.omegabot.ui.OmegaScreensKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DestinyV7Screens.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"DestinyV7NotWired", "", "which", "", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DestinyV7ScreensKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinyV7NotWired$lambda$4(String str, Function0 function0, int i, int i2, Composer composer, int i3) {
        DestinyV7NotWired(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void DestinyV7NotWired(final String which, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        final String name;
        Intrinsics.checkNotNullParameter(which, "which");
        Composer $composer2 = $composer.startRestartGroup(1102526000);
        ComposerKt.sourceInformation($composer2, "C(DestinyV7NotWired)P(1)15@532L2,22@676L94,22@652L118:DestinyV7Screens.kt#mp5zyy");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(which) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                $composer2.startReplaceGroup(-596009011);
                ComposerKt.sourceInformation($composer2, "CC(remember):DestinyV7Screens.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.v7.DestinyV7ScreensKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function0 = (Function0) it$iv;
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1102526000, $dirty2, -1, "com.openminis.app.mibot.v7.DestinyV7NotWired (DestinyV7Screens.kt:16)");
            }
            if (Intrinsics.areEqual(which, "wechat")) {
                name = "微信";
            } else {
                name = Intrinsics.areEqual(which, "wallet") ? "钱包" : which;
            }
            $composer2.startReplaceGroup(-596004311);
            ComposerKt.sourceInformation($composer2, "CC(remember):DestinyV7Screens.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(name);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.mibot.v7.DestinyV7ScreensKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinyV7ScreensKt.DestinyV7NotWired$lambda$3$lambda$2(name, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            OmegaScreensKt.OmegaPage(name, function0, null, (Function1) it$iv2, $composer2, $dirty2 & 112, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.v7.DestinyV7ScreensKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DestinyV7ScreensKt.DestinyV7NotWired$lambda$4(which, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinyV7NotWired$lambda$3$lambda$2(final String $name, LazyListScope OmegaPage) {
        Intrinsics.checkNotNullParameter(OmegaPage, "$this$OmegaPage");
        LazyListScope.item$default(OmegaPage, null, null, ComposableLambdaKt.composableLambdaInstance(-905319171, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.v7.DestinyV7ScreensKt$DestinyV7NotWired$2$1$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation($composer, "C23@693L69:DestinyV7Screens.kt#mp5zyy");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-905319171, $changed, -1, "com.openminis.app.mibot.v7.DestinyV7NotWired.<anonymous>.<anonymous>.<anonymous> (DestinyV7Screens.kt:23)");
                }
                OmegaNavKt.OmegaEmptyState($name + " 还没有接入", "这个功能目前没有可用的后端，所以这里不显示任何账号或数据。", null, null, null, null, null, $composer, 432, 120);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 3, null);
        return Unit.INSTANCE;
    }
}
