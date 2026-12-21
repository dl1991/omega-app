package com.openminis.app.ui.navigation;

import android.os.Bundle;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.settings.SkillsManagementScreenKt;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$98 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ SkillRepository $skillRepository;

    AppNavigationKt$AppNavigation$4$1$1$5$1$98(SkillRepository skillRepository, NavHostController navHostController) {
        this.$skillRepository = skillRepository;
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) throws UnsupportedEncodingException {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) throws UnsupportedEncodingException {
        String skillId;
        String string;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation($composer, "C1581@86639L36,1577@86444L250:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-789828580, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:1573)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null || (skillId = arguments.getString("skillId")) == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        Bundle arguments2 = backStackEntry.getArguments();
        if (arguments2 == null || (string = arguments2.getString("relativePath")) == null) {
            string = "SKILL.md";
        }
        String rawPath = string;
        String relativePath = URLDecoder.decode(rawPath, "UTF-8");
        if (this.$skillRepository != null) {
            Intrinsics.checkNotNull(relativePath);
            SkillRepository skillRepository = this.$skillRepository;
            $composer.startReplaceGroup(224079613);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$navController);
            final NavHostController navHostController = this.$navController;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$98$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$98.invoke$lambda$1$lambda$0(navHostController);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SkillsManagementScreenKt.SkillFileViewerScreen(skillId, relativePath, skillRepository, (Function0) it$iv, $composer, 0, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController) {
        SafeNavigateKt.safePopBackStack((NavController) $navController);
        return Unit.INSTANCE;
    }
}
