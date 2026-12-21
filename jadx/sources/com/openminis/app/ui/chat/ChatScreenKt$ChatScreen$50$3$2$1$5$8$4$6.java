package com.openminis.app.ui.chat;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import com.omegabot.ui.OmegaChatHooks;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.speech.ReadAloudPlayer;
import com.openminis.app.speech.RecognitionState;
import com.openminis.app.speech.SpeechRecognitionManager;
import com.openminis.app.speech.VoiceOutputState;
import com.openminis.app.speech.correction.ConversationContext;
import com.openminis.app.speech.correction.ScreenContextBuilder;
import com.openminis.app.speech.correction.VoiceCorrection;
import com.openminis.app.ui.chat.voice.VoiceModePrefs;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ State<List<InputAttachment>> $attachments$delegate;
    final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $cameraPermissionLauncher;
    final /* synthetic */ float $chatInputFontScale;
    final /* synthetic */ Context $context;
    final /* synthetic */ State<ContextUsageHint> $contextUsageHint$delegate;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Function0<Boolean> $deferSendUntilVoiceFinished;
    final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $ensureMicPermissionFlow;
    final /* synthetic */ ManagedActivityResultLauncher<String[], List<Uri>> $filePickerLauncher;
    final /* synthetic */ List<SlashCommand> $filteredSlashCommands;
    final /* synthetic */ MutableState<TextFieldValue> $inputFieldValue$delegate;
    final /* synthetic */ FocusRequester $inputFocusRequester;
    final /* synthetic */ MutableState<Boolean> $inputFocused$delegate;
    final /* synthetic */ State<String> $inputText$delegate;
    final /* synthetic */ State<Boolean> $isStreaming$delegate;
    final /* synthetic */ MutableState<Long> $lastSendTimeMs$delegate;
    final /* synthetic */ Function0<Unit> $launchCamera;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> $mediaPickerLauncher;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ Function0<Unit> $noteSendForInputModePref;
    final /* synthetic */ OmegaChatHooks $omegaHooks;
    final /* synthetic */ Function1<String, Unit> $onEditProviderClick;
    final /* synthetic */ Function1<String, Unit> $performSendOrEnqueue;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ Function0<Unit> $releaseComposerAfterSend;
    final /* synthetic */ MutableState<Boolean> $showAttachMenu$delegate;
    final /* synthetic */ State<Boolean> $showMentionMenu$delegate;
    final /* synthetic */ State<Boolean> $showSlashMenu$delegate;
    final /* synthetic */ MutableState<Boolean> $showThinkingLevelSheet$delegate;
    final /* synthetic */ ColumnScope $this_Column;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    final /* synthetic */ VoiceScreenItemsHolder $voiceScreenItems;
    final /* synthetic */ MutableState<Boolean> $voiceUsedSinceClear$delegate;

    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StopConfirmPolicy.TapAction.values().length];
            try {
                iArr[StopConfirmPolicy.TapAction.CHOOSE_SCOPE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[StopConfirmPolicy.TapAction.CONFIRM_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[StopConfirmPolicy.TapAction.STOP_NOW.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6(ProviderRepository providerRepository, ChatViewModel chatViewModel, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Context context, LazyListState lazyListState, VoiceScreenItemsHolder voiceScreenItemsHolder, Function1<? super String, Unit> function2, ColumnScope columnScope, OmegaChatHooks omegaChatHooks, State<String> state, State<ContextUsageHint> state2, State<? extends List<ChatMessage>> state3, float f, Function0<Boolean> function0, State<? extends List<InputAttachment>> state4, Function0<Unit> function3, Function0<Unit> function4, CoroutineScope coroutineScope, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function5, FocusRequester focusRequester, State<Boolean> state5, List<SlashCommand> list, State<Boolean> state6, MutableState<TextFieldValue> mutableState, MutableState<Long> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, Function0<Unit> function6, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, ManagedActivityResultLauncher<PickVisualMediaRequest, List<Uri>> managedActivityResultLauncher2, ManagedActivityResultLauncher<String[], List<Uri>> managedActivityResultLauncher3, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, State<Boolean> state7, Function1<? super String, Unit> function7) {
        this.$providerRepository = providerRepository;
        this.$viewModel = chatViewModel;
        this.$ensureMicPermissionFlow = function1;
        this.$context = context;
        this.$listState = lazyListState;
        this.$voiceScreenItems = voiceScreenItemsHolder;
        this.$onEditProviderClick = function2;
        this.$this_Column = columnScope;
        this.$omegaHooks = omegaChatHooks;
        this.$inputText$delegate = state;
        this.$contextUsageHint$delegate = state2;
        this.$messages$delegate = state3;
        this.$chatInputFontScale = f;
        this.$deferSendUntilVoiceFinished = function0;
        this.$attachments$delegate = state4;
        this.$releaseComposerAfterSend = function3;
        this.$noteSendForInputModePref = function4;
        this.$coroutineScope = coroutineScope;
        this.$tracedScrollToItem = function5;
        this.$inputFocusRequester = focusRequester;
        this.$showSlashMenu$delegate = state5;
        this.$filteredSlashCommands = list;
        this.$showMentionMenu$delegate = state6;
        this.$inputFieldValue$delegate = mutableState;
        this.$lastSendTimeMs$delegate = mutableState2;
        this.$userScrolledAway$delegate = mutableState3;
        this.$inputFocused$delegate = mutableState4;
        this.$showAttachMenu$delegate = mutableState5;
        this.$launchCamera = function6;
        this.$cameraPermissionLauncher = managedActivityResultLauncher;
        this.$mediaPickerLauncher = managedActivityResultLauncher2;
        this.$filePickerLauncher = managedActivityResultLauncher3;
        this.$showThinkingLevelSheet$delegate = mutableState6;
        this.$voiceUsedSinceClear$delegate = mutableState7;
        this.$isStreaming$delegate = state7;
        this.$performSendOrEnqueue = function7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    private static final RecognitionState invoke$lambda$0(State<? extends RecognitionState> state) {
        Object thisObj$iv = state.getValue();
        return (RecognitionState) thisObj$iv;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r48v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final void invoke(androidx.compose.runtime.Composer r146, int r147) {
        /*
            Method dump skipped, instruction units count: 8172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6.invoke(androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(ChatViewModel $viewModel, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        $viewModel.setInputText(text);
        ChatViewModelSlashExtKt.updateSlashMenuState($viewModel, text);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationContext invoke$lambda$5$lambda$4(Context $context, ChatViewModel $viewModel, ScreenContextBuilder.Snapshot screen) {
        return VoiceCorrection.INSTANCE.buildConversationContext($context, (List) $viewModel.getMessages().getValue(), screen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScreenContextBuilder.Snapshot invoke$lambda$7$lambda$6(LazyListState $listState, VoiceScreenItemsHolder $voiceScreenItems) {
        return VoiceScreenContextKt.captureVoiceScreenSnapshot($listState, $voiceScreenItems.getItems(), true);
    }

    private static final List<Float> invoke$lambda$8(State<? extends List<Float>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final String invoke$lambda$9(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$40$lambda$14(MutableIntState $placeholderIndex$delegate) {
        IntState $this$getValue$iv = (IntState) $placeholderIndex$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState invoke$lambda$40$lambda$13$lambda$12() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState invoke$lambda$40$lambda$17$lambda$16() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    private static final boolean invoke$lambda$40$lambda$18(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void invoke$lambda$40$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$40$lambda$25$lambda$24(boolean $screenReaderEnabled, MutableIntState $placeholderIndex$delegate, MutableState $composerHasFocusedBefore$delegate, State $messages$delegate, State $contextUsageHint$delegate, boolean shouldRotate) {
        if (shouldRotate) {
            $placeholderIndex$delegate.setIntValue(ComposerPlaceholderRotation.INSTANCE.nextIndex(invoke$lambda$40$lambda$14($placeholderIndex$delegate), invoke$lambda$40$lambda$18($composerHasFocusedBefore$delegate), !ChatScreenKt.ChatScreen$lambda$28($messages$delegate).isEmpty(), $screenReaderEnabled, new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$$ExternalSyntheticLambda21
                public final Object invoke(Object obj) {
                    return Integer.valueOf(ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6.invoke$lambda$40$lambda$25$lambda$24$lambda$23(((Integer) obj).intValue()));
                }
            }, ComposerPlaceholderPool.INSTANCE.size(ChatScreenKt.ChatScreen$lambda$40($contextUsageHint$delegate))));
            invoke$lambda$40$lambda$19($composerHasFocusedBefore$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$40$lambda$25$lambda$24$lambda$23(int bound) {
        return Random.Default.nextInt(bound);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$40$lambda$27(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$40$lambda$29$lambda$28(Function0 $deferSendUntilVoiceFinished, ChatViewModel $viewModel, Function0 $releaseComposerAfterSend, Function0 $noteSendForInputModePref, CoroutineScope $coroutineScope, State $inputText$delegate, State $attachments$delegate, MutableState $lastSendTimeMs$delegate, MutableState $userScrolledAway$delegate, Function4 $tracedScrollToItem) {
        if (((Boolean) $deferSendUntilVoiceFinished.invoke()).booleanValue()) {
            return true;
        }
        if (StringsKt.isBlank(ChatScreenKt.ChatScreen$lambda$59($inputText$delegate)) && ChatScreenKt.ChatScreen$lambda$46($attachments$delegate).isEmpty()) {
            return false;
        }
        if (!$viewModel.tryExecuteInputAsSlashCommand(ChatScreenKt.ChatScreen$lambda$59($inputText$delegate))) {
            String toSend = ChatScreenKt.ChatScreen$lambda$59($inputText$delegate);
            ChatScreenKt.ChatScreen$lambda$72($lastSendTimeMs$delegate, System.currentTimeMillis());
            $viewModel.setInputText("");
            $releaseComposerAfterSend.invoke();
            $viewModel.sendMessage(toSend);
            $noteSendForInputModePref.invoke();
            ChatScreenKt.ChatScreen$lambda$203($userScrolledAway$delegate, false);
            BuildersKt.launch$default($coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$6$performEnterSend$1$1$1($tracedScrollToItem, null), 3, (Object) null);
            return true;
        }
        $viewModel.setInputText("");
        $releaseComposerAfterSend.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    public static final Unit invoke$lambda$40$lambda$39$lambda$38(Context $context, Function0 $performEnterSend, final ChatViewModel $viewModel, MutableState $lastSendTimeMs$delegate, MutableState $inputFieldValue$delegate, State $sendOnEnter$delegate, State $showMentionMenu$delegate, State $inputText$delegate, TextFieldValue tfv) {
        boolean addedNewline;
        Intrinsics.checkNotNullParameter(tfv, "tfv");
        long now = System.currentTimeMillis();
        if (now - ChatScreenKt.ChatScreen$lambda$71($lastSendTimeMs$delegate) < 300) {
            if (tfv.getText().length() > 0) {
                return Unit.INSTANCE;
            }
        }
        ChatScreenHelpersKt.captureSelectionReplacement($context, ChatScreenKt.ChatScreen$lambda$68($inputFieldValue$delegate), tfv);
        if (invoke$lambda$40$lambda$27($sendOnEnter$delegate) && !ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$126($showMentionMenu$delegate)) {
            String oldText = ChatScreenKt.ChatScreen$lambda$68($inputFieldValue$delegate).getText();
            String newText = tfv.getText();
            if (newText.length() == oldText.length() + 1) {
                String $this$count$iv = newText;
                int count$iv = 0;
                for (int i = 0; i < $this$count$iv.length(); i++) {
                    char element$iv = $this$count$iv.charAt(i);
                    char it = element$iv == '\n' ? (char) 1 : (char) 0;
                    if (it != 0) {
                        count$iv++;
                    }
                }
                String $this$count$iv2 = oldText;
                int count$iv2 = 0;
                for (int i2 = 0; i2 < $this$count$iv2.length(); i2++) {
                    char element$iv2 = $this$count$iv2.charAt(i2);
                    char it2 = element$iv2 == '\n' ? (char) 1 : (char) 0;
                    if (it2 != 0) {
                        count$iv2++;
                    }
                }
                if (count$iv == count$iv2 + 1) {
                    addedNewline = true;
                } else {
                    addedNewline = false;
                }
            } else {
                addedNewline = false;
            }
            if (addedNewline) {
                int caret = TextRange.getEnd-impl(tfv.getSelection-d9O1mEE());
                if ((1 <= caret && caret <= newText.length()) && newText.charAt(caret - 1) == '\n') {
                    $performEnterSend.invoke();
                    return Unit.INSTANCE;
                }
            }
        }
        TextFieldValue value = PastedTextBufferKt.foldLongPasteIfNeeded(ChatScreenKt.ChatScreen$lambda$68($inputFieldValue$delegate), tfv, new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6.invoke$lambda$40$lambda$39$lambda$38$lambda$37($viewModel, (String) obj);
            }
        });
        $inputFieldValue$delegate.setValue(value);
        if (!Intrinsics.areEqual(ChatScreenKt.ChatScreen$lambda$59($inputText$delegate), value.getText())) {
            $viewModel.setInputText(value.getText());
            ChatViewModelSlashExtKt.updateSlashMenuState($viewModel, value.getText());
        }
        ChatViewModelMentionExtKt.updateMentionMenuState($viewModel, value.getText(), TextRange.getEnd-impl(value.getSelection-d9O1mEE()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$lambda$40$lambda$39$lambda$38$lambda$37(ChatViewModel $viewModel, String pasted) {
        Intrinsics.checkNotNullParameter(pasted, "pasted");
        if (pasted.length() > 15000) {
            if ($viewModel.stashPastedTextAsFile(pasted) != null) {
                return "";
            }
            return $viewModel.stashPastedText(pasted);
        }
        return $viewModel.stashPastedText(pasted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$40$lambda$31$lambda$30(Function1 $onComposerVisit, ContextUsageHintLifecycle $usageLifecycle, MutableState $inputFocused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isFocused() && !ChatScreenKt.ChatScreen$lambda$93($inputFocused$delegate)) {
            $onComposerVisit.invoke(Boolean.valueOf($usageLifecycle.onFocusGained()));
        }
        ChatScreenKt.ChatScreen$lambda$94($inputFocused$delegate, it.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$40$lambda$34$lambda$33(Function0 $performEnterSend, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $performEnterSend.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$45$lambda$42$lambda$41(MutableState $showAttachMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$119($showAttachMenu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$45$lambda$44$lambda$43(MutableState $showAttachMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$119($showAttachMenu$delegate, false);
        return Unit.INSTANCE;
    }

    private static final ThinkingLevel invoke$lambda$115$lambda$46(State<? extends ThinkingLevel> state) {
        Object thisObj$iv = state.getValue();
        return (ThinkingLevel) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$48$lambda$47(ChatViewModel $viewModel, State $inputText$delegate) {
        if (((Boolean) $viewModel.getShowSlashMenu().getValue()).booleanValue()) {
            $viewModel.setInputText(ChatViewModelSlashExtKt.dismissSlashMenu($viewModel, ChatScreenKt.ChatScreen$lambda$59($inputText$delegate)));
        } else {
            $viewModel.setInputText(ChatViewModelSlashExtKt.showSlashMenuOverInput($viewModel, ChatScreenKt.ChatScreen$lambda$59($inputText$delegate)));
        }
        return Unit.INSTANCE;
    }

    private static final String invoke$lambda$115$lambda$49(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$51$lambda$50(ChatViewModel $viewModel) {
        $viewModel.cancelEdit();
        $viewModel.setInputText("");
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$115$lambda$52(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final RecognitionState invoke$lambda$115$lambda$53(State<? extends RecognitionState> state) {
        Object thisObj$iv = state.getValue();
        return (RecognitionState) thisObj$iv;
    }

    private static final Locale invoke$lambda$115$lambda$54(State<Locale> state) {
        Object thisObj$iv = state.getValue();
        return (Locale) thisObj$iv;
    }

    private static final boolean invoke$lambda$115$lambda$56(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void invoke$lambda$115$lambda$57(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$59$lambda$58(MutableState $showLangSheet$delegate) {
        invoke$lambda$115$lambda$57($showLangSheet$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$62$lambda$61(MutableState $showLangSheet$delegate) {
        invoke$lambda$115$lambda$57($showLangSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$64$lambda$63(Context $context, MutableState $voiceUsedSinceClear$delegate) {
        if (VoiceModePrefs.INSTANCE.isVoiceActive()) {
            if (SpeechRecognitionManager.INSTANCE.getState().getValue() != RecognitionState.IDLE) {
                SpeechRecognitionManager.INSTANCE.stopRecording();
            }
            VoiceModePrefs.INSTANCE.setVoiceActive(false);
            ComposerInputModePrefs.INSTANCE.save($context, false);
            ChatScreenKt.ChatScreen$lambda$75($voiceUsedSinceClear$delegate, false);
        } else {
            SpeechRecognitionManager.INSTANCE.clearDegradationAndRefresh();
            ChatScreenKt.ChatScreen$lambda$75($voiceUsedSinceClear$delegate, true);
            VoiceModePrefs.INSTANCE.setEnteredFromText(true);
            VoiceModePrefs.INSTANCE.setVoiceActive(true);
        }
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$115$lambda$67(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final boolean invoke$lambda$115$lambda$68(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult invoke$lambda$115$lambda$72$lambda$71(final ReadAloudPlayer $replyTts, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$invoke$lambda$115$lambda$72$lambda$71$$inlined$onDispose$1
            public void dispose() {
                $replyTts.shutdown();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$74$lambda$73(State $ttsEnabled$delegate, State $ttsMuted$delegate) {
        VoiceOutputState s = VoiceOutputState.INSTANCE;
        if (invoke$lambda$115$lambda$67($ttsEnabled$delegate) && !invoke$lambda$115$lambda$68($ttsMuted$delegate)) {
            s.setMuted(true);
        } else if (invoke$lambda$115$lambda$67($ttsEnabled$delegate) && invoke$lambda$115$lambda$68($ttsMuted$delegate)) {
            s.setEnabled(false);
        } else {
            s.setMuted(false);
            s.setEnabled(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$115$lambda$78(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$115$lambda$79(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$85$lambda$82$lambda$81(Function0 $triggerVoiceInput) {
        $triggerVoiceInput.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$85$lambda$84$lambda$83(MutableState $showLangSheet$delegate) {
        invoke$lambda$115$lambda$57($showLangSheet$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Set<String> invoke$lambda$115$lambda$86(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    private static final StopSummary invoke$lambda$115$lambda$88(MutableState<StopSummary> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (StopSummary) $this$getValue$iv.getValue();
    }

    private static final Long invoke$lambda$115$lambda$91(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Long) $this$getValue$iv.getValue();
    }

    private static final boolean invoke$lambda$115$lambda$94(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void invoke$lambda$115$lambda$95(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Long invoke$lambda$115$lambda$97(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Long) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit invoke$lambda$115$lambda$100$lambda$99(Context $context, ChatViewModel $viewModel, MutableState $stopChoiceTurn$delegate, MutableState $stopChoice$delegate, MutableState $confirmStopTurn$delegate, MutableState $confirmStop$delegate) throws Throwable {
        boolean confirmEnabled = AppearanceScreenKt.getAppearancePrefs($context).getBoolean(StopConfirmPolicy.SETTINGS_KEY, false);
        StopSummary summary = $viewModel.stopSummary();
        switch (WhenMappings.$EnumSwitchMapping$0[StopConfirmPolicy.INSTANCE.onTap(summary.getHasBackground(), confirmEnabled).ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                $stopChoiceTurn$delegate.setValue($viewModel.liveTurnToken());
                $stopChoice$delegate.setValue(summary);
                break;
            case 2:
                $confirmStopTurn$delegate.setValue($viewModel.liveTurnToken());
                invoke$lambda$115$lambda$95($confirmStop$delegate, true);
                break;
            case 3:
                $viewModel.stopByUser();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$102$lambda$101(MutableState $confirmStop$delegate) {
        invoke$lambda$115$lambda$95($confirmStop$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$104$lambda$103(ChatViewModel $viewModel, boolean $sessionBusy, MutableState $confirmStop$delegate, MutableState $confirmStopTurn$delegate) throws Throwable {
        invoke$lambda$115$lambda$95($confirmStop$delegate, false);
        if (StopConfirmPolicy.INSTANCE.confirmStillApplies(invoke$lambda$115$lambda$97($confirmStopTurn$delegate), $viewModel.liveTurnToken(), $sessionBusy)) {
            $viewModel.stopByUser();
        } else {
            AppLogger.INSTANCE.info("ChatScreen", "[StopConfirm] Stop tapped after the task ended; ignored");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$111$lambda$106$lambda$105(MutableState $stopChoice$delegate) {
        $stopChoice$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$111$lambda$108$lambda$107(ChatViewModel $viewModel, boolean $sessionBusy, MutableState $stopChoice$delegate, MutableState $stopChoiceTurn$delegate) throws Throwable {
        $stopChoice$delegate.setValue(null);
        if (StopConfirmPolicy.INSTANCE.confirmStillApplies(invoke$lambda$115$lambda$91($stopChoiceTurn$delegate), $viewModel.liveTurnToken(), $sessionBusy)) {
            $viewModel.stopCurrentToolOnly();
        } else {
            AppLogger.INSTANCE.info("ChatScreen", "[StopChoice] Stop Current Tool Only tapped after the turn ended; ignored");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$111$lambda$110$lambda$109(ChatViewModel $viewModel, MutableState $stopChoice$delegate) throws Throwable {
        $stopChoice$delegate.setValue(null);
        $viewModel.stopByUser();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$115$lambda$114$lambda$113$lambda$112(Function1 $performSendOrEnqueue, State $inputText$delegate) {
        $performSendOrEnqueue.invoke(ChatScreenKt.ChatScreen$lambda$59($inputText$delegate));
        return Unit.INSTANCE;
    }
}
