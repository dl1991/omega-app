package com.openminis.app.ui.navigation;

import android.content.Context;
import android.net.Uri;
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
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt;
import com.openminis.app.ui.settings.backup.BackupViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$41 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$41(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry entry, Composer $composer, int $changed) {
        Object element$iv;
        BackupHistory.Record it;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(entry, "entry");
        ComposerKt.sourceInformation($composer, "C865@50825L7,866@50859L60,867@50945L62:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(581085346, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:864)");
        }
        Bundle arguments = entry.getArguments();
        String string = arguments != null ? arguments.getString("recordId") : null;
        if (string == null) {
            string = "";
        }
        final String id = string;
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context ctx = (Context) objConsume;
        $composer.startReplaceGroup(222934677);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = BackupHistory.Companion.get(ctx);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final BackupHistory history = (BackupHistory) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(222937431);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changed(id);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
            Iterable $this$firstOrNull$iv = history.records();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (BackupHistory.Record) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getId(), id));
            Object value$iv2 = (BackupHistory.Record) element$iv;
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        BackupHistory.Record record = (BackupHistory.Record) it$iv2;
        $composer.endReplaceGroup();
        if (record == null) {
            $composer.startReplaceGroup(-1678773014);
            ComposerKt.sourceInformation($composer, "872@51277L36,872@51256L57");
            Unit unit = Unit.INSTANCE;
            $composer.startReplaceGroup(222948029);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$navController);
            NavHostController navHostController = this.$navController;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function2) new AppNavigationKt$AppNavigation$4$1$1$5$1$41$1$1(navHostController, null);
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv3, $composer, 6);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(-1678436199);
            ComposerKt.sourceInformation($composer, "878@51659L11,881@51817L36,882@51886L123,894@52685L39,895@52758L36,896@52836L240,879@51724L1371");
            ComposerKt.sourceInformationMarkerStart($composer, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            HasDefaultViewModelProviderFactory current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, 6);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras extras$iv = current instanceof HasDefaultViewModelProviderFactory ? current.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            int $changed$iv = ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | (57344 & (0 << 3));
            BackupViewModel backupViewModelViewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(BackupViewModel.class), current, (String) null, (ViewModelProvider.Factory) null, extras$iv, $composer, $changed$iv, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            BackupViewModel vm = backupViewModelViewModel;
            $composer.startReplaceGroup(222965309);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(this.$navController);
            final NavHostController navHostController2 = this.$navController;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$41$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$41.invoke$lambda$5$lambda$4(navHostController2);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            Function0 function0 = (Function0) it$iv4;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(222967604);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv4 = $composer.changedInstance(history) | $composer.changed(id) | $composer.changedInstance(this.$navController);
            final NavHostController navHostController3 = this.$navController;
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$41$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$41.invoke$lambda$7$lambda$6(history, id, navHostController3);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            Function0 function1 = (Function0) it$iv5;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(222993088);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv5 = $composer.changedInstance(vm) | $composer.changed(id);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = (Function1) new AppNavigationKt$AppNavigation$4$1$1$5$1$41$4$1(vm, id, null);
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            Function1 function2 = (Function1) it$iv6;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(222995421);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv6 = $composer.changedInstance(this.$navController);
            final NavHostController navHostController4 = this.$navController;
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$41$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$41.invoke$lambda$10$lambda$9(navHostController4);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            Function0 function3 = (Function0) it$iv7;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(222998121);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv7 = $composer.changedInstance(this.$navController);
            final NavHostController navHostController5 = this.$navController;
            Object value$iv8 = $composer.rememberedValue();
            if (invalid$iv7 || value$iv8 == Composer.Companion.getEmpty()) {
                value$iv8 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$41$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$41.invoke$lambda$12$lambda$11(navHostController5, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv8);
            }
            $composer.endReplaceGroup();
            BackupHistoryDetailScreenKt.BackupHistoryDetailScreen(record, function0, function1, function2, function3, (Function0) null, (Function1) value$iv8, $composer, 0, 32);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(BackupHistory $history, String $id, NavHostController $navController) {
        $history.remove($id);
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11(NavHostController $navController, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        SafeNavigateKt.safeNavigate$default((NavController) $navController, "backup_destination_browse/" + Uri.encode(name), null, 2, null);
        return Unit.INSTANCE;
    }
}
