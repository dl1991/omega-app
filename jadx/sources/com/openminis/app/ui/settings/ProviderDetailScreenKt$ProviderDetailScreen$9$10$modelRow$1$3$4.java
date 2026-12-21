package com.openminis.app.ui.settings;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.logging.AppLogger;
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
final class ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ ModelEntry $entry;
    final /* synthetic */ MutableState<ModelEntry> $entryToDelete$delegate;
    final /* synthetic */ MutableState<String> $menuEntryId$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;

    ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4(ProviderRepository providerRepository, ModelEntry modelEntry, MutableState<String> mutableState, MutableState<ModelEntry> mutableState2) {
        this.$providerRepository = providerRepository;
        this.$entry = modelEntry;
        this.$menuEntryId$delegate = mutableState;
        this.$entryToDelete$delegate = mutableState2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation($composer, "C877@49614L372,892@50385L790,885@50030L315,876@49561L1641,920@51919L136,906@51227L855:ProviderDetailScreen.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-165253207, $changed, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:876)");
            }
            final ModelEntry modelEntry = this.$entry;
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1379143815, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C879@49690L231,878@49648L308:ProviderDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1379143815, $changed2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:878)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(modelEntry.isHidden() ? R.string.provider_detail_show_model : R.string.provider_detail_hide_model, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54);
            $composer.startReplaceGroup(828700422);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$entry);
            final ProviderRepository providerRepository = this.$providerRepository;
            final ModelEntry modelEntry2 = this.$entry;
            final MutableState<String> mutableState = this.$menuEntryId$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4.invoke$lambda$1$lambda$0(providerRepository, modelEntry2, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            final ModelEntry modelEntry3 = this.$entry;
            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1282514564, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C886@50064L251:ProviderDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1282514564, $changed2, -1, "com.openminis.app.ui.settings.ProviderDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderDetailScreen.kt:886)");
                        }
                        IconKt.Icon-ww6aTOc(modelEntry3.isHidden() ? VisibilityKt.getVisibility(Icons.Filled.INSTANCE) : VisibilityOffKt.getVisibilityOff(Icons.Filled.INSTANCE), (String) null, (Modifier) null, 0L, $composer2, 48, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M366getLambda12$app_githubDebug = ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m366getLambda12$app_githubDebug();
            $composer.startReplaceGroup(828748856);
            ComposerKt.sourceInformation($composer, "CC(remember):ProviderDetailScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$entry);
            final ModelEntry modelEntry4 = this.$entry;
            final MutableState<String> mutableState2 = this.$menuEntryId$delegate;
            final MutableState<ModelEntry> mutableState3 = this.$entryToDelete$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ProviderDetailScreenKt$ProviderDetailScreen$9$10$modelRow$1$3$4.invoke$lambda$3$lambda$2(modelEntry4, mutableState2, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M366getLambda12$app_githubDebug, (Function0) it$iv2, (Modifier) null, ComposableSingletons$ProviderDetailScreenKt.INSTANCE.m367getLambda13$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, ModelEntry $entry, MutableState $menuEntryId$delegate) {
        $menuEntryId$delegate.setValue(null);
        $providerRepository.updateEntry($entry.copy((233 & 1) != 0 ? $entry.providerInstanceId : null, (233 & 2) != 0 ? $entry.baseModel : null, (233 & 4) != 0 ? $entry.overrides : null, (233 & 8) != 0 ? $entry.isCustom : false, (233 & 16) != 0 ? $entry.isHidden : !$entry.isHidden(), (233 & 32) != 0 ? $entry.uuid : null, (233 & 64) != 0 ? $entry.userModifiedAt : null, (233 & 128) != 0 ? $entry.absentSince : null));
        AppLogger.INSTANCE.info("ProviderDetail", "Model entry " + $entry.getId() + " (" + $entry.getModel().getDisplayName() + ") isHidden " + $entry.isHidden() + " -> " + (!$entry.isHidden()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(ModelEntry $entry, MutableState $menuEntryId$delegate, MutableState $entryToDelete$delegate) {
        $menuEntryId$delegate.setValue(null);
        $entryToDelete$delegate.setValue($entry);
        return Unit.INSTANCE;
    }
}
