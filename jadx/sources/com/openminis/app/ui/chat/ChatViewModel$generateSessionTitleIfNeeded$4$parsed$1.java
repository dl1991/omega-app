package com.openminis.app.ui.chat;

import com.openminis.app.data.db.ChatSessionEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$generateSessionTitleIfNeeded$4$parsed$1", f = "ChatViewModel.kt", i = {}, l = {17099}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$generateSessionTitleIfNeeded$4$parsed$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $titleSid;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$generateSessionTitleIfNeeded$4$parsed$1(ChatViewModel chatViewModel, String str, Continuation<? super ChatViewModel$generateSessionTitleIfNeeded$4$parsed$1> continuation) {
        super(1, continuation);
        this.this$0 = chatViewModel;
        this.$titleSid = str;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChatViewModel$generateSessionTitleIfNeeded$4$parsed$1(this.this$0, this.$titleSid, continuation);
    }

    public final Object invoke(Continuation<? super Boolean> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        String title;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object session = this.this$0.chatRepository.getSession(this.$titleSid, (Continuation) this);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = session;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ChatSessionEntity chatSessionEntity = (ChatSessionEntity) $result;
        String t = (chatSessionEntity == null || (title = chatSessionEntity.getTitle()) == null) ? null : StringsKt.trim(title).toString();
        String str = t;
        return Boxing.boxBoolean(((str == null || str.length() == 0) || Intrinsics.areEqual(t, ChatViewModel.UNTITLED_SESSION_TITLE)) ? false : true);
    }
}
