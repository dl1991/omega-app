package com.openminis.app.ui.chat;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.OnPlacedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaChatHooks;
import com.omegabot.ui.OmegaImageGenKt;
import com.omegabot.ui.OmegaMotionKt;
import com.omegabot.ui.OmegaOpenBotKt;
import com.openminis.app.R;
import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.agent.userask.UserAskPromptText;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.diagnostics.ContentDiag;
import com.openminis.app.diagnostics.HangDetector;
import com.openminis.app.diagnostics.JankDiag;
import com.openminis.app.diagnostics.PerfLongCtx;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchController;
import com.openminis.app.ui.chat.search.ChatSearchHighlightsKt;
import com.openminis.app.ui.sandbox.FileItem;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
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
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1 implements Function3<OverscrollEffect, Composer, Integer, Unit> {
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
    final /* synthetic */ MutableState<Long> $lastColdPrewarmMs$delegate;
    final /* synthetic */ State<Float> $listEntryAlpha$delegate;
    final /* synthetic */ MutableState<LayoutCoordinates> $listRootCoords$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ State<Boolean> $mentionMenuOpenForSpy$delegate;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ OmegaChatHooks $omegaHooks;
    final /* synthetic */ Map<String, Integer> $omegaSeg;
    final /* synthetic */ Function1<String, Unit> $onOpenTerminalWithCommand;
    final /* synthetic */ Function1<FileItem, Unit> $onPreviewAttachment;
    final /* synthetic */ Function1<String, Unit> $openSharePicker;
    final /* synthetic */ AtomicBoolean $perfFirstLayoutFired;
    final /* synthetic */ ConcurrentHashMap.KeySetView<String, Boolean> $perfNewestLogged;
    final /* synthetic */ ReadingAnchor $readingAnchor;
    final /* synthetic */ MutableState<List<RetryRecord>> $retrySheetSnapshot$delegate;
    final /* synthetic */ State<Set<String>> $revealedUsageIds$delegate;
    final /* synthetic */ Function1<Function0<Unit>, Unit> $safeMutate;
    final /* synthetic */ long $screenMountAtMs;
    final /* synthetic */ SelectionController $selectionController;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ State<Boolean> $slashMenuOpen$delegate;
    final /* synthetic */ ChatToggleAnchor $toggleAnchor;
    final /* synthetic */ ToolFoldController $toolFold;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1(float f, State<Float> state, ChatScreenKt$ChatScreen$childScrollWatch$1$1 chatScreenKt$ChatScreen$childScrollWatch$1$1, ReadingAnchor readingAnchor, AtomicBoolean atomicBoolean, LazyListState lazyListState, String str, SelectionController selectionController, State<Boolean> state2, State<Boolean> state3, ChatViewModel chatViewModel, State<String> state4, State<? extends List<ChatMessage>> state5, State<ChatViewModel.CompactProgress> state6, State<Boolean> state7, State<Boolean> state8, State<String> state9, CoroutineScope coroutineScope, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<List<FlatChatItem>> mutableState, ConcurrentHashMap.KeySetView<String, Boolean> keySetView, Map<String, Boolean> map, String str2, OmegaChatHooks omegaChatHooks, MutableState<Boolean> mutableState2, MutableState<Long> mutableState3, long j, Context context, ChatSearchController chatSearchController, Function1<? super Function0<Unit>, Unit> function1, Function1<? super FileItem, Unit> function2, Function1<? super String, Unit> function3, Map<String, Integer> map2, ChatToggleAnchor chatToggleAnchor, ToolFoldController toolFoldController, Function1<? super String, Unit> function5, MutableState<List<RetryRecord>> mutableState4, State<? extends Set<String>> state10, State<Boolean> state11, MutableState<LayoutCoordinates> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, FocusRequester focusRequester, MutableState<AssistantBlock> mutableState9) {
        this.$bottomReserve = f;
        this.$listEntryAlpha$delegate = state;
        this.$childScrollWatch = chatScreenKt$ChatScreen$childScrollWatch$1$1;
        this.$readingAnchor = readingAnchor;
        this.$perfFirstLayoutFired = atomicBoolean;
        this.$listState = lazyListState;
        this.$sessionId = str;
        this.$selectionController = selectionController;
        this.$slashMenuOpen$delegate = state2;
        this.$mentionMenuOpenForSpy$delegate = state3;
        this.$viewModel = chatViewModel;
        this.$inputText$delegate = state4;
        this.$messages$delegate = state5;
        this.$compactProgress$delegate = state6;
        this.$canResume$delegate = state7;
        this.$isStreaming$delegate = state8;
        this.$error$delegate = state9;
        this.$coroutineScope = coroutineScope;
        this.$tracedScrollToItem = function4;
        this.$flatItems$delegate = mutableState;
        this.$perfNewestLogged = keySetView;
        this.$grayedMap = map;
        this.$growLiveMessageId = str2;
        this.$omegaHooks = omegaChatHooks;
        this.$coldOpenSummaryEmitted$delegate = mutableState2;
        this.$lastColdPrewarmMs$delegate = mutableState3;
        this.$screenMountAtMs = j;
        this.$context = context;
        this.$chatSearch = chatSearchController;
        this.$safeMutate = function1;
        this.$onPreviewAttachment = function2;
        this.$openSharePicker = function3;
        this.$omegaSeg = map2;
        this.$toggleAnchor = chatToggleAnchor;
        this.$toolFold = toolFoldController;
        this.$onOpenTerminalWithCommand = function5;
        this.$retrySheetSnapshot$delegate = mutableState4;
        this.$revealedUsageIds$delegate = state10;
        this.$hasOlderMessages$delegate = state11;
        this.$listRootCoords$delegate = mutableState5;
        this.$userScrolledAway$delegate = mutableState6;
        this.$deleteFromHereTargetId$delegate = mutableState7;
        this.$compactAboveTargetId$delegate = mutableState8;
        this.$inputFocusRequester = focusRequester;
        this.$callbackDetailBlock$delegate = mutableState9;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((OverscrollEffect) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(OverscrollEffect sharedEffect, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C4685@286461L26,4707@288043L656,4721@288914L18,4736@290000L793,4764@291775L43747,4660@284875L50647:ChatScreen.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(sharedEffect) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1502237754, $dirty2, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:4660)");
        }
        PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, Dp.constructor-impl(4), 0.0f, Dp.equals-impl0(this.$bottomReserve, Dp.constructor-impl((float) 0)) ? Dp.constructor-impl(12) : this.$bottomReserve, 5, (Object) null);
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
        $composer.startReplaceGroup(-1691964056);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$listEntryAlpha$delegate);
        final State<Float> state = this.$listEntryAlpha$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1.invoke$lambda$1$lambda$0(state, (GraphicsLayerScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        Modifier modifierThen = PaddingKt.padding-VpY3zN4$default(SizeKt.widthIn-VpY3zN4$default(SizeKt.wrapContentWidth$default(NestedScrollModifierKt.nestedScroll$default(GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxWidth$default, (Function1) it$iv), this.$childScrollWatch, (NestedScrollDispatcher) null, 2, (Object) null), Alignment.Companion.getCenterHorizontally(), false, 2, (Object) null), 0.0f, ChatScreenKt.CHAT_MAX_CONTENT_WIDTH, 1, (Object) null), Dp.constructor-impl(16), 0.0f, 2, (Object) null).then(this.$readingAnchor.getViewportModifier());
        $composer.startReplaceGroup(-1691912802);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.$perfFirstLayoutFired) | $composer.changed(this.$listState) | $composer.changed(this.$sessionId);
        final AtomicBoolean atomicBoolean = this.$perfFirstLayoutFired;
        final LazyListState lazyListState = this.$listState;
        final String str = this.$sessionId;
        final MutableState<LayoutCoordinates> mutableState = this.$listRootCoords$delegate;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1.invoke$lambda$3$lambda$2(atomicBoolean, lazyListState, str, mutableState, (LayoutCoordinates) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierThen, (Function1) it$iv2);
        SelectionController selectionController = this.$selectionController;
        LazyListState lazyListState2 = this.$listState;
        $composer.startReplaceGroup(-1691885568);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        final MutableState<LayoutCoordinates> mutableState2 = this.$listRootCoords$delegate;
        Object it$iv3 = $composer.rememberedValue();
        if (it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11.access$invoke$lambda$1(mutableState2);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        Modifier modifierMinisTextKitSelectionGesture$default = MinisTextKitGestureKt.minisTextKitSelectionGesture$default(modifierOnGloballyPositioned, selectionController, lazyListState2, (Function0) it$iv3, true, null, 16, null);
        Boolean boolValueOf = Boolean.valueOf(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$65(this.$slashMenuOpen$delegate));
        Boolean boolValueOf2 = Boolean.valueOf(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$66(this.$mentionMenuOpenForSpy$delegate));
        $composer.startReplaceGroup(-1691850041);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(this.$slashMenuOpen$delegate) | $composer.changed(this.$mentionMenuOpenForSpy$delegate) | $composer.changedInstance(this.$viewModel) | $composer.changed(this.$inputText$delegate);
        final State<Boolean> state2 = this.$slashMenuOpen$delegate;
        final State<Boolean> state3 = this.$mentionMenuOpenForSpy$delegate;
        final ChatViewModel chatViewModel = this.$viewModel;
        final State<String> state4 = this.$inputText$delegate;
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv4 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$4$1

                /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$4$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: ChatScreen.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$4$1$1", f = "ChatScreen.kt", i = {}, l = {4740}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ State<String> $inputText$delegate;
                    final /* synthetic */ State<Boolean> $mentionMenuOpenForSpy$delegate;
                    final /* synthetic */ State<Boolean> $slashMenuOpen$delegate;
                    final /* synthetic */ ChatViewModel $viewModel;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(ChatViewModel chatViewModel, State<Boolean> state, State<String> state2, State<Boolean> state3, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$viewModel = chatViewModel;
                        this.$slashMenuOpen$delegate = state;
                        this.$inputText$delegate = state2;
                        this.$mentionMenuOpenForSpy$delegate = state3;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$slashMenuOpen$delegate, this.$inputText$delegate, this.$mentionMenuOpenForSpy$delegate, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                        return create(awaitPointerEventScope, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object $result) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                this.label = 1;
                                if (TapGestureDetectorKt.awaitFirstDown((AwaitPointerEventScope) this.L$0, false, PointerEventPass.Initial, (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case SendReturnMode.PREF_SEND /* 1 */:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        if (ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$65(this.$slashMenuOpen$delegate)) {
                            this.$viewModel.setInputText(ChatViewModelSlashExtKt.dismissSlashMenu(this.$viewModel, ChatScreenKt.ChatScreen$lambda$59(this.$inputText$delegate)));
                        }
                        if (ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$66(this.$mentionMenuOpenForSpy$delegate)) {
                            ChatViewModelMentionExtKt.dismissMentionMenu(this.$viewModel);
                        }
                        return Unit.INSTANCE;
                    }
                }

                public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
                    Object objAwaitEachGesture;
                    return ((ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$65(state2) || ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$66(state3)) && (objAwaitEachGesture = ForEachGestureKt.awaitEachGesture($this$pointerInput, new AnonymousClass1(chatViewModel, state2, state4, state3, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objAwaitEachGesture : Unit.INSTANCE;
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        $composer.endReplaceGroup();
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierMinisTextKitSelectionGesture$default, boolValueOf, boolValueOf2, (PointerInputEventHandler) it$iv4);
        Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(2), Alignment.Companion.getBottom());
        LazyListState lazyListState3 = this.$listState;
        $composer.startReplaceGroup(-1691750287);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv4 = $composer.changed(this.$messages$delegate) | $composer.changed(this.$compactProgress$delegate) | $composer.changedInstance(this.$viewModel) | $composer.changed(this.$canResume$delegate) | $composer.changed(this.$isStreaming$delegate) | $composer.changed(this.$error$delegate) | $composer.changedInstance(this.$coroutineScope) | $composer.changedInstance(this.$tracedScrollToItem) | $composer.changed(this.$flatItems$delegate) | $composer.changedInstance(this.$perfNewestLogged) | $composer.changed(this.$sessionId) | $composer.changedInstance(this.$grayedMap) | $composer.changed(this.$growLiveMessageId) | $composer.changedInstance(this.$readingAnchor) | $composer.changed(this.$omegaHooks) | $composer.changed(this.$coldOpenSummaryEmitted$delegate) | $composer.changed(this.$lastColdPrewarmMs$delegate) | $composer.changed(this.$screenMountAtMs) | $composer.changedInstance(this.$context) | $composer.changed(this.$chatSearch) | $composer.changed(this.$safeMutate) | $composer.changed(this.$onPreviewAttachment) | $composer.changed(this.$openSharePicker) | $composer.changedInstance(this.$omegaSeg) | $composer.changedInstance(this.$selectionController) | $composer.changedInstance(this.$toggleAnchor) | $composer.changedInstance(this.$toolFold) | $composer.changed(this.$onOpenTerminalWithCommand) | $composer.changed(this.$retrySheetSnapshot$delegate) | $composer.changed(this.$revealedUsageIds$delegate) | $composer.changed(this.$hasOlderMessages$delegate);
        final State<List<ChatMessage>> state5 = this.$messages$delegate;
        final State<ChatViewModel.CompactProgress> state6 = this.$compactProgress$delegate;
        final ChatViewModel chatViewModel2 = this.$viewModel;
        final State<Boolean> state7 = this.$canResume$delegate;
        final State<Boolean> state8 = this.$isStreaming$delegate;
        final State<String> state9 = this.$error$delegate;
        final CoroutineScope coroutineScope = this.$coroutineScope;
        final Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
        final MutableState<Boolean> mutableState3 = this.$userScrolledAway$delegate;
        final MutableState<List<FlatChatItem>> mutableState4 = this.$flatItems$delegate;
        final ConcurrentHashMap.KeySetView<String, Boolean> keySetView = this.$perfNewestLogged;
        final String str2 = this.$sessionId;
        final String str3 = this.$growLiveMessageId;
        final OmegaChatHooks omegaChatHooks = this.$omegaHooks;
        final MutableState<Boolean> mutableState5 = this.$coldOpenSummaryEmitted$delegate;
        final MutableState<Long> mutableState6 = this.$lastColdPrewarmMs$delegate;
        final long j = this.$screenMountAtMs;
        final Context context = this.$context;
        final Map<String, Boolean> map = this.$grayedMap;
        final ReadingAnchor readingAnchor = this.$readingAnchor;
        final ChatSearchController chatSearchController = this.$chatSearch;
        final Function1<Function0<Unit>, Unit> function1 = this.$safeMutate;
        final Function1<FileItem, Unit> function2 = this.$onPreviewAttachment;
        final Function1<String, Unit> function3 = this.$openSharePicker;
        final Map<String, Integer> map2 = this.$omegaSeg;
        final ChatToggleAnchor chatToggleAnchor = this.$toggleAnchor;
        final ToolFoldController toolFoldController = this.$toolFold;
        final Function1<String, Unit> function5 = this.$onOpenTerminalWithCommand;
        final MutableState<List<RetryRecord>> mutableState7 = this.$retrySheetSnapshot$delegate;
        final MutableState<String> mutableState8 = this.$deleteFromHereTargetId$delegate;
        final MutableState<String> mutableState9 = this.$compactAboveTargetId$delegate;
        final FocusRequester focusRequester = this.$inputFocusRequester;
        final SelectionController selectionController2 = this.$selectionController;
        final MutableState<AssistantBlock> mutableState10 = this.$callbackDetailBlock$delegate;
        final State<Set<String>> state10 = this.$revealedUsageIds$delegate;
        final State<Boolean> state11 = this.$hasOlderMessages$delegate;
        Object it$iv5 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
            Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1.invoke$lambda$20$lambda$19(state5, state6, chatViewModel2, state7, state8, state9, coroutineScope, function4, mutableState3, mutableState4, keySetView, str2, str3, omegaChatHooks, mutableState5, mutableState6, j, context, map, readingAnchor, chatSearchController, function1, function2, function3, map2, chatToggleAnchor, toolFoldController, function5, mutableState7, mutableState8, mutableState9, focusRequester, selectionController2, mutableState10, state10, state11, (LazyListScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv5);
            it$iv5 = value$iv5;
        }
        $composer.endReplaceGroup();
        LazyDslKt.LazyColumn(modifierPointerInput, lazyListState3, paddingValues, true, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, sharedEffect, (Function1) it$iv5, $composer, (($dirty2 << 24) & 234881024) | 27648, 224);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(State $listEntryAlpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$14($listEntryAlpha$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(AtomicBoolean $perfFirstLayoutFired, LazyListState $listState, String $sessionId, MutableState $listRootCoords$delegate, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $listRootCoords$delegate.setValue(it);
        if ($perfFirstLayoutFired.compareAndSet(false, true)) {
            LazyListLayoutInfo info = $listState.getLayoutInfo();
            PerfLongCtx perfLongCtx = PerfLongCtx.INSTANCE;
            int totalItemsCount = info.getTotalItemsCount();
            int size = info.getVisibleItemsInfo().size();
            long arg0$iv = info.getViewportSize-YbymL2g();
            int i = (int) (arg0$iv >> 32);
            long arg0$iv2 = info.getViewportSize-YbymL2g();
            perfLongCtx.step($sessionId, "lazyColumn.firstLayout", "totalItems=" + totalItemsCount + " visibleItems=" + size + " viewport=" + i + "x" + ((int) (4294967295L & arg0$iv2)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$19(final State $messages$delegate, State $compactProgress$delegate, final ChatViewModel $viewModel, final State $canResume$delegate, final State $isStreaming$delegate, State $error$delegate, final CoroutineScope $coroutineScope, final Function4 $tracedScrollToItem, MutableState $userScrolledAway$delegate, final MutableState $flatItems$delegate, final ConcurrentHashMap.KeySetView $perfNewestLogged, final String $sessionId, final String $growLiveMessageId, final OmegaChatHooks $omegaHooks, final MutableState $coldOpenSummaryEmitted$delegate, final MutableState $lastColdPrewarmMs$delegate, final long $screenMountAtMs, final Context $context, final Map $grayedMap, final ReadingAnchor $readingAnchor, final ChatSearchController $chatSearch, final Function1 $safeMutate, final Function1 $onPreviewAttachment, final Function1 $openSharePicker, final Map $omegaSeg, final ChatToggleAnchor $toggleAnchor, final ToolFoldController $toolFold, final Function1 $onOpenTerminalWithCommand, final MutableState $retrySheetSnapshot$delegate, final MutableState $deleteFromHereTargetId$delegate, final MutableState $compactAboveTargetId$delegate, final FocusRequester $inputFocusRequester, final SelectionController $selectionController, final MutableState $callbackDetailBlock$delegate, final State $revealedUsageIds$delegate, State $hasOlderMessages$delegate, LazyListScope $this$LazyColumn) {
        Object element$iv;
        String error;
        ChatMessage it;
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        List $this$lastOrNull$iv = ChatScreenKt.ChatScreen$lambda$28($messages$delegate);
        ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        do {
            if (!iterator$iv.hasPrevious()) {
                element$iv = null;
                break;
            }
            element$iv = iterator$iv.previous();
            it = (ChatMessage) element$iv;
        } while (!Intrinsics.areEqual(it.getRole(), "assistant"));
        ChatMessage chatMessage = (ChatMessage) element$iv;
        boolean z = false;
        if (chatMessage != null && (error = chatMessage.getError()) != null && (!StringsKt.isBlank(error))) {
            z = true;
        }
        boolean lastAssistantHasError = z;
        ChatViewModel.CompactProgress progress = ChatScreenKt.ChatScreen$lambda$41($compactProgress$delegate);
        if (progress != null) {
            $this$LazyColumn.item("__compact_progress__", "compact_progress", ComposableLambdaKt.composableLambdaInstance(49535130, true, new ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$1$1(progress, $viewModel)));
        }
        if (ChatScreenKt.ChatScreen$lambda$38($canResume$delegate) && !ChatScreenKt.ChatScreen$lambda$33($isStreaming$delegate) && ChatScreenKt.ChatScreen$lambda$42($error$delegate) == null && !lastAssistantHasError) {
            $this$LazyColumn.item("__resume_banner__", "resume_banner", ComposableLambdaKt.composableLambdaInstance(-294338294, true, new ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$2($viewModel, $coroutineScope, $tracedScrollToItem, $userScrolledAway$delegate)));
        }
        final List items$iv = CollectionsKt.asReversed(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22($flatItems$delegate));
        final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1.invoke$lambda$20$lambda$19$lambda$9((FlatChatItem) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1.invoke$lambda$20$lambda$19$lambda$10((FlatChatItem) obj);
            }
        };
        $this$LazyColumn.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$invoke$lambda$20$lambda$19$$inlined$items$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(items$iv.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$invoke$lambda$20$lambda$19$$inlined$items$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(items$iv.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$invoke$lambda$20$lambda$19$$inlined$items$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it2, Composer $composer, int $changed) {
                int length;
                Modifier modifierOnPlaced;
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                int $changed2 = $dirty & 14;
                final FlatChatItem item = (FlatChatItem) items$iv.get(it2);
                Composer $composer2 = $composer;
                $composer2.startReplaceGroup(77569807);
                ComposerKt.sourceInformation($composer2, "C*4858@297851L343,4882@299290L54,4883@299369L34255:ChatScreen.kt#6dln9g");
                $composer2.startReplaceGroup(279559327);
                ComposerKt.sourceInformation($composer2, "4823@295468L564,4823@295457L575");
                if (Intrinsics.areEqual(item, CollectionsKt.lastOrNull(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22($flatItems$delegate)))) {
                    $composer2.startReplaceGroup(279562463);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv = $composer2.changedInstance($perfNewestLogged) | (((($changed2 & 112) ^ 48) > 32 && $composer2.changed(item)) || ($changed2 & 48) == 32) | $composer2.changed($sessionId);
                    Object it$iv = $composer2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        final ConcurrentHashMap.KeySetView keySetView = $perfNewestLogged;
                        final String str = $sessionId;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m217invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m217invoke() {
                                JankDiag.INSTANCE.onNewestRowRecompose();
                                if (keySetView.add("compose:" + item.getKey())) {
                                    PerfLongCtx.step$default(PerfLongCtx.INSTANCE, str, "lazyColumn.firstItem.compose", (String) null, 4, (Object) null);
                                }
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer2.endReplaceGroup();
                    EffectsKt.SideEffect((Function0) it$iv, $composer2, 0);
                }
                $composer2.endReplaceGroup();
                PerfLongCtx perfLongCtx = PerfLongCtx.INSTANCE;
                String str2 = $sessionId;
                String simpleName = item.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                perfLongCtx.maybeReportRowComposed(str2, simpleName);
                float rowAlpha = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$isCompacted(item, $grayedMap) ? 0.4f : 1.0f;
                String key = item.getKey();
                $composer2.startReplaceGroup(279638498);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changed(key);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    if (item instanceof FlatChatItem.UserBubble) {
                        length = ((FlatChatItem.UserBubble) item).getMessage().getContent().length();
                    } else {
                        length = item instanceof FlatChatItem.AssistantText ? ((FlatChatItem.AssistantText) item).getMessageMarkdown().length() : 0;
                    }
                    Object value$iv2 = Integer.valueOf(length);
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                final int tHangDiagLen = ((Number) it$iv2).intValue();
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(279650642);
                ComposerKt.sourceInformation($composer2, "4866@298313L288,4866@298302L299,4872@298682L222,4872@298655L249");
                if (tHangDiagLen >= 50000) {
                    $composer2.startReplaceGroup(279653227);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv3 = (((($changed2 & 112) ^ 48) > 32 && $composer2.changed(item)) || ($changed2 & 48) == 32) | $composer2.changed(tHangDiagLen);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$2$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m218invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m218invoke() {
                                System.out.println((Object) ("[T-HANG-DIAG] LAUNCH-RENDER key=" + item.getKey() + " type=" + item.getClass().getSimpleName() + " len=" + tHangDiagLen));
                            }
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer2.endReplaceGroup();
                    EffectsKt.SideEffect((Function0) it$iv3, $composer2, 0);
                    String key2 = item.getKey();
                    $composer2.startReplaceGroup(279664969);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv4 = ((($changed2 & 112) ^ 48) > 32 && $composer2.changed(item)) || ($changed2 & 48) == 32;
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$3$1
                            public final DisposableEffectResult invoke(DisposableEffectScope $this$DisposableEffect) {
                                Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
                                final FlatChatItem flatChatItem = item;
                                return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$3$1$invoke$$inlined$onDispose$1
                                    public void dispose() {
                                        System.out.println((Object) ("[T-HANG-DIAG] FINISH-RENDER key=" + flatChatItem.getKey() + " (composed → disposed)"));
                                    }
                                };
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                        it$iv4 = value$iv4;
                    }
                    $composer2.endReplaceGroup();
                    EffectsKt.DisposableEffect(key2, (Function1) it$iv4, $composer2, 0);
                }
                $composer2.endReplaceGroup();
                boolean isNewestItem = Intrinsics.areEqual(item, CollectionsKt.lastOrNull(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22($flatItems$delegate)));
                String growOwner = $growLiveMessageId == null ? null : StreamGrowRevealKt.growOwnerMessageId(item);
                String key3 = item.getKey();
                $composer2.startReplaceGroup(279684257);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv5 = $composer2.changed(key3);
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new ReadingAnchor.RowHold($readingAnchor, item.getKey());
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                ReadingAnchor.RowHold rowHold = (ReadingAnchor.RowHold) it$iv5;
                $composer2.endReplaceGroup();
                Modifier modifierThen = AlphaKt.alpha(Modifier.Companion.then(rowHold.getModifier()).then((growOwner == null || !Intrinsics.areEqual(growOwner, $growLiveMessageId)) ? Modifier.Companion : StreamGrowRevealKt.streamGrowReveal(Modifier.Companion)), rowAlpha).then(($omegaHooks == null || !((item instanceof FlatChatItem.UserBubble) || (item instanceof FlatChatItem.AssistantHeader))) ? Modifier.Companion : OmegaMotionKt.omegaMessageEnter(Modifier.Companion, item.getKey()));
                $composer2.startReplaceGroup(279723795);
                ComposerKt.sourceInformation($composer2, "4902@300486L3606");
                if (isNewestItem) {
                    Modifier modifier = Modifier.Companion;
                    $composer2.startReplaceGroup(279726081);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean invalid$iv6 = $composer2.changedInstance($perfNewestLogged) | (((($changed2 & 112) ^ 48) > 32 && $composer2.changed(item)) || ($changed2 & 48) == 32) | $composer2.changed($sessionId) | $composer2.changed($coldOpenSummaryEmitted$delegate) | $composer2.changed($messages$delegate) | $composer2.changed($flatItems$delegate) | $composer2.changed($lastColdPrewarmMs$delegate) | $composer2.changed($screenMountAtMs) | $composer2.changedInstance($context);
                    Object value$iv6 = $composer2.rememberedValue();
                    if (invalid$iv6 || value$iv6 == Composer.Companion.getEmpty()) {
                        final ConcurrentHashMap.KeySetView keySetView2 = $perfNewestLogged;
                        final String str3 = $sessionId;
                        final long j = $screenMountAtMs;
                        final Context context = $context;
                        final MutableState mutableState = $coldOpenSummaryEmitted$delegate;
                        final State state = $messages$delegate;
                        final MutableState mutableState2 = $flatItems$delegate;
                        final MutableState mutableState3 = $lastColdPrewarmMs$delegate;
                        value$iv6 = new Function1<LayoutCoordinates, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$4$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                invoke((LayoutCoordinates) p1);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LayoutCoordinates it3) {
                                Integer num;
                                Intrinsics.checkNotNullParameter(it3, "it");
                                if (keySetView2.add("placed:" + item.getKey())) {
                                    PerfLongCtx perfLongCtx2 = PerfLongCtx.INSTANCE;
                                    String str4 = str3;
                                    long arg0$iv = it3.getSize-YbymL2g();
                                    int i = (int) (arg0$iv >> 32);
                                    long arg0$iv2 = it3.getSize-YbymL2g();
                                    perfLongCtx2.step(str4, "lazyColumn.firstItem.placed", "size=" + i + "x" + ((int) (4294967295L & arg0$iv2)));
                                }
                                if (!ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$32(mutableState)) {
                                    ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$33(mutableState, true);
                                    JankDiag.INSTANCE.openStable(str3, ChatScreenKt.ChatScreen$lambda$28(state).size(), ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState2).size(), ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$29(mutableState3));
                                    int length2 = 0;
                                    for (ChatMessage m : ChatScreenKt.ChatScreen$lambda$28(state)) {
                                        length2 += m.getContent().length();
                                    }
                                    int totalChars = length2;
                                    Iterator it4 = ChatScreenKt.ChatScreen$lambda$28(state).iterator();
                                    if (it4.hasNext()) {
                                        ChatMessage m2 = (ChatMessage) it4.next();
                                        Integer numValueOf = Integer.valueOf(m2.getContent().length());
                                        while (it4.hasNext()) {
                                            ChatMessage m3 = (ChatMessage) it4.next();
                                            Integer numValueOf2 = Integer.valueOf(m3.getContent().length());
                                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                                numValueOf = numValueOf2;
                                            }
                                        }
                                        num = numValueOf;
                                    } else {
                                        num = null;
                                    }
                                    Integer num2 = num;
                                    int maxChars = num2 != null ? num2.intValue() : 0;
                                    AppLogger.INSTANCE.info("JankDiag", "[JankDiag] coldOpen summary session=" + str3 + " msgs=" + ChatScreenKt.ChatScreen$lambda$28(state).size() + " rows=" + ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState2).size() + " totalChars=" + totalChars + " maxChars=" + maxChars + " prewarmMs=" + ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$29(mutableState3) + " sinceMountMs=" + (System.currentTimeMillis() - j) + " hangCount=" + HangDetector.INSTANCE.currentHangCount(context));
                                    Iterable $this$forEachIndexed$iv = ChatScreenKt.ChatScreen$lambda$28(state);
                                    String str5 = str3;
                                    int index$iv = 0;
                                    for (Object item$iv : $this$forEachIndexed$iv) {
                                        int index$iv2 = index$iv + 1;
                                        if (index$iv < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        ChatMessage m4 = (ChatMessage) item$iv;
                                        if (m4.getContent().length() >= 5000) {
                                            ContentDiag.Summary s = ContentDiag.INSTANCE.summarize(m4.getContent());
                                            AppLogger.INSTANCE.info("Perf", "[Perf][ContentDiag] session=" + str5 + " msgIdx=" + index$iv + " role=" + m4.getRole() + " streaming=" + m4.isStreaming() + " " + s.asLogFields());
                                        }
                                        index$iv = index$iv2;
                                        totalChars = totalChars;
                                        maxChars = maxChars;
                                    }
                                }
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                    }
                    $composer2.endReplaceGroup();
                    modifierOnPlaced = OnPlacedModifierKt.onPlaced(modifier, (Function1) value$iv6);
                } else {
                    item = item;
                    $composer2 = $composer2;
                    modifierOnPlaced = Modifier.Companion;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv = modifierThen.then(modifierOnPlaced);
                Composer $composer3 = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv);
                } else {
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1129473768, "C4950@304487L29089,4950@304446L29130:ChatScreen.kt#6dln9g");
                ChatSearchController chatSearchController = $chatSearch;
                String key4 = item.getKey();
                final CoroutineScope coroutineScope = $coroutineScope;
                final Function4 function4 = $tracedScrollToItem;
                final Function1 function1 = $safeMutate;
                final ChatViewModel chatViewModel = $viewModel;
                final Context context2 = $context;
                final Function1 function2 = $onPreviewAttachment;
                final Function1 function3 = $openSharePicker;
                final ChatSearchController chatSearchController2 = $chatSearch;
                final OmegaChatHooks omegaChatHooks = $omegaHooks;
                final Map map = $omegaSeg;
                final ChatToggleAnchor chatToggleAnchor = $toggleAnchor;
                final MutableState mutableState4 = $flatItems$delegate;
                final ToolFoldController toolFoldController = $toolFold;
                final Function1 function5 = $onOpenTerminalWithCommand;
                final MutableState mutableState5 = $retrySheetSnapshot$delegate;
                final State state2 = $isStreaming$delegate;
                final MutableState mutableState6 = $deleteFromHereTargetId$delegate;
                final MutableState mutableState7 = $compactAboveTargetId$delegate;
                final FocusRequester focusRequester = $inputFocusRequester;
                final SelectionController selectionController = $selectionController;
                final MutableState mutableState8 = $callbackDetailBlock$delegate;
                final State state3 = $canResume$delegate;
                final State state4 = $revealedUsageIds$delegate;
                final FlatChatItem flatChatItem = item;
                ChatSearchHighlightsKt.ChatSearchRowScope(chatSearchController, key4, ComposableLambdaKt.rememberComposableLambda(-128040834, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer $composer4, int $changed3) throws NoWhenBranchMatchedException {
                        Function0 function0;
                        Function0 function6;
                        Function0 function7;
                        Function0 factory$iv$iv$iv2;
                        Function0 function8;
                        Function0 function9;
                        Function0 function10;
                        Function0 function11;
                        Function0 function12;
                        ComposerKt.sourceInformation($composer4, "C:ChatScreen.kt#6dln9g");
                        if (($changed3 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-128040834, $changed3, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:4951)");
                        }
                        FlatChatItem flatChatItem2 = flatChatItem;
                        if (flatChatItem2 instanceof FlatChatItem.UserBubble) {
                            $composer4.startReplaceGroup(-763151667);
                            ComposerKt.sourceInformation($composer4, "4966@305541L324,5021@309660L1276,5020@309555L55,4965@305473L25,4958@304987L5980");
                            ChatMessage message = ((FlatChatItem.UserBubble) flatChatItem).getMessage();
                            boolean precededByUser = ((FlatChatItem.UserBubble) flatChatItem).getPrecededByUser();
                            $composer4.startReplaceGroup(806716925);
                            ComposerKt.sourceInformation($composer4, "4976@306388L311");
                            if (ChatScreenKt.ChatScreen$lambda$33(state2)) {
                                function8 = null;
                            } else {
                                $composer4.startReplaceGroup(806717792);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv7 = $composer4.changedInstance(coroutineScope) | $composer4.changedInstance(function4) | $composer4.changed(function1) | $composer4.changedInstance(chatViewModel) | $composer4.changed(flatChatItem);
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                final Function1<Function0<Unit>, Unit> function13 = function1;
                                final Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function14 = function4;
                                final ChatViewModel chatViewModel2 = chatViewModel;
                                final FlatChatItem flatChatItem3 = flatChatItem;
                                Object value$iv7 = $composer4.rememberedValue();
                                if (invalid$iv7 || value$iv7 == Composer.Companion.getEmpty()) {
                                    value$iv7 = new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$1$1

                                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$1$1$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: ChatScreen.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                                        @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$1$1$1", f = "ChatScreen.kt", i = {}, l = {4979}, m = "invokeSuspend", n = {}, s = {})
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            AnonymousClass1(Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$tracedScrollToItem = function4;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new AnonymousClass1(this.$tracedScrollToItem, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object $result) {
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0:
                                                        ResultKt.throwOnFailure($result);
                                                        Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                                                        Integer numBoxInt = Boxing.boxInt(0);
                                                        Integer numBoxInt2 = Boxing.boxInt(0);
                                                        this.label = 1;
                                                        if (function4.invoke("RETRY-FROM-MSG", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        break;
                                                    case SendReturnMode.PREF_SEND /* 1 */:
                                                        ResultKt.throwOnFailure($result);
                                                        break;
                                                    default:
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m219invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m219invoke() {
                                            BuildersKt.launch$default(coroutineScope2, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(function14, null), 3, (Object) null);
                                            Function1<Function0<Unit>, Unit> function15 = function13;
                                            final ChatViewModel chatViewModel3 = chatViewModel2;
                                            final FlatChatItem flatChatItem4 = flatChatItem3;
                                            function15.invoke(new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$1$1.2
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m220invoke();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m220invoke() {
                                                    chatViewModel3.retryFromMessage(((FlatChatItem.UserBubble) flatChatItem4).getMessage().getId());
                                                }
                                            });
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv7);
                                }
                                function8 = (Function0) value$iv7;
                                $composer4.endReplaceGroup();
                            }
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(806744278);
                            ComposerKt.sourceInformation($composer4, "4988@307249L112");
                            if (ChatScreenKt.ChatScreen$lambda$33(state2)) {
                                function9 = null;
                            } else {
                                $composer4.startReplaceGroup(806745145);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv8 = $composer4.changed(flatChatItem);
                                final FlatChatItem flatChatItem4 = flatChatItem;
                                final MutableState<String> mutableState9 = mutableState6;
                                Object it$iv6 = $composer4.rememberedValue();
                                if (invalid$iv8 || it$iv6 == Composer.Companion.getEmpty()) {
                                    Object value$iv8 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$2$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m227invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m227invoke() {
                                            ChatScreenKt.ChatScreen$lambda$143(mutableState9, ((FlatChatItem.UserBubble) flatChatItem4).getMessage().getId());
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv8);
                                    it$iv6 = value$iv8;
                                }
                                function9 = (Function0) it$iv6;
                                $composer4.endReplaceGroup();
                            }
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(806763636);
                            ComposerKt.sourceInformation($composer4, "4996@307854L110");
                            if (ChatScreenKt.ChatScreen$lambda$33(state2)) {
                                function10 = null;
                            } else {
                                $composer4.startReplaceGroup(806764503);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv9 = $composer4.changed(flatChatItem);
                                final FlatChatItem flatChatItem5 = flatChatItem;
                                final MutableState<String> mutableState10 = mutableState7;
                                Object it$iv7 = $composer4.rememberedValue();
                                if (invalid$iv9 || it$iv7 == Composer.Companion.getEmpty()) {
                                    Object value$iv9 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$3$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m239invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m239invoke() {
                                            ChatScreenKt.ChatScreen$lambda$146(mutableState10, ((FlatChatItem.UserBubble) flatChatItem5).getMessage().getId());
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv9);
                                    it$iv7 = value$iv9;
                                }
                                $composer4.endReplaceGroup();
                                function10 = (Function0) it$iv7;
                            }
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(806782058);
                            ComposerKt.sourceInformation($composer4, "5004@308440L555");
                            if (ChatScreenKt.ChatScreen$lambda$33(state2) || ((FlatChatItem.UserBubble) flatChatItem).getMessage().isQueued()) {
                                function11 = null;
                            } else {
                                $composer4.startReplaceGroup(806783700);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv10 = $composer4.changedInstance(chatViewModel) | $composer4.changed(flatChatItem) | $composer4.changedInstance(coroutineScope) | $composer4.changedInstance(function4);
                                final ChatViewModel chatViewModel3 = chatViewModel;
                                final FlatChatItem flatChatItem6 = flatChatItem;
                                final CoroutineScope coroutineScope3 = coroutineScope;
                                final FocusRequester focusRequester2 = focusRequester;
                                final Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function15 = function4;
                                Object it$iv8 = $composer4.rememberedValue();
                                if (invalid$iv10 || it$iv8 == Composer.Companion.getEmpty()) {
                                    Object value$iv10 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$4$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m243invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m243invoke() {
                                            String prefill = chatViewModel3.editMessage(((FlatChatItem.UserBubble) flatChatItem6).getMessage().getId());
                                            if (prefill != null) {
                                                chatViewModel3.setInputText(prefill);
                                                BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(function15, null), 3, (Object) null);
                                                FocusRequester.requestFocus-3ESFkO8$default(focusRequester2, 0, 1, (Object) null);
                                            }
                                        }

                                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$4$1$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: ChatScreen.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                                        @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$4$1$1", f = "ChatScreen.kt", i = {}, l = {5010}, m = "invokeSuspend", n = {}, s = {})
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            AnonymousClass1(Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$tracedScrollToItem = function4;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new AnonymousClass1(this.$tracedScrollToItem, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object $result) {
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0:
                                                        ResultKt.throwOnFailure($result);
                                                        Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                                                        Integer numBoxInt = Boxing.boxInt(0);
                                                        Integer numBoxInt2 = Boxing.boxInt(0);
                                                        this.label = 1;
                                                        if (function4.invoke("EDIT-MSG", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        break;
                                                    case SendReturnMode.PREF_SEND /* 1 */:
                                                        ResultKt.throwOnFailure($result);
                                                        break;
                                                    default:
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv10);
                                    it$iv8 = value$iv10;
                                }
                                $composer4.endReplaceGroup();
                                function11 = (Function0) it$iv8;
                            }
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(806802617);
                            ComposerKt.sourceInformation($composer4, "5015@309108L67");
                            if (((FlatChatItem.UserBubble) flatChatItem).getMessage().isQueued()) {
                                $composer4.startReplaceGroup(806804588);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv11 = $composer4.changed(function1) | $composer4.changedInstance(chatViewModel) | $composer4.changed(flatChatItem);
                                final Function1<Function0<Unit>, Unit> function16 = function1;
                                final ChatViewModel chatViewModel4 = chatViewModel;
                                final FlatChatItem flatChatItem7 = flatChatItem;
                                Object it$iv9 = $composer4.rememberedValue();
                                if (invalid$iv11 || it$iv9 == Composer.Companion.getEmpty()) {
                                    Object value$iv11 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$5$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m244invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m244invoke() {
                                            Function1<Function0<Unit>, Unit> function17 = function16;
                                            final ChatViewModel chatViewModel5 = chatViewModel4;
                                            final FlatChatItem flatChatItem8 = flatChatItem7;
                                            function17.invoke(new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$5$1.1
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m245invoke();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m245invoke() {
                                                    chatViewModel5.withdrawQueuedMessage(((FlatChatItem.UserBubble) flatChatItem8).getMessage().getId());
                                                }
                                            });
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv11);
                                    it$iv9 = value$iv11;
                                }
                                $composer4.endReplaceGroup();
                                function12 = (Function0) it$iv9;
                            } else {
                                function12 = null;
                            }
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(806690701);
                            ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                            boolean invalid$iv12 = $composer4.changedInstance(context2) | $composer4.changed(flatChatItem);
                            final Context context3 = context2;
                            final FlatChatItem flatChatItem8 = flatChatItem;
                            Object it$iv10 = $composer4.rememberedValue();
                            if (invalid$iv12 || it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv12 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$6$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m246invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m246invoke() {
                                        Object systemService = context3.getSystemService("clipboard");
                                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                                        ClipboardManager clipboard = (ClipboardManager) systemService;
                                        clipboard.setPrimaryClip(ClipData.newPlainText("message", ((FlatChatItem.UserBubble) flatChatItem8).getMessage().getContent()));
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv12);
                                it$iv10 = value$iv12;
                            }
                            Function0 function17 = (Function0) it$iv10;
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(806823461);
                            ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                            boolean invalid$iv13 = $composer4.changed(function2);
                            final Function1<FileItem, Unit> function18 = function2;
                            Object it$iv11 = $composer4.rememberedValue();
                            if (invalid$iv13 || it$iv11 == Composer.Companion.getEmpty()) {
                                Object value$iv13 = (Function2) new Function2<Uri, String, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$7$1
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Uri) p1, (String) p2);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Uri uri, String name) {
                                        Intrinsics.checkNotNullParameter(uri, "uri");
                                        Intrinsics.checkNotNullParameter(name, "name");
                                        String it3 = uri.getPath();
                                        File file = it3 != null ? new File(it3) : null;
                                        if (file != null && file.exists()) {
                                            function18.invoke(new FileItem(file, name, false, false, file.length(), file.lastModified()));
                                        }
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv13);
                                it$iv11 = value$iv13;
                            }
                            Function2 function19 = (Function2) it$iv11;
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(806818880);
                            ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                            boolean invalid$iv14 = $composer4.changed(function3) | $composer4.changed(flatChatItem);
                            final Function1<String, Unit> function20 = function3;
                            final FlatChatItem flatChatItem9 = flatChatItem;
                            Object value$iv14 = $composer4.rememberedValue();
                            if (invalid$iv14 || value$iv14 == Composer.Companion.getEmpty()) {
                                value$iv14 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$8$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m247invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m247invoke() {
                                        function20.invoke(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.UserBubble) flatChatItem9).getMessage().getId()));
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv14);
                            }
                            Function0 function21 = (Function0) value$iv14;
                            $composer4.endReplaceGroup();
                            $composer4.startReplaceGroup(806688226);
                            ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                            boolean invalid$iv15 = $composer4.changed(chatSearchController2);
                            final ChatSearchController chatSearchController3 = chatSearchController2;
                            Object it$iv12 = $composer4.rememberedValue();
                            if (invalid$iv15 || it$iv12 == Composer.Companion.getEmpty()) {
                                Object value$iv15 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$9$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m248invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m248invoke() {
                                        ChatSearchController.activate$default(chatSearchController3, (String) null, 1, (Object) null);
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv15);
                                it$iv12 = value$iv15;
                            }
                            $composer4.endReplaceGroup();
                            ChatUserMessageUIKt.UserMessageBubble(message, precededByUser, function17, function8, function11, function9, function10, function12, function19, function21, (Function0) it$iv12, $composer4, 0, 0, 0);
                            $composer4.endReplaceGroup();
                        } else {
                            if (flatChatItem2 instanceof FlatChatItem.AssistantHeader) {
                                $composer4.startReplaceGroup(806868884);
                                ComposerKt.sourceInformation($composer4, "5043@311118L43");
                                ChatAssistantMessageUIKt.AssistantHeader(omegaChatHooks != null, $composer4, 0, 0);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantText) {
                                $composer4.startReplaceGroup(806874339);
                                ComposerKt.sourceInformation($composer4, "5044@311276L1589,5044@311239L1626");
                                Integer num = map.get(((FlatChatItem.AssistantText) flatChatItem).getKey());
                                final FlatChatItem flatChatItem10 = flatChatItem;
                                final SelectionController selectionController2 = selectionController;
                                OmegaOpenBotKt.OmegaReplyBubble(num, ComposableLambdaKt.rememberComposableLambda(1468200897, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1.10
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer5, int $changed4) {
                                        ComposerKt.sourceInformation($composer5, "C5048@311520L1343,5044@311278L1585:ChatScreen.kt#6dln9g");
                                        if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1468200897, $changed4, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5044)");
                                            }
                                            String messageId = ((FlatChatItem.AssistantText) flatChatItem10).getMessageId();
                                            String str4 = "text:" + ((FlatChatItem.AssistantText) flatChatItem10).getBlock().getId();
                                            String messageMarkdown = ((FlatChatItem.AssistantText) flatChatItem10).getMessageMarkdown();
                                            final FlatChatItem flatChatItem11 = flatChatItem10;
                                            final SelectionController selectionController3 = selectionController2;
                                            ChatAssistantMessageUIKt.BoundsTrackedBlock(messageId, str4, messageMarkdown, ComposableLambdaKt.rememberComposableLambda(-1708228055, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.10.1
                                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                    invoke((Composer) p1, ((Number) p2).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer $composer6, int $changed5) {
                                                    ComposerKt.sourceInformation($composer6, "C5056@312093L740,5052@311815L1018:ChatScreen.kt#6dln9g");
                                                    if (($changed5 & 3) != 2 || !$composer6.getSkipping()) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-1708228055, $changed5, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5052)");
                                                        }
                                                        String content = ((FlatChatItem.AssistantText) flatChatItem11).getBlock().getContent();
                                                        boolean isStreaming = ((FlatChatItem.AssistantText) flatChatItem11).getIsStreaming();
                                                        String str5 = "text:" + ((FlatChatItem.AssistantText) flatChatItem11).getMessageId() + ":" + ((FlatChatItem.AssistantText) flatChatItem11).getBlock().getId();
                                                        final SelectionController selectionController4 = selectionController3;
                                                        final FlatChatItem flatChatItem12 = flatChatItem11;
                                                        LargeContentGuardKt.LargeContentGuard(content, isStreaming, str5, ComposableLambdaKt.rememberComposableLambda(-2005778782, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.10.1.1
                                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(Composer $composer7, int $changed6) {
                                                                ComposerKt.sourceInformation($composer7, "C5057@312142L161,5057@312131L172,5060@312340L459:ChatScreen.kt#6dln9g");
                                                                if (($changed6 & 3) == 2 && $composer7.getSkipping()) {
                                                                    $composer7.skipToGroupEnd();
                                                                    return;
                                                                }
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(-2005778782, $changed6, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5057)");
                                                                }
                                                                $composer7.startReplaceGroup(1866459655);
                                                                ComposerKt.sourceInformation($composer7, "CC(remember):ChatScreen.kt#9igjgp");
                                                                boolean invalid$iv16 = $composer7.changedInstance(selectionController4) | $composer7.changed(flatChatItem12);
                                                                final SelectionController selectionController5 = selectionController4;
                                                                final FlatChatItem flatChatItem13 = flatChatItem12;
                                                                Object it$iv13 = $composer7.rememberedValue();
                                                                if (invalid$iv16 || it$iv13 == Composer.Companion.getEmpty()) {
                                                                    Object value$iv16 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$10$1$1$1$1
                                                                        public /* bridge */ /* synthetic */ Object invoke() {
                                                                            m221invoke();
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                        public final void m221invoke() {
                                                                            selectionController5.rememberMessageMarkdown(((FlatChatItem.AssistantText) flatChatItem13).getMessageId(), ((FlatChatItem.AssistantText) flatChatItem13).getMessageMarkdown());
                                                                        }
                                                                    };
                                                                    $composer7.updateRememberedValue(value$iv16);
                                                                    it$iv13 = value$iv16;
                                                                }
                                                                $composer7.endReplaceGroup();
                                                                EffectsKt.SideEffect((Function0) it$iv13, $composer7, 0);
                                                                StreamingMarkdownTextKt.StreamingMarkdownText(((FlatChatItem.AssistantText) flatChatItem12).getBlock().getContent(), ((FlatChatItem.AssistantText) flatChatItem12).getIsStreaming(), null, new TextShardId(((FlatChatItem.AssistantText) flatChatItem12).getMessageId(), "text:" + ((FlatChatItem.AssistantText) flatChatItem12).getBlock().getId()), $composer7, 0, 4);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                }
                                                            }
                                                        }, $composer6, 54), $composer6, 3072);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    $composer6.skipToGroupEnd();
                                                }
                                            }, $composer5, 54), $composer5, 3072);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 48);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantMarkdownBlock) {
                                $composer4.startReplaceGroup(806929456);
                                ComposerKt.sourceInformation($composer4, "5070@312989L1890,5070@312952L1927");
                                Integer num2 = map.get(((FlatChatItem.AssistantMarkdownBlock) flatChatItem).getKey());
                                final FlatChatItem flatChatItem11 = flatChatItem;
                                final SelectionController selectionController3 = selectionController;
                                OmegaOpenBotKt.OmegaReplyBubble(num2, ComposableLambdaKt.rememberComposableLambda(1449503328, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1.11
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer5, int $changed4) {
                                        ComposerKt.sourceInformation($composer5, "C5074@313260L1617,5070@312991L1886:ChatScreen.kt#6dln9g");
                                        if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1449503328, $changed4, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5070)");
                                            }
                                            String messageId = ((FlatChatItem.AssistantMarkdownBlock) flatChatItem11).getMessageId();
                                            String str4 = "mdblock:" + ((FlatChatItem.AssistantMarkdownBlock) flatChatItem11).getParentBlockId() + ":" + ((FlatChatItem.AssistantMarkdownBlock) flatChatItem11).getBlockIndex();
                                            String messageMarkdown = ((FlatChatItem.AssistantMarkdownBlock) flatChatItem11).getMessageMarkdown();
                                            final FlatChatItem flatChatItem12 = flatChatItem11;
                                            final SelectionController selectionController4 = selectionController3;
                                            ChatAssistantMessageUIKt.BoundsTrackedBlock(messageId, str4, messageMarkdown, ComposableLambdaKt.rememberComposableLambda(-1726925624, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.11.1
                                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                    invoke((Composer) p1, ((Number) p2).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer $composer6, int $changed5) {
                                                    ComposerKt.sourceInformation($composer6, "C5081@313727L1120,5077@313454L1393:ChatScreen.kt#6dln9g");
                                                    if (($changed5 & 3) != 2 || !$composer6.getSkipping()) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-1726925624, $changed5, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5077)");
                                                        }
                                                        String messageId2 = ((FlatChatItem.AssistantMarkdownBlock) flatChatItem12).getMessageId();
                                                        boolean inFinalTextBlock = ((FlatChatItem.AssistantMarkdownBlock) flatChatItem12).getInFinalTextBlock();
                                                        boolean isLastBlockOfMessage = ((FlatChatItem.AssistantMarkdownBlock) flatChatItem12).getIsLastBlockOfMessage();
                                                        final FlatChatItem flatChatItem13 = flatChatItem12;
                                                        final SelectionController selectionController5 = selectionController4;
                                                        UsageTapBandKt.UsageTapBandRowScope(messageId2, inFinalTextBlock, isLastBlockOfMessage, ComposableLambdaKt.rememberComposableLambda(-1532476055, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.11.1.1
                                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(Composer $composer7, int $changed6) {
                                                                ComposerKt.sourceInformation($composer7, "C5086@314060L753,5082@313761L1052:ChatScreen.kt#6dln9g");
                                                                if (($changed6 & 3) != 2 || !$composer7.getSkipping()) {
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventStart(-1532476055, $changed6, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5082)");
                                                                    }
                                                                    String rawText = ((FlatChatItem.AssistantMarkdownBlock) flatChatItem13).getRawText();
                                                                    boolean zIsStreaming = ((FlatChatItem.AssistantMarkdownBlock) flatChatItem13).isStreaming();
                                                                    String str5 = "mdblock:" + ((FlatChatItem.AssistantMarkdownBlock) flatChatItem13).getMessageId() + ":" + ((FlatChatItem.AssistantMarkdownBlock) flatChatItem13).getParentBlockId() + ":" + ((FlatChatItem.AssistantMarkdownBlock) flatChatItem13).getBlockIndex();
                                                                    final SelectionController selectionController6 = selectionController5;
                                                                    final FlatChatItem flatChatItem14 = flatChatItem13;
                                                                    LargeContentGuardKt.LargeContentGuard(rawText, zIsStreaming, str5, ComposableLambdaKt.rememberComposableLambda(-635220702, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.11.1.1.1
                                                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                            invoke((Composer) p1, ((Number) p2).intValue());
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        public final void invoke(Composer $composer8, int $changed7) {
                                                                            ComposerKt.sourceInformation($composer8, "C5087@314109L161,5087@314098L172,5090@314307L472:ChatScreen.kt#6dln9g");
                                                                            if (($changed7 & 3) == 2 && $composer8.getSkipping()) {
                                                                                $composer8.skipToGroupEnd();
                                                                                return;
                                                                            }
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventStart(-635220702, $changed7, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5087)");
                                                                            }
                                                                            $composer8.startReplaceGroup(-1143351066);
                                                                            ComposerKt.sourceInformation($composer8, "CC(remember):ChatScreen.kt#9igjgp");
                                                                            boolean invalid$iv16 = $composer8.changedInstance(selectionController6) | $composer8.changed(flatChatItem14);
                                                                            final SelectionController selectionController7 = selectionController6;
                                                                            final FlatChatItem flatChatItem15 = flatChatItem14;
                                                                            Object it$iv13 = $composer8.rememberedValue();
                                                                            if (invalid$iv16 || it$iv13 == Composer.Companion.getEmpty()) {
                                                                                Object value$iv16 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$11$1$1$1$1$1
                                                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                                                        m222invoke();
                                                                                        return Unit.INSTANCE;
                                                                                    }

                                                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                                    public final void m222invoke() {
                                                                                        selectionController7.rememberMessageMarkdown(((FlatChatItem.AssistantMarkdownBlock) flatChatItem15).getMessageId(), ((FlatChatItem.AssistantMarkdownBlock) flatChatItem15).getMessageMarkdown());
                                                                                    }
                                                                                };
                                                                                $composer8.updateRememberedValue(value$iv16);
                                                                                it$iv13 = value$iv16;
                                                                            }
                                                                            $composer8.endReplaceGroup();
                                                                            EffectsKt.SideEffect((Function0) it$iv13, $composer8, 0);
                                                                            StreamingMarkdownTextKt.MarkdownBlock(((FlatChatItem.AssistantMarkdownBlock) flatChatItem14).getRawText(), ((FlatChatItem.AssistantMarkdownBlock) flatChatItem14).isStreaming(), null, new TextShardId(((FlatChatItem.AssistantMarkdownBlock) flatChatItem14).getMessageId(), "mdblock:" + ((FlatChatItem.AssistantMarkdownBlock) flatChatItem14).getParentBlockId() + ":" + ((FlatChatItem.AssistantMarkdownBlock) flatChatItem14).getBlockIndex()), $composer8, 0, 4);
                                                                            if (ComposerKt.isTraceInProgress()) {
                                                                                ComposerKt.traceEventEnd();
                                                                            }
                                                                        }
                                                                    }, $composer7, 54), $composer7, 3072);
                                                                    if (ComposerKt.isTraceInProgress()) {
                                                                        ComposerKt.traceEventEnd();
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                $composer7.skipToGroupEnd();
                                                            }
                                                        }, $composer6, 54), $composer6, 3072);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    $composer6.skipToGroupEnd();
                                                }
                                            }, $composer5, 54), $composer5, 3072);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 48);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantThinking) {
                                $composer4.startReplaceGroup(-753014729);
                                ComposerKt.sourceInformation($composer4, "5122@316491L280");
                                ThinkingLevel messageThinkingLevel = ((FlatChatItem.AssistantThinking) flatChatItem).getMessageThinkingLevel();
                                if (messageThinkingLevel == null) {
                                    messageThinkingLevel = (ThinkingLevel) chatViewModel.getThinkingLevel().getValue();
                                }
                                ThinkingLevel effectiveLevel = messageThinkingLevel;
                                if (effectiveLevel.isEnabled()) {
                                    ChatAssistantMessageUIKt.ThinkingBlock(((FlatChatItem.AssistantThinking) flatChatItem).getBlock(), ((FlatChatItem.AssistantThinking) flatChatItem).isLastBlockOverall() && ((FlatChatItem.AssistantThinking) flatChatItem).getMessageIsStreaming(), ((FlatChatItem.AssistantThinking) flatChatItem).isLast(), $composer4, 0, 0);
                                }
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.ScheduledTaskCardItem) {
                                $composer4.startReplaceGroup(807059258);
                                ComposerKt.sourceInformation($composer4, "5131@317061L241");
                                ScheduledTaskCardKt.ScheduledTaskCard(((FlatChatItem.ScheduledTaskCardItem) flatChatItem).getMarker(), null, chatViewModel.getCurrentSessionId(), $composer4, 0, 2);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AgentCallbackCard) {
                                $composer4.startReplaceGroup(807073877);
                                ComposerKt.sourceInformation($composer4, "5139@317636L56,5137@317519L204");
                                AgentCallback callback = ((FlatChatItem.AgentCallbackCard) flatChatItem).getCallback();
                                $composer4.startReplaceGroup(807077473);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv16 = $composer4.changed(flatChatItem);
                                final FlatChatItem flatChatItem12 = flatChatItem;
                                final MutableState<AssistantBlock> mutableState11 = mutableState8;
                                Object it$iv13 = $composer4.rememberedValue();
                                if (invalid$iv16 || it$iv13 == Composer.Companion.getEmpty()) {
                                    Object value$iv16 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$12$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m223invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m223invoke() {
                                            mutableState11.setValue(HelperUiKt.syntheticBlock(((FlatChatItem.AgentCallbackCard) flatChatItem12).getCallback()));
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv16);
                                    it$iv13 = value$iv16;
                                }
                                $composer4.endReplaceGroup();
                                HelperUiKt.AgentCallbackCard(callback, (Function0) it$iv13, null, $composer4, 0, 4);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantToolGroup) {
                                $composer4.startReplaceGroup(807110741);
                                ComposerKt.sourceInformation($composer4, "5152@318687L281,5152@318668L300");
                                FlatChatItem.AssistantToolGroup assistantToolGroup = (FlatChatItem.AssistantToolGroup) flatChatItem;
                                $composer4.startReplaceGroup(807111330);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv17 = $composer4.changedInstance(chatToggleAnchor) | $composer4.changed(flatChatItem) | $composer4.changed(mutableState4) | $composer4.changedInstance(toolFoldController);
                                final ChatToggleAnchor chatToggleAnchor2 = chatToggleAnchor;
                                final FlatChatItem flatChatItem13 = flatChatItem;
                                final ToolFoldController toolFoldController2 = toolFoldController;
                                final MutableState<List<FlatChatItem>> mutableState12 = mutableState4;
                                Object it$iv14 = $composer4.rememberedValue();
                                if (invalid$iv17 || it$iv14 == Composer.Companion.getEmpty()) {
                                    Object value$iv17 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$13$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m224invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m224invoke() {
                                            chatToggleAnchor2.captureRow(((FlatChatItem.AssistantToolGroup) flatChatItem13).getKey(), ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$lambda$22(mutableState12));
                                            toolFoldController2.toggle(((FlatChatItem.AssistantToolGroup) flatChatItem13).getRunKey());
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv17);
                                    it$iv14 = value$iv17;
                                }
                                $composer4.endReplaceGroup();
                                ToolGroupRowKt.ToolGroupRow(assistantToolGroup, (Function0) it$iv14, $composer4, 0);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantToolUse) {
                                $composer4.startReplaceGroup(-748743208);
                                ComposerKt.sourceInformation($composer4, "");
                                if (Intrinsics.areEqual(((FlatChatItem.AssistantToolUse) flatChatItem).getBlock().getToolName(), UserAskPromptText.TOOL_NAME)) {
                                    $composer4.startReplaceGroup(-748912623);
                                    ComposerKt.sourceInformation($composer4, "5160@319389L286,5160@319319L356");
                                    ProvidedValue providedValueProvides = ToggleAnchorKt.getLocalChatToggleAnchor().provides(chatToggleAnchor);
                                    final FlatChatItem flatChatItem14 = flatChatItem;
                                    final ChatViewModel chatViewModel5 = chatViewModel;
                                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-888529901, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1.14
                                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                                            invoke((Composer) p1, ((Number) p2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                        public final void invoke(Composer $composer5, int $changed4) throws NoWhenBranchMatchedException {
                                            ComposerKt.sourceInformation($composer5, "C5161@319452L189,5161@319427L214:ChatScreen.kt#6dln9g");
                                            if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-888529901, $changed4, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5161)");
                                                }
                                                AssistantBlock block = ((FlatChatItem.AssistantToolUse) flatChatItem14).getBlock();
                                                final FlatChatItem flatChatItem15 = flatChatItem14;
                                                final ChatViewModel chatViewModel6 = chatViewModel5;
                                                UserAskCardKt.UserAskBlock(block, ComposableLambdaKt.rememberComposableLambda(-1660065120, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.14.1
                                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                        invoke((Composer) p1, ((Number) p2).intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer $composer6, int $changed5) {
                                                        ComposerKt.sourceInformation($composer6, "C5162@319570L32,5162@319494L109:ChatScreen.kt#6dln9g");
                                                        if (($changed5 & 3) == 2 && $composer6.getSkipping()) {
                                                            $composer6.skipToGroupEnd();
                                                            return;
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-1660065120, $changed5, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5162)");
                                                        }
                                                        AssistantBlock block2 = ((FlatChatItem.AssistantToolUse) flatChatItem15).getBlock();
                                                        List<AssistantBlock> allToolBlocks = ((FlatChatItem.AssistantToolUse) flatChatItem15).getAllToolBlocks();
                                                        $composer6.startReplaceGroup(1841580679);
                                                        ComposerKt.sourceInformation($composer6, "CC(remember):ChatScreen.kt#9igjgp");
                                                        boolean invalid$iv18 = $composer6.changedInstance(chatViewModel6);
                                                        final ChatViewModel chatViewModel7 = chatViewModel6;
                                                        Object it$iv15 = $composer6.rememberedValue();
                                                        if (invalid$iv18 || it$iv15 == Composer.Companion.getEmpty()) {
                                                            Object value$iv18 = (Function1) new Function1<String, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$14$1$1$1
                                                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                                                    invoke((String) p1);
                                                                    return Unit.INSTANCE;
                                                                }

                                                                public final void invoke(String it3) {
                                                                    Intrinsics.checkNotNullParameter(it3, "it");
                                                                    ChatViewModelUiStateExtKt.openToolDetail(chatViewModel7, it3);
                                                                }
                                                            };
                                                            $composer6.updateRememberedValue(value$iv18);
                                                            it$iv15 = value$iv18;
                                                        }
                                                        $composer6.endReplaceGroup();
                                                        ChatAssistantMessageUIKt.ToolCallPill(block2, allToolBlocks, null, null, null, (Function1) it$iv15, null, null, null, 0, $composer6, 0, 988);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                        }
                                                    }
                                                }, $composer5, 54), $composer5, 48);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer5.skipToGroupEnd();
                                        }
                                    }, $composer4, 54), $composer4, ProvidedValue.$stable | 48);
                                    $composer4.endReplaceGroup();
                                } else if (OmegaImageGenKt.isNoImageModelResult(((FlatChatItem.AssistantToolUse) flatChatItem).getBlock().getToolName(), ((FlatChatItem.AssistantToolUse) flatChatItem).getBlock().getContent())) {
                                    $composer4.startReplaceGroup(-748248913);
                                    ComposerKt.sourceInformation($composer4, "5167@319958L264");
                                    FlatChatItem flatChatItem15 = flatChatItem;
                                    final ChatViewModel chatViewModel6 = chatViewModel;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Modifier modifier$iv2 = Modifier.Companion;
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv2 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                                    CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                                    Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer4.startReusableNode();
                                    if ($composer4.getInserting()) {
                                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                                        $composer4.createNode(factory$iv$iv$iv2);
                                    } else {
                                        factory$iv$iv$iv2 = factory$iv$iv$iv3;
                                        $composer4.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                                    }
                                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                    int i4 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 270413026, "C5168@320079L32,5168@320003L109,5169@320165L23:ChatScreen.kt#6dln9g");
                                    FlatChatItem.AssistantToolUse assistantToolUse = (FlatChatItem.AssistantToolUse) flatChatItem15;
                                    AssistantBlock block = assistantToolUse.getBlock();
                                    List<AssistantBlock> allToolBlocks = assistantToolUse.getAllToolBlocks();
                                    $composer4.startReplaceGroup(285819944);
                                    ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                    boolean invalid$iv18 = $composer4.changedInstance(chatViewModel6);
                                    Object it$iv15 = $composer4.rememberedValue();
                                    if (invalid$iv18 || it$iv15 == Composer.Companion.getEmpty()) {
                                        Object value$iv18 = (Function1) new Function1<String, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$15$1$1
                                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                                invoke((String) p1);
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(String it3) {
                                                Intrinsics.checkNotNullParameter(it3, "it");
                                                ChatViewModelUiStateExtKt.openToolDetail(chatViewModel6, it3);
                                            }
                                        };
                                        $composer4.updateRememberedValue(value$iv18);
                                        it$iv15 = value$iv18;
                                    }
                                    $composer4.endReplaceGroup();
                                    ChatAssistantMessageUIKt.ToolCallPill(block, allToolBlocks, null, null, null, (Function1) it$iv15, null, null, null, 0, $composer4, 0, 988);
                                    OmegaImageGenKt.OmegaImageModelNotice((Modifier) null, $composer4, 0, 1);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endReplaceGroup();
                                } else {
                                    $composer4.startReplaceGroup(-747761252);
                                    ComposerKt.sourceInformation($composer4, "5173@320412L32");
                                    boolean z2 = HelperRunner.INSTANCE.isSubAgentToolName(((FlatChatItem.AssistantToolUse) flatChatItem).getBlock().getToolName()) && HelperUiKt.helperControlSummary(((FlatChatItem.AssistantToolUse) flatChatItem).getBlock(), $composer4, 0) != null;
                                    $composer4.endReplaceGroup();
                                    if (z2) {
                                        $composer4.startReplaceGroup(-747569827);
                                        ComposerKt.sourceInformation($composer4, "5178@320702L32,5175@320517L252");
                                        AssistantBlock block2 = ((FlatChatItem.AssistantToolUse) flatChatItem).getBlock();
                                        List<AssistantBlock> allToolBlocks2 = ((FlatChatItem.AssistantToolUse) flatChatItem).getAllToolBlocks();
                                        $composer4.startReplaceGroup(807175561);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv19 = $composer4.changedInstance(chatViewModel);
                                        final ChatViewModel chatViewModel7 = chatViewModel;
                                        Object it$iv16 = $composer4.rememberedValue();
                                        if (invalid$iv19 || it$iv16 == Composer.Companion.getEmpty()) {
                                            Object value$iv19 = (Function1) new Function1<String, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$16$1
                                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                                    invoke((String) p1);
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(String it3) {
                                                    Intrinsics.checkNotNullParameter(it3, "it");
                                                    ChatViewModelUiStateExtKt.openToolDetail(chatViewModel7, it3);
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv19);
                                            it$iv16 = value$iv19;
                                        }
                                        $composer4.endReplaceGroup();
                                        ChatAssistantMessageUIKt.ToolCallPill(block2, allToolBlocks2, null, null, null, (Function1) it$iv16, null, null, null, 0, $composer4, 0, 988);
                                        $composer4.endReplaceGroup();
                                    } else if (HelperRunner.INSTANCE.isSubAgentToolName(((FlatChatItem.AssistantToolUse) flatChatItem).getBlock().getToolName())) {
                                        $composer4.startReplaceGroup(807184988);
                                        ComposerKt.sourceInformation($composer4, "5182@321008L32,5185@321254L684,5198@322301L570,5213@323316L924,5180@320892L3379");
                                        AssistantBlock block3 = ((FlatChatItem.AssistantToolUse) flatChatItem).getBlock();
                                        $composer4.startReplaceGroup(807185353);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv20 = $composer4.changedInstance(chatViewModel);
                                        final ChatViewModel chatViewModel8 = chatViewModel;
                                        Object it$iv17 = $composer4.rememberedValue();
                                        if (invalid$iv20 || it$iv17 == Composer.Companion.getEmpty()) {
                                            Object value$iv20 = (Function1) new Function1<String, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$17$1
                                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                                    invoke((String) p1);
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(String it3) {
                                                    Intrinsics.checkNotNullParameter(it3, "it");
                                                    ChatViewModelUiStateExtKt.openToolDetail(chatViewModel8, it3);
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv20);
                                            it$iv17 = value$iv20;
                                        }
                                        Function1 function22 = (Function1) it$iv17;
                                        $composer4.endReplaceGroup();
                                        $composer4.startReplaceGroup(807193877);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv21 = $composer4.changed(flatChatItem) | $composer4.changedInstance(context2);
                                        final FlatChatItem flatChatItem16 = flatChatItem;
                                        final Context context4 = context2;
                                        Object it$iv18 = $composer4.rememberedValue();
                                        if (invalid$iv21 || it$iv18 == Composer.Companion.getEmpty()) {
                                            Object value$iv21 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$18$1
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m225invoke();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m225invoke() {
                                                    String it3 = HelperRunner.INSTANCE.childSessionIdFrom(((FlatChatItem.AssistantToolUse) flatChatItem16).getBlock().getContent());
                                                    if (it3 != null) {
                                                        SubAgentRunDetailKt.stopSubAgentByUser(context4, it3, "user-stop-block");
                                                    }
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv21);
                                            it$iv18 = value$iv21;
                                        }
                                        Function0 function23 = (Function0) it$iv18;
                                        $composer4.endReplaceGroup();
                                        $composer4.startReplaceGroup(807227267);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv22 = $composer4.changedInstance(chatViewModel) | $composer4.changed(flatChatItem) | $composer4.changedInstance(context2);
                                        final ChatViewModel chatViewModel9 = chatViewModel;
                                        final FlatChatItem flatChatItem17 = flatChatItem;
                                        final Context context5 = context2;
                                        Object it$iv19 = $composer4.rememberedValue();
                                        if (invalid$iv22 || it$iv19 == Composer.Companion.getEmpty()) {
                                            Object value$iv22 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$19$1
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m226invoke();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m226invoke() {
                                                    boolean started = chatViewModel9.startNeverStartedDelegation(((FlatChatItem.AssistantToolUse) flatChatItem17).getBlock());
                                                    if (!started) {
                                                        Toast.makeText(context5, context5.getString(R.string.helper_start_failed), 0).show();
                                                    }
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv22);
                                            it$iv19 = value$iv22;
                                        }
                                        Function0 function24 = (Function0) it$iv19;
                                        $composer4.endReplaceGroup();
                                        $composer4.startReplaceGroup(807260101);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv23 = $composer4.changedInstance(chatViewModel) | $composer4.changed(flatChatItem) | $composer4.changedInstance(context2);
                                        final ChatViewModel chatViewModel10 = chatViewModel;
                                        final FlatChatItem flatChatItem18 = flatChatItem;
                                        final Context context6 = context2;
                                        Object it$iv20 = $composer4.rememberedValue();
                                        if (invalid$iv23 || it$iv20 == Composer.Companion.getEmpty()) {
                                            Object value$iv23 = (Function0) new Function0<Boolean>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$20$1

                                                /* JADX INFO: compiled from: ChatScreen.kt */
                                                @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                                                public /* synthetic */ class WhenMappings {
                                                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                                    static {
                                                        int[] iArr = new int[ChatViewModel.CardResume.values().length];
                                                        try {
                                                            iArr[ChatViewModel.CardResume.STARTED.ordinal()] = 1;
                                                        } catch (NoSuchFieldError e) {
                                                        }
                                                        try {
                                                            iArr[ChatViewModel.CardResume.QUEUED.ordinal()] = 2;
                                                        } catch (NoSuchFieldError e2) {
                                                        }
                                                        try {
                                                            iArr[ChatViewModel.CardResume.REFUSED.ordinal()] = 3;
                                                        } catch (NoSuchFieldError e3) {
                                                        }
                                                        $EnumSwitchMapping$0 = iArr;
                                                    }
                                                }

                                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                                                public final Boolean m228invoke() throws NoWhenBranchMatchedException {
                                                    Integer note;
                                                    ChatViewModel.CardResume outcome = chatViewModel10.resumeInterruptedFromCard(((FlatChatItem.AssistantToolUse) flatChatItem18).getBlock());
                                                    switch (WhenMappings.$EnumSwitchMapping$0[outcome.ordinal()]) {
                                                        case SendReturnMode.PREF_SEND /* 1 */:
                                                            note = null;
                                                            break;
                                                        case 2:
                                                            note = Integer.valueOf(R.string.helper_resume_queued);
                                                            break;
                                                        case 3:
                                                            note = Integer.valueOf(R.string.helper_resume_failed);
                                                            break;
                                                        default:
                                                            throw new NoWhenBranchMatchedException();
                                                    }
                                                    if (note != null) {
                                                        Context context7 = context6;
                                                        int it3 = note.intValue();
                                                        Toast.makeText(context7, context7.getString(it3), 0).show();
                                                    }
                                                    return Boolean.valueOf(outcome != ChatViewModel.CardResume.REFUSED);
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv23);
                                            it$iv20 = value$iv23;
                                        }
                                        $composer4.endReplaceGroup();
                                        HelperUiKt.HelperToolBlock(block3, function22, function23, function24, (Function0) it$iv20, null, $composer4, 0, 32);
                                        $composer4.endReplaceGroup();
                                    } else {
                                        $composer4.startReplaceGroup(-743703724);
                                        ComposerKt.sourceInformation($composer4, "5239@325198L37,5246@325738L32,5263@327024L713,5274@327842L25,5227@324277L3621");
                                        AssistantBlock block4 = ((FlatChatItem.AssistantToolUse) flatChatItem).getBlock();
                                        List<AssistantBlock> allToolBlocks3 = ((FlatChatItem.AssistantToolUse) flatChatItem).getAllToolBlocks();
                                        int repeatCount = ((FlatChatItem.AssistantToolUse) flatChatItem).getRepeatCount();
                                        $composer4.startReplaceGroup(807297717);
                                        ComposerKt.sourceInformation($composer4, "5231@324574L40");
                                        if (!((FlatChatItem.AssistantToolUse) flatChatItem).isLastCancelled() || ChatScreenKt.ChatScreen$lambda$33(state2) || ChatScreenKt.ChatScreen$lambda$38(state3)) {
                                            function6 = null;
                                        } else {
                                            $composer4.startReplaceGroup(807299473);
                                            ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                            boolean invalid$iv24 = $composer4.changed(function1) | $composer4.changedInstance(chatViewModel);
                                            final Function1<Function0<Unit>, Unit> function25 = function1;
                                            final ChatViewModel chatViewModel11 = chatViewModel;
                                            Object it$iv21 = $composer4.rememberedValue();
                                            if (invalid$iv24 || it$iv21 == Composer.Companion.getEmpty()) {
                                                Object value$iv24 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$21$1
                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                        m229invoke();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                    public final void m229invoke() {
                                                        Function1<Function0<Unit>, Unit> function26 = function25;
                                                        final ChatViewModel chatViewModel12 = chatViewModel11;
                                                        function26.invoke(new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$21$1.1
                                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                                m230invoke();
                                                                return Unit.INSTANCE;
                                                            }

                                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                            public final void m230invoke() {
                                                                chatViewModel12.retryLast();
                                                            }
                                                        });
                                                    }
                                                };
                                                $composer4.updateRememberedValue(value$iv24);
                                                it$iv21 = value$iv24;
                                            }
                                            $composer4.endReplaceGroup();
                                            function6 = (Function0) it$iv21;
                                        }
                                        $composer4.endReplaceGroup();
                                        $composer4.startReplaceGroup(807365135);
                                        ComposerKt.sourceInformation($composer4, "5257@326635L328");
                                        if (ChatScreenKt.ChatScreen$lambda$33(state2)) {
                                            function7 = null;
                                        } else {
                                            $composer4.startReplaceGroup(807365713);
                                            ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                            boolean invalid$iv25 = $composer4.changedInstance(coroutineScope) | $composer4.changedInstance(function4) | $composer4.changed(function1) | $composer4.changedInstance(chatViewModel) | $composer4.changed(flatChatItem);
                                            final CoroutineScope coroutineScope4 = coroutineScope;
                                            final Function1<Function0<Unit>, Unit> function26 = function1;
                                            final Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function27 = function4;
                                            final ChatViewModel chatViewModel12 = chatViewModel;
                                            final FlatChatItem flatChatItem19 = flatChatItem;
                                            Object value$iv25 = $composer4.rememberedValue();
                                            if (invalid$iv25 || value$iv25 == Composer.Companion.getEmpty()) {
                                                value$iv25 = new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$22$1

                                                    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$22$1$1, reason: invalid class name */
                                                    /* JADX INFO: compiled from: ChatScreen.kt */
                                                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                                                    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$22$1$1", f = "ChatScreen.kt", i = {}, l = {5260}, m = "invokeSuspend", n = {}, s = {})
                                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                        final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
                                                        int label;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        AnonymousClass1(Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super AnonymousClass1> continuation) {
                                                            super(2, continuation);
                                                            this.$tracedScrollToItem = function4;
                                                        }

                                                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                            return new AnonymousClass1(this.$tracedScrollToItem, continuation);
                                                        }

                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                                        }

                                                        public final Object invokeSuspend(Object $result) {
                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            switch (this.label) {
                                                                case 0:
                                                                    ResultKt.throwOnFailure($result);
                                                                    Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                                                                    Integer numBoxInt = Boxing.boxInt(0);
                                                                    Integer numBoxInt2 = Boxing.boxInt(0);
                                                                    this.label = 1;
                                                                    if (function4.invoke("RERUN-FROM-TOOL", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    break;
                                                                case SendReturnMode.PREF_SEND /* 1 */:
                                                                    ResultKt.throwOnFailure($result);
                                                                    break;
                                                                default:
                                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }

                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                        m231invoke();
                                                        return Unit.INSTANCE;
                                                    }

                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                    public final void m231invoke() {
                                                        BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(function27, null), 3, (Object) null);
                                                        Function1<Function0<Unit>, Unit> function28 = function26;
                                                        final ChatViewModel chatViewModel13 = chatViewModel12;
                                                        final FlatChatItem flatChatItem20 = flatChatItem19;
                                                        function28.invoke(new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$22$1.2
                                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                                m232invoke();
                                                                return Unit.INSTANCE;
                                                            }

                                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                            public final void m232invoke() {
                                                                chatViewModel13.rerunFromToolBlock(((FlatChatItem.AssistantToolUse) flatChatItem20).getMessageId(), ((FlatChatItem.AssistantToolUse) flatChatItem20).getBlock().getId());
                                                            }
                                                        });
                                                    }
                                                };
                                                $composer4.updateRememberedValue(value$iv25);
                                            }
                                            $composer4.endReplaceGroup();
                                            function7 = (Function0) value$iv25;
                                        }
                                        $composer4.endReplaceGroup();
                                        $composer4.startReplaceGroup(807319438);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv26 = $composer4.changedInstance(chatViewModel) | $composer4.changed(flatChatItem);
                                        final ChatViewModel chatViewModel13 = chatViewModel;
                                        final FlatChatItem flatChatItem20 = flatChatItem;
                                        Object it$iv22 = $composer4.rememberedValue();
                                        if (invalid$iv26 || it$iv22 == Composer.Companion.getEmpty()) {
                                            Object value$iv26 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$23$1
                                                public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
                                                    m233invoke();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m233invoke() throws Throwable {
                                                    chatViewModel13.stopTool(((FlatChatItem.AssistantToolUse) flatChatItem20).getBlock().getId());
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv26);
                                            it$iv22 = value$iv26;
                                        }
                                        Function0 function28 = (Function0) it$iv22;
                                        $composer4.endReplaceGroup();
                                        Function1<String, Unit> function29 = function5;
                                        $composer4.startReplaceGroup(807336713);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv27 = $composer4.changedInstance(chatViewModel);
                                        final ChatViewModel chatViewModel14 = chatViewModel;
                                        Object it$iv23 = $composer4.rememberedValue();
                                        if (invalid$iv27 || it$iv23 == Composer.Companion.getEmpty()) {
                                            Object value$iv27 = (Function1) new Function1<String, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$24$1
                                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                                    invoke((String) p1);
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(String it3) {
                                                    Intrinsics.checkNotNullParameter(it3, "it");
                                                    ChatViewModelUiStateExtKt.openToolDetail(chatViewModel14, it3);
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv27);
                                            it$iv23 = value$iv27;
                                        }
                                        Function1 function30 = (Function1) it$iv23;
                                        $composer4.endReplaceGroup();
                                        $composer4.startReplaceGroup(807378546);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv28 = $composer4.changed(flatChatItem) | $composer4.changedInstance(context2);
                                        final FlatChatItem flatChatItem21 = flatChatItem;
                                        final Context context7 = context2;
                                        Object it$iv24 = $composer4.rememberedValue();
                                        if (invalid$iv28 || it$iv24 == Composer.Companion.getEmpty()) {
                                            Object value$iv28 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$25$1
                                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                                public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
                                                    m234invoke();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m234invoke() throws NoWhenBranchMatchedException {
                                                    String text = ChatAssistantMessageUIKt.formatToolDetailsForClipboard(((FlatChatItem.AssistantToolUse) flatChatItem21).getBlock());
                                                    Object systemService = context7.getSystemService("clipboard");
                                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                                                    ClipboardManager cb = (ClipboardManager) systemService;
                                                    cb.setPrimaryClip(ClipData.newPlainText("tool", text));
                                                    Toast.makeText(context7, context7.getString(R.string.tool_longpress_copied_toast), 0).show();
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv28);
                                            it$iv24 = value$iv28;
                                        }
                                        Function0 function31 = (Function0) it$iv24;
                                        $composer4.endReplaceGroup();
                                        $composer4.startReplaceGroup(807404034);
                                        ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                        boolean invalid$iv29 = $composer4.changed(chatSearchController2);
                                        final ChatSearchController chatSearchController4 = chatSearchController2;
                                        Object it$iv25 = $composer4.rememberedValue();
                                        if (invalid$iv29 || it$iv25 == Composer.Companion.getEmpty()) {
                                            Object value$iv29 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$26$1
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m235invoke();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m235invoke() {
                                                    ChatSearchController.activate$default(chatSearchController4, (String) null, 1, (Object) null);
                                                }
                                            };
                                            $composer4.updateRememberedValue(value$iv29);
                                            it$iv25 = value$iv29;
                                        }
                                        $composer4.endReplaceGroup();
                                        ChatAssistantMessageUIKt.ToolCallPill(block4, allToolBlocks3, function6, function28, function29, function30, function7, function31, (Function0) it$iv25, repeatCount, $composer4, 0, 0);
                                        $composer4.endReplaceGroup();
                                    }
                                }
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantInfo) {
                                $composer4.startReplaceGroup(807408427);
                                ComposerKt.sourceInformation($composer4, "5276@327960L642");
                                AssistantBlock block5 = ((FlatChatItem.AssistantInfo) flatChatItem).getBlock();
                                $composer4.startReplaceGroup(807422718);
                                ComposerKt.sourceInformation($composer4, "5284@328498L29");
                                if (Intrinsics.areEqual(((FlatChatItem.AssistantInfo) flatChatItem).getBlock().getToolName(), "compact")) {
                                    $composer4.startReplaceGroup(807425030);
                                    ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                    boolean invalid$iv30 = $composer4.changedInstance(chatViewModel);
                                    final ChatViewModel chatViewModel15 = chatViewModel;
                                    Object it$iv26 = $composer4.rememberedValue();
                                    if (invalid$iv30 || it$iv26 == Composer.Companion.getEmpty()) {
                                        Object value$iv30 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$27$1
                                            public /* bridge */ /* synthetic */ Object invoke() {
                                                m236invoke();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                            public final void m236invoke() {
                                                chatViewModel15.revertCompact();
                                            }
                                        };
                                        $composer4.updateRememberedValue(value$iv30);
                                        it$iv26 = value$iv30;
                                    }
                                    function0 = (Function0) it$iv26;
                                    $composer4.endReplaceGroup();
                                } else {
                                    function0 = null;
                                }
                                $composer4.endReplaceGroup();
                                ChatMiscViewsKt.FallbackInfoBlock(block5, function0, $composer4, 0, 0);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantTyping) {
                                $composer4.startReplaceGroup(-739442495);
                                ComposerKt.sourceInformation($composer4, "5290@328926L16,5294@329184L49,5291@328975L293");
                                State retryAttempt$delegate = SnapshotStateKt.collectAsState(chatViewModel.getAutoRetryAttempt(), (CoroutineContext) null, $composer4, 0, 1);
                                int iInvoke$lambda$25 = invoke$lambda$25(retryAttempt$delegate);
                                int autoRetryMax = chatViewModel.getAutoRetryMax();
                                $composer4.startReplaceGroup(807447002);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv31 = $composer4.changed(mutableState5) | $composer4.changedInstance(chatViewModel);
                                final ChatViewModel chatViewModel16 = chatViewModel;
                                final MutableState<List<RetryRecord>> mutableState13 = mutableState5;
                                Object it$iv27 = $composer4.rememberedValue();
                                if (invalid$iv31 || it$iv27 == Composer.Companion.getEmpty()) {
                                    Object value$iv31 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$28$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m237invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m237invoke() {
                                            mutableState13.setValue((List) chatViewModel16.getRetryLog().getValue());
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv31);
                                    it$iv27 = value$iv31;
                                }
                                $composer4.endReplaceGroup();
                                ChatIndicatorsKt.TypingIndicator(iInvoke$lambda$25, autoRetryMax, (Function0) it$iv27, $composer4, 0, 0);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantUsage) {
                                $composer4.startReplaceGroup(-738187181);
                                ComposerKt.sourceInformation($composer4, "5315@330678L39,5317@330825L528,5313@330563L790");
                                final String msgId = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$108$originalMessageId(((FlatChatItem.AssistantUsage) flatChatItem).getMessageId());
                                final boolean shown = ChatScreenKt.ChatScreen$lambda$31(state4).contains(msgId);
                                $composer4.startReplaceGroup(807494800);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv32 = $composer4.changedInstance(chatViewModel) | $composer4.changed(msgId);
                                final ChatViewModel chatViewModel17 = chatViewModel;
                                Object it$iv28 = $composer4.rememberedValue();
                                if (invalid$iv32 || it$iv28 == Composer.Companion.getEmpty()) {
                                    Object value$iv32 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$29$1
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m238invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m238invoke() {
                                            chatViewModel17.toggleUsageCapsule(msgId);
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv32);
                                    it$iv28 = value$iv32;
                                }
                                Function0 function32 = (Function0) it$iv28;
                                $composer4.endReplaceGroup();
                                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                final FlatChatItem flatChatItem22 = flatChatItem;
                                BlankTapGeometryKt.UsageCapsuleRow(shown, function32, modifierFillMaxWidth$default, ComposableLambdaKt.rememberComposableLambda(-1097196352, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1.30
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer5, int $changed4) {
                                        ComposerKt.sourceInformation($composer5, "C5322@331175L144,5318@330890L429:ChatScreen.kt#6dln9g");
                                        if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1097196352, $changed4, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5318)");
                                            }
                                            boolean z3 = shown;
                                            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                                            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                                            final FlatChatItem flatChatItem23 = flatChatItem22;
                                            AnimatedVisibilityKt.AnimatedVisibility(z3, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(29583256, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.30.1
                                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                                    invoke((AnimatedVisibilityScope) p1, (Composer) p2, ((Number) p3).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer6, int $changed5) {
                                                    Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
                                                    ComposerKt.sourceInformation($composer6, "C5323@331217L64:ChatScreen.kt#6dln9g");
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(29583256, $changed5, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5323)");
                                                    }
                                                    ChatAssistantMessageUIKt.UsageCapsule(((FlatChatItem.AssistantUsage) flatChatItem23).getUsage(), ((FlatChatItem.AssistantUsage) flatChatItem23).getCompletedAt(), $composer6, 0);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, $composer5, 54), $composer5, 200064, 18);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 3456, 0);
                                $composer4.endReplaceGroup();
                            } else if (flatChatItem2 instanceof FlatChatItem.AssistantError) {
                                $composer4.startReplaceGroup(807519697);
                                ComposerKt.sourceInformation($composer4, "5329@331559L216,5327@331446L360");
                                String error2 = ((FlatChatItem.AssistantError) flatChatItem).getError();
                                $composer4.startReplaceGroup(807523169);
                                ComposerKt.sourceInformation($composer4, "CC(remember):ChatScreen.kt#9igjgp");
                                boolean invalid$iv33 = $composer4.changedInstance(coroutineScope) | $composer4.changedInstance(function4) | $composer4.changed(function1) | $composer4.changedInstance(chatViewModel);
                                final CoroutineScope coroutineScope5 = coroutineScope;
                                final Function1<Function0<Unit>, Unit> function33 = function1;
                                final Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function34 = function4;
                                final ChatViewModel chatViewModel18 = chatViewModel;
                                Object it$iv29 = $composer4.rememberedValue();
                                if (invalid$iv33 || it$iv29 == Composer.Companion.getEmpty()) {
                                    Object value$iv33 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$31$1

                                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$31$1$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: ChatScreen.kt */
                                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                                        @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$31$1$1", f = "ChatScreen.kt", i = {}, l = {5331}, m = "invokeSuspend", n = {}, s = {})
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                            final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            AnonymousClass1(Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$tracedScrollToItem = function4;
                                            }

                                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                                return new AnonymousClass1(this.$tracedScrollToItem, continuation);
                                            }

                                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            public final Object invokeSuspend(Object $result) {
                                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0:
                                                        ResultKt.throwOnFailure($result);
                                                        Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                                                        Integer numBoxInt = Boxing.boxInt(0);
                                                        Integer numBoxInt2 = Boxing.boxInt(0);
                                                        this.label = 1;
                                                        if (function4.invoke("INLINE-RETRY-LAST", numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        break;
                                                    case SendReturnMode.PREF_SEND /* 1 */:
                                                        ResultKt.throwOnFailure($result);
                                                        break;
                                                    default:
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m240invoke();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m240invoke() {
                                            BuildersKt.launch$default(coroutineScope5, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(function34, null), 3, (Object) null);
                                            Function1<Function0<Unit>, Unit> function35 = function33;
                                            final ChatViewModel chatViewModel19 = chatViewModel18;
                                            function35.invoke(new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$31$1.2
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m241invoke();
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m241invoke() {
                                                    chatViewModel19.retryLast();
                                                }
                                            });
                                        }
                                    };
                                    $composer4.updateRememberedValue(value$iv33);
                                    it$iv29 = value$iv33;
                                }
                                $composer4.endReplaceGroup();
                                ChatAssistantMessageUIKt.InlineErrorBanner(error2, (Function0) it$iv29, $composer4, 0, 0);
                                $composer4.endReplaceGroup();
                            } else {
                                if (!(flatChatItem2 instanceof FlatChatItem.AssistantLegacyContent)) {
                                    $composer4.startReplaceGroup(806686518);
                                    $composer4.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                $composer4.startReplaceGroup(807534776);
                                ComposerKt.sourceInformation($composer4, "5338@332104L1420,5334@331877L1647");
                                String messageId = ((FlatChatItem.AssistantLegacyContent) flatChatItem).getMessageId();
                                String messageMarkdown = ((FlatChatItem.AssistantLegacyContent) flatChatItem).getMessageMarkdown();
                                final FlatChatItem flatChatItem23 = flatChatItem;
                                final SelectionController selectionController4 = selectionController;
                                ChatAssistantMessageUIKt.BoundsTrackedBlock(messageId, "legacy", messageMarkdown, ComposableLambdaKt.rememberComposableLambda(842129462, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1.32
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer5, int $changed4) {
                                        ComposerKt.sourceInformation($composer5, "C5342@332450L1044,5342@332358L1136:ChatScreen.kt#6dln9g");
                                        if (($changed4 & 3) != 2 || !$composer5.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(842129462, $changed4, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5342)");
                                            }
                                            String messageId2 = ((FlatChatItem.AssistantLegacyContent) flatChatItem23).getMessageId();
                                            final FlatChatItem flatChatItem24 = flatChatItem23;
                                            final SelectionController selectionController5 = selectionController4;
                                            UsageTapBandKt.UsageTapBandRowScope(messageId2, true, true, ComposableLambdaKt.rememberComposableLambda(-1640050315, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.32.1
                                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                    invoke((Composer) p1, ((Number) p2).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer $composer6, int $changed5) {
                                                    ComposerKt.sourceInformation($composer6, "C5347@332741L719,5343@332484L976:ChatScreen.kt#6dln9g");
                                                    if (($changed5 & 3) != 2 || !$composer6.getSkipping()) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-1640050315, $changed5, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5343)");
                                                        }
                                                        String content = ((FlatChatItem.AssistantLegacyContent) flatChatItem24).getContent();
                                                        boolean isStreaming = ((FlatChatItem.AssistantLegacyContent) flatChatItem24).getIsStreaming();
                                                        String str4 = "legacy:" + ((FlatChatItem.AssistantLegacyContent) flatChatItem24).getMessageId();
                                                        final SelectionController selectionController6 = selectionController5;
                                                        final FlatChatItem flatChatItem25 = flatChatItem24;
                                                        LargeContentGuardKt.LargeContentGuard(content, isStreaming, str4, ComposableLambdaKt.rememberComposableLambda(-1083508580, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt.ChatScreen.50.3.2.1.2.11.3.1.5.1.5.5.1.32.1.1
                                                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                                invoke((Composer) p1, ((Number) p2).intValue());
                                                                return Unit.INSTANCE;
                                                            }

                                                            public final void invoke(Composer $composer7, int $changed6) {
                                                                ComposerKt.sourceInformation($composer7, "C5348@332790L161,5348@332779L172,5351@332988L438:ChatScreen.kt#6dln9g");
                                                                if (($changed6 & 3) == 2 && $composer7.getSkipping()) {
                                                                    $composer7.skipToGroupEnd();
                                                                    return;
                                                                }
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventStart(-1083508580, $changed6, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5348)");
                                                                }
                                                                $composer7.startReplaceGroup(1867120391);
                                                                ComposerKt.sourceInformation($composer7, "CC(remember):ChatScreen.kt#9igjgp");
                                                                boolean invalid$iv34 = $composer7.changedInstance(selectionController6) | $composer7.changed(flatChatItem25);
                                                                final SelectionController selectionController7 = selectionController6;
                                                                final FlatChatItem flatChatItem26 = flatChatItem25;
                                                                Object it$iv30 = $composer7.rememberedValue();
                                                                if (invalid$iv34 || it$iv30 == Composer.Companion.getEmpty()) {
                                                                    Object value$iv34 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$5$5$1$32$1$1$1$1
                                                                        public /* bridge */ /* synthetic */ Object invoke() {
                                                                            m242invoke();
                                                                            return Unit.INSTANCE;
                                                                        }

                                                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                        public final void m242invoke() {
                                                                            selectionController7.rememberMessageMarkdown(((FlatChatItem.AssistantLegacyContent) flatChatItem26).getMessageId(), ((FlatChatItem.AssistantLegacyContent) flatChatItem26).getMessageMarkdown());
                                                                        }
                                                                    };
                                                                    $composer7.updateRememberedValue(value$iv34);
                                                                    it$iv30 = value$iv34;
                                                                }
                                                                $composer7.endReplaceGroup();
                                                                EffectsKt.SideEffect((Function0) it$iv30, $composer7, 0);
                                                                StreamingMarkdownTextKt.StreamingMarkdownText(((FlatChatItem.AssistantLegacyContent) flatChatItem25).getContent(), ((FlatChatItem.AssistantLegacyContent) flatChatItem25).getIsStreaming(), null, new TextShardId(((FlatChatItem.AssistantLegacyContent) flatChatItem25).getMessageId(), "legacy"), $composer7, 0, 4);
                                                                if (ComposerKt.isTraceInProgress()) {
                                                                    ComposerKt.traceEventEnd();
                                                                }
                                                            }
                                                        }, $composer6, 54), $composer6, 3072);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    $composer6.skipToGroupEnd();
                                                }
                                            }, $composer5, 54), $composer5, 3504);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer5.skipToGroupEnd();
                                    }
                                }, $composer4, 54), $composer4, 3120);
                                $composer4.endReplaceGroup();
                            }
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    private static final int invoke$lambda$25(State<Integer> state5) {
                        Object thisObj$iv = state5.getValue();
                        return ((Number) thisObj$iv).intValue();
                    }
                }, $composer3, 54), $composer3, 384);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        if (ChatScreenKt.ChatScreen$lambda$32($hasOlderMessages$delegate)) {
            $this$LazyColumn.item("__load_older_messages__", "load_older", ComposableLambdaKt.composableLambdaInstance(1037272563, true, new ChatScreenKt$ChatScreen$50$3$2$1$2$11$3$1$5$1$6($viewModel)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke$lambda$20$lambda$19$lambda$9(FlatChatItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke$lambda$20$lambda$19$lambda$10(FlatChatItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContentType();
    }
}
