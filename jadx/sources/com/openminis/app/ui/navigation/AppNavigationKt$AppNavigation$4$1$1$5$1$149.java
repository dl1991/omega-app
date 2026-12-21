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
import com.openminis.app.mibot.sandbox.SandboxScreenKt;
import com.openminis.app.ui.chat.SendReturnMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$149 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$149(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C1960@103650L7,1962@103742L36,1963@103809L49,1964@103886L50,1965@103962L52,1966@104044L46,1967@104120L47,1968@104196L54,1969@104279L53,1970@104362L45,1971@104436L56,1972@104522L56,1973@104620L59,1961@103702L992:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(176708854, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:1960)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final Context sbContext = (Context) objConsume;
        $composer.startReplaceGroup(224626909);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$1$lambda$0(navHostController);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function0 function0 = (Function0) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224629066);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda5
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$3$lambda$2(navHostController2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        Function0 function1 = (Function0) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224631531);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(sbContext) | $composer.changedInstance(this.$navController);
        final NavHostController navHostController3 = this.$navController;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda6
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$5$lambda$4(sbContext, navHostController3);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        Function0 function2 = (Function0) it$iv3;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224633965);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv4 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController4 = this.$navController;
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda7
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$7$lambda$6(navHostController4);
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        Function0 function3 = (Function0) it$iv4;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224636583);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv5 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController5 = this.$navController;
        Object it$iv5 = $composer.rememberedValue();
        if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
            Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda8
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$9$lambda$8(navHostController5);
                }
            };
            $composer.updateRememberedValue(value$iv5);
            it$iv5 = value$iv5;
        }
        Function0 function4 = (Function0) it$iv5;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224639016);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv6 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController6 = this.$navController;
        Object it$iv6 = $composer.rememberedValue();
        if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
            Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda9
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$11$lambda$10(navHostController6);
                }
            };
            $composer.updateRememberedValue(value$iv6);
            it$iv6 = value$iv6;
        }
        Function0 function5 = (Function0) it$iv6;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224641455);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv7 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController7 = this.$navController;
        Object it$iv7 = $composer.rememberedValue();
        if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
            Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda10
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$13$lambda$12(navHostController7);
                }
            };
            $composer.updateRememberedValue(value$iv7);
            it$iv7 = value$iv7;
        }
        Function0 function6 = (Function0) it$iv7;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224644110);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv8 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController8 = this.$navController;
        Object it$iv8 = $composer.rememberedValue();
        if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
            Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda11
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$15$lambda$14(navHostController8);
                }
            };
            $composer.updateRememberedValue(value$iv8);
            it$iv8 = value$iv8;
        }
        Function0 function7 = (Function0) it$iv8;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224646758);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv9 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController9 = this.$navController;
        Object it$iv9 = $composer.rememberedValue();
        if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
            Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$17$lambda$16(navHostController9);
                }
            };
            $composer.updateRememberedValue(value$iv9);
            it$iv9 = value$iv9;
        }
        Function0 function8 = (Function0) it$iv9;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224649137);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv10 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController10 = this.$navController;
        Object it$iv10 = $composer.rememberedValue();
        if (invalid$iv10 || it$iv10 == Composer.Companion.getEmpty()) {
            Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$19$lambda$18(navHostController10);
                }
            };
            $composer.updateRememberedValue(value$iv10);
            it$iv10 = value$iv10;
        }
        Function0 function9 = (Function0) it$iv10;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224651889);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv11 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController11 = this.$navController;
        Object value$iv11 = $composer.rememberedValue();
        if (invalid$iv11 || value$iv11 == Composer.Companion.getEmpty()) {
            value$iv11 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$21$lambda$20(navHostController11);
                }
            };
            $composer.updateRememberedValue(value$iv11);
        }
        Function0 function10 = (Function0) value$iv11;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224655028);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv12 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController12 = this.$navController;
        Object value$iv12 = $composer.rememberedValue();
        if (invalid$iv12 || value$iv12 == Composer.Companion.getEmpty()) {
            value$iv12 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$149$$ExternalSyntheticLambda4
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$149.invoke$lambda$23$lambda$22(navHostController12, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv12);
        }
        $composer.endReplaceGroup();
        SandboxScreenKt.SandboxScreen(function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, (Function1) value$iv12, $composer, 0, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.terminal$default(Routes.INSTANCE, null, null, 3, null), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Context $sbContext, NavHostController $navController) {
        AppNavigationKt.mibotOpenRootfsFiles($sbContext, $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.CONTAINER_DNS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.NETWORK, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.ENV_VARS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$13$lambda$12(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.MOUNTED_FOLDERS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$15$lambda$14(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.SHARED_FOLDERS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$16(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "backup", null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$19$lambda$18(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.ROOTFS_MANAGEMENT, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$21$lambda$20(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.ROOTFS_MANAGEMENT, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$23$lambda$22(NavHostController $navController, String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.terminal$default(Routes.INSTANCE, cmd, null, 2, null), null, 2, null);
        return Unit.INSTANCE;
    }
}
