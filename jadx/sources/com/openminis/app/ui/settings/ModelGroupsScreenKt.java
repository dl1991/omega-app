package com.openminis.app.ui.settings;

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
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArticleKt;
import androidx.compose.material.icons.automirrored.filled.InsertDriveFileKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.AddPhotoAlternateKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.ImageKt;
import androidx.compose.material.icons.filled.MicKt;
import androidx.compose.material.icons.filled.MovieCreationKt;
import androidx.compose.material.icons.filled.VideocamKt;
import androidx.compose.material.icons.filled.VolumeUpKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.ExposedDropdownMenuBoxScope;
import androidx.compose.material3.ExposedDropdownMenuDefaults;
import androidx.compose.material3.ExposedDropdownMenu_androidKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuAnchorType;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.OutlinedTextFieldKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.compose.ui.window.DialogProperties;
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
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SectionDesign;
import com.openminis.app.ui.components.SectionDesignKt;
import com.openminis.app.ui.components.SwipeRowAction;
import com.openminis.app.ui.components.SwipeRowActionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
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
import sh.calvin.reorderable.ReorderableCollectionItemScope;
import sh.calvin.reorderable.ReorderableLazyListKt;
import sh.calvin.reorderable.ReorderableLazyListState;
import sh.calvin.reorderable.Scroller;

