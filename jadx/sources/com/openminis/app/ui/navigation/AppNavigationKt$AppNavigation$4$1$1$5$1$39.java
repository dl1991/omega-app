package com.openminis.app.ui.navigation;

import android.net.Uri;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$39 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$39(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry entry, Composer $composer, int $changed) {
        SavedStateHandle savedStateHandle;
        Integer num;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(entry, "entry");
        ComposerKt.sourceInformation($composer, "C840@49563L172,846@49875L36,847@49952L58,848@50052L54,849@50146L111,852@50297L181,844@49785L708:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1014778145, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:840)");
        }
        $composer.startReplaceGroup(222893317);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changed(entry);
        NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            NavBackStackEntry previousBackStackEntry = navHostController.getPreviousBackStackEntry();
            Object value$iv = Integer.valueOf((previousBackStackEntry == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null || (num = (Integer) savedStateHandle.remove(Routes.BACKUP_INITIAL_TAB_KEY)) == null) ? 0 : num.intValue());
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        int initialTab = ((Number) it$iv).intValue();
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(222903165);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$39$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$39.invoke$lambda$2$lambda$1(navHostController2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        Function0 function0 = (Function0) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(222905651);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController3 = this.$navController;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$39$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$39.invoke$lambda$4$lambda$3(navHostController3);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        Function0 function1 = (Function0) it$iv3;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(222908847);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv4 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController4 = this.$navController;
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$39$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$39.invoke$lambda$6$lambda$5(navHostController4);
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        Function0 function2 = (Function0) it$iv4;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(222911912);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv5 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController5 = this.$navController;
        Object it$iv5 = $composer.rememberedValue();
        if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
            Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$39$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$39.invoke$lambda$8$lambda$7(navHostController5, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv5);
            it$iv5 = value$iv5;
        }
        Function1 function3 = (Function1) it$iv5;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(222916814);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv6 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController6 = this.$navController;
        Object it$iv6 = $composer.rememberedValue();
        if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
            Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$39$$ExternalSyntheticLambda4
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$39.invoke$lambda$10$lambda$9(navHostController6, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv6);
            it$iv6 = value$iv6;
        }
        $composer.endReplaceGroup();
        BackupAndRestoreScreenKt.BackupAndRestoreScreen(function0, function1, function2, function3, (Function1) it$iv6, initialTab, $composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.BACKUP_DESTINATIONS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(NavHostController $navController) {
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.RESTORE_SERVERS, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(NavHostController $navController, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "backup_history_detail/" + id, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(NavHostController $navController, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "restore_browse/" + Uri.encode(name), null, 2, null);
        return Unit.INSTANCE;
    }
}
