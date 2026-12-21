package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.openminis.app.auth.OAuthManager;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ProviderDetailScreenKt$OAuthCredentialBlock$signOutButton$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $displayedKey$delegate;
    final /* synthetic */ ProviderInstance $instance;
    final /* synthetic */ MutableState<Boolean> $needsReauth$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;

    ProviderDetailScreenKt$OAuthCredentialBlock$signOutButton$1(Context context, ProviderInstance providerInstance, ProviderRepository providerRepository, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
        this.$context = context;
        this.$instance = providerInstance;
        this.$providerRepository = providerRepository;
        this.$displayedKey$delegate = mutableState;
        this.$needsReauth$delegate = mutableState2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1221@66279L1054,1238@67432L11,1239@67505L11,1237@67371L166,1220@66239L1389:ProviderDetailScreen.kt#jsbuih");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(667828569, $changed, -1, "com.openminis.app.ui.settings.OAuthCredentialBlock.<anonymous> (ProviderDetailScreen.kt:1220)");
            }
            $composer.startReplaceGroup(348290595);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changedInstance(this.$instance) | $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$displayedKey$delegate) | $composer.changed(this.$needsReauth$delegate);
            final Context context = this.$context;
            final ProviderInstance providerInstance = this.$instance;
            final ProviderRepository providerRepository = this.$providerRepository;
            final MutableState<String> mutableState = this.$displayedKey$delegate;
            final MutableState<Boolean> mutableState2 = this.$needsReauth$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$OAuthCredentialBlock$signOutButton$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderDetailScreenKt$OAuthCredentialBlock$signOutButton$1.invoke$lambda$1$lambda$0(context, providerInstance, providerRepository, mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisSmallButton((Function0) it$iv, (Modifier) null, false, (Shape) null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getErrorContainer-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, $composer, ButtonDefaults.$stable << 12, 12), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m370getLambda16$app_githubDebug(), $composer, 805306368, 494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context $context, ProviderInstance $instance, ProviderRepository $providerRepository, MutableState $displayedKey$delegate, MutableState $needsReauth$delegate) {
        OAuthManager oAuthManagerForInstance = OAuthManager.Companion.forInstance($context, $instance);
        if (oAuthManagerForInstance != null) {
            oAuthManagerForInstance.logout();
        }
        $providerRepository.deleteApiKey($instance.getId());
        $displayedKey$delegate.setValue("");
        ProviderDetailScreenKt.OAuthCredentialBlock$lambda$116($needsReauth$delegate, false);
        AppLogger.INSTANCE.info("ProviderDetail", "OAuth signed out for " + $instance.getId() + " (tokens + apiKey cleared)");
        return Unit.INSTANCE;
    }
}
