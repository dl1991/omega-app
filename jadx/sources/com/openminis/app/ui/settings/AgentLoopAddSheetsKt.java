package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.ModelEntryPickerKt;
import com.openminis.app.ui.components.ModelSearch;
import com.openminis.app.ui.components.PickerModalityFilter;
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

/* JADX INFO: compiled from: AgentLoopAddSheets.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u008a\u008e\u0002²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u008a\u008e\u0002"}, d2 = {"AddAgentLoopModelsScreen", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "(Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AddAgentLoopGroupsScreen", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "selectedIds", "", ""}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class AgentLoopAddSheetsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAgentLoopGroupsScreen$lambda$18(ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        AddAgentLoopGroupsScreen(providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAgentLoopModelsScreen$lambda$11(ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        AddAgentLoopModelsScreen(providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AddAgentLoopModelsScreen(final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Object next;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(946047464);
        ComposerKt.sourceInformation($composer3, "C(AddAgentLoopModelsScreen)P(1)66@3011L16,80@3654L31,81@3709L44,82@3785L87,87@3905L1912,129@5858L11,130@5888L1288,86@3878L3298:AgentLoopAddSheets.kt#jsbuih");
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
                ComposerKt.traceEventStart(946047464, $dirty2, -1, "com.openminis.app.ui.settings.AddAgentLoopModelsScreen (AgentLoopAddSheets.kt:65)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            Set pinnedEntries = CollectionsKt.toSet(AddAgentLoopModelsScreen$lambda$0(config$delegate).getAgentLoopModelEntryIds());
            Iterable $this$mapNotNull$iv = AddAgentLoopModelsScreen$lambda$0(config$delegate).getAgentLoopGroupIds();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                String gid = (String) element$iv$iv$iv;
                Iterator<T> it = AddAgentLoopModelsScreen$lambda$0(config$delegate).getModelGroups().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ModelGroup) next).getId(), gid));
                ModelGroup modelGroup = (ModelGroup) next;
                if (modelGroup != null) {
                    destination$iv$iv.add(modelGroup);
                }
            }
            Iterable $this$flatMap$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it2 = $this$flatMap$iv.iterator();
            while (it2.hasNext()) {
                Iterable list$iv$iv = ((ModelGroup) it2.next()).getMemberEntryIds();
                CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
            }
            Set groupBackedEntries = CollectionsKt.toSet((List) destination$iv$iv2);
            Iterable $this$filter$iv = AddAgentLoopModelsScreen$lambda$0(config$delegate).getModelEntries();
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ModelEntry it3 = (ModelEntry) element$iv$iv;
                if ((it3.isHidden() || pinnedEntries.contains(it3.getId()) || groupBackedEntries.contains(it3.getId())) ? false : true) {
                    destination$iv$iv3.add(element$iv$iv);
                }
            }
            final List availableEntries = (List) destination$iv$iv3;
            $composer3.startReplaceGroup(1951136324);
            ComposerKt.sourceInformation($composer3, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState searchQuery = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1951138097);
            ComposerKt.sourceInformation($composer3, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv2 = mutableStateMutableStateOf$default;
            }
            final MutableState selectedIds$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            ProviderConfig providerConfigAddAgentLoopModelsScreen$lambda$0 = AddAgentLoopModelsScreen$lambda$0(config$delegate);
            $composer3.startReplaceGroup(1951140572);
            ComposerKt.sourceInformation($composer3, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(providerConfigAddAgentLoopModelsScreen$lambda$0);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Iterable $this$map$iv = AddAgentLoopModelsScreen$lambda$0(config$delegate).getInstances();
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterable $this$mapTo$iv$iv = $this$map$iv;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    destination$iv$iv4.add(((ProviderInstance) item$iv$iv).getId());
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                }
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.toSet((List) destination$iv$iv4), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            MutableState collapsedInstanceIds = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(671990188, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt.AddAgentLoopModelsScreen.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C95@4218L312,103@4558L1080,125@5751L11,124@5683L109,88@3935L1872:AgentLoopAddSheets.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(671990188, $changed2, -1, "com.openminis.app.ui.settings.AddAgentLoopModelsScreen.<anonymous> (AgentLoopAddSheets.kt:88)");
                        }
                        Function2<Composer, Integer, Unit> function2M166getLambda1$app_githubDebug = ComposableSingletons$AgentLoopAddSheetsKt.INSTANCE.m166getLambda1$app_githubDebug();
                        final Function0<Unit> function1 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M166getLambda1$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1669928142, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt.AddAgentLoopModelsScreen.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C96@4240L272:AgentLoopAddSheets.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1669928142, $changed3, -1, "com.openminis.app.ui.settings.AddAgentLoopModelsScreen.<anonymous>.<anonymous> (AgentLoopAddSheets.kt:96)");
                                    }
                                    IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$AgentLoopAddSheetsKt.INSTANCE.m167getLambda2$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(817010025, true, new AnonymousClass2(function0, availableEntries, providerRepository, selectedIds$delegate), $composer4, 54), 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, 0L, 0L, 0L, $composer4, TopAppBarDefaults.$stable << 15, 30), (TopAppBarScrollBehavior) null, $composer4, 3462, 178);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopModelsScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: AgentLoopAddSheets.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ List<ModelEntry> $availableEntries;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ ProviderRepository $providerRepository;
                    final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

                    AnonymousClass2(Function0<Unit> function0, List<ModelEntry> list, ProviderRepository providerRepository, MutableState<Set<String>> mutableState) {
                        this.$onBack = function0;
                        this.$availableEntries = list;
                        this.$providerRepository = providerRepository;
                        this.$selectedIds$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C104@4580L82,106@4730L615,120@5494L126,105@4683L937:AgentLoopAddSheets.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(817010025, $changed, -1, "com.openminis.app.ui.settings.AddAgentLoopModelsScreen.<anonymous>.<anonymous> (AgentLoopAddSheets.kt:104)");
                            }
                            MinisButtonKt.MinisTextButton(this.$onBack, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$AgentLoopAddSheetsKt.INSTANCE.m168getLambda3$app_githubDebug(), $composer, 805306368, 510);
                            boolean z = !AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$7(this.$selectedIds$delegate).isEmpty();
                            Modifier modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null);
                            $composer.startReplaceGroup(731144586);
                            ComposerKt.sourceInformation($composer, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$availableEntries) | $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$onBack);
                            final List<ModelEntry> list = this.$availableEntries;
                            final ProviderRepository providerRepository = this.$providerRepository;
                            final Function0<Unit> function0 = this.$onBack;
                            final MutableState<Set<String>> mutableState = this.$selectedIds$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopModelsScreen$1$2$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return AgentLoopAddSheetsKt.C01121.AnonymousClass2.invoke$lambda$3$lambda$2(list, providerRepository, function0, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            final MutableState<Set<String>> mutableState2 = this.$selectedIds$delegate;
                            MinisButtonKt.MinisButton((Function0) it$iv, modifier, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1383877371, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt.AddAgentLoopModelsScreen.1.2.2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope $this$MinisButton, Composer $composer2, int $changed2) {
                                    Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                                    ComposerKt.sourceInformation($composer2, "C121@5525L72,121@5520L78:AgentLoopAddSheets.kt#jsbuih");
                                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1383877371, $changed2, -1, "com.openminis.app.ui.settings.AddAgentLoopModelsScreen.<anonymous>.<anonymous>.<anonymous> (AgentLoopAddSheets.kt:121)");
                                        }
                                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.add_models_to_group_add_count, new Object[]{Integer.valueOf(AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$7(mutableState2).size())}, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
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
                    public static final Unit invoke$lambda$3$lambda$2(List $availableEntries, ProviderRepository $providerRepository, Function0 $onBack, MutableState $selectedIds$delegate) {
                        List $this$map$iv = $availableEntries;
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            ModelEntry it = (ModelEntry) item$iv$iv;
                            destination$iv$iv.add(it.getId());
                        }
                        Iterable $this$filter$iv = (List) destination$iv$iv;
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            String it2 = (String) element$iv$iv;
                            if (AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$7($selectedIds$delegate).contains(it2)) {
                                destination$iv$iv2.add(element$iv$iv);
                            }
                        }
                        List<String> orderedToAdd = (List) destination$iv$iv2;
                        for (String id : orderedToAdd) {
                            $providerRepository.addAgentLoopEntry(id);
                        }
                        $onBack.invoke();
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(716068023, true, new C01132(availableEntries, searchQuery, config$delegate, collapsedInstanceIds, selectedIds$delegate), $composer3, 54), $composer2, 805306416, 445);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$11(providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig AddAgentLoopModelsScreen$lambda$0(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> AddAgentLoopModelsScreen$lambda$7(MutableState<Set<String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Set) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddAgentLoopModelsScreen$lambda$8(MutableState<Set<String>> mutableState, Set<String> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopModelsScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoopAddSheets.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class C01132 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ List<ModelEntry> $availableEntries;
        final /* synthetic */ MutableState<Set<String>> $collapsedInstanceIds;
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ MutableState<String> $searchQuery;
        final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

        C01132(List<ModelEntry> list, MutableState<String> mutableState, State<ProviderConfig> state, MutableState<Set<String>> mutableState2, MutableState<Set<String>> mutableState3) {
            this.$availableEntries = list;
            this.$searchQuery = mutableState;
            this.$config$delegate = state;
            this.$collapsedInstanceIds = mutableState2;
            this.$selectedIds$delegate = mutableState3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C132@6034L179,141@6342L828,137@6222L948:AgentLoopAddSheets.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(716068023, $dirty2, -1, "com.openminis.app.ui.settings.AddAgentLoopModelsScreen.<anonymous> (AgentLoopAddSheets.kt:132)");
                }
                final ModelSearch.Result searchSections = ModelEntryPickerKt.rememberModelEntryPickerSections(AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$0(this.$config$delegate).getInstances(), this.$availableEntries, (String) this.$searchQuery.getValue(), (PickerModalityFilter) null, (Set) null, (String) null, $composer, 0, 56);
                Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
                $composer.startReplaceGroup(-383344672);
                ComposerKt.sourceInformation($composer, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$config$delegate) | $composer.changedInstance(this.$availableEntries) | $composer.changed(this.$collapsedInstanceIds) | $composer.changedInstance(searchSections);
                final List<ModelEntry> list = this.$availableEntries;
                final MutableState<String> mutableState = this.$searchQuery;
                final MutableState<Set<String>> mutableState2 = this.$collapsedInstanceIds;
                final State<ProviderConfig> state = this.$config$delegate;
                final MutableState<Set<String>> mutableState3 = this.$selectedIds$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopModelsScreen$2$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return AgentLoopAddSheetsKt.C01132.invoke$lambda$2$lambda$1(list, mutableState, mutableState2, searchSections, state, mutableState3, (LazyListScope) obj);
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
        public static final Unit invoke$lambda$2$lambda$1(List $availableEntries, MutableState $searchQuery, MutableState $collapsedInstanceIds, ModelSearch.Result $searchSections, State $config$delegate, final MutableState $selectedIds$delegate, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            ModelEntryPickerKt.modelEntryPickerItems$default($this$LazyColumn, AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$0($config$delegate).getInstances(), $availableEntries, AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$7($selectedIds$delegate), new Function1() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopModelsScreen$2$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return AgentLoopAddSheetsKt.C01132.invoke$lambda$2$lambda$1$lambda$0($selectedIds$delegate, (String) obj);
                }
            }, $searchQuery, $collapsedInstanceIds, R.string.agent_loop_section_no_available_models, R.string.add_models_to_group_no_match, R.string.add_models_to_group_search_models, R.string.add_models_to_group_clear, (Function1) null, (PickerModalityFilter) null, (Set) null, (String) null, $searchSections, 15360, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $selectedIds$delegate, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$8($selectedIds$delegate, AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$7($selectedIds$delegate).contains(id) ? SetsKt.minus(AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$7($selectedIds$delegate), id) : SetsKt.plus(AgentLoopAddSheetsKt.AddAgentLoopModelsScreen$lambda$7($selectedIds$delegate), id));
            return Unit.INSTANCE;
        }
    }

    public static final void AddAgentLoopGroupsScreen(final ProviderRepository providerRepository, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-896686914);
        ComposerKt.sourceInformation($composer3, "C(AddAgentLoopGroupsScreen)P(1)175@7796L16,177@7889L99,180@8012L44,183@8089L1886,225@10016L11,226@10046L5169,182@8062L7153:AgentLoopAddSheets.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-896686914, $dirty2, -1, "com.openminis.app.ui.settings.AddAgentLoopGroupsScreen (AgentLoopAddSheets.kt:174)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            Set pinnedGroups = CollectionsKt.toSet(AddAgentLoopGroupsScreen$lambda$12(config$delegate).getAgentLoopGroupIds());
            ProviderConfig providerConfigAddAgentLoopGroupsScreen$lambda$12 = AddAgentLoopGroupsScreen$lambda$12(config$delegate);
            $composer3.startReplaceGroup(1756852562);
            ComposerKt.sourceInformation($composer3, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(providerConfigAddAgentLoopGroupsScreen$lambda$12) | $composer3.changed(pinnedGroups);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Iterable $this$filter$iv = AddAgentLoopGroupsScreen$lambda$12(config$delegate).getModelGroups();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    ModelGroup it = (ModelGroup) element$iv$iv;
                    if (!pinnedGroups.contains(it.getId())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Object value$iv = (List) destination$iv$iv;
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final List available = (List) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1756856443);
            ComposerKt.sourceInformation($composer3, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState selectedIds$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1170744190, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C191@8402L312,199@8742L1054,221@9909L11,220@9841L109,184@8119L1846:AgentLoopAddSheets.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1170744190, $changed2, -1, "com.openminis.app.ui.settings.AddAgentLoopGroupsScreen.<anonymous> (AgentLoopAddSheets.kt:184)");
                        }
                        Function2<Composer, Integer, Unit> function2M169getLambda4$app_githubDebug = ComposableSingletons$AgentLoopAddSheetsKt.INSTANCE.m169getLambda4$app_githubDebug();
                        final Function0<Unit> function1 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M169getLambda4$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(782304776, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen.1.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C192@8424L272:AgentLoopAddSheets.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(782304776, $changed3, -1, "com.openminis.app.ui.settings.AddAgentLoopGroupsScreen.<anonymous>.<anonymous> (AgentLoopAddSheets.kt:192)");
                                    }
                                    IconButtonKt.IconButton(function1, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$AgentLoopAddSheetsKt.INSTANCE.m170getLambda5$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(-1025724353, true, new AnonymousClass2(function0, available, providerRepository, selectedIds$delegate), $composer4, 54), 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, 0L, 0L, 0L, $composer4, TopAppBarDefaults.$stable << 15, 30), (TopAppBarScrollBehavior) null, $composer4, 3462, 178);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: AgentLoopAddSheets.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ List<ModelGroup> $available;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ ProviderRepository $providerRepository;
                    final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

                    AnonymousClass2(Function0<Unit> function0, List<ModelGroup> list, ProviderRepository providerRepository, MutableState<Set<String>> mutableState) {
                        this.$onBack = function0;
                        this.$available = list;
                        this.$providerRepository = providerRepository;
                        this.$selectedIds$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C200@8764L82,202@8914L589,216@9652L126,201@8867L911:AgentLoopAddSheets.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1025724353, $changed, -1, "com.openminis.app.ui.settings.AddAgentLoopGroupsScreen.<anonymous>.<anonymous> (AgentLoopAddSheets.kt:200)");
                            }
                            MinisButtonKt.MinisTextButton(this.$onBack, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$AgentLoopAddSheetsKt.INSTANCE.m171getLambda6$app_githubDebug(), $composer, 805306368, 510);
                            boolean z = !AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen$lambda$16(this.$selectedIds$delegate).isEmpty();
                            Modifier modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null);
                            $composer.startReplaceGroup(2137043930);
                            ComposerKt.sourceInformation($composer, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$available) | $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$onBack);
                            final List<ModelGroup> list = this.$available;
                            final ProviderRepository providerRepository = this.$providerRepository;
                            final Function0<Unit> function0 = this.$onBack;
                            final MutableState<Set<String>> mutableState = this.$selectedIds$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$1$2$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return AgentLoopAddSheetsKt.AnonymousClass1.AnonymousClass2.invoke$lambda$3$lambda$2(list, providerRepository, function0, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            final MutableState<Set<String>> mutableState2 = this.$selectedIds$delegate;
                            MinisButtonKt.MinisButton((Function0) it$iv, modifier, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-458857007, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen.1.2.2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope $this$MinisButton, Composer $composer2, int $changed2) {
                                    Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                                    ComposerKt.sourceInformation($composer2, "C217@9683L72,217@9678L78:AgentLoopAddSheets.kt#jsbuih");
                                    if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-458857007, $changed2, -1, "com.openminis.app.ui.settings.AddAgentLoopGroupsScreen.<anonymous>.<anonymous>.<anonymous> (AgentLoopAddSheets.kt:217)");
                                        }
                                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.add_models_to_group_add_count, new Object[]{Integer.valueOf(AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen$lambda$16(mutableState2).size())}, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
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
                    public static final Unit invoke$lambda$3$lambda$2(List $available, ProviderRepository $providerRepository, Function0 $onBack, MutableState $selectedIds$delegate) {
                        List $this$map$iv = $available;
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            ModelGroup it = (ModelGroup) item$iv$iv;
                            destination$iv$iv.add(it.getId());
                        }
                        Iterable $this$filter$iv = (List) destination$iv$iv;
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            String it2 = (String) element$iv$iv;
                            if (AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen$lambda$16($selectedIds$delegate).contains(it2)) {
                                destination$iv$iv2.add(element$iv$iv);
                            }
                        }
                        List<String> orderedToAdd = (List) destination$iv$iv2;
                        for (String id : orderedToAdd) {
                            $providerRepository.addAgentLoopGroup(id);
                        }
                        $onBack.invoke();
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1126666355, true, new AnonymousClass2(available, config$delegate, selectedIds$delegate), $composer3, 54), $composer2, 805306416, 445);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return AgentLoopAddSheetsKt.AddAgentLoopGroupsScreen$lambda$18(providerRepository, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig AddAgentLoopGroupsScreen$lambda$12(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> AddAgentLoopGroupsScreen$lambda$16(MutableState<Set<String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Set) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$2, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoopAddSheets.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ List<ModelGroup> $available;
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

        AnonymousClass2(List<ModelGroup> list, State<ProviderConfig> state, MutableState<Set<String>> mutableState) {
            this.$available = list;
            this.$config$delegate = state;
            this.$selectedIds$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C:AgentLoopAddSheets.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1126666355, $dirty2, -1, "com.openminis.app.ui.settings.AddAgentLoopGroupsScreen.<anonymous> (AgentLoopAddSheets.kt:227)");
                }
                if (this.$available.isEmpty()) {
                    $composer.startReplaceGroup(-2139213526);
                    ComposerKt.sourceInformation($composer, "228@10106L498");
                    Modifier modifier$iv = PaddingKt.padding-3ABfNKs(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), Dp.constructor-impl(16));
                    Alignment contentAlignment$iv = Alignment.Companion.getTopCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (48 << 3) & 112;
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
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i2 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1825261281, "C236@10371L63,237@10478L10,238@10543L11,235@10345L245:AgentLoopAddSheets.kt#jsbuih");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.agent_loop_section_no_available_groups, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-2138563673);
                    ComposerKt.sourceInformation($composer, "246@10770L4429,242@10634L4565");
                    Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
                    $composer.startReplaceGroup(-68981285);
                    ComposerKt.sourceInformation($composer, "CC(remember):AgentLoopAddSheets.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$available) | $composer.changed(this.$config$delegate);
                    final List<ModelGroup> list = this.$available;
                    final MutableState<Set<String>> mutableState = this.$selectedIds$delegate;
                    final State<ProviderConfig> state = this.$config$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$2$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return AgentLoopAddSheetsKt.AnonymousClass2.invoke$lambda$2$lambda$1(list, mutableState, state, (LazyListScope) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    LazyDslKt.LazyColumn(modifierPadding, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 0, 510);
                    $composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(List $available, MutableState $selectedIds$delegate, State $config$delegate, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1679149900, true, new AgentLoopAddSheetsKt$AddAgentLoopGroupsScreen$2$2$1$1($available, $selectedIds$delegate, $config$delegate)), 3, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
