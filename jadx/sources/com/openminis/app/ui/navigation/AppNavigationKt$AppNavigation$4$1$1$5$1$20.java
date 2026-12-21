package com.openminis.app.ui.navigation;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.openminis.app.mibot.feed.ChatDraftKt;
import com.openminis.app.mibot.feed.FeedPageKt;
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
final class AppNavigationKt$AppNavigation$4$1$1$5$1$20 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;

    AppNavigationKt$AppNavigation$4$1$1$5$1$20(NavHostController navHostController) {
        this.$navController = navHostController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        invoke((AnimatedContentScope) p1, (NavBackStackEntry) p2, (Composer) p3, ((Number) p4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C645@37233L40,647@37325L728,643@37123L930:AppNavigation.kt#j3vj9k");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-34536088, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:643)");
        }
        GlassTab glassTab = GlassTab.FEED;
        $composer.startReplaceGroup(222498625);
        ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$20$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$4$1$1$5$1$20.invoke$lambda$1$lambda$0(navHostController, (GlassTab) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        GlassTabBarKt.GlassTabShell(glassTab, (Function1) it$iv, true, false, ComposableLambdaKt.rememberComposableLambda(1697276599, true, new AnonymousClass2(this.$navController), $composer, 54), $composer, 24966, 8);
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

    /* JADX INFO: renamed from: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$20$2, reason: invalid class name */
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
            ComposerKt.sourceInformation($composer, "C653@37725L79,654@37842L53,655@37931L89,652@37683L356:AppNavigation.kt#j3vj9k");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1697276599, $changed, -1, "com.openminis.app.ui.navigation.AppNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppNavigation.kt:652)");
                }
                $composer.startReplaceGroup(-833756825);
                ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$navController);
                final NavHostController navHostController = this.$navController;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$20$2$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return AppNavigationKt$AppNavigation$4$1$1$5$1$20.AnonymousClass2.invoke$lambda$1$lambda$0(navHostController, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                Function1 function1 = (Function1) it$iv;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-833753107);
                ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(this.$navController);
                final NavHostController navHostController2 = this.$navController;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$20$2$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return AppNavigationKt$AppNavigation$4$1$1$5$1$20.AnonymousClass2.invoke$lambda$3$lambda$2(navHostController2, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                Function1 function2 = (Function1) it$iv2;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-833750223);
                ComposerKt.sourceInformation($composer, "CC(remember):AppNavigation.kt#9igjgp");
                boolean invalid$iv3 = $composer.changedInstance(this.$navController);
                final NavHostController navHostController3 = this.$navController;
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$20$2$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return AppNavigationKt$AppNavigation$4$1$1$5$1$20.AnonymousClass2.invoke$lambda$5$lambda$4(navHostController3, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer.endReplaceGroup();
                FeedPageKt.FeedPage(function1, function2, (Function1) it$iv3, $composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            ChatDraftKt.openChatWithDraft((NavController) $navController, text);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(NavHostController $navController, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            SafeNavigateKt.safeNavigate$default((NavController) $navController, Routes.INSTANCE.chat(id), null, 2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(NavHostController $navController, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            SafeNavigateKt.safeNavigate$default((NavController) $navController, GroupRoutes.INSTANCE.chat(id), null, 2, null);
            return Unit.INSTANCE;
        }
    }
}
