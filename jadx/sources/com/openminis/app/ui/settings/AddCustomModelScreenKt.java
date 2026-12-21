package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SectionDesignKt;
import com.openminis.app.ui.components.SectionTextFieldKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AddCustomModelScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u000b\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"AddCustomModelScreen", "", "instanceId", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "modelId", "displayName"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class AddCustomModelScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCustomModelScreen$lambda$0(String str, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        AddCustomModelScreen(str, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddCustomModelScreen$lambda$7(String str, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        AddCustomModelScreen(str, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AddCustomModelScreen(final String instanceId, final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        final int i;
        final Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-138505511);
        ComposerKt.sourceInformation($composer3, "C(AddCustomModelScreen)P(!1,2)45@1643L31,46@1698L31,49@1769L57,51@1859L1984,48@1735L2108:AddCustomModelScreen.kt#jsbuih");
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
                ComposerKt.traceEventStart(-138505511, $dirty2, -1, "com.openminis.app.ui.settings.AddCustomModelScreen (AddCustomModelScreen.kt:37)");
            }
            ProviderInstance instance = providerRepository.instance(instanceId);
            if (instance == null) {
                function0.invoke();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddCustomModelScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return AddCustomModelScreenKt.AddCustomModelScreen$lambda$0(instanceId, providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.startReplaceGroup(1195928585);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddCustomModelScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState modelId$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1195930345);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddCustomModelScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState displayName$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            i = $changed;
            function1 = function0;
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.provider_detail_add_custom_model, $composer3, 0), function0, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-465886149, true, new AnonymousClass2(instance, instanceId, providerRepository, function0, modelId$delegate, displayName$delegate), $composer3, 54), $composer2, (($dirty2 >> 3) & 112) | 100663296, 252);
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
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddCustomModelScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return AddCustomModelScreenKt.AddCustomModelScreen$lambda$7(instanceId, providerRepository, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddCustomModelScreen$lambda$2(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddCustomModelScreen$lambda$3(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AddCustomModelScreen$lambda$5(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddCustomModelScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddCustomModelScreenKt$AddCustomModelScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: AddCustomModelScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $displayName$delegate;
        final /* synthetic */ ProviderInstance $instance;
        final /* synthetic */ String $instanceId;
        final /* synthetic */ MutableState<String> $modelId$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ ProviderRepository $providerRepository;

        AnonymousClass2(ProviderInstance providerInstance, String str, ProviderRepository providerRepository, Function0<Unit> function0, MutableState<String> mutableState, MutableState<String> mutableState2) {
            this.$instance = providerInstance;
            this.$instanceId = str;
            this.$providerRepository = providerRepository;
            this.$onBack = function0;
            this.$modelId$delegate = mutableState;
            this.$displayName$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C53@1907L46,54@1976L86,55@2074L861,52@1869L1066,75@2945L30,77@3019L547,76@2984L814,99@3807L30:AddCustomModelScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-465886149, $changed, -1, "com.openminis.app.ui.settings.AddCustomModelScreen.<anonymous> (AddCustomModelScreen.kt:52)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.add_provider_identity, $composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.add_custom_model_id_footer, new Object[]{this.$instance.getProviderType().getDisplayName()}, $composer, 0);
                final MutableState<String> mutableState = this.$modelId$delegate;
                final MutableState<String> mutableState2 = this.$displayName$delegate;
                SettingsComponentsKt.SettingsSection(strStringResource, strStringResource2, null, ComposableLambdaKt.rememberComposableLambda(-1650030761, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddCustomModelScreenKt.AddCustomModelScreen.2.1

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddCustomModelScreenKt$AddCustomModelScreen$2$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: AddCustomModelScreen.kt */
                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    static final class C00011 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<String> $displayName$delegate;
                        final /* synthetic */ MutableState<String> $modelId$delegate;

                        C00011(MutableState<String> mutableState, MutableState<String> mutableState2) {
                            this.$modelId$delegate = mutableState;
                            this.$displayName$delegate = mutableState2;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                            ComposerKt.sourceInformation($composer, "C57@2140L50,57@2124L67,60@2299L16,61@2351L59,63@2497L10,58@2208L369,65@2594L30,66@2657L63,66@2641L80,69@2833L20,67@2738L173:AddCustomModelScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1872944651, $changed, -1, "com.openminis.app.ui.settings.AddCustomModelScreen.<anonymous>.<anonymous>.<anonymous> (AddCustomModelScreen.kt:57)");
                                }
                                SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.add_custom_model_model_id, $composer, 0), (Modifier) null, $composer, 0, 2);
                                String strAddCustomModelScreen$lambda$2 = AddCustomModelScreenKt.AddCustomModelScreen$lambda$2(this.$modelId$delegate);
                                $composer.startReplaceGroup(383333239);
                                ComposerKt.sourceInformation($composer, "CC(remember):AddCustomModelScreen.kt#9igjgp");
                                final MutableState<String> mutableState = this.$modelId$delegate;
                                Object it$iv = $composer.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AddCustomModelScreenKt$AddCustomModelScreen$2$1$1$$ExternalSyntheticLambda0
                                        public final Object invoke(Object obj) {
                                            return AddCustomModelScreenKt.AnonymousClass2.AnonymousClass1.C00011.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                SectionTextFieldKt.SectionTextField-izyzRew(strAddCustomModelScreen$lambda$2, (Function1) it$iv, (Modifier) null, StringResources_androidKt.stringResource(R.string.add_custom_model_eg_id_placeholder, $composer, 0), false, true, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.Companion.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (Object) null), (Modifier) null, (Color) null, 0.0f, $composer, 196656, 0, 122836);
                                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                                SectionDesignKt.RowLabel(StringResources_androidKt.stringResource(R.string.add_custom_model_display_name_optional, $composer, 0), (Modifier) null, $composer, 0, 2);
                                String strAddCustomModelScreen$lambda$5 = AddCustomModelScreenKt.AddCustomModelScreen$lambda$5(this.$displayName$delegate);
                                $composer.startReplaceGroup(383350331);
                                ComposerKt.sourceInformation($composer, "CC(remember):AddCustomModelScreen.kt#9igjgp");
                                final MutableState<String> mutableState2 = this.$displayName$delegate;
                                Object it$iv2 = $composer.rememberedValue();
                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.AddCustomModelScreenKt$AddCustomModelScreen$2$1$1$$ExternalSyntheticLambda1
                                        public final Object invoke(Object obj) {
                                            return AddCustomModelScreenKt.AnonymousClass2.AnonymousClass1.C00011.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                SectionTextFieldKt.SectionTextField-izyzRew(strAddCustomModelScreen$lambda$5, (Function1) it$iv2, (Modifier) null, (String) null, false, true, false, false, 0, (KeyboardOptions) null, (KeyboardActions) null, (VisualTransformation) null, (Function2) null, (TextStyle) null, (Modifier) null, (Color) null, 0.0f, $composer, 196656, 0, 131036);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState $modelId$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            AddCustomModelScreenKt.AddCustomModelScreen$lambda$3($modelId$delegate, it);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(MutableState $displayName$delegate, String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            AddCustomModelScreenKt.AddCustomModelScreen$lambda$6($displayName$delegate, it);
                            return Unit.INSTANCE;
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                        ComposerKt.sourceInformation($composer2, "C56@2106L819,56@2088L837:AddCustomModelScreen.kt#jsbuih");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1650030761, $changed2, -1, "com.openminis.app.ui.settings.AddCustomModelScreen.<anonymous>.<anonymous> (AddCustomModelScreen.kt:56)");
                            }
                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(-1872944651, true, new C00011(mutableState, mutableState2), $composer2, 54), $composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 3072, 4);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $composer, 6);
                boolean z = !StringsKt.isBlank(AddCustomModelScreenKt.AddCustomModelScreen$lambda$2(this.$modelId$delegate));
                Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                $composer.startReplaceGroup(1800854796);
                ComposerKt.sourceInformation($composer, "CC(remember):AddCustomModelScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$instance) | $composer.changed(this.$instanceId) | $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$onBack);
                final ProviderInstance providerInstance = this.$instance;
                final String str = this.$instanceId;
                final ProviderRepository providerRepository = this.$providerRepository;
                final Function0<Unit> function0 = this.$onBack;
                final MutableState<String> mutableState3 = this.$displayName$delegate;
                final MutableState<String> mutableState4 = this.$modelId$delegate;
                Object value$iv = $composer.rememberedValue();
                if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddCustomModelScreenKt$AddCustomModelScreen$2$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return AddCustomModelScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1(providerInstance, str, providerRepository, function0, mutableState3, mutableState4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) value$iv, modifier, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$AddCustomModelScreenKt.INSTANCE.m157getLambda1$app_githubDebug(), $composer, 805306416, 504);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(ProviderInstance $instance, String $instanceId, ProviderRepository $providerRepository, Function0 $onBack, MutableState $displayName$delegate, MutableState $modelId$delegate) {
            String strAddCustomModelScreen$lambda$5 = AddCustomModelScreenKt.AddCustomModelScreen$lambda$5($displayName$delegate);
            if (StringsKt.isBlank(strAddCustomModelScreen$lambda$5)) {
                strAddCustomModelScreen$lambda$5 = AddCustomModelScreenKt.AddCustomModelScreen$lambda$2($modelId$delegate);
            }
            String name = strAddCustomModelScreen$lambda$5;
            LLMModel model = new LLMModel(StringsKt.trim(AddCustomModelScreenKt.AddCustomModelScreen$lambda$2($modelId$delegate)).toString(), StringsKt.trim(name).toString(), $instance.getProviderType().getDisplayName(), (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16376, (DefaultConstructorMarker) null);
            ModelEntry entry = new ModelEntry($instanceId, model, (ModelOverrides) null, true, false, (String) null, (Long) null, (Long) null, 244, (DefaultConstructorMarker) null);
            $providerRepository.addEntry(entry);
            $onBack.invoke();
            return Unit.INSTANCE;
        }
    }
}