/* JADX INFO: compiled from: ModelGroupsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u000b\u001a\u001f\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aC\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0019\u001a@\u0010\u001a\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0002\u001aA\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u00010\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010'\u001a\u00020(H\u0003¢\u0006\u0002\u0010)\u001a!\u0010*\u001a\u00020(*\u00020(2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0003¢\u0006\u0002\u0010.\u001a\r\u0010/\u001a\u00020\u0001H\u0003¢\u0006\u0002\u00100\u001a\u001e\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00152\u0006\u00104\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\u001a\u0015\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u000202H\u0003¢\u0006\u0002\u00107\u001a7\u00108\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(H\u0003¢\u0006\u0002\u0010:\"\u0014\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010<\u001a\u00020,X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010>\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020,X\u008a\u008e\u0002"}, d2 = {"ModelGroupsScreen", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onBack", "Lkotlin/Function0;", "onGroupClick", "Lkotlin/Function1;", "", "onAddAgentLoopModels", "onAddAgentLoopGroups", "(Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "BadgeLabel", "text", "color", "Landroidx/compose/ui/graphics/Color;", "BadgeLabel-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "GroupDropdown", "label", "groups", "", "Lcom/openminis/app/data/model/ModelGroup;", "selectedId", "onSelect", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "agentLoopModelsSectionItems", "Landroidx/compose/foundation/lazy/LazyListScope;", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "reorderState", "Lsh/calvin/reorderable/ReorderableLazyListState;", "onAddModelsTap", "onAddGroupsTap", "AgentLoopRow", "title", "subtitle", "badge", "onRemove", "dragHandleModifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "cardRow", "isFirst", "", "isLast", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "SectionDividerInsetCard", "(Landroidx/compose/runtime/Composer;I)V", "GROUP_MODALITY_PRIORITY", "Lcom/openminis/app/ui/settings/GroupModalityMarker;", "groupTopModalities", "group", "GroupModalityIcon", "marker", "(Lcom/openminis/app/ui/settings/GroupModalityMarker;Landroidx/compose/runtime/Composer;I)V", "GroupRow", "onClick", "(Lcom/openminis/app/data/model/ModelGroup;Lcom/openminis/app/data/model/ProviderConfig;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "showNewGroupDialog", "newGroupName", "groupToDelete", "expanded"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class ModelGroupsScreenKt {
    private static final List<GroupModalityMarker> GROUP_MODALITY_PRIORITY = CollectionsKt.listOf(new GroupModalityMarker[]{new GroupModalityMarker("video", true), new GroupModalityMarker("image", true), new GroupModalityMarker("audio", true), new GroupModalityMarker("audio", false), new GroupModalityMarker("video", false), new GroupModalityMarker("image", false), new GroupModalityMarker("pdf", false), new GroupModalityMarker("text", true)});

    /* JADX INFO: compiled from: ModelGroupsScreen.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentLoopRow$lambda$45(String str, String str2, String str3, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        AgentLoopRow(str, str2, str3, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BadgeLabel_RPmYEkk$lambda$22(String str, long j, int i, Composer composer, int i2) {
        m579BadgeLabelRPmYEkk(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupDropdown$lambda$29(String str, List list, String str2, Function1 function1, int i, Composer composer, int i2) {
        GroupDropdown(str, list, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupModalityIcon$lambda$52(GroupModalityMarker groupModalityMarker, int i, Composer composer, int i2) {
        GroupModalityIcon(groupModalityMarker, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupModalityIcon$lambda$53(GroupModalityMarker groupModalityMarker, int i, Composer composer, int i2) {
        GroupModalityIcon(groupModalityMarker, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit GroupRow$lambda$66(ModelGroup modelGroup, ProviderConfig providerConfig, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        GroupRow(modelGroup, providerConfig, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupsScreen$lambda$20(ProviderRepository providerRepository, Function0 function0, Function1 function1, Function0 function2, Function0 function3, int i, int i2, Composer composer, int i3) {
        ModelGroupsScreen(providerRepository, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionDividerInsetCard$lambda$47(int i, Composer composer, int i2) {
        SectionDividerInsetCard(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ModelGroupsScreen(final ProviderRepository providerRepository, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function4;
        Function0<Unit> function5;
        Function0<Unit> function6;
        Function0<Unit> function7;
        Composer $composer2;
        String str;
        final MutableState groupToDelete$delegate;
        final MutableState showNewGroupDialog$delegate;
        final MutableState newGroupName$delegate;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onGroupClick");
        Composer $composer3 = $composer.startRestartGroup(682411323);
        ComposerKt.sourceInformation($composer3, "C(ModelGroupsScreen)P(4,2,3,1)95@4662L2,97@4776L2,99@4828L16,101@4911L34,102@4970L31,105@5175L46,112@5619L23,113@5714L2765,113@5666L2813,160@8512L677,175@9197L10187,159@8485L10899,*428@22346L24,438@22740L429,451@23199L168,430@22479L231,427@22302L1076:ModelGroupsScreen.kt#jsbuih");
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
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            function4 = function2;
        } else if (($changed & 3072) == 0) {
            function4 = function2;
            $dirty |= $composer3.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function2;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            function5 = function3;
        } else if (($changed & 24576) == 0) {
            function5 = function3;
            $dirty |= $composer3.changedInstance(function5) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        } else {
            function5 = function3;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function6 = function4;
            function7 = function5;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                $composer3.startReplaceGroup(-1718927900);
                ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                function6 = (Function0) it$iv;
            } else {
                function6 = function4;
            }
            if (i3 != 0) {
                $composer3.startReplaceGroup(-1718924252);
                ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer3.endReplaceGroup();
                function7 = (Function0) it$iv2;
            } else {
                function7 = function5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(682411323, $dirty2, -1, "com.openminis.app.ui.settings.ModelGroupsScreen (ModelGroupsScreen.kt:98)");
            }
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            List<ModelGroup> modelGroups = ModelGroupsScreen$lambda$4(config$delegate).getModelGroups();
            $composer3.startReplaceGroup(-1718919900);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState showNewGroupDialog$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1718918015);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv4 = mutableStateMutableStateOf$default;
            }
            MutableState newGroupName$delegate2 = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1718911440);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            MutableState groupToDelete$delegate2 = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            LazyListState lazyListState = LazyListStateKt.rememberLazyListState(0, 0, $composer3, 0, 3);
            $composer3.startReplaceGroup(-1718891473);
            ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(providerRepository);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (Function4) new ModelGroupsScreenKt$ModelGroupsScreen$reorderState$1$1(providerRepository, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            $composer3.endReplaceGroup();
            ReorderableLazyListState reorderState = ReorderableLazyListKt.rememberReorderableLazyListState-TN_CM5M(lazyListState, (PaddingValues) null, 0.0f, (Scroller) null, (Function4) it$iv6, $composer3, 0, 14);
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(314380799, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt.ModelGroupsScreen.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C163@8674L229,168@8931L233,161@8542L637:ModelGroupsScreen.kt#jsbuih");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(314380799, $changed2, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous> (ModelGroupsScreen.kt:161)");
                        }
                        Function2<Composer, Integer, Unit> function2M281getLambda1$app_githubDebug = ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m281getLambda1$app_githubDebug();
                        final Function0<Unit> function8 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2M281getLambda1$app_githubDebug, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(703050501, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt.ModelGroupsScreen.3.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C164@8696L189:ModelGroupsScreen.kt#jsbuih");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(703050501, $changed3, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous>.<anonymous> (ModelGroupsScreen.kt:164)");
                                    }
                                    IconButtonKt.IconButton(function8, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m292getLambda2$app_githubDebug(), $composer5, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(-263206404, true, new AnonymousClass2(showNewGroupDialog$delegate2), $composer4, 54), 0.0f, (WindowInsets) null, (TopAppBarColors) null, (TopAppBarScrollBehavior) null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: ModelGroupsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $showNewGroupDialog$delegate;

                    AnonymousClass2(MutableState<Boolean> mutableState) {
                        this.$showNewGroupDialog$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $showNewGroupDialog$delegate) {
                        ModelGroupsScreenKt.ModelGroupsScreen$lambda$7($showNewGroupDialog$delegate, true);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$OmegaAppBar, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$OmegaAppBar, "$this$OmegaAppBar");
                        ComposerKt.sourceInformation($composer, "C169@8974L29,169@8953L193:ModelGroupsScreen.kt#jsbuih");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-263206404, $changed, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous>.<anonymous> (ModelGroupsScreen.kt:169)");
                        }
                        $composer.startReplaceGroup(-1178660739);
                        ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                        final MutableState<Boolean> mutableState = this.$showNewGroupDialog$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$3$2$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return ModelGroupsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m301getLambda3$app_githubDebug(), $composer, 196614, 30);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(142539466, true, new AnonymousClass4(lazyListState, modelGroups, reorderState, function1, config$delegate, providerRepository, function6, function7, groupToDelete$delegate2), $composer3, 54), $composer2, 805306416, 509);
            $composer2.startReplaceGroup(-1718441916);
            ComposerKt.sourceInformation($composer2, "371@19857L92,393@20821L905,412@21756L248,376@20049L742,370@19813L2202");
            if (ModelGroupsScreen$lambda$6(showNewGroupDialog$delegate2)) {
                $composer2.startReplaceGroup(-1718441570);
                str = "CC(remember):ModelGroupsScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    showNewGroupDialog$delegate = showNewGroupDialog$delegate2;
                    newGroupName$delegate = newGroupName$delegate2;
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return ModelGroupsScreenKt.ModelGroupsScreen$lambda$16$lambda$15(showNewGroupDialog$delegate, newGroupName$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv7 = value$iv6;
                } else {
                    showNewGroupDialog$delegate = showNewGroupDialog$delegate2;
                    newGroupName$delegate = newGroupName$delegate2;
                }
                MutableState newGroupName$delegate3 = newGroupName$delegate;
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv7, ComposableLambdaKt.rememberComposableLambda(1356957134, true, new AnonymousClass6(providerRepository, config$delegate, newGroupName$delegate3, showNewGroupDialog$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(526303500, true, new AnonymousClass7(showNewGroupDialog$delegate, newGroupName$delegate3), $composer2, 54), (Function2) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m284getLambda12$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-719676951, true, new AnonymousClass8(newGroupName$delegate3), $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            } else {
                str = "CC(remember):ModelGroupsScreen.kt#9igjgp";
            }
            $composer2.endReplaceGroup();
            final ModelGroup target = ModelGroupsScreen$lambda$12(groupToDelete$delegate2);
            if (target != null) {
                $composer2.startReplaceGroup(204046201);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    groupToDelete$delegate = groupToDelete$delegate2;
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return ModelGroupsScreenKt.ModelGroupsScreen$lambda$19$lambda$18$lambda$17(groupToDelete$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv8 = value$iv7;
                } else {
                    groupToDelete$delegate = groupToDelete$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv8, ComposableLambdaKt.rememberComposableLambda(1093919178, true, new ModelGroupsScreenKt$ModelGroupsScreen$9$2(providerRepository, target, groupToDelete$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1870166732, true, new ModelGroupsScreenKt$ModelGroupsScreen$9$3(groupToDelete$delegate), $composer2, 54), (Function2) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m288getLambda16$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(887054415, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$9$4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C432@22523L154,431@22497L199:ModelGroupsScreen.kt#jsbuih");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(887054415, $changed2, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous>.<anonymous> (ModelGroupsScreen.kt:431)");
                            }
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.model_group_detail_delete_named_group_confirm, new Object[]{target.getName()}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function8 = function6;
            final Function0<Unit> function9 = function7;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return ModelGroupsScreenKt.ModelGroupsScreen$lambda$20(providerRepository, function0, function1, function8, function9, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig ModelGroupsScreen$lambda$4(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    private static final boolean ModelGroupsScreen$lambda$6(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupsScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupsScreen$lambda$10(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelGroupsScreen$lambda$9(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final ModelGroup ModelGroupsScreen$lambda$12(MutableState<ModelGroup> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ModelGroup) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: ModelGroupsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ State<ProviderConfig> $config$delegate;
        final /* synthetic */ MutableState<ModelGroup> $groupToDelete$delegate;
        final /* synthetic */ List<ModelGroup> $groups;
        final /* synthetic */ LazyListState $lazyListState;
        final /* synthetic */ Function0<Unit> $onAddAgentLoopGroups;
        final /* synthetic */ Function0<Unit> $onAddAgentLoopModels;
        final /* synthetic */ Function1<String, Unit> $onGroupClick;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ ReorderableLazyListState $reorderState;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(LazyListState lazyListState, List<ModelGroup> list, ReorderableLazyListState reorderableLazyListState, Function1<? super String, Unit> function1, State<ProviderConfig> state, ProviderRepository providerRepository, Function0<Unit> function0, Function0<Unit> function2, MutableState<ModelGroup> mutableState) {
            this.$lazyListState = lazyListState;
            this.$groups = list;
            this.$reorderState = reorderableLazyListState;
            this.$onGroupClick = function1;
            this.$config$delegate = state;
            this.$providerRepository = providerRepository;
            this.$onAddAgentLoopModels = function0;
            this.$onAddAgentLoopGroups = function2;
            this.$groupToDelete$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Object value$iv;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C184@9622L23,185@9658L9720,179@9436L9942:ModelGroupsScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(142539466, $dirty2, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous> (ModelGroupsScreen.kt:179)");
                }
                Modifier modifier = BackgroundKt.background-bw27NRU$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), SectionDesign.INSTANCE.screenBackgroundColor-WaAFU9c($composer, 6), (Shape) null, 2, (Object) null);
                LazyListState lazyListState = this.$lazyListState;
                $composer.startReplaceGroup(203649881);
                ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$groups) | $composer.changed(this.$reorderState) | $composer.changed(this.$onGroupClick) | $composer.changed(this.$config$delegate) | $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$onAddAgentLoopModels) | $composer.changed(this.$onAddAgentLoopGroups);
                final List<ModelGroup> list = this.$groups;
                final ProviderRepository providerRepository = this.$providerRepository;
                final ReorderableLazyListState reorderableLazyListState = this.$reorderState;
                final Function0<Unit> function0 = this.$onAddAgentLoopModels;
                final Function0<Unit> function1 = this.$onAddAgentLoopGroups;
                final Function1<String, Unit> function2 = this.$onGroupClick;
                final MutableState<ModelGroup> mutableState = this.$groupToDelete$delegate;
                final State<ProviderConfig> state = this.$config$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ModelGroupsScreenKt.AnonymousClass4.invoke$lambda$3$lambda$2(list, providerRepository, reorderableLazyListState, function0, function1, function2, mutableState, state, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifier, lazyListState, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer, 0, 508);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(final List $groups, final ProviderRepository $providerRepository, final ReorderableLazyListState $reorderState, Function0 $onAddAgentLoopModels, Function0 $onAddAgentLoopGroups, final Function1 $onGroupClick, final MutableState $groupToDelete$delegate, final State $config$delegate, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            LazyListScope.item$default($this$LazyColumn, "top_gap", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m302getLambda4$app_githubDebug(), 2, (Object) null);
            if ($groups.isEmpty()) {
                LazyListScope.item$default($this$LazyColumn, "empty_state", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m303getLambda5$app_githubDebug(), 2, (Object) null);
            } else {
                LazyListScope.item$default($this$LazyColumn, "groups_section_header", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m304getLambda6$app_githubDebug(), 2, (Object) null);
                final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelGroupsScreenKt.AnonymousClass4.invoke$lambda$3$lambda$2$lambda$0(((Integer) obj).intValue(), (ModelGroup) obj2);
                    }
                };
                $this$LazyColumn.items($groups.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$invoke$lambda$3$lambda$2$$inlined$itemsIndexed$default$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        return key$iv.invoke(Integer.valueOf(index), $groups.get(index));
                    }
                }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$invoke$lambda$3$lambda$2$$inlined$itemsIndexed$default$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        return invoke(((Number) p1).intValue());
                    }

                    public final Object invoke(int index) {
                        $groups.get(index);
                        return null;
                    }
                }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$invoke$lambda$3$lambda$2$$inlined$itemsIndexed$default$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                        invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$items, final int it, Composer $composer, int $changed) {
                        ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed($this$items) ? 4 : 2;
                        }
                        if (($changed & 48) == 0) {
                            $dirty |= $composer.changed(it) ? 32 : 16;
                        }
                        int $dirty2 = $dirty;
                        if (!$composer.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2039820996, $dirty2, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                        }
                        final ModelGroup group = (ModelGroup) $groups.get(it);
                        $composer.startReplaceGroup(-1968659082);
                        ComposerKt.sourceInformation($composer, "CP(1)*236@12481L3175,233@12345L3311:ModelGroupsScreen.kt#jsbuih");
                        ReorderableLazyListState reorderableLazyListState = $reorderState;
                        String str = "group:" + group.getId();
                        final List list = $groups;
                        final Function1 function1 = $onGroupClick;
                        final MutableState mutableState = $groupToDelete$delegate;
                        final State state = $config$delegate;
                        ReorderableLazyListKt.ReorderableItem($this$items, reorderableLazyListState, str, (Modifier) null, false, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(859581663, true, new Function4<ReorderableCollectionItemScope, Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$2$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                invoke((ReorderableCollectionItemScope) p1, ((Boolean) p2).booleanValue(), (Composer) p3, ((Number) p4).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(final ReorderableCollectionItemScope $this$ReorderableItem, boolean z, Composer $composer2, int $changed2) {
                                Function0 factory$iv$iv$iv;
                                Function0 factory$iv$iv$iv2;
                                Object value$iv;
                                Intrinsics.checkNotNullParameter($this$ReorderableItem, "$this$ReorderableItem");
                                ComposerKt.sourceInformation($composer2, "C237@12512L3122:ModelGroupsScreen.kt#jsbuih");
                                int $dirty3 = $changed2;
                                if (($changed2 & 6) == 0) {
                                    $dirty3 |= $composer2.changed($this$ReorderableItem) ? 4 : 2;
                                }
                                if (($dirty3 & 131) != 130 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(859581663, $dirty3, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupsScreen.kt:237)");
                                    }
                                    int i = it;
                                    List<ModelGroup> list2 = list;
                                    final Function1<String, Unit> function2 = function1;
                                    final ModelGroup modelGroup = group;
                                    final MutableState<ModelGroup> mutableState2 = mutableState;
                                    final State<ProviderConfig> state2 = state;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Modifier modifier$iv = Modifier.Companion;
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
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
                                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                    int i3 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1843038644, "C240@12676L172,239@12619L2989:ModelGroupsScreen.kt#jsbuih");
                                    $composer2.startReplaceGroup(-356192155);
                                    ComposerKt.sourceInformation($composer2, "238@12565L25");
                                    if (i != 0) {
                                        ModelGroupsScreenKt.SectionDividerInsetCard($composer2, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    Modifier modifier$iv2 = ModelGroupsScreenKt.cardRow(Modifier.Companion, i == 0, i == CollectionsKt.getLastIndex(list2), $composer2, 6);
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                    int $changed$iv$iv2 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
                                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                                    int i5 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1262576166, "C260@13995L36,262@14178L11,263@14283L11,264@14371L26,267@14550L38,269@14737L11,270@14838L11,271@14922L25,274@15065L513,257@13816L1762:ModelGroupsScreen.kt#jsbuih");
                                    SwipeRowAction[] swipeRowActionArr = new SwipeRowAction[2];
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.common_edit, $composer2, 0);
                                    ImageVector edit = EditKt.getEdit(Icons.Filled.INSTANCE);
                                    long j = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSecondaryContainer-0d7_KjU();
                                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSecondaryContainer-0d7_KjU();
                                    $composer2.startReplaceGroup(1841859605);
                                    ComposerKt.sourceInformation($composer2, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer2.changed(function2) | $composer2.changedInstance(modelGroup);
                                    Object it$iv = $composer2.rememberedValue();
                                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                        value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$2$1$1$1$1$1
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m583invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m583invoke() {
                                                function2.invoke(modelGroup.getId());
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv);
                                    } else {
                                        value$iv = it$iv;
                                    }
                                    $composer2.endReplaceGroup();
                                    swipeRowActionArr[0] = new SwipeRowAction(strStringResource, edit, j, j2, (Function0) value$iv, (DefaultConstructorMarker) null);
                                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.common_delete, $composer2, 0);
                                    ImageVector delete = DeleteKt.getDelete(Icons.Filled.INSTANCE);
                                    long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getErrorContainer-0d7_KjU();
                                    long j4 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnErrorContainer-0d7_KjU();
                                    $composer2.startReplaceGroup(1841877236);
                                    ComposerKt.sourceInformation($composer2, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                                    boolean invalid$iv2 = $composer2.changedInstance(modelGroup);
                                    Object it$iv2 = $composer2.rememberedValue();
                                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                        Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$2$1$1$1$2$1
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m584invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m584invoke() {
                                                mutableState2.setValue(modelGroup);
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv2);
                                        it$iv2 = value$iv2;
                                    }
                                    $composer2.endReplaceGroup();
                                    swipeRowActionArr[1] = new SwipeRowAction(strStringResource2, delete, j3, j4, (Function0) it$iv2, (DefaultConstructorMarker) null);
                                    SwipeRowActionsKt.SwipeRowActions-_UE9MAk(CollectionsKt.listOf(swipeRowActionArr), (Modifier) null, 0.0f, 0L, ComposableLambdaKt.rememberComposableLambda(-710387511, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$2$1$1$1$3
                                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                            invoke((Composer) p1, ((Number) p2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                        public final void invoke(Composer $composer3, int $changed3) throws NoWhenBranchMatchedException {
                                            ComposerKt.sourceInformation($composer3, "C278@15275L26,275@15103L441:ModelGroupsScreen.kt#jsbuih");
                                            if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-710387511, $changed3, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupsScreen.kt:275)");
                                                }
                                                ModelGroup modelGroup2 = modelGroup;
                                                ProviderConfig providerConfigModelGroupsScreen$lambda$4 = ModelGroupsScreenKt.ModelGroupsScreen$lambda$4(state2);
                                                $composer3.startReplaceGroup(-1141592428);
                                                ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                                                boolean invalid$iv3 = $composer3.changed(function2) | $composer3.changedInstance(modelGroup);
                                                final Function1<String, Unit> function3 = function2;
                                                final ModelGroup modelGroup3 = modelGroup;
                                                Object it$iv3 = $composer3.rememberedValue();
                                                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                                                    Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$2$1$1$1$3$1$1
                                                        public /* bridge */ /* synthetic */ Object invoke() {
                                                            m585invoke();
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                        public final void m585invoke() {
                                                            function3.invoke(modelGroup3.getId());
                                                        }
                                                    };
                                                    $composer3.updateRememberedValue(value$iv3);
                                                    it$iv3 = value$iv3;
                                                }
                                                $composer3.endReplaceGroup();
                                                ReorderableCollectionItemScope $this$invoke_u24lambda_u241 = $this$ReorderableItem;
                                                ModelGroupsScreenKt.GroupRow(modelGroup2, providerConfigModelGroupsScreen$lambda$4, (Function0) it$iv3, ReorderableCollectionItemScope.DefaultImpls.draggableHandle$default($this$invoke_u24lambda_u241, Modifier.Companion, false, (MutableInteractionSource) null, (Function1) null, (Function0) null, 15, (Object) null), $composer3, 0, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer3.skipToGroupEnd();
                                        }
                                    }, $composer2, 54), $composer2, 24576, 14);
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
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54), $composer, ((($dirty2 & 14) | ($dirty2 & 112)) & 14) | 1572864, 28);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
                LazyListScope.item$default($this$LazyColumn, "defaults_section_spacer", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m305getLambda7$app_githubDebug(), 2, (Object) null);
                LazyListScope.item$default($this$LazyColumn, "defaults_section_header", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m306getLambda8$app_githubDebug(), 2, (Object) null);
                LazyListScope.item$default($this$LazyColumn, "defaults_section_card", (Object) null, ComposableLambdaKt.composableLambdaInstance(1279381720, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$3

                    /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: ModelGroupsScreen.kt */
                    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ State<ProviderConfig> $config$delegate;
                        final /* synthetic */ List<ModelGroup> $groups;
                        final /* synthetic */ ProviderRepository $providerRepository;

                        AnonymousClass1(List<ModelGroup> list, ProviderRepository providerRepository, State<ProviderConfig> state) {
                            this.$groups = list;
                            this.$providerRepository = providerRepository;
                            this.$config$delegate = state;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$SectionCard, Composer $composer, int $changed) {
                            Intrinsics.checkNotNullParameter($this$SectionCard, "$this$SectionCard");
                            ComposerKt.sourceInformation($composer, "C303@16435L49,299@16210L301,305@16536L16,310@16794L45,306@16577L289,314@17047L16,316@17139L49,319@17341L45,315@17088L325,321@17438L16,323@17530L50,326@17734L46,322@17479L328,331@18061L16,333@18153L44,336@18346L41,332@18102L312:ModelGroupsScreen.kt#jsbuih");
                            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1678984447, $changed, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupsScreen.kt:299)");
                                }
                                List<ModelGroup> list = this.$groups;
                                String defaultPrimaryGroupId = ModelGroupsScreenKt.ModelGroupsScreen$lambda$4(this.$config$delegate).getDefaultPrimaryGroupId();
                                $composer.startReplaceGroup(-1183361106);
                                ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changedInstance(this.$providerRepository);
                                final ProviderRepository providerRepository = this.$providerRepository;
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006a: CONSTRUCTOR (r14v0 'value$iv' java.lang.Object) = (r4v0 'providerRepository' com.openminis.app.data.repository.ProviderRepository A[DONT_INLINE]) A[DECLARE_VAR, MD:(com.openminis.app.data.repository.ProviderRepository):void (m)] (LINE:304) call: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$3$1$$ExternalSyntheticLambda0.<init>(com.openminis.app.data.repository.ProviderRepository):void type: CONSTRUCTOR in method: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$3.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: /tmp/omega108dex/classes28.dex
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
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 29 more
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 469
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$4$1$1$3.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, String it) {
                                    $providerRepository.setDefaultPrimaryGroupId(it);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(ProviderRepository $providerRepository, String it) {
                                    $providerRepository.setDefaultSubGroupId(it);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$5$lambda$4(ProviderRepository $providerRepository, String it) {
                                    $providerRepository.setVoiceInputGroupId(it);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$7$lambda$6(ProviderRepository $providerRepository, String it) {
                                    $providerRepository.setVoiceOutputGroupId(it);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$9$lambda$8(ProviderRepository $providerRepository, String it) {
                                    $providerRepository.setVisionGroupId(it);
                                    return Unit.INSTANCE;
                                }
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                                ComposerKt.sourceInformation($composer, "C298@16184L2252,298@16172L2264:ModelGroupsScreen.kt#jsbuih");
                                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1279381720, $changed, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupsScreen.kt:298)");
                                    }
                                    SectionDesignKt.SectionCard((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1678984447, true, new AnonymousClass1($groups, $providerRepository, $config$delegate), $composer, 54), $composer, 48, 1);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer.skipToGroupEnd();
                            }
                        }), 2, (Object) null);
                        LazyListScope.item$default($this$LazyColumn, "defaults_section_footer", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m307getLambda9$app_githubDebug(), 2, (Object) null);
                    }
                    ModelGroupsScreenKt.agentLoopModelsSectionItems($this$LazyColumn, $providerRepository, ModelGroupsScreenKt.ModelGroupsScreen$lambda$4($config$delegate), $reorderState, $onAddAgentLoopModels, $onAddAgentLoopGroups);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Object invoke$lambda$3$lambda$2$lambda$0(int i, ModelGroup g) {
                    Intrinsics.checkNotNullParameter(g, "g");
                    return "group:" + g.getId();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit ModelGroupsScreen$lambda$16$lambda$15(MutableState $showNewGroupDialog$delegate, MutableState $newGroupName$delegate) {
                ModelGroupsScreen$lambda$7($showNewGroupDialog$delegate, false);
                $newGroupName$delegate.setValue("");
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$8, reason: invalid class name */
            /* JADX INFO: compiled from: ModelGroupsScreen.kt */
            @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
            static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ MutableState<String> $newGroupName$delegate;

                AnonymousClass8(MutableState<String> mutableState) {
                    this.$newGroupName$delegate = mutableState;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    Function0 factory$iv$iv$iv;
                    ComposerKt.sourceInformation($composer, "C377@20067L710:ModelGroupsScreen.kt#jsbuih");
                    if (($changed & 3) != 2 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-719676951, $changed, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous> (ModelGroupsScreen.kt:377)");
                        }
                        final MutableState<String> mutableState = this.$newGroupName$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 2127275436, "C380@20213L10,381@20281L11,378@20096L236,383@20353L41,386@20520L21,384@20415L344:ModelGroupsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g("Enter a name for the new model group.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65530);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                        String strModelGroupsScreen$lambda$9 = ModelGroupsScreenKt.ModelGroupsScreen$lambda$9(mutableState);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(-1178291275);
                        ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$8$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return ModelGroupsScreenKt.AnonymousClass8.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        OutlinedTextFieldKt.OutlinedTextField(strModelGroupsScreen$lambda$9, (Function1) it$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m285getLambda13$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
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
                public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $newGroupName$delegate, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    ModelGroupsScreenKt.ModelGroupsScreen$lambda$10($newGroupName$delegate, it);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$6, reason: invalid class name */
            /* JADX INFO: compiled from: ModelGroupsScreen.kt */
            @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
            static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ State<ProviderConfig> $config$delegate;
                final /* synthetic */ MutableState<String> $newGroupName$delegate;
                final /* synthetic */ ProviderRepository $providerRepository;
                final /* synthetic */ MutableState<Boolean> $showNewGroupDialog$delegate;

                AnonymousClass6(ProviderRepository providerRepository, State<ProviderConfig> state, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
                    this.$providerRepository = providerRepository;
                    this.$config$delegate = state;
                    this.$newGroupName$delegate = mutableState;
                    this.$showNewGroupDialog$delegate = mutableState2;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C395@20886L659,394@20839L873:ModelGroupsScreen.kt#jsbuih");
                    if (($changed & 3) != 2 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1356957134, $changed, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous> (ModelGroupsScreen.kt:394)");
                        }
                        $composer.startReplaceGroup(204000116);
                        ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(this.$providerRepository) | $composer.changed(this.$config$delegate);
                        final ProviderRepository providerRepository = this.$providerRepository;
                        final MutableState<String> mutableState = this.$newGroupName$delegate;
                        final State<ProviderConfig> state = this.$config$delegate;
                        final MutableState<Boolean> mutableState2 = this.$showNewGroupDialog$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$6$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return ModelGroupsScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(providerRepository, mutableState, state, mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, !StringsKt.isBlank(ModelGroupsScreenKt.ModelGroupsScreen$lambda$9(this.$newGroupName$delegate)), (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m282getLambda10$app_githubDebug(), $composer, 805306368, 506);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(ProviderRepository $providerRepository, MutableState $newGroupName$delegate, State $config$delegate, MutableState $showNewGroupDialog$delegate) {
                    if (!StringsKt.isBlank(ModelGroupsScreenKt.ModelGroupsScreen$lambda$9($newGroupName$delegate))) {
                        ModelGroup newGroup = new ModelGroup((String) null, StringsKt.trim(ModelGroupsScreenKt.ModelGroupsScreen$lambda$9($newGroupName$delegate)).toString(), (List) null, (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 253, (DefaultConstructorMarker) null);
                        $providerRepository.addGroup(newGroup);
                        if (ModelGroupsScreenKt.ModelGroupsScreen$lambda$4($config$delegate).getModelGroups().size() == 1 && ModelGroupsScreenKt.ModelGroupsScreen$lambda$4($config$delegate).getDefaultPrimaryGroupId() == null) {
                            $providerRepository.setDefaultPrimaryGroupId(newGroup.getId());
                        }
                        ModelGroupsScreenKt.ModelGroupsScreen$lambda$10($newGroupName$delegate, "");
                        ModelGroupsScreenKt.ModelGroupsScreen$lambda$7($showNewGroupDialog$delegate, false);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$7, reason: invalid class name */
            /* JADX INFO: compiled from: ModelGroupsScreen.kt */
            @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
            static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ MutableState<String> $newGroupName$delegate;
                final /* synthetic */ MutableState<Boolean> $showNewGroupDialog$delegate;

                AnonymousClass7(MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
                    this.$showNewGroupDialog$delegate = mutableState;
                    this.$newGroupName$delegate = mutableState2;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer, int $changed) {
                    ComposerKt.sourceInformation($composer, "C413@21800L104,413@21774L216:ModelGroupsScreen.kt#jsbuih");
                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(526303500, $changed, -1, "com.openminis.app.ui.settings.ModelGroupsScreen.<anonymous> (ModelGroupsScreen.kt:413)");
                    }
                    $composer.startReplaceGroup(204028809);
                    ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$showNewGroupDialog$delegate;
                    final MutableState<String> mutableState2 = this.$newGroupName$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$ModelGroupsScreen$7$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ModelGroupsScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m283getLambda11$app_githubDebug(), $composer, 805306374, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(MutableState $showNewGroupDialog$delegate, MutableState $newGroupName$delegate) {
                    ModelGroupsScreenKt.ModelGroupsScreen$lambda$7($showNewGroupDialog$delegate, false);
                    ModelGroupsScreenKt.ModelGroupsScreen$lambda$10($newGroupName$delegate, "");
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit ModelGroupsScreen$lambda$19$lambda$18$lambda$17(MutableState $groupToDelete$delegate) {
                $groupToDelete$delegate.setValue(null);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:42:0x020b  */
            /* JADX INFO: renamed from: BadgeLabel-RPmYEkk, reason: not valid java name */
            private static final void m579BadgeLabelRPmYEkk(final String text, final long color, Composer $composer, final int $changed) {
                Function0 factory$iv$iv$iv;
                Composer $composer2;
                Composer $composer3 = $composer.startRestartGroup(-2086412829);
                ComposerKt.sourceInformation($composer3, "C(BadgeLabel)P(1,0:c#ui.graphics.Color)463@23544L408:ModelGroupsScreen.kt#jsbuih");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer3.changed(text) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer3.changed(color) ? 32 : 16;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2086412829, $dirty2, -1, "com.openminis.app.ui.settings.BadgeLabel (ModelGroupsScreen.kt:462)");
                    }
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4))), Color.copy-wmQWz5c$default(color, 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(6), Dp.constructor-impl(2));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1330675236, "C471@23811L10,469@23746L200:ModelGroupsScreen.kt#jsbuih");
                        $composer2 = $composer3;
                        TextKt.Text--4IGK_g(text, (Modifier) null, color, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, ($dirty2 & 14) | 199680 | (($dirty2 << 3) & 896), 0, 65490);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i4 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1330675236, "C471@23811L10,469@23746L200:ModelGroupsScreen.kt#jsbuih");
                    $composer2 = $composer3;
                    TextKt.Text--4IGK_g(text, (Modifier) null, color, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, ($dirty2 & 14) | 199680 | (($dirty2 << 3) & 896), 0, 65490);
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
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda9
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelGroupsScreenKt.BadgeLabel_RPmYEkk$lambda$22(text, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void GroupDropdown(final String label, final List<ModelGroup> list, final String selectedId, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
                Object next;
                Composer $composer2;
                ModelGroup it;
                Composer $composer3 = $composer.startRestartGroup(2023868893);
                ComposerKt.sourceInformation($composer3, "C(GroupDropdown)P(1!1,3)487@24166L34,492@24397L17,494@24496L1021,490@24317L1200:ModelGroupsScreen.kt#jsbuih");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer3.changed(label) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer3.changedInstance(list) ? 32 : 16;
                }
                if (($changed & 384) == 0) {
                    $dirty |= $composer3.changed(selectedId) ? 256 : 128;
                }
                if (($changed & 3072) == 0) {
                    $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2023868893, $dirty2, -1, "com.openminis.app.ui.settings.GroupDropdown (ModelGroupsScreen.kt:486)");
                    }
                    $composer3.startReplaceGroup(-899006133);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                    Object it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer3.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    final MutableState expanded$delegate = (MutableState) it$iv;
                    $composer3.endReplaceGroup();
                    Iterator<T> it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it2.next();
                            it = (ModelGroup) next;
                        }
                    } while (!Intrinsics.areEqual(it.getId(), selectedId));
                    ModelGroup modelGroup = (ModelGroup) next;
                    String name = modelGroup != null ? modelGroup.getName() : null;
                    $composer3.startReplaceGroup(-899004224);
                    ComposerKt.sourceInformation($composer3, "488@24269L42");
                    String selectedName = name == null ? StringResources_androidKt.stringResource(R.string.model_groups_none, $composer3, 0) : name;
                    $composer3.endReplaceGroup();
                    boolean zGroupDropdown$lambda$24 = GroupDropdown$lambda$24(expanded$delegate);
                    $composer3.startReplaceGroup(-898998758);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                    Object it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda12
                            public final Object invoke(Object obj) {
                                return ModelGroupsScreenKt.GroupDropdown$lambda$28$lambda$27(expanded$delegate, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox(zGroupDropdown$lambda$24, (Function1) it$iv2, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4)), ComposableLambdaKt.rememberComposableLambda(411863155, true, new AnonymousClass2(selectedName, label, expanded$delegate, function1, list), $composer3, 54), $composer3, 3504, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    $composer3.skipToGroupEnd();
                    $composer2 = $composer3;
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda13
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelGroupsScreenKt.GroupDropdown$lambda$29(label, list, selectedId, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean GroupDropdown$lambda$24(MutableState<Boolean> mutableState) {
                State $this$getValue$iv = (State) mutableState;
                return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void GroupDropdown$lambda$25(MutableState<Boolean> mutableState, boolean z) {
                Object value$iv = Boolean.valueOf(z);
                mutableState.setValue(value$iv);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit GroupDropdown$lambda$28$lambda$27(MutableState $expanded$delegate, boolean it) {
                GroupDropdown$lambda$25($expanded$delegate, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupsScreenKt$GroupDropdown$2, reason: invalid class name */
            /* JADX INFO: compiled from: ModelGroupsScreen.kt */
            @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
            static final class AnonymousClass2 implements Function3<ExposedDropdownMenuBoxScope, Composer, Integer, Unit> {
                final /* synthetic */ MutableState<Boolean> $expanded$delegate;
                final /* synthetic */ List<ModelGroup> $groups;
                final /* synthetic */ String $label;
                final /* synthetic */ Function1<String, Unit> $onSelect;
                final /* synthetic */ String $selectedName;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass2(String str, String str2, MutableState<Boolean> mutableState, Function1<? super String, Unit> function1, List<ModelGroup> list) {
                    this.$selectedName = str;
                    this.$label = str2;
                    this.$expanded$delegate = mutableState;
                    this.$onSelect = function1;
                    this.$groups = list;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ExposedDropdownMenuBoxScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ExposedDropdownMenuBoxScope $this$ExposedDropdownMenuBox, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$ExposedDropdownMenuBox, "$this$ExposedDropdownMenuBox");
                    ComposerKt.sourceInformation($composer, "C497@24587L2,499@24640L15,500@24684L54,495@24506L371,505@24946L20,505@24968L543,505@24886L625:ModelGroupsScreen.kt#jsbuih");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= ($changed & 8) == 0 ? $composer.changed($this$ExposedDropdownMenuBox) : $composer.changedInstance($this$ExposedDropdownMenuBox) ? 4 : 2;
                    }
                    int $dirty2 = $dirty;
                    if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(411863155, $dirty2, -1, "com.openminis.app.ui.settings.GroupDropdown.<anonymous> (ModelGroupsScreen.kt:495)");
                        }
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ExposedDropdownMenuBoxScope.menuAnchor-fsE2BvY$default($this$ExposedDropdownMenuBox, Modifier.Companion, MenuAnchorType.Companion.getPrimaryNotEditable-Mg6Rgbw(), false, 2, (Object) null), 0.0f, 1, (Object) null);
                        String str = this.$selectedName;
                        $composer.startReplaceGroup(-972856758);
                        ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$GroupDropdown$2$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return ModelGroupsScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0((String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        final String str2 = this.$label;
                        Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1346653683, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt.GroupDropdown.2.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C499@24642L11:ModelGroupsScreen.kt#jsbuih");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1346653683, $changed2, -1, "com.openminis.app.ui.settings.GroupDropdown.<anonymous>.<anonymous> (ModelGroupsScreen.kt:499)");
                                }
                                TextKt.Text--4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54);
                        final MutableState<Boolean> mutableState = this.$expanded$delegate;
                        OutlinedTextFieldKt.OutlinedTextField(str, (Function1) it$iv, modifierFillMaxWidth$default, false, true, (TextStyle) null, function2RememberComposableLambda, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(284201002, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt.GroupDropdown.2.3
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C500@24714L22:ModelGroupsScreen.kt#jsbuih");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(284201002, $changed2, -1, "com.openminis.app.ui.settings.GroupDropdown.<anonymous>.<anonymous> (ModelGroupsScreen.kt:500)");
                                }
                                ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(ModelGroupsScreenKt.GroupDropdown$lambda$24(mutableState), (Modifier) null, $composer2, ExposedDropdownMenuDefaults.$stable << 6, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 806903856, 0, 0, 8388008);
                        boolean zGroupDropdown$lambda$24 = ModelGroupsScreenKt.GroupDropdown$lambda$24(this.$expanded$delegate);
                        $composer.startReplaceGroup(-972845252);
                        ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                        final MutableState<Boolean> mutableState2 = this.$expanded$delegate;
                        Object it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$GroupDropdown$2$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return ModelGroupsScreenKt.AnonymousClass2.invoke$lambda$3$lambda$2(mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        $this$ExposedDropdownMenuBox.ExposedDropdownMenu-vNxi1II(zGroupDropdown$lambda$24, (Function0) it$iv2, (Modifier) null, (ScrollState) null, false, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-554417743, true, new AnonymousClass5(this.$onSelect, this.$groups, this.$expanded$delegate), $composer, 54), $composer, 48, (ExposedDropdownMenuBoxScope.$stable << 3) | 6 | (($dirty2 << 3) & 112), 1020);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.settings.ModelGroupsScreenKt$GroupDropdown$2$5, reason: invalid class name */
                /* JADX INFO: compiled from: ModelGroupsScreen.kt */
                @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
                static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
                    final /* synthetic */ List<ModelGroup> $groups;
                    final /* synthetic */ Function1<String, Unit> $onSelect;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass5(Function1<? super String, Unit> function1, List<ModelGroup> list, MutableState<Boolean> mutableState) {
                        this.$onSelect = function1;
                        this.$groups = list;
                        this.$expanded$delegate = mutableState;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$ExposedDropdownMenu, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$ExposedDropdownMenu, "$this$ExposedDropdownMenu");
                        ComposerKt.sourceInformation($composer, "C508@25103L91,506@24982L227,*515@25309L20,516@25361L107,514@25264L223:ModelGroupsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-554417743, $changed, -1, "com.openminis.app.ui.settings.GroupDropdown.<anonymous>.<anonymous> (ModelGroupsScreen.kt:506)");
                            }
                            Function2<Composer, Integer, Unit> function2M289getLambda17$app_githubDebug = ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m289getLambda17$app_githubDebug();
                            $composer.startReplaceGroup(983222562);
                            ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(this.$onSelect);
                            final Function1<String, Unit> function1 = this.$onSelect;
                            final MutableState<Boolean> mutableState = this.$expanded$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$GroupDropdown$2$5$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return ModelGroupsScreenKt.AnonymousClass2.AnonymousClass5.invoke$lambda$1$lambda$0(function1, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(function2M289getLambda17$app_githubDebug, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
                            Iterable $this$forEach$iv = this.$groups;
                            final Function1<String, Unit> function2 = this.$onSelect;
                            final MutableState<Boolean> mutableState2 = this.$expanded$delegate;
                            for (Object element$iv : $this$forEach$iv) {
                                final ModelGroup group = (ModelGroup) element$iv;
                                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2138705738, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$GroupDropdown$2$5$2$1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer2, int $changed2) {
                                        ComposerKt.sourceInformation($composer2, "C515@25311L16:ModelGroupsScreen.kt#jsbuih");
                                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                            $composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2138705738, $changed2, -1, "com.openminis.app.ui.settings.GroupDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupsScreen.kt:515)");
                                        }
                                        TextKt.Text--4IGK_g(group.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer, 54);
                                $composer.startReplaceGroup(153487601);
                                ComposerKt.sourceInformation($composer, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                                boolean invalid$iv2 = $composer.changed(function2) | $composer.changedInstance(group);
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$GroupDropdown$2$5$$ExternalSyntheticLambda1
                                        public final Object invoke() {
                                            return ModelGroupsScreenKt.AnonymousClass2.AnonymousClass5.invoke$lambda$4$lambda$3$lambda$2(function2, group, mutableState2);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                    it$iv2 = value$iv2;
                                }
                                $composer.endReplaceGroup();
                                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv2, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
                                function2 = function2;
                                mutableState2 = mutableState2;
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
                    public static final Unit invoke$lambda$1$lambda$0(Function1 $onSelect, MutableState $expanded$delegate) {
                        $onSelect.invoke((Object) null);
                        ModelGroupsScreenKt.GroupDropdown$lambda$25($expanded$delegate, false);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function1 $onSelect, ModelGroup $group, MutableState $expanded$delegate) {
                        $onSelect.invoke($group.getId());
                        ModelGroupsScreenKt.GroupDropdown$lambda$25($expanded$delegate, false);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(MutableState $expanded$delegate) {
                    ModelGroupsScreenKt.GroupDropdown$lambda$25($expanded$delegate, false);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void agentLoopModelsSectionItems(LazyListScope $this$agentLoopModelsSectionItems, final ProviderRepository providerRepository, final ProviderConfig config, final ReorderableLazyListState reorderState, final Function0<Unit> function0, final Function0<Unit> function1) {
                Iterable $this$mapNotNull$iv;
                Object next;
                Object obj;
                Iterable $this$mapNotNull$iv2 = config.getAgentLoopGroupIds();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv2) {
                    String gid = (String) element$iv$iv$iv;
                    Iterator<T> it = config.getModelGroups().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        Object next2 = it.next();
                        ModelGroup it2 = (ModelGroup) next2;
                        if (Intrinsics.areEqual(it2.getId(), gid)) {
                            obj = next2;
                            break;
                        }
                    }
                    ModelGroup modelGroup = (ModelGroup) obj;
                    if (modelGroup != null) {
                        destination$iv$iv.add(modelGroup);
                    }
                }
                Iterable $this$distinctBy$iv = (List) destination$iv$iv;
                HashSet set$iv = new HashSet();
                ArrayList list$iv = new ArrayList();
                for (Object e$iv : $this$distinctBy$iv) {
                    ModelGroup it3 = (ModelGroup) e$iv;
                    if (set$iv.add(it3.getId())) {
                        list$iv.add(e$iv);
                    }
                }
                final ArrayList pinnedGroups = list$iv;
                Iterable $this$mapNotNull$iv3 = config.getAgentLoopModelEntryIds();
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv$iv2 : $this$mapNotNull$iv3) {
                    String eid = (String) element$iv$iv$iv2;
                    Iterator<T> it4 = config.getModelEntries().iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            $this$mapNotNull$iv = $this$mapNotNull$iv3;
                            next = null;
                            break;
                        }
                        next = it4.next();
                        ModelEntry it5 = (ModelEntry) next;
                        $this$mapNotNull$iv = $this$mapNotNull$iv3;
                        if (Intrinsics.areEqual(it5.getId(), eid)) {
                            break;
                        } else {
                            $this$mapNotNull$iv3 = $this$mapNotNull$iv;
                        }
                    }
                    ModelEntry modelEntry = (ModelEntry) next;
                    if (modelEntry != null) {
                        destination$iv$iv2.add(modelEntry);
                    }
                    $this$mapNotNull$iv3 = $this$mapNotNull$iv;
                }
                Iterable $this$distinctBy$iv2 = (List) destination$iv$iv2;
                HashSet set$iv2 = new HashSet();
                ArrayList list$iv2 = new ArrayList();
                for (Object e$iv2 : $this$distinctBy$iv2) {
                    ModelEntry it6 = (ModelEntry) e$iv2;
                    if (set$iv2.add(it6.getId())) {
                        list$iv2.add(e$iv2);
                    }
                }
                final ArrayList pinnedEntries = list$iv2;
                boolean isEmpty = pinnedGroups.isEmpty() && pinnedEntries.isEmpty();
                LazyListScope.item$default($this$agentLoopModelsSectionItems, "agent_loop_section_spacer", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m290getLambda18$app_githubDebug(), 2, (Object) null);
                LazyListScope.item$default($this$agentLoopModelsSectionItems, "agent_loop_section_header", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m291getLambda19$app_githubDebug(), 2, (Object) null);
                if (isEmpty) {
                    LazyListScope.item$default($this$agentLoopModelsSectionItems, "agent_loop_section_empty", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m293getLambda20$app_githubDebug(), 2, (Object) null);
                } else {
                    final int totalRows = pinnedGroups.size() + pinnedEntries.size();
                    final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelGroupsScreenKt.agentLoopModelsSectionItems$lambda$36(((Integer) obj2).intValue(), (ModelGroup) obj3);
                        }
                    };
                    $this$agentLoopModelsSectionItems.items(pinnedGroups.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$$inlined$itemsIndexed$default$1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke(((Number) p1).intValue());
                        }

                        public final Object invoke(int index) {
                            return key$iv.invoke(Integer.valueOf(index), pinnedGroups.get(index));
                        }
                    }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$$inlined$itemsIndexed$default$2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke(((Number) p1).intValue());
                        }

                        public final Object invoke(int index) {
                            pinnedGroups.get(index);
                            return null;
                        }
                    }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$$inlined$itemsIndexed$default$3
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                            invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope $this$items, final int it7, Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                            int $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= $composer.changed($this$items) ? 4 : 2;
                            }
                            if (($changed & 48) == 0) {
                                $dirty |= $composer.changed(it7) ? 32 : 16;
                            }
                            int $dirty2 = $dirty;
                            if (!$composer.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2039820996, $dirty2, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                            }
                            final ModelGroup group = (ModelGroup) pinnedGroups.get(it7);
                            $composer.startReplaceGroup(335770875);
                            ComposerKt.sourceInformation($composer, "CP(1)*596@29129L1420,593@29011L1538:ModelGroupsScreen.kt#jsbuih");
                            ReorderableLazyListState reorderableLazyListState = reorderState;
                            String str = "agent_group:" + group.getId();
                            final ProviderConfig providerConfig = config;
                            final int i = totalRows;
                            final ProviderRepository providerRepository2 = providerRepository;
                            ReorderableLazyListKt.ReorderableItem($this$items, reorderableLazyListState, str, (Modifier) null, false, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1859294867, true, new Function4<ReorderableCollectionItemScope, Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$2$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                    invoke((ReorderableCollectionItemScope) p1, ((Boolean) p2).booleanValue(), (Composer) p3, ((Number) p4).intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:65:0x021e  */
                                /* JADX WARN: Code duplicated, block: B:68:0x022b  */
                                /* JADX WARN: Code duplicated, block: B:69:0x022d  */
                                /* JADX WARN: Code duplicated, block: B:72:0x0234  */
                                /* JADX WARN: Code duplicated, block: B:73:0x0237  */
                                /* JADX WARN: Code duplicated, block: B:76:0x02a4  */
                                /* JADX WARN: Code duplicated, block: B:79:0x02b0  */
                                /* JADX WARN: Code duplicated, block: B:80:0x02b4  */
                                /* JADX WARN: Code duplicated, block: B:99:0x0418  */
                                public final void invoke(ReorderableCollectionItemScope $this$ReorderableItem, boolean z, Composer $composer2, int $changed2) {
                                    int count$iv;
                                    boolean z2;
                                    String subtitle;
                                    CompositionLocalMap localMap$iv$iv;
                                    boolean z3;
                                    boolean z4;
                                    int compositeKeyHash$iv$iv;
                                    Function0 factory$iv$iv$iv;
                                    Composer $this$Layout_u24lambda_u240$iv$iv;
                                    boolean invalid$iv;
                                    Object value$iv;
                                    Intrinsics.checkNotNullParameter($this$ReorderableItem, "$this$ReorderableItem");
                                    ComposerKt.sourceInformation($composer2, "C605@29584L951:ModelGroupsScreen.kt#jsbuih");
                                    int $dirty3 = $changed2;
                                    if (($changed2 & 6) == 0) {
                                        $dirty3 |= $composer2.changed($this$ReorderableItem) ? 4 : 2;
                                    }
                                    int $dirty4 = $dirty3;
                                    if (($dirty4 & 131) != 130 || !$composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1859294867, $dirty4, -1, "com.openminis.app.ui.settings.agentLoopModelsSectionItems.<anonymous>.<anonymous> (ModelGroupsScreen.kt:597)");
                                        }
                                        Iterable $this$count$iv = group.getMemberEntryIds();
                                        ProviderConfig providerConfig2 = providerConfig;
                                        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                                            count$iv = 0;
                                        } else {
                                            count$iv = 0;
                                            for (Object element$iv : $this$count$iv) {
                                                String mid = (String) element$iv;
                                                Iterable $this$any$iv = providerConfig2.getModelEntries();
                                                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                                    Iterator it8 = $this$any$iv.iterator();
                                                    while (true) {
                                                        if (it8.hasNext()) {
                                                            Object element$iv2 = it8.next();
                                                            ModelEntry it9 = (ModelEntry) element$iv2;
                                                            if (Intrinsics.areEqual(it9.getId(), mid)) {
                                                                z2 = true;
                                                                break;
                                                            }
                                                        } else {
                                                            z2 = false;
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                if (z2 && (count$iv = count$iv + 1) < 0) {
                                                    CollectionsKt.throwCountOverflow();
                                                }
                                            }
                                        }
                                        int resolvedCount = count$iv;
                                        if (resolvedCount == 1) {
                                            $composer2.startReplaceGroup(-621285194);
                                            ComposerKt.sourceInformation($composer2, "601@29364L63");
                                            String strStringResource = StringResources_androidKt.stringResource(R.string.agent_loop_models_model_count_singular, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            subtitle = strStringResource;
                                        } else {
                                            $composer2.startReplaceGroup(-621176663);
                                            ComposerKt.sourceInformation($composer2, "603@29473L76");
                                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.agent_loop_models_model_count_plural, new Object[]{Integer.valueOf(resolvedCount)}, $composer2, 0);
                                            $composer2.endReplaceGroup();
                                            subtitle = strStringResource2;
                                        }
                                        int i2 = it7;
                                        int i3 = i;
                                        final ModelGroup modelGroup2 = group;
                                        final ProviderRepository providerRepository3 = providerRepository2;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                        Modifier modifier$iv = Modifier.Companion;
                                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                        int $changed$iv$iv = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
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
                                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                            localMap$iv$iv = localMap$iv$iv2;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                            }
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                            int i4 = ($changed$iv$iv$iv >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                            int i5 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -838055625, "C608@29724L145,607@29675L842:ModelGroupsScreen.kt#jsbuih");
                                            $composer2.startReplaceGroup(527154413);
                                            ComposerKt.sourceInformation($composer2, "606@29629L25");
                                            if (i2 != 0) {
                                                ModelGroupsScreenKt.SectionDividerInsetCard($composer2, 0);
                                            }
                                            $composer2.endReplaceGroup();
                                            Modifier modifier = Modifier.Companion;
                                            if (i2 == 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (i2 == i3 - 1) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            Modifier modifier$iv2 = ModelGroupsScreenKt.cardRow(modifier, z3, z4, $composer2, 6);
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                            int $changed$iv$iv2 = (0 << 3) & 112;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                                            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                            if (!($composer2.getApplier() instanceof Applier)) {
                                                ComposablesKt.invalidApplier();
                                            }
                                            $composer2.startReusableNode();
                                            if ($composer2.getInserting()) {
                                                $composer2.createNode(factory$iv$iv$iv);
                                            } else {
                                                $composer2.useNode();
                                            }
                                            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                                            }
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                                            int i7 = ((0 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer2, 518166304, "C616@30066L55,617@30162L53,613@29919L576:ModelGroupsScreen.kt#jsbuih");
                                            String name = modelGroup2.getName();
                                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.agent_loop_section_group_badge, $composer2, 0);
                                            $composer2.startReplaceGroup(1125100952);
                                            ComposerKt.sourceInformation($composer2, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                                            invalid$iv = $composer2.changedInstance(providerRepository3) | $composer2.changedInstance(modelGroup2);
                                            value$iv = $composer2.rememberedValue();
                                            if (!invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                                                value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$2$1$1$1$1$1
                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                        m590invoke();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                    public final void m590invoke() {
                                                        providerRepository3.removeAgentLoopGroup(modelGroup2.getId());
                                                    }
                                                };
                                                $composer2.updateRememberedValue(value$iv);
                                            }
                                            $composer2.endReplaceGroup();
                                            ModelGroupsScreenKt.AgentLoopRow(name, subtitle, strStringResource3, (Function0) value$iv, Modifier.Companion.then(ReorderableCollectionItemScope.DefaultImpls.draggableHandle$default($this$ReorderableItem, Modifier.Companion, false, (MutableInteractionSource) null, (Function1) null, (Function0) null, 15, (Object) null)), $composer2, 0, 0);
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
                                                return;
                                            }
                                            return;
                                        }
                                        localMap$iv$iv = localMap$iv$iv2;
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                        int i8 = ($changed$iv$iv$iv >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                                        int i9 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -838055625, "C608@29724L145,607@29675L842:ModelGroupsScreen.kt#jsbuih");
                                        $composer2.startReplaceGroup(527154413);
                                        ComposerKt.sourceInformation($composer2, "606@29629L25");
                                        if (i2 != 0) {
                                            ModelGroupsScreenKt.SectionDividerInsetCard($composer2, 0);
                                        }
                                        $composer2.endReplaceGroup();
                                        Modifier modifier2 = Modifier.Companion;
                                        if (i2 == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (i2 == i3 - 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        Modifier modifier$iv3 = ModelGroupsScreenKt.cardRow(modifier2, z3, z4, $composer2, 6);
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                        Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                        int $changed$iv$iv3 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                                        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer2.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer2.startReusableNode();
                                        if ($composer2.getInserting()) {
                                            $composer2.createNode(factory$iv$iv$iv);
                                        } else {
                                            $composer2.useNode();
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                                        int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                                        int i11 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer2, 518166304, "C616@30066L55,617@30162L53,613@29919L576:ModelGroupsScreen.kt#jsbuih");
                                        String name2 = modelGroup2.getName();
                                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.agent_loop_section_group_badge, $composer2, 0);
                                        $composer2.startReplaceGroup(1125100952);
                                        ComposerKt.sourceInformation($composer2, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                                        invalid$iv = $composer2.changedInstance(providerRepository3) | $composer2.changedInstance(modelGroup2);
                                        value$iv = $composer2.rememberedValue();
                                        if (!invalid$iv) {
                                        }
                                        value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$2$1$1$1$1$1
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m590invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m590invoke() {
                                                providerRepository3.removeAgentLoopGroup(modelGroup2.getId());
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv);
                                        $composer2.endReplaceGroup();
                                        ModelGroupsScreenKt.AgentLoopRow(name2, subtitle, strStringResource4, (Function0) value$iv, Modifier.Companion.then(ReorderableCollectionItemScope.DefaultImpls.draggableHandle$default($this$ReorderableItem, Modifier.Companion, false, (MutableInteractionSource) null, (Function1) null, (Function0) null, 15, (Object) null)), $composer2, 0, 0);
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
                                            return;
                                        }
                                        return;
                                    }
                                    $composer2.skipToGroupEnd();
                                }
                            }, $composer, 54), $composer, ((($dirty2 & 14) | ($dirty2 & 112)) & 14) | 1572864, 28);
                            $composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }));
                    final Function2 key$iv2 = new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelGroupsScreenKt.agentLoopModelsSectionItems$lambda$38(((Integer) obj2).intValue(), (ModelEntry) obj3);
                        }
                    };
                    $this$agentLoopModelsSectionItems.items(pinnedEntries.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$$inlined$itemsIndexed$default$4
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke(((Number) p1).intValue());
                        }

                        public final Object invoke(int index) {
                            return key$iv2.invoke(Integer.valueOf(index), pinnedEntries.get(index));
                        }
                    }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$$inlined$itemsIndexed$default$5
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke(((Number) p1).intValue());
                        }

                        public final Object invoke(int index) {
                            pinnedEntries.get(index);
                            return null;
                        }
                    }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$$inlined$itemsIndexed$default$6
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                            invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope $this$items, final int it7, Composer $composer, int $changed) {
                            ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                            int $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= $composer.changed($this$items) ? 4 : 2;
                            }
                            if (($changed & 48) == 0) {
                                $dirty |= $composer.changed(it7) ? 32 : 16;
                            }
                            int $dirty2 = $dirty;
                            if (!$composer.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2039820996, $dirty2, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                            }
                            final ModelEntry entry = (ModelEntry) pinnedEntries.get(it7);
                            $composer.startReplaceGroup(337406745);
                            ComposerKt.sourceInformation($composer, "CP(1)*633@30786L1166,630@30668L1284:ModelGroupsScreen.kt#jsbuih");
                            ReorderableLazyListState reorderableLazyListState = reorderState;
                            String str = "agent_entry:" + entry.getId();
                            final ProviderConfig providerConfig = config;
                            final List list = pinnedGroups;
                            final int i = totalRows;
                            final ProviderRepository providerRepository2 = providerRepository;
                            ReorderableLazyListKt.ReorderableItem($this$items, reorderableLazyListState, str, (Modifier) null, false, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(165846225, true, new Function4<ReorderableCollectionItemScope, Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$4$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                                    invoke((ReorderableCollectionItemScope) p1, ((Boolean) p2).booleanValue(), (Composer) p3, ((Number) p4).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ReorderableCollectionItemScope $this$ReorderableItem, boolean z, Composer $composer2, int $changed2) {
                                    Object next3;
                                    Function0 factory$iv$iv$iv;
                                    ProviderInstance it8;
                                    Intrinsics.checkNotNullParameter($this$ReorderableItem, "$this$ReorderableItem");
                                    ComposerKt.sourceInformation($composer2, "C638@31011L927:ModelGroupsScreen.kt#jsbuih");
                                    int $dirty3 = $changed2;
                                    if (($changed2 & 6) == 0) {
                                        $dirty3 |= $composer2.changed($this$ReorderableItem) ? 4 : 2;
                                    }
                                    int $dirty4 = $dirty3;
                                    if (($dirty4 & 131) == 130 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(165846225, $dirty4, -1, "com.openminis.app.ui.settings.agentLoopModelsSectionItems.<anonymous>.<anonymous> (ModelGroupsScreen.kt:634)");
                                    }
                                    List<ProviderInstance> instances = providerConfig.getInstances();
                                    ModelEntry modelEntry2 = entry;
                                    Iterator<T> it9 = instances.iterator();
                                    do {
                                        if (!it9.hasNext()) {
                                            next3 = null;
                                            break;
                                        } else {
                                            next3 = it9.next();
                                            it8 = (ProviderInstance) next3;
                                        }
                                    } while (!Intrinsics.areEqual(it8.getId(), modelEntry2.getProviderInstanceId()));
                                    ProviderInstance providerInstance = (ProviderInstance) next3;
                                    String instanceLabel = providerInstance != null ? providerInstance.getLabel() : null;
                                    int absIndex = list.size() + it7;
                                    int i2 = i;
                                    final ModelEntry modelEntry3 = entry;
                                    final ProviderRepository providerRepository3 = providerRepository2;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Modifier modifier$iv = Modifier.Companion;
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv = (0 << 3) & 112;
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
                                    int i3 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                    int i4 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -836640785, "C641@31154L151,640@31105L815:ModelGroupsScreen.kt#jsbuih");
                                    $composer2.startReplaceGroup(527200080);
                                    ComposerKt.sourceInformation($composer2, "639@31059L25");
                                    if (absIndex != 0) {
                                        ModelGroupsScreenKt.SectionDividerInsetCard($composer2, 0);
                                    }
                                    $composer2.endReplaceGroup();
                                    Modifier modifier$iv2 = ModelGroupsScreenKt.cardRow(Modifier.Companion, absIndex == 0, absIndex == i2 - 1, $composer2, 6);
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                    int $changed$iv$iv2 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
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
                                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                                    int i6 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 519589793, "C650@31565L53,646@31355L543:ModelGroupsScreen.kt#jsbuih");
                                    String displayName = modelEntry3.getModel().getDisplayName();
                                    $composer2.startReplaceGroup(1125145848);
                                    ComposerKt.sourceInformation($composer2, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                                    boolean invalid$iv = $composer2.changedInstance(providerRepository3) | $composer2.changedInstance(modelEntry3);
                                    Object value$iv = $composer2.rememberedValue();
                                    if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                                        value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$agentLoopModelsSectionItems$4$1$1$1$1$1
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m591invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m591invoke() {
                                                providerRepository3.removeAgentLoopEntry(modelEntry3.getId());
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv);
                                    }
                                    $composer2.endReplaceGroup();
                                    ModelGroupsScreenKt.AgentLoopRow(displayName, instanceLabel, null, (Function0) value$iv, Modifier.Companion.then(ReorderableCollectionItemScope.DefaultImpls.draggableHandle$default($this$ReorderableItem, Modifier.Companion, false, (MutableInteractionSource) null, (Function1) null, (Function0) null, 15, (Object) null)), $composer2, 384, 0);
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
                                }
                            }, $composer, 54), $composer, ((($dirty2 & 14) | ($dirty2 & 112)) & 14) | 1572864, 28);
                            $composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }));
                }
                LazyListScope.item$default($this$agentLoopModelsSectionItems, "agent_loop_section_add_buttons", (Object) null, ComposableLambdaKt.composableLambdaInstance(1908587247, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt.agentLoopModelsSectionItems.5
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C664@32023L1413:ModelGroupsScreen.kt#jsbuih");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1908587247, $changed, -1, "com.openminis.app.ui.settings.agentLoopModelsSectionItems.<anonymous> (ModelGroupsScreen.kt:664)");
                            }
                            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(8));
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                            Function0<Unit> function2 = function0;
                            Function0<Unit> function3 = function1;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                $composer.createNode(factory$iv$iv$iv);
                            } else {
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
                            int i2 = ((54 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -618373921, "C670@32243L585,684@32841L585:ModelGroupsScreen.kt#jsbuih");
                            MinisButtonKt.MinisOutlinedButton(function2, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), false, RoundedCornerShapeKt.RoundedCornerShape(50), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(16), Dp.constructor-impl(8)), (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m294getLambda21$app_githubDebug(), $composer, 817889280, 372);
                            MinisButtonKt.MinisOutlinedButton(function3, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), false, RoundedCornerShapeKt.RoundedCornerShape(50), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(16), Dp.constructor-impl(8)), (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m295getLambda22$app_githubDebug(), $composer, 817889280, 372);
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
                }), 2, (Object) null);
                LazyListScope.item$default($this$agentLoopModelsSectionItems, "agent_loop_section_footer", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m296getLambda23$app_githubDebug(), 2, (Object) null);
                LazyListScope.item$default($this$agentLoopModelsSectionItems, "bottom_gap", (Object) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m297getLambda24$app_githubDebug(), 2, (Object) null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object agentLoopModelsSectionItems$lambda$36(int i, ModelGroup g) {
                Intrinsics.checkNotNullParameter(g, "g");
                return "agent_group:" + g.getId();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object agentLoopModelsSectionItems$lambda$38(int i, ModelEntry e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return "agent_entry:" + e.getId();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:103:0x040a  */
            /* JADX WARN: Code duplicated, block: B:106:0x0416  */
            /* JADX WARN: Code duplicated, block: B:107:0x041c  */
            /* JADX WARN: Code duplicated, block: B:110:0x044d  */
            /* JADX WARN: Code duplicated, block: B:114:0x0463 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:118:0x050f  */
            /* JADX WARN: Code duplicated, block: B:119:0x053a  */
            /* JADX WARN: Code duplicated, block: B:122:0x0566  */
            /* JADX WARN: Code duplicated, block: B:126:0x056f  */
            /* JADX WARN: Code duplicated, block: B:128:0x0572  */
            /* JADX WARN: Code duplicated, block: B:129:0x05e5  */
            /* JADX WARN: Code duplicated, block: B:132:0x0672  */
            /* JADX WARN: Code duplicated, block: B:84:0x021b  */
            /* JADX WARN: Code duplicated, block: B:88:0x02ed  */
            /* JADX WARN: Code duplicated, block: B:91:0x02f9  */
            /* JADX WARN: Code duplicated, block: B:92:0x02ff  */
            /* JADX WARN: Code duplicated, block: B:95:0x0332  */
            /* JADX WARN: Code duplicated, block: B:98:0x0345  */
            /* JADX WARN: Code duplicated, block: B:99:0x0348  */
            /* JADX WARN: Not found block with instruction: 0x02c3: MOVE (r14v0 ?? I:??[OBJECT, ARRAY] A[D('$composer' androidx.compose.runtime.Composer)]) A[DONT_GENERATE, REMOVE] */
            public static final void AgentLoopRow(final String title, final String subtitle, final String badge, final Function0<Unit> function0, Modifier dragHandleModifier, Composer $composer, final int $changed, final int i) {
                Modifier modifier;
                MeasurePolicy measurePolicy$iv;
                Arrangement.Horizontal horizontalArrangement$iv;
                Object it$iv;
                MeasurePolicy measurePolicy$iv2;
                int compositeKeyHash$iv$iv;
                CompositionLocalMap localMap$iv$iv;
                Function0 factory$iv$iv$iv;
                Function0 factory$iv$iv$iv2;
                Composer $this$Layout_u24lambda_u240$iv$iv;
                CompositionLocalMap localMap$iv$iv2;
                MeasurePolicy measurePolicy$iv3;
                int compositeKeyHash$iv$iv2;
                Function0 factory$iv$iv$iv3;
                Modifier dragHandleModifier2;
                Function0 factory$iv$iv$iv4;
                Composer $this$Layout_u24lambda_u240$iv$iv2;
                String str;
                boolean z;
                Composer $composer2;
                Composer $composer3 = $composer.startRestartGroup(1158975927);
                ComposerKt.sourceInformation($composer3, "C(AgentLoopRow)P(4,3!1,2)722@34211L2290:ModelGroupsScreen.kt#jsbuih");
                int $dirty = $changed;
                if ((i & 1) != 0) {
                    $dirty |= 6;
                } else if (($changed & 6) == 0) {
                    $dirty |= $composer3.changed(title) ? 4 : 2;
                }
                if ((i & 2) != 0) {
                    $dirty |= 48;
                } else if (($changed & 48) == 0) {
                    $dirty |= $composer3.changed(subtitle) ? 32 : 16;
                }
                if ((i & 4) != 0) {
                    $dirty |= 384;
                } else if (($changed & 384) == 0) {
                    $dirty |= $composer3.changed(badge) ? 256 : 128;
                }
                if ((i & 8) != 0) {
                    $dirty |= 3072;
                } else if (($changed & 3072) == 0) {
                    $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
                }
                int i2 = i & 16;
                if (i2 != 0) {
                    $dirty |= 24576;
                    modifier = dragHandleModifier;
                } else if (($changed & 24576) == 0) {
                    modifier = dragHandleModifier;
                    $dirty |= $composer3.changed(modifier) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
                } else {
                    modifier = dragHandleModifier;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
                    $composer3.skipToGroupEnd();
                    dragHandleModifier2 = modifier;
                } else {
                    Modifier dragHandleModifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1158975927, $dirty2, -1, "com.openminis.app.ui.settings.AgentLoopRow (ModelGroupsScreen.kt:721)");
                    }
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(6));
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(factory$iv$iv$iv5);
                    } else {
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv = measurePolicy$iv4;
                        horizontalArrangement$iv = horizontalArrangement$iv2;
                    } else {
                        measurePolicy$iv = measurePolicy$iv4;
                        horizontalArrangement$iv = horizontalArrangement$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i4 = ((390 >> 6) & 112) | 6;
                        RowScope $this$AgentLoopRow_u24lambda_u2444 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 131153942, "C734@34811L2,733@34777L435,744@35221L867,765@36097L398:ModelGroupsScreen.kt#jsbuih");
                        $composer3.startReplaceGroup(835514137);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer3.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) it$iv, SizeKt.size-3ABfNKs(dragHandleModifier3, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m298getLambda25$app_githubDebug(), $composer3, 196614, 28);
                        Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(RowScope.weight$default($this$AgentLoopRow_u24lambda_u2444, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(4), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv2 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv;
                            $composer3.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            localMap$iv$iv2 = localMap$iv$iv;
                            measurePolicy$iv3 = measurePolicy$iv2;
                        } else {
                            localMap$iv$iv2 = localMap$iv$iv;
                            measurePolicy$iv3 = measurePolicy$iv2;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            int i6 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1807666625, "C745@35296L510:ModelGroupsScreen.kt#jsbuih");
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv$iv = Modifier.Companion;
                            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv3 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            dragHandleModifier2 = dragHandleModifier3;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                                $composer3.createNode(factory$iv$iv$iv4);
                            } else {
                                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope = RowScopeInstance.INSTANCE;
                            int i8 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1077668540, "C748@35448L10,749@35512L11,746@35366L238:ModelGroupsScreen.kt#jsbuih");
                            TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty2 & 14) | 196608, 0, 65498);
                            $composer3.startReplaceGroup(380886400);
                            ComposerKt.sourceInformation($composer3, "753@35662L39,754@35754L11,754@35722L52");
                            if (badge != null) {
                                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                                m579BadgeLabelRPmYEkk(badge, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, ($dirty2 >> 6) & 14);
                            }
                            $composer3.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.startReplaceGroup(-1443768935);
                            ComposerKt.sourceInformation($composer3, "760@35953L10,761@36017L11,758@35868L196");
                            str = subtitle;
                            if (str != null || str.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                $composer2 = $composer3;
                            } else {
                                $composer2 = $composer3;
                                TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                            }
                            $composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            r83.endNode();
                            ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                            IconButtonKt.IconButton(function0, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m299getLambda26$app_githubDebug(), (Composer) r83, (($dirty2 >> 9) & 14) | 196656, 28);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            r62.endNode();
                            ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                            ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1807666625, "C745@35296L510:ModelGroupsScreen.kt#jsbuih");
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv$iv2 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv4 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        dragHandleModifier2 = dragHandleModifier3;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv4 = factory$iv$iv$iv3;
                            $composer3.createNode(factory$iv$iv$iv4);
                        } else {
                            factory$iv$iv$iv4 = factory$iv$iv$iv3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        int i12 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1077668540, "C748@35448L10,749@35512L11,746@35366L238:ModelGroupsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty2 & 14) | 196608, 0, 65498);
                        $composer3.startReplaceGroup(380886400);
                        ComposerKt.sourceInformation($composer3, "753@35662L39,754@35754L11,754@35722L52");
                        if (badge != null) {
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                            m579BadgeLabelRPmYEkk(badge, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, ($dirty2 >> 6) & 14);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1443768935);
                        ComposerKt.sourceInformation($composer3, "760@35953L10,761@36017L11,758@35868L196");
                        str = subtitle;
                        if (str != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (z) {
                            $composer2 = $composer3;
                            TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                        } else {
                            $composer2 = $composer3;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r83.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                        IconButtonKt.IconButton(function0, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m299getLambda26$app_githubDebug(), (Composer) r83, (($dirty2 >> 9) & 14) | 196656, 28);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r62.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i13 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i14 = ((390 >> 6) & 112) | 6;
                    RowScope $this$AgentLoopRow_u24lambda_u2445 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 131153942, "C734@34811L2,733@34777L435,744@35221L867,765@36097L398:ModelGroupsScreen.kt#jsbuih");
                    $composer3.startReplaceGroup(835514137);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    }
                    $composer3.endReplaceGroup();
                    IconButtonKt.IconButton((Function0) it$iv, SizeKt.size-3ABfNKs(dragHandleModifier3, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m298getLambda25$app_githubDebug(), $composer3, 196614, 28);
                    Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(RowScope.weight$default($this$AgentLoopRow_u24lambda_u2445, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(4), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv5 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv2 = factory$iv$iv$iv;
                        $composer3.createNode(factory$iv$iv$iv2);
                    } else {
                        factory$iv$iv$iv2 = factory$iv$iv$iv;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        localMap$iv$iv2 = localMap$iv$iv;
                        measurePolicy$iv3 = measurePolicy$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int i16 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1807666625, "C745@35296L510:ModelGroupsScreen.kt#jsbuih");
                        Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv$iv3 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv4, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv6 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        dragHandleModifier2 = dragHandleModifier3;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv4 = factory$iv$iv$iv3;
                            $composer3.createNode(factory$iv$iv$iv4);
                        } else {
                            factory$iv$iv$iv4 = factory$iv$iv$iv3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        int i17 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope3 = RowScopeInstance.INSTANCE;
                        int i18 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1077668540, "C748@35448L10,749@35512L11,746@35366L238:ModelGroupsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty2 & 14) | 196608, 0, 65498);
                        $composer3.startReplaceGroup(380886400);
                        ComposerKt.sourceInformation($composer3, "753@35662L39,754@35754L11,754@35722L52");
                        if (badge != null) {
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                            m579BadgeLabelRPmYEkk(badge, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, ($dirty2 >> 6) & 14);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-1443768935);
                        ComposerKt.sourceInformation($composer3, "760@35953L10,761@36017L11,758@35868L196");
                        str = subtitle;
                        if (str != null) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (z) {
                            $composer2 = $composer3;
                            TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                        } else {
                            $composer2 = $composer3;
                        }
                        $composer2.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r83.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                        IconButtonKt.IconButton(function0, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m299getLambda26$app_githubDebug(), (Composer) r83, (($dirty2 >> 9) & 14) | 196656, 28);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r62.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        localMap$iv$iv2 = localMap$iv$iv;
                        measurePolicy$iv3 = measurePolicy$iv2;
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i19 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    int i110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1807666625, "C745@35296L510:ModelGroupsScreen.kt#jsbuih");
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv$iv4 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv5, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv7 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv4);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    dragHandleModifier2 = dragHandleModifier3;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer3.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv7);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    int i111 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    int i112 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1077668540, "C748@35448L10,749@35512L11,746@35366L238:ModelGroupsScreen.kt#jsbuih");
                    TextKt.Text--4IGK_g(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, ($dirty2 & 14) | 196608, 0, 65498);
                    $composer3.startReplaceGroup(380886400);
                    ComposerKt.sourceInformation($composer3, "753@35662L39,754@35754L11,754@35722L52");
                    if (badge != null) {
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                        m579BadgeLabelRPmYEkk(badge, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, ($dirty2 >> 6) & 14);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-1443768935);
                    ComposerKt.sourceInformation($composer3, "760@35953L10,761@36017L11,758@35868L196");
                    str = subtitle;
                    if (str != null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (z) {
                        $composer2 = $composer3;
                        TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, ($dirty2 >> 3) & 14, 0, 65530);
                    } else {
                        $composer2 = $composer3;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r83.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r83);
                    IconButtonKt.IconButton(function0, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m299getLambda26$app_githubDebug(), (Composer) r83, (($dirty2 >> 9) & 14) | 196656, 28);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r62.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r62);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier2 = dragHandleModifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelGroupsScreenKt.AgentLoopRow$lambda$45(title, subtitle, badge, function0, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Modifier cardRow(Modifier $this$cardRow, boolean isFirst, boolean isLast, Composer $composer, int $changed) {
                Shape shape;
                $composer.startReplaceGroup(1393965066);
                ComposerKt.sourceInformation($composer, "C(cardRow)802@37723L11:ModelGroupsScreen.kt#jsbuih");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1393965066, $changed, -1, "com.openminis.app.ui.settings.cardRow (ModelGroupsScreen.kt:790)");
                }
                if (isFirst && isLast) {
                    shape = (Shape) SectionDesign.INSTANCE.getCardShape();
                } else if (isFirst) {
                    shape = (Shape) RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(Dp.constructor-impl(12), Dp.constructor-impl(12), 0.0f, 0.0f, 12, (Object) null);
                } else if (isLast) {
                    shape = (Shape) RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0.0f, 0.0f, Dp.constructor-impl(12), Dp.constructor-impl(12), 3, (Object) null);
                } else {
                    shape = RectangleShapeKt.getRectangleShape();
                }
                Modifier modifier = PaddingKt.padding-qDBjuR0$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-VpY3zN4$default($this$cardRow, SectionDesign.INSTANCE.getScreenHorizontalPadding-D9Ej5fM(), 0.0f, 2, (Object) null), shape), SectionDesign.INSTANCE.cardColor-WaAFU9c($composer, 6), (Shape) null, 2, (Object) null), 0.0f, isFirst ? SectionDesign.INSTANCE.getCardInnerVerticalPadding-D9Ej5fM() : Dp.constructor-impl(0), 0.0f, isLast ? SectionDesign.INSTANCE.getCardInnerVerticalPadding-D9Ej5fM() : Dp.constructor-impl(0), 5, (Object) null);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return modifier;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void SectionDividerInsetCard(Composer $composer, final int $changed) {
                Composer $composer2 = $composer.startRestartGroup(1438444919);
                ComposerKt.sourceInformation($composer2, "C(SectionDividerInsetCard)818@38352L11,814@38180L424:ModelGroupsScreen.kt#jsbuih");
                if ($changed != 0 || !$composer2.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1438444919, $changed, -1, "com.openminis.app.ui.settings.SectionDividerInsetCard (ModelGroupsScreen.kt:813)");
                    }
                    Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), SectionDesign.INSTANCE.getScreenHorizontalPadding-D9Ej5fM(), 0.0f, 2, (Object) null), SectionDesign.INSTANCE.cardColor-WaAFU9c($composer2, 6), (Shape) null, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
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
                    int i2 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1683092326, "C823@38573L14,820@38382L216:ModelGroupsScreen.kt#jsbuih");
                    DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, SectionDesign.INSTANCE.getDividerStartInset-D9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, (Object) null), SectionDesign.INSTANCE.getDividerThickness-D9Ej5fM(), SectionDesign.INSTANCE.dividerColor-WaAFU9c($composer2, 6), $composer2, 54, 0);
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
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda14
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelGroupsScreenKt.SectionDividerInsetCard$lambda$47($changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            private static final List<GroupModalityMarker> groupTopModalities(ModelGroup group, ProviderConfig config) {
                Object next;
                LLMModel model;
                ModelEntry it;
                Set inputs = new LinkedHashSet();
                Set outputs = new LinkedHashSet();
                for (String str : group.getMemberEntryIds()) {
                    Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                    String entryId = str;
                    Iterator<T> it2 = config.getModelEntries().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        it = (ModelEntry) next;
                    } while (!Intrinsics.areEqual(it.getId(), entryId));
                    ModelEntry modelEntry = (ModelEntry) next;
                    if (modelEntry != null && (model = modelEntry.getModel()) != null) {
                        Iterable inputModalities = model.getInputModalities();
                        if (inputModalities == null) {
                            inputModalities = CollectionsKt.emptyList();
                        }
                        Iterable $this$forEach$iv = inputModalities;
                        for (Object element$iv : $this$forEach$iv) {
                            String it3 = (String) element$iv;
                            String lowerCase = it3.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            inputs.add(lowerCase);
                        }
                        List<String> outputModalities = model.getOutputModalities();
                        if (outputModalities == null) {
                            outputModalities = CollectionsKt.emptyList();
                        }
                        if (outputModalities.isEmpty()) {
                            outputs.add("text");
                        } else {
                            Iterable $this$forEach$iv2 = outputModalities;
                            for (Object element$iv2 : $this$forEach$iv2) {
                                String it4 = (String) element$iv2;
                                String lowerCase2 = it4.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                outputs.add(lowerCase2);
                            }
                        }
                    }
                }
                Iterable $this$filter$iv = GROUP_MODALITY_PRIORITY;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    GroupModalityMarker marker = (GroupModalityMarker) element$iv$iv;
                    if (marker.isOutput() ? outputs.contains(marker.getKind()) : inputs.contains(marker.getKind())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                return CollectionsKt.take((List) destination$iv$iv, 2);
            }

            private static final void GroupModalityIcon(final GroupModalityMarker marker, Composer $composer, final int $changed) {
                Triple triple;
                Composer $composer2 = $composer.startRestartGroup(-1250993801);
                ComposerKt.sourceInformation($composer2, "C(GroupModalityIcon)887@41423L11,888@41477L11,901@42670L24,901@42622L103:ModelGroupsScreen.kt#jsbuih");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer2.changed(marker) ? 4 : 2;
                }
                int $dirty2 = $dirty;
                if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1250993801, $dirty2, -1, "com.openminis.app.ui.settings.GroupModalityIcon (ModelGroupsScreen.kt:886)");
                    }
                    long outputTint = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                    long inputTint = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                    Modifier size = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14));
                    if (marker.isOutput() && Intrinsics.areEqual(marker.getKind(), "video")) {
                        triple = new Triple(MovieCreationKt.getMovieCreation(Icons.INSTANCE.getDefault()), Integer.valueOf(R.string.modeldetail_video_output), Color.box-impl(outputTint));
                    } else if (marker.isOutput() && Intrinsics.areEqual(marker.getKind(), "image")) {
                        triple = new Triple(AddPhotoAlternateKt.getAddPhotoAlternate(Icons.INSTANCE.getDefault()), Integer.valueOf(R.string.modeldetail_image_output), Color.box-impl(outputTint));
                    } else if (marker.isOutput() && Intrinsics.areEqual(marker.getKind(), "audio")) {
                        triple = new Triple(VolumeUpKt.getVolumeUp(Icons.INSTANCE.getDefault()), Integer.valueOf(R.string.modelgroup_speech_output), Color.box-impl(outputTint));
                    } else if (marker.isOutput() && Intrinsics.areEqual(marker.getKind(), "text")) {
                        triple = new Triple(ArticleKt.getArticle(Icons.AutoMirrored.Filled.INSTANCE), Integer.valueOf(R.string.modelgroup_text_generation), Color.box-impl(outputTint));
                    } else if (Intrinsics.areEqual(marker.getKind(), "audio")) {
                        triple = new Triple(MicKt.getMic(Icons.INSTANCE.getDefault()), Integer.valueOf(R.string.modelgroup_speech_transcription), Color.box-impl(inputTint));
                    } else if (Intrinsics.areEqual(marker.getKind(), "video")) {
                        triple = new Triple(VideocamKt.getVideocam(Icons.INSTANCE.getDefault()), Integer.valueOf(R.string.modeldetail_video_input), Color.box-impl(inputTint));
                    } else if (Intrinsics.areEqual(marker.getKind(), "image")) {
                        triple = new Triple(ImageKt.getImage(Icons.INSTANCE.getDefault()), Integer.valueOf(R.string.modeldetail_image_input), Color.box-impl(inputTint));
                    } else {
                        if (!Intrinsics.areEqual(marker.getKind(), "pdf")) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda10
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ModelGroupsScreenKt.GroupModalityIcon$lambda$52(marker, $changed, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        triple = new Triple(InsertDriveFileKt.getInsertDriveFile(Icons.AutoMirrored.Filled.INSTANCE), Integer.valueOf(R.string.modeldetail_pdf_input), Color.box-impl(inputTint));
                    }
                    ImageVector vector = (ImageVector) triple.component1();
                    int labelRes = ((Number) triple.component2()).intValue();
                    long tint = ((Color) triple.component3()).unbox-impl();
                    IconKt.Icon-ww6aTOc(vector, StringResources_androidKt.stringResource(labelRes, $composer2, 0), size, tint, $composer2, 384, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda11
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelGroupsScreenKt.GroupModalityIcon$lambda$53(marker, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:149:0x045e  */
            /* JADX WARN: Code duplicated, block: B:151:0x0480  */
            /* JADX WARN: Code duplicated, block: B:154:0x04cc  */
            /* JADX WARN: Code duplicated, block: B:157:0x055d  */
            /* JADX WARN: Code duplicated, block: B:160:0x0569  */
            /* JADX WARN: Code duplicated, block: B:161:0x056f  */
            /* JADX WARN: Code duplicated, block: B:172:0x0683  */
            /* JADX WARN: Code duplicated, block: B:175:0x068f  */
            /* JADX WARN: Code duplicated, block: B:176:0x0695  */
            /* JADX WARN: Code duplicated, block: B:188:0x0796 A[LOOP:4: B:186:0x0790->B:188:0x0796, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:191:0x07c2  */
            /* JADX WARN: Code duplicated, block: B:192:0x07da  */
            /* JADX WARN: Code duplicated, block: B:195:0x07ef  */
            /* JADX WARN: Code duplicated, block: B:198:0x0811  */
            /* JADX WARN: Code duplicated, block: B:199:0x0828  */
            /* JADX WARN: Code duplicated, block: B:202:0x0849  */
            /* JADX WARN: Code duplicated, block: B:203:0x0875  */
            /* JADX WARN: Code duplicated, block: B:206:0x08a5  */
            /* JADX WARN: Code duplicated, block: B:207:0x08c2  */
            /* JADX WARN: Code duplicated, block: B:210:0x091f  */
            /* JADX WARN: Code duplicated, block: B:212:0x0922  */
            /* JADX WARN: Code duplicated, block: B:213:0x0982  */
            /* JADX WARN: Code duplicated, block: B:216:0x09f3  */
            public static final void GroupRow(final ModelGroup group, final ProviderConfig config, final Function0<Unit> function0, Modifier dragHandleModifier, Composer $composer, final int $changed, final int i) throws NoWhenBranchMatchedException {
                Modifier modifier;
                String strStringResource;
                int count$iv;
                int $dirty;
                Object next;
                Function0 factory$iv$iv$iv;
                MeasurePolicy measurePolicy$iv;
                CompositionLocalMap localMap$iv$iv;
                Modifier dragHandleModifier2;
                int compositeKeyHash$iv$iv;
                Composer $composer2;
                Function0 factory$iv$iv$iv2;
                Function0 factory$iv$iv$iv3;
                Composer $this$Layout_u24lambda_u240$iv$iv;
                int compositeKeyHash$iv$iv2;
                Function0 factory$iv$iv$iv4;
                Function0 factory$iv$iv$iv5;
                Composer $this$Layout_u24lambda_u240$iv$iv2;
                Iterable $this$forEach$iv;
                int $i$f$forEach;
                boolean z;
                int disabledCount;
                String subtitleText;
                long j;
                Composer $composer3;
                Object it$iv;
                int $i$f$mapNotNull;
                Object next2;
                LLMModel model;
                Composer $composer4 = $composer.startRestartGroup(-1403182297);
                ComposerKt.sourceInformation($composer4, "C(GroupRow)P(2!1,3)948@44905L3963:ModelGroupsScreen.kt#jsbuih");
                int $dirty2 = $changed;
                if ((i & 1) != 0) {
                    $dirty2 |= 6;
                } else if (($changed & 6) == 0) {
                    $dirty2 |= $composer4.changedInstance(group) ? 4 : 2;
                }
                if ((i & 2) != 0) {
                    $dirty2 |= 48;
                } else if (($changed & 48) == 0) {
                    $dirty2 |= $composer4.changedInstance(config) ? 32 : 16;
                }
                if ((i & 4) != 0) {
                    $dirty2 |= 384;
                } else if (($changed & 384) == 0) {
                    $dirty2 |= $composer4.changedInstance(function0) ? 256 : 128;
                }
                int i2 = i & 8;
                if (i2 != 0) {
                    $dirty2 |= 3072;
                    modifier = dragHandleModifier;
                } else if (($changed & 3072) == 0) {
                    modifier = dragHandleModifier;
                    $dirty2 |= $composer4.changed(modifier) ? 2048 : 1024;
                } else {
                    modifier = dragHandleModifier;
                }
                int $dirty3 = $dirty2;
                if (($dirty3 & 1171) == 1170 && $composer4.getSkipping()) {
                    $composer4.skipToGroupEnd();
                    dragHandleModifier2 = modifier;
                    $dirty = $dirty3;
                    $composer2 = $composer4;
                } else {
                    Modifier dragHandleModifier3 = i2 != 0 ? null : modifier;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1403182297, $dirty3, -1, "com.openminis.app.ui.settings.GroupRow (ModelGroupsScreen.kt:921)");
                    }
                    Iterable $this$mapNotNull$iv = group.getMemberEntryIds();
                    int $i$f$mapNotNull2 = 0;
                    Collection destination$iv$iv = new ArrayList();
                    Iterator it = $this$mapNotNull$iv.iterator();
                    while (true) {
                        Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object element$iv$iv$iv = it.next();
                        String entryId = (String) element$iv$iv$iv;
                        Iterator<T> it2 = config.getModelEntries().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                $i$f$mapNotNull = $i$f$mapNotNull2;
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            ModelEntry it3 = (ModelEntry) next2;
                            $i$f$mapNotNull = $i$f$mapNotNull2;
                            if (Intrinsics.areEqual(it3.getId(), entryId)) {
                                break;
                            } else {
                                $i$f$mapNotNull2 = $i$f$mapNotNull;
                            }
                        }
                        ModelEntry modelEntry = (ModelEntry) next2;
                        String entryId2 = (modelEntry == null || (model = modelEntry.getModel()) == null) ? null : model.getDisplayName();
                        if (entryId2 != null) {
                            destination$iv$iv.add(entryId2);
                        }
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        $i$f$mapNotNull2 = $i$f$mapNotNull;
                    }
                    List memberNames = (List) destination$iv$iv;
                    String preview = memberNames.size() <= 3 ? CollectionsKt.joinToString$default(memberNames, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : CollectionsKt.joinToString$default(CollectionsKt.take(memberNames, 3), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " +" + (memberNames.size() - 3);
                    boolean isPrimary = Intrinsics.areEqual(config.getDefaultPrimaryGroupId(), group.getId());
                    boolean isSub = Intrinsics.areEqual(config.getDefaultSubGroupId(), group.getId());
                    switch (WhenMappings.$EnumSwitchMapping$0[group.getStrategy().ordinal()]) {
                        case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                            $composer4.startReplaceGroup(-1678623114);
                            ComposerKt.sourceInformation($composer4, "933@44052L52");
                            strStringResource = StringResources_androidKt.stringResource(R.string.model_group_detail_fallback, $composer4, 0);
                            $composer4.endReplaceGroup();
                            break;
                        case 2:
                            $composer4.startReplaceGroup(-1678620166);
                            ComposerKt.sourceInformation($composer4, "934@44144L56");
                            strStringResource = StringResources_androidKt.stringResource(R.string.model_group_detail_load_balance, $composer4, 0);
                            $composer4.endReplaceGroup();
                            break;
                        default:
                            $composer4.startReplaceGroup(-1678624872);
                            $composer4.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                    }
                    String strategyLabel = strStringResource;
                    Iterable $this$filter$iv = config.getInstances();
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        ProviderInstance it4 = (ProviderInstance) element$iv$iv;
                        if (it4.isEnabled()) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    Iterable $this$map$iv = (List) destination$iv$iv2;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ProviderInstance it5 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv3.add(it5.getId());
                        memberNames = memberNames;
                    }
                    Set enabledInstanceIds = CollectionsKt.toSet((List) destination$iv$iv3);
                    int totalMembers = group.getMemberEntryIds().size();
                    Iterable $this$count$iv = group.getMemberEntryIds();
                    if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                        $dirty = $dirty3;
                        count$iv = 0;
                    } else {
                        count$iv = 0;
                        for (Object element$iv : $this$count$iv) {
                            $dirty3 = $dirty3;
                            String entryId3 = (String) element$iv;
                            Set set = enabledInstanceIds;
                            Iterator<T> it6 = config.getModelEntries().iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next = it6.next();
                                    ModelEntry it7 = (ModelEntry) next;
                                    enabledInstanceIds = enabledInstanceIds;
                                    if (!Intrinsics.areEqual(it7.getId(), entryId3)) {
                                        enabledInstanceIds = enabledInstanceIds;
                                    }
                                } else {
                                    enabledInstanceIds = enabledInstanceIds;
                                    next = null;
                                }
                            }
                            ModelEntry modelEntry2 = (ModelEntry) next;
                            if (CollectionsKt.contains(set, modelEntry2 != null ? modelEntry2.getProviderInstanceId() : null)) {
                                count$iv++;
                                if (count$iv < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        $dirty = $dirty3;
                    }
                    int enabledMembers = count$iv;
                    boolean allDisabled = totalMembers > 0 && enabledMembers == 0;
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), SectionDesign.INSTANCE.getRowHorizontalPadding-D9Ej5fM(), SectionDesign.INSTANCE.getRowVerticalPadding-D9Ej5fM());
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                    Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv6;
                        $composer4.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv6;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
                    String preview2 = preview;
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv = measurePolicy$iv2;
                        localMap$iv$iv = localMap$iv$iv2;
                    } else {
                        measurePolicy$iv = measurePolicy$iv2;
                        localMap$iv$iv = localMap$iv$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i4 = ((384 >> 6) & 112) | 6;
                        RowScope $this$GroupRow_u24lambda_u2465 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, 267089983, "C975@46040L2638,1032@48823L11,1029@48687L175:ModelGroupsScreen.kt#jsbuih");
                        $composer4.startReplaceGroup(-1931049675);
                        ComposerKt.sourceInformation($composer4, "963@45532L2,962@45494L475,973@45982L39");
                        if (dragHandleModifier3 != null) {
                            $composer4.startReplaceGroup(-1931041213);
                            ComposerKt.sourceInformation($composer4, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                            it$iv = $composer4.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda15
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer4.endReplaceGroup();
                            IconButtonKt.IconButton((Function0) it$iv, SizeKt.size-3ABfNKs(dragHandleModifier3, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m300getLambda27$app_githubDebug(), $composer4, 196614, 28);
                            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer4, 6);
                        }
                        $composer4.endReplaceGroup();
                        Modifier modifier$iv2 = RowScope.weight$default($this$GroupRow_u24lambda_u2465, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        dragHandleModifier2 = dragHandleModifier3;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, $i$f$Column);
                        int $changed$iv$iv2 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                        $composer2 = $composer4;
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                        factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv3 = factory$iv$iv$iv2;
                            $composer4.createNode(factory$iv$iv$iv3);
                        } else {
                            factory$iv$iv$iv3 = factory$iv$iv$iv2;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1020968692, "C976@46093L1295,1016@48196L10,1014@48115L262:ModelGroupsScreen.kt#jsbuih");
                        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                        ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv3 = Modifier.Companion;
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv3 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer4.createNode(factory$iv$iv$iv5);
                        } else {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        int i8 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1052607860, "C982@46349L10,984@46465L11,980@46262L243:ModelGroupsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(group.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyLarge(), $composer4, 196608, 0, 65498);
                        $composer4.startReplaceGroup(-726673230);
                        ComposerKt.sourceInformation($composer4, "*991@46913L25");
                        $this$forEach$iv = groupTopModalities(group, config);
                        $i$f$forEach = 0;
                        for (Object element$iv2 : $this$forEach$iv) {
                            Iterable $this$forEach$iv2 = $this$forEach$iv;
                            GroupModalityMarker marker = (GroupModalityMarker) element$iv2;
                            GroupModalityIcon(marker, $composer4, 0);
                            $this$forEach$iv = $this$forEach$iv2;
                            $i$f$forEach = $i$f$forEach;
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(-726670042);
                        ComposerKt.sourceInformation($composer4, "993@47024L11,993@46988L56");
                        if (isPrimary) {
                            m579BadgeLabelRPmYEkk("Primary", MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer4, 6);
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(-726667233);
                        ComposerKt.sourceInformation($composer4, "994@47104L11,994@47072L53");
                        if (isSub) {
                            m579BadgeLabelRPmYEkk("Sub", MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getTertiary-0d7_KjU(), $composer4, 6);
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(-726664473);
                        ComposerKt.sourceInformation($composer4, "997@47217L59,998@47316L11,996@47181L175");
                        if (allDisabled) {
                            z = false;
                            m579BadgeLabelRPmYEkk(StringResources_androidKt.stringResource(R.string.model_group_no_usable_models_badge, $composer4, 0), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError-0d7_KjU(), $composer4, 0);
                        } else {
                            z = false;
                        }
                        $composer4.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        disabledCount = totalMembers - enabledMembers;
                        if (disabledCount > 0) {
                            subtitleText = strategyLabel + " · " + totalMembers + " models (" + disabledCount + " disabled)";
                        } else {
                            subtitleText = strategyLabel + " · " + totalMembers + " models";
                        }
                        TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall();
                        if (allDisabled) {
                            $composer4.startReplaceGroup(1279928037);
                            ComposerKt.sourceInformation($composer4, "1017@48273L11");
                            long j2 = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError-0d7_KjU();
                            $composer4.endReplaceGroup();
                            j = j2;
                        } else {
                            $composer4.startReplaceGroup(1279930000);
                            ComposerKt.sourceInformation($composer4, "1018@48334L11");
                            long j3 = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                            $composer4.endReplaceGroup();
                            j = j3;
                        }
                        TextKt.Text--4IGK_g(subtitleText, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodySmall, $composer4, 0, 0, 65530);
                        $composer4.startReplaceGroup(1279931670);
                        ComposerKt.sourceInformation($composer4, "1023@48518L10,1024@48582L11,1021@48434L220");
                        if (preview2.length() > 0) {
                            z = true;
                        }
                        if (z) {
                            $composer3 = $composer4;
                            TextKt.Text--4IGK_g(preview2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOutline-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 3072, 57338);
                        } else {
                            $composer3 = $composer4;
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        r15.endNode();
                        ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                        ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                        IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer4, 48, 4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i9 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i10 = ((384 >> 6) & 112) | 6;
                    RowScope $this$GroupRow_u24lambda_u2466 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, 267089983, "C975@46040L2638,1032@48823L11,1029@48687L175:ModelGroupsScreen.kt#jsbuih");
                    $composer4.startReplaceGroup(-1931049675);
                    ComposerKt.sourceInformation($composer4, "963@45532L2,962@45494L475,973@45982L39");
                    if (dragHandleModifier3 != null) {
                        $composer4.startReplaceGroup(-1931041213);
                        ComposerKt.sourceInformation($composer4, "CC(remember):ModelGroupsScreen.kt#9igjgp");
                        it$iv = $composer4.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda15
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $composer4.updateRememberedValue(value$iv2);
                            it$iv = value$iv2;
                        }
                        $composer4.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) it$iv, SizeKt.size-3ABfNKs(dragHandleModifier3, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ModelGroupsScreenKt.INSTANCE.m300getLambda27$app_githubDebug(), $composer4, 196614, 28);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer4, 6);
                    }
                    $composer4.endReplaceGroup();
                    Modifier modifier$iv4 = RowScope.weight$default($this$GroupRow_u24lambda_u2466, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    dragHandleModifier2 = dragHandleModifier3;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    int $i$f$Column2 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, $i$f$Column2);
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
                    $composer2 = $composer4;
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv3 = factory$iv$iv$iv2;
                        $composer4.createNode(factory$iv$iv$iv3);
                    } else {
                        factory$iv$iv$iv3 = factory$iv$iv$iv2;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i12 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1020968692, "C976@46093L1295,1016@48196L10,1014@48115L262:ModelGroupsScreen.kt#jsbuih");
                    Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv5 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontal2, centerVertically2, $composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv5 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv5);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer4.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv5);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    int i14 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1052607860, "C982@46349L10,984@46465L11,980@46262L243:ModelGroupsScreen.kt#jsbuih");
                    TextKt.Text--4IGK_g(group.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyLarge(), $composer4, 196608, 0, 65498);
                    $composer4.startReplaceGroup(-726673230);
                    ComposerKt.sourceInformation($composer4, "*991@46913L25");
                    $this$forEach$iv = groupTopModalities(group, config);
                    $i$f$forEach = 0;
                    while (r23.hasNext()) {
                        Iterable $this$forEach$iv3 = $this$forEach$iv;
                        GroupModalityMarker marker2 = (GroupModalityMarker) element$iv2;
                        GroupModalityIcon(marker2, $composer4, 0);
                        $this$forEach$iv = $this$forEach$iv3;
                        $i$f$forEach = $i$f$forEach;
                    }
                    $composer4.endReplaceGroup();
                    $composer4.startReplaceGroup(-726670042);
                    ComposerKt.sourceInformation($composer4, "993@47024L11,993@46988L56");
                    if (isPrimary) {
                        m579BadgeLabelRPmYEkk("Primary", MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer4, 6);
                    }
                    $composer4.endReplaceGroup();
                    $composer4.startReplaceGroup(-726667233);
                    ComposerKt.sourceInformation($composer4, "994@47104L11,994@47072L53");
                    if (isSub) {
                        m579BadgeLabelRPmYEkk("Sub", MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getTertiary-0d7_KjU(), $composer4, 6);
                    }
                    $composer4.endReplaceGroup();
                    $composer4.startReplaceGroup(-726664473);
                    ComposerKt.sourceInformation($composer4, "997@47217L59,998@47316L11,996@47181L175");
                    if (allDisabled) {
                        z = false;
                        m579BadgeLabelRPmYEkk(StringResources_androidKt.stringResource(R.string.model_group_no_usable_models_badge, $composer4, 0), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError-0d7_KjU(), $composer4, 0);
                    } else {
                        z = false;
                    }
                    $composer4.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    disabledCount = totalMembers - enabledMembers;
                    if (disabledCount > 0) {
                        subtitleText = strategyLabel + " · " + totalMembers + " models (" + disabledCount + " disabled)";
                    } else {
                        subtitleText = strategyLabel + " · " + totalMembers + " models";
                    }
                    TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall();
                    if (allDisabled) {
                        $composer4.startReplaceGroup(1279928037);
                        ComposerKt.sourceInformation($composer4, "1017@48273L11");
                        long j4 = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError-0d7_KjU();
                        $composer4.endReplaceGroup();
                        j = j4;
                    } else {
                        $composer4.startReplaceGroup(1279930000);
                        ComposerKt.sourceInformation($composer4, "1018@48334L11");
                        long j5 = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                        $composer4.endReplaceGroup();
                        j = j5;
                    }
                    TextKt.Text--4IGK_g(subtitleText, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodySmall2, $composer4, 0, 0, 65530);
                    $composer4.startReplaceGroup(1279931670);
                    ComposerKt.sourceInformation($composer4, "1023@48518L10,1024@48582L11,1021@48434L220");
                    if (preview2.length() > 0) {
                        z = true;
                    }
                    if (z) {
                        $composer3 = $composer4;
                        TextKt.Text--4IGK_g(preview2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOutline-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 3072, 57338);
                    } else {
                        $composer3 = $composer4;
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    r15.endNode();
                    ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                    ComposerKt.sourceInformationMarkerEnd((Composer) r15);
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer4, 48, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier2 = dragHandleModifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.ModelGroupsScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelGroupsScreenKt.GroupRow$lambda$66(group, config, function0, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
        }
