package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "full", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "cap", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$hasOlderMessages$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$hasOlderMessages$1 extends SuspendLambda implements Function3<List<? extends ChatMessage>, Integer, Continuation<? super Boolean>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    ChatViewModel$hasOlderMessages$1(Continuation<? super ChatViewModel$hasOlderMessages$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(List<? extends ChatMessage> list, Integer num, Continuation<? super Boolean> continuation) {
        return invoke((List<ChatMessage>) list, num.intValue(), continuation);
    }

    public final Object invoke(List<ChatMessage> list, int i, Continuation<? super Boolean> continuation) {
        ChatViewModel$hasOlderMessages$1 chatViewModel$hasOlderMessages$1 = new ChatViewModel$hasOlderMessages$1(continuation);
        chatViewModel$hasOlderMessages$1.L$0 = list;
        chatViewModel$hasOlderMessages$1.I$0 = i;
        return chatViewModel$hasOlderMessages$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                List full = (List) this.L$0;
                int cap = this.I$0;
                return Boxing.boxBoolean(full.size() > 300 && full.size() > cap);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
