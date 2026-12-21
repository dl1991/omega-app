package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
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
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.ListItemColors;
import androidx.compose.material3.ListItemKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.PopupProperties;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.RoutingStrategy;
import com.openminis.app.data.model.SystemVoiceEntries;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.ui.components.FitOrWrapLineKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.quota.ProviderQuotaSectionKt;
import com.openminis.app.ui.quota.QuotaPickerHintsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import sh.calvin.reorderable.ReorderableCollectionItemScope;
import sh.calvin.reorderable.ReorderableLazyListKt;
import sh.calvin.reorderable.ReorderableLazyListState;
import sh.calvin.reorderable.Scroller;

/* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000bH\u0002\u001a;\u0010\u0010\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u0015H\u0003¢\u0006\u0002\u0010\u0016\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\"X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\u0010\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"ModelGroupDetailScreen", "", "groupId", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "onAddModels", "(Ljava/lang/String;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CONTEXT_LIMIT_UNLIMITED_SENTINEL", "", "CONTEXT_LIMIT_PRESETS", "", "formatPresetLabel", "tokens", "ContextLimitSlider", "value", "unlimitedLabel", "maxContextLabel", "onValueChange", "Lkotlin/Function1;", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "showDeleteDialog", "", "name", "strategy", "Lcom/openminis/app/data/model/RoutingStrategy;", "fallbackStrategy", "Lcom/openminis/app/data/model/FallbackStrategy;", "defaultThinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "contextLimitTokens", "memberIds", "entryToRemove", "quotaSheetInstanceId", "showMenu", "selectedIndex"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ModelGroupDetailScreenKt {
    private static final List<Integer> CONTEXT_LIMIT_PRESETS = CollectionsKt.toList(RangesKt.step(new IntRange(100000, 1000000), 100000));
    private static final int CONTEXT_LIMIT_UNLIMITED_SENTINEL = Integer.MAX_VALUE;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContextLimitSlider$lambda$50(Integer num, String str, String str2, Function1 function1, int i, Composer composer, int i2) {
        ContextLimitSlider(num, str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupDetailScreen$lambda$40(String str, ProviderRepository providerRepository, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        ModelGroupDetailScreen(str, providerRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupDetailScreen$lambda$5(String str, ProviderRepository providerRepository, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        ModelGroupDetailScreen(str, providerRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ModelGroupDetailScreen(final String groupId, final ProviderRepository providerRepository, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Object next;
        String str;
        boolean z;
        boolean z2;
        Composer $composer2;
        String str2;
        Object obj;
        ModelGroup it;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onAddModels");
        Composer $composer3 = $composer.startRestartGroup(-834907675);
        ComposerKt.sourceInformation($composer3, "C(ModelGroupDetailScreen)P(!1,3,2)95@4376L16,97@4482L34,104@4598L39,105@4666L32,106@4724L24,107@4790L7,108@4818L43,109@4890L51,115@5332L77,118@5440L75,123@5587L80,124@5693L42,126@5839L42,128@5907L23,129@6002L733,129@5954L781,158@7433L11,145@6828L564,144@6774L35,159@7463L27587,143@6741L28309,666@36729L28,669@36988L393,680@37411L136,668@36866L92,665@36685L873:ModelGroupDetailScreen.kt#jsbuih");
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
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-834907675, $dirty2, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen (ModelGroupDetailScreen.kt:94)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            Iterator<T> it2 = ModelGroupDetailScreen$lambda$0(config$delegate).getModelGroups().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    it = (ModelGroup) next;
                }
            } while (!Intrinsics.areEqual(it.getId(), groupId));
            final ModelGroup group = (ModelGroup) next;
            $composer3.startReplaceGroup(-416273636);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState showDeleteDialog$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            if (group == null) {
                function0.invoke();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$5(groupId, providerRepository, function0, function1, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.startReplaceGroup(-416269919);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(group.getName(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState name$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-416267750);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new SnackbarHostState();
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final SnackbarHostState snackbarHostState = (SnackbarHostState) it$iv3;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope coroutineScope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            FocusManager focusManager = (FocusManager) objConsume;
            $composer3.startReplaceGroup(-416262875);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(group.getStrategy(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState strategy$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-416260563);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(group.getFallbackStrategy(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState fallbackStrategy$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            String id = group.getId();
            $composer3.startReplaceGroup(-416246393);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(id);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(group.getDefaultThinkingLevel(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            MutableState defaultThinkingLevel$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            String id2 = group.getId();
            $composer3.startReplaceGroup(-416242939);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(id2);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(group.getContextLimitTokens(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            MutableState contextLimitTokens$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            List<String> memberEntryIds = group.getMemberEntryIds();
            $composer3.startReplaceGroup(-416238230);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(memberEntryIds);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.toList(group.getMemberEntryIds()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            MutableState memberIds$delegate = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-416234876);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv9 = mutableStateMutableStateOf$default;
            }
            final MutableState entryToRemove$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-416230204);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            Object value$iv9 = $composer3.rememberedValue();
            if (value$iv9 == Composer.Companion.getEmpty()) {
                value$iv9 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv9);
            }
            final MutableState quotaSheetInstanceId$delegate = (MutableState) value$iv9;
            $composer3.endReplaceGroup();
            LazyListState lazyListState = LazyListStateKt.rememberLazyListState(0, 0, $composer3, 0, 3);
            $composer3.startReplaceGroup(-416224297);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(memberIds$delegate) | $composer3.changedInstance(providerRepository) | $composer3.changedInstance(group);
            Object it$iv10 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv10 = (Function4) new ModelGroupDetailScreenKt$ModelGroupDetailScreen$reorderState$1$1(providerRepository, group, memberIds$delegate, null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            $composer3.endReplaceGroup();
            ReorderableLazyListState reorderState = ReorderableLazyListKt.rememberReorderableLazyListState-TN_CM5M(lazyListState, (PaddingValues) null, 0.0f, (Scroller) null, (Function4) it$iv10, $composer3, 0, 14);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-146220127, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C147@6895L54,148@6984L229,154@7326L11,153@7258L109,146@6858L524:ModelGroupDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-146220127, $changed2, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:146)");
                        }
                        final ModelGroup modelGroup = group;
                        Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1716064985, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.2.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C147@6897L50:ModelGroupDetailScreen.kt#jsbuih");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1716064985, $changed3, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:147)");
                                }
                                TextKt.Text--4IGK_g(modelGroup.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 196608, 0, 131038);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54);
                        final Function0<Unit> function2 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2RememberComposableLambda, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(441141339, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.2.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C149@7006L189:ModelGroupDetailScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(441141339, $changed3, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:149)");
                                    }
                                    IconButtonKt.IconButton(function2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m264getLambda1$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, 0L, 0L, 0L, $composer4, TopAppBarDefaults.$stable << 15, 30), (TopAppBarScrollBehavior) null, $composer4, 390, 186);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(1953518303, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C144@6776L31:ModelGroupDetailScreen.kt#jsbuih");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1953518303, $changed2, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:144)");
                    }
                    SnackbarHostKt.SnackbarHost(snackbarHostState, (Modifier) null, (Function3) null, $composer4, 6, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Function2) null, 0, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1833591114, true, new AnonymousClass4(lazyListState, focusManager, group, providerRepository, coroutineScope, memberIds$delegate, config$delegate, reorderState, function1, defaultThinkingLevel$delegate, contextLimitTokens$delegate, name$delegate, snackbarHostState, strategy$delegate, fallbackStrategy$delegate, quotaSheetInstanceId$delegate, entryToRemove$delegate, showDeleteDialog$delegate), $composer3, 54), $composer3, 805309488, 437);
            String id3 = ModelGroupDetailScreen$lambda$29(quotaSheetInstanceId$delegate);
            $composer3.startReplaceGroup(-415294447);
            ComposerKt.sourceInformation($composer3, "*630@35171L31,630@35125L98");
            if (id3 == null) {
                str = "CC(remember):ModelGroupDetailScreen.kt#9igjgp";
            } else {
                $composer3.startReplaceGroup(825500216);
                str = "CC(remember):ModelGroupDetailScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer3, str);
                Object it$iv11 = $composer3.rememberedValue();
                if (it$iv11 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$34$lambda$33$lambda$32(quotaSheetInstanceId$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11);
                    it$iv11 = value$iv11;
                }
                $composer3.endReplaceGroup();
                ProviderQuotaSectionKt.QuotaDetailSheet(id3, (Function0) it$iv11, false, $composer3, 432, 0);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-415286981);
            ComposerKt.sourceInformation($composer3, "638@35473L24,645@35905L535,657@36470L132,640@35606L269,637@35429L1184");
            if (ModelGroupDetailScreen$lambda$26(entryToRemove$delegate) != null) {
                String removingId = ModelGroupDetailScreen$lambda$26(entryToRemove$delegate);
                Intrinsics.checkNotNull(removingId);
                Iterator<T> it3 = ModelGroupDetailScreen$lambda$0(config$delegate).getModelEntries().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next2 = it3.next();
                    ModelEntry it4 = (ModelEntry) next2;
                    if (Intrinsics.areEqual(it4.getId(), removingId)) {
                        obj = next2;
                        break;
                    }
                }
                final ModelEntry removingEntry = (ModelEntry) obj;
                $composer3.startReplaceGroup(-415281934);
                ComposerKt.sourceInformation($composer3, str);
                Object it$iv12 = $composer3.rememberedValue();
                if (it$iv12 == Composer.Companion.getEmpty()) {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$37$lambda$36(entryToRemove$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv12);
                    it$iv12 = value$iv12;
                }
                $composer3.endReplaceGroup();
                String str3 = str;
                $composer2 = $composer3;
                z2 = false;
                z = true;
                str2 = str3;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv12, ComposableLambdaKt.rememberComposableLambda(-1370446181, true, new AnonymousClass7(memberIds$delegate, removingId, providerRepository, group, entryToRemove$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-843052131, true, new AnonymousClass8(entryToRemove$delegate), $composer2, 54), (Function2) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m269getLambda14$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-51961056, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.9
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        LLMModel model;
                        ComposerKt.sourceInformation($composer4, "C643@35784L76,643@35779L82:ModelGroupDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-51961056, $changed2, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:641)");
                            }
                            ModelEntry modelEntry = removingEntry;
                            String displayName = (modelEntry == null || (model = modelEntry.getModel()) == null) ? null : model.getDisplayName();
                            $composer4.startReplaceGroup(825515160);
                            ComposerKt.sourceInformation($composer4, "642@35692L70");
                            if (displayName == null) {
                                displayName = StringResources_androidKt.stringResource(R.string.model_group_detail_remove_this_model_fallback, $composer4, 0);
                            }
                            $composer4.endReplaceGroup();
                            String name = displayName;
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.model_group_detail_remove_named_model_confirm, new Object[]{name}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            } else {
                z = true;
                z2 = false;
                String str4 = str;
                $composer2 = $composer3;
                str2 = str4;
            }
            $composer2.endReplaceGroup();
            if (ModelGroupDetailScreen$lambda$3(r0)) {
                $composer2.startReplaceGroup(-415241738);
                ComposerKt.sourceInformation($composer2, str2);
                Composer $this$cache$iv = $composer2;
                Object it$iv13 = $this$cache$iv.rememberedValue();
                if (it$iv13 == Composer.Companion.getEmpty()) {
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$39$lambda$38(showDeleteDialog$delegate);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv13);
                    it$iv13 = value$iv13;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv13, ComposableLambdaKt.rememberComposableLambda(-1201302406, z, new AnonymousClass11(providerRepository, groupId, function0, r0), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-673908356, z, new AnonymousClass12(r0), $composer2, 54), (Function2) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m272getLambda17$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(117182719, z, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.13
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C668@36873L82,668@36868L88:ModelGroupDetailScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(117182719, $changed2, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:668)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.model_group_detail_delete_named_group_confirm, new Object[]{group.getName()}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj2, Object obj3) {
                    return ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$40(groupId, providerRepository, function0, function1, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig ModelGroupDetailScreen$lambda$0(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    private static final boolean ModelGroupDetailScreen$lambda$3(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupDetailScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelGroupDetailScreen$lambda$7(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RoutingStrategy ModelGroupDetailScreen$lambda$11(MutableState<RoutingStrategy> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (RoutingStrategy) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FallbackStrategy ModelGroupDetailScreen$lambda$14(MutableState<FallbackStrategy> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (FallbackStrategy) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThinkingLevel ModelGroupDetailScreen$lambda$17(MutableState<ThinkingLevel> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ThinkingLevel) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer ModelGroupDetailScreen$lambda$20(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Integer) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> ModelGroupDetailScreen$lambda$23(MutableState<List<String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupDetailScreen$lambda$24(MutableState<List<String>> mutableState, List<String> list) {
        mutableState.setValue(list);
    }

    private static final String ModelGroupDetailScreen$lambda$26(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupDetailScreen$lambda$27(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final String ModelGroupDetailScreen$lambda$29(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ MutableState<Integer> $contextLimitTokens$delegate;
        final /* synthetic */ CoroutineScope $coroutineScope;
        final /* synthetic */ MutableState<ThinkingLevel> $defaultThinkingLevel$delegate;
        final /* synthetic */ MutableState<String> $entryToRemove$delegate;
        final /* synthetic */ MutableState<FallbackStrategy> $fallbackStrategy$delegate;
        final /* synthetic */ FocusManager $focusManager;
        final /* synthetic */ ModelGroup $group;
        final /* synthetic */ LazyListState $lazyListState;
        final /* synthetic */ MutableState<List<String>> $memberIds$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function0<Unit> $onAddModels;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ MutableState<String> $quotaSheetInstanceId$delegate;
        final /* synthetic */ ReorderableLazyListState $reorderState;
        final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;
        final /* synthetic */ SnackbarHostState $snackbarHostState;
        final /* synthetic */ MutableState<RoutingStrategy> $strategy$delegate;

        AnonymousClass4(LazyListState lazyListState, FocusManager focusManager, ModelGroup modelGroup, ProviderRepository providerRepository, CoroutineScope coroutineScope, MutableState<List<String>> mutableState, State<ProviderConfig> state, ReorderableLazyListState reorderableLazyListState, Function0<Unit> function0, MutableState<ThinkingLevel> mutableState2, MutableState<Integer> mutableState3, MutableState<String> mutableState4, SnackbarHostState snackbarHostState, MutableState<RoutingStrategy> mutableState5, MutableState<FallbackStrategy> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<Boolean> mutableState9) {
            this.$lazyListState = lazyListState;
            this.$focusManager = focusManager;
            this.$group = modelGroup;
            this.$providerRepository = providerRepository;
            this.$coroutineScope = coroutineScope;
            this.$memberIds$delegate = mutableState;
            this.$config$delegate = state;
            this.$reorderState = reorderableLazyListState;
            this.$onAddModels = function0;
            this.$defaultThinkingLevel$delegate = mutableState2;
            this.$contextLimitTokens$delegate = mutableState3;
            this.$name$delegate = mutableState4;
            this.$snackbarHostState = snackbarHostState;
            this.$strategy$delegate = mutableState5;
            this.$fallbackStrategy$delegate = mutableState6;
            this.$quotaSheetInstanceId$delegate = mutableState7;
            this.$entryToRemove$delegate = mutableState8;
            this.$showDeleteDialog$delegate = mutableState9;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C165@7639L27405,160@7484L27560:ModelGroupDetailScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1833591114, $dirty2, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:160)");
                }
                Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
                LazyListState lazyListState = this.$lazyListState;
                $composer.startReplaceGroup(824646566);
                ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$focusManager) | $composer.changedInstance(this.$group) | $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$coroutineScope) | $composer.changed(this.$memberIds$delegate) | $composer.changed(this.$config$delegate) | $composer.changed(this.$reorderState) | $composer.changed(this.$onAddModels) | $composer.changed(this.$defaultThinkingLevel$delegate) | $composer.changed(this.$contextLimitTokens$delegate);
                final FocusManager focusManager = this.$focusManager;
                final ModelGroup modelGroup = this.$group;
                final ProviderRepository providerRepository = this.$providerRepository;
                final CoroutineScope coroutineScope = this.$coroutineScope;
                final MutableState<String> mutableState = this.$name$delegate;
                final SnackbarHostState snackbarHostState = this.$snackbarHostState;
                final MutableState<RoutingStrategy> mutableState2 = this.$strategy$delegate;
                final MutableState<FallbackStrategy> mutableState3 = this.$fallbackStrategy$delegate;
                final MutableState<List<String>> mutableState4 = this.$memberIds$delegate;
                final ReorderableLazyListState reorderableLazyListState = this.$reorderState;
                final State<ProviderConfig> state = this.$config$delegate;
                final MutableState<String> mutableState5 = this.$quotaSheetInstanceId$delegate;
                final MutableState<String> mutableState6 = this.$entryToRemove$delegate;
                final Function0<Unit> function0 = this.$onAddModels;
                final MutableState<ThinkingLevel> mutableState7 = this.$defaultThinkingLevel$delegate;
                final MutableState<Integer> mutableState8 = this.$contextLimitTokens$delegate;
                final MutableState<Boolean> mutableState9 = this.$showDeleteDialog$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ModelGroupDetailScreenKt.AnonymousClass4.invoke$lambda$8$lambda$7(focusManager, modelGroup, providerRepository, coroutineScope, mutableState, snackbarHostState, mutableState2, mutableState3, mutableState4, reorderableLazyListState, state, mutableState5, mutableState6, function0, mutableState7, mutableState8, mutableState9, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierPadding, lazyListState, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 0, 508);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(final FocusManager $focusManager, final ModelGroup $group, final ProviderRepository $providerRepository, final CoroutineScope $coroutineScope, final MutableState $name$delegate, final SnackbarHostState $snackbarHostState, final MutableState $strategy$delegate, final MutableState $fallbackStrategy$delegate, final MutableState $memberIds$delegate, final ReorderableLazyListState $reorderState, final State $config$delegate, final MutableState $quotaSheetInstanceId$delegate, final MutableState $entryToRemove$delegate, final Function0 $onAddModels, final MutableState $defaultThinkingLevel$delegate, final MutableState $contextLimitTokens$delegate, MutableState $showDeleteDialog$delegate, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1389430133, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C169@7796L48,170@7875L84,171@7979L1019,168@7750L1248:ModelGroupDetailScreen.kt#jsbuih");
                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1389430133, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:168)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.model_group_detail_name, $composer, 0);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.model_group_detail_the_label_shown_in_the_model_picker_save, $composer, 0);
                        final FocusManager focusManager = $focusManager;
                        final ModelGroup modelGroup = $group;
                        final ProviderRepository providerRepository = $providerRepository;
                        final CoroutineScope coroutineScope = $coroutineScope;
                        final MutableState<String> mutableState = $name$delegate;
                        final SnackbarHostState snackbarHostState = $snackbarHostState;
                        SettingsComponentsKt.SettingsSection(strStringResource, strStringResource2, null, ComposableLambdaKt.rememberComposableLambda(1052258543, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$1.1

                            /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                            @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                            static final class C00281 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                final /* synthetic */ CoroutineScope $coroutineScope;
                                final /* synthetic */ FocusManager $focusManager;
                                final /* synthetic */ ModelGroup $group;
                                final /* synthetic */ MutableState<String> $name$delegate;
                                final /* synthetic */ ProviderRepository $providerRepository;
                                final /* synthetic */ SnackbarHostState $snackbarHostState;

                                C00281(FocusManager focusManager, ModelGroup modelGroup, ProviderRepository providerRepository, CoroutineScope coroutineScope, MutableState<String> mutableState, SnackbarHostState snackbarHostState) {
                                    this.$focusManager = focusManager;
                                    this.$group = modelGroup;
                                    this.$providerRepository = providerRepository;
                                    this.$coroutineScope = coroutineScope;
                                    this.$name$delegate = mutableState;
                                    this.$snackbarHostState = snackbarHostState;
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer, int $changed) {
                                    Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                                    ComposerKt.sourceInformation($composer, "C175@8149L13,178@8373L29,179@8473L458,173@8045L913:ModelGroupDetailScreen.kt#jsbuih");
                                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(938732817, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:173)");
                                        }
                                        String strModelGroupDetailScreen$lambda$7 = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$7(this.$name$delegate);
                                        $composer.startReplaceGroup(1848505825);
                                        ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                        final MutableState<String> mutableState = this.$name$delegate;
                                        Object it$iv = $composer.rememberedValue();
                                        if (it$iv == Composer.Companion.getEmpty()) {
                                            Object value$iv = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005a: CONSTRUCTOR (r13v3 'value$iv' java.lang.Object) = (r4v0 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[DECLARE_VAR, MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:176) call: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$1$1$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.4.1.1.1.1.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes28.dex
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 29 more
                                                */
                                            /*
                                                Method dump skipped, instruction units count: 351
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$1.AnonymousClass1.C00281.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$1$lambda$0(MutableState $name$delegate, String it) {
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            $name$delegate.setValue(it);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$3$lambda$2(FocusManager $focusManager, KeyboardActionScope $this$KeyboardActions) {
                                            Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
                                            FocusManager.clearFocus$default($focusManager, false, 1, (Object) null);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$5$lambda$4(ModelGroup $group, ProviderRepository $providerRepository, CoroutineScope $coroutineScope, MutableState $name$delegate, SnackbarHostState $snackbarHostState, FocusState focusState) {
                                            Intrinsics.checkNotNullParameter(focusState, "focusState");
                                            if (!focusState.isFocused() && !StringsKt.isBlank(ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$7($name$delegate)) && !Intrinsics.areEqual(ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$7($name$delegate), $group.getName())) {
                                                $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$7($name$delegate), (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : null));
                                                BuildersKt.launch$default($coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$1$1$1$3$1$1($snackbarHostState, null), 3, (Object) null);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer2, int $changed2) {
                                        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                        ComposerKt.sourceInformation($composer2, "C172@8019L961,172@8001L979:ModelGroupDetailScreen.kt#jsbuih");
                                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1052258543, $changed2, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:172)");
                                            }
                                            SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(938732817, true, new C00281(focusManager, modelGroup, providerRepository, coroutineScope, mutableState, snackbarHostState), $composer2, 54), $composer2, 48, 1);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer2.skipToGroupEnd();
                                    }
                                }, $composer, 54), $composer, 3072, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }
                    }), 3, (Object) null);
                    LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(326809026, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$2

                        /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                            static {
                                int[] iArr = new int[RoutingStrategy.values().length];
                                try {
                                    iArr[RoutingStrategy.fallback.ordinal()] = 1;
                                } catch (NoSuchFieldError e) {
                                }
                                try {
                                    iArr[RoutingStrategy.loadBalance.ordinal()] = 2;
                                } catch (NoSuchFieldError e2) {
                                }
                                $EnumSwitchMapping$0 = iArr;
                            }
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                            invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                            String str;
                            Intrinsics.checkNotNullParameter($this$item, "$this$item");
                            ComposerKt.sourceInformation($composer, "C195@9169L60,200@9534L989,194@9123L1400:ModelGroupDetailScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(326809026, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:194)");
                                }
                                String strStringResource = StringResources_androidKt.stringResource(R.string.model_group_detail_routing_strategy, $composer, 0);
                                switch (WhenMappings.$EnumSwitchMapping$0[ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$11($strategy$delegate).ordinal()]) {
                                    case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                                        str = "Try models in order. If one fails, advance to the next.";
                                        break;
                                    case 2:
                                        str = "Distribute sessions across models in the group.";
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                                SettingsComponentsKt.SettingsSection(strStringResource, str, null, ComposableLambdaKt.rememberComposableLambda(1737483046, true, new AnonymousClass1($providerRepository, $group, $strategy$delegate), $composer, 54), $composer, 3072, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer.skipToGroupEnd();
                        }

                        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ ModelGroup $group;
                            final /* synthetic */ ProviderRepository $providerRepository;
                            final /* synthetic */ MutableState<RoutingStrategy> $strategy$delegate;

                            AnonymousClass1(ProviderRepository providerRepository, ModelGroup modelGroup, MutableState<RoutingStrategy> mutableState) {
                                this.$providerRepository = providerRepository;
                                this.$group = modelGroup;
                                this.$strategy$delegate = mutableState;
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                ComposerKt.sourceInformation($composer, "C202@9607L52,204@9769L199,201@9556L435,210@10063L56,212@10232L205,209@10012L493:ModelGroupDetailScreen.kt#jsbuih");
                                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1737483046, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:201)");
                                    }
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.model_group_detail_fallback, $composer, 0);
                                    boolean z = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$11(this.$strategy$delegate) == RoutingStrategy.fallback;
                                    $composer.startReplaceGroup(273802908);
                                    ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$group);
                                    final ProviderRepository providerRepository = this.$providerRepository;
                                    final ModelGroup modelGroup = this.$group;
                                    final MutableState<RoutingStrategy> mutableState = this.$strategy$delegate;
                                    Object it$iv = $composer.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                        Object value$iv = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x007d: CONSTRUCTOR (r12v1 'value$iv' java.lang.Object) = 
                                              (r4v2 'providerRepository' com.openminis.app.data.repository.ProviderRepository A[DONT_INLINE])
                                              (r5v0 'modelGroup' com.openminis.app.data.model.ModelGroup A[DONT_INLINE])
                                              (r6v0 'mutableState' androidx.compose.runtime.MutableState<com.openminis.app.data.model.RoutingStrategy> A[DONT_INLINE])
                                             A[DECLARE_VAR, MD:(com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.model.ModelGroup, androidx.compose.runtime.MutableState):void (m)] (LINE:205) call: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$2$1$$ExternalSyntheticLambda0.<init>(com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.model.ModelGroup, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$2.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes28.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 29 more
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 256
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$2.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, ModelGroup $group, MutableState $strategy$delegate) {
                                        $strategy$delegate.setValue(RoutingStrategy.fallback);
                                        $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : RoutingStrategy.fallback, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : null));
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$3$lambda$2(ProviderRepository $providerRepository, ModelGroup $group, MutableState $strategy$delegate) {
                                        $strategy$delegate.setValue(RoutingStrategy.loadBalance);
                                        $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : RoutingStrategy.loadBalance, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : null));
                                        return Unit.INSTANCE;
                                    }
                                }
                            }), 3, (Object) null);
                            if (ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$11($strategy$delegate) == RoutingStrategy.fallback) {
                                LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(724000742, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$3

                                    /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                    public /* synthetic */ class WhenMappings {
                                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                        static {
                                            int[] iArr = new int[FallbackStrategy.values().length];
                                            try {
                                                iArr[FallbackStrategy.f0default.ordinal()] = 1;
                                            } catch (NoSuchFieldError e) {
                                            }
                                            try {
                                                iArr[FallbackStrategy.always.ordinal()] = 2;
                                            } catch (NoSuchFieldError e2) {
                                            }
                                            $EnumSwitchMapping$0 = iArr;
                                        }
                                    }

                                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
                                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                                        String str;
                                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                                        ComposerKt.sourceInformation($composer, "C225@10762L60,230@11169L1078,224@10712L1535:ModelGroupDetailScreen.kt#jsbuih");
                                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(724000742, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:224)");
                                            }
                                            String strStringResource = StringResources_androidKt.stringResource(R.string.model_group_detail_fallback_trigger, $composer, 0);
                                            switch (WhenMappings.$EnumSwitchMapping$0[ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$14($fallbackStrategy$delegate).ordinal()]) {
                                                case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                                                    str = "Fall back on rate limits (429) and server errors (5xx) only.";
                                                    break;
                                                case 2:
                                                    str = "Fall back on any error, including network and auth failures.";
                                                    break;
                                                default:
                                                    throw new NoWhenBranchMatchedException();
                                            }
                                            SettingsComponentsKt.SettingsSection(strStringResource, str, null, ComposableLambdaKt.rememberComposableLambda(-1938101942, true, new AnonymousClass1($providerRepository, $group, $fallbackStrategy$delegate), $composer, 54), $composer, 3072, 4);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer.skipToGroupEnd();
                                    }

                                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$3$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                        final /* synthetic */ MutableState<FallbackStrategy> $fallbackStrategy$delegate;
                                        final /* synthetic */ ModelGroup $group;
                                        final /* synthetic */ ProviderRepository $providerRepository;

                                        AnonymousClass1(ProviderRepository providerRepository, ModelGroup modelGroup, MutableState<FallbackStrategy> mutableState) {
                                            this.$providerRepository = providerRepository;
                                            this.$group = modelGroup;
                                            this.$fallbackStrategy$delegate = mutableState;
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                            ComposerKt.sourceInformation($composer, "C232@11250L39,234@11415L227,231@11195L474,240@11749L50,242@11924L225,239@11694L531:ModelGroupDetailScreen.kt#jsbuih");
                                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1938101942, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:231)");
                                                }
                                                String strStringResource = StringResources_androidKt.stringResource(R.string.common_default, $composer, 0);
                                                boolean z = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$14(this.$fallbackStrategy$delegate) == FallbackStrategy.f0default;
                                                $composer.startReplaceGroup(273855608);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$group);
                                                final ProviderRepository providerRepository = this.$providerRepository;
                                                final ModelGroup modelGroup = this.$group;
                                                final MutableState<FallbackStrategy> mutableState = this.$fallbackStrategy$delegate;
                                                Object it$iv = $composer.rememberedValue();
                                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                    Object value$iv = 
                                                    /*  JADX ERROR: Method code generation error
                                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x007d: CONSTRUCTOR (r12v1 'value$iv' java.lang.Object) = 
                                                          (r4v2 'providerRepository' com.openminis.app.data.repository.ProviderRepository A[DONT_INLINE])
                                                          (r5v0 'modelGroup' com.openminis.app.data.model.ModelGroup A[DONT_INLINE])
                                                          (r6v0 'mutableState' androidx.compose.runtime.MutableState<com.openminis.app.data.model.FallbackStrategy> A[DONT_INLINE])
                                                         A[DECLARE_VAR, MD:(com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.model.ModelGroup, androidx.compose.runtime.MutableState):void (m)] (LINE:235) call: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$3$1$$ExternalSyntheticLambda0.<init>(com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.model.ModelGroup, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$3.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes28.dex
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                        	... 29 more
                                                        */
                                                    /*
                                                        Method dump skipped, instruction units count: 256
                                                        To view this dump add '--comments-level debug' option
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$3.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                                }

                                                /* JADX INFO: Access modifiers changed from: private */
                                                public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, ModelGroup $group, MutableState $fallbackStrategy$delegate) {
                                                    $fallbackStrategy$delegate.setValue(FallbackStrategy.f0default);
                                                    $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : FallbackStrategy.f0default, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : null));
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: Access modifiers changed from: private */
                                                public static final Unit invoke$lambda$3$lambda$2(ProviderRepository $providerRepository, ModelGroup $group, MutableState $fallbackStrategy$delegate) {
                                                    $fallbackStrategy$delegate.setValue(FallbackStrategy.always);
                                                    $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : FallbackStrategy.always, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : null));
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }), 3, (Object) null);
                                    }
                                    LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-67594813, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$4
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                            invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter($this$item, "$this$item");
                                            ComposerKt.sourceInformation($composer, "C254@12389L30,256@12469L79,257@12592L10,258@12657L11,255@12436L406:ModelGroupDetailScreen.kt#jsbuih");
                                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                                $composer.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-67594813, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:254)");
                                            }
                                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $composer, 6);
                                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.model_group_detail_models_header_count, new Object[]{Integer.valueOf(ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23($memberIds$delegate).size())}, $composer, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(6)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 196656, 0, 65496);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), 3, (Object) null);
                                    if (!ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23($memberIds$delegate).isEmpty()) {
                                        final List items$iv = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23($memberIds$delegate);
                                        final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$$ExternalSyntheticLambda1
                                            public final Object invoke(Object obj, Object obj2) {
                                                return ModelGroupDetailScreenKt.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$0(((Integer) obj).intValue(), (String) obj2);
                                            }
                                        };
                                        $this$LazyColumn.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$invoke$lambda$8$lambda$7$$inlined$itemsIndexed$default$1
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                                return invoke(((Number) p1).intValue());
                                            }

                                            public final Object invoke(int index) {
                                                return key$iv.invoke(Integer.valueOf(index), items$iv.get(index));
                                            }
                                        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$invoke$lambda$8$lambda$7$$inlined$itemsIndexed$default$2
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                                return invoke(((Number) p1).intValue());
                                            }

                                            public final Object invoke(int index) {
                                                items$iv.get(index);
                                                return null;
                                            }
                                        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$invoke$lambda$8$lambda$7$$inlined$itemsIndexed$default$3
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                                                Object next;
                                                Composer $composer2;
                                                Object next2;
                                                ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                                                int $dirty = $changed;
                                                if (($changed & 6) == 0) {
                                                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                                                }
                                                if (($changed & 48) == 0) {
                                                    $dirty |= $composer.changed(it) ? 32 : 16;
                                                }
                                                if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                                                    }
                                                    int $changed2 = ($dirty & 14) | ($dirty & 112);
                                                    final String entryId = (String) items$iv.get(it);
                                                    $composer.startReplaceGroup(1768622349);
                                                    ComposerKt.sourceInformation($composer, "C:ModelGroupDetailScreen.kt#jsbuih");
                                                    Iterator<T> it2 = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$0($config$delegate).getModelEntries().iterator();
                                                    do {
                                                        if (!it2.hasNext()) {
                                                            next = null;
                                                            break;
                                                        }
                                                        next = it2.next();
                                                    } while (!Intrinsics.areEqual(((ModelEntry) next).getId(), entryId));
                                                    ModelEntry modelEntryResolve = (ModelEntry) next;
                                                    if (modelEntryResolve == null) {
                                                        modelEntryResolve = SystemVoiceEntries.INSTANCE.resolve(entryId);
                                                    }
                                                    final ModelEntry entry = modelEntryResolve;
                                                    if (entry == null) {
                                                        $composer.startReplaceGroup(1768638282);
                                                        ComposerKt.sourceInformation($composer, "290@14284L2322,290@14239L2367");
                                                        ReorderableLazyListState reorderableLazyListState = $reorderState;
                                                        final MutableState mutableState = $memberIds$delegate;
                                                        final ProviderRepository providerRepository = $providerRepository;
                                                        final ModelGroup modelGroup = $group;
                                                        ReorderableLazyListKt.ReorderableItem($this$items, reorderableLazyListState, entryId, (Modifier) null, false, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1281112456, true, new Function4<ReorderableCollectionItemScope, Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$1
                                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                                                invoke((ReorderableCollectionItemScope) p1, ((Boolean) p2).booleanValue(), (Composer) p3, ((Number) p4).intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(ReorderableCollectionItemScope $this$ReorderableItem, boolean z, Composer $composer3, int $changed3) {
                                                                Intrinsics.checkNotNullParameter($this$ReorderableItem, "$this$ReorderableItem");
                                                                ComposerKt.sourceInformation($composer3, "C298@14738L500,314@15731L818,291@14319L2261:ModelGroupDetailScreen.kt#jsbuih");
                                                                if (($changed3 & 129) != 128 || !$composer3.getSkipping()) {
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventStart(-1281112456, $changed3, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:291)");
                                                                    }
                                                                    Function2<Composer, Integer, Unit> function2M274getLambda3$app_githubDebug = ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m274getLambda3$app_githubDebug();
                                                                    final String str = entryId;
                                                                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(83780983, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$1.1
                                                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                            invoke((Composer) p1, ((Number) p2).intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer $composer4, int $changed4) {
                                                                            ComposerKt.sourceInformation($composer4, "C301@14893L10,302@14978L11,299@14776L428:ModelGroupDetailScreen.kt#jsbuih");
                                                                            if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventStart(83780983, $changed4, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:299)");
                                                                                }
                                                                                TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                                                                                TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, labelSmall, $composer4, 0, 3120, 55290);
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventEnd();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                            $composer4.skipToGroupEnd();
                                                                        }
                                                                    }, $composer3, 54);
                                                                    Function2<Composer, Integer, Unit> function2M275getLambda4$app_githubDebug = ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m275getLambda4$app_githubDebug();
                                                                    final MutableState<List<String>> mutableState2 = mutableState;
                                                                    final String str2 = entryId;
                                                                    final ProviderRepository providerRepository2 = providerRepository;
                                                                    final ModelGroup modelGroup2 = modelGroup;
                                                                    ListItemKt.ListItem-HXNGIdc(function2M274getLambda3$app_githubDebug, (Modifier) null, (Function2) null, function2RememberComposableLambda, function2M275getLambda4$app_githubDebug, ComposableLambdaKt.rememberComposableLambda(-594358987, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$1.2
                                                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                            invoke((Composer) p1, ((Number) p2).intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer $composer4, int $changed4) {
                                                                            ComposerKt.sourceInformation($composer4, "C315@15790L327,315@15769L746:ModelGroupDetailScreen.kt#jsbuih");
                                                                            if (($changed4 & 3) == 2 && $composer4.getSkipping()) {
                                                                                $composer4.skipToGroupEnd();
                                                                                return;
                                                                            }
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventStart(-594358987, $changed4, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:315)");
                                                                            }
                                                                            $composer4.startReplaceGroup(1848750651);
                                                                            ComposerKt.sourceInformation($composer4, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                                            boolean invalid$iv = $composer4.changed(mutableState2) | $composer4.changed(str2) | $composer4.changedInstance(providerRepository2) | $composer4.changedInstance(modelGroup2);
                                                                            final ProviderRepository providerRepository3 = providerRepository2;
                                                                            final ModelGroup modelGroup3 = modelGroup2;
                                                                            final MutableState<List<String>> mutableState3 = mutableState2;
                                                                            final String str3 = str2;
                                                                            Object it$iv = $composer4.rememberedValue();
                                                                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                                                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$1$2$1$1
                                                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                                                        m567invoke();
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                    public final void m567invoke() {
                                                                                        List newIds = CollectionsKt.toMutableList(ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23(mutableState3));
                                                                                        newIds.remove(str3);
                                                                                        ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$24(mutableState3, newIds);
                                                                                        ProviderRepository providerRepository4 = providerRepository3;
                                                                                        ModelGroup modelGroup4 = modelGroup3;
                                                                                        providerRepository4.updateGroup(modelGroup4.copy((251 & 1) != 0 ? modelGroup4.id : null, (251 & 2) != 0 ? modelGroup4.name : null, (251 & 4) != 0 ? modelGroup4.memberEntryIds : CollectionsKt.toMutableList(newIds), (251 & 8) != 0 ? modelGroup4.strategy : null, (251 & 16) != 0 ? modelGroup4.fallbackStrategy : null, (251 & 32) != 0 ? modelGroup4.defaultThinkingLevel : null, (251 & 64) != 0 ? modelGroup4.contextLimitTokens : null, (251 & 128) != 0 ? modelGroup4.lastContextLimitTokens : null));
                                                                                    }
                                                                                };
                                                                                $composer4.updateRememberedValue(value$iv);
                                                                                it$iv = value$iv;
                                                                            }
                                                                            $composer4.endReplaceGroup();
                                                                            IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m276getLambda5$app_githubDebug(), $composer4, 196608, 30);
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventEnd();
                                                                            }
                                                                        }
                                                                    }, $composer3, 54), (ListItemColors) null, 0.0f, 0.0f, $composer3, 224262, 454);
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventEnd();
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                $composer3.skipToGroupEnd();
                                                            }
                                                        }, $composer, 54), $composer, ($changed2 & 14) | 1572864 | ($changed2 & 896), 28);
                                                        $composer.endReplaceGroup();
                                                        $composer2 = $composer;
                                                    } else {
                                                        $composer2 = $composer;
                                                        $composer2.startReplaceGroup(1771211282);
                                                        ComposerKt.sourceInformation($composer2, "340@17427L34,342@17532L4450,342@17487L4495");
                                                        Iterator<T> it3 = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$0($config$delegate).getInstances().iterator();
                                                        do {
                                                            if (!it3.hasNext()) {
                                                                next2 = null;
                                                                break;
                                                            }
                                                            next2 = it3.next();
                                                        } while (!Intrinsics.areEqual(((ProviderInstance) next2).getId(), entry.getProviderInstanceId()));
                                                        final ProviderInstance instance = (ProviderInstance) next2;
                                                        final String instanceLabel = instance != null ? instance.getLabel() : null;
                                                        final boolean providerDisabled = (instance == null || instance.isEnabled()) ? false : true;
                                                        final boolean notListed = entry.isUnavailableFromProvider();
                                                        $composer2.startReplaceGroup(334250552);
                                                        ComposerKt.sourceInformation($composer2, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                        Object it$iv = $composer2.rememberedValue();
                                                        if (it$iv == Composer.Companion.getEmpty()) {
                                                            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                                                            $composer2.updateRememberedValue(value$iv);
                                                            it$iv = value$iv;
                                                        }
                                                        final MutableState showMenu$delegate = (MutableState) it$iv;
                                                        $composer2.endReplaceGroup();
                                                        ReorderableLazyListState reorderableLazyListState2 = $reorderState;
                                                        final MutableState mutableState2 = $quotaSheetInstanceId$delegate;
                                                        final MutableState mutableState3 = $entryToRemove$delegate;
                                                        ReorderableLazyListKt.ReorderableItem($this$items, reorderableLazyListState2, entryId, (Modifier) null, false, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(289557249, true, new Function4<ReorderableCollectionItemScope, Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2
                                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                                                invoke((ReorderableCollectionItemScope) p1, ((Boolean) p2).booleanValue(), (Composer) p3, ((Number) p4).intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(final ReorderableCollectionItemScope $this$ReorderableItem, boolean z, Composer $composer3, int $changed3) {
                                                                Intrinsics.checkNotNullParameter($this$ReorderableItem, "$this$ReorderableItem");
                                                                ComposerKt.sourceInformation($composer3, "C345@17735L1392,364@19181L949,379@20181L447,387@20680L1245,343@17567L4389:ModelGroupDetailScreen.kt#jsbuih");
                                                                int $dirty2 = $changed3;
                                                                if (($changed3 & 6) == 0) {
                                                                    $dirty2 |= $composer3.changed($this$ReorderableItem) ? 4 : 2;
                                                                }
                                                                int $dirty3 = $dirty2;
                                                                if (($dirty3 & 131) != 130 || !$composer3.getSkipping()) {
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventStart(289557249, $dirty3, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:343)");
                                                                    }
                                                                    Modifier modifierAlpha = AlphaKt.alpha(Modifier.Companion, (providerDisabled || notListed) ? 0.4f : 1.0f);
                                                                    final ModelEntry modelEntry = entry;
                                                                    final ProviderInstance providerInstance = instance;
                                                                    final boolean z2 = providerDisabled;
                                                                    final MutableState<String> mutableState4 = mutableState2;
                                                                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1681146141, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2.1
                                                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                            invoke((Composer) p1, ((Number) p2).intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer $composer4, int $changed4) {
                                                                            ComposerKt.sourceInformation($composer4, "C350@18140L33,351@18222L832,349@18078L1015:ModelGroupDetailScreen.kt#jsbuih");
                                                                            if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventStart(-1681146141, $changed4, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:349)");
                                                                                }
                                                                                final ModelEntry modelEntry2 = modelEntry;
                                                                                Function3 function3RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1939500216, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.4.1.1.6.2.1.1
                                                                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                                                                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    public final void invoke(RowScope $this$FitOrWrapLine, Composer $composer5, int $changed5) {
                                                                                        Intrinsics.checkNotNullParameter($this$FitOrWrapLine, "$this$FitOrWrapLine");
                                                                                        ComposerKt.sourceInformation($composer5, "C350@18142L29:ModelGroupDetailScreen.kt#jsbuih");
                                                                                        if (($changed5 & 17) == 16 && $composer5.getSkipping()) {
                                                                                            $composer5.skipToGroupEnd();
                                                                                            return;
                                                                                        }
                                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                                            ComposerKt.traceEventStart(-1939500216, $changed5, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:350)");
                                                                                        }
                                                                                        TextKt.Text--4IGK_g(modelEntry2.getModel().getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                                            ComposerKt.traceEventEnd();
                                                                                        }
                                                                                    }
                                                                                }, $composer4, 54);
                                                                                final ProviderInstance providerInstance2 = providerInstance;
                                                                                final boolean z3 = z2;
                                                                                final ModelEntry modelEntry3 = modelEntry;
                                                                                final MutableState<String> mutableState5 = mutableState4;
                                                                                FitOrWrapLineKt.FitOrWrapLine-ZUYZQmM((Modifier) null, 0.0f, 0.0f, (Function2) null, function3RememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(1853619745, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt.ModelGroupDetailScreen.4.1.1.6.2.1.2
                                                                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                                        invoke((Composer) p1, ((Number) p2).intValue());
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    public final void invoke(Composer $composer5, int $changed5) {
                                                                                        ComposerKt.sourceInformation($composer5, "C359@18915L51,356@18674L292:ModelGroupDetailScreen.kt#jsbuih");
                                                                                        if (($changed5 & 3) != 2 || !$composer5.getSkipping()) {
                                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                                ComposerKt.traceEventStart(1853619745, $changed5, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:355)");
                                                                                            }
                                                                                            if (providerInstance2 != null && !z3) {
                                                                                                String providerInstanceId = modelEntry3.getProviderInstanceId();
                                                                                                String id = modelEntry3.getModel().getId();
                                                                                                $composer5.startReplaceGroup(-929477690);
                                                                                                ComposerKt.sourceInformation($composer5, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                                                                boolean invalid$iv = $composer5.changedInstance(modelEntry3);
                                                                                                final ModelEntry modelEntry4 = modelEntry3;
                                                                                                final MutableState<String> mutableState6 = mutableState5;
                                                                                                Object it$iv2 = $composer5.rememberedValue();
                                                                                                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                                                                                                    Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2$1$2$1$1
                                                                                                        public /* bridge */ /* synthetic */ Object invoke() {
                                                                                                            m568invoke();
                                                                                                            return Unit.INSTANCE;
                                                                                                        }

                                                                                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                                        public final void m568invoke() {
                                                                                                            mutableState6.setValue(modelEntry4.getProviderInstanceId());
                                                                                                        }
                                                                                                    };
                                                                                                    $composer5.updateRememberedValue(value$iv2);
                                                                                                    it$iv2 = value$iv2;
                                                                                                }
                                                                                                $composer5.endReplaceGroup();
                                                                                                QuotaPickerHintsKt.ModelQuotaMemberPill(providerInstanceId, id, (Function0) it$iv2, $composer5, 0);
                                                                                            }
                                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                                ComposerKt.traceEventEnd();
                                                                                                return;
                                                                                            }
                                                                                            return;
                                                                                        }
                                                                                        $composer5.skipToGroupEnd();
                                                                                    }
                                                                                }, $composer4, 54), $composer4, 221184, 15);
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventEnd();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                            $composer4.skipToGroupEnd();
                                                                        }
                                                                    }, $composer3, 54);
                                                                    final boolean z3 = providerDisabled;
                                                                    final boolean z4 = notListed;
                                                                    final String str = instanceLabel;
                                                                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(442932672, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2.2
                                                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                            invoke((Composer) p1, ((Number) p2).intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer $composer4, int $changed4) {
                                                                            Function0 factory$iv$iv$iv;
                                                                            String str2;
                                                                            ComposerKt.sourceInformation($composer4, "C:ModelGroupDetailScreen.kt#jsbuih");
                                                                            if (($changed4 & 3) == 2 && $composer4.getSkipping()) {
                                                                                $composer4.skipToGroupEnd();
                                                                                return;
                                                                            }
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventStart(442932672, $changed4, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:365)");
                                                                            }
                                                                            if (z3 || z4) {
                                                                                $composer4.startReplaceGroup(1480144147);
                                                                                ComposerKt.sourceInformation($composer4, "366@19296L651");
                                                                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                                                                                String str3 = str;
                                                                                boolean z5 = z3;
                                                                                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                                                Modifier modifier$iv = Modifier.Companion;
                                                                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                                                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                                                                int $changed$iv$iv = (384 << 3) & 112;
                                                                                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                                                                CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                                                                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                                                                                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                                                                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                                                                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                                                if (!($composer4.getApplier() instanceof Applier)) {
                                                                                    ComposablesKt.invalidApplier();
                                                                                }
                                                                                $composer4.startReusableNode();
                                                                                if ($composer4.getInserting()) {
                                                                                    factory$iv$iv$iv = factory$iv$iv$iv2;
                                                                                    $composer4.createNode(factory$iv$iv$iv);
                                                                                } else {
                                                                                    factory$iv$iv$iv = factory$iv$iv$iv2;
                                                                                    $composer4.useNode();
                                                                                }
                                                                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                                                                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                                                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                                                                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                                                                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                                                                                }
                                                                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                                                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                                                                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                                                RowScope rowScope = RowScopeInstance.INSTANCE;
                                                                                int i2 = ((384 >> 6) & 112) | 6;
                                                                                ComposerKt.sourceInformationMarkerStart($composer4, 1251452113, "C367@19394L25,371@19749L11,372@19838L10,368@19464L441:ModelGroupDetailScreen.kt#jsbuih");
                                                                                TextKt.Text--4IGK_g(str3 == null ? "" : str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                                                                $composer4.startReplaceGroup(-929458286);
                                                                                ComposerKt.sourceInformation($composer4, "370@19624L53");
                                                                                if (z5) {
                                                                                    str2 = " · Provider disabled";
                                                                                } else {
                                                                                    str2 = " · " + StringResources_androidKt.stringResource(R.string.model_not_listed_by_provider, $composer4, 0);
                                                                                }
                                                                                $composer4.endReplaceGroup();
                                                                                TextKt.Text--4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 0, 65530);
                                                                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                                $composer4.endNode();
                                                                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                                $composer4.endReplaceGroup();
                                                                            } else {
                                                                                $composer4.startReplaceGroup(1480855845);
                                                                                ComposerKt.sourceInformation($composer4, "376@20033L25");
                                                                                String str4 = str;
                                                                                TextKt.Text--4IGK_g(str4 == null ? "" : str4, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                                                                $composer4.endReplaceGroup();
                                                                            }
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventEnd();
                                                                            }
                                                                        }
                                                                    }, $composer3, 54);
                                                                    Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1150958943, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2.3
                                                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                            invoke((Composer) p1, ((Number) p2).intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer $composer4, int $changed4) {
                                                                            ComposerKt.sourceInformation($composer4, "C382@20360L2,380@20219L375:ModelGroupDetailScreen.kt#jsbuih");
                                                                            if (($changed4 & 3) != 2 || !$composer4.getSkipping()) {
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventStart(1150958943, $changed4, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:380)");
                                                                                }
                                                                                Modifier modifierDraggableHandle$default = ReorderableCollectionItemScope.DefaultImpls.draggableHandle$default($this$ReorderableItem, Modifier.Companion, false, (MutableInteractionSource) null, (Function1) null, (Function0) null, 15, (Object) null);
                                                                                $composer4.startReplaceGroup(1848896566);
                                                                                ComposerKt.sourceInformation($composer4, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                                                Object it$iv2 = $composer4.rememberedValue();
                                                                                if (it$iv2 == Composer.Companion.getEmpty()) {
                                                                                    Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2$3$1$1
                                                                                        public /* bridge */ /* synthetic */ Object invoke() {
                                                                                            m569invoke();
                                                                                            return Unit.INSTANCE;
                                                                                        }

                                                                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                        public final void m569invoke() {
                                                                                        }
                                                                                    };
                                                                                    $composer4.updateRememberedValue(value$iv2);
                                                                                    it$iv2 = value$iv2;
                                                                                }
                                                                                $composer4.endReplaceGroup();
                                                                                IconButtonKt.IconButton((Function0) it$iv2, modifierDraggableHandle$default, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m277getLambda6$app_githubDebug(), $composer4, 196614, 28);
                                                                                if (ComposerKt.isTraceInProgress()) {
                                                                                    ComposerKt.traceEventEnd();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                            $composer4.skipToGroupEnd();
                                                                        }
                                                                    }, $composer3, 54);
                                                                    final MutableState<Boolean> mutableState5 = showMenu$delegate;
                                                                    final String str2 = entryId;
                                                                    final MutableState<String> mutableState6 = mutableState3;
                                                                    ListItemKt.ListItem-HXNGIdc(function2RememberComposableLambda, modifierAlpha, (Function2) null, function2RememberComposableLambda2, function2RememberComposableLambda3, ComposableLambdaKt.rememberComposableLambda(1858985214, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2.4
                                                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                            invoke((Composer) p1, ((Number) p2).intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer $composer4, int $changed4) {
                                                                            Function0 factory$iv$iv$iv;
                                                                            ComposerKt.sourceInformation($composer4, "C388@20718L1173:ModelGroupDetailScreen.kt#jsbuih");
                                                                            if (($changed4 & 3) == 2 && $composer4.getSkipping()) {
                                                                                $composer4.skipToGroupEnd();
                                                                                return;
                                                                            }
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventStart(1858985214, $changed4, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:388)");
                                                                            }
                                                                            final MutableState<Boolean> mutableState7 = mutableState5;
                                                                            final String str3 = str2;
                                                                            final MutableState<String> mutableState8 = mutableState6;
                                                                            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                                                            Modifier modifier$iv = Modifier.Companion;
                                                                            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                                                                            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                                                            int $changed$iv$iv = (0 << 3) & 112;
                                                                            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                                                            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                                                                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                                                                            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                                                                            int $i$f$Box = $changed$iv$iv << 6;
                                                                            int $changed$iv$iv$iv = ($i$f$Box & 896) | 6;
                                                                            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                                            if (!($composer4.getApplier() instanceof Applier)) {
                                                                                ComposablesKt.invalidApplier();
                                                                            }
                                                                            $composer4.startReusableNode();
                                                                            if ($composer4.getInserting()) {
                                                                                factory$iv$iv$iv = factory$iv$iv$iv2;
                                                                                $composer4.createNode(factory$iv$iv$iv);
                                                                            } else {
                                                                                factory$iv$iv$iv = factory$iv$iv$iv2;
                                                                                $composer4.useNode();
                                                                            }
                                                                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                                                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                                                            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                                                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                                                                            }
                                                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                                                            int i = ($changed$iv$iv$iv >> 6) & 14;
                                                                            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                                                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                                                                            int i2 = ((0 >> 6) & 112) | 6;
                                                                            ComposerKt.sourceInformationMarkerStart($composer4, 1252829071, "C389@20785L19,389@20764L237,394@21213L20,395@21277L576,392@21074L779:ModelGroupDetailScreen.kt#jsbuih");
                                                                            $composer4.startReplaceGroup(-929417882);
                                                                            ComposerKt.sourceInformation($composer4, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                                            Object value$iv2 = $composer4.rememberedValue();
                                                                            if (value$iv2 == Composer.Companion.getEmpty()) {
                                                                                value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2$4$1$1$1
                                                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                                                        m570invoke();
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                    public final void m570invoke() {
                                                                                        ModelGroupDetailScreenKt.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$6$lambda$5(mutableState7, true);
                                                                                    }
                                                                                };
                                                                                $composer4.updateRememberedValue(value$iv2);
                                                                            }
                                                                            $composer4.endReplaceGroup();
                                                                            IconButtonKt.IconButton((Function0) value$iv2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m278getLambda7$app_githubDebug(), $composer4, 196614, 30);
                                                                            boolean zInvoke$lambda$8$lambda$7$lambda$6$lambda$4 = ModelGroupDetailScreenKt.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$6$lambda$4(mutableState7);
                                                                            $composer4.startReplaceGroup(-929404185);
                                                                            ComposerKt.sourceInformation($composer4, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                                            Object value$iv3 = $composer4.rememberedValue();
                                                                            if (value$iv3 == Composer.Companion.getEmpty()) {
                                                                                value$iv3 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2$4$1$2$1
                                                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                                                        m571invoke();
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                    public final void m571invoke() {
                                                                                        ModelGroupDetailScreenKt.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$6$lambda$5(mutableState7, false);
                                                                                    }
                                                                                };
                                                                                $composer4.updateRememberedValue(value$iv3);
                                                                            }
                                                                            $composer4.endReplaceGroup();
                                                                            MinisMenuKt.MinisMenu--PrWQFw(zInvoke$lambda$8$lambda$7$lambda$6$lambda$4, (Function0) value$iv3, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-719370702, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2$4$1$3
                                                                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                                                                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                                                                    return Unit.INSTANCE;
                                                                                }

                                                                                public final void invoke(ColumnScope $this$MinisMenu, Composer $composer5, int $changed5) {
                                                                                    Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
                                                                                    ComposerKt.sourceInformation($composer5, "C398@21568L196,396@21323L488:ModelGroupDetailScreen.kt#jsbuih");
                                                                                    if (($changed5 & 17) != 16 || !$composer5.getSkipping()) {
                                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                                            ComposerKt.traceEventStart(-719370702, $changed5, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:396)");
                                                                                        }
                                                                                        Function2<Composer, Integer, Unit> function2M279getLambda8$app_githubDebug = ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m279getLambda8$app_githubDebug();
                                                                                        $composer5.startReplaceGroup(134194550);
                                                                                        ComposerKt.sourceInformation($composer5, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                                                        boolean invalid$iv = $composer5.changed(str3);
                                                                                        final String str4 = str3;
                                                                                        final MutableState<Boolean> mutableState9 = mutableState7;
                                                                                        final MutableState<String> mutableState10 = mutableState8;
                                                                                        Object it$iv2 = $composer5.rememberedValue();
                                                                                        if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                                                                                            Object value$iv4 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$6$2$4$1$3$1$1
                                                                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                                                                    m572invoke();
                                                                                                    return Unit.INSTANCE;
                                                                                                }

                                                                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                                public final void m572invoke() {
                                                                                                    ModelGroupDetailScreenKt.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$6$lambda$5(mutableState9, false);
                                                                                                    ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$27(mutableState10, str4);
                                                                                                }
                                                                                            };
                                                                                            $composer5.updateRememberedValue(value$iv4);
                                                                                            it$iv2 = value$iv4;
                                                                                        }
                                                                                        $composer5.endReplaceGroup();
                                                                                        AndroidMenu_androidKt.DropdownMenuItem(function2M279getLambda8$app_githubDebug, (Function0) it$iv2, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer5, 6, 508);
                                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                                            ComposerKt.traceEventEnd();
                                                                                            return;
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    $composer5.skipToGroupEnd();
                                                                                }
                                                                            }, $composer4, 54), $composer4, 48, 3072, 8188);
                                                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                            $composer4.endNode();
                                                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventEnd();
                                                                            }
                                                                        }
                                                                    }, $composer3, 54), (ListItemColors) null, 0.0f, 0.0f, $composer3, 224262, 452);
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventEnd();
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                $composer3.skipToGroupEnd();
                                                            }
                                                        }, $composer2, 54), $composer2, ($changed2 & 14) | 1572864 | ($changed2 & 896), 28);
                                                        $composer2.endReplaceGroup();
                                                    }
                                                    $composer2.endReplaceGroup();
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                $composer.skipToGroupEnd();
                                            }
                                        }));
                                    } else {
                                        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m273getLambda2$app_githubDebug(), 3, (Object) null);
                                    }
                                    LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-461998652, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$7
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                            invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter($this$item, "$this$item");
                                            ComposerKt.sourceInformation($composer, "C420@22628L30,421@22675L316:ModelGroupDetailScreen.kt#jsbuih");
                                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-461998652, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:420)");
                                                }
                                                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                                                MinisButtonKt.MinisOutlinedButton($onAddModels, PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m280getLambda9$app_githubDebug(), $composer, 805306416, 508);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer.skipToGroupEnd();
                                        }
                                    }), 3, (Object) null);
                                    LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-856402491, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$8
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                            invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                                            Intrinsics.checkNotNullParameter($this$item, "$this$item");
                                            ComposerKt.sourceInformation($composer, "C434@23169L60,435@23260L67,436@23347L10747,433@23123L10971:ModelGroupDetailScreen.kt#jsbuih");
                                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-856402491, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:433)");
                                                }
                                                SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.model_group_detail_session_defaults, $composer, 0), StringResources_androidKt.stringResource(R.string.model_group_detail_session_defaults_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(554271529, true, new AnonymousClass1($defaultThinkingLevel$delegate, $providerRepository, $group, $contextLimitTokens$delegate, $config$delegate), $composer, 54), $composer, 3072, 4);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer.skipToGroupEnd();
                                        }

                                        /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$8$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                        @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                            final /* synthetic */ State<ProviderConfig> $config$delegate;
                                            final /* synthetic */ MutableState<Integer> $contextLimitTokens$delegate;
                                            final /* synthetic */ MutableState<ThinkingLevel> $defaultThinkingLevel$delegate;
                                            final /* synthetic */ ModelGroup $group;
                                            final /* synthetic */ ProviderRepository $providerRepository;

                                            AnonymousClass1(MutableState<ThinkingLevel> mutableState, ProviderRepository providerRepository, ModelGroup modelGroup, MutableState<Integer> mutableState2, State<ProviderConfig> state) {
                                                this.$defaultThinkingLevel$delegate = mutableState;
                                                this.$providerRepository = providerRepository;
                                                this.$group = modelGroup;
                                                this.$contextLimitTokens$delegate = mutableState2;
                                                this.$config$delegate = state;
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX WARN: Code duplicated, block: B:121:0x025a A[SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:85:0x0257  */
                                            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                                                boolean z;
                                                String str;
                                                Object maxElem$iv;
                                                Object next;
                                                ModelEntry it;
                                                Iterable $this$filter$iv;
                                                boolean z2;
                                                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                                                ComposerKt.sourceInformation($composer, "C439@23492L60,441@23648L427,438@23441L843,555@31291L64,557@31449L1546,554@31240L1958,591@33386L53,592@33487L55,593@33588L439,589@33265L789:ModelGroupDetailScreen.kt#jsbuih");
                                                if (($changed & 17) == 16 && $composer.getSkipping()) {
                                                    $composer.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(554271529, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupDetailScreen.kt:437)");
                                                }
                                                boolean reasoningEnabled = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$17(this.$defaultThinkingLevel$delegate) != null;
                                                String strStringResource = StringResources_androidKt.stringResource(R.string.model_group_detail_enable_reasoning, $composer, 0);
                                                $composer.startReplaceGroup(274247264);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                boolean invalid$iv = $composer.changed(this.$defaultThinkingLevel$delegate) | $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$group);
                                                final ProviderRepository providerRepository = this.$providerRepository;
                                                final ModelGroup modelGroup = this.$group;
                                                final MutableState<ThinkingLevel> mutableState = this.$defaultThinkingLevel$delegate;
                                                Object it$iv = $composer.rememberedValue();
                                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                    Object value$iv = 
                                                    /*  JADX ERROR: Method code generation error
                                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0083: CONSTRUCTOR (r12v0 'value$iv' java.lang.Object) = 
                                                          (r3v4 'providerRepository' com.openminis.app.data.repository.ProviderRepository A[DONT_INLINE])
                                                          (r4v0 'modelGroup' com.openminis.app.data.model.ModelGroup A[DONT_INLINE])
                                                          (r5v0 'mutableState' androidx.compose.runtime.MutableState<com.openminis.app.data.model.ThinkingLevel> A[DONT_INLINE])
                                                         A[DECLARE_VAR, MD:(com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.model.ModelGroup, androidx.compose.runtime.MutableState):void (m)] (LINE:442) call: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$8$1$$ExternalSyntheticLambda0.<init>(com.openminis.app.data.repository.ProviderRepository, com.openminis.app.data.model.ModelGroup, androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$8.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes28.dex
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$8$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                        	... 25 more
                                                        */
                                                    /*
                                                        Method dump skipped, instruction units count: 947
                                                        To view this dump add '--comments-level debug' option
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$8.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                                }

                                                /* JADX INFO: Access modifiers changed from: private */
                                                public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, ModelGroup $group, MutableState $defaultThinkingLevel$delegate, boolean on) {
                                                    ThinkingLevel newLevel = on ? ThinkingLevel.MEDIUM : null;
                                                    $defaultThinkingLevel$delegate.setValue(newLevel);
                                                    $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : newLevel, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : null));
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: Access modifiers changed from: private */
                                                public static final Unit invoke$lambda$10$lambda$9(ModelGroup $group, ProviderRepository $providerRepository, MutableState $contextLimitTokens$delegate, boolean on) {
                                                    Integer lastContextLimitTokens;
                                                    if (!on) {
                                                        Integer stash = ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$20($contextLimitTokens$delegate);
                                                        $contextLimitTokens$delegate.setValue(null);
                                                        if (stash != null) {
                                                            lastContextLimitTokens = stash;
                                                        } else {
                                                            lastContextLimitTokens = $group.getLastContextLimitTokens();
                                                        }
                                                        $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : lastContextLimitTokens));
                                                    } else {
                                                        Integer lastContextLimitTokens2 = $group.getLastContextLimitTokens();
                                                        int restored = lastContextLimitTokens2 != null ? lastContextLimitTokens2.intValue() : 100000;
                                                        $contextLimitTokens$delegate.setValue(Integer.valueOf(restored));
                                                        $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : Integer.valueOf(restored), (251 & 128) != 0 ? $group.lastContextLimitTokens : Integer.valueOf(restored)));
                                                    }
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: Access modifiers changed from: private */
                                                public static final Unit invoke$lambda$12$lambda$11(ProviderRepository $providerRepository, ModelGroup $group, MutableState $contextLimitTokens$delegate, int newTokens) {
                                                    $contextLimitTokens$delegate.setValue(Integer.valueOf(newTokens));
                                                    $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : null, (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : Integer.valueOf(newTokens), (251 & 128) != 0 ? $group.lastContextLimitTokens : Integer.valueOf(newTokens)));
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }), 3, (Object) null);
                                        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1250806330, true, new ModelGroupDetailScreenKt$ModelGroupDetailScreen$4$1$1$9($showDeleteDialog$delegate)), 3, (Object) null);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Object invoke$lambda$8$lambda$7$lambda$0(int i, String id) {
                                        Intrinsics.checkNotNullParameter(id, "id");
                                        return id;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final boolean invoke$lambda$8$lambda$7$lambda$6$lambda$4(MutableState<Boolean> mutableState) {
                                        State $this$getValue$iv = (State) mutableState;
                                        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final void invoke$lambda$8$lambda$7$lambda$6$lambda$5(MutableState<Boolean> mutableState, boolean z) {
                                        Object value$iv = Boolean.valueOf(z);
                                        mutableState.setValue(value$iv);
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit ModelGroupDetailScreen$lambda$34$lambda$33$lambda$32(MutableState $quotaSheetInstanceId$delegate) {
                                    $quotaSheetInstanceId$delegate.setValue(null);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit ModelGroupDetailScreen$lambda$37$lambda$36(MutableState $entryToRemove$delegate) {
                                    $entryToRemove$delegate.setValue(null);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$7, reason: invalid class name */
                                /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
                                    final /* synthetic */ MutableState<String> $entryToRemove$delegate;
                                    final /* synthetic */ ModelGroup $group;
                                    final /* synthetic */ MutableState<List<String>> $memberIds$delegate;
                                    final /* synthetic */ ProviderRepository $providerRepository;
                                    final /* synthetic */ String $removingId;

                                    AnonymousClass7(MutableState<List<String>> mutableState, String str, ProviderRepository providerRepository, ModelGroup modelGroup, MutableState<String> mutableState2) {
                                        this.$memberIds$delegate = mutableState;
                                        this.$removingId = str;
                                        this.$providerRepository = providerRepository;
                                        this.$group = modelGroup;
                                        this.$entryToRemove$delegate = mutableState2;
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer, int $changed) {
                                        ComposerKt.sourceInformation($composer, "C647@35970L311,646@35923L503:ModelGroupDetailScreen.kt#jsbuih");
                                        if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1370446181, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:646)");
                                            }
                                            $composer.startReplaceGroup(825526064);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                            boolean invalid$iv = $composer.changed(this.$memberIds$delegate) | $composer.changed(this.$removingId) | $composer.changedInstance(this.$providerRepository) | $composer.changedInstance(this.$group);
                                            final ProviderRepository providerRepository = this.$providerRepository;
                                            final ModelGroup modelGroup = this.$group;
                                            final MutableState<List<String>> mutableState = this.$memberIds$delegate;
                                            final String str = this.$removingId;
                                            final MutableState<String> mutableState2 = this.$entryToRemove$delegate;
                                            Object it$iv = $composer.rememberedValue();
                                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$7$$ExternalSyntheticLambda0
                                                    public final Object invoke() {
                                                        return ModelGroupDetailScreenKt.AnonymousClass7.invoke$lambda$2$lambda$1(providerRepository, modelGroup, mutableState, str, mutableState2);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv);
                                                it$iv = value$iv;
                                            }
                                            $composer.endReplaceGroup();
                                            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m267getLambda12$app_githubDebug(), $composer, 805306368, 510);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer.skipToGroupEnd();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$2$lambda$1(ProviderRepository $providerRepository, ModelGroup $group, MutableState $memberIds$delegate, String $removingId, MutableState $entryToRemove$delegate) {
                                        List newIds = CollectionsKt.toMutableList(ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$23($memberIds$delegate));
                                        newIds.remove($removingId);
                                        ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$24($memberIds$delegate, newIds);
                                        $providerRepository.updateGroup($group.copy((251 & 1) != 0 ? $group.id : null, (251 & 2) != 0 ? $group.name : null, (251 & 4) != 0 ? $group.memberEntryIds : CollectionsKt.toMutableList(newIds), (251 & 8) != 0 ? $group.strategy : null, (251 & 16) != 0 ? $group.fallbackStrategy : null, (251 & 32) != 0 ? $group.defaultThinkingLevel : null, (251 & 64) != 0 ? $group.contextLimitTokens : null, (251 & 128) != 0 ? $group.lastContextLimitTokens : null));
                                        ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$27($entryToRemove$delegate, null);
                                        return Unit.INSTANCE;
                                    }
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$8, reason: invalid class name */
                                /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
                                    final /* synthetic */ MutableState<String> $entryToRemove$delegate;

                                    AnonymousClass8(MutableState<String> mutableState) {
                                        this.$entryToRemove$delegate = mutableState;
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(MutableState $entryToRemove$delegate) {
                                        ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$27($entryToRemove$delegate, null);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer, int $changed) {
                                        ComposerKt.sourceInformation($composer, "C658@36514L24,658@36488L100:ModelGroupDetailScreen.kt#jsbuih");
                                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                                            $composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-843052131, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:658)");
                                        }
                                        $composer.startReplaceGroup(825543185);
                                        ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                        final MutableState<String> mutableState = this.$entryToRemove$delegate;
                                        Object it$iv = $composer.rememberedValue();
                                        if (it$iv == Composer.Companion.getEmpty()) {
                                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$8$$ExternalSyntheticLambda0
                                                public final Object invoke() {
                                                    return ModelGroupDetailScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(mutableState);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv);
                                            it$iv = value$iv;
                                        }
                                        $composer.endReplaceGroup();
                                        MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m268getLambda13$app_githubDebug(), $composer, 805306374, 510);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit ModelGroupDetailScreen$lambda$39$lambda$38(MutableState $showDeleteDialog$delegate) {
                                    ModelGroupDetailScreen$lambda$4($showDeleteDialog$delegate, false);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$11, reason: invalid class name */
                                /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
                                    final /* synthetic */ String $groupId;
                                    final /* synthetic */ Function0<Unit> $onBack;
                                    final /* synthetic */ ProviderRepository $providerRepository;
                                    final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;

                                    AnonymousClass11(ProviderRepository providerRepository, String str, Function0<Unit> function0, MutableState<Boolean> mutableState) {
                                        this.$providerRepository = providerRepository;
                                        this.$groupId = str;
                                        this.$onBack = function0;
                                        this.$showDeleteDialog$delegate = mutableState;
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer, int $changed) {
                                        ComposerKt.sourceInformation($composer, "C671@37053L169,670@37006L361:ModelGroupDetailScreen.kt#jsbuih");
                                        if (($changed & 3) != 2 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1201302406, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:670)");
                                            }
                                            $composer.startReplaceGroup(825560578);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                            boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$groupId) | $composer.changed(this.$onBack);
                                            final ProviderRepository providerRepository = this.$providerRepository;
                                            final String str = this.$groupId;
                                            final Function0<Unit> function0 = this.$onBack;
                                            final MutableState<Boolean> mutableState = this.$showDeleteDialog$delegate;
                                            Object it$iv = $composer.rememberedValue();
                                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$11$$ExternalSyntheticLambda0
                                                    public final Object invoke() {
                                                        return ModelGroupDetailScreenKt.AnonymousClass11.invoke$lambda$1$lambda$0(providerRepository, str, function0, mutableState);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv);
                                                it$iv = value$iv;
                                            }
                                            $composer.endReplaceGroup();
                                            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m270getLambda15$app_githubDebug(), $composer, 805306368, 510);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer.skipToGroupEnd();
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, String $groupId, Function0 $onBack, MutableState $showDeleteDialog$delegate) {
                                        $providerRepository.removeGroup($groupId);
                                        ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$4($showDeleteDialog$delegate, false);
                                        $onBack.invoke();
                                        return Unit.INSTANCE;
                                    }
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$12, reason: invalid class name */
                                /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
                                    final /* synthetic */ MutableState<Boolean> $showDeleteDialog$delegate;

                                    AnonymousClass12(MutableState<Boolean> mutableState) {
                                        this.$showDeleteDialog$delegate = mutableState;
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(MutableState $showDeleteDialog$delegate) {
                                        ModelGroupDetailScreenKt.ModelGroupDetailScreen$lambda$4($showDeleteDialog$delegate, false);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer, int $changed) {
                                        ComposerKt.sourceInformation($composer, "C681@37455L28,681@37429L104:ModelGroupDetailScreen.kt#jsbuih");
                                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                                            $composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-673908356, $changed, -1, "com.openminis.app.ui.settings.ModelGroupDetailScreen.<anonymous> (ModelGroupDetailScreen.kt:681)");
                                        }
                                        $composer.startReplaceGroup(825573301);
                                        ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                        final MutableState<Boolean> mutableState = this.$showDeleteDialog$delegate;
                                        Object it$iv = $composer.rememberedValue();
                                        if (it$iv == Composer.Companion.getEmpty()) {
                                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ModelGroupDetailScreen$12$$ExternalSyntheticLambda0
                                                public final Object invoke() {
                                                    return ModelGroupDetailScreenKt.AnonymousClass12.invoke$lambda$1$lambda$0(mutableState);
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv);
                                            it$iv = value$iv;
                                        }
                                        $composer.endReplaceGroup();
                                        MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupDetailScreenKt.INSTANCE.m271getLambda16$app_githubDebug(), $composer, 805306374, 510);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }

                                private static final String formatPresetLabel(int tokens) {
                                    StringBuilder sbAppend;
                                    String str;
                                    if (tokens >= 1000000) {
                                        sbAppend = new StringBuilder().append(tokens / 1000000);
                                        str = "M";
                                    } else {
                                        sbAppend = new StringBuilder().append(tokens / 1000);
                                        str = "K";
                                    }
                                    return sbAppend.append(str).toString();
                                }

                                /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\"\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"com/openminis/app/ui/settings/ModelGroupDetailScreenKt$ContextLimitSlider$Step", "", "label", "", "tokens", "", "<init>", "(Ljava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getTokens", "()I", "component1", "component2", "copy", "(Ljava/lang/String;I)Lcom/openminis/app/ui/settings/ModelGroupDetailScreenKt$ContextLimitSlider$Step;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                public static final /* data */ class Step {
                                    private final String label;
                                    private final int tokens;

                                    public static /* synthetic */ Step copy$default(Step step, String str, int i, int i2, Object obj) {
                                        if ((i2 & 1) != 0) {
                                            str = step.label;
                                        }
                                        if ((i2 & 2) != 0) {
                                            i = step.tokens;
                                        }
                                        return step.copy(str, i);
                                    }

                                    /* JADX INFO: renamed from: component1, reason: from getter */
                                    public final String getLabel() {
                                        return this.label;
                                    }

                                    /* JADX INFO: renamed from: component2, reason: from getter */
                                    public final int getTokens() {
                                        return this.tokens;
                                    }

                                    public final Step copy(String label, int tokens) {
                                        Intrinsics.checkNotNullParameter(label, "label");
                                        return new Step(label, tokens);
                                    }

                                    public boolean equals(Object other) {
                                        if (this == other) {
                                            return true;
                                        }
                                        if (!(other instanceof Step)) {
                                            return false;
                                        }
                                        Step step = (Step) other;
                                        return Intrinsics.areEqual(this.label, step.label) && this.tokens == step.tokens;
                                    }

                                    public int hashCode() {
                                        return (this.label.hashCode() * 31) + Integer.hashCode(this.tokens);
                                    }

                                    public String toString() {
                                        return "Step(label=" + this.label + ", tokens=" + this.tokens + ")";
                                    }

                                    public Step(String label, int tokens) {
                                        Intrinsics.checkNotNullParameter(label, "label");
                                        this.label = label;
                                        this.tokens = tokens;
                                    }

                                    public final String getLabel() {
                                        return this.label;
                                    }

                                    public final int getTokens() {
                                        return this.tokens;
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void ContextLimitSlider(final Integer value, final String unlimitedLabel, final String maxContextLabel, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed) {
                                    int $dirty;
                                    int iNextIndex;
                                    int iIntValue;
                                    Object element$iv;
                                    String label;
                                    String currentLabel;
                                    Composer $composer2 = $composer.startRestartGroup(510901101);
                                    ComposerKt.sourceInformation($composer2, "C(ContextLimitSlider)P(3,2)721@39103L171,727@39448L312,744@40067L1499,744@40049L1517:ModelGroupDetailScreen.kt#jsbuih");
                                    int $dirty2 = $changed;
                                    if (($changed & 6) == 0) {
                                        $dirty2 |= $composer2.changed(value) ? 4 : 2;
                                    }
                                    if (($changed & 48) == 0) {
                                        $dirty2 |= $composer2.changed(unlimitedLabel) ? 32 : 16;
                                    }
                                    if (($changed & 384) == 0) {
                                        $dirty2 |= $composer2.changed(maxContextLabel) ? 256 : 128;
                                    }
                                    if (($changed & 3072) == 0) {
                                        $dirty2 |= $composer2.changedInstance(function1) ? 2048 : 1024;
                                    }
                                    if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        $dirty = $dirty2;
                                    } else {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(510901101, $dirty2, -1, "com.openminis.app.ui.settings.ContextLimitSlider (ModelGroupDetailScreen.kt:719)");
                                        }
                                        $composer2.startReplaceGroup(-452056193);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                        boolean invalid$iv = ($dirty2 & 112) == 32;
                                        Object it$iv = $composer2.rememberedValue();
                                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                            Iterable $this$map$iv = CONTEXT_LIMIT_PRESETS;
                                            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                            for (Object item$iv$iv : $this$map$iv) {
                                                int it = ((Number) item$iv$iv).intValue();
                                                destination$iv$iv.add(new Step(formatPresetLabel(it), it));
                                                $this$map$iv = $this$map$iv;
                                                invalid$iv = invalid$iv;
                                            }
                                            Object value$iv = CollectionsKt.plus((List) destination$iv$iv, new Step(unlimitedLabel, CONTEXT_LIMIT_UNLIMITED_SENTINEL));
                                            $composer2.updateRememberedValue(value$iv);
                                            it$iv = value$iv;
                                        }
                                        List steps = (List) it$iv;
                                        $composer2.endReplaceGroup();
                                        $composer2.startReplaceGroup(-452045012);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                        boolean invalid$iv2 = $composer2.changed(steps) | (($dirty2 & 14) == 4);
                                        Object it$iv2 = $composer2.rememberedValue();
                                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                            if (value != null && value.intValue() < CONTEXT_LIMIT_UNLIMITED_SENTINEL) {
                                                ListIterator iterator$iv = steps.listIterator(steps.size());
                                                while (true) {
                                                    if (!iterator$iv.hasPrevious()) {
                                                        $dirty = $dirty2;
                                                        iNextIndex = -1;
                                                        break;
                                                    }
                                                    boolean invalid$iv3 = invalid$iv2;
                                                    $dirty = $dirty2;
                                                    if (((Step) iterator$iv.previous()).getTokens() <= value.intValue()) {
                                                        iNextIndex = iterator$iv.nextIndex();
                                                        break;
                                                    } else {
                                                        invalid$iv2 = invalid$iv3;
                                                        $dirty2 = $dirty;
                                                    }
                                                }
                                                Integer numValueOf = Integer.valueOf(iNextIndex);
                                                if ((numValueOf.intValue() >= 0 ? 1 : 0) == 0) {
                                                    numValueOf = null;
                                                }
                                                iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                                            } else {
                                                iIntValue = CollectionsKt.getLastIndex(steps);
                                                $dirty = $dirty2;
                                            }
                                            Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Integer.valueOf(iIntValue), (SnapshotMutationPolicy) null, 2, (Object) null);
                                            $composer2.updateRememberedValue(value$iv2);
                                            it$iv2 = value$iv2;
                                        } else {
                                            $dirty = $dirty2;
                                        }
                                        MutableState selectedIndex$delegate = (MutableState) it$iv2;
                                        $composer2.endReplaceGroup();
                                        int i = 0;
                                        if (value == null) {
                                            currentLabel = ((Step) CollectionsKt.last(steps)).getLabel();
                                        } else if (value.intValue() >= CONTEXT_LIMIT_UNLIMITED_SENTINEL) {
                                            currentLabel = unlimitedLabel;
                                        } else {
                                            List $this$firstOrNull$iv = steps;
                                            Iterator it2 = $this$firstOrNull$iv.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    element$iv = null;
                                                    break;
                                                }
                                                element$iv = it2.next();
                                                int i2 = i;
                                                if (value != null && ((Step) element$iv).getTokens() == value.intValue()) {
                                                    break;
                                                } else {
                                                    i = i2;
                                                }
                                            }
                                            Step step = (Step) element$iv;
                                            if (step == null || (label = step.getLabel()) == null) {
                                                label = (value.intValue() / 1000) + "K";
                                            }
                                            currentLabel = label;
                                        }
                                        SettingsComponentsKt.SettingsCardBlock(null, ComposableLambdaKt.rememberComposableLambda(164787599, true, new AnonymousClass1(steps, selectedIndex$delegate, function1, maxContextLabel, currentLabel, unlimitedLabel), $composer2, 54), $composer2, 48, 1);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup != null) {
                                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$$ExternalSyntheticLambda5
                                            public final Object invoke(Object obj, Object obj2) {
                                                return ModelGroupDetailScreenKt.ContextLimitSlider$lambda$50(value, unlimitedLabel, maxContextLabel, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final int ContextLimitSlider$lambda$46(MutableState<Integer> mutableState) {
                                    State $this$getValue$iv = (State) mutableState;
                                    return ((Number) $this$getValue$iv.getValue()).intValue();
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void ContextLimitSlider$lambda$47(MutableState<Integer> mutableState, int i) {
                                    Object value$iv = Integer.valueOf(i);
                                    mutableState.setValue(value$iv);
                                }

                                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ContextLimitSlider$1, reason: invalid class name */
                                /* JADX INFO: compiled from: ModelGroupDetailScreen.kt */
                                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                    final /* synthetic */ String $currentLabel;
                                    final /* synthetic */ String $maxContextLabel;
                                    final /* synthetic */ Function1<Integer, Unit> $onValueChange;
                                    final /* synthetic */ MutableState<Integer> $selectedIndex$delegate;
                                    final /* synthetic */ List<Step> $steps;
                                    final /* synthetic */ String $unlimitedLabel;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    AnonymousClass1(List<Step> list, MutableState<Integer> mutableState, Function1<? super Integer, Unit> function1, String str, String str2, String str3) {
                                        this.$steps = list;
                                        this.$selectedIndex$delegate = mutableState;
                                        this.$onValueChange = function1;
                                        this.$maxContextLabel = str;
                                        this.$currentLabel = str2;
                                        this.$unlimitedLabel = str3;
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX WARN: Code duplicated, block: B:36:0x0313  */
                                    /* JADX WARN: Code duplicated, block: B:39:0x031f  */
                                    /* JADX WARN: Code duplicated, block: B:40:0x0325  */
                                    /* JADX WARN: Code duplicated, block: B:51:0x0476  */
                                    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
                                    public final void invoke(ColumnScope $this$SettingsCardBlock, Composer $composer, int $changed) {
                                        String str;
                                        boolean invalid$iv;
                                        Object it$iv;
                                        int compositeKeyHash$iv$iv;
                                        Function0 factory$iv$iv$iv;
                                        Function0 factory$iv$iv$iv2;
                                        Composer $this$Layout_u24lambda_u240$iv$iv;
                                        Intrinsics.checkNotNullParameter($this$SettingsCardBlock, "$this$SettingsCardBlock");
                                        ComposerKt.sourceInformation($composer, "C745@40077L483,760@40650L259,758@40569L528,771@41106L454:ModelGroupDetailScreen.kt#jsbuih");
                                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(164787599, $changed, -1, "com.openminis.app.ui.settings.ContextLimitSlider.<anonymous> (ModelGroupDetailScreen.kt:745)");
                                            }
                                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                                            String str2 = this.$maxContextLabel;
                                            String str3 = this.$currentLabel;
                                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Modifier modifier$iv = Modifier.Companion;
                                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                            int $changed$iv$iv = (384 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                                            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                                            int $i$f$Row = $changed$iv$iv << 6;
                                            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer.startReusableNode();
                                            if ($composer.getInserting()) {
                                                $composer.createNode(factory$iv$iv$iv3);
                                            } else {
                                                $composer.useNode();
                                            }
                                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                }
                                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                int i2 = ((384 >> 6) & 112) | 6;
                                                RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer, 148073786, "C748@40227L10,746@40143L168,753@40405L10,754@40466L11,751@40324L226:ModelGroupDetailScreen.kt#jsbuih");
                                                TextKt.Text--4IGK_g(str2, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65532);
                                                TextKt.Text--4IGK_g(str3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 196608, 0, 65498);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                $composer.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                ComposerKt.sourceInformationMarkerEnd($composer);
                                                float fContextLimitSlider$lambda$46 = ModelGroupDetailScreenKt.ContextLimitSlider$lambda$46(this.$selectedIndex$delegate);
                                                ClosedFloatingPointRange closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(this.$steps), 1.0f));
                                                int iCoerceAtLeast = RangesKt.coerceAtLeast(this.$steps.size() - 2, 0);
                                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                                $composer.startReplaceGroup(902783286);
                                                ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                                invalid$iv = $composer.changedInstance(this.$steps) | $composer.changed(this.$selectedIndex$delegate) | $composer.changed(this.$onValueChange);
                                                final List<Step> list = this.$steps;
                                                final Function1<Integer, Unit> function1 = this.$onValueChange;
                                                final MutableState<Integer> mutableState = this.$selectedIndex$delegate;
                                                it$iv = $composer.rememberedValue();
                                                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ContextLimitSlider$1$$ExternalSyntheticLambda0
                                                        public final Object invoke(Object obj) {
                                                            return ModelGroupDetailScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1(list, function1, mutableState, ((Float) obj).floatValue());
                                                        }
                                                    };
                                                    $composer.updateRememberedValue(value$iv);
                                                    it$iv = value$iv;
                                                }
                                                $composer.endReplaceGroup();
                                                SliderKt.Slider(fContextLimitSlider$lambda$46, (Function1) it$iv, modifierFillMaxWidth$default, false, closedFloatingPointRangeRangeTo, iCoerceAtLeast, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 384, 456);
                                                List<Step> list2 = this.$steps;
                                                String str4 = this.$unlimitedLabel;
                                                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Modifier modifier$iv2 = Modifier.Companion;
                                                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                                                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                                                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                                int $changed$iv$iv2 = (0 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                                                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                                                int $i$f$Row2 = $changed$iv$iv2 << 6;
                                                int $changed$iv$iv$iv2 = ($i$f$Row2 & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                                                if (!($composer.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer.startReusableNode();
                                                if ($composer.getInserting()) {
                                                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                                                    $composer.createNode(factory$iv$iv$iv2);
                                                } else {
                                                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                                                    $composer.useNode();
                                                }
                                                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                                                }
                                                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                int i4 = ((0 >> 6) & 112) | 6;
                                                RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                                                ComposerKt.sourceInformationMarkerStart($composer, 149047527, "C774@41205L10,775@41266L11,772@41124L233,780@41446L10,781@41507L11,778@41370L180:ModelGroupDetailScreen.kt#jsbuih");
                                                TextKt.Text--4IGK_g(((Step) CollectionsKt.first(list2)).getLabel(), RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65528);
                                                TextKt.Text--4IGK_g(str4, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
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
                                            str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                            int i5 = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i6 = ((384 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer, 148073786, "C748@40227L10,746@40143L168,753@40405L10,754@40466L11,751@40324L226:ModelGroupDetailScreen.kt#jsbuih");
                                            TextKt.Text--4IGK_g(str2, RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65532);
                                            TextKt.Text--4IGK_g(str3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 196608, 0, 65498);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            $composer.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            ComposerKt.sourceInformationMarkerEnd($composer);
                                            float fContextLimitSlider$lambda$47 = ModelGroupDetailScreenKt.ContextLimitSlider$lambda$46(this.$selectedIndex$delegate);
                                            ClosedFloatingPointRange closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(this.$steps), 1.0f));
                                            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.$steps.size() - 2, 0);
                                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                            $composer.startReplaceGroup(902783286);
                                            ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupDetailScreen.kt#9igjgp");
                                            invalid$iv = $composer.changedInstance(this.$steps) | $composer.changed(this.$selectedIndex$delegate) | $composer.changed(this.$onValueChange);
                                            final List list3 = this.$steps;
                                            final Function1 function2 = this.$onValueChange;
                                            final MutableState mutableState2 = this.$selectedIndex$delegate;
                                            it$iv = $composer.rememberedValue();
                                            if (!invalid$iv) {
                                            }
                                            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ModelGroupDetailScreenKt$ContextLimitSlider$1$$ExternalSyntheticLambda0
                                                public final Object invoke(Object obj) {
                                                    return ModelGroupDetailScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1(list3, function2, mutableState2, ((Float) obj).floatValue());
                                                }
                                            };
                                            $composer.updateRememberedValue(value$iv2);
                                            it$iv = value$iv2;
                                            $composer.endReplaceGroup();
                                            SliderKt.Slider(fContextLimitSlider$lambda$47, (Function1) it$iv, modifierFillMaxWidth$default2, false, closedFloatingPointRangeRangeTo2, iCoerceAtLeast2, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, $composer, 384, 456);
                                            List<Step> list4 = this.$steps;
                                            String str5 = this.$unlimitedLabel;
                                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                            Modifier modifier$iv3 = Modifier.Companion;
                                            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                                            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                            int $changed$iv$iv3 = (0 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                                            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                                            int $i$f$Row3 = $changed$iv$iv3 << 6;
                                            int $changed$iv$iv$iv3 = ($i$f$Row3 & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, str);
                                            if (!($composer.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer.startReusableNode();
                                            if ($composer.getInserting()) {
                                                factory$iv$iv$iv2 = factory$iv$iv$iv;
                                                $composer.createNode(factory$iv$iv$iv2);
                                            } else {
                                                factory$iv$iv$iv2 = factory$iv$iv$iv;
                                                $composer.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                                            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            int i8 = ((0 >> 6) & 112) | 6;
                                            RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
                                            ComposerKt.sourceInformationMarkerStart($composer, 149047527, "C774@41205L10,775@41266L11,772@41124L233,780@41446L10,781@41507L11,778@41370L180:ModelGroupDetailScreen.kt#jsbuih");
                                            TextKt.Text--4IGK_g(((Step) CollectionsKt.first(list4)).getLabel(), RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65528);
                                            TextKt.Text--4IGK_g(str5, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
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
                                    public static final Unit invoke$lambda$2$lambda$1(List $steps, Function1 $onValueChange, MutableState $selectedIndex$delegate, float newIndex) {
                                        int idx = RangesKt.coerceIn(MathKt.roundToInt(newIndex), 0, CollectionsKt.getLastIndex($steps));
                                        if (idx != ModelGroupDetailScreenKt.ContextLimitSlider$lambda$46($selectedIndex$delegate)) {
                                            ModelGroupDetailScreenKt.ContextLimitSlider$lambda$47($selectedIndex$delegate, idx);
                                            $onValueChange.invoke(Integer.valueOf(((Step) $steps.get(idx)).getTokens()));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
