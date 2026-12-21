package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$13$1", f = "ChatScreen.kt", i = {}, l = {5527}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$2$13$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<AssistantBlock>> $lastToolBlocks$delegate;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$2$13$1(ChatViewModel chatViewModel, State<? extends List<ChatMessage>> state, MutableState<List<AssistantBlock>> mutableState, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$2$13$1> continuation) {
        super(2, continuation);
        this.$viewModel = chatViewModel;
        this.$messages$delegate = state;
        this.$lastToolBlocks$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$3$2$1$2$13$1(this.$viewModel, this.$messages$delegate, this.$lastToolBlocks$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow flowCombine = FlowKt.combine(FlowKt.flowOf(ChatScreenKt.ChatScreen$lambda$28(this.$messages$delegate)), this.$viewModel.getStreamingById(), new AnonymousClass1(null));
                final MutableState<List<AssistantBlock>> mutableState = this.$lastToolBlocks$delegate;
                this.label = 1;
                if (flowCombine.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$13$1.2
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((List<AssistantBlock>) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(List<AssistantBlock> list, Continuation<? super Unit> continuation) {
                        mutableState.setValue(list);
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

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$13$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/chat/AssistantBlock;", "msgs", "Lcom/openminis/app/ui/chat/ChatMessage;", "stream", "", "", "Lcom/openminis/app/ui/chat/StreamingDelta;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$13$1$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends ChatMessage>, Map<String, ? extends StreamingDelta>, Continuation<? super List<? extends AssistantBlock>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        public final Object invoke(List<ChatMessage> list, Map<String, StreamingDelta> map, Continuation<? super List<AssistantBlock>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = map;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List<ChatMessage> listMergeStreamingOverlay = (List) this.L$0;
                    Map stream = (Map) this.L$1;
                    if (!stream.isEmpty()) {
                        listMergeStreamingOverlay = ChatFlatItemsKt.mergeStreamingOverlay(listMergeStreamingOverlay, stream);
                    }
                    return ChatFlatItemsKt.floatingToolBarBlocks(listMergeStreamingOverlay);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
