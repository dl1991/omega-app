package com.openminis.app.ui.chat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "raw", "cap", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$uiMessages$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$uiMessages$1 extends SuspendLambda implements Function3<List<? extends ChatMessage>, Integer, Continuation<? super List<? extends ChatMessage>>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    ChatViewModel$uiMessages$1(Continuation<? super ChatViewModel$uiMessages$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(List<? extends ChatMessage> list, Integer num, Continuation<? super List<? extends ChatMessage>> continuation) {
        return invoke((List<ChatMessage>) list, num.intValue(), (Continuation<? super List<ChatMessage>>) continuation);
    }

    public final Object invoke(List<ChatMessage> list, int i, Continuation<? super List<ChatMessage>> continuation) {
        ChatViewModel$uiMessages$1 chatViewModel$uiMessages$1 = new ChatViewModel$uiMessages$1(continuation);
        chatViewModel$uiMessages$1.L$0 = list;
        chatViewModel$uiMessages$1.I$0 = i;
        return chatViewModel$uiMessages$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                List full = (List) this.L$0;
                int cap = this.I$0;
                List $this$any$iv = full;
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        ChatMessage it = (ChatMessage) element$iv;
                        if (it.isInternalBridge()) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    List $this$filterNotTo$iv$iv = full;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                        ChatMessage it2 = (ChatMessage) element$iv$iv;
                        if (!it2.isInternalBridge()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    full = (List) destination$iv$iv;
                }
                return (full.size() <= 300 || full.size() <= cap) ? full : CollectionsKt.toList(full.subList(full.size() - cap, full.size()));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
