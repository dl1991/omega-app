package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaChatHooks;
import com.omegabot.ui.OmegaToast;
import com.omegabot.ui.OmegaToastData;
import com.openminis.app.ui.chat.search.ChatSearchController;
import com.openminis.app.ui.sandbox.FileItem;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$2$11 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ float $bottomReserve;
    final /* synthetic */ MutableState<AssistantBlock> $callbackDetailBlock$delegate;
    final /* synthetic */ State<Boolean> $canResume$delegate;
    final /* synthetic */ ChatSearchController $chatSearch;
    final /* synthetic */ ChatScreenKt$ChatScreen$childScrollWatch$1$1 $childScrollWatch;
    final /* synthetic */ MutableState<Boolean> $coldOpenSummaryEmitted$delegate;
    final /* synthetic */ MutableState<String> $compactAboveTargetId$delegate;
    final /* synthetic */ State<ChatViewModel.CompactProgress> $compactProgress$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableState<String> $deleteFromHereTargetId$delegate;
    final /* synthetic */ State<String> $error$delegate;
    final /* synthetic */ MutableState<List<FlatChatItem>> $flatItems$delegate;
    final /* synthetic */ Map<String, Boolean> $grayedMap;
    final /* synthetic */ String $growLiveMessageId;
    final /* synthetic */ State<Boolean> $hasOlderMessages$delegate;
    final /* synthetic */ FocusRequester $inputFocusRequester;
    final /* synthetic */ State<String> $inputText$delegate;
    final /* synthetic */ State<Boolean> $isStreaming$delegate;
    final /* synthetic */ SoftwareKeyboardController $keyboardController;
    final /* synthetic */ MutableState<Long> $lastColdPrewarmMs$delegate;
    final /* synthetic */ State<Float> $listEntryAlpha$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ MinisMarkdownTextToolbar $markdownToolbar;
    final /* synthetic */ State<Boolean> $mentionMenuOpenForSpy$delegate;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ OmegaChatHooks $omegaHooks;
    final /* synthetic */ Map<String, Integer> $omegaSeg;
    final /* synthetic */ Function1<String, Unit> $onOpenTerminalWithCommand;
    final /* synthetic */ Function1<FileItem, Unit> $onPreviewAttachment;
    final /* synthetic */ Function1<String, Unit> $openSharePicker;
    final /* synthetic */ ReadingAnchor $readingAnchor;
    final /* synthetic */ MutableState<List<RetryRecord>> $retrySheetSnapshot$delegate;
    final /* synthetic */ State<Set<String>> $revealedUsageIds$delegate;
    final /* synthetic */ Function1<Function0<Unit>, Unit> $safeMutate;
    final /* synthetic */ long $screenMountAtMs;
    final /* synthetic */ SelectionController $selectionController;
    final /* synthetic */ LazyReadAloudPlayer $selectionReader;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ State<Boolean> $slashMenuOpen$delegate;
    final /* synthetic */ ChatToggleAnchor $toggleAnchor;
    final /* synthetic */ ToolFoldController $toolFold;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$2$11(ChatToggleAnchor chatToggleAnchor, String str, float f, SelectionController selectionController, LazyListState lazyListState, MinisMarkdownTextToolbar minisMarkdownTextToolbar, ChatViewModel chatViewModel, SoftwareKeyboardController softwareKeyboardController, LazyReadAloudPlayer lazyReadAloudPlayer, Function1<? super String, Unit> function1, OmegaChatHooks omegaChatHooks, State<Float> state, ChatScreenKt$ChatScreen$childScrollWatch$1$1 chatScreenKt$ChatScreen$childScrollWatch$1$1, ReadingAnchor readingAnchor, State<Boolean> state2, State<Boolean> state3, State<String> state4, State<? extends List<ChatMessage>> state5, State<ChatViewModel.CompactProgress> state6, State<Boolean> state7, State<Boolean> state8, State<String> state9, CoroutineScope coroutineScope, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<List<FlatChatItem>> mutableState, Map<String, Boolean> map, String str2, MutableState<Boolean> mutableState2, MutableState<Long> mutableState3, long j, Context context, ChatSearchController chatSearchController, Function1<? super Function0<Unit>, Unit> function2, Function1<? super FileItem, Unit> function3, Map<String, Integer> map2, ToolFoldController toolFoldController, Function1<? super String, Unit> function5, MutableState<List<RetryRecord>> mutableState4, State<? extends Set<String>> state10, State<Boolean> state11, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<String> mutableState7, FocusRequester focusRequester, MutableState<AssistantBlock> mutableState8) {
        this.$toggleAnchor = chatToggleAnchor;
        this.$sessionId = str;
        this.$bottomReserve = f;
        this.$selectionController = selectionController;
        this.$listState = lazyListState;
        this.$markdownToolbar = minisMarkdownTextToolbar;
        this.$viewModel = chatViewModel;
        this.$keyboardController = softwareKeyboardController;
        this.$selectionReader = lazyReadAloudPlayer;
        this.$openSharePicker = function1;
        this.$omegaHooks = omegaChatHooks;
        this.$listEntryAlpha$delegate = state;
        this.$childScrollWatch = chatScreenKt$ChatScreen$childScrollWatch$1$1;
        this.$readingAnchor = readingAnchor;
        this.$slashMenuOpen$delegate = state2;
        this.$mentionMenuOpenForSpy$delegate = state3;
        this.$inputText$delegate = state4;
        this.$messages$delegate = state5;
        this.$compactProgress$delegate = state6;
        this.$canResume$delegate = state7;
        this.$isStreaming$delegate = state8;
        this.$error$delegate = state9;
        this.$coroutineScope = coroutineScope;
        this.$tracedScrollToItem = function4;
        this.$flatItems$delegate = mutableState;
        this.$grayedMap = map;
        this.$growLiveMessageId = str2;
        this.$coldOpenSummaryEmitted$delegate = mutableState2;
        this.$lastColdPrewarmMs$delegate = mutableState3;
        this.$screenMountAtMs = j;
        this.$context = context;
        this.$chatSearch = chatSearchController;
        this.$safeMutate = function2;
        this.$onPreviewAttachment = function3;
        this.$omegaSeg = map2;
        this.$toolFold = toolFoldController;
        this.$onOpenTerminalWithCommand = function5;
        this.$retrySheetSnapshot$delegate = mutableState4;
        this.$revealedUsageIds$delegate = state10;
        this.$hasOlderMessages$delegate = state11;
        this.$userScrolledAway$delegate = mutableState5;
        this.$deleteFromHereTargetId$delegate = mutableState6;
        this.$compactAboveTargetId$delegate = mutableState7;
        this.$inputFocusRequester = focusRequester;
        this.$callbackDetailBlock$delegate = mutableState8;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LayoutCoordinates invoke$lambda$1(MutableState<LayoutCoordinates> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (LayoutCoordinates) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Function0 factory$iv$iv$iv;
        final MutableState listRootCoords$delegate;
        Function1 function1;
        Function1 function2;
        Function1 function3;
        ComposerKt.sourceInformation($composer, "C4637@283109L80,4638@283232L18,*4639@283314L7,4646@283859L72,4657@284693L82,4658@284792L56675:ChatScreen.kt#6dln9g");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-290308944, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:4637)");
        }
        $composer.startReplaceGroup(-600171232);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final MutableState listRootCoords$delegate2 = (MutableState) it$iv;
        $composer.endReplaceGroup();
        ChatToggleAnchor chatToggleAnchor = this.$toggleAnchor;
        $composer.startReplaceGroup(-600167358);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$1(listRootCoords$delegate2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        chatToggleAnchor.setListCoords((Function0) it$iv2);
        ChatToggleAnchor chatToggleAnchor2 = this.$toggleAnchor;
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(this_$iv);
        ComposerKt.sourceInformationMarkerEnd($composer);
        float f = this.$bottomReserve;
        Density $this$invoke_u24lambda_u245 = (Density) objConsume;
        if (Dp.equals-impl0(f, Dp.constructor-impl(0))) {
            f = Dp.constructor-impl(12);
        }
        chatToggleAnchor2.setBottomInsetPx($this$invoke_u24lambda_u245.toPx-0680j_4(f));
        $composer.startReplaceGroup(-600147240);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$sessionId);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new AtomicBoolean(false);
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        AtomicBoolean perfFirstLayoutFired = (AtomicBoolean) it$iv3;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-600120542);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(this.$sessionId);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv4 = ConcurrentHashMap.newKeySet();
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        ConcurrentHashMap.KeySetView perfNewestLogged = (ConcurrentHashMap.KeySetView) it$iv4;
        $composer.endReplaceGroup();
        final SelectionController selectionController = this.$selectionController;
        LazyListState lazyListState = this.$listState;
        MinisMarkdownTextToolbar minisMarkdownTextToolbar = this.$markdownToolbar;
        final ChatViewModel chatViewModel = this.$viewModel;
        final SoftwareKeyboardController softwareKeyboardController = this.$keyboardController;
        final LazyReadAloudPlayer lazyReadAloudPlayer = this.$selectionReader;
        final Function1<String, Unit> function4 = this.$openSharePicker;
        OmegaChatHooks omegaChatHooks = this.$omegaHooks;
        float f2 = this.$bottomReserve;
        State<Float> state = this.$listEntryAlpha$delegate;
        ChatScreenKt$ChatScreen$childScrollWatch$1$1 chatScreenKt$ChatScreen$childScrollWatch$1$1 = this.$childScrollWatch;
        ReadingAnchor readingAnchor = this.$readingAnchor;
        String str = this.$sessionId;
        State<Boolean> state2 = this.$slashMenuOpen$delegate;
        State<Boolean> state3 = this.$mentionMenuOpenForSpy$delegate;
        State<String> state4 = this.$inputText$delegate;
        State<List<ChatMessage>> state5 = this.$messages$delegate;
        State<ChatViewModel.CompactProgress> state6 = this.$compactProgress$delegate;
        State<Boolean> state7 = this.$canResume$delegate;
        State<Boolean> state8 = this.$isStreaming$delegate;
        State<String> state9 = this.$error$delegate;
        CoroutineScope coroutineScope = this.$coroutineScope;
        Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function5 = this.$tracedScrollToItem;
        MutableState<List<FlatChatItem>> mutableState = this.$flatItems$delegate;
        Map<String, Boolean> map = this.$grayedMap;
        String str2 = this.$growLiveMessageId;
        MutableState<Boolean> mutableState2 = this.$coldOpenSummaryEmitted$delegate;
        MutableState<Long> mutableState3 = this.$lastColdPrewarmMs$delegate;
        long j = this.$screenMountAtMs;
        Context context = this.$context;
        ChatSearchController chatSearchController = this.$chatSearch;
        Function1<Function0<Unit>, Unit> function6 = this.$safeMutate;
        Function1<FileItem, Unit> function7 = this.$onPreviewAttachment;
        Map<String, Integer> map2 = this.$omegaSeg;
        ChatToggleAnchor chatToggleAnchor3 = this.$toggleAnchor;
        ToolFoldController toolFoldController = this.$toolFold;
        Function1<String, Unit> function8 = this.$onOpenTerminalWithCommand;
        MutableState<List<RetryRecord>> mutableState4 = this.$retrySheetSnapshot$delegate;
        State<Set<String>> state10 = this.$revealedUsageIds$delegate;
        State<Boolean> state11 = this.$hasOlderMessages$delegate;
        MutableState<Boolean> mutableState5 = this.$userScrolledAway$delegate;
        MutableState<String> mutableState6 = this.$deleteFromHereTargetId$delegate;
        MutableState<String> mutableState7 = this.$compactAboveTargetId$delegate;
        final FocusRequester focusRequester = this.$inputFocusRequester;
        MutableState<AssistantBlock> mutableState8 = this.$callbackDetailBlock$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        Modifier modifier$iv = Modifier.Companion;
        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScope boxScope = BoxScopeInstance.INSTANCE;
        int i2 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1427973095, "C4659@284841L50699,4659@284814L50726,5406@336179L18,5403@336018L240,5409@336275L45,5437@338007L456,5445@338504L265,5453@339030L45,5470@340202L43,5419@336975L577,5411@336419L4756,5486@341266L183:ChatScreen.kt#6dln9g");
        AlwaysStretchOverscrollKt.AlwaysStretchOverscrollBox(null, ComposableLambdaKt.rememberComposableLambda(1502237754, true, new ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1(f2, state, chatScreenKt$ChatScreen$childScrollWatch$1$1, readingAnchor, perfFirstLayoutFired, lazyListState, str, selectionController, state2, state3, chatViewModel, state4, state5, state6, state7, state8, state9, coroutineScope, function5, mutableState, perfNewestLogged, map, str2, omegaChatHooks, mutableState2, mutableState3, j, context, chatSearchController, function6, function7, function4, map2, chatToggleAnchor3, toolFoldController, function8, mutableState4, state10, state11, listRootCoords$delegate2, mutableState5, mutableState6, mutableState7, focusRequester, mutableState8), $composer, 54), $composer, 48, 1);
        $composer.startReplaceGroup(-1845591903);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        Object it$iv5 = $composer.rememberedValue();
        if (it$iv5 == Composer.Companion.getEmpty()) {
            listRootCoords$delegate = listRootCoords$delegate2;
            Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$1(listRootCoords$delegate);
                }
            };
            $composer.updateRememberedValue(value$iv5);
            it$iv5 = value$iv5;
        } else {
            listRootCoords$delegate = listRootCoords$delegate2;
        }
        $composer.endReplaceGroup();
        final MutableState listRootCoords$delegate3 = listRootCoords$delegate;
        MinisTextKitGestureKt.SelectionDragTracker(selectionController, lazyListState, (Function0) it$iv5, true, $composer, 3456, 0);
        MinisMarkdownTextToolbarKt.MinisMarkdownTextToolbarHost(minisMarkdownTextToolbar, $composer, 0);
        $composer.startReplaceGroup(-1845532969);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(selectionController);
        Object it$iv6 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
            Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return selectionController.selectionMessageMarkdown();
                }
            };
            $composer.updateRememberedValue(value$iv6);
            it$iv6 = value$iv6;
        }
        Function0 function0 = (Function0) it$iv6;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1845517256);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv4 = $composer.changedInstance(chatViewModel) | $composer.changed(softwareKeyboardController);
        Object it$iv7 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
            Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$28$lambda$13$lambda$12(chatViewModel, focusRequester, softwareKeyboardController, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv7);
            it$iv7 = value$iv7;
        }
        Function1 function9 = (Function1) it$iv7;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1845500644);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv5 = $composer.changedInstance(lazyReadAloudPlayer);
        Object it$iv8 = $composer.rememberedValue();
        if (invalid$iv5 || it$iv8 == Composer.Companion.getEmpty()) {
            Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda4
                public final Object invoke(Object obj) {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$28$lambda$15$lambda$14(lazyReadAloudPlayer, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv8);
            it$iv8 = value$iv8;
        }
        Function1 function10 = (Function1) it$iv8;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1845471119);
        ComposerKt.sourceInformation($composer, "5467@340007L47");
        if (ChatScreenKt.ChatScreen$lambda$33(state8)) {
            function1 = null;
        } else {
            $composer.startReplaceGroup(-1845469378);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer.changedInstance(lazyReadAloudPlayer);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$28$lambda$17$lambda$16(lazyReadAloudPlayer, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            $composer.endReplaceGroup();
            function1 = (Function1) it$iv9;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1845463142);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv7 = $composer.changed(function4);
        Object it$iv10 = $composer.rememberedValue();
        if (invalid$iv7 || it$iv10 == Composer.Companion.getEmpty()) {
            Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$28$lambda$19$lambda$18(function4, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv10);
            it$iv10 = value$iv10;
        }
        Function1 function11 = (Function1) it$iv10;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1845457247);
        ComposerKt.sourceInformation($composer, "5472@340421L449");
        if (omegaChatHooks == null || ChatScreenKt.ChatScreen$lambda$33(state8)) {
            function2 = null;
        } else {
            $composer.startReplaceGroup(-1845455728);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv8 = $composer.changedInstance(chatViewModel);
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj) {
                        return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$28$lambda$23$lambda$22(chatViewModel, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            $composer.endReplaceGroup();
            function2 = (Function1) it$iv11;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1845440182);
        ComposerKt.sourceInformation($composer, "5479@340963L170");
        if (omegaChatHooks == null || ChatScreenKt.ChatScreen$lambda$33(state8)) {
            function3 = null;
        } else {
            $composer.startReplaceGroup(-1845438663);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv9 = $composer.changedInstance(chatViewModel);
            Object it$iv12 = $composer.rememberedValue();
            if (invalid$iv9 || it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv12 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj) {
                        return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$28$lambda$25$lambda$24(chatViewModel, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv12);
                it$iv12 = value$iv12;
            }
            $composer.endReplaceGroup();
            function3 = (Function1) it$iv12;
        }
        $composer.endReplaceGroup();
        SelectionToolbarActions selectionToolbarActions = new SelectionToolbarActions(function0, function9, function10, function1, function11, function2, function3);
        $composer.startReplaceGroup(-1845565872);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        Object it$iv13 = $composer.rememberedValue();
        if (it$iv13 == Composer.Companion.getEmpty()) {
            Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$$ExternalSyntheticLambda9
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11.invoke$lambda$28$lambda$27$lambda$26(listRootCoords$delegate3);
                }
            };
            $composer.updateRememberedValue(value$iv13);
            it$iv13 = value$iv13;
        }
        $composer.endReplaceGroup();
        MinisTextKitGestureKt.MinisSelectionToolbarHost(selectionController, selectionToolbarActions, (Function0) it$iv13, $composer, 384, 0);
        MinisTextKitGestureKt.MinisSelectionHandlesHost(selectionController, lazyListState, true, $composer, 384, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect invoke$lambda$28$lambda$27$lambda$26(MutableState $listRootCoords$delegate) {
        LayoutCoordinates coords = invoke$lambda$1($listRootCoords$delegate);
        if (coords != null && coords.isAttached()) {
            long origin = LayoutCoordinatesKt.positionInWindow(coords);
            int bits$iv$iv$iv = (int) (origin >> 32);
            float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
            int bits$iv$iv$iv2 = (int) (origin & 4294967295L);
            float fIntBitsToFloat2 = Float.intBitsToFloat(bits$iv$iv$iv2);
            int bits$iv$iv$iv3 = (int) (origin >> 32);
            float fIntBitsToFloat3 = Float.intBitsToFloat(bits$iv$iv$iv3);
            long arg0$iv = coords.getSize-YbymL2g();
            int $i$f$unpackInt1 = (int) (arg0$iv >> 32);
            float f = fIntBitsToFloat3 + $i$f$unpackInt1;
            int bits$iv$iv$iv4 = (int) (origin & 4294967295L);
            float fIntBitsToFloat4 = Float.intBitsToFloat(bits$iv$iv$iv4);
            long arg0$iv2 = coords.getSize-YbymL2g();
            int $i$f$unpackInt2 = (int) (4294967295L & arg0$iv2);
            return new Rect(fIntBitsToFloat, fIntBitsToFloat2, f, fIntBitsToFloat4 + $i$f$unpackInt2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$28$lambda$13$lambda$12(ChatViewModel $viewModel, FocusRequester $inputFocusRequester, SoftwareKeyboardController $keyboardController, String snippet) {
        Intrinsics.checkNotNullParameter(snippet, "snippet");
        $viewModel.appendToInputText(snippet);
        try {
            FocusRequester.requestFocus-3ESFkO8$default($inputFocusRequester, 0, 1, (Object) null);
        } catch (IllegalStateException e) {
        }
        if ($keyboardController != null) {
            $keyboardController.show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$28$lambda$15$lambda$14(LazyReadAloudPlayer $selectionReader, String snippet) {
        Intrinsics.checkNotNullParameter(snippet, "snippet");
        $selectionReader.speak(snippet);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$28$lambda$17$lambda$16(LazyReadAloudPlayer $selectionReader, String fullText) {
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        $selectionReader.speak(fullText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$28$lambda$19$lambda$18(Function1 $openSharePicker, String messageId) {
        $openSharePicker.invoke(messageId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    public static final Unit invoke$lambda$28$lambda$23$lambda$22(ChatViewModel $viewModel, String mid) {
        Object element$iv;
        String uid;
        ChatMessage it;
        Intrinsics.checkNotNullParameter(mid, "mid");
        List list = (List) $viewModel.getMessages().getValue();
        int index$iv = 0;
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                Object item$iv = it2.next();
                ChatMessage it3 = (ChatMessage) item$iv;
                if (Intrinsics.areEqual(it3.getId(), mid)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int i = index$iv;
        if (i < 0) {
            uid = null;
        } else {
            List $this$lastOrNull$iv = list.subList(0, i + 1);
            ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
            do {
                if (iterator$iv.hasPrevious()) {
                    element$iv = iterator$iv.previous();
                    it = (ChatMessage) element$iv;
                } else {
                    element$iv = null;
                    break;
                }
            } while (!Intrinsics.areEqual(it.getRole(), "user"));
            ChatMessage chatMessage = (ChatMessage) element$iv;
            if (chatMessage != null) {
                uid = chatMessage.getId();
            } else {
                uid = null;
            }
        }
        if (uid != null) {
            $viewModel.retryFromMessage(uid);
        } else {
            OmegaToast.show$default(OmegaToast.INSTANCE, "这条回复前面没有可以重发的消息", (OmegaToastData.Tone) null, 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$28$lambda$25$lambda$24(ChatViewModel $viewModel, String mid) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        $viewModel.deleteFromMessage(mid);
        OmegaToast.show$default(OmegaToast.INSTANCE, "已删除这条及之后的消息", (OmegaToastData.Tone) null, 2, (Object) null);
        return Unit.INSTANCE;
    }
}
