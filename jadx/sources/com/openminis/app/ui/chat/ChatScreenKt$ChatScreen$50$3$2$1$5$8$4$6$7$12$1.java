package com.openminis.app.ui.chat;

import android.util.Log;
import androidx.compose.runtime.MutableState;
import com.openminis.app.speech.ReadAloudPlayer;
import com.openminis.app.speech.ToolSpeech;
import com.openminis.app.ui.chat.voice.VoiceModePrefs;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$12$1", f = "ChatScreen.kt", i = {}, l = {7878}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$12$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $lastAssistantId;
    final /* synthetic */ boolean $readReplies;
    final /* synthetic */ ReadAloudPlayer $replyTts;
    final /* synthetic */ MutableState<Integer> $spokenUpTo$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$12$1(boolean z, String str, ChatViewModel chatViewModel, ReadAloudPlayer readAloudPlayer, MutableState<Integer> mutableState, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$12$1> continuation) {
        super(2, continuation);
        this.$readReplies = z;
        this.$lastAssistantId = str;
        this.$viewModel = chatViewModel;
        this.$replyTts = readAloudPlayer;
        this.$spokenUpTo$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$12$1(this.$readReplies, this.$lastAssistantId, this.$viewModel, this.$replyTts, this.$spokenUpTo$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$readReplies || this.$lastAssistantId == null) {
                    return Unit.INSTANCE;
                }
                int key = this.$lastAssistantId.hashCode();
                boolean alreadySeen = VoiceModePrefs.INSTANCE.getLastSpokenAssistantKey() == key;
                boolean liveAtEntry = ((Map) this.$viewModel.getStreamingById().getValue()).containsKey(this.$lastAssistantId);
                if (alreadySeen || (!((Boolean) this.$viewModel.isStreaming().getValue()).booleanValue() && !liveAtEntry)) {
                    Log.i("ReadReplies", "suppressed: alreadySeen=" + (alreadySeen) + " streamingNow=" + this.$viewModel.isStreaming().getValue() + " (history is never spoken)");
                    VoiceModePrefs.INSTANCE.setLastSpokenAssistantKey(key);
                    return Unit.INSTANCE;
                }
                VoiceModePrefs.INSTANCE.setLastSpokenAssistantKey(key);
                this.$replyTts.stop();
                final Ref.IntRef lastToolCount = new Ref.IntRef();
                Flow flowCombine = FlowKt.combine(this.$viewModel.getStreamingById(), this.$viewModel.isStreaming(), new AnonymousClass1(this.$lastAssistantId, null));
                final ReadAloudPlayer readAloudPlayer = this.$replyTts;
                final ChatViewModel chatViewModel = this.$viewModel;
                final String str = this.$lastAssistantId;
                final MutableState<Integer> mutableState = this.$spokenUpTo$delegate;
                this.label = 1;
                if (flowCombine.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$12$1.2
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((Triple<String, Boolean, ? extends List<AssistantBlock>>) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(Triple<String, Boolean, ? extends List<AssistantBlock>> triple, Continuation<? super Unit> continuation) {
                        String content;
                        Object element$iv;
                        String live = (String) triple.component1();
                        boolean streamingNow = ((Boolean) triple.component2()).booleanValue();
                        List toolBlocks = (List) triple.component3();
                        int toolCount = toolBlocks.size();
                        if (toolCount > lastToolCount.element) {
                            readAloudPlayer.flush();
                            for (int i = lastToolCount.element; i < toolCount; i++) {
                                AssistantBlock b = (AssistantBlock) CollectionsKt.getOrNull(toolBlocks, i);
                                if (b != null) {
                                    ReadAloudPlayer readAloudPlayer2 = readAloudPlayer;
                                    ToolSpeech toolSpeech = ToolSpeech.INSTANCE;
                                    String toolName = b.getToolName();
                                    String toolArgs = b.getToolArgs();
                                    String it = b.getToolTitle();
                                    if (StringsKt.isBlank(it)) {
                                        it = null;
                                    }
                                    readAloudPlayer2.speakQueued(toolSpeech.announcement(toolName, toolArgs, it));
                                }
                            }
                            lastToolCount.element = toolCount;
                        }
                        if (live == null) {
                            List $this$lastOrNull$iv = (List) chatViewModel.getMessages().getValue();
                            String str2 = str;
                            ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
                            do {
                                if (!iterator$iv.hasPrevious()) {
                                    element$iv = null;
                                    break;
                                }
                                element$iv = iterator$iv.previous();
                            } while (!Intrinsics.areEqual(((ChatMessage) element$iv).getId(), str2));
                            ChatMessage chatMessage = (ChatMessage) element$iv;
                            content = chatMessage != null ? chatMessage.getContent() : null;
                            if (content == null) {
                                return Unit.INSTANCE;
                            }
                        } else {
                            content = live;
                        }
                        String text = content;
                        if (text.length() > ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6.invoke$lambda$115$lambda$78(mutableState)) {
                            Log.i("ReadReplies", "feeding tts +" + (text.length() - ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6.invoke$lambda$115$lambda$78(mutableState)) + " chars (total=" + text.length() + ") live=" + (live != null) + " streaming=" + streamingNow);
                            ReadAloudPlayer readAloudPlayer3 = readAloudPlayer;
                            String strSubstring = text.substring(ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6.invoke$lambda$115$lambda$78(mutableState));
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            readAloudPlayer3.appendText(strSubstring);
                            ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6.invoke$lambda$115$lambda$79(mutableState, text.length());
                        }
                        if (!streamingNow && live == null) {
                            readAloudPlayer.flush();
                        }
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$12$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "", "", "Lcom/openminis/app/ui/chat/AssistantBlock;", "stream", "", "Lcom/openminis/app/ui/chat/StreamingDelta;", "streamingNow"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$6$7$12$1$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<Map<String, ? extends StreamingDelta>, Boolean, Continuation<? super Triple<? extends String, ? extends Boolean, ? extends List<? extends AssistantBlock>>>, Object> {
        final /* synthetic */ String $lastAssistantId;
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$lastAssistantId = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Map<String, StreamingDelta>) obj, ((Boolean) obj2).booleanValue(), (Continuation<? super Triple<String, Boolean, ? extends List<AssistantBlock>>>) obj3);
        }

        public final Object invoke(Map<String, StreamingDelta> map, boolean z, Continuation<? super Triple<String, Boolean, ? extends List<AssistantBlock>>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lastAssistantId, continuation);
            anonymousClass1.L$0 = map;
            anonymousClass1.Z$0 = z;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            List<AssistantBlock> listEmptyList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Map stream = (Map) this.L$0;
                    boolean streamingNow = this.Z$0;
                    StreamingDelta streamingDelta = (StreamingDelta) stream.get(this.$lastAssistantId);
                    String content = streamingDelta != null ? streamingDelta.getContent() : null;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(streamingNow);
                    StreamingDelta streamingDelta2 = (StreamingDelta) stream.get(this.$lastAssistantId);
                    if (streamingDelta2 == null || (listEmptyList = streamingDelta2.getToolBlocks()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    return new Triple(content, boolBoxBoolean, listEmptyList);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
