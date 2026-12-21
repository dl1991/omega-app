package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.SystemVoiceEntries;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.ModelEntryPickerKt;
import com.openminis.app.ui.components.ModelSearch;
import com.openminis.app.ui.components.PickerModalityFilter;
import com.openminis.app.ui.components.QuickTestSheetKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddModelsToGroupScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\u0010\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002"}, d2 = {"AddModelsToGroupScreen", "", "groupId", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "selectedIds", "", "quickTestEntry", "Lcom/openminis/app/data/model/ModelEntry;"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class AddModelsToGroupScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddModelsToGroupScreen$lambda$16(String str, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        AddModelsToGroupScreen(str, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddModelsToGroupScreen$lambda$2(String str, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        AddModelsToGroupScreen(str, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AddModelsToGroupScreen(final String groupId, final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object next;
        PickerModalityFilter pickerModalityFilter;
        Set set;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-1983051687);
        ComposerKt.sourceInformation($composer3, "C(AddModelsToGroupScreen)P(!1,2)40@1689L16,65@2753L31,66@2808L44,67@2879L75,68@2986L581,82@3600L1419,111@5060L11,112@5090L2077,81@3573L3594,*158@7364L25,155@7244L156:AddModelsToGroupScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(groupId) ? 4 : 2;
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
                ComposerKt.traceEventStart(-1983051687, $dirty2, -1, "com.openminis.app.ui.settings.AddModelsToGroupScreen (AddModelsToGroupScreen.kt:39)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            Iterator<T> it = AddModelsToGroupScreen$lambda$0(config$delegate).getModelGroups().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ModelGroup) next).getId(), groupId));
            final ModelGroup group = (ModelGroup) next;
            if (group == null) {
                function0.invoke();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$2(groupId, providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Set existingIds = CollectionsKt.toSet(group.getMemberEntryIds());
            if (Intrinsics.areEqual(groupId, AddModelsToGroupScreen$lambda$0(config$delegate).getVoiceInputGroupId())) {
                pickerModalityFilter = PickerModalityFilter.AUDIO_INPUT;
            } else if (Intrinsics.areEqual(groupId, AddModelsToGroupScreen$lambda$0(config$delegate).getVoiceOutputGroupId())) {
                pickerModalityFilter = PickerModalityFilter.AUDIO_OUTPUT;
            } else {
                pickerModalityFilter = Intrinsics.areEqual(groupId, AddModelsToGroupScreen$lambda$0(config$delegate).getVisionGroupId()) ? PickerModalityFilter.IMAGE_INPUT : null;
            }
            PickerModalityFilter modalityFilter = pickerModalityFilter;
            Iterable $this$filter$iv = AddModelsToGroupScreen$lambda$0(config$delegate).getModelEntries();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ModelEntry it2 = (ModelEntry) element$iv$iv;
                if ((it2.isHidden() || existingIds.contains(it2.getId())) ? false : true) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List availableEntries = (List) destination$iv$iv;
            $composer3.startReplaceGroup(232049675);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddModelsToGroupScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState searchQuery = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(232051448);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddModelsToGroupScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState selectedIds$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(232053751);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddModelsToGroupScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            final MutableState quickTestEntry$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            ProviderConfig providerConfigAddModelsToGroupScreen$lambda$0 = AddModelsToGroupScreen$lambda$0(config$delegate);
            $composer3.startReplaceGroup(232057681);
            ComposerKt.sourceInformation($composer3, "CC(remember):AddModelsToGroupScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(providerConfigAddModelsToGroupScreen$lambda$0);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                if (modalityFilter != null) {
                    set = SetsKt.emptySet();
                } else {
                    Iterable $this$map$iv = AddModelsToGroupScreen$lambda$0(config$delegate).getInstances();
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        destination$iv$iv2.add(((ProviderInstance) item$iv$iv).getId());
                        $this$map$iv = $this$map$iv;
                    }
                    set = CollectionsKt.toSet((List) destination$iv$iv2);
                }
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(set, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            MutableState collapsedInstanceIds = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1760251157, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt.AddModelsToGroupScreen.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C85@3800L229,90@4057L783,107@4953L11,106@4885L109,83@3630L1379:AddModelsToGroupScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1760251157, $changed2, -1, "com.openminis.app.ui.settings.AddModelsToGroupScreen.<anonymous> (AddModelsToGroupScreen.kt:83)");
                        }
                        Function2<Composer, Integer, Unit> function2M158getLambda1$app_githubDebug = ComposableSingletons$AddModelsToGroupScreenKt.INSTANCE.m158getLambda1$app_githubDebug();
                        final Function0<Unit> function1 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M158getLambda1$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(2083617359, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt.AddModelsToGroupScreen.2.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C86@3822L189:AddModelsToGroupScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2083617359, $changed3, -1, "com.openminis.app.ui.settings.AddModelsToGroupScreen.<anonymous>.<anonymous> (AddModelsToGroupScreen.kt:86)");
                                    }
                                    IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$AddModelsToGroupScreenKt.INSTANCE.m159getLambda2$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(-1153671688, true, new C00022(function0, group, providerRepository, selectedIds$delegate), $composer4, 54), 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, 0L, 0L, 0L, $composer4, TopAppBarDefaults.$stable << 15, 30), (TopAppBarScrollBehavior) null, $composer4, 3462, 178);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$AddModelsToGroupScreen$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: AddModelsToGroupScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class C00022 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ ModelGroup $group;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ ProviderRepository $providerRepository;
                    final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

                    C00022(Function0<Unit> function0, ModelGroup modelGroup, ProviderRepository providerRepository, MutableState<Set<String>> mutableState) {
                        this.$onBack = function0;
                        this.$group = modelGroup;
                        this.$providerRepository = providerRepository;
                        this.$selectedIds$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C91@4079L82,93@4229L318,102@4696L126,92@4182L640:AddModelsToGroupScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1153671688, $changed, -1, "com.openminis.app.ui.settings.AddModelsToGroupScreen.<anonymous>.<anonymous> (AddModelsToGroupScreen.kt:91)");
                            }
                            MinisButtonKt.MinisTextButton(this.$onBack, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$AddModelsToGroupScreenKt.INSTANCE.m160getLambda3$app_githubDebug(), $composer, 805306368, 510);
                            boolean z = !AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$6(this.$selectedIds$delegate).isEmpty();
                            Modifier modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null);
                            $composer.startReplaceGroup(-1654235352);
                            ComposerKt.sourceInformation($composer, "CC(remember):AddModelsToGroupScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$group) | $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$onBack);
                            final ModelGroup modelGroup = this.$group;
                            final ProviderRepository providerRepository = this.$providerRepository;
                            final Function0<Unit> function0 = this.$onBack;
                            final MutableState<Set<String>> mutableState = this.$selectedIds$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$AddModelsToGroupScreen$2$2$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return AddModelsToGroupScreenKt.AnonymousClass2.C00022.invoke$lambda$1$lambda$0(modelGroup, providerRepository, function0, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            final MutableState<Set<String>> mutableState2 = this.$selectedIds$delegate;
                            MinisButtonKt.MinisButton((Function0) it$iv, modifier, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-898577242, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt.AddModelsToGroupScreen.2.2.2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope $this$MinisButton, Composer $composer2, int $changed2) {
                                    Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                                    ComposerKt.sourceInformation($composer2, "C103@4727L72,103@4722L78:AddModelsToGroupScreen.kt#jsbuih");
                                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-898577242, $changed2, -1, "com.openminis.app.ui.settings.AddModelsToGroupScreen.<anonymous>.<anonymous>.<anonymous> (AddModelsToGroupScreen.kt:103)");
                                        }
                                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.add_models_to_group_add_count, new Object[]{Integer.valueOf(AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$6(mutableState2).size())}, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer2.skipToGroupEnd();
                                }
                            }, $composer, 54), $composer, 805306416, 504);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(ModelGroup $group, ProviderRepository $providerRepository, Function0 $onBack, MutableState $selectedIds$delegate) {
                        ModelGroup updated = $group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : CollectionsKt.toMutableList(CollectionsKt.plus($group.getMemberEntryIds(), AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$6($selectedIds$delegate))), (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : null);
                        $providerRepository.updateGroup(updated);
                        $onBack.invoke();
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(90699370, true, new AnonymousClass3(availableEntries, searchQuery, modalityFilter, existingIds, config$delegate, collapsedInstanceIds, selectedIds$delegate, quickTestEntry$delegate), $composer3, 54), $composer3, 805306416, 445);
            ModelEntry entry = AddModelsToGroupScreen$lambda$9(quickTestEntry$delegate);
            if (entry == null) {
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(999619684);
                ComposerKt.sourceInformation($composer2, "CC(remember):AddModelsToGroupScreen.kt#9igjgp");
                Object it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$15$lambda$14$lambda$13(quickTestEntry$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    it$iv5 = value$iv4;
                }
                $composer2.endReplaceGroup();
                QuickTestSheetKt.QuickTestSheet(entry, providerRepository, (Function0) it$iv5, $composer2, ($dirty2 & 112) | 384);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$16(groupId, providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig AddModelsToGroupScreen$lambda$0(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> AddModelsToGroupScreen$lambda$6(MutableState<Set<String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Set) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddModelsToGroupScreen$lambda$7(MutableState<Set<String>> mutableState, Set<String> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddModelsToGroupScreen$lambda$10(MutableState<ModelEntry> mutableState, ModelEntry modelEntry) {
        mutableState.setValue(modelEntry);
    }

    private static final ModelEntry AddModelsToGroupScreen$lambda$9(MutableState<ModelEntry> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ModelEntry) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$AddModelsToGroupScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: AddModelsToGroupScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ List<ModelEntry> $availableEntries;
        final /* synthetic */ MutableState<Set<String>> $collapsedInstanceIds;
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ Set<String> $existingIds;
        final /* synthetic */ PickerModalityFilter $modalityFilter;
        final /* synthetic */ MutableState<ModelEntry> $quickTestEntry$delegate;
        final /* synthetic */ MutableState<String> $searchQuery;
        final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

        AnonymousClass3(List<ModelEntry> list, MutableState<String> mutableState, PickerModalityFilter pickerModalityFilter, Set<String> set, State<ProviderConfig> state, MutableState<Set<String>> mutableState2, MutableState<Set<String>> mutableState3, MutableState<ModelEntry> mutableState4) {
            this.$availableEntries = list;
            this.$searchQuery = mutableState;
            this.$modalityFilter = pickerModalityFilter;
            this.$existingIds = set;
            this.$config$delegate = state;
            this.$collapsedInstanceIds = mutableState2;
            this.$selectedIds$delegate = mutableState3;
            this.$quickTestEntry$delegate = mutableState4;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C115@5297L46,118@5560L317,130@6006L1155,126@5886L1275:AddModelsToGroupScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(90699370, $dirty2, -1, "com.openminis.app.ui.settings.AddModelsToGroupScreen.<anonymous> (AddModelsToGroupScreen.kt:115)");
                }
                final String systemProviderLabel = StringResources_androidKt.stringResource(R.string.voice_provider_system, $composer, 0);
                final ModelSearch.Result searchSections = ModelEntryPickerKt.rememberModelEntryPickerSections(AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$0(this.$config$delegate).getInstances(), this.$availableEntries, (String) this.$searchQuery.getValue(), this.$modalityFilter, this.$existingIds, systemProviderLabel, $composer, 0, 0);
                Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
                $composer.startReplaceGroup(999577358);
                ComposerKt.sourceInformation($composer, "CC(remember):AddModelsToGroupScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$config$delegate) | $composer.changedInstance(this.$availableEntries) | $composer.changed(this.$collapsedInstanceIds) | $composer.changed(this.$modalityFilter) | $composer.changedInstance(this.$existingIds) | $composer.changed(systemProviderLabel) | $composer.changedInstance(searchSections);
                final List<ModelEntry> list = this.$availableEntries;
                final MutableState<String> mutableState = this.$searchQuery;
                final MutableState<Set<String>> mutableState2 = this.$collapsedInstanceIds;
                final PickerModalityFilter pickerModalityFilter = this.$modalityFilter;
                final Set<String> set = this.$existingIds;
                final State<ProviderConfig> state = this.$config$delegate;
                final MutableState<Set<String>> mutableState3 = this.$selectedIds$delegate;
                final MutableState<ModelEntry> mutableState4 = this.$quickTestEntry$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$AddModelsToGroupScreen$3$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return AddModelsToGroupScreenKt.AnonymousClass3.invoke$lambda$3$lambda$2(list, mutableState, mutableState2, pickerModalityFilter, set, systemProviderLabel, searchSections, state, mutableState3, mutableState4, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierPadding, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 0, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(List $availableEntries, MutableState $searchQuery, MutableState $collapsedInstanceIds, PickerModalityFilter $modalityFilter, Set $existingIds, String $systemProviderLabel, ModelSearch.Result $searchSections, State $config$delegate, final MutableState $selectedIds$delegate, final MutableState $quickTestEntry$delegate, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            ModelEntryPickerKt.modelEntryPickerItems($this$LazyColumn, AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$0($config$delegate).getInstances(), $availableEntries, AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$6($selectedIds$delegate), new Function1() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$AddModelsToGroupScreen$3$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return AddModelsToGroupScreenKt.AnonymousClass3.invoke$lambda$3$lambda$2$lambda$0($selectedIds$delegate, (String) obj);
                }
            }, $searchQuery, $collapsedInstanceIds, R.string.add_models_to_group_all_in_group, R.string.add_models_to_group_no_match, R.string.add_models_to_group_search_models, R.string.add_models_to_group_clear, new Function1() { // from class: com.openminis.app.ui.settings.AddModelsToGroupScreenKt$AddModelsToGroupScreen$3$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return AddModelsToGroupScreenKt.AnonymousClass3.invoke$lambda$3$lambda$2$lambda$1($quickTestEntry$delegate, (ModelEntry) obj);
                }
            }, $modalityFilter, $existingIds, $systemProviderLabel, $searchSections);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$0(MutableState $selectedIds$delegate, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$7($selectedIds$delegate, AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$6($selectedIds$delegate).contains(id) ? SetsKt.minus(AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$6($selectedIds$delegate), id) : SetsKt.plus(AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$6($selectedIds$delegate), id));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(MutableState $quickTestEntry$delegate, ModelEntry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!SystemVoiceEntries.INSTANCE.isSystemEntryId(it.getId())) {
                AddModelsToGroupScreenKt.AddModelsToGroupScreen$lambda$10($quickTestEntry$delegate, it);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddModelsToGroupScreen$lambda$15$lambda$14$lambda$13(MutableState $quickTestEntry$delegate) {
        $quickTestEntry$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
