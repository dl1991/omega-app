package com.mibot.core.chatgpt;

import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ChatGptSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/chatgpt/ChatGptSession;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptSessionKt$signInWithChatGpt$3$3$r$1", f = "ChatGptSession.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
final class ChatGptSessionKt$signInWithChatGpt$3$3$r$1 extends SuspendLambda implements Function1<Continuation<? super ChatGptSession>, Object> {
    final /* synthetic */ SignInAttempt $attempt;
    final /* synthetic */ ChatGptAuth $auth;
    final /* synthetic */ String $clientId;
    final /* synthetic */ Function0<Long> $now;
    final /* synthetic */ Function1<String, Unit> $onRegistered;
    final /* synthetic */ Map<String, String> $params;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatGptSessionKt$signInWithChatGpt$3$3$r$1(ChatGptAuth chatGptAuth, Map<String, String> map, SignInAttempt signInAttempt, String str, Function1<? super String, Unit> function1, Function0<Long> function0, Continuation<? super ChatGptSessionKt$signInWithChatGpt$3$3$r$1> continuation) {
        super(1, continuation);
        this.$auth = chatGptAuth;
        this.$params = map;
        this.$attempt = signInAttempt;
        this.$clientId = str;
        this.$onRegistered = function1;
        this.$now = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChatGptSessionKt$signInWithChatGpt$3$3$r$1(this.$auth, this.$params, this.$attempt, this.$clientId, this.$onRegistered, this.$now, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ChatGptSession> continuation) {
        return ((ChatGptSessionKt$signInWithChatGpt$3$3$r$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws SignInException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objCompleteSignIn = ChatGptSessionKt.completeSignIn(this.$auth, this.$params, this.$attempt, this.$clientId, this.$onRegistered, this.$now, this);
                return objCompleteSignIn == coroutine_suspended ? coroutine_suspended : objCompleteSignIn;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
