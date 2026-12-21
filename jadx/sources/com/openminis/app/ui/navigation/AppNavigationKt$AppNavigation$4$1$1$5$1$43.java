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
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.settings.backup.BackupDestinationBrowseScreenKt;
import com.openminis.app.ui.settings.backup.BackupViewModel;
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
final class AppNavigationKt$AppNavigation$4$1$1$5$1$43 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$43(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry entry, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(entry, "entry");
        ComposerKt.sourceInformation($composer, "C911@53453L7,912@53486L114:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(147392547, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:910)");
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
        $composer.startReplaceGroup(223018795);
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
            $composer.startReplaceGroup(-1676204509);
            ComposerKt.sourceInformation($composer, "917@53749L36,917@53728L57");
            Unit unit = Unit.INSTANCE;
            $composer.startReplaceGroup(223027133);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$navController);
            NavHostController navHostController = this.$navController;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new AppNavigationKt$AppNavigation$4$1$1$5$1$43$1$1(navHostController, null);
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv2, $composer, 6);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(-1676026693);
            ComposerKt.sourceInformation($composer, "920@53943L11,924@54134L36,921@54008L181");
            ComposerKt.sourceInformationMarkerStart($composer, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            HasDefaultViewModelProviderFactory current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, 6);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras extras$iv = current instanceof HasDefaultViewModelProviderFactory ? current.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            BackupViewModel backupViewModelViewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(BackupViewModel.class), current, (String) null, (ViewModelProvider.Factory) null, extras$iv, $composer, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | (57344 & (0 << 3)), 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            BackupViewModel vm = backupViewModelViewModel;
            $composer.startReplaceGroup(223039453);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(this.$navController);
            final NavHostController navHostController2 = this.$navController;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$43$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$43.invoke$lambda$3$lambda$2(navHostController2);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            BackupDestinationBrowseScreenKt.BackupDestinationBrowseScreen(remote, vm, (Function0) it$iv3, $composer, 0);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }
}
