package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.FeedbackKt;
import androidx.compose.material.icons.outlined.FrontHandKt;
import androidx.compose.material.icons.outlined.InfoKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.UpdateStateStore;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.InAppBrowserLauncherKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class SettingsScreenKt$SettingsScreen$24$1$10 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function0<Unit> $onAboutClick;
    final /* synthetic */ MutableState<Boolean> $showFeedbackSheet$delegate;

    SettingsScreenKt$SettingsScreen$24$1$10(Function0<Unit> function0, Context context, MutableState<Boolean> mutableState) {
        this.$onAboutClick = function0;
        this.$context = context;
        this.$showFeedbackSheet$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$0(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C402@19819L16,406@20010L45,407@20088L48,403@19852L388,414@20420L48,417@20622L79,411@20257L463,422@20899L42,424@21010L28,419@20737L361:SettingsScreen.kt#jsbuih");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(730902813, $changed, -1, "com.openminis.app.ui.settings.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:402)");
            }
            State updateBadge$delegate = SnapshotStateKt.collectAsState(UpdateStateStore.INSTANCE.getHasUpdateBadge(), (CoroutineContext) null, $composer, 0, 1);
            SettingsScreenKt.m694SettingsItemoC9nPe0(InfoKt.getInfo(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.getAccent-0d7_KjU(), StringResources_androidKt.stringResource(R.string.settings_about_minis, $composer, 0), StringResources_androidKt.stringResource(R.string.settings_about_subtitle, $composer, 0), this.$onAboutClick, false, invoke$lambda$0(updateBadge$delegate), $composer, 0, 32);
            ImageVector frontHand = FrontHandKt.getFrontHand(Icons.Outlined.INSTANCE);
            long j = OmegaTokens.INSTANCE.getAccent-0d7_KjU();
            String strStringResource = StringResources_androidKt.stringResource(R.string.settings_privacy_policy, $composer, 0);
            $composer.startReplaceGroup(-397215070);
            ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context);
            final Context context = this.$context;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$10$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SettingsScreenKt$SettingsScreen$24$1$10.invoke$lambda$2$lambda$1(context);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SettingsScreenKt.m694SettingsItemoC9nPe0(frontHand, j, strStringResource, null, (Function0) it$iv, false, false, $composer, 3072, 96);
            ImageVector feedback = FeedbackKt.getFeedback(Icons.Outlined.INSTANCE);
            long j2 = OmegaTokens.INSTANCE.getAccent-0d7_KjU();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_feedback, $composer, 0);
            $composer.startReplaceGroup(-397202705);
            ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showFeedbackSheet$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SettingsScreenKt$SettingsScreen$24$1$10$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return SettingsScreenKt$SettingsScreen$24$1$10.invoke$lambda$4$lambda$3(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            SettingsScreenKt.m694SettingsItemoC9nPe0(feedback, j2, strStringResource2, null, (Function0) it$iv2, false, false, $composer, 224256, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(Context $context) {
        InAppBrowserLauncherKt.openExternalUrl($context, "https://openminis.github.io/privacy-policy.html");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(MutableState $showFeedbackSheet$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$46($showFeedbackSheet$delegate, true);
        return Unit.INSTANCE;
    }
}
