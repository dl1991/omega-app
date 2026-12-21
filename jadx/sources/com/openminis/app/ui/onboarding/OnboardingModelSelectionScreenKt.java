package com.openminis.app.ui.onboarding;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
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
import androidx.compose.ui.window.PopupProperties;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: OnboardingModelSelectionScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aH\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\f\u001aj\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001bX\u008a\u008e\u0002"}, d2 = {"OnboardingModelSelectionScreen", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "onAddCustomModel", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "instanceId", "(Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ModelFetchFailure", "detail", "instances", "", "Lkotlin/Pair;", "onRetry", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "searchText", "fetching", "", "fetchAttempted", "failureDetail", "pickerOpen"}, k = 2, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
public final class OnboardingModelSelectionScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelFetchFailure$lambda$38(String str, List list, Function0 function0, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ModelFetchFailure(str, list, function0, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingModelSelectionScreen$lambda$27(ProviderRepository providerRepository, Function0 function0, Function1 function1, int i, int i2, Composer composer, int i3) {
        OnboardingModelSelectionScreen(providerRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingModelSelectionScreen$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0408  */
    public static final void OnboardingModelSelectionScreen(final ProviderRepository providerRepository, final Function0<Unit> function0, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function2;
        Function1<? super String, Unit> function3;
        String timeoutText;
        boolean z;
        Iterable iterable;
        boolean z2;
        Composer $composer2;
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-922517997);
        ComposerKt.sourceInformation($composer3, "C(OnboardingModelSelectionScreen)P(2,1)71@3177L2,73@3229L16,74@3265L41,75@3329L31,87@3899L34,88@3977L25,88@3960L42,91@4205L33,91@4188L50,92@4255L24,93@4302L129,136@6166L730,136@6145L751,161@7246L601,176@7855L6610,160@7219L7246:OnboardingModelSelectionScreen.kt#lgtpdr");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function2 = function1;
        } else if (($changed & 384) == 0) {
            function2 = function1;
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        } else {
            function2 = function1;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function3 = function2;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(-1990366597);
                ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$1$lambda$0((String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function3 = (Function1) it$iv;
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-922517997, $dirty2, -1, "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreen (OnboardingModelSelectionScreen.kt:72)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-1990363742);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateListOf();
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            SnapshotStateList selected = (SnapshotStateList) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1990361704);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState searchText$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            Iterable $this$filter$iv = OnboardingModelSelectionScreen$lambda$2(config$delegate).getInstances();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                if (((ProviderInstance) element$iv$iv).isEnabled()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List enabledInstances = (List) destination$iv$iv;
            List $this$map$iv = enabledInstances;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv2.add(((ProviderInstance) item$iv$iv).getId());
            }
            Set enabledInstanceIds = CollectionsKt.toSet((List) destination$iv$iv2);
            Iterable $this$filter$iv2 = OnboardingModelSelectionScreen$lambda$2(config$delegate).getModelEntries();
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                ModelEntry it = (ModelEntry) element$iv$iv2;
                if (enabledInstanceIds.contains(it.getProviderInstanceId()) && !it.isHidden()) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            List allEntries = (List) destination$iv$iv3;
            $composer3.startReplaceGroup(-1990343461);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState fetching$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(-1990340974);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$14$lambda$13();
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer3.endReplaceGroup();
            MutableState fetchAttempted$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv5, $composer3, 48);
            Object[] objArr2 = new Object[0];
            $composer3.startReplaceGroup(-1990333670);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$18$lambda$17();
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer3.endReplaceGroup();
            MutableState failureDetail$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) it$iv6, $composer3, 48);
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.Companion.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            String timeoutText2 = StringResources_androidKt.stringResource(R.string.onboarding_models_fetch_timeout, new Object[]{20}, $composer3, 0);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1990270221);
            ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(fetchAttempted$delegate) | $composer3.changedInstance(allEntries) | $composer3.changedInstance(providerRepository) | $composer3.changed(failureDetail$delegate) | $composer3.changedInstance(enabledInstanceIds) | $composer3.changedInstance(scope) | $composer3.changed(timeoutText2) | $composer3.changedInstance(enabledInstances);
            Object value$iv7 = $composer3.rememberedValue();
            if (invalid$iv || value$iv7 == Composer.Companion.getEmpty()) {
                timeoutText = timeoutText2;
                z = false;
                value$iv7 = new OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$2$1(allEntries, enabledInstances, providerRepository, fetchAttempted$delegate, enabledInstanceIds, scope, fetching$delegate, failureDetail$delegate, timeoutText, null);
                $composer3.updateRememberedValue(value$iv7);
            } else {
                timeoutText = timeoutText2;
                z = false;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) value$iv7, $composer3, 6);
            if (StringsKt.isBlank(OnboardingModelSelectionScreen$lambda$5(searchText$delegate))) {
                iterable = allEntries;
            } else {
                String q = OnboardingModelSelectionScreen$lambda$5(searchText$delegate).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
                List $this$filter$iv3 = allEntries;
                int $i$f$filter = 0;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv3) {
                    ModelEntry it2 = (ModelEntry) element$iv$iv3;
                    String lowerCase = it2.getModel().getDisplayName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    Iterable $this$filter$iv4 = $this$filter$iv3;
                    int $i$f$filter2 = $i$f$filter;
                    if (StringsKt.contains$default(lowerCase, q, z, 2, (Object) null)) {
                        z2 = true;
                    } else {
                        String lowerCase2 = it2.getModel().getId().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (StringsKt.contains$default(lowerCase2, q, z, 2, (Object) null)) {
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                    }
                    if (z2) {
                        destination$iv$iv4.add(element$iv$iv3);
                    }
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
            }
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(2020394711, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C164@7413L217,169@7658L164,162@7276L561:OnboardingModelSelectionScreen.kt#lgtpdr");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2020394711, $changed2, -1, "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreen.<anonymous> (OnboardingModelSelectionScreen.kt:162)");
                        }
                        Function2<Composer, Integer, Unit> function2M101getLambda1$app_githubDebug = ComposableSingletons$OnboardingModelSelectionScreenKt.INSTANCE.m101getLambda1$app_githubDebug();
                        final Function0<Unit> function4 = function0;
                        Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1224802781, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen.3.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C165@7435L177:OnboardingModelSelectionScreen.kt#lgtpdr");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1224802781, $changed3, -1, "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreen.<anonymous>.<anonymous> (OnboardingModelSelectionScreen.kt:165)");
                                    }
                                    IconButtonKt.IconButton(function4, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingModelSelectionScreenKt.INSTANCE.m102getLambda2$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54);
                        final Function0<Unit> function5 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M101getLambda1$app_githubDebug, (Modifier) null, function2RememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(385495508, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen.3.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope $this$OmegaAppBar, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$OmegaAppBar, "$this$OmegaAppBar");
                                ComposerKt.sourceInformation($composer5, "C170@7680L124:OnboardingModelSelectionScreen.kt#lgtpdr");
                                if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(385495508, $changed3, -1, "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreen.<anonymous>.<anonymous> (OnboardingModelSelectionScreen.kt:170)");
                                    }
                                    MinisButtonKt.MinisTextButton(function5, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingModelSelectionScreenKt.INSTANCE.m103getLambda3$app_githubDebug(), $composer5, 805306368, 510);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), 0.0f, (WindowInsets) null, (TopAppBarColors) null, (TopAppBarScrollBehavior) null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1274366814, true, new AnonymousClass4(allEntries, enabledInstances, providerRepository, fetchAttempted$delegate, failureDetail$delegate, enabledInstanceIds, scope, timeoutText, function3, destination$iv$iv5, config$delegate, selected, function0, searchText$delegate, fetching$delegate), $composer2, 54), $composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$27(providerRepository, function0, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig OnboardingModelSelectionScreen$lambda$2(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OnboardingModelSelectionScreen$lambda$5(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OnboardingModelSelectionScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OnboardingModelSelectionScreen$lambda$11(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OnboardingModelSelectionScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OnboardingModelSelectionScreen$lambda$14$lambda$13() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OnboardingModelSelectionScreen$lambda$15(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void OnboardingModelSelectionScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OnboardingModelSelectionScreen$lambda$18$lambda$17() {
        return SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OnboardingModelSelectionScreen$lambda$19(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OnboardingModelSelectionScreen$visibleEntryCount(ProviderRepository $providerRepository, Set<String> set) {
        Iterable $this$count$iv = ((ProviderConfig) $providerRepository.getConfig().getValue()).getModelEntries();
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            ModelEntry it = (ModelEntry) element$iv;
            if ((set.contains(it.getProviderInstanceId()) && !it.isHidden()) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    public static final void OnboardingModelSelectionScreen$runBoundedFetch(ProviderRepository $providerRepository, Set<String> set, CoroutineScope scope, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, String timeoutText) {
        boolean z;
        boolean z2;
        if (OnboardingModelSelectionScreen$lambda$11(mutableState)) {
            return;
        }
        ProviderConfig current = (ProviderConfig) $providerRepository.getConfig().getValue();
        Iterable $this$filter$iv = current.getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance inst = (ProviderInstance) element$iv$iv;
            if (inst.isEnabled()) {
                Iterable $this$none$iv = current.getModelEntries();
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    Iterator it = $this$none$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            ModelEntry it2 = (ModelEntry) element$iv;
                            if (Intrinsics.areEqual(it2.getProviderInstanceId(), inst.getId()) && !it2.isHidden()) {
                                z2 = false;
                                break;
                            }
                        } else {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = true;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List targets = (List) destination$iv$iv;
        OnboardingModelSelectionScreen$lambda$16(mutableState2, true);
        mutableState3.setValue(null);
        if (targets.isEmpty()) {
            if (OnboardingModelSelectionScreen$visibleEntryCount($providerRepository, set) != 0) {
                return;
            }
            mutableState3.setValue("");
        } else {
            OnboardingModelSelectionScreen$lambda$12(mutableState, true);
            BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$runBoundedFetch$1(targets, $providerRepository, timeoutText, mutableState3, mutableState, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingModelSelectionScreen.kt */
    @Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ List<ModelEntry> $allEntries;
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ Set<String> $enabledInstanceIds;
        final /* synthetic */ List<ProviderInstance> $enabledInstances;
        final /* synthetic */ MutableState<String> $failureDetail$delegate;
        final /* synthetic */ MutableState<Boolean> $fetchAttempted$delegate;
        final /* synthetic */ MutableState<Boolean> $fetching$delegate;
        final /* synthetic */ Map<String, List<ModelEntry>> $grouped;
        final /* synthetic */ Function1<String, Unit> $onAddCustomModel;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $searchText$delegate;
        final /* synthetic */ SnapshotStateList<String> $selected;
        final /* synthetic */ String $timeoutText;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(List<ModelEntry> list, List<ProviderInstance> list2, ProviderRepository providerRepository, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Set<String> set, CoroutineScope coroutineScope, String str, Function1<? super String, Unit> function1, Map<String, ? extends List<ModelEntry>> map, State<ProviderConfig> state, SnapshotStateList<String> snapshotStateList, Function0<Unit> function0, MutableState<String> mutableState3, MutableState<Boolean> mutableState4) {
            this.$allEntries = list;
            this.$enabledInstances = list2;
            this.$providerRepository = providerRepository;
            this.$fetchAttempted$delegate = mutableState;
            this.$failureDetail$delegate = mutableState2;
            this.$enabledInstanceIds = set;
            this.$scope = coroutineScope;
            this.$timeoutText = str;
            this.$onAddCustomModel = function1;
            this.$grouped = map;
            this.$config$delegate = state;
            this.$selected = snapshotStateList;
            this.$onBack = function0;
            this.$searchText$delegate = mutableState3;
            this.$fetching$delegate = mutableState4;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            final State<ProviderConfig> state;
            final SnapshotStateList snapshotStateList;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C177@7876L6583:OnboardingModelSelectionScreen.kt#lgtpdr");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1274366814, $dirty, -1, "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreen.<anonymous> (OnboardingModelSelectionScreen.kt:177)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                List<ModelEntry> list = this.$allEntries;
                Iterable iterable = this.$enabledInstances;
                final ProviderRepository providerRepository = this.$providerRepository;
                final MutableState<Boolean> mutableState = this.$fetchAttempted$delegate;
                final MutableState<String> mutableState2 = this.$failureDetail$delegate;
                final Set<String> set = this.$enabledInstanceIds;
                final CoroutineScope coroutineScope = this.$scope;
                final String str = this.$timeoutText;
                Function1<String, Unit> function1 = this.$onAddCustomModel;
                final Map<String, List<ModelEntry>> map = this.$grouped;
                State<ProviderConfig> state2 = this.$config$delegate;
                SnapshotStateList snapshotStateList2 = this.$selected;
                final Function0<Unit> function0 = this.$onBack;
                final MutableState<String> mutableState3 = this.$searchText$delegate;
                final MutableState<Boolean> mutableState4 = this.$fetching$delegate;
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
                ColumnScope $this$invoke_u24lambda_u2418 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1155841902, "C184@8073L58,185@8171L10,186@8232L11,183@8051L224,188@8288L30,192@8419L19,190@8332L341,199@8687L29,294@13599L29,297@13681L486,312@14350L99,296@13642L807:OnboardingModelSelectionScreen.kt#lgtpdr");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_select_models_subtitle, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                String strOnboardingModelSelectionScreen$lambda$5 = OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$5(mutableState3);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                $composer.startReplaceGroup(-1625277366);
                ComposerKt.sourceInformation($composer, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return OnboardingModelSelectionScreenKt.AnonymousClass4.invoke$lambda$18$lambda$1$lambda$0(mutableState3, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strOnboardingModelSelectionScreen$lambda$5, (Function1) it$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$OnboardingModelSelectionScreenKt.INSTANCE.m104getLambda4$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, shapeRoundedCornerShape, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 6160312);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                if (list.isEmpty() && !OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$11(mutableState4) && OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$19(mutableState2) != null) {
                    $composer.startReplaceGroup(1156392244);
                    ComposerKt.sourceInformation($composer, "205@8991L21,202@8812L343");
                    String strOnboardingModelSelectionScreen$lambda$19 = OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$19(mutableState2);
                    if (strOnboardingModelSelectionScreen$lambda$19 == null) {
                        strOnboardingModelSelectionScreen$lambda$19 = "";
                    }
                    Iterable $this$map$iv = iterable;
                    int $i$f$map = 0;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ProviderInstance it = (ProviderInstance) item$iv$iv;
                        destination$iv$iv.add(TuplesKt.to(it.getId(), it.getLabel()));
                        $this$map$iv = $this$map$iv;
                        $i$f$map = $i$f$map;
                    }
                    ArrayList arrayList = (List) destination$iv$iv;
                    $composer.startReplaceGroup(-1625259060);
                    ComposerKt.sourceInformation($composer, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(providerRepository) | $composer.changed(mutableState) | $composer.changed(mutableState2) | $composer.changedInstance(set) | $composer.changedInstance(coroutineScope) | $composer.changed(str);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return OnboardingModelSelectionScreenKt.AnonymousClass4.invoke$lambda$18$lambda$4$lambda$3(providerRepository, set, coroutineScope, mutableState4, mutableState, mutableState2, str);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    OnboardingModelSelectionScreenKt.ModelFetchFailure(strOnboardingModelSelectionScreen$lambda$19, arrayList, (Function0) it$iv2, function1, SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$invoke_u24lambda_u2418, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), $composer, 0, 0);
                    $composer.endReplaceGroup();
                    snapshotStateList = snapshotStateList2;
                    state = state2;
                } else {
                    providerRepository = providerRepository;
                    if (list.isEmpty()) {
                        $composer.startReplaceGroup(1156807458);
                        ComposerKt.sourceInformation($composer, "210@9219L713");
                        Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$invoke_u24lambda_u2418, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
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
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i4 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1293899439, "C216@9438L476:OnboardingModelSelectionScreen.kt#lgtpdr");
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv$iv = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv3 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                        Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i6 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 396170397, "C217@9523L27,218@9575L29,220@9663L50,221@9765L10,222@9837L11,219@9629L263:OnboardingModelSelectionScreen.kt#lgtpdr");
                        ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w((Modifier) null, 0L, 0.0f, 0L, 0, $composer, 0, 31);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_loading_models, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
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
                        $composer.endReplaceGroup();
                        snapshotStateList = snapshotStateList2;
                        state = state2;
                    } else {
                        $composer.startReplaceGroup(1157641978);
                        ComposerKt.sourceInformation($composer, "230@10122L3449,227@9970L3601");
                        Modifier modifierWeight$default = ColumnScope.weight$default($this$invoke_u24lambda_u2418, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
                        $composer.startReplaceGroup(-1625219440);
                        ComposerKt.sourceInformation($composer, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                        state = state2;
                        boolean invalid$iv2 = $composer.changedInstance(map) | $composer.changed(state);
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                            snapshotStateList = snapshotStateList2;
                            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$$ExternalSyntheticLambda3
                                public final Object invoke(Object obj) {
                                    return OnboardingModelSelectionScreenKt.AnonymousClass4.invoke$lambda$18$lambda$15$lambda$14(map, state, snapshotStateList, (LazyListScope) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        } else {
                            snapshotStateList = snapshotStateList2;
                        }
                        $composer.endReplaceGroup();
                        LazyDslKt.LazyColumn(modifierWeight$default, (LazyListState) null, (PaddingValues) null, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv3, $composer, 24576, 494);
                        $composer.endReplaceGroup();
                    }
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                boolean z = !((Collection) snapshotStateList).isEmpty();
                Modifier modifier = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(16), 7, (Object) null);
                $composer.startReplaceGroup(-1625108515);
                ComposerKt.sourceInformation($composer, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                boolean invalid$iv3 = $composer.changedInstance(providerRepository) | $composer.changed(state) | $composer.changed(function0);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return OnboardingModelSelectionScreenKt.AnonymousClass4.invoke$lambda$18$lambda$17$lambda$16(snapshotStateList, providerRepository, function0, state);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) it$iv4, modifier, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1563679462, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$1$7
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$MinisButton, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                        ComposerKt.sourceInformation($composer2, "C313@14373L61,313@14368L67:OnboardingModelSelectionScreen.kt#lgtpdr");
                        if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1563679462, $changed2, -1, "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreen.<anonymous>.<anonymous>.<anonymous> (OnboardingModelSelectionScreen.kt:313)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.onboarding_done_count, new Object[]{Integer.valueOf(snapshotStateList.size())}, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 805306416, 504);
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
        public static final Unit invoke$lambda$18$lambda$1$lambda$0(MutableState $searchText$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$6($searchText$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$4$lambda$3(ProviderRepository $providerRepository, Set $enabledInstanceIds, CoroutineScope $scope, MutableState $fetching$delegate, MutableState $fetchAttempted$delegate, MutableState $failureDetail$delegate, String $timeoutText) {
            OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$runBoundedFetch($providerRepository, $enabledInstanceIds, $scope, $fetching$delegate, $fetchAttempted$delegate, $failureDetail$delegate, $timeoutText);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$15$lambda$14(Map $grouped, State $config$delegate, final SnapshotStateList $selected, LazyListScope $this$LazyColumn) {
            Object next;
            ProviderInstance it;
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            for (Map.Entry entry : $grouped.entrySet()) {
                final String instanceId = (String) entry.getKey();
                final List entries = (List) entry.getValue();
                Iterator it2 = OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$2($config$delegate).getInstances().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    it = (ProviderInstance) next;
                } while (!Intrinsics.areEqual(it.getId(), instanceId));
                final ProviderInstance instance = (ProviderInstance) next;
                LazyListScope.item$default($this$LazyColumn, "header_" + instanceId, (Object) null, ComposableLambdaKt.composableLambdaInstance(-990335324, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$1$5$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        String label;
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C236@10480L10,237@10557L11,234@10357L328:OnboardingModelSelectionScreen.kt#lgtpdr");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-349086719, $changed, -1, "com.openminis.app.ui.onboarding.OnboardingModelSelectionScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingModelSelectionScreen.kt:234)");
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
                }), 2, (Object) null);
                final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return OnboardingModelSelectionScreenKt.AnonymousClass4.invoke$lambda$18$lambda$15$lambda$14$lambda$8((ModelEntry) obj);
                    }
                };
                final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$invoke$lambda$18$lambda$15$lambda$14$$inlined$items$default$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return m118invoke((ModelEntry) p1);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final Void m118invoke(ModelEntry modelEntry) {
                        return null;
                    }
                };
                $this$LazyColumn.items(entries.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$invoke$lambda$18$lambda$15$lambda$14$$inlined$items$default$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return key$iv.invoke(entries.get(index));
                    }
                }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$invoke$lambda$18$lambda$15$lambda$14$$inlined$items$default$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return contentType$iv.invoke(entries.get(index));
                    }
                }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$invoke$lambda$18$lambda$15$lambda$14$$inlined$items$default$4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                        invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$items, int it3, Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        long j;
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
                        $composer.startReplaceGroup(1749058437);
                        ComposerKt.sourceInformation($composer, "C*249@11203L212,246@11026L2431,288@13486L19:OnboardingModelSelectionScreen.kt#lgtpdr");
                        final boolean isSelected = $selected.contains(entry2.getId());
                        int selectionIndex = $selected.indexOf(entry2.getId());
                        boolean canSelect = $selected.size() < 3 || isSelected;
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(-1883231224);
                        ComposerKt.sourceInformation($composer, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(isSelected) | $composer.changedInstance(entry2);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            final SnapshotStateList snapshotStateList = $selected;
                            Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$OnboardingModelSelectionScreen$4$1$5$1$3$1$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m117invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m117invoke() {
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
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, canSelect, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 14, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(10));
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
                        RowScope $this$invoke_u24lambda_u2418_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413_u24lambda_u2412 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -397305800, "C256@11643L1073,275@12749L29,276@12811L616:OnboardingModelSelectionScreen.kt#lgtpdr");
                        Modifier modifierClip = ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26)), RoundedCornerShapeKt.getCircleShape());
                        if (isSelected) {
                            $composer.startReplaceGroup(-844092102);
                            ComposerKt.sourceInformation($composer, "261@11943L11");
                            long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
                            $composer.endReplaceGroup();
                            j = j2;
                        } else {
                            $composer.startReplaceGroup(-844089439);
                            ComposerKt.sourceInformation($composer, "262@12026L11");
                            long j3 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU();
                            $composer.endReplaceGroup();
                            j = j3;
                        }
                        Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(modifierClip, j, (Shape) null, 2, (Object) null);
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
                        int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i5 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 974591288, "C:OnboardingModelSelectionScreen.kt#lgtpdr");
                        $composer.startReplaceGroup(-1631129557);
                        ComposerKt.sourceInformation($composer, "269@12440L11,267@12299L345");
                        if (isSelected) {
                            TextKt.Text--4IGK_g(String.valueOf(selectionIndex + 1), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnPrimary-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131026);
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u2418_u24lambda_u2415_u24lambda_u2414_u24lambda_u2413_u24lambda_u2412, Modifier.Companion, 1.0f, false, 2, (Object) null);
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
                        int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i7 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 975235096, "C279@13021L10,277@12888L193,283@13242L10,284@13326L11,281@13118L275:OnboardingModelSelectionScreen.kt#lgtpdr");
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
        public static final Object invoke$lambda$18$lambda$15$lambda$14$lambda$8(ModelEntry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$16(SnapshotStateList $selected, ProviderRepository $providerRepository, Function0 $onBack, State $config$delegate) {
            if (!((Collection) $selected).isEmpty()) {
                ModelGroup group = new ModelGroup((String) null, "Default Models", (List) null, (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 253, (DefaultConstructorMarker) null);
                group.getMemberEntryIds().addAll((Collection) $selected);
                $providerRepository.addGroup(group);
                if (OnboardingModelSelectionScreenKt.OnboardingModelSelectionScreen$lambda$2($config$delegate).getDefaultPrimaryGroupId() == null) {
                    $providerRepository.setDefaultPrimaryGroupId(group.getId());
                }
            }
            $onBack.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x0437  */
    /* JADX WARN: Code duplicated, block: B:108:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:110:0x0528  */
    /* JADX WARN: Code duplicated, block: B:113:0x0534  */
    /* JADX WARN: Code duplicated, block: B:114:0x053a  */
    /* JADX WARN: Code duplicated, block: B:125:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:126:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:137:0x0673  */
    /* JADX WARN: Code duplicated, block: B:138:0x0681  */
    /* JADX WARN: Code duplicated, block: B:140:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:143:0x0711  */
    public static final void ModelFetchFailure(final String detail, final List<Pair<String, String>> list, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Function0 factory$iv$iv$iv;
        Modifier modifier$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2;
        String str;
        int i2;
        Composer $composer3;
        Composer $composer4;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        boolean z;
        boolean invalid$iv;
        Object value$iv;
        final MutableState pickerOpen$delegate;
        final Function1<? super String, Unit> function2;
        Object value$iv2;
        Composer $composer5 = $composer.startRestartGroup(786420829);
        ComposerKt.sourceInformation($composer5, "C(ModelFetchFailure)P(!2,4,3)335@15151L34,336@15190L2043:OnboardingModelSelectionScreen.kt#lgtpdr");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer5.changed(detail) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer5.changedInstance(list) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer5.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer5.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty |= $composer5.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer5.getSkipping()) {
            $composer5.skipToGroupEnd();
            modifier3 = modifier2;
            $composer4 = $composer5;
        } else {
            modifier3 = i3 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(786420829, $dirty2, -1, "com.openminis.app.ui.onboarding.ModelFetchFailure (OnboardingModelSelectionScreen.kt:334)");
            }
            $composer5.startReplaceGroup(-165112788);
            ComposerKt.sourceInformation($composer5, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
            Object it$iv = $composer5.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer5.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            MutableState mutableState = (MutableState) it$iv;
            $composer5.endReplaceGroup();
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            int $changed$iv = (($dirty2 >> 12) & 14) | 48;
            Modifier modifier$iv = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                $composer5.createNode(factory$iv$iv$iv4);
            } else {
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i5 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, 138647085, "C337@15262L1965:OnboardingModelSelectionScreen.kt#lgtpdr");
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv$iv2 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(24), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, centerHorizontally, $composer5, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifier$iv$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv5;
                $composer5.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv5;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                modifier$iv$iv = modifier$iv$iv2;
                localMap$iv$iv = localMap$iv$iv3;
            } else {
                modifier$iv$iv = modifier$iv$iv2;
                localMap$iv$iv = localMap$iv$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i7 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -1131174475, "C341@15434L55,344@15572L10,342@15502L152,357@16076L30,358@16119L117:OnboardingModelSelectionScreen.kt#lgtpdr");
                String headline = StringResources_androidKt.stringResource(R.string.onboarding_models_fetch_failed, $composer5, 0);
                TextKt.Text--4IGK_g(headline, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getTitleSmall(), $composer5, 0, 0, 65022);
                $composer5.startReplaceGroup(1348990356);
                ComposerKt.sourceInformation($composer5, "348@15732L29,351@15854L10,352@15918L11,349@15778L271");
                if (!StringsKt.isBlank(detail) || Intrinsics.areEqual(detail, headline)) {
                    $composer2 = $composer5;
                    str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    i2 = 0;
                } else {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer5, 6);
                    $composer2 = $composer5;
                    i2 = 0;
                    str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    TextKt.Text--4IGK_g(detail, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 6, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getBodySmall(), $composer2, $dirty2 & 14, 3072, 56826);
                }
                $composer2.endReplaceGroup();
                $composer3 = $composer2;
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
                MinisButtonKt.MinisButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingModelSelectionScreenKt.INSTANCE.m105getLambda5$app_githubDebug(), $composer3, (($dirty2 >> 6) & 14) | 805306368, 510);
                $composer3.startReplaceGroup(1349009552);
                ComposerKt.sourceInformation($composer3, "362@16295L29,363@16341L862");
                if (list.isEmpty()) {
                    $composer4 = $composer5;
                } else {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                    int $changed$iv2 = i2;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier modifier$iv2 = Modifier.Companion;
                    Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv3 = ($changed$iv2 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str);
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i2));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $i$f$Box = $changed$iv$iv3 << 6;
                    int $changed$iv$iv$iv3 = ($i$f$Box & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv3 = factory$iv$iv$iv2;
                        $composer3.createNode(factory$iv$iv$iv3);
                    } else {
                        factory$iv$iv$iv3 = factory$iv$iv$iv2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i9 = (($changed$iv2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1828175254, "C364@16393L137,364@16367L274,369@16717L22,369@16741L444,369@16662L523:OnboardingModelSelectionScreen.kt#lgtpdr");
                    $composer3.startReplaceGroup(356668752);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                    $composer4 = $composer5;
                    boolean zChangedInstance = $composer4.changedInstance(list);
                    if (($dirty2 & 7168) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = zChangedInstance | z;
                    Object it$iv2 = $composer3.rememberedValue();
                    if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        pickerOpen$delegate = mutableState;
                        function2 = function1;
                        value$iv = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda4
                            public final Object invoke() {
                                return OnboardingModelSelectionScreenKt.ModelFetchFailure$lambda$37$lambda$36$lambda$35$lambda$32$lambda$31(list, function2, pickerOpen$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv2;
                        pickerOpen$delegate = mutableState;
                        function2 = function1;
                    }
                    $composer3.endReplaceGroup();
                    MinisButtonKt.MinisTextButton((Function0) value$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingModelSelectionScreenKt.INSTANCE.m106getLambda6$app_githubDebug(), $composer3, 805306368, 510);
                    boolean zModelFetchFailure$lambda$29 = ModelFetchFailure$lambda$29(pickerOpen$delegate);
                    $composer3.startReplaceGroup(356679005);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                    value$iv2 = $composer3.rememberedValue();
                    if (value$iv2 == Composer.Companion.getEmpty()) {
                        value$iv2 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return OnboardingModelSelectionScreenKt.ModelFetchFailure$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33(pickerOpen$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    }
                    $composer3.endReplaceGroup();
                    AndroidMenu_androidKt.DropdownMenu-IlH_yew(zModelFetchFailure$lambda$29, (Function0) value$iv2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1045027452, true, new OnboardingModelSelectionScreenKt$ModelFetchFailure$1$1$1$3(list, function2, pickerOpen$delegate), $composer3, 54), $composer3, 48, 48, 2044);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                r14.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r14);
                ComposerKt.sourceInformationMarkerEnd((Composer) r14);
                ComposerKt.sourceInformationMarkerEnd((Composer) r14);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i11 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -1131174475, "C341@15434L55,344@15572L10,342@15502L152,357@16076L30,358@16119L117:OnboardingModelSelectionScreen.kt#lgtpdr");
            String headline2 = StringResources_androidKt.stringResource(R.string.onboarding_models_fetch_failed, $composer5, 0);
            TextKt.Text--4IGK_g(headline2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getTitleSmall(), $composer5, 0, 0, 65022);
            $composer5.startReplaceGroup(1348990356);
            ComposerKt.sourceInformation($composer5, "348@15732L29,351@15854L10,352@15918L11,349@15778L271");
            if (StringsKt.isBlank(detail)) {
                $composer2 = $composer5;
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                i2 = 0;
            } else {
                $composer2 = $composer5;
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                i2 = 0;
            }
            $composer2.endReplaceGroup();
            $composer3 = $composer2;
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer3, 6);
            MinisButtonKt.MinisButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingModelSelectionScreenKt.INSTANCE.m105getLambda5$app_githubDebug(), $composer3, (($dirty2 >> 6) & 14) | 805306368, 510);
            $composer3.startReplaceGroup(1349009552);
            ComposerKt.sourceInformation($composer3, "362@16295L29,363@16341L862");
            if (list.isEmpty()) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                int $changed$iv3 = i2;
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.Companion;
                Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv4 = ($changed$iv3 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str);
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, i2));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $i$f$Box2 = $changed$iv$iv4 << 6;
                int $changed$iv$iv$iv4 = ($i$f$Box2 & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i13 = (($changed$iv3 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1828175254, "C364@16393L137,364@16367L274,369@16717L22,369@16741L444,369@16662L523:OnboardingModelSelectionScreen.kt#lgtpdr");
                $composer3.startReplaceGroup(356668752);
                ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                $composer4 = $composer5;
                boolean zChangedInstance2 = $composer4.changedInstance(list);
                if (($dirty2 & 7168) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv = zChangedInstance2 | z;
                Object it$iv3 = $composer3.rememberedValue();
                if (invalid$iv) {
                }
                pickerOpen$delegate = mutableState;
                function2 = function1;
                value$iv = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return OnboardingModelSelectionScreenKt.ModelFetchFailure$lambda$37$lambda$36$lambda$35$lambda$32$lambda$31(list, function2, pickerOpen$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                $composer3.endReplaceGroup();
                MinisButtonKt.MinisTextButton((Function0) value$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$OnboardingModelSelectionScreenKt.INSTANCE.m106getLambda6$app_githubDebug(), $composer3, 805306368, 510);
                boolean zModelFetchFailure$lambda$210 = ModelFetchFailure$lambda$29(pickerOpen$delegate);
                $composer3.startReplaceGroup(356679005);
                ComposerKt.sourceInformation($composer3, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                value$iv2 = $composer3.rememberedValue();
                if (value$iv2 == Composer.Companion.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return OnboardingModelSelectionScreenKt.ModelFetchFailure$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33(pickerOpen$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                }
                $composer3.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenu-IlH_yew(zModelFetchFailure$lambda$210, (Function0) value$iv2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1045027452, true, new OnboardingModelSelectionScreenKt$ModelFetchFailure$1$1$1$3(list, function2, pickerOpen$delegate), $composer3, 54), $composer3, 48, 48, 2044);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                $composer4 = $composer5;
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            r14.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r14);
            ComposerKt.sourceInformationMarkerEnd((Composer) r14);
            ComposerKt.sourceInformationMarkerEnd((Composer) r14);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingModelSelectionScreenKt.ModelFetchFailure$lambda$38(detail, list, function0, function1, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ModelFetchFailure$lambda$29(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelFetchFailure$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelFetchFailure$lambda$37$lambda$36$lambda$35$lambda$32$lambda$31(List $instances, Function1 $onAddCustomModel, MutableState $pickerOpen$delegate) {
        if ($instances.size() == 1) {
            $onAddCustomModel.invoke(((Pair) CollectionsKt.first($instances)).getFirst());
        } else {
            ModelFetchFailure$lambda$30($pickerOpen$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelFetchFailure$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33(MutableState $pickerOpen$delegate) {
        ModelFetchFailure$lambda$30($pickerOpen$delegate, false);
        return Unit.INSTANCE;
    }
}
