package com.mibot.core.chatgpt;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: ChatGptSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "params", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptSessionKt$signInWithChatGpt$3$3", f = "ChatGptSession.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
final class ChatGptSessionKt$signInWithChatGpt$3$3 extends SuspendLambda implements Function2<Map<String, ? extends String>, Continuation<? super String>, Object> {
    final /* synthetic */ SignInAttempt $attempt;
    final /* synthetic */ ChatGptAuth $auth;
    final /* synthetic */ String $clientId;
    final /* synthetic */ long $finishTimeoutMs;
    final /* synthetic */ Function0<Long> $now;
    final /* synthetic */ Function1<String, Unit> $onRegistered;
    final /* synthetic */ Ref.ObjectRef<Result<ChatGptSession>> $outcome;
    final /* synthetic */ Function1<SignInException, String> $page;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatGptSessionKt$signInWithChatGpt$3$3(long j, Ref.ObjectRef<Result<ChatGptSession>> objectRef, Function1<? super SignInException, String> function1, ChatGptAuth chatGptAuth, SignInAttempt signInAttempt, String str, Function1<? super String, Unit> function2, Function0<Long> function0, Continuation<? super ChatGptSessionKt$signInWithChatGpt$3$3> continuation) {
        super(2, continuation);
        this.$finishTimeoutMs = j;
        this.$outcome = objectRef;
        this.$page = function1;
        this.$auth = chatGptAuth;
        this.$attempt = signInAttempt;
        this.$clientId = str;
        this.$onRegistered = function2;
        this.$now = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatGptSessionKt$signInWithChatGpt$3$3 chatGptSessionKt$signInWithChatGpt$3$3 = new ChatGptSessionKt$signInWithChatGpt$3$3(this.$finishTimeoutMs, this.$outcome, this.$page, this.$auth, this.$attempt, this.$clientId, this.$onRegistered, this.$now, continuation);
        chatGptSessionKt$signInWithChatGpt$3$3.L$0 = obj;
        return chatGptSessionKt$signInWithChatGpt$3$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends String> map, Continuation<? super String> continuation) {
        return invoke2((Map<String, String>) map, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Map<String, String> map, Continuation<? super String> continuation) {
        return ((ChatGptSessionKt$signInWithChatGpt$3$3) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, kotlin.Result] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Map params = (Map) this.L$0;
                this.label = 1;
                Object objFinishSignIn = ChatGptSessionKt.finishSignIn(this.$finishTimeoutMs, new ChatGptSessionKt$signInWithChatGpt$3$3$r$1(this.$auth, params, this.$attempt, this.$clientId, this.$onRegistered, this.$now, null), this);
                if (objFinishSignIn == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r = objFinishSignIn;
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                r = ((Result) $result).getValue();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$outcome.element = Result.m13174boximpl(r);
        return this.$page.invoke((SignInException) Result.m13178exceptionOrNullimpl(r));
    }
}
