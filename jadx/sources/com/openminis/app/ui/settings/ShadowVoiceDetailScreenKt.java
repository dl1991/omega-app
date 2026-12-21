package com.openminis.app.ui.settings;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.outlined.VolumeUpKt;
import androidx.compose.material.icons.outlined.MicKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.VoiceModalityKt;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.QuickTestSheetKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShadowVoiceDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\u001d\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\f\u001a-\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002"}, d2 = {"ShadowVoiceDetailScreen", "", "instanceId", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InfoRow", "label", "value", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "VoiceModelRow", "entry", "Lcom/openminis/app/data/model/ModelEntry;", "isInput", "", "onClick", "(Lcom/openminis/app/data/model/ModelEntry;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "quickTestEntry"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ShadowVoiceDetailScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoRow$lambda$14(String str, String str2, int i, Composer composer, int i2) {
        InfoRow(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShadowVoiceDetailScreen$lambda$12(String str, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        ShadowVoiceDetailScreen(str, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShadowVoiceDetailScreen$lambda$2(String str, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        ShadowVoiceDetailScreen(str, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceModelRow$lambda$19(ModelEntry modelEntry, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        VoiceModelRow(modelEntry, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void ShadowVoiceDetailScreen(final String instanceId, final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object next;
        Composer $composer2;
        final int i;
        final Function0<Unit> function1;
        ProviderInstance it;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-1280738381);
        ComposerKt.sourceInformation($composer3, "C(ShadowVoiceDetailScreen)P(!1,2)46@1983L16,58@2598L83,65@2768L2214,62@2687L2295,*122@5179L25,119@5059L156:ShadowVoiceDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(instanceId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1280738381, $dirty2, -1, "com.openminis.app.ui.settings.ShadowVoiceDetailScreen (ShadowVoiceDetailScreen.kt:45)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            Iterator<T> it2 = ShadowVoiceDetailScreen$lambda$0(config$delegate).getInstances().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    it = (ProviderInstance) next;
                }
            } while (!Intrinsics.areEqual(it.getId(), instanceId));
            final ProviderInstance instance = (ProviderInstance) next;
            if (instance == null) {
                function0.invoke();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj, Object obj2) {
                            return ShadowVoiceDetailScreenKt.ShadowVoiceDetailScreen$lambda$2(instanceId, providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Iterable $this$filter$iv = ShadowVoiceDetailScreen$lambda$0(config$delegate).getModelEntries();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ModelEntry it3 = (ModelEntry) element$iv$iv;
                if (Intrinsics.areEqual(it3.getProviderInstanceId(), instanceId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable entries = (List) destination$iv$iv;
            Iterable $this$filter$iv2 = entries;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                ModelEntry it4 = (ModelEntry) element$iv$iv2;
                if (VoiceModalityKt.isVoiceInputCandidate(it4.getModel())) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            final List inputModels = (List) destination$iv$iv2;
            Iterable $this$filter$iv3 = entries;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                ModelEntry it5 = (ModelEntry) element$iv$iv3;
                if (VoiceModalityKt.isVoiceOutputCandidate(it5.getModel())) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
            }
            final List outputModels = (List) destination$iv$iv3;
            final boolean shadowDisabled = providerRepository.isVoiceShadowDisabled(instanceId);
            $composer3.startReplaceGroup(757955579);
            ComposerKt.sourceInformation($composer3, "CC(remember):ShadowVoiceDetailScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState quickTestEntry$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            i = $changed;
            function1 = function0;
            SettingsComponentsKt.SettingsScaffold(instance.getLabel(), function0, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-86508651, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt.ShadowVoiceDetailScreen.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
                    ComposerKt.sourceInformation($composer4, "C67@2886L45,67@2933L359,67@2861L431,89@3871L762,89@3840L793,110@4667L61,111@4764L10,112@4820L11,109@4642L295,115@4946L30:ShadowVoiceDetailScreen.kt#jsbuih");
                    if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-86508651, $changed2, -1, "com.openminis.app.ui.settings.ShadowVoiceDetailScreen.<anonymous> (ShadowVoiceDetailScreen.kt:67)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.voice_service_source, $composer4, 0);
                    final ProviderInstance providerInstance = instance;
                    SettingsComponentsKt.SettingsSection(strStringResource, null, null, ComposableLambdaKt.rememberComposableLambda(-1977902671, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt.ShadowVoiceDetailScreen.2.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer5, int $changed3) {
                            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                            ComposerKt.sourceInformation($composer5, "C69@2980L54,68@2947L142,73@3135L47,72@3102L180:ShadowVoiceDetailScreen.kt#jsbuih");
                            if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1977902671, $changed3, -1, "com.openminis.app.ui.settings.ShadowVoiceDetailScreen.<anonymous>.<anonymous> (ShadowVoiceDetailScreen.kt:68)");
                                }
                                ShadowVoiceDetailScreenKt.InfoRow(StringResources_androidKt.stringResource(R.string.voice_service_credential_from, $composer5, 0), providerInstance.getLabel(), $composer5, 0);
                                String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_service_endpoint, $composer5, 0);
                                String customBaseURL = providerInstance.getCustomBaseURL();
                                if (customBaseURL == null) {
                                    customBaseURL = providerInstance.getProviderType().getDisplayName();
                                }
                                ShadowVoiceDetailScreenKt.InfoRow(strStringResource2, customBaseURL, $composer5, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer5.skipToGroupEnd();
                        }
                    }, $composer4, 54), $composer4, 3072, 6);
                    $composer4.startReplaceGroup(-80479575);
                    ComposerKt.sourceInformation($composer4, "79@3371L53,79@3426L124,79@3346L204");
                    if (!inputModels.isEmpty()) {
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.voice_service_speech_to_text, $composer4, 0), null, null, ComposableLambdaKt.rememberComposableLambda(1952857334, true, new C00412(inputModels, quickTestEntry$delegate), $composer4, 54), $composer4, 3072, 6);
                    }
                    $composer4.endReplaceGroup();
                    $composer4.startReplaceGroup(-80471028);
                    ComposerKt.sourceInformation($composer4, "84@3639L53,84@3694L126,84@3614L206");
                    if (!outputModels.isEmpty()) {
                        SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.voice_service_text_to_speech, $composer4, 0), null, null, ComposableLambdaKt.rememberComposableLambda(-1278188641, true, new AnonymousClass3(outputModels, quickTestEntry$delegate), $composer4, 54), $composer4, 3072, 6);
                    }
                    $composer4.endReplaceGroup();
                    SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(832667034, true, new AnonymousClass4(shadowDisabled, providerRepository, instanceId), $composer4, 54), $composer4, 3078, 6);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.voice_service_shared_credential_note, $composer4, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(30), Dp.constructor-impl(8)), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 48, 0, 65528);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), $composer4, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$ShadowVoiceDetailScreen$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ShadowVoiceDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class C00412 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ List<ModelEntry> $inputModels;
                    final /* synthetic */ MutableState<ModelEntry> $quickTestEntry$delegate;

                    C00412(List<ModelEntry> list, MutableState<ModelEntry> mutableState) {
                        this.$inputModels = list;
                        this.$quickTestEntry$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(ModelEntry $it, MutableState $quickTestEntry$delegate) {
                        ShadowVoiceDetailScreenKt.ShadowVoiceDetailScreen$lambda$8($quickTestEntry$delegate, $it);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C*80@3510L23,80@3466L68:ShadowVoiceDetailScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1952857334, $changed, -1, "com.openminis.app.ui.settings.ShadowVoiceDetailScreen.<anonymous>.<anonymous> (ShadowVoiceDetailScreen.kt:80)");
                        }
                        Iterable $this$forEach$iv = this.$inputModels;
                        final MutableState<ModelEntry> mutableState = this.$quickTestEntry$delegate;
                        for (Object element$iv : $this$forEach$iv) {
                            final ModelEntry it = (ModelEntry) element$iv;
                            $composer.startReplaceGroup(-1208873924);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShadowVoiceDetailScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(it);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$ShadowVoiceDetailScreen$2$2$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return ShadowVoiceDetailScreenKt.AnonymousClass2.C00412.invoke$lambda$2$lambda$1$lambda$0(it, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            ShadowVoiceDetailScreenKt.VoiceModelRow(it, true, (Function0) it$iv, $composer, 48, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$ShadowVoiceDetailScreen$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: ShadowVoiceDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ List<ModelEntry> $outputModels;
                    final /* synthetic */ MutableState<ModelEntry> $quickTestEntry$delegate;

                    AnonymousClass3(List<ModelEntry> list, MutableState<ModelEntry> mutableState) {
                        this.$outputModels = list;
                        this.$quickTestEntry$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(ModelEntry $it, MutableState $quickTestEntry$delegate) {
                        ShadowVoiceDetailScreenKt.ShadowVoiceDetailScreen$lambda$8($quickTestEntry$delegate, $it);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C*85@3780L23,85@3735L69:ShadowVoiceDetailScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1278188641, $changed, -1, "com.openminis.app.ui.settings.ShadowVoiceDetailScreen.<anonymous>.<anonymous> (ShadowVoiceDetailScreen.kt:85)");
                        }
                        Iterable $this$forEach$iv = this.$outputModels;
                        final MutableState<ModelEntry> mutableState = this.$quickTestEntry$delegate;
                        for (Object element$iv : $this$forEach$iv) {
                            final ModelEntry it = (ModelEntry) element$iv;
                            $composer.startReplaceGroup(-1208865284);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShadowVoiceDetailScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(it);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$ShadowVoiceDetailScreen$2$3$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return ShadowVoiceDetailScreenKt.AnonymousClass2.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(it, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            ShadowVoiceDetailScreenKt.VoiceModelRow(it, false, (Function0) it$iv, $composer, 48, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$ShadowVoiceDetailScreen$2$4, reason: invalid class name */
                /* JADX INFO: compiled from: ShadowVoiceDetailScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ String $instanceId;
                    final /* synthetic */ ProviderRepository $providerRepository;
                    final /* synthetic */ boolean $shadowDisabled;

                    AnonymousClass4(boolean z, ProviderRepository providerRepository, String str) {
                        this.$shadowDisabled = z;
                        this.$providerRepository = providerRepository;
                        this.$instanceId = str;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer, "C90@3885L738:ShadowVoiceDetailScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(832667034, $changed, -1, "com.openminis.app.ui.settings.ShadowVoiceDetailScreen.<anonymous>.<anonymous> (ShadowVoiceDetailScreen.kt:90)");
                            }
                            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(6));
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                            boolean z = this.$shadowDisabled;
                            final ProviderRepository providerRepository = this.$providerRepository;
                            final String str = this.$instanceId;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv = (390 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                factory$iv$iv$iv = factory$iv$iv$iv2;
                                $composer.createNode(factory$iv$iv$iv);
                            } else {
                                factory$iv$iv$iv = factory$iv$iv$iv2;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i2 = ((390 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 1180238394, "C97@4158L61,98@4263L10,96@4125L229,103@4472L118,101@4371L238:ShadowVoiceDetailScreen.kt#jsbuih");
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.voice_service_show_in_voice_services, $composer, 0), RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), $composer, 0, 0, 65532);
                            boolean z2 = !z;
                            $composer.startReplaceGroup(-1208843045);
                            ComposerKt.sourceInformation($composer, "CC(remember):ShadowVoiceDetailScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(providerRepository) | $composer.changed(str);
                            Object value$iv = $composer.rememberedValue();
                            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                                value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$ShadowVoiceDetailScreen$2$4$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return ShadowVoiceDetailScreenKt.AnonymousClass2.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(providerRepository, str, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            }
                            $composer.endReplaceGroup();
                            SettingsComponentsKt.SettingsSwitch(z2, (Function1) value$iv, null, false, null, $composer, 0, 28);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(ProviderRepository $providerRepository, String $instanceId, boolean shown) {
                        $providerRepository.setVoiceShadowDisabled($instanceId, !shown);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), $composer2, (($dirty2 >> 3) & 112) | 100663296, 252);
            ModelEntry entry = ShadowVoiceDetailScreen$lambda$7(quickTestEntry$delegate);
            if (entry != null) {
                $composer2.startReplaceGroup(-80419744);
                ComposerKt.sourceInformation($composer2, "CC(remember):ShadowVoiceDetailScreen.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ShadowVoiceDetailScreenKt.ShadowVoiceDetailScreen$lambda$11$lambda$10$lambda$9(quickTestEntry$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer2.endReplaceGroup();
                QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv2, $composer2, ($dirty2 & 112) | 384);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            function1 = function0;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return ShadowVoiceDetailScreenKt.ShadowVoiceDetailScreen$lambda$12(instanceId, providerRepository, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ProviderConfig ShadowVoiceDetailScreen$lambda$0(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    private static final ModelEntry ShadowVoiceDetailScreen$lambda$7(MutableState<ModelEntry> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ModelEntry) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShadowVoiceDetailScreen$lambda$8(MutableState<ModelEntry> mutableState, ModelEntry modelEntry) {
        mutableState.setValue(modelEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShadowVoiceDetailScreen$lambda$11$lambda$10$lambda$9(MutableState $quickTestEntry$delegate) {
        $quickTestEntry$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InfoRow(final String label, final String value, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(386704204);
        ComposerKt.sourceInformation($composer3, "C(InfoRow)129@5293L530:ShadowVoiceDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(386704204, $dirty2, -1, "com.openminis.app.ui.settings.InfoRow (ShadowVoiceDetailScreen.kt:128)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$InfoRow_u24lambda_u2413 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1003989612, "C137@5552L10,138@5609L11,135@5486L162,140@5657L27,143@5759L10,141@5693L124:ShadowVoiceDetailScreen.kt#jsbuih");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, $dirty2 & 14, 0, 65530);
            SpacerKt.Spacer(RowScope.weight$default($this$InfoRow_u24lambda_u2413, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            TextKt.Text--4IGK_g(value, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, ($dirty2 >> 3) & 14, 3072, 57342);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return ShadowVoiceDetailScreenKt.InfoRow$lambda$14(label, value, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceModelRow(final ModelEntry entry, final boolean isInput, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        Function0<Unit> function2;
        Function0<Unit> function3;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(-935698998);
        ComposerKt.sourceInformation($composer2, "C(VoiceModelRow)150@5924L2,151@5934L1061:ShadowVoiceDetailScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(entry) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isInput) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                $composer2.startReplaceGroup(176197054);
                ComposerKt.sourceInformation($composer2, "CC(remember):ShadowVoiceDetailScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function2 = (Function0) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-935698998, $dirty2, -1, "com.openminis.app.ui.settings.VoiceModelRow (ShadowVoiceDetailScreen.kt:150)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function2, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            function3 = function2;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1515518548, "C162@6393L11,158@6169L263,164@6441L29,165@6479L510:ShadowVoiceDetailScreen.kt#jsbuih");
            IconKt.Icon-ww6aTOc(isInput ? MicKt.getMic(Icons.Outlined.INSTANCE) : VolumeUpKt.getVolumeUp(Icons.AutoMirrored.Outlined.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer2, 6);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1821868612, "C168@6642L10,166@6550L176,173@6826L10,174@6887L11,171@6739L240:ShadowVoiceDetailScreen.kt#jsbuih");
            TextKt.Text--4IGK_g(entry.getModel().getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 196608, 0, 65502);
            TextKt.Text--4IGK_g(entry.getBaseModel().getId(), (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            function3 = function1;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ShadowVoiceDetailScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return ShadowVoiceDetailScreenKt.VoiceModelRow$lambda$19(entry, isInput, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
