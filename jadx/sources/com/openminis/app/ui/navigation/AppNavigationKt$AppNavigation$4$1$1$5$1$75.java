package com.openminis.app.ui.navigation;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.sandbox.FileBrowserViewModel;
import com.openminis.app.ui.settings.StorageManagementScreenKt;
import com.openminis.app.ui.settings.StorageUsageViewModel;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$75 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ ChatRepository $chatRepository;
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$75(ChatRepository chatRepository, NavHostController navHostController) {
        this.$chatRepository = chatRepository;
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
        String sessionId;
        Object obj;
        StorageUsageViewModel storageUsageViewModel;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation($composer, "C1275@70743L132,1288@71447L36,1290@71618L1211,1289@71514L70,1285@71309L1535:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1405450014, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:1272)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null || (sessionId = arguments.getString("sessionId")) == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.startReplaceGroup(223571037);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changed(backStackEntry);
        NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(navHostController.getBackStackEntry(Routes.STORAGE));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Object value$iv = (NavBackStackEntry) obj;
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = (NavBackStackEntry) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(223575612);
        ComposerKt.sourceInformation($composer, "*1281@71217L7,1278@70946L336");
        if (hasDefaultViewModelProviderFactory == null) {
            storageUsageViewModel = null;
        } else {
            ChatRepository chatRepository = this.$chatRepository;
            StorageUsageViewModel.Companion companion3 = StorageUsageViewModel.Companion;
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ViewModelProvider.Factory factory$iv = companion3.factory((Context) objConsume, chatRepository);
            ComposerKt.sourceInformationMarkerStart($composer, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            CreationExtras extras$iv = ((ViewModelStoreOwner) hasDefaultViewModelProviderFactory) instanceof HasDefaultViewModelProviderFactory ? ((ViewModelStoreOwner) hasDefaultViewModelProviderFactory).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            StorageUsageViewModel storageUsageViewModelViewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(StorageUsageViewModel.class), (ViewModelStoreOwner) hasDefaultViewModelProviderFactory, (String) null, factory$iv, extras$iv, $composer, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | (57344 & (0 << 3)), 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            storageUsageViewModel = storageUsageViewModelViewModel;
        }
        $composer.endReplaceGroup();
        final StorageUsageViewModel storageVm = storageUsageViewModel;
        ChatDao dao$app_githubDebug = this.$chatRepository.getDao$app_githubDebug();
        $composer.startReplaceGroup(223593469);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$75$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$75.invoke$lambda$4$lambda$3(navHostController2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        Function0 function0 = (Function0) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(223600116);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController3 = this.$navController;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$75$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$75.invoke$lambda$6$lambda$5(navHostController3, (String) obj2);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        Function1 function1 = (Function1) it$iv3;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(223595647);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv4 = $composer.changedInstance(storageVm);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv4 = new Function3() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$75$$ExternalSyntheticLambda2
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$75.invoke$lambda$8$lambda$7(storageVm, (String) obj2, ((Long) obj3).longValue(), ((Long) obj4).longValue());
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        $composer.endReplaceGroup();
        StorageManagementScreenKt.SessionStorageDetailScreen(sessionId, dao$app_githubDebug, function0, function1, (Function3) it$iv4, $composer, 0, 0);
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
    public static final Unit invoke$lambda$8$lambda$7(StorageUsageViewModel $storageVm, String id, long minis, long media) {
        Intrinsics.checkNotNullParameter(id, "id");
        if ($storageVm != null) {
            $storageVm.onSessionMeasured(id, minis, media);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(NavHostController $navController, String rootPath) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        FilePreviewHolder.INSTANCE.setFileBrowserViewModel(new FileBrowserViewModel(new File(rootPath), (File) null, "Session Files", (String) null, (String) null, (Context) null, "/var/minis", 58, (DefaultConstructorMarker) null));
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.FILE_BROWSER, null, 2, null);
        return Unit.INSTANCE;
    }
}
