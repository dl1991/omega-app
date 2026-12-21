package com.openminis.app.ui.chat;

import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.diagnostics.PerfLongCtx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0000\n\u0002\u0018\u0002*\u0001\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "com/openminis/app/ui/chat/ChatViewModel$loadSession$1$LoadedSessionData", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$loadSession$1$loaded$1", f = "ChatViewModel.kt", i = {0}, l = {6553}, m = "invokeSuspend", n = {"tIoBeforeLoad"}, s = {"J$0"})
final class ChatViewModel$loadSession$1$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatViewModel.C00841.LoadedSessionData>, Object> {
    long J$0;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$loadSession$1$loaded$1(ChatViewModel chatViewModel, Continuation<? super ChatViewModel$loadSession$1$loaded$1> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$loadSession$1$loaded$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatViewModel.C00841.LoadedSessionData> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object $result;
        long tIoBeforeLoad;
        Object $result2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                $result = obj;
                tIoBeforeLoad = System.currentTimeMillis();
                this.J$0 = tIoBeforeLoad;
                this.label = 1;
                Object objLoadMessages = this.this$0.chatRepository.loadMessages(this.this$0.getSessionId(), (Continuation) this);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result2 = objLoadMessages;
                break;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                $result2 = obj;
                long tIoBeforeLoad2 = this.J$0;
                ResultKt.throwOnFailure($result2);
                tIoBeforeLoad = tIoBeforeLoad2;
                $result = $result2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List<MessageEntity> rows = (List) $result2;
        long tIoAfterLoad = System.currentTimeMillis();
        PerfLongCtx.INSTANCE.step(this.this$0.getSessionId(), "db.query.end", "count=" + rows.size());
        List chatUi = this.this$0.toChatMessages(rows);
        long tIoAfterTransform = System.currentTimeMillis();
        PerfLongCtx.INSTANCE.step(this.this$0.getSessionId(), "toChatMessages.end", "count=" + chatUi.size());
        ArrayList llm = new ArrayList(rows.size());
        long totalPartsChars = 0;
        for (MessageEntity entity : rows) {
            List rows2 = rows;
            Object $result3 = $result;
            totalPartsChars += (long) entity.getPartsJson().length();
            if (!ChatRepository.Companion.isEmptyAssistantCarrier$app_githubDebug(entity.getRole(), entity.getPartsJson())) {
                llm.add(this.this$0.toLLMMessage(entity));
            }
            $result = $result3;
            rows = rows2;
        }
        List rows3 = rows;
        PerfLongCtx.INSTANCE.step(this.this$0.getSessionId(), "toLLMMessage.end", "count=" + llm.size() + " totalPartsChars=" + totalPartsChars);
        return new ChatViewModel.C00841.LoadedSessionData(rows3, chatUi, llm, tIoAfterLoad - tIoBeforeLoad, tIoAfterTransform - tIoAfterLoad);
    }
}
