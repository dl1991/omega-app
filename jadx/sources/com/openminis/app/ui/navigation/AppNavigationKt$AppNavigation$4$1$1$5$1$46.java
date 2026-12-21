package com.openminis.app.ui.navigation;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.settings.backup.BackupViewModel;
import com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$46 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$46(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry entry, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(entry, "entry");
        ComposerKt.sourceInformation($composer, "C948@55181L7,949@55214L114:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-719993051, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:947)");
        }
        Bundle arguments = entry.getArguments();
        String string = arguments != null ? arguments.getString("remoteName") : null;
        if (string == null) {
            string = "";
        }
        String name = string;
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context ctx = (Context) objConsume;
        $composer.startReplaceGroup(223074091);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changed(name);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new RcloneRemoteStore(ctx).remote(name);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        RcloneRemoteStore.Remote remote = (RcloneRemoteStore.Remote) it$iv;
        $composer.endReplaceGroup();
        if (remote == null) {
            $composer.startReplaceGroup(-1674492720);
            ComposerKt.sourceInformation($composer, "953@55400L36,953@55379L57");
            Unit unit = Unit.INSTANCE;
            $composer.startReplaceGroup(223079965);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$navController);
            NavHostController navHostController = this.$navController;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new AppNavigationKt$AppNavigation$4$1$1$5$1$46$1$1(navHostController, null);
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv2, $composer, 6);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(-1674336511);
            ComposerKt.sourceInformation($composer, "958@55700L66,960@55903L17,964@56090L36,982@57308L203,961@55974L1556");
            $composer.startReplaceGroup(223089595);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(entry);
            NavHostController navHostController2 = this.$navController;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = navHostController2.getBackStackEntry("backup");
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = (NavBackStackEntry) it$iv3;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            CreationExtras extras$iv = ((ViewModelStoreOwner) hasDefaultViewModelProviderFactory) instanceof HasDefaultViewModelProviderFactory ? ((ViewModelStoreOwner) hasDefaultViewModelProviderFactory).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            BackupViewModel backupViewModelViewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(BackupViewModel.class), (ViewModelStoreOwner) hasDefaultViewModelProviderFactory, (String) null, (ViewModelProvider.Factory) null, extras$iv, $composer, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | (57344 & (0 << 3)), 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            BackupViewModel vm = backupViewModelViewModel;
            $composer.startReplaceGroup(223102045);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv4 = $composer.changedInstance(this.$navController);
            final NavHostController navHostController3 = this.$navController;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$46$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$46.invoke$lambda$4$lambda$3(navHostController3);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            Function0 function0 = (Function0) it$iv4;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(223141188);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv5 = $composer.changedInstance(this.$navController);
            final NavHostController navHostController4 = this.$navController;
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$46$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$46.invoke$lambda$6$lambda$5(navHostController4);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer.endReplaceGroup();
            RestoreBrowseScreenKt.RestoreBrowseScreen(remote, vm, function0, (Function0) it$iv5, $composer, 0);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController, "backup", false);
        return Unit.INSTANCE;
    }
}
