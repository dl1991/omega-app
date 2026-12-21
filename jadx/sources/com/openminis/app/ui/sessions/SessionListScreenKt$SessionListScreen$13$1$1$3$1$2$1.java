package com.openminis.app.ui.sessions;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.sandbox.ContainerDns;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ FolderGroupBlock $block;
    final /* synthetic */ MutableState<Pair<FolderEntity, Integer>> $folderToDelete$delegate;
    final /* synthetic */ MutableState<FolderEntity> $folderToDissolve$delegate;
    final /* synthetic */ MutableState<FolderEntity> $folderToRename$delegate;
    final /* synthetic */ Function1<String, Unit> $onNewChatGuarded;
    final /* synthetic */ MutableState<String> $pendingExpandFolderId$delegate;
    final /* synthetic */ State<String> $searchQuery$delegate;
    final /* synthetic */ boolean $searchResultsActive;
    final /* synthetic */ SessionListViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1(FolderGroupBlock folderGroupBlock, boolean z, SessionListViewModel sessionListViewModel, Function1<? super String, Unit> function1, State<String> state, MutableState<String> mutableState, MutableState<FolderEntity> mutableState2, MutableState<FolderEntity> mutableState3, MutableState<Pair<FolderEntity, Integer>> mutableState4) {
        this.$block = folderGroupBlock;
        this.$searchResultsActive = z;
        this.$viewModel = sessionListViewModel;
        this.$onNewChatGuarded = function1;
        this.$searchQuery$delegate = state;
        this.$pendingExpandFolderId$delegate = mutableState;
        this.$folderToRename$delegate = mutableState2;
        this.$folderToDissolve$delegate = mutableState3;
        this.$folderToDelete$delegate = mutableState4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C1347@74310L3339:SessionListScreen.kt#k9x8lb");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$item) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1213534454, $dirty2, -1, "com.openminis.app.ui.sessions.SessionListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:1347)");
            }
            Modifier modifier$iv = LazyItemScope.animateItem$default($this$item, Modifier.Companion, (FiniteAnimationSpec) null, AnimationSpecKt.tween$default(250, 0, (Easing) null, 6, (Object) null), (FiniteAnimationSpec) null, 5, (Object) null);
            final FolderGroupBlock folderGroupBlock = this.$block;
            final boolean z = this.$searchResultsActive;
            final SessionListViewModel sessionListViewModel = this.$viewModel;
            final Function1<String, Unit> function1 = this.$onNewChatGuarded;
            State<String> state = this.$searchQuery$delegate;
            final MutableState<String> mutableState = this.$pendingExpandFolderId$delegate;
            final MutableState<FolderEntity> mutableState2 = this.$folderToRename$delegate;
            final MutableState<FolderEntity> mutableState3 = this.$folderToDissolve$delegate;
            final MutableState<Pair<FolderEntity, Integer>> mutableState4 = this.$folderToDelete$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1706811951, "C1351@74622L1258,1368@75936L46,1369@76035L33,1370@76123L35,1371@76219L1151,1387@77435L137,1348@74402L3209:SessionListScreen.kt#k9x8lb");
            String strSessionListScreen$lambda$49 = z ? SessionListScreenKt.SessionListScreen$lambda$49(state) : null;
            $composer.startReplaceGroup(-2023146443);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(z) | $composer.changedInstance(sessionListViewModel) | $composer.changedInstance(folderGroupBlock);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1.invoke$lambda$12$lambda$1$lambda$0(z, sessionListViewModel, folderGroupBlock, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function0 function0 = (Function0) it$iv;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-2023105607);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(sessionListViewModel) | $composer.changedInstance(folderGroupBlock);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1.invoke$lambda$12$lambda$3$lambda$2(sessionListViewModel, folderGroupBlock);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            Function0 function2 = (Function0) it$iv2;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-2023102452);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(folderGroupBlock);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1.invoke$lambda$12$lambda$5$lambda$4(folderGroupBlock, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function0 function3 = (Function0) it$iv3;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-2023099634);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changedInstance(folderGroupBlock);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1.invoke$lambda$12$lambda$7$lambda$6(folderGroupBlock, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            Function0 function4 = (Function0) it$iv4;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-2023095446);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer.changed(z) | $composer.changedInstance(sessionListViewModel) | $composer.changedInstance(folderGroupBlock) | $composer.changed(function1);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1.invoke$lambda$12$lambda$9$lambda$8(z, sessionListViewModel, folderGroupBlock, function1);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            Function0 function5 = (Function0) it$iv5;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-2023057548);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer.changedInstance(folderGroupBlock);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$13$1$1$3$1$2$1.invoke$lambda$12$lambda$11$lambda$10(folderGroupBlock, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer.endReplaceGroup();
            SessionListScreenKt.FolderCard(folderGroupBlock, strSessionListScreen$lambda$49, function0, function2, function3, function4, function5, (Function0) it$iv6, $composer, 0, 0);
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
    public static final Unit invoke$lambda$12$lambda$1$lambda$0(boolean $searchResultsActive, SessionListViewModel $viewModel, FolderGroupBlock $block, MutableState $pendingExpandFolderId$delegate) {
        if ($searchResultsActive) {
            $viewModel.toggleSearchFolderCollapsed($block.getFolder().getId());
            return Unit.INSTANCE;
        }
        boolean willExpand = $block.isCollapsed();
        $viewModel.toggleFolderCollapsed($block.getFolder().getId());
        if (willExpand) {
            $pendingExpandFolderId$delegate.setValue($block.getFolder().getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$3$lambda$2(SessionListViewModel $viewModel, FolderGroupBlock $block) {
        $viewModel.toggleFolderPin($block.getFolder().getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$5$lambda$4(FolderGroupBlock $block, MutableState $folderToRename$delegate) {
        $folderToRename$delegate.setValue($block.getFolder());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$7$lambda$6(FolderGroupBlock $block, MutableState $folderToDissolve$delegate) {
        $folderToDissolve$delegate.setValue($block.getFolder());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$9$lambda$8(boolean $searchResultsActive, SessionListViewModel $viewModel, FolderGroupBlock $block, Function1 $onNewChatGuarded) {
        if ($searchResultsActive) {
            $viewModel.reopenSearchFolder($block.getFolder().getId());
        } else if ($block.isCollapsed()) {
            $viewModel.toggleFolderCollapsed($block.getFolder().getId());
        }
        String sessionId = SessionListViewModel.createNewSession$default($viewModel, null, $block.getFolder().getId(), 1, null);
        if (sessionId != null) {
            $onNewChatGuarded.invoke(sessionId);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11$lambda$10(FolderGroupBlock $block, MutableState $folderToDelete$delegate) {
        $folderToDelete$delegate.setValue(TuplesKt.to($block.getFolder(), Integer.valueOf($block.getTotalCount())));
        return Unit.INSTANCE;
    }
}
