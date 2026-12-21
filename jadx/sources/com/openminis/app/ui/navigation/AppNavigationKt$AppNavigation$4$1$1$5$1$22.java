package com.openminis.app.ui.navigation;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.mibot.groups.GroupChatsPageKt;
import com.openminis.app.mibot.groups.GroupRoutes;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.glass.GlassNavigationKt;
import com.openminis.app.ui.glass.GlassTab;
import com.openminis.app.ui.glass.GlassTabBarKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class AppNavigationKt$AppNavigation$4$1$1$5$1$22 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$22(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C677@39071L40,679@39163L213,675@38959L417:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-901921686, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:675)");
        }
        GlassTab glassTab = GlassTab.GROUPS;
        $composer.startReplaceGroup(222557441);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$22$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$22.invoke$lambda$1$lambda$0(navHostController, (GlassTab) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        GlassTabBarKt.GlassTabShell(glassTab, (Function1) it$iv, true, false, ComposableLambdaKt.rememberComposableLambda(829891001, true, new AnonymousClass2(this.$navController), $composer, 54), $composer, 24966, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController, GlassTab it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GlassNavigationKt.navigateToGlassTab($navController, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$22$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppNavigation.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ NavHostController $navController;

        AnonymousClass2(NavHostController navHostController) {
            this.$navController = navHostController;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((BoxScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxScope $this$GlassTabShell, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$GlassTabShell, "$this$GlassTabShell");
            ComposerKt.sourceInformation($composer, "C680@39236L125,680@39212L150:AppNavigation.kt#j3vj9k");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(829891001, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:680)");
            }
            $composer.startReplaceGroup(-833708427);
            ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$navController);
            final NavHostController navHostController = this.$navController;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$22$2$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return AppNavigationKt$AppNavigation$4$1$1$5$1$22.AnonymousClass2.invoke$lambda$1$lambda$0(navHostController, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            GroupChatsPageKt.GroupChatsPage((Function1) it$iv, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            SafeNavigateKt.safeNavigate$default((NavController) $navController, GroupRoutes.INSTANCE.chat(id), null, 2, null);
            return Unit.INSTANCE;
        }
    }
}
