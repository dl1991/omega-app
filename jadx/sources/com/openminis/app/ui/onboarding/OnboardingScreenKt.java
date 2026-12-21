package com.openminis.app.ui.onboarding;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.RoutingStrategy;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.components.MinisButtonKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OnboardingScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\t\u001a1\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\f\u001a#\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0006¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"OnboardingScreen", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onComplete", "Lkotlin/Function0;", "(Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "WelcomeStep", "onNext", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ApiKeyStep", "onSkip", "(Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ModelSelectionStep", "app_githubDebug", "step", "", "selectedType", "Lcom/openminis/app/data/model/ProviderType;", "apiKey", "", "saved", "", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "searchText"}, k = 2, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
public final class OnboardingScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApiKeyStep$lambda$20(ProviderRepository providerRepository, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        ApiKeyStep(providerRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelSelectionStep$lambda$31(ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        ModelSelectionStep(providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$7(ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        OnboardingScreen(providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WelcomeStep$lambda$10(Function0 function0, int i, Composer composer, int i2) {
        WelcomeStep(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OnboardingScreen(final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onComplete");
        Composer $composer2 = $composer.startRestartGroup(-1468811060);
        ComposerKt.sourceInformation($composer2, "C(OnboardingScreen)P(1)62@2628L30:OnboardingScreen.kt#lgtpdr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(providerRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1468811060, $dirty, -1, "com.openminis.app.ui.onboarding.OnboardingScreen (OnboardingScreen.kt:61)");
            }
            $composer2.startReplaceGroup(-239214092);
            ComposerKt.sourceInformation($composer2, "CC(remember):OnboardingScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState step$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            switch (OnboardingScreen$lambda$1(step$delegate)) {
                case 0:
                    $composer2.startReplaceGroup(-239212072);
                    ComposerKt.sourceInformation($composer2, "65@2712L12,65@2691L34");
                    $composer2.startReplaceGroup(-239211422);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OnboardingScreen.kt#9igjgp");
                    Object it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$$ExternalSyntheticLambda3
                            public final Object invoke() {
                                return OnboardingScreenKt.OnboardingScreen$lambda$4$lambda$3(step$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer2.endReplaceGroup();
                    WelcomeStep((Function0) it$iv2, $composer2, 6);
                    $composer2.endReplaceGroup();
                    break;
                case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                    $composer2.startReplaceGroup(-239210475);
                    ComposerKt.sourceInformation($composer2, "66@2800L12,66@2739L95");
                    $composer2.startReplaceGroup(-239208606);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OnboardingScreen.kt#9igjgp");
                    Object it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return OnboardingScreenKt.OnboardingScreen$lambda$6$lambda$5(step$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    ApiKeyStep(providerRepository, (Function0) it$iv3, function0, $composer2, ($dirty & 14) | 48 | (($dirty << 3) & 896));
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    $composer2.startReplaceGroup(-239206998);
                    ComposerKt.sourceInformation($composer2, "67@2848L84");
                    ModelSelectionStep(providerRepository, function0, $composer2, ($dirty & 14) | ($dirty & 112));
                    $composer2.endReplaceGroup();
                    break;
                default:
                    $composer2.startReplaceGroup(1174604332);
                    $composer2.endReplaceGroup();
                    break;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenKt.OnboardingScreen$lambda$7(providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final int OnboardingScreen$lambda$1(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    private static final void OnboardingScreen$lambda$2(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$4$lambda$3(MutableState $step$delegate) {
        OnboardingScreen$lambda$2($step$delegate, 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingScreen$lambda$6$lambda$5(MutableState $step$delegate) {
        OnboardingScreen$lambda$2($step$delegate, 2);
        return Unit.INSTANCE;
    }

    private static final void WelcomeStep(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-1748926718);
        ComposerKt.sourceInformation($composer2, "C(WelcomeStep)73@3004L1203:OnboardingScreen.kt#lgtpdr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1748926718, $dirty2, -1, "com.openminis.app.ui.onboarding.WelcomeStep (OnboardingScreen.kt:72)");
            }
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1231561947, "C77@3113L1088:OnboardingScreen.kt#lgtpdr");
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, centerHorizontally, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2043560288, "C82@3279L49,83@3368L10,87@3622L11,81@3257L404,89@3674L30,91@3739L52,92@3831L10,94@3937L11,90@3717L263,96@3993L30,97@4036L155:OnboardingScreen.kt#lgtpdr");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_welcome_title, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnBackground-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getHeadlineLarge(), $composer2, 196608, 0, 65498);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer2, 6);
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_welcome_subtitle, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, 0, 0, 65018);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), $composer2, 6);
            MinisButtonKt.MinisButton(function0, SizeKt.fillMaxWidth(Modifier.Companion, 0.6f), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingScreenKt.INSTANCE.m107getLambda1$app_githubDebug(), $composer2, ($dirty2 & 14) | 805306416, 508);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenKt.WelcomeStep$lambda$10(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ApiKeyStep(final ProviderRepository providerRepository, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1502447954);
        ComposerKt.sourceInformation($composer3, "C(ApiKeyStep)P(2)110@4367L51,111@4437L31,112@4486L34,114@4535L4341,114@4526L4350:OnboardingScreen.kt#lgtpdr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1502447954, $dirty2, -1, "com.openminis.app.ui.onboarding.ApiKeyStep (OnboardingScreen.kt:109)");
            }
            $composer3.startReplaceGroup(-256576493);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(ProviderType.anthropic, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState selectedType$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-256574273);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState apiKey$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-256572702);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState saved$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1900478211, true, new AnonymousClass1(providerRepository, selectedType$delegate, apiKey$delegate, saved$delegate, function1, function0), $composer3, 54), $composer2, 805306368, 511);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenKt.ApiKeyStep$lambda$20(providerRepository, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderType ApiKeyStep$lambda$12(MutableState<ProviderType> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ProviderType) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ApiKeyStep$lambda$13(MutableState<ProviderType> mutableState, ProviderType providerType) {
        mutableState.setValue(providerType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ApiKeyStep$lambda$15(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ApiKeyStep$lambda$16(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ApiKeyStep$lambda$18(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ApiKeyStep$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.onboarding.OnboardingScreenKt$ApiKeyStep$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingScreen.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $apiKey$delegate;
        final /* synthetic */ Function0<Unit> $onNext;
        final /* synthetic */ Function0<Unit> $onSkip;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ MutableState<Boolean> $saved$delegate;
        final /* synthetic */ MutableState<ProviderType> $selectedType$delegate;

        AnonymousClass1(ProviderRepository providerRepository, MutableState<ProviderType> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, Function0<Unit> function0, Function0<Unit> function1) {
            this.$providerRepository = providerRepository;
            this.$selectedType$delegate = mutableState;
            this.$apiKey$delegate = mutableState2;
            this.$saved$delegate = mutableState3;
            this.$onSkip = function0;
            this.$onNext = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C115@4556L4314:OnboardingScreen.kt#lgtpdr");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1900478211, $dirty, -1, "com.openminis.app.ui.onboarding.ApiKeyStep.<anonymous> (OnboardingScreen.kt:115)");
                }
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), Dp.constructor-impl(24));
                final ProviderRepository providerRepository = this.$providerRepository;
                final MutableState<ProviderType> mutableState = this.$selectedType$delegate;
                final MutableState<String> mutableState2 = this.$apiKey$delegate;
                final MutableState<Boolean> mutableState3 = this.$saved$delegate;
                Function0<Unit> function0 = this.$onSkip;
                Function0<Unit> function1 = this.$onNext;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv4;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv4;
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
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i2 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u248 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 35258391, "C122@4740L50,123@4830L10,127@5084L11,121@4718L405,129@5136L29,131@5200L53,132@5293L10,133@5354L11,130@5178L219,135@5410L30,138@5492L1172,163@6678L30,167@6805L30,168@6861L94,165@6722L335,173@7071L30,176@7154L967,197@8246L128,175@7115L1259,201@8388L27,203@8429L431:OnboardingScreen.kt#lgtpdr");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_provider_title, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnBackground-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), $composer, 196608, 0, 65498);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_provider_subtitle, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer, 6);
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                int $changed$iv = 54;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv2 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv5;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                int i4 = 0;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i5 = ((54 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u248_u24lambda_u242 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -2093136323, "C:OnboardingScreen.kt#lgtpdr");
                $composer.startReplaceGroup(625216134);
                ComposerKt.sourceInformation($composer, "*147@5970L51,148@6045L587,144@5841L791");
                Iterator it = CollectionsKt.listOf(new ProviderType[]{ProviderType.anthropic, ProviderType.gemini, ProviderType.openAI, ProviderType.openRouter}).iterator();
                while (true) {
                    int $changed$iv$iv$iv3 = $changed$iv$iv$iv2;
                    if (!it.hasNext()) {
                        break;
                    }
                    final ProviderType type = (ProviderType) it.next();
                    Iterator it2 = it;
                    final boolean isSelected = type == OnboardingScreenKt.ApiKeyStep$lambda$12(mutableState);
                    Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u248_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    int $changed$iv2 = $changed$iv;
                    $composer.startReplaceGroup(625225456);
                    ComposerKt.sourceInformation($composer, "CC(remember):OnboardingScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(type);
                    int i6 = i4;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ApiKeyStep$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return OnboardingScreenKt.AnonymousClass1.invoke$lambda$8$lambda$2$lambda$1$lambda$0(type, mutableState, mutableState2, mutableState3);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    CardKt.Card(ClickableKt.clickable-oSLSa3U$default(modifierWeight$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), (Shape) null, (CardColors) null, (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-2030858353, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ApiKeyStep$1$1$1$2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$Card, Composer $composer2, int $changed2) {
                            long j;
                            Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
                            ComposerKt.sourceInformation($composer2, "C149@6071L539:OnboardingScreen.kt#lgtpdr");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2030858353, $changed2, -1, "com.openminis.app.ui.onboarding.ApiKeyStep.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:149)");
                                }
                                String displayName = type.getDisplayName();
                                Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8));
                                long sp = TextUnitKt.getSp(12);
                                FontWeight bold = isSelected ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal();
                                if (isSelected) {
                                    $composer2.startReplaceGroup(-178138141);
                                    ComposerKt.sourceInformation($composer2, "154@6395L11");
                                    j = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(-178135995);
                                    ComposerKt.sourceInformation($composer2, "155@6462L11");
                                    j = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                                    $composer2.endReplaceGroup();
                                }
                                TextKt.Text--4IGK_g(displayName, modifier, j, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 3120, 3072, 122320);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 196608, 30);
                    $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                    it = it2;
                    $changed$iv = $changed$iv2;
                    i4 = i6;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                String strApiKeyStep$lambda$15 = OnboardingScreenKt.ApiKeyStep$lambda$15(mutableState2);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(693936700);
                ComposerKt.sourceInformation($composer, "CC(remember):OnboardingScreen.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ApiKeyStep$1$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenKt.AnonymousClass1.invoke$lambda$8$lambda$4$lambda$3(mutableState2, mutableState3, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strApiKeyStep$lambda$15, (Function1) it$iv2, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(85586029, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ApiKeyStep$1$1$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C168@6868L84,168@6863L90:OnboardingScreen.kt#lgtpdr");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(85586029, $changed2, -1, "com.openminis.app.ui.onboarding.ApiKeyStep.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:168)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_provider_api_key_label, new Object[]{OnboardingScreenKt.ApiKeyStep$lambda$12(mutableState).getDisplayName()}, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                boolean z = (StringsKt.isBlank(OnboardingScreenKt.ApiKeyStep$lambda$15(mutableState2)) || OnboardingScreenKt.ApiKeyStep$lambda$18(mutableState3)) ? false : true;
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(693948805);
                ComposerKt.sourceInformation($composer, "CC(remember):OnboardingScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(providerRepository);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ApiKeyStep$1$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return OnboardingScreenKt.AnonymousClass1.invoke$lambda$8$lambda$6$lambda$5(providerRepository, mutableState2, mutableState, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) it$iv3, modifierFillMaxWidth$default2, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-2010902667, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ApiKeyStep$1$1$5
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$MinisButton, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                        ComposerKt.sourceInformation($composer2, "C198@8269L90,198@8264L96:OnboardingScreen.kt#lgtpdr");
                        if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2010902667, $changed2, -1, "com.openminis.app.ui.onboarding.ApiKeyStep.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:198)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(OnboardingScreenKt.ApiKeyStep$lambda$18(mutableState3) ? R.string.onboarding_saved : R.string.onboarding_save_api_key, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 805306416, 504);
                SpacerKt.Spacer(ColumnScope.weight$default($this$invoke_u24lambda_u248, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0);
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv3 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i8 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -2090247712, "C207@8584L116,210@8717L129:OnboardingScreen.kt#lgtpdr");
                MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingScreenKt.INSTANCE.m108getLambda2$app_githubDebug(), $composer, 805306368, 510);
                MinisButtonKt.MinisButton(function1, (Modifier) null, OnboardingScreenKt.ApiKeyStep$lambda$18(mutableState3), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingScreenKt.INSTANCE.m109getLambda3$app_githubDebug(), $composer, 805306368, 506);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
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
        public static final Unit invoke$lambda$8$lambda$2$lambda$1$lambda$0(ProviderType $type, MutableState $selectedType$delegate, MutableState $apiKey$delegate, MutableState $saved$delegate) {
            OnboardingScreenKt.ApiKeyStep$lambda$13($selectedType$delegate, $type);
            OnboardingScreenKt.ApiKeyStep$lambda$16($apiKey$delegate, "");
            OnboardingScreenKt.ApiKeyStep$lambda$19($saved$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$4$lambda$3(MutableState $apiKey$delegate, MutableState $saved$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            OnboardingScreenKt.ApiKeyStep$lambda$16($apiKey$delegate, it);
            OnboardingScreenKt.ApiKeyStep$lambda$19($saved$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$6$lambda$5(ProviderRepository $providerRepository, MutableState $apiKey$delegate, MutableState $selectedType$delegate, MutableState $saved$delegate) {
            if (!StringsKt.isBlank(OnboardingScreenKt.ApiKeyStep$lambda$15($apiKey$delegate))) {
                ProviderInstance instance = new ProviderInstance(OnboardingScreenKt.ApiKeyStep$lambda$12($selectedType$delegate).name() + "_onboarding", OnboardingScreenKt.ApiKeyStep$lambda$12($selectedType$delegate).getDisplayName(), OnboardingScreenKt.ApiKeyStep$lambda$12($selectedType$delegate), ProviderCredential.apiKey, false, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8176, (DefaultConstructorMarker) null);
                $providerRepository.addInstance(instance);
                $providerRepository.saveApiKey(instance.getId(), StringsKt.trim(OnboardingScreenKt.ApiKeyStep$lambda$15($apiKey$delegate)).toString());
                for (LLMModel model : OnboardingScreenKt.ApiKeyStep$lambda$12($selectedType$delegate).getBuiltInModels()) {
                    $providerRepository.addEntry(new ModelEntry(instance.getId(), model, (ModelOverrides) null, false, false, (String) null, (Long) null, (Long) null, 252, (DefaultConstructorMarker) null));
                }
                OnboardingScreenKt.ApiKeyStep$lambda$19($saved$delegate, true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01ff  */
    private static final void ModelSelectionStep(final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Iterable iterable;
        boolean z;
        Composer $composer2;
        Object answer$iv$iv$iv;
        Composer $composer3 = $composer.startRestartGroup(-1671500828);
        ComposerKt.sourceInformation($composer3, "C(ModelSelectionStep)P(1)223@9044L16,224@9080L41,225@9159L31,239@9745L5991,239@9736L6000:OnboardingScreen.kt#lgtpdr");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1671500828, $dirty2, -1, "com.openminis.app.ui.onboarding.ModelSelectionStep (OnboardingScreen.kt:222)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(931357223);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateListOf();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            SnapshotStateList selected = (SnapshotStateList) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(931359741);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState searchText$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            Iterable $this$filter$iv = ModelSelectionStep$lambda$21(config$delegate).getInstances();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (((ProviderInstance) element$iv$iv).isEnabled()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(((ProviderInstance) item$iv$iv).getId());
            }
            Set enabledInstanceIds = CollectionsKt.toSet((List) destination$iv$iv2);
            Iterable $this$filter$iv2 = ModelSelectionStep$lambda$21(config$delegate).getModelEntries();
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                ModelEntry it = (ModelEntry) element$iv$iv2;
                if (enabledInstanceIds.contains(it.getProviderInstanceId()) && !it.isHidden()) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            Iterable allEntries = (List) destination$iv$iv3;
            if (StringsKt.isBlank(ModelSelectionStep$lambda$24(searchText$delegate))) {
                iterable = allEntries;
            } else {
                String q = ModelSelectionStep$lambda$24(searchText$delegate).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
                Iterable $this$filter$iv3 = allEntries;
                int $i$f$filter = 0;
                Collection destination$iv$iv4 = new ArrayList();
                Iterable $this$filterTo$iv$iv = $this$filter$iv3;
                int $i$f$filterTo = 0;
                for (Object element$iv$iv3 : $this$filterTo$iv$iv) {
                    ModelEntry it2 = (ModelEntry) element$iv$iv3;
                    Iterable $this$filter$iv4 = $this$filter$iv3;
                    String lowerCase = it2.getModel().getDisplayName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    int $i$f$filter2 = $i$f$filter;
                    Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                    int $i$f$filterTo2 = $i$f$filterTo;
                    if (StringsKt.contains$default(lowerCase, q, false, 2, (Object) null)) {
                        z = true;
                    } else {
                        String lowerCase2 = it2.getModel().getId().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (StringsKt.contains$default(lowerCase2, q, false, 2, (Object) null)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        destination$iv$iv4.add(element$iv$iv3);
                    }
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                    $i$f$filterTo = $i$f$filterTo2;
                    $this$filter$iv3 = $this$filter$iv4;
                    $i$f$filter = $i$f$filter2;
                }
                iterable = (List) destination$iv$iv4;
            }
            Iterable filteredEntries = iterable;
            Iterable $this$groupBy$iv = filteredEntries;
            Map destination$iv$iv5 = new LinkedHashMap();
            for (Object element$iv$iv4 : $this$groupBy$iv) {
                String providerInstanceId = ((ModelEntry) element$iv$iv4).getProviderInstanceId();
                Object value$iv$iv$iv = destination$iv$iv5.get(providerInstanceId);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv5.put(providerInstanceId, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv = (List) answer$iv$iv$iv;
                list$iv$iv.add(element$iv$iv4);
                $this$groupBy$iv = $this$groupBy$iv;
            }
            Function3 function3RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(638696947, true, new C00621(destination$iv$iv5, config$delegate, searchText$delegate, selected, function0, providerRepository), $composer3, 54);
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, function3RememberComposableLambda, $composer2, 805306368, 511);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenKt.ModelSelectionStep$lambda$31(providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig ModelSelectionStep$lambda$21(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelSelectionStep$lambda$24(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelSelectionStep$lambda$25(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnboardingScreen.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    static final class C00621 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ Map<String, List<ModelEntry>> $grouped;
        final /* synthetic */ Function0<Unit> $onComplete;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ MutableState<String> $searchText$delegate;
        final /* synthetic */ SnapshotStateList<String> $selected;

        /* JADX WARN: Multi-variable type inference failed */
        C00621(Map<String, ? extends List<ModelEntry>> map, State<ProviderConfig> state, MutableState<String> mutableState, SnapshotStateList<String> snapshotStateList, Function0<Unit> function0, ProviderRepository providerRepository) {
            this.$grouped = map;
            this.$config$delegate = state;
            this.$searchText$delegate = mutableState;
            this.$selected = snapshotStateList;
            this.$onComplete = function0;
            this.$providerRepository = providerRepository;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C240@9766L5964:OnboardingScreen.kt#lgtpdr");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(638696947, $dirty, -1, "com.openminis.app.ui.onboarding.ModelSelectionStep.<anonymous> (OnboardingScreen.kt:240)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                final Map<String, List<ModelEntry>> map = this.$grouped;
                final State<ProviderConfig> state = this.$config$delegate;
                final MutableState<String> mutableState = this.$searchText$delegate;
                final Collection collection = this.$selected;
                final Function0<Unit> function0 = this.$onComplete;
                final ProviderRepository providerRepository = this.$providerRepository;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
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
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i2 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u2414 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1188942284, "C246@9941L30,248@10006L55,249@10101L10,253@10355L11,247@9984L410,256@10429L58,257@10527L10,258@10588L11,255@10407L224,260@10644L30,264@10775L19,262@10688L341,271@11043L29,276@11226L3284,273@11086L3424,340@14524L29,342@14567L1153:OnboardingScreen.kt#lgtpdr");
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_select_models_title, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnBackground-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), $composer, 196608, 0, 65498);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_select_models_subtitle, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                String strModelSelectionStep$lambda$24 = OnboardingScreenKt.ModelSelectionStep$lambda$24(mutableState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                $composer.startReplaceGroup(-38332049);
                ComposerKt.sourceInformation($composer, "CC(remember):OnboardingScreen.kt#9igjgp");
                Object value$iv = $composer.rememberedValue();
                if (value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenKt.C00621.invoke$lambda$14$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strModelSelectionStep$lambda$24, (Function1) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$OnboardingScreenKt.INSTANCE.m110getLambda4$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, shapeRoundedCornerShape, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 6160312);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                Modifier modifierWeight$default = ColumnScope.weight$default($this$invoke_u24lambda_u2414, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
                $composer.startReplaceGroup(-38314352);
                ComposerKt.sourceInformation($composer, "CC(remember):OnboardingScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(map) | $composer.changed(state);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return OnboardingScreenKt.C00621.invoke$lambda$14$lambda$10$lambda$9(map, state, collection, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierWeight$default, (LazyListState) null, (PaddingValues) null, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 24576, 494);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16), 7, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv2 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i4 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1341769240, "C346@14746L120,350@14926L600,363@15599L107,349@14883L823:OnboardingScreen.kt#lgtpdr");
                MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingScreenKt.INSTANCE.m111getLambda5$app_githubDebug(), $composer, 805306368, 510);
                $composer.startReplaceGroup(1896385171);
                ComposerKt.sourceInformation($composer, "CC(remember):OnboardingScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(providerRepository) | $composer.changed(state) | $composer.changed(function0);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return OnboardingScreenKt.C00621.invoke$lambda$14$lambda$13$lambda$12$lambda$11(collection, providerRepository, function0, state);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) it$iv2, (Modifier) null, !collection.isEmpty(), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1674311417, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$1$3$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$MinisButton, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                        ComposerKt.sourceInformation($composer2, "C364@15626L61,364@15621L67:OnboardingScreen.kt#lgtpdr");
                        if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1674311417, $changed2, -1, "com.openminis.app.ui.onboarding.ModelSelectionStep.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:364)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_done_count, new Object[]{Integer.valueOf(collection.size())}, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 805306368, 506);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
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
        public static final Unit invoke$lambda$14$lambda$1$lambda$0(MutableState $searchText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            OnboardingScreenKt.ModelSelectionStep$lambda$25($searchText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$10$lambda$9(Map $grouped, State $config$delegate, final SnapshotStateList $selected, LazyListScope $this$LazyColumn) {
            Object next;
            ProviderInstance it;
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            for (Map.Entry entry : $grouped.entrySet()) {
                final String instanceId = (String) entry.getKey();
                final List entries = (List) entry.getValue();
                Iterator it2 = OnboardingScreenKt.ModelSelectionStep$lambda$21($config$delegate).getInstances().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    it = (ProviderInstance) next;
                } while (!Intrinsics.areEqual(it.getId(), instanceId));
                final ProviderInstance instance = (ProviderInstance) next;
                LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-2114958945, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$1$2$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        String label;
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C282@11532L10,283@11605L11,280@11417L308:OnboardingScreen.kt#lgtpdr");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1867057924, $changed, -1, "com.openminis.app.ui.onboarding.ModelSelectionStep.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:280)");
                            }
                            ProviderInstance providerInstance = instance;
                            if (providerInstance == null || (label = providerInstance.getLabel()) == null) {
                                label = instanceId;
                            }
                            TextKt.Text--4IGK_g(label, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 48, 0, 65528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }
                }), 3, (Object) null);
                final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return OnboardingScreenKt.C00621.invoke$lambda$14$lambda$10$lambda$9$lambda$3((ModelEntry) obj);
                    }
                };
                final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$invoke$lambda$14$lambda$10$lambda$9$$inlined$items$default$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return m125invoke((ModelEntry) p1);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final Void m125invoke(ModelEntry modelEntry) {
                        return null;
                    }
                };
                $this$LazyColumn.items(entries.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$invoke$lambda$14$lambda$10$lambda$9$$inlined$items$default$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return key$iv.invoke(entries.get(index));
                    }
                }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$invoke$lambda$14$lambda$10$lambda$9$$inlined$items$default$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return contentType$iv.invoke(entries.get(index));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$invoke$lambda$14$lambda$10$lambda$9$$inlined$items$default$4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                        invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$items, int it3, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        Function0 factory$iv$iv$iv2;
                        Function0 factory$iv$iv$iv3;
                        ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed($this$items) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer.changed(it3) ? 32 : 16;
                        }
                        if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                        }
                        int i = $dirty & 14;
                        final ModelEntry entry2 = (ModelEntry) entries.get(it3);
                        $composer.startReplaceGroup(1752368685);
                        ComposerKt.sourceInformation($composer, "C*295@12207L200,292@12042L2370,335@14437L19:OnboardingScreen.kt#lgtpdr");
                        final boolean isSelected = $selected.contains(entry2.getId());
                        int selectionIndex = $selected.indexOf(entry2.getId());
                        boolean canSelect = $selected.size() < 3 || isSelected;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(56537505);
                        ComposerKt.sourceInformation($composer, "CC(remember):OnboardingScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(isSelected) | $composer.changedInstance(entry2);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            final SnapshotStateList snapshotStateList = $selected;
                            Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingScreenKt$ModelSelectionStep$1$1$2$1$3$1$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m124invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m124invoke() {
                                    if (!isSelected) {
                                        if (snapshotStateList.size() < 3) {
                                            snapshotStateList.add(entry2.getId());
                                            return;
                                        }
                                        return;
                                    }
                                    snapshotStateList.remove(entry2.getId());
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, canSelect, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 14, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(8));
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                        Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv4;
                            $composer.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv4;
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
                        int i2 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i3 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2414_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, 1490908259, "C325@13859L29,326@13917L469:OnboardingScreen.kt#lgtpdr");
                        if (isSelected) {
                            $composer.startReplaceGroup(1490894897);
                            ComposerKt.sourceInformation($composer, "307@12907L11,303@12668L761");
                            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), (Shape) null, 2, (Object) null);
                            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv2 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                factory$iv$iv$iv3 = factory$iv$iv$iv5;
                                $composer.createNode(factory$iv$iv$iv3);
                            } else {
                                factory$iv$iv$iv3 = factory$iv$iv$iv5;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            int i5 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -2092458485, "C312@13207L11,310@13074L321:OnboardingScreen.kt#lgtpdr");
                            TextKt.Text--4IGK_g(String.valueOf(selectionIndex + 1), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnPrimary-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(1491704989);
                            ComposerKt.sourceInformation($composer, "322@13738L11,318@13499L301");
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer, 0);
                            $composer.endReplaceGroup();
                        }
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u2414_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                        Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $i$f$Column = $changed$iv$iv3 << 6;
                        int $changed$iv$iv$iv3 = ($i$f$Column & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv6;
                            $composer.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv6;
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i7 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -2091548418, "C327@14042L10,327@13990L74,330@14213L10,331@14293L11,328@14097L259:OnboardingScreen.kt#lgtpdr");
                        TextKt.Text--4IGK_g(entry2.getModel().getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65534);
                        TextKt.Text--4IGK_g(entry2.getModel().getId(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer, 0, 7);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$14$lambda$10$lambda$9$lambda$3(ModelEntry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$12$lambda$11(SnapshotStateList $selected, ProviderRepository $providerRepository, Function0 $onComplete, State $config$delegate) {
            if (!((Collection) $selected).isEmpty()) {
                ModelGroup group = new ModelGroup((String) null, "Default Models", (List) null, (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 253, (DefaultConstructorMarker) null);
                group.getMemberEntryIds().addAll((Collection) $selected);
                $providerRepository.addGroup(group);
                if (OnboardingScreenKt.ModelSelectionStep$lambda$21($config$delegate).getDefaultPrimaryGroupId() == null) {
                    $providerRepository.setDefaultPrimaryGroupId(group.getId());
                }
            }
            $onComplete.invoke();
            return Unit.INSTANCE;
        }
    }
}
