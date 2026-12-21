package com.openminis.app.ui.navigation;

import android.content.Context;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.omegabot.ui.OmegaNavKt;
import com.omegabot.ui.OmegaSetupScreensKt;
import com.openminis.app.mibot.gateway.GatewayRoutes;
import com.openminis.app.mibot.mail.MailRoutes;
import com.openminis.app.mibot.settings.MibotSettingsActions;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.glass.ForkBugReport;
import com.openminis.app.ui.glass.GlassNavigationKt;
import com.openminis.app.ui.settings.SettingsScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$27 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$27(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C719@41350L14,720@41407L7:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1140660227, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:719)");
        }
        boolean glassOn = GlassNavigationKt.glassEnabled($composer, 0);
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final Context glassContext = (Context) objConsume;
        final NavHostController navHostController = this.$navController;
        if (glassOn) {
            $composer.startReplaceGroup(-72859584);
            ComposerKt.sourceInformation($composer, "723@41507L42,746@43227L53,755@43855L63,757@44011L71,759@44206L137,760@44378L140,726@41744L101,727@41879L67,728@41979L66,729@42077L38,725@41694L2958");
            $composer.startReplaceGroup(-833635838);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(navHostController);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$2$lambda$1(navHostController, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function1 go = (Function1) it$iv;
            $composer.endReplaceGroup();
            Function0 function0 = (Function0) go.invoke("mibot_vault");
            Function0 function1 = (Function0) go.invoke(Routes.PROVIDER_LIST);
            Function0 function2 = (Function0) go.invoke(GatewayRoutes.GATEWAY);
            Function0 function3 = (Function0) go.invoke(Routes.MODEL_GROUPS);
            Function0 function4 = (Function0) go.invoke("glass_backdrop");
            Function0 function5 = (Function0) go.invoke(Routes.APPEARANCE);
            Function0 function6 = (Function0) go.invoke("glass_bots");
            Function0 function7 = (Function0) go.invoke(Routes.SOUL);
            Function0 function8 = (Function0) go.invoke(Routes.SKILLS);
            Function0 function9 = (Function0) go.invoke(Routes.MEMORY);
            Function0 function10 = (Function0) go.invoke(Routes.MCP);
            Function0 function11 = (Function0) go.invoke(Routes.AGENT_TOOLS);
            Function0 function12 = (Function0) go.invoke(Routes.SCHEDULED_TASKS);
            Function0 function13 = (Function0) go.invoke("mibot_sandbox");
            Function0 function14 = (Function0) go.invoke(Routes.terminal$default(Routes.INSTANCE, null, null, 3, null));
            $composer.startReplaceGroup(-833580787);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(glassContext) | $composer.changedInstance(navHostController);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$4$lambda$3(glassContext, navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            Function0 function15 = (Function0) it$iv2;
            $composer.endReplaceGroup();
            Function0 function16 = (Function0) go.invoke(Routes.NETWORK);
            Function0 function17 = (Function0) go.invoke(Routes.NETWORK_TAILSCALE);
            Function0 function18 = (Function0) go.invoke(Routes.NETWORK_PROXIES);
            Function0 function19 = (Function0) go.invoke(Routes.PERMISSIONS);
            Function0 function20 = (Function0) go.invoke(Routes.BACKGROUND);
            Function0 function21 = (Function0) go.invoke("backup");
            Function0 function22 = (Function0) go.invoke("mibot_diagnostics");
            $composer.startReplaceGroup(-833560681);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(glassContext);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$6$lambda$5(glassContext);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function0 function23 = (Function0) it$iv3;
            $composer.endReplaceGroup();
            Function0 function24 = (Function0) go.invoke(Routes.ABOUT);
            $composer.startReplaceGroup(-833555681);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv4 = $composer.changedInstance(navHostController);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda23
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$8$lambda$7(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            Function0 function25 = (Function0) it$iv4;
            $composer.endReplaceGroup();
            Function0 function26 = (Function0) go.invoke("mibot_plugins");
            $composer.startReplaceGroup(-833549375);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv5 = $composer.changedInstance(navHostController);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda24
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$10$lambda$9(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            Function0 function27 = (Function0) it$iv5;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833543868);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv6 = $composer.changedInstance(navHostController);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda25
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$12$lambda$11(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer.endReplaceGroup();
            MibotSettingsActions mibotSettingsActions = new MibotSettingsActions(function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24, function25, function26, function27, (Function0) it$iv6, (Function0) go.invoke("mibot_capabilities"), (Function1) null, 1073741824, (DefaultConstructorMarker) null);
            $composer.startReplaceGroup(-833628195);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv7 = $composer.changedInstance(navHostController);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda26
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$14$lambda$13(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            Function0 function28 = (Function0) it$iv7;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833623909);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv8 = $composer.changedInstance(navHostController);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda27
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$16$lambda$15(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            Function0 function29 = (Function0) it$iv8;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833620710);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv9 = $composer.changedInstance(navHostController);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda28
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$18$lambda$17(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            Function0 function30 = (Function0) it$iv9;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833617602);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv10 = $composer.changedInstance(navHostController);
            Object it$iv10 = $composer.rememberedValue();
            if (invalid$iv10 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda29
                    public final Object invoke(Object obj) {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$20$lambda$19(navHostController, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            $composer.endReplaceGroup();
            OmegaSetupScreensKt.OmegaSettingsScreen(mibotSettingsActions, function28, function29, function30, (Function1) it$iv10, $composer, 0, 0);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(-69683603);
            ComposerKt.sourceInformation($composer, "769@44977L36,770@45050L52,771@45141L51,772@45226L46,773@45306L45,774@45386L47,775@45468L46,776@45551L56,777@45642L54,778@45736L52,779@45822L45,780@45903L49,781@45986L45,782@46065L45,783@46148L50,784@46229L42,785@46303L43,786@46385L50,787@46468L50,788@46556L49,790@46724L43,792@46886L54,793@46981L53,789@46643L49,791@46800L44,767@44771L79,768@44887L63,765@44684L2365");
            boolean z = !glassOn;
            $composer.startReplaceGroup(-833524804);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv11 = $composer.changedInstance(navHostController);
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv11 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$22$lambda$21(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            Function0 function31 = (Function0) it$iv11;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833522452);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv12 = $composer.changedInstance(navHostController);
            Object it$iv12 = $composer.rememberedValue();
            if (invalid$iv12 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda22
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$24$lambda$23(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv12);
                it$iv12 = value$iv12;
            }
            Function0 function32 = (Function0) it$iv12;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833519541);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv13 = $composer.changedInstance(navHostController);
            Object it$iv13 = $composer.rememberedValue();
            if (invalid$iv13 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda31
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$26$lambda$25(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv13);
                it$iv13 = value$iv13;
            }
            Function0 function33 = (Function0) it$iv13;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833516826);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv14 = $composer.changedInstance(navHostController);
            Object it$iv14 = $composer.rememberedValue();
            if (invalid$iv14 || it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda32
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$28$lambda$27(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv14);
                it$iv14 = value$iv14;
            }
            Function0 function34 = (Function0) it$iv14;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833514267);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv15 = $composer.changedInstance(navHostController);
            Object it$iv15 = $composer.rememberedValue();
            if (invalid$iv15 || it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda33
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$30$lambda$29(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv15);
                it$iv15 = value$iv15;
            }
            Function0 function35 = (Function0) it$iv15;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833511705);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv16 = $composer.changedInstance(navHostController);
            Object it$iv16 = $composer.rememberedValue();
            if (invalid$iv16 || it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda34
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$32$lambda$31(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv16);
                it$iv16 = value$iv16;
            }
            Function0 function36 = (Function0) it$iv16;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833509082);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv17 = $composer.changedInstance(navHostController);
            Object it$iv17 = $composer.rememberedValue();
            if (invalid$iv17 || it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda35
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$34$lambda$33(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv17);
                it$iv17 = value$iv17;
            }
            Function0 function37 = (Function0) it$iv17;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833506416);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv18 = $composer.changedInstance(navHostController);
            Object it$iv18 = $composer.rememberedValue();
            if (invalid$iv18 || it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda36
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$36$lambda$35(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv18);
                it$iv18 = value$iv18;
            }
            Function0 function38 = (Function0) it$iv18;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833503506);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv19 = $composer.changedInstance(navHostController);
            Object it$iv19 = $composer.rememberedValue();
            if (invalid$iv19 || it$iv19 == Composer.Companion.getEmpty()) {
                Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda37
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$38$lambda$37(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv19);
                it$iv19 = value$iv19;
            }
            Function0 function39 = (Function0) it$iv19;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833500500);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv20 = $composer.changedInstance(navHostController);
            Object it$iv20 = $composer.rememberedValue();
            if (invalid$iv20 || it$iv20 == Composer.Companion.getEmpty()) {
                Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$40$lambda$39(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv20);
                it$iv20 = value$iv20;
            }
            Function0 function40 = (Function0) it$iv20;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833497755);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv21 = $composer.changedInstance(navHostController);
            Object value$iv21 = $composer.rememberedValue();
            if (invalid$iv21 || value$iv21 == Composer.Companion.getEmpty()) {
                value$iv21 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$42$lambda$41(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv21);
            }
            Function0 function41 = (Function0) value$iv21;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833495159);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv22 = $composer.changedInstance(navHostController);
            Object value$iv22 = $composer.rememberedValue();
            if (invalid$iv22 || value$iv22 == Composer.Companion.getEmpty()) {
                value$iv22 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$44$lambda$43(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv22);
            }
            Function0 function42 = (Function0) value$iv22;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833492507);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv23 = $composer.changedInstance(navHostController);
            Object value$iv23 = $composer.rememberedValue();
            if (invalid$iv23 || value$iv23 == Composer.Companion.getEmpty()) {
                value$iv23 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$46$lambda$45(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv23);
            }
            Function0 function43 = (Function0) value$iv23;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833489979);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv24 = $composer.changedInstance(navHostController);
            Object value$iv24 = $composer.rememberedValue();
            if (invalid$iv24 || value$iv24 == Composer.Companion.getEmpty()) {
                value$iv24 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$48$lambda$47(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv24);
            }
            Function0 function44 = (Function0) value$iv24;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833487318);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv25 = $composer.changedInstance(navHostController);
            Object it$iv21 = $composer.rememberedValue();
            if (invalid$iv25 || it$iv21 == Composer.Companion.getEmpty()) {
                Object value$iv25 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$50$lambda$49(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv25);
                it$iv21 = value$iv25;
            }
            Function0 function45 = (Function0) it$iv21;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833484734);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv26 = $composer.changedInstance(navHostController);
            Object it$iv22 = $composer.rememberedValue();
            if (invalid$iv26 || it$iv22 == Composer.Companion.getEmpty()) {
                Object value$iv26 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$52$lambda$51(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv26);
                it$iv22 = value$iv26;
            }
            Function0 function46 = (Function0) it$iv22;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833482365);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv27 = $composer.changedInstance(navHostController);
            Object it$iv23 = $composer.rememberedValue();
            if (invalid$iv27 || it$iv23 == Composer.Companion.getEmpty()) {
                Object value$iv27 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$54$lambda$53(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv27);
                it$iv23 = value$iv27;
            }
            Function0 function47 = (Function0) it$iv23;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833479734);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv28 = $composer.changedInstance(navHostController);
            Object it$iv24 = $composer.rememberedValue();
            if (invalid$iv28 || it$iv24 == Composer.Companion.getEmpty()) {
                Object value$iv28 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda10
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$56$lambda$55(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv28);
                it$iv24 = value$iv28;
            }
            Function0 function48 = (Function0) it$iv24;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833477078);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv29 = $composer.changedInstance(navHostController);
            Object it$iv25 = $composer.rememberedValue();
            if (invalid$iv29 || it$iv25 == Composer.Companion.getEmpty()) {
                Object value$iv29 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$58$lambda$57(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv29);
                it$iv25 = value$iv29;
            }
            Function0 function49 = (Function0) it$iv25;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833474263);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv30 = $composer.changedInstance(navHostController);
            Object it$iv26 = $composer.rememberedValue();
            if (invalid$iv30 || it$iv26 == Composer.Companion.getEmpty()) {
                Object value$iv30 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$60$lambda$59(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv30);
                it$iv26 = value$iv30;
            }
            Function0 function50 = (Function0) it$iv26;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833468893);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv31 = $composer.changedInstance(navHostController);
            Object it$iv27 = $composer.rememberedValue();
            if (invalid$iv31 || it$iv27 == Composer.Companion.getEmpty()) {
                Object value$iv31 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$62$lambda$61(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv31);
                it$iv27 = value$iv31;
            }
            Function0 function51 = (Function0) it$iv27;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833463698);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv32 = $composer.changedInstance(navHostController);
            Object it$iv28 = $composer.rememberedValue();
            if (invalid$iv32 || it$iv28 == Composer.Companion.getEmpty()) {
                Object value$iv32 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$64$lambda$63(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv32);
                it$iv28 = value$iv32;
            }
            Function0 function52 = (Function0) it$iv28;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833460659);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv33 = $composer.changedInstance(navHostController);
            Object it$iv29 = $composer.rememberedValue();
            if (invalid$iv33 || it$iv29 == Composer.Companion.getEmpty()) {
                Object value$iv33 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda17
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$66$lambda$65(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv33);
                it$iv29 = value$iv33;
            }
            Function0 function53 = (Function0) it$iv29;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833471479);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv34 = $composer.changedInstance(navHostController);
            Object it$iv30 = $composer.rememberedValue();
            if (invalid$iv34 || it$iv30 == Composer.Companion.getEmpty()) {
                Object value$iv34 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda18
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$68$lambda$67(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv34);
                it$iv30 = value$iv34;
            }
            Function0 function54 = (Function0) it$iv30;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833466460);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv35 = $composer.changedInstance(navHostController);
            Object it$iv31 = $composer.rememberedValue();
            if (invalid$iv35 || it$iv31 == Composer.Companion.getEmpty()) {
                Object value$iv35 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda19
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$70$lambda$69(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv35);
                it$iv31 = value$iv35;
            }
            Function0 function55 = (Function0) it$iv31;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833531353);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv36 = $composer.changedInstance(navHostController);
            Object it$iv32 = $composer.rememberedValue();
            if (invalid$iv36 || it$iv32 == Composer.Companion.getEmpty()) {
                Object value$iv36 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda20
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$72$lambda$71(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv36);
                it$iv32 = value$iv36;
            }
            Function0 function56 = (Function0) it$iv32;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-833527657);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv37 = $composer.changedInstance(glassContext);
            Object it$iv33 = $composer.rememberedValue();
            if (invalid$iv37 || it$iv33 == Composer.Companion.getEmpty()) {
                Object value$iv37 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$74$lambda$73(glassContext);
                    }
                };
                $composer.updateRememberedValue(value$iv37);
                it$iv33 = value$iv37;
            }
            $composer.endReplaceGroup();
            SettingsScreenKt.SettingsScreen(function31, function32, function33, function34, function35, function36, function37, function38, function39, function40, function41, function42, function43, function44, function45, function46, function47, function48, function49, function50, function51, function52, function53, function54, function55, z, function56, (Function0) it$iv33, $composer, 0, 0, 0, 0);
            $composer.endReplaceGroup();
        }
        Unit unit = Unit.INSTANCE;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0 invoke$lambda$75$lambda$2$lambda$1(final NavHostController $navController, final String r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$27$$ExternalSyntheticLambda30
            public final Object invoke() {
                return AppNavigationKt$AppNavigation$4$1$1$5$1$27.invoke$lambda$75$lambda$2$lambda$1$lambda$0($navController, r);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$2$lambda$1$lambda$0(NavHostController $navController, String $r) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, $r, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$14$lambda$13(NavHostController $navController) {
        if (!$navController.popBackStack()) {
            OmegaNavKt.navigateToOmegaTab($navController, 3);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$16$lambda$15(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "omega_control", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$18$lambda$17(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "omega_magpie", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$20$lambda$19(NavHostController $navController, String r) {
        Intrinsics.checkNotNullParameter(r, "r");
        SafeNavigateKt.safeNavigate$default((NavController) $navController, r, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$4$lambda$3(Context $glassContext, NavHostController $navController) {
        AppNavigationKt.mibotOpenRootfsFiles($glassContext, $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$6$lambda$5(Context $glassContext) {
        ForkBugReport.INSTANCE.open($glassContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$8$lambda$7(NavHostController $navController) {
        OmegaNavKt.navigateToOmegaTab($navController, 2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$10$lambda$9(NavHostController $navController) {
        MailRoutes.INSTANCE.setPendingTab("全部");
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "mibot_mail", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$12$lambda$11(NavHostController $navController) {
        MailRoutes.INSTANCE.setPendingTab("AI 邮箱");
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "mibot_mail", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$72$lambda$71(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "glass_backdrop", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$74$lambda$73(Context $glassContext) {
        ForkBugReport.INSTANCE.open($glassContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$22$lambda$21(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$24$lambda$23(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.PROVIDER_LIST, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$26$lambda$25(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.MODEL_GROUPS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$28$lambda$27(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.STORAGE, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$30$lambda$29(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "backup", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$32$lambda$31(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.ENV_VARS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$34$lambda$33(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.NETWORK, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$36$lambda$35(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.NETWORK_TAILSCALE, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$38$lambda$37(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.NETWORK_PROXIES, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$40$lambda$39(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.CONTAINER_DNS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$42$lambda$41(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.SKILLS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$44$lambda$43(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.terminal$default(Routes.INSTANCE, null, null, 3, null), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$46$lambda$45(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.MEMORY, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$48$lambda$47(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.AGENTS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$50$lambda$49(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.AGENT_TOOLS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$52$lambda$51(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.MCP, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$54$lambda$53(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.SOUL, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$56$lambda$55(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.PERMISSIONS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$58$lambda$57(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.USAGE_STATS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$60$lambda$59(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.APPEARANCE, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$68$lambda$67(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.BACKGROUND, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$62$lambda$61(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.LOGS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$70$lambda$69(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.ABOUT, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$64$lambda$63(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.MOUNTED_FOLDERS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$75$lambda$66$lambda$65(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.SHARED_FOLDERS, null, 2, null);
        return Unit.INSTANCE;
    }
}
