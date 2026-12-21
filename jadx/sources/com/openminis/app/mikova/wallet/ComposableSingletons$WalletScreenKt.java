package com.openminis.app.mikova.wallet;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotUiKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalletScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WalletScreenKt {
    public static final ComposableSingletons$WalletScreenKt INSTANCE = new ComposableSingletons$WalletScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f186lambda1 = ComposableLambdaKt.composableLambdaInstance(-469232991, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wallet.ComposableSingletons$WalletScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C90@4011L30,90@4000L57:WalletScreen.kt#ix59k6");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-469232991, $changed, -1, "com.openminis.app.mikova.wallet.ComposableSingletons$WalletScreenKt.lambda-1.<anonymous> (WalletScreen.kt:90)");
            }
            MibotUiKt.StatusChip(LangKt.t("待支付通道", "Awaiting channel", $composer, 54), ChipKind.WARN, $composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f187lambda2 = ComposableLambdaKt.composableLambdaInstance(2137482147, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wallet.ComposableSingletons$WalletScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
            ComposerKt.sourceInformation($composer, "C86@3734L33,87@3796L83,85@3700L374:WalletScreen.kt#ix59k6");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2137482147, $changed, -1, "com.openminis.app.mikova.wallet.ComposableSingletons$WalletScreenKt.lambda-2.<anonymous> (WalletScreen.kt:85)");
                }
                MibotUiKt.m9841MibotRow8r3B23s(LangKt.t("充值 / 提现", "Top up / withdraw", $composer, 54), LangKt.t("支付通道未接入 · 待支付通道（暂不可用）", "No pay channel wired yet · awaiting a payment channel", $composer, 54), LineIcons.INSTANCE.getPlus().getOutline(), MibotTokens.INSTANCE.m9812getSlate0d7_KjU(), null, false, ComposableSingletons$WalletScreenKt.INSTANCE.m10101getLambda1$app_githubDebug(), false, $composer, 1575936, 176);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10101getLambda1$app_githubDebug() {
        return f186lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m10102getLambda2$app_githubDebug() {
        return f187lambda2;
    }
}
