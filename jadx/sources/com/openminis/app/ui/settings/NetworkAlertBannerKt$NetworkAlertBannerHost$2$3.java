package com.openminis.app.ui.settings;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.navigation.NavController;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.network.NetworkAlertCenter;
import com.openminis.app.network.NetworkAlertEvent;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.ui.navigation.SafeNavigateKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkAlertBanner.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class NetworkAlertBannerKt$NetworkAlertBannerHost$2$3 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ NavController $navController;
    final /* synthetic */ MutableState<NetworkAlertEvent> $shown;

    NetworkAlertBannerKt$NetworkAlertBannerHost$2$3(MutableState<NetworkAlertEvent> mutableState, NavController navController) {
        this.$shown = mutableState;
        this.$navController = navController;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
        invoke((AnimatedVisibilityScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C*69@3130L577,79@3741L38,67@3050L748:NetworkAlertBanner.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-423368768, $changed, -1, "com.openminis.app.ui.settings.NetworkAlertBannerHost.<anonymous>.<anonymous> (NetworkAlertBanner.kt:66)");
        }
        NetworkAlertEvent e = (NetworkAlertEvent) this.$shown.getValue();
        if (e != null) {
            final NavController navController = this.$navController;
            $composer.startReplaceGroup(1016798151);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkAlertBanner.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(navController);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.NetworkAlertBannerKt$NetworkAlertBannerHost$2$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return NetworkAlertBannerKt$NetworkAlertBannerHost$2$3.invoke$lambda$4$lambda$1$lambda$0(navController);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function0 function0 = (Function0) it$iv;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1016817164);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkAlertBanner.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.NetworkAlertBannerKt$NetworkAlertBannerHost$2$3$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return NetworkAlertBannerKt$NetworkAlertBannerHost$2$3.invoke$lambda$4$lambda$3$lambda$2();
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            NetworkAlertBannerKt.NetworkAlertBanner(e, function0, (Function0) it$iv2, $composer, 384);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(NavController $navController) throws NoWhenBranchMatchedException {
        NetworkAlertEvent taken = NetworkAlertCenter.INSTANCE.takeBanner();
        if (taken == null) {
            return Unit.INSTANCE;
        }
        NetworkAlertEvent.Subject.Proxy subject = taken.getSubject();
        if (subject instanceof NetworkAlertEvent.Subject.Proxy) {
            NetworkHub.INSTANCE.getPendingProxyEditor().setValue(subject.getId());
            SafeNavigateKt.safeNavigate$default($navController, "network_proxies", (Function1) null, 2, (Object) null);
        } else {
            if (!Intrinsics.areEqual(subject, NetworkAlertEvent.Subject.Tailscale.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            SafeNavigateKt.safeNavigate$default($navController, "network_tailscale", (Function1) null, 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2() {
        NetworkAlertCenter.INSTANCE.dismissBanner();
        return Unit.INSTANCE;
    }
}
