package com.openminis.app.ui.navigation;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.R;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.sandbox.FileBrowserViewModel;
import com.openminis.app.ui.settings.SharedFolderDetailScreenKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$50 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$50(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
        final String folderId;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation($composer, "C1012@58430L7,1015@58538L36,1016@58608L1229,1013@58450L1402:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2021071448, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:1011)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null || (folderId = arguments.getString("folderId")) == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final Context ctx = (Context) objConsume;
        $composer.startReplaceGroup(223180381);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$50$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$50.invoke$lambda$1$lambda$0(navHostController);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function0 function0 = (Function0) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(223183814);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(ctx) | $composer.changed(folderId) | $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$50$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$50.invoke$lambda$3$lambda$2(ctx, folderId, navHostController2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        SharedFolderDetailScreenKt.SharedFolderDetailScreen(folderId, function0, (Function0) it$iv2, $composer, 0);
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
    public static final Unit invoke$lambda$3$lambda$2(Context $ctx, String $folderId, NavHostController $navController) {
        String label;
        RootfsManager.Companion companion = RootfsManager.Companion;
        Context applicationContext = $ctx.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        RootfsManager rootfs = companion.getInstance(applicationContext);
        File hostPath = new File(rootfs.getRootfsDir(), "var/minis/" + $folderId);
        switch ($folderId) {
            case "memory":
                label = $ctx.getString(R.string.shared_folder_name_memory);
                break;
            case "shared":
                label = $ctx.getString(R.string.shared_folder_name_shared);
                break;
            case "skills":
                label = $ctx.getString(R.string.shared_folder_name_skills);
                break;
            default:
                label = $folderId;
                break;
        }
        Intrinsics.checkNotNull(label);
        FilePreviewHolder.INSTANCE.setFileBrowserViewModel(new FileBrowserViewModel(hostPath, (File) null, label, "/var/minis/" + $folderId, (String) null, $ctx.getApplicationContext(), (String) null, 82, (DefaultConstructorMarker) null));
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.FILE_BROWSER, null, 2, null);
        return Unit.INSTANCE;
    }
}
