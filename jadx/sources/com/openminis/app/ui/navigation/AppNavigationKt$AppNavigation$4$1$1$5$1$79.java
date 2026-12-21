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
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.sandbox.FileBrowserScreenKt;
import com.openminis.app.ui.sandbox.FileBrowserViewModel;
import com.openminis.app.ui.sandbox.FileItem;
import java.io.File;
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
final class AppNavigationKt$AppNavigation$4$1$1$5$1$79 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$79(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C1357@75437L7,1372@76168L36,1373@76238L214,1370@76092L375:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1588438885, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:1357)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context appCtx = ((Context) objConsume).getApplicationContext();
        FileBrowserViewModel vm = FilePreviewHolder.INSTANCE.getFileBrowserViewModel();
        $composer.startReplaceGroup(223723243);
        ComposerKt.sourceInformation($composer, "1358@75527L552");
        if (vm == null) {
            $composer.startReplaceGroup(223724545);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv = $composer.changed(appCtx);
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                RootfsManager.Companion companion = RootfsManager.Companion;
                Intrinsics.checkNotNull(appCtx);
                RootfsManager rootfs = companion.getInstance(appCtx);
                File it2 = new File(rootfs.getRootfsDir(), "var/minis");
                FileBrowserViewModel it3 = new FileBrowserViewModel(rootfs.getRootfsDir(), it2.exists() ? it2 : null, "/", "/", (String) null, appCtx, (String) null, 64, (DefaultConstructorMarker) null);
                FilePreviewHolder.INSTANCE.setFileBrowserViewModel(it3);
                value$iv = it3;
                $composer.updateRememberedValue(value$iv);
            }
            vm = (FileBrowserViewModel) value$iv;
            $composer.endReplaceGroup();
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(223744541);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$79$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$79.invoke$lambda$4$lambda$3(navHostController);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv = value$iv2;
        }
        Function0 function0 = (Function0) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(223746959);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$79$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$79.invoke$lambda$6$lambda$5(navHostController2, (FileItem) obj);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv2 = value$iv3;
        }
        $composer.endReplaceGroup();
        FileBrowserScreenKt.FileBrowserScreen(vm, function0, (Function1) it$iv2, $composer, 0);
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
    public static final Unit invoke$lambda$6$lambda$5(NavHostController $navController, FileItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FilePreviewHolder.INSTANCE.setCurrentItem(item);
        FilePreviewHolder.INSTANCE.setCurrentSessionId(null);
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.FILE_PREVIEW, null, 2, null);
        return Unit.INSTANCE;
    }
}
