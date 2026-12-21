package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.provider.ResponseIdleTimeoutSetting;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $customOpen$delegate;
    final /* synthetic */ String $instanceId;
    final /* synthetic */ MutableState<Boolean> $menuOpen$delegate;
    final /* synthetic */ MutableState<Integer> $seconds$delegate;
    final /* synthetic */ ResponseIdleTimeoutSetting $setting;

    ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$4(ResponseIdleTimeoutSetting responseIdleTimeoutSetting, Context context, String str, MutableState<Integer> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
        this.$setting = responseIdleTimeoutSetting;
        this.$context = context;
        this.$instanceId = str;
        this.$seconds$delegate = mutableState;
        this.$menuOpen$delegate = mutableState2;
        this.$customOpen$delegate = mutableState3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation($composer, "C1630@84325L39,1628@84185L198:ProviderDetailScreen.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1128271342, $changed, -1, "com.openminis.app.ui.settings.ResponseIdleTimeoutSection.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:1622)");
            }
            $composer.startReplaceGroup(1968592299);
            ComposerKt.sourceInformation($composer, "*1624@84033L23,1625@84092L35,1623@83984L166");
            Iterator it = this.$setting.getPRESETS().iterator();
            while (it.hasNext()) {
                final int preset = ((Number) it.next()).intValue();
                final Context context = this.$context;
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2011506016, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$4.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C1624@84035L19:ProviderDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2011506016, $changed2, -1, "com.openminis.app.ui.settings.ResponseIdleTimeoutSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:1624)");
                        }
                        TextKt.Text--4IGK_g(ProviderDetailScreenKt.ResponseIdleTimeoutSection$label(context, preset), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54);
                $composer.startReplaceGroup(1968597280);
                ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$setting) | $composer.changedInstance(this.$context) | $composer.changed(this.$instanceId) | $composer.changed(this.$seconds$delegate) | $composer.changed(preset);
                final MutableState<Boolean> mutableState = this.$menuOpen$delegate;
                final ResponseIdleTimeoutSetting responseIdleTimeoutSetting = this.$setting;
                final Context context2 = this.$context;
                final String str = this.$instanceId;
                final MutableState<Integer> mutableState2 = this.$seconds$delegate;
                Object value$iv = $composer.rememberedValue();
                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$4$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$4.invoke$lambda$1$lambda$0(preset, mutableState, responseIdleTimeoutSetting, context2, str, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) value$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
            }
            $composer.endReplaceGroup();
            Function2<Composer, Integer, Unit> function2M382getLambda27$app_githubDebug = ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m382getLambda27$app_githubDebug();
            $composer.startReplaceGroup(1968604740);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState3 = this.$menuOpen$delegate;
            final MutableState<Boolean> mutableState4 = this.$customOpen$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$4$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ProviderDetailScreenKt$ResponseIdleTimeoutSection$1$1$4.invoke$lambda$3$lambda$2(mutableState3, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M382getLambda27$app_githubDebug, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 54, 508);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(int $preset, MutableState $menuOpen$delegate, ResponseIdleTimeoutSetting $setting, Context $context, String $instanceId, MutableState $seconds$delegate) {
        ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$167($menuOpen$delegate, false);
        ProviderDetailScreenKt.ResponseIdleTimeoutSection$apply($setting, $context, $instanceId, $seconds$delegate, $preset);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState $menuOpen$delegate, MutableState $customOpen$delegate) {
        ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$167($menuOpen$delegate, false);
        ProviderDetailScreenKt.ResponseIdleTimeoutSection$lambda$170($customOpen$delegate, true);
        return Unit.INSTANCE;
    }
}
