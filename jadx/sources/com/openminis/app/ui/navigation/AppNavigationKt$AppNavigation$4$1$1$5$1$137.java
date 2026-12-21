package com.openminis.app.ui.navigation;

import android.os.Bundle;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.mibot.vault.VaultAccountsKt;
import com.openminis.app.mibot.vault.VaultRoutes;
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
final class AppNavigationKt$AppNavigation$4$1$1$5$1$137 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$137(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry entry, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(entry, "entry");
        ComposerKt.sourceInformation($composer, "C1889@99553L36,1890@99616L88,1891@99735L82,1887@99441L391:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1083553438, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:1887)");
        }
        Bundle arguments = entry.getArguments();
        String string = arguments != null ? arguments.getString("sid") : null;
        if (string == null) {
            string = "";
        }
        String str = string;
        $composer.startReplaceGroup(224492861);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$137$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$137.invoke$lambda$1$lambda$0(navHostController);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function0 function0 = (Function0) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224494929);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$137$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$137.invoke$lambda$3$lambda$2(navHostController2, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        Function1 function1 = (Function1) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(224498731);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController3 = this.$navController;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$137$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$137.invoke$lambda$5$lambda$4(navHostController3);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        VaultAccountsKt.VaultServiceScreen(str, function0, function1, (Function0) it$iv3, $composer, 0);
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
    public static final Unit invoke$lambda$3$lambda$2(NavHostController $navController, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SafeNavigateKt.safeNavigate$default((NavController) $navController, VaultRoutes.INSTANCE.edit(id), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "mibot_vault_discover", null, 2, null);
        return Unit.INSTANCE;
    }
}
