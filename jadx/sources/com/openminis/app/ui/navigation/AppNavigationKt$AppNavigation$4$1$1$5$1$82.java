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
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$82 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$82(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a6  */
    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
        final String sessionId;
        String it;
        File file;
        int i;
        String string;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation($composer, "C1397@77298L7,1407@78019L1518,1433@79626L36,1434@79696L219,1431@79550L380:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1154746086, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:1397)");
        }
        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        RootfsManager.Companion companion = RootfsManager.Companion;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        RootfsManager rootfs = companion.getInstance(applicationContext);
        File varMinis = new File(rootfs.getRootfsDir(), "var/minis");
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null || (sessionId = arguments.getString("sessionId")) == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        Bundle arguments2 = backStackEntry.getArguments();
        if (arguments2 == null || (string = arguments2.getString("path")) == null) {
            it = null;
        } else {
            it = StringsKt.trim(string, new char[]{'/'});
            if (it != null) {
                if (!(it.length() > 0)) {
                    it = null;
                }
            } else {
                it = null;
            }
        }
        String folderPath = it;
        String absolutePath = rootfs.getRootfsDir().getAbsolutePath();
        String absolutePath2 = varMinis.getAbsolutePath();
        $composer.startReplaceGroup(223805255);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changed(absolutePath) | $composer.changed(absolutePath2) | $composer.changed(sessionId) | $composer.changed(folderPath);
        Object value$iv = $composer.rememberedValue();
        if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
            File rootfsDir = rootfs.getRootfsDir();
            if (folderPath != null) {
                file = new File(rootfs.getRootfsDir(), folderPath);
            } else {
                file = varMinis.exists() ? varMinis : null;
            }
            i = 0;
            value$iv = new FileBrowserViewModel(rootfsDir, file, "/", "/", sessionId, context.getApplicationContext(), (String) null, 64, (DefaultConstructorMarker) null);
            $composer.updateRememberedValue(value$iv);
        } else {
            i = 0;
        }
        FileBrowserViewModel vm = (FileBrowserViewModel) value$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(223855197);
        ComposerKt.sourceInformation($composer, (String) r13);
        boolean invalid$iv2 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$82$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$82.invoke$lambda$5$lambda$4(navHostController);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv = value$iv2;
        }
        Function0 function0 = (Function0) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(223857620);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(sessionId) | $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$82$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$82.invoke$lambda$7$lambda$6(sessionId, navHostController2, (FileItem) obj);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv2 = value$iv3;
        }
        $composer.endReplaceGroup();
        FileBrowserScreenKt.FileBrowserScreen(vm, function0, (Function1) it$iv2, $composer, i);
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
    public static final Unit invoke$lambda$7$lambda$6(String $sessionId, NavHostController $navController, FileItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FilePreviewHolder.INSTANCE.setCurrentItem(item);
        FilePreviewHolder.INSTANCE.setCurrentSessionId($sessionId);
        SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.FILE_PREVIEW, null, 2, null);
        return Unit.INSTANCE;
    }
}
