package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.PopupProperties;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.omegabot.core.OmegaEngine;
import com.omegabot.core.Plan;
import com.omegabot.core.PlanState;
import com.omegabot.core.PlanStep;
import com.omegabot.core.StepStatus;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaOpenBotKt$OmegaAgentHome$2$3 implements Function3<BoxScope, Composer, Integer, Unit> {
    final /* synthetic */ List<ChatSessionEntity> $auto;
    final /* synthetic */ List<ChatSessionEntity> $chats;
    final /* synthetic */ MutableState<Boolean> $chatsOpen$delegate;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ State<OmegaEngine.Snapshot> $engine$delegate;
    final /* synthetic */ SimpleDateFormat $hm;
    final /* synthetic */ boolean $loading;
    final /* synthetic */ SimpleDateFormat $md;
    final /* synthetic */ NavController $nav;
    final /* synthetic */ String $omegaName;
    final /* synthetic */ Function0<Unit> $onOpenDrawer;
    final /* synthetic */ Function1<Integer, Unit> $onTab;
    final /* synthetic */ MutableState<Set<String>> $pendingDelete$delegate;
    final /* synthetic */ List<PinnedAgent> $pinned;
    final /* synthetic */ String $q;
    final /* synthetic */ ChatRepository $repoH;
    final /* synthetic */ MutableState<String> $rowMenu$delegate;
    final /* synthetic */ OmegaSkin $s;
    final /* synthetic */ List<Plan> $tasks;
    final /* synthetic */ MutableState<Boolean> $tasksOpen$delegate;
    final /* synthetic */ State<Set<String>> $unread$delegate;

    /* JADX INFO: compiled from: OmegaOpenBot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanState.values().length];
            try {
                iArr[PlanState.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PlanState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PlanState.DONE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    OmegaOpenBotKt$OmegaAgentHome$2$3(List<PinnedAgent> list, OmegaSkin omegaSkin, State<OmegaEngine.Snapshot> state, NavController navController, List<ChatSessionEntity> list2, State<? extends Set<String>> state2, MutableState<Boolean> mutableState, Function0<Unit> function0, boolean z, String str, String str2, ChatRepository chatRepository, Context context, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2, List<Plan> list3, MutableState<Boolean> mutableState2, Function1<? super Integer, Unit> function1, List<ChatSessionEntity> list4, MutableState<Set<String>> mutableState3, MutableState<String> mutableState4) {
        this.$pinned = list;
        this.$s = omegaSkin;
        this.$engine$delegate = state;
        this.$nav = navController;
        this.$chats = list2;
        this.$unread$delegate = state2;
        this.$chatsOpen$delegate = mutableState;
        this.$onOpenDrawer = function0;
        this.$loading = z;
        this.$q = str;
        this.$omegaName = str2;
        this.$repoH = chatRepository;
        this.$ctx = context;
        this.$hm = simpleDateFormat;
        this.$md = simpleDateFormat2;
        this.$tasks = list3;
        this.$tasksOpen$delegate = mutableState2;
        this.$onTab = function1;
        this.$auto = list4;
        this.$pendingDelete$delegate = mutableState3;
        this.$rowMenu$delegate = mutableState4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((BoxScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(BoxScope $this$PullToRefreshBox, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$PullToRefreshBox, "$this$PullToRefreshBox");
        ComposerKt.sourceInformation($composer, "C480@26769L8102,480@26686L8185:OmegaOpenBot.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-723038478, $changed, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous> (OmegaOpenBot.kt:480)");
        }
        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
        PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(12), 7, (Object) null);
        $composer.startReplaceGroup(-1665000954);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$pinned) | $composer.changed(this.$s) | $composer.changed(this.$engine$delegate) | $composer.changedInstance(this.$nav) | $composer.changedInstance(this.$chats) | $composer.changed(this.$unread$delegate) | $composer.changed(this.$chatsOpen$delegate) | $composer.changed(this.$onOpenDrawer) | $composer.changed(this.$loading) | $composer.changed(this.$q) | $composer.changed(this.$omegaName) | $composer.changedInstance(this.$repoH) | $composer.changedInstance(this.$ctx) | $composer.changedInstance(this.$hm) | $composer.changedInstance(this.$md) | $composer.changedInstance(this.$tasks) | $composer.changed(this.$tasksOpen$delegate) | $composer.changed(this.$onTab) | $composer.changedInstance(this.$auto);
        final boolean z = this.$loading;
        final List<ChatSessionEntity> list = this.$chats;
        final List<Plan> list2 = this.$tasks;
        final List<ChatSessionEntity> list3 = this.$auto;
        final List<PinnedAgent> list4 = this.$pinned;
        final OmegaSkin omegaSkin = this.$s;
        final State<OmegaEngine.Snapshot> state = this.$engine$delegate;
        final NavController navController = this.$nav;
        final MutableState<Boolean> mutableState = this.$chatsOpen$delegate;
        final Function0<Unit> function0 = this.$onOpenDrawer;
        final State<Set<String>> state2 = this.$unread$delegate;
        final String str = this.$q;
        final String str2 = this.$omegaName;
        final ChatRepository chatRepository = this.$repoH;
        final Context context = this.$ctx;
        final MutableState<Set<String>> mutableState2 = this.$pendingDelete$delegate;
        final SimpleDateFormat simpleDateFormat = this.$hm;
        final SimpleDateFormat simpleDateFormat2 = this.$md;
        final MutableState<String> mutableState3 = this.$rowMenu$delegate;
        final MutableState<Boolean> mutableState4 = this.$tasksOpen$delegate;
        final Function1<Integer, Unit> function1 = this.$onTab;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return OmegaOpenBotKt$OmegaAgentHome$2$3.invoke$lambda$16$lambda$15(z, list, list2, list3, list4, omegaSkin, state, navController, mutableState, function0, state2, str, str2, chatRepository, context, mutableState2, simpleDateFormat, simpleDateFormat2, mutableState3, mutableState4, function1, (LazyListScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        LazyDslKt.LazyColumn(modifierFillMaxSize$default, (LazyListState) null, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 390, 506);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$16$lambda$15(boolean $loading, final List $chats, final List $tasks, final List $auto, final List $pinned, final OmegaSkin $s, State $engine$delegate, final NavController $nav, MutableState $chatsOpen$delegate, final Function0 $onOpenDrawer, final State $unread$delegate, final String $q, final String $omegaName, final ChatRepository $repoH, final Context $ctx, final MutableState $pendingDelete$delegate, final SimpleDateFormat $hm, final SimpleDateFormat $md, final MutableState $rowMenu$delegate, MutableState $tasksOpen$delegate, Function1 $onTab, LazyListScope $this$LazyColumn) {
        boolean z;
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "pinned", (Object) null, ComposableLambdaKt.composableLambdaInstance(250379453, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Function0 factory$iv$iv$iv;
                Function0 factory$iv$iv$iv2;
                Function0 factory$iv$iv$iv3;
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C482@26822L1195:OmegaOpenBot.kt#ekthvz");
                if (($changed & 17) == 16 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(250379453, $changed, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:482)");
                }
                Modifier modifier$iv = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(6), Dp.constructor-impl(6), Dp.constructor-impl(6), Dp.constructor-impl(6));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
                Iterable iterable = $pinned;
                OmegaSkin omegaSkin = $s;
                int $changed$iv = 48;
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv = (48 << 3) & 112;
                String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier modifier$iv$iv = modifier$iv;
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int $changed2 = ((48 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -687945617, "C:OmegaOpenBot.kt#ekthvz");
                $composer.startReplaceGroup(-1961854227);
                ComposerKt.sourceInformation($composer, "*484@27040L937");
                Iterable $this$forEachIndexed$iv = iterable;
                int $i$f$forEachIndexed = 0;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PinnedAgent a = (PinnedAgent) item$iv;
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                    int $changed3 = $changed2;
                    Modifier modifier$iv$iv2 = modifier$iv$iv;
                    Modifier materialized$iv$iv2 = materialized$iv$iv;
                    Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(OmegaMotionKt.pressable$default(ClipKt.clip(OmegaMotionKt.staggerIn(RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.Companion, 1.0f, false, 2, (Object) null), index$iv, "pin" + a.getName()), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20))), false, false, a.getOnClick(), 3, null), 0.0f, Dp.constructor-impl(6), 1, (Object) null);
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv2 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    Arrangement.Horizontal horizontalArrangement$iv2 = horizontalArrangement$iv;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i2 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i3 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 397528657, "C488@27351L75,489@27455L29,490@27513L174,491@27716L29,492@27774L177:OmegaOpenBot.kt#ekthvz");
                    Modifier modifier$iv3 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(70));
                    Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    String str3 = str;
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    int $changed$iv2 = $changed$iv;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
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
                    String str4 = str2;
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i4 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i5 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1382082402, "C488@27418L6:OmegaOpenBot.kt#ekthvz");
                    a.getFace().invoke($composer, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                    TextKt.Text--4IGK_g(a.getName(), (Modifier) null, omegaSkin.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), 0L, TextUnitKt.getSp(15), FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(19), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (Object) null), $composer, 0, 3120, 55290);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer, 6);
                    TextKt.Text--4IGK_g(a.getSub(), (Modifier) null, omegaSkin.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, TextUnitKt.getSp(12.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (Object) null), $composer, 0, 3120, 54778);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    materialized$iv$iv = materialized$iv$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    $changed2 = $changed3;
                    modifier$iv$iv = modifier$iv$iv2;
                    index$iv = index$iv2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    horizontalArrangement$iv = horizontalArrangement$iv2;
                    str = str3;
                    $changed$iv = $changed$iv2;
                    str2 = str4;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 2, (Object) null);
        if (!OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$27($engine$delegate).getModelOk()) {
            LazyListScope.item$default($this$LazyColumn, "model-notice", (Object) null, ComposableLambdaKt.composableLambdaInstance(503333826, true, new OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$2($nav)), 2, (Object) null);
        }
        LazyListScope.item$default($this$LazyColumn, "h-chats", (Object) null, ComposableLambdaKt.composableLambdaInstance(-395707034, true, new OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$3($chats, $chatsOpen$delegate, $onOpenDrawer, $unread$delegate)), 2, (Object) null);
        if (!OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$46($chatsOpen$delegate)) {
            z = true;
        } else {
            if ($loading) {
                LazyListScope.items$default($this$LazyColumn, 4, new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return OmegaOpenBotKt$OmegaAgentHome$2$3.invoke$lambda$16$lambda$15$lambda$0(((Integer) obj).intValue());
                    }
                }, (Function1) null, ComposableSingletons$OmegaOpenBotKt.INSTANCE.m29getLambda5$app_githubDebug(), 4, (Object) null);
            }
            if (!$loading && $chats.isEmpty()) {
                LazyListScope.item$default($this$LazyColumn, "chats-empty", (Object) null, ComposableLambdaKt.composableLambdaInstance(35224729, true, new OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$5($q, $omegaName, $s)), 2, (Object) null);
            }
            final Function2 key$iv = new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt$OmegaAgentHome$2$3.invoke$lambda$16$lambda$15$lambda$1(((Integer) obj).intValue(), (ChatSessionEntity) obj2);
                }
            };
            z = true;
            $this$LazyColumn.items($chats.size(), new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$invoke$lambda$16$lambda$15$$inlined$itemsIndexed$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke(Integer.valueOf(index), $chats.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$invoke$lambda$16$lambda$15$$inlined$itemsIndexed$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    $chats.get(index);
                    return null;
                }
            }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$invoke$lambda$16$lambda$15$$inlined$itemsIndexed$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                    invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:101:0x02db  */
                /* JADX WARN: Code duplicated, block: B:102:0x02de  */
                /* JADX WARN: Code duplicated, block: B:104:0x02e2  */
                /* JADX WARN: Code duplicated, block: B:105:0x02e5  */
                /* JADX WARN: Code duplicated, block: B:132:0x0470  */
                /* JADX WARN: Code duplicated, block: B:136:0x0491  */
                /* JADX WARN: Code duplicated, block: B:137:0x0498  */
                /* JADX WARN: Code duplicated, block: B:140:0x0503  */
                /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:96:0x02cc  */
                /* JADX WARN: Code duplicated, block: B:98:0x02d6  */
                /* JADX WARN: Code duplicated, block: B:99:0x02d8  */
                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    Modifier modifierStaggerIn;
                    Function0 factory$iv$iv$iv;
                    MeasurePolicy measurePolicy$iv;
                    boolean z2;
                    String str;
                    boolean invalid$iv;
                    Object it$iv;
                    boolean invalid$iv2;
                    Object it$iv2;
                    boolean invalid$iv3;
                    Object it$iv3;
                    Object it$iv4;
                    long jM395getSurface20d7_KjU;
                    boolean z3;
                    ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                    }
                    int $changed2 = ($dirty & 14) | ($dirty & 112);
                    final ChatSessionEntity se = (ChatSessionEntity) $chats.get(it);
                    $composer.startReplaceGroup(174991);
                    ComposerKt.sourceInformation($composer, "C*519@29605L310,523@29950L288,527@30272L390,533@30683L2073:OmegaOpenBot.kt#ekthvz");
                    final boolean pinnedRow = se.getPinnedAt() != null;
                    $composer.startReplaceGroup(-831278957);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    boolean invalid$iv4 = $composer.changedInstance($repoH) | (((($changed2 & 896) ^ 384) > 256 && $composer.changed(se)) || ($changed2 & 384) == 256) | $composer.changed(pinnedRow);
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                        final ChatRepository chatRepository = $repoH;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$togglePin$1$1

                            /* JADX INFO: renamed from: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$togglePin$1$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: OmegaOpenBot.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                            @DebugMetadata(c = "com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$togglePin$1$1$1", f = "OmegaOpenBot.kt", i = {}, l = {521}, m = "invokeSuspend", n = {}, s = {})
                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ boolean $pinnedRow;
                                final /* synthetic */ ChatRepository $repoH;
                                final /* synthetic */ ChatSessionEntity $se;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(ChatRepository chatRepository, ChatSessionEntity chatSessionEntity, boolean z, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$repoH = chatRepository;
                                    this.$se = chatSessionEntity;
                                    this.$pinnedRow = z;
                                }

                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$repoH, this.$se, this.$pinnedRow, continuation);
                                }

                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                public final Object invokeSuspend(Object $result) {
                                    ChatDao dao$app_githubDebug;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0:
                                            ResultKt.throwOnFailure($result);
                                            ChatRepository chatRepository = this.$repoH;
                                            if (chatRepository != null && (dao$app_githubDebug = chatRepository.getDao$app_githubDebug()) != null) {
                                                String id = this.$se.getId();
                                                Long lBoxLong = this.$pinnedRow ? null : Boxing.boxLong(System.currentTimeMillis());
                                                this.label = 1;
                                                if (ChatDao.DefaultImpls.updatePinnedAt$default(dao$app_githubDebug, id, lBoxLong, 0L, (Continuation) this, 4, (Object) null) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                            break;
                                        case 1:
                                            ResultKt.throwOnFailure($result);
                                            break;
                                        default:
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m256invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m256invoke() {
                                BuildersKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(chatRepository, se, pinnedRow, null), 2, (Object) null);
                                OmegaToast.INSTANCE.show(pinnedRow ? "已取消置顶" : "已置顶", OmegaToastData.Tone.OK);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv5 = value$iv;
                    }
                    final Function0 togglePin = (Function0) it$iv5;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-831267939);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    boolean invalid$iv5 = $composer.changedInstance($ctx) | (((($changed2 & 896) ^ 384) > 256 && $composer.changed(se)) || ($changed2 & 384) == 256);
                    Object it$iv6 = $composer.rememberedValue();
                    if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                        final Context context = $ctx;
                        Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$archive$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m251invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m251invoke() {
                                OmegaSessionMeta.INSTANCE.setArchived(context, CollectionsKt.listOf(se.getId()), true);
                                OmegaToast omegaToast = OmegaToast.INSTANCE;
                                final Context context2 = context;
                                final ChatSessionEntity chatSessionEntity = se;
                                omegaToast.show(new OmegaToastData("已归档", "撤销", new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$archive$1$1.1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m252invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m252invoke() {
                                        OmegaSessionMeta.INSTANCE.setArchived(context2, CollectionsKt.listOf(chatSessionEntity.getId()), false);
                                    }
                                }, null, OmegaToastData.Tone.OK, 0L, 40, null));
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv6 = value$iv2;
                    }
                    final Function0 archive = (Function0) it$iv6;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-831257533);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    boolean invalid$iv6 = (((($changed2 & 896) ^ 384) > 256 && $composer.changed(se)) || ($changed2 & 384) == 256) | $composer.changedInstance($repoH);
                    Object it$iv7 = $composer.rememberedValue();
                    if (invalid$iv6 || it$iv7 == Composer.Companion.getEmpty()) {
                        final MutableState mutableState = $pendingDelete$delegate;
                        final ChatRepository chatRepository2 = $repoH;
                        Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$delete$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m253invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m253invoke() {
                                mutableState.setValue(SetsKt.plus(OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$31(mutableState), se.getId()));
                                OmegaToast omegaToast = OmegaToast.INSTANCE;
                                String str2 = "已删除「" + OmegaDrawerKt.displayTitle(se) + "」";
                                final ChatSessionEntity chatSessionEntity = se;
                                final MutableState<Set<String>> mutableState2 = mutableState;
                                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$delete$1$1.1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m254invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m254invoke() {
                                        mutableState2.setValue(SetsKt.minus(OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$31(mutableState2), chatSessionEntity.getId()));
                                    }
                                };
                                final ChatRepository chatRepository3 = chatRepository2;
                                final ChatSessionEntity chatSessionEntity2 = se;
                                omegaToast.undo(str2, function0, new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$delete$1$1.2

                                    /* JADX INFO: renamed from: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$delete$1$1$2$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: OmegaOpenBot.kt */
                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                                    @DebugMetadata(c = "com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$delete$1$1$2$1", f = "OmegaOpenBot.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                        final /* synthetic */ ChatRepository $repoH;
                                        final /* synthetic */ ChatSessionEntity $se;
                                        private /* synthetic */ Object L$0;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(ChatRepository chatRepository, ChatSessionEntity chatSessionEntity, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$repoH = chatRepository;
                                            this.$se = chatSessionEntity;
                                        }

                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$repoH, this.$se, continuation);
                                            anonymousClass1.L$0 = obj;
                                            return anonymousClass1;
                                        }

                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        public final Object invokeSuspend(Object $result) {
                                            Unit unit;
                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                            try {
                                                switch (this.label) {
                                                    case 0:
                                                        ResultKt.throwOnFailure($result);
                                                        ChatRepository chatRepository = this.$repoH;
                                                        ChatSessionEntity chatSessionEntity = this.$se;
                                                        Result.Companion companion = Result.Companion;
                                                        if (chatRepository != null) {
                                                            String id = chatSessionEntity.getId();
                                                            this.label = 1;
                                                            if (chatRepository.deleteSession(id, this) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            unit = Unit.INSTANCE;
                                                        } else {
                                                            unit = null;
                                                        }
                                                        Result.constructor-impl(unit);
                                                        return Unit.INSTANCE;
                                                    case 1:
                                                        ResultKt.throwOnFailure($result);
                                                        unit = Unit.INSTANCE;
                                                        Result.constructor-impl(unit);
                                                        return Unit.INSTANCE;
                                                    default:
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                            } catch (Throwable th) {
                                                Result.Companion companion2 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                        }
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m255invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m255invoke() {
                                        BuildersKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(chatRepository3, chatSessionEntity2, null), 2, (Object) null);
                                    }
                                });
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv7 = value$iv3;
                    }
                    final Function0 delete = (Function0) it$iv7;
                    $composer.endReplaceGroup();
                    Modifier modifierAnimateItem$default = LazyItemScope.animateItem$default($this$items, Modifier.Companion, (FiniteAnimationSpec) null, (FiniteAnimationSpec) null, (FiniteAnimationSpec) null, 7, (Object) null);
                    if (it < 8) {
                        modifierStaggerIn = OmegaMotionKt.staggerIn(Modifier.Companion, it, "row" + se.getId());
                    } else {
                        modifierStaggerIn = Modifier.Companion;
                    }
                    Modifier modifier$iv = modifierAnimateItem$default.then(modifierStaggerIn);
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        measurePolicy$iv = measurePolicy$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -684122046, "C536@31012L15,538@31165L13,539@31272L12,541@31343L663,534@30809L1197,553@32092L18,553@32170L564,553@32031L703:OmegaOpenBot.kt#ekthvz");
                        if (it != 0) {
                            z2 = false;
                        } else {
                            if ($q.length() == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        if (pinnedRow) {
                            str = "取消置顶";
                        } else {
                            str = "置顶";
                        }
                        String str2 = str;
                        OmegaGlyphDef pin = OmegaIcons.INSTANCE.getPin();
                        long jColor = ColorKt.Color(4280187890L);
                        $composer.startReplaceGroup(-1961726517);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                        invalid$iv = $composer.changed(togglePin);
                        it$iv = $composer.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv4 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$1$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m241invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m241invoke() {
                                    togglePin.invoke();
                                }
                            };
                            $composer.updateRememberedValue(value$iv4);
                            it$iv = value$iv4;
                        }
                        $composer.endReplaceGroup();
                        List listListOf = CollectionsKt.listOf(new OmegaSwipeAction(str2, pin, jColor, (Function0) it$iv, null));
                        OmegaSwipeAction[] omegaSwipeActionArr = new OmegaSwipeAction[2];
                        OmegaGlyphDef folder = OmegaIcons.INSTANCE.getFolder();
                        long jColor2 = ColorKt.Color(4287270808L);
                        $composer.startReplaceGroup(-1961721623);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                        invalid$iv2 = $composer.changed(archive);
                        it$iv2 = $composer.rememberedValue();
                        if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv5 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$2$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m242invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m242invoke() {
                                    archive.invoke();
                                }
                            };
                            $composer.updateRememberedValue(value$iv5);
                            it$iv2 = value$iv5;
                        }
                        $composer.endReplaceGroup();
                        omegaSwipeActionArr[0] = new OmegaSwipeAction("归档", folder, jColor2, (Function0) it$iv2, null);
                        OmegaGlyphDef trash = OmegaIcons.INSTANCE.getTrash();
                        long jColor3 = ColorKt.Color(4293216333L);
                        $composer.startReplaceGroup(-1961718200);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                        invalid$iv3 = $composer.changed(delete);
                        it$iv3 = $composer.rememberedValue();
                        if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv6 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$3$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m243invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m243invoke() {
                                    delete.invoke();
                                }
                            };
                            $composer.updateRememberedValue(value$iv6);
                            it$iv3 = value$iv6;
                        }
                        $composer.endReplaceGroup();
                        omegaSwipeActionArr[1] = new OmegaSwipeAction("删除", trash, jColor3, (Function0) it$iv3, null);
                        List listListOf2 = CollectionsKt.listOf(omegaSwipeActionArr);
                        final SimpleDateFormat simpleDateFormat = $hm;
                        final SimpleDateFormat simpleDateFormat2 = $md;
                        final String str3 = $omegaName;
                        final State state = $unread$delegate;
                        final MutableState mutableState2 = $rowMenu$delegate;
                        OmegaInteractionsKt.OmegaSwipeRow(listListOf, listListOf2, null, z2, ComposableLambdaKt.rememberComposableLambda(602589456, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$4
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed3) {
                                String strReplace$default;
                                ComposerKt.sourceInformation($composer2, "C543@31417L59,549@31861L29,550@31934L19,542@31369L611:OmegaOpenBot.kt#ekthvz");
                                if (($changed3 & 3) != 2 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(602589456, $changed3, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:542)");
                                    }
                                    final ChatSessionEntity chatSessionEntity = se;
                                    final State<Set<String>> state2 = state;
                                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-740350068, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$4.1
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            invoke((Composer) p1, ((Number) p2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer3, int $changed4) {
                                            ComposerKt.sourceInformation($composer3, "C543@31419L55:OmegaOpenBot.kt#ekthvz");
                                            if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                                $composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-740350068, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:543)");
                                            }
                                            OmegaOpenBotKt.m234OmegaThreadFaceuFdPcIQ(chatSessionEntity.getId(), Dp.constructor-impl(52), OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$38(state2).contains(chatSessionEntity.getId()), $composer3, 48, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer2, 54);
                                    String strDisplayTitle = OmegaDrawerKt.displayTitle(se);
                                    String strShortTime = OmegaOpenBotKt.shortTime(se.getUpdatedAt(), simpleDateFormat, simpleDateFormat2);
                                    String str4 = se.getPinnedAt() != null ? "已置顶 · " + str3 : str3;
                                    String lastMessage = se.getLastMessage();
                                    String strTake = (lastMessage == null || (strReplace$default = StringsKt.replace$default(lastMessage, '\n', ' ', false, 4, (Object) null)) == null) ? null : StringsKt.take(strReplace$default, 120);
                                    $composer2.startReplaceGroup(-938729480);
                                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                                    boolean invalid$iv7 = $composer2.changed(se);
                                    final ChatSessionEntity chatSessionEntity2 = se;
                                    Object it$iv8 = $composer2.rememberedValue();
                                    if (invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                                        Object value$iv7 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$4$2$1
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m244invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m244invoke() {
                                                OmegaHomeChat.INSTANCE.open(chatSessionEntity2.getId());
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv7);
                                        it$iv8 = value$iv7;
                                    }
                                    Function0 function0 = (Function0) it$iv8;
                                    $composer2.endReplaceGroup();
                                    $composer2.startReplaceGroup(-938727154);
                                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                                    boolean invalid$iv8 = $composer2.changed(se);
                                    final ChatSessionEntity chatSessionEntity3 = se;
                                    final MutableState<String> mutableState3 = mutableState2;
                                    Object it$iv9 = $composer2.rememberedValue();
                                    if (invalid$iv8 || it$iv9 == Composer.Companion.getEmpty()) {
                                        Object value$iv8 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$4$3$1
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m245invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m245invoke() {
                                                mutableState3.setValue(chatSessionEntity3.getId());
                                            }
                                        };
                                        $composer2.updateRememberedValue(value$iv8);
                                        it$iv9 = value$iv8;
                                    }
                                    $composer2.endReplaceGroup();
                                    OmegaOpenBotKt.ListRowOB(function2RememberComposableLambda, strDisplayTitle, strShortTime, str4, strTake, false, function0, null, (Function0) it$iv9, $composer2, 196614, 128);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54), $composer, 24576, 4);
                        boolean zAreEqual = Intrinsics.areEqual(OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$75($rowMenu$delegate), se.getId());
                        $composer.startReplaceGroup(-1961691954);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                        it$iv4 = $composer.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            final MutableState mutableState3 = $rowMenu$delegate;
                            Object value$iv7 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$5$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m246invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m246invoke() {
                                    mutableState3.setValue(null);
                                }
                            };
                            $composer.updateRememberedValue(value$iv7);
                            it$iv4 = value$iv7;
                        }
                        Function0 function0 = (Function0) it$iv4;
                        $composer.endReplaceGroup();
                        if ($s.getDark()) {
                            jM395getSurface20d7_KjU = $s.m395getSurface20d7_KjU();
                        } else {
                            jM395getSurface20d7_KjU = Color.Companion.getWhite-0d7_KjU();
                        }
                        final Function0 function1 = $onOpenDrawer;
                        final OmegaSkin omegaSkin = $s;
                        final MutableState mutableState4 = $rowMenu$delegate;
                        AndroidMenu_androidKt.DropdownMenu-IlH_yew(zAreEqual, function0, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, jM395getSurface20d7_KjU, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-53529885, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer2, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
                                ComposerKt.sourceInformation($composer2, "C554@32224L56,554@32292L31,554@32200L124,555@32377L29,555@32418L29,555@32353L95,556@32501L29,556@32542L28,556@32477L94,557@32624L37,557@32673L34,557@32600L108:OmegaOpenBot.kt#ekthvz");
                                if (($changed3 & 17) == 16 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-53529885, $changed3, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:554)");
                                }
                                final boolean z4 = pinnedRow;
                                final OmegaSkin omegaSkin2 = omegaSkin;
                                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1491315437, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed4) {
                                        ComposerKt.sourceInformation($composer3, "C554@32226L52:OmegaOpenBot.kt#ekthvz");
                                        if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1491315437, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:554)");
                                        }
                                        TextKt.Text--4IGK_g(z4 ? "取消置顶" : "置顶", (Modifier) null, omegaSkin2.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54);
                                $composer2.startReplaceGroup(-938715686);
                                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                                boolean invalid$iv7 = $composer2.changed(togglePin);
                                final Function0<Unit> function2 = togglePin;
                                final MutableState<String> mutableState5 = mutableState4;
                                Object it$iv8 = $composer2.rememberedValue();
                                if (invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                                    Object value$iv8 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6$2$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m247invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m247invoke() {
                                            mutableState5.setValue(null);
                                            function2.invoke();
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv8);
                                    it$iv8 = value$iv8;
                                }
                                $composer2.endReplaceGroup();
                                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv8, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 6, 508);
                                final OmegaSkin omegaSkin3 = omegaSkin;
                                Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(812524220, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6.3
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed4) {
                                        ComposerKt.sourceInformation($composer3, "C555@32379L25:OmegaOpenBot.kt#ekthvz");
                                        if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(812524220, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:555)");
                                        }
                                        TextKt.Text--4IGK_g("归档", (Modifier) null, omegaSkin3.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54);
                                $composer2.startReplaceGroup(-938711656);
                                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                                boolean invalid$iv8 = $composer2.changed(archive);
                                final Function0<Unit> function3 = archive;
                                final MutableState<String> mutableState6 = mutableState4;
                                Object it$iv9 = $composer2.rememberedValue();
                                if (invalid$iv8 || it$iv9 == Composer.Companion.getEmpty()) {
                                    Object value$iv9 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6$4$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m248invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m248invoke() {
                                            mutableState6.setValue(null);
                                            function3.invoke();
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv9);
                                    it$iv9 = value$iv9;
                                }
                                $composer2.endReplaceGroup();
                                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda2, (Function0) it$iv9, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 6, 508);
                                final OmegaSkin omegaSkin4 = omegaSkin;
                                Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1919346021, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6.5
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed4) {
                                        ComposerKt.sourceInformation($composer3, "C556@32503L25:OmegaOpenBot.kt#ekthvz");
                                        if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1919346021, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:556)");
                                        }
                                        TextKt.Text--4IGK_g("删除", (Modifier) null, omegaSkin4.m384getBad0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54);
                                $composer2.startReplaceGroup(-938707689);
                                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                                boolean invalid$iv9 = $composer2.changed(delete);
                                final Function0<Unit> function4 = delete;
                                final MutableState<String> mutableState7 = mutableState4;
                                Object it$iv10 = $composer2.rememberedValue();
                                if (invalid$iv9 || it$iv10 == Composer.Companion.getEmpty()) {
                                    Object value$iv10 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6$6$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m249invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m249invoke() {
                                            mutableState7.setValue(null);
                                            function4.invoke();
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv10);
                                    it$iv10 = value$iv10;
                                }
                                $composer2.endReplaceGroup();
                                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda3, (Function0) it$iv10, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 6, 508);
                                final OmegaSkin omegaSkin5 = omegaSkin;
                                Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-356248966, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6.7
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed4) {
                                        ComposerKt.sourceInformation($composer3, "C557@32626L33:OmegaOpenBot.kt#ekthvz");
                                        if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-356248966, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:557)");
                                        }
                                        TextKt.Text--4IGK_g("重命名、删除、多选…", (Modifier) null, omegaSkin5.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54);
                                $composer2.startReplaceGroup(-938703491);
                                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                                boolean invalid$iv10 = $composer2.changed(function1);
                                final Function0<Unit> function5 = function1;
                                final MutableState<String> mutableState8 = mutableState4;
                                Object it$iv11 = $composer2.rememberedValue();
                                if (invalid$iv10 || it$iv11 == Composer.Companion.getEmpty()) {
                                    Object value$iv11 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6$8$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m250invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m250invoke() {
                                            mutableState8.setValue(null);
                                            function5.invoke();
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv11);
                                    it$iv11 = value$iv11;
                                }
                                $composer2.endReplaceGroup();
                                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda4, (Function0) it$iv11, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 6, 508);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54), $composer, 48, 48, 1916);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    measurePolicy$iv = measurePolicy$iv2;
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i4 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -684122046, "C536@31012L15,538@31165L13,539@31272L12,541@31343L663,534@30809L1197,553@32092L18,553@32170L564,553@32031L703:OmegaOpenBot.kt#ekthvz");
                    if (it != 0) {
                        z2 = false;
                    } else {
                        if ($q.length() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (pinnedRow) {
                        str = "取消置顶";
                    } else {
                        str = "置顶";
                    }
                    String str4 = str;
                    OmegaGlyphDef pin2 = OmegaIcons.INSTANCE.getPin();
                    long jColor4 = ColorKt.Color(4280187890L);
                    $composer.startReplaceGroup(-1961726517);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    invalid$iv = $composer.changed(togglePin);
                    it$iv = $composer.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv8 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m241invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m241invoke() {
                            togglePin.invoke();
                        }
                    };
                    $composer.updateRememberedValue(value$iv8);
                    it$iv = value$iv8;
                    $composer.endReplaceGroup();
                    List listListOf3 = CollectionsKt.listOf(new OmegaSwipeAction(str4, pin2, jColor4, (Function0) it$iv, null));
                    OmegaSwipeAction[] omegaSwipeActionArr2 = new OmegaSwipeAction[2];
                    OmegaGlyphDef folder2 = OmegaIcons.INSTANCE.getFolder();
                    long jColor5 = ColorKt.Color(4287270808L);
                    $composer.startReplaceGroup(-1961721623);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    invalid$iv2 = $composer.changed(archive);
                    it$iv2 = $composer.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    Object value$iv9 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$2$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m242invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m242invoke() {
                            archive.invoke();
                        }
                    };
                    $composer.updateRememberedValue(value$iv9);
                    it$iv2 = value$iv9;
                    $composer.endReplaceGroup();
                    omegaSwipeActionArr2[0] = new OmegaSwipeAction("归档", folder2, jColor5, (Function0) it$iv2, null);
                    OmegaGlyphDef trash2 = OmegaIcons.INSTANCE.getTrash();
                    long jColor6 = ColorKt.Color(4293216333L);
                    $composer.startReplaceGroup(-1961718200);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    invalid$iv3 = $composer.changed(delete);
                    it$iv3 = $composer.rememberedValue();
                    if (!invalid$iv3) {
                    }
                    Object value$iv10 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$3$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m243invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m243invoke() {
                            delete.invoke();
                        }
                    };
                    $composer.updateRememberedValue(value$iv10);
                    it$iv3 = value$iv10;
                    $composer.endReplaceGroup();
                    omegaSwipeActionArr2[1] = new OmegaSwipeAction("删除", trash2, jColor6, (Function0) it$iv3, null);
                    List listListOf4 = CollectionsKt.listOf(omegaSwipeActionArr2);
                    final SimpleDateFormat simpleDateFormat3 = $hm;
                    final SimpleDateFormat simpleDateFormat4 = $md;
                    final String str5 = $omegaName;
                    final State<? extends Set<String>> state2 = $unread$delegate;
                    final MutableState<String> mutableState5 = $rowMenu$delegate;
                    OmegaInteractionsKt.OmegaSwipeRow(listListOf3, listListOf4, null, z2, ComposableLambdaKt.rememberComposableLambda(602589456, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$4
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed3) {
                            String strReplace$default;
                            ComposerKt.sourceInformation($composer2, "C543@31417L59,549@31861L29,550@31934L19,542@31369L611:OmegaOpenBot.kt#ekthvz");
                            if (($changed3 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(602589456, $changed3, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:542)");
                                }
                                final ChatSessionEntity chatSessionEntity = se;
                                final State<? extends Set<String>> state3 = state2;
                                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-740350068, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$4.1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed4) {
                                        ComposerKt.sourceInformation($composer3, "C543@31419L55:OmegaOpenBot.kt#ekthvz");
                                        if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-740350068, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:543)");
                                        }
                                        OmegaOpenBotKt.m234OmegaThreadFaceuFdPcIQ(chatSessionEntity.getId(), Dp.constructor-impl(52), OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$38(state3).contains(chatSessionEntity.getId()), $composer3, 48, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer2, 54);
                                String strDisplayTitle = OmegaDrawerKt.displayTitle(se);
                                String strShortTime = OmegaOpenBotKt.shortTime(se.getUpdatedAt(), simpleDateFormat3, simpleDateFormat4);
                                String str6 = se.getPinnedAt() != null ? "已置顶 · " + str5 : str5;
                                String lastMessage = se.getLastMessage();
                                String strTake = (lastMessage == null || (strReplace$default = StringsKt.replace$default(lastMessage, '\n', ' ', false, 4, (Object) null)) == null) ? null : StringsKt.take(strReplace$default, 120);
                                $composer2.startReplaceGroup(-938729480);
                                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                                boolean invalid$iv7 = $composer2.changed(se);
                                final ChatSessionEntity chatSessionEntity2 = se;
                                Object it$iv8 = $composer2.rememberedValue();
                                if (invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                                    Object value$iv11 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$4$2$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m244invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m244invoke() {
                                            OmegaHomeChat.INSTANCE.open(chatSessionEntity2.getId());
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv11);
                                    it$iv8 = value$iv11;
                                }
                                Function0 function2 = (Function0) it$iv8;
                                $composer2.endReplaceGroup();
                                $composer2.startReplaceGroup(-938727154);
                                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                                boolean invalid$iv8 = $composer2.changed(se);
                                final ChatSessionEntity chatSessionEntity3 = se;
                                final MutableState<String> mutableState6 = mutableState5;
                                Object it$iv9 = $composer2.rememberedValue();
                                if (invalid$iv8 || it$iv9 == Composer.Companion.getEmpty()) {
                                    Object value$iv12 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$4$3$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m245invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m245invoke() {
                                            mutableState6.setValue(chatSessionEntity3.getId());
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv12);
                                    it$iv9 = value$iv12;
                                }
                                $composer2.endReplaceGroup();
                                OmegaOpenBotKt.ListRowOB(function2RememberComposableLambda, strDisplayTitle, strShortTime, str6, strTake, false, function2, null, (Function0) it$iv9, $composer2, 196614, 128);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 24576, 4);
                    boolean zAreEqual2 = Intrinsics.areEqual(OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$75($rowMenu$delegate), se.getId());
                    $composer.startReplaceGroup(-1961691954);
                    ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    it$iv4 = $composer.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        final MutableState<String> mutableState6 = $rowMenu$delegate;
                        Object value$iv11 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$5$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m246invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m246invoke() {
                                mutableState6.setValue(null);
                            }
                        };
                        $composer.updateRememberedValue(value$iv11);
                        it$iv4 = value$iv11;
                    }
                    Function0 function2 = (Function0) it$iv4;
                    $composer.endReplaceGroup();
                    if ($s.getDark()) {
                        jM395getSurface20d7_KjU = $s.m395getSurface20d7_KjU();
                    } else {
                        jM395getSurface20d7_KjU = Color.Companion.getWhite-0d7_KjU();
                    }
                    final Function0<Unit> function3 = $onOpenDrawer;
                    final OmegaSkin omegaSkin2 = $s;
                    final MutableState<String> mutableState7 = $rowMenu$delegate;
                    AndroidMenu_androidKt.DropdownMenu-IlH_yew(zAreEqual2, function2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, jM395getSurface20d7_KjU, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-53529885, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer2, int $changed3) {
                            Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
                            ComposerKt.sourceInformation($composer2, "C554@32224L56,554@32292L31,554@32200L124,555@32377L29,555@32418L29,555@32353L95,556@32501L29,556@32542L28,556@32477L94,557@32624L37,557@32673L34,557@32600L108:OmegaOpenBot.kt#ekthvz");
                            if (($changed3 & 17) == 16 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-53529885, $changed3, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:554)");
                            }
                            final boolean z4 = pinnedRow;
                            final OmegaSkin omegaSkin3 = omegaSkin2;
                            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1491315437, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6.1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed4) {
                                    ComposerKt.sourceInformation($composer3, "C554@32226L52:OmegaOpenBot.kt#ekthvz");
                                    if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1491315437, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:554)");
                                    }
                                    TextKt.Text--4IGK_g(z4 ? "取消置顶" : "置顶", (Modifier) null, omegaSkin3.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54);
                            $composer2.startReplaceGroup(-938715686);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                            boolean invalid$iv7 = $composer2.changed(togglePin);
                            final Function0<Unit> function4 = togglePin;
                            final MutableState<String> mutableState8 = mutableState7;
                            Object it$iv8 = $composer2.rememberedValue();
                            if (invalid$iv7 || it$iv8 == Composer.Companion.getEmpty()) {
                                Object value$iv12 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6$2$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m247invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m247invoke() {
                                        mutableState8.setValue(null);
                                        function4.invoke();
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv12);
                                it$iv8 = value$iv12;
                            }
                            $composer2.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv8, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 6, 508);
                            final OmegaSkin omegaSkin4 = omegaSkin2;
                            Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(812524220, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6.3
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed4) {
                                    ComposerKt.sourceInformation($composer3, "C555@32379L25:OmegaOpenBot.kt#ekthvz");
                                    if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(812524220, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:555)");
                                    }
                                    TextKt.Text--4IGK_g("归档", (Modifier) null, omegaSkin4.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54);
                            $composer2.startReplaceGroup(-938711656);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                            boolean invalid$iv8 = $composer2.changed(archive);
                            final Function0<Unit> function5 = archive;
                            final MutableState<String> mutableState9 = mutableState7;
                            Object it$iv9 = $composer2.rememberedValue();
                            if (invalid$iv8 || it$iv9 == Composer.Companion.getEmpty()) {
                                Object value$iv13 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6$4$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m248invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m248invoke() {
                                        mutableState9.setValue(null);
                                        function5.invoke();
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv13);
                                it$iv9 = value$iv13;
                            }
                            $composer2.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda2, (Function0) it$iv9, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 6, 508);
                            final OmegaSkin omegaSkin5 = omegaSkin2;
                            Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1919346021, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6.5
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed4) {
                                    ComposerKt.sourceInformation($composer3, "C556@32503L25:OmegaOpenBot.kt#ekthvz");
                                    if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1919346021, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:556)");
                                    }
                                    TextKt.Text--4IGK_g("删除", (Modifier) null, omegaSkin5.m384getBad0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54);
                            $composer2.startReplaceGroup(-938707689);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                            boolean invalid$iv9 = $composer2.changed(delete);
                            final Function0<Unit> function6 = delete;
                            final MutableState<String> mutableState10 = mutableState7;
                            Object it$iv10 = $composer2.rememberedValue();
                            if (invalid$iv9 || it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv14 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6$6$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m249invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m249invoke() {
                                        mutableState10.setValue(null);
                                        function6.invoke();
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv14);
                                it$iv10 = value$iv14;
                            }
                            $composer2.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda3, (Function0) it$iv10, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 6, 508);
                            final OmegaSkin omegaSkin6 = omegaSkin2;
                            Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-356248966, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6.7
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed4) {
                                    ComposerKt.sourceInformation($composer3, "C557@32626L33:OmegaOpenBot.kt#ekthvz");
                                    if (($changed4 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-356248966, $changed4, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:557)");
                                    }
                                    TextKt.Text--4IGK_g("重命名、删除、多选…", (Modifier) null, omegaSkin6.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer2, 54);
                            $composer2.startReplaceGroup(-938703491);
                            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
                            boolean invalid$iv10 = $composer2.changed(function3);
                            final Function0<Unit> function7 = function3;
                            final MutableState<String> mutableState11 = mutableState7;
                            Object it$iv11 = $composer2.rememberedValue();
                            if (invalid$iv10 || it$iv11 == Composer.Companion.getEmpty()) {
                                Object value$iv15 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$7$1$6$8$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m250invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m250invoke() {
                                        mutableState11.setValue(null);
                                        function7.invoke();
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv15);
                                it$iv11 = value$iv15;
                            }
                            $composer2.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda4, (Function0) it$iv11, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 6, 508);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), $composer, 48, 48, 1916);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        LazyListScope.item$default($this$LazyColumn, "h-tasks", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1054773115, z, new OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$8($tasks, $tasksOpen$delegate, $onTab)), 2, (Object) null);
        if (OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$50($tasksOpen$delegate)) {
            if ($tasks.isEmpty() && $auto.isEmpty()) {
                LazyListScope.item$default($this$LazyColumn, "tasks-empty", (Object) null, ComposableLambdaKt.composableLambdaInstance(-409996849, z, new OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$9($nav, $s)), 2, (Object) null);
            }
            final Function1 key$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return OmegaOpenBotKt$OmegaAgentHome$2$3.invoke$lambda$16$lambda$15$lambda$11((Plan) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$invoke$lambda$16$lambda$15$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return m258invoke((Plan) p1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m258invoke(Plan plan) {
                    return null;
                }
            };
            $this$LazyColumn.items($tasks.size(), new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$invoke$lambda$16$lambda$15$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv2.invoke($tasks.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$invoke$lambda$16$lambda$15$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke($tasks.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, z, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$invoke$lambda$16$lambda$15$$inlined$items$default$4
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) throws NoWhenBranchMatchedException {
                    invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Code duplicated, block: B:48:0x0127  */
                /* JADX WARN: Code duplicated, block: B:49:0x012c  */
                /* JADX WARN: Code duplicated, block: B:56:0x015a  */
                /* JADX WARN: Code duplicated, block: B:59:0x01ab  */
                /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                    long jM392getOk0d7_KjU;
                    Object element$iv;
                    PlanStep planStep;
                    String title;
                    boolean invalid$iv;
                    Object it$iv;
                    PlanStep it2;
                    ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                        }
                        int i = $dirty & 14;
                        final Plan p = (Plan) $tasks.get(it);
                        $composer.startReplaceGroup(4023207);
                        ComposerKt.sourceInformation($composer, "C*574@33689L36,579@34129L45,573@33645L611:OmegaOpenBot.kt#ekthvz");
                        switch (OmegaOpenBotKt$OmegaAgentHome$2$3.WhenMappings.$EnumSwitchMapping$0[p.getState().ordinal()]) {
                            case 1:
                                jM392getOk0d7_KjU = $s.m392getOk0d7_KjU();
                                break;
                            case 2:
                                jM392getOk0d7_KjU = $s.m384getBad0d7_KjU();
                                break;
                            case 3:
                                jM392getOk0d7_KjU = ColorKt.Color(4280187890L);
                                break;
                            default:
                                jM392getOk0d7_KjU = $s.m390getInk20d7_KjU();
                                break;
                        }
                        final long tint = jM392getOk0d7_KjU;
                        Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-793606093, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$11$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer2, int $changed2) {
                                ComposerKt.sourceInformation($composer2, "C574@33691L32:OmegaOpenBot.kt#ekthvz");
                                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                    $composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-793606093, $changed2, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:574)");
                                }
                                OmegaOpenBotKt.m235TaskTileRPmYEkk(OmegaIcons.INSTANCE.getTasks(), tint, $composer2, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer, 54);
                        String goal = p.getGoal();
                        String strShortTime = OmegaOpenBotKt.shortTime(p.getCreatedAt(), $hm, $md);
                        String str = OmegaScreensKt.planStateLabel(p.getState()) + " · " + p.getSteps().size() + " 步";
                        Iterable $this$firstOrNull$iv = p.getSteps();
                        Iterator it3 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it3.hasNext()) {
                                element$iv = it3.next();
                                it2 = (PlanStep) element$iv;
                            } else {
                                element$iv = null;
                            }
                            planStep = (PlanStep) element$iv;
                            if (planStep != null) {
                                title = planStep.getTitle();
                            } else {
                                title = null;
                            }
                            $composer.startReplaceGroup(-831134454);
                            ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                            invalid$iv = $composer.changedInstance($nav) | $composer.changedInstance(p);
                            it$iv = $composer.rememberedValue();
                            if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                final NavController navController = $nav;
                                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$11$3$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m240invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m240invoke() {
                                        NavController.navigate$default(navController, OmegaRoutes.plan$default(OmegaRoutes.INSTANCE, null, p.getId(), 1, null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            OmegaOpenBotKt.ListRowOB(function2RememberComposableLambda, goal, strShortTime, str, title, false, (Function0) it$iv, LazyItemScope.animateItem$default($this$items, Modifier.Companion, (FiniteAnimationSpec) null, (FiniteAnimationSpec) null, (FiniteAnimationSpec) null, 7, (Object) null), null, $composer, 196614, 256);
                            $composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        } while (!(it2.getStatus() == StepStatus.RUNNING || it2.getStatus() == StepStatus.WAITING));
                        planStep = (PlanStep) element$iv;
                        if (planStep != null) {
                            title = planStep.getTitle();
                        } else {
                            title = null;
                        }
                        $composer.startReplaceGroup(-831134454);
                        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
                        invalid$iv = $composer.changedInstance($nav) | $composer.changedInstance(p);
                        it$iv = $composer.rememberedValue();
                        if (!invalid$iv) {
                            final NavController navController2 = $nav;
                            Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$11$3$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m240invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m240invoke() {
                                    NavController.navigate$default(navController2, OmegaRoutes.plan$default(OmegaRoutes.INSTANCE, null, p.getId(), 1, null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv = value$iv2;
                        } else {
                            final NavController navController3 = $nav;
                            Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$11$3$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m240invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m240invoke() {
                                    NavController.navigate$default(navController3, OmegaRoutes.plan$default(OmegaRoutes.INSTANCE, null, p.getId(), 1, null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv = value$iv3;
                        }
                        $composer.endReplaceGroup();
                        OmegaOpenBotKt.ListRowOB(function2RememberComposableLambda, goal, strShortTime, str, title, false, (Function0) it$iv, LazyItemScope.animateItem$default($this$items, Modifier.Companion, (FiniteAnimationSpec) null, (FiniteAnimationSpec) null, (FiniteAnimationSpec) null, 7, (Object) null), null, $composer, 196614, 256);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }
            }));
            if (!$auto.isEmpty()) {
                LazyListScope.item$default($this$LazyColumn, "auto", (Object) null, ComposableLambdaKt.composableLambdaInstance(-623841352, z, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$12
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        boolean z2;
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        ComposerKt.sourceInformation($composer, "C585@34416L413:OmegaOpenBot.kt#ekthvz");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-623841352, $changed, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:584)");
                        }
                        Iterable $this$maxBy$iv = $auto;
                        Iterator iterator$iv = $this$maxBy$iv.iterator();
                        if (!iterator$iv.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        Object maxElem$iv = iterator$iv.next();
                        if (iterator$iv.hasNext()) {
                            ChatSessionEntity it = (ChatSessionEntity) maxElem$iv;
                            long maxValue$iv = it.getUpdatedAt();
                            do {
                                Object e$iv = iterator$iv.next();
                                ChatSessionEntity it2 = (ChatSessionEntity) e$iv;
                                long v$iv = it2.getUpdatedAt();
                                if (maxValue$iv < v$iv) {
                                    maxElem$iv = e$iv;
                                    maxValue$iv = v$iv;
                                }
                            } while (iterator$iv.hasNext());
                        }
                        ChatSessionEntity latest = (ChatSessionEntity) maxElem$iv;
                        Function2<Composer, Integer, Unit> function2M30getLambda6$app_githubDebug = ComposableSingletons$OmegaOpenBotKt.INSTANCE.m30getLambda6$app_githubDebug();
                        String strShortTime = OmegaOpenBotKt.shortTime(latest.getUpdatedAt(), $hm, $md);
                        String str = $auto.size() + " 次运行 · 主动引擎 / 计划 / 定时";
                        String strDisplayTitle = OmegaDrawerKt.displayTitle(latest);
                        Iterable $this$any$iv = $auto;
                        State<Set<String>> state = $unread$delegate;
                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            Iterator it3 = $this$any$iv.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                Object element$iv = it3.next();
                                ChatSessionEntity it4 = (ChatSessionEntity) element$iv;
                                if (OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$38(state).contains(it4.getId())) {
                                    z2 = true;
                                    break;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        OmegaOpenBotKt.ListRowOB(function2M30getLambda6$app_githubDebug, "自动执行与定时任务", strShortTime, str, strDisplayTitle, z2, $onOpenDrawer, null, null, $composer, 54, 384);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), 2, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke$lambda$16$lambda$15$lambda$0(int it) {
        return "sk" + it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke$lambda$16$lambda$15$lambda$1(int i, ChatSessionEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "c" + it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke$lambda$16$lambda$15$lambda$11(Plan it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "p" + it.getId();
    }
}
